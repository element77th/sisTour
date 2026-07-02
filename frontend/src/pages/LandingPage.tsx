import { Link } from 'react-router-dom';
import { useTranslation } from 'react-i18next';
import { Compass, Map, UtensilsCrossed } from 'lucide-react';
import { Button } from '@/components/ui/button';

export function LandingPage() {
  const { t } = useTranslation();

  const features = [
    { icon: Map, title: t('landing.feature1Title'), desc: t('landing.feature1Desc') },
    { icon: Compass, title: t('landing.feature2Title'), desc: t('landing.feature2Desc') },
    { icon: UtensilsCrossed, title: t('landing.feature3Title'), desc: t('landing.feature3Desc') },
  ];

  return (
    <div>
      <section className="relative overflow-hidden bg-gradient-to-br from-secondary via-background to-background">
        <div className="absolute inset-0 bg-[url('https://images.unsplash.com/photo-1508804185872-d7badad00f7d?w=1920')] bg-cover bg-center opacity-[0.08]" />
        <div className="relative mx-auto max-w-6xl px-4 py-20 sm:px-6 sm:py-28 lg:py-36">
          <span className="mb-4 inline-block rounded-full bg-primary/10 px-4 py-1.5 text-sm font-medium text-primary">
            {t('landing.badge')}
          </span>
          <h1 className="font-display text-4xl font-bold tracking-tight text-foreground sm:text-5xl lg:text-6xl">
            {t('landing.title')}
          </h1>
          <p className="mt-6 max-w-2xl text-lg text-muted-foreground sm:text-xl">
            {t('landing.subtitle')}
          </p>
          <div className="mt-10">
            <Link to="/destinations">
              <Button size="lg" className="text-base">
                {t('landing.cta')}
              </Button>
            </Link>
          </div>
        </div>
      </section>

      <section className="mx-auto max-w-6xl px-4 py-16 sm:px-6 sm:py-20">
        <div className="grid gap-8 sm:grid-cols-3">
          {features.map(({ icon: Icon, title, desc }) => (
            <div
              key={title}
              className="rounded-xl border bg-card p-6 shadow-sm transition-shadow hover:shadow-md"
            >
              <div className="mb-4 flex h-12 w-12 items-center justify-center rounded-lg bg-primary/10 text-primary">
                <Icon className="h-6 w-6" />
              </div>
              <h3 className="font-display text-lg font-semibold">{title}</h3>
              <p className="mt-2 text-sm text-muted-foreground">{desc}</p>
            </div>
          ))}
        </div>
      </section>
    </div>
  );
}
