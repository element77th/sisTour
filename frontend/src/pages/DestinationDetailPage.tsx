import { useEffect, useState } from 'react';
import { Link, useParams } from 'react-router-dom';
import { useTranslation } from 'react-i18next';
import { ArrowLeft, Clock, MapPin } from 'lucide-react';
import { Button } from '@/components/ui/button';
import { useLocalized } from '@/hooks/useLocalized';
import { getDestination } from '@/lib/api';
import type { DestinationDetail, RouteItem } from '@/types';

export function DestinationDetailPage() {
  const { id } = useParams<{ id: string }>();
  const { t } = useTranslation();
  const { isZh } = useLocalized();
  const [data, setData] = useState<DestinationDetail | null>(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(false);

  useEffect(() => {
    if (!id) return;
    getDestination(id)
      .then(setData)
      .catch(() => setError(true))
      .finally(() => setLoading(false));
  }, [id]);

  if (loading) {
    return (
      <p className="py-20 text-center text-muted-foreground">{t('detail.loading')}</p>
    );
  }

  if (error || !data) {
    return (
      <p className="py-20 text-center text-destructive">{t('detail.error')}</p>
    );
  }

  const name = isZh ? data.nameZh : data.nameEn;
  const desc = isZh ? data.descZh : data.descEn;
  const location = isZh ? data.locationZh : data.locationEn;

  const routesByDay = data.routeItems.reduce<Record<number, RouteItem[]>>((acc, item) => {
    if (!acc[item.day]) acc[item.day] = [];
    acc[item.day].push(item);
    return acc;
  }, {});

  const days = Object.keys(routesByDay)
    .map(Number)
    .sort((a, b) => a - b);

  return (
    <div>
      <div className="relative h-64 sm:h-80 lg:h-96">
        <img
          src={data.coverImage}
          alt={name}
          className="h-full w-full object-cover"
        />
        <div className="absolute inset-0 bg-gradient-to-t from-black/70 via-black/20 to-transparent" />
        <div className="absolute bottom-0 left-0 right-0 mx-auto max-w-6xl px-4 pb-8 sm:px-6">
          <div className="flex items-center gap-1 text-sm text-white/90">
            <MapPin className="h-4 w-4" />
            {t('detail.location')}: {location}
          </div>
          <h1 className="mt-2 font-display text-3xl font-bold text-white sm:text-4xl">{name}</h1>
          <p className="mt-2 max-w-2xl text-white/85">{desc}</p>
        </div>
      </div>

      <div className="mx-auto max-w-6xl px-4 py-8 sm:px-6">
        <Link to="/destinations">
          <Button variant="ghost" size="sm" className="mb-8 gap-2 -ml-2">
            <ArrowLeft className="h-4 w-4" />
            {t('detail.back')}
          </Button>
        </Link>

        <section className="mb-14">
          <h2 className="font-display text-2xl font-bold">{t('detail.itinerary')}</h2>
          <div className="mt-6 space-y-10">
            {days.map((day) => (
              <div key={day}>
                <h3 className="mb-4 text-sm font-semibold uppercase tracking-wider text-primary">
                  {t('detail.day', { day })}
                </h3>
                <div className="space-y-4">
                  {routesByDay[day].map((item) => (
                    <RouteCard key={item.id} item={item} isZh={isZh} />
                  ))}
                </div>
              </div>
            ))}
          </div>
        </section>

        <section>
          <h2 className="font-display text-2xl font-bold">{t('detail.food')}</h2>
          <div className="mt-6 grid gap-6 sm:grid-cols-2">
            {data.foods.map((food) => (
              <div
                key={food.id}
                className="flex gap-4 overflow-hidden rounded-xl border bg-card"
              >
                <img
                  src={food.image}
                  alt={isZh ? food.nameZh : food.nameEn}
                  className="h-28 w-28 shrink-0 object-cover sm:h-32 sm:w-32"
                  loading="lazy"
                />
                <div className="flex flex-col justify-center py-3 pr-4">
                  <h3 className="font-semibold">
                    {isZh ? food.nameZh : food.nameEn}
                  </h3>
                  <p className="mt-1 text-sm text-muted-foreground line-clamp-3">
                    {isZh ? food.descZh : food.descEn}
                  </p>
                </div>
              </div>
            ))}
          </div>
        </section>
      </div>
    </div>
  );
}

function RouteCard({ item, isZh }: { item: RouteItem; isZh: boolean }) {
  const title = isZh ? item.nameZh : item.nameEn;
  const description = isZh ? item.descZh : item.descEn;
  const duration = isZh ? item.durationZh : item.durationEn;

  return (
    <div className="flex gap-4 overflow-hidden rounded-xl border bg-card shadow-sm">
      {item.image && (
        <img
          src={item.image}
          alt={title}
          className="hidden h-auto w-36 shrink-0 object-cover sm:block"
          loading="lazy"
        />
      )}
      <div className="flex flex-1 flex-col justify-center p-4 sm:p-5">
        <h4 className="font-semibold">{title}</h4>
        <p className="mt-1 text-sm text-muted-foreground">{description}</p>
        <div className="mt-2 flex items-center gap-1 text-xs text-primary">
          <Clock className="h-3.5 w-3.5" />
          {duration}
        </div>
      </div>
    </div>
  );
}
