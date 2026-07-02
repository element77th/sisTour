import { useEffect, useState } from 'react';
import { useTranslation } from 'react-i18next';
import { DestinationCard } from '@/components/DestinationCard';
import { getDestinations } from '@/lib/api';
import type { DestinationSummary } from '@/types';

export function DestinationsPage() {
  const { t } = useTranslation();
  const [destinations, setDestinations] = useState<DestinationSummary[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(false);

  useEffect(() => {
    getDestinations()
      .then(setDestinations)
      .catch(() => setError(true))
      .finally(() => setLoading(false));
  }, []);

  return (
    <div className="mx-auto max-w-6xl px-4 py-12 sm:px-6">
      <div className="mb-10">
        <h1 className="font-display text-3xl font-bold sm:text-4xl">{t('destinations.title')}</h1>
        <p className="mt-2 text-muted-foreground">{t('destinations.subtitle')}</p>
      </div>

      {loading && (
        <p className="text-center text-muted-foreground">{t('destinations.loading')}</p>
      )}
      {error && (
        <p className="text-center text-destructive">{t('destinations.error')}</p>
      )}
      {!loading && !error && (
        <div className="grid gap-8 sm:grid-cols-2 lg:grid-cols-3">
          {destinations.map((d) => (
            <DestinationCard key={d.id} destination={d} />
          ))}
        </div>
      )}
    </div>
  );
}
