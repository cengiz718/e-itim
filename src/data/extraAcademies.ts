import { LessonModule } from '../types/education';
import { ENGLISH_MODULES } from './englishLessons';
import { ISLAMIC_MODULES } from './islamicLessons';
import { SCIENCE_MODULES } from './scienceLessons';
import { DISCOVERY_MODULES } from './discoveryLessons';

export const EXTRA_ACADEMY_MODULES: LessonModule[] = [
  ...SCIENCE_MODULES,
  ...DISCOVERY_MODULES,
  ...ENGLISH_MODULES,
  ...ISLAMIC_MODULES,
];
