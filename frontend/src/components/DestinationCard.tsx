import { Link } from 'react-router-dom';
import { useTranslation } from 'react-i18next';
import { ArrowRight, MapPin } from 'lucide-react';
import { Button } from '@/components/ui/button';
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from '@/components/ui/card';
import { useLocalized } from '@/hooks/useLocalized';
import type { DestinationSummary } from '@/types';

interface Props {
  destination: DestinationSummary;
}

export function DestinationCard({ destination }: Props) {
  const { t } = useTranslation();
  const { isZh } = useLocalized();

  const name = isZh ? destination.nameZh : destination.nameEn;
  const desc = isZh ? destination.descZh : destination.descEn;
  const location = isZh ? destination.locationZh : destination.locationEn;

  return (
    <Card className="group overflow-hidden transition-shadow hover:shadow-lg">
      <div className="aspect-[16/10] overflow-hidden">
        <img
          src={destination.coverImage}
          alt={name}
          className="h-full w-full object-cover transition-transform duration-500 group-hover:scale-105"
          loading="lazy"
        />
      </div>
      <CardHeader className="pb-2">
        <div className="flex items-center gap-1 text-xs font-medium text-primary">
          <MapPin className="h-3.5 w-3.5" />
          {location}
        </div>
        <CardTitle className="font-display text-xl">{name}</CardTitle>
        <CardDescription className="line-clamp-2">{desc}</CardDescription>
      </CardHeader>
      <CardContent>
        <Link to={`/destinations/${destination.id}`}>
          <Button variant="secondary" className="w-full gap-2">
            {t('destinations.viewDetails')}
            <ArrowRight className="h-4 w-4" />
          </Button>
        </Link>
      </CardContent>
    </Card>
  );
}
