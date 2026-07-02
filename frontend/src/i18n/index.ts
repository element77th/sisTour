import i18n from 'i18next';
import { initReactI18next } from 'react-i18next';
import en from './locales/en.json';
import zh from './locales/zh.json';

const saved = localStorage.getItem('lang');
const fallback = saved === 'zh' || saved === 'en' ? saved : 'en';

i18n.use(initReactI18next).init({
  resources: {
    en: { translation: en },
    zh: { translation: zh },
  },
  lng: fallback,
  fallbackLng: 'en',
  interpolation: { escapeValue: false },
});

export default i18n;
