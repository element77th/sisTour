import { useTranslation } from 'react-i18next';

export function useLocalized() {
  const { i18n } = useTranslation();
  const isZh = i18n.language === 'zh';

  function pick<T extends Record<string, string>>(fields: T, zhKey: keyof T, enKey: keyof T): string {
    return isZh ? fields[zhKey] : fields[enKey];
  }

  return { isZh, pick, lang: i18n.language };
}
