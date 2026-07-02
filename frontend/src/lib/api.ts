import type { DestinationDetail, DestinationSummary } from '@/types';

const API_BASE = import.meta.env.VITE_API_BASE_URL ?? '';

async function fetchJson<T>(path: string): Promise<T> {
  const res = await fetch(`${API_BASE}${path}`);
  if (!res.ok) {
    throw new Error(`API error: ${res.status}`);
  }
  return res.json() as Promise<T>;
}

export function getDestinations(): Promise<DestinationSummary[]> {
  return fetchJson<DestinationSummary[]>('/api/destinations');
}

export function getDestination(id: string): Promise<DestinationDetail> {
  return fetchJson<DestinationDetail>(`/api/destinations/${id}`);
}
