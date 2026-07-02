export interface DestinationSummary {
  id: number;
  nameZh: string;
  nameEn: string;
  coverImage: string;
  descZh: string;
  descEn: string;
  locationZh: string;
  locationEn: string;
}

export interface RouteItem {
  id: number;
  day: number;
  sortOrder: number;
  nameZh: string;
  nameEn: string;
  descZh: string;
  descEn: string;
  image: string;
  durationZh: string;
  durationEn: string;
}

export interface Food {
  id: number;
  nameZh: string;
  nameEn: string;
  descZh: string;
  descEn: string;
  image: string;
}

export interface DestinationDetail extends DestinationSummary {
  routeItems: RouteItem[];
  foods: Food[];
}
