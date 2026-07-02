import { Link, Outlet } from 'react-router-dom';
import { useTranslation } from 'react-i18next';
import { Globe, MapPin } from 'lucide-react';
import { Button } from '@/components/ui/button';
import { cn } from '@/lib/utils';

export function Layout() {
  const { t, i18n } = useTranslation();

  function toggleLang() {
    const next = i18n.language === 'en' ? 'zh' : 'en';
    i18n.changeLanguage(next);
    localStorage.setItem('lang', next);
  }

  return (
    <div className="flex min-h-screen flex-col">
      <header className="sticky top-0 z-50 border-b bg-background/80 backdrop-blur-md">
        <div className="mx-auto flex h-16 max-w-6xl items-center justify-between px-4 sm:px-6">
          <Link to="/" className="flex items-center gap-2 font-display text-xl font-bold text-primary">
            <MapPin className="h-5 w-5" />
            Discover China
          </Link>
          <nav className="flex items-center gap-2 sm:gap-4">
            <Link
              to="/"
              className="hidden text-sm font-medium text-muted-foreground hover:text-foreground sm:inline"
            >
              {t('nav.home')}
            </Link>
            <Link
              to="/destinations"
              className="text-sm font-medium text-muted-foreground hover:text-foreground"
            >
              {t('nav.destinations')}
            </Link>
            <Button variant="outline" size="sm" onClick={toggleLang} className="gap-1.5">
              <Globe className="h-4 w-4" />
              <span className={cn(i18n.language === 'en' && 'font-semibold')}>{t('lang.en')}</span>
              <span className="text-muted-foreground">/</span>
              <span className={cn(i18n.language === 'zh' && 'font-semibold')}>{t('lang.zh')}</span>
            </Button>
          </nav>
        </div>
      </header>

      <main className="flex-1">
        <Outlet />
      </main>

      <footer className="border-t py-8 text-center text-sm text-muted-foreground">
        <p>{t('footer.tagline')}</p>
      </footer>
    </div>
  );
}
