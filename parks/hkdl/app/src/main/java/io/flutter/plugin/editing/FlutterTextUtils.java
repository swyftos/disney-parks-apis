package io.flutter.plugin.editing;

import io.flutter.embedding.engine.FlutterJNI;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class FlutterTextUtils {
    public static final int CANCEL_TAG = 917631;
    public static final int CARRIAGE_RETURN = 13;
    public static final int COMBINING_ENCLOSING_KEYCAP = 8419;
    public static final int LINE_FEED = 10;
    public static final int ZERO_WIDTH_JOINER = 8205;
    private final FlutterJNI flutterJNI;

    public FlutterTextUtils(FlutterJNI flutterJNI) {
        this.flutterJNI = flutterJNI;
    }

    /* JADX WARN: Code duplicated, block: B:91:0x0135 A[PHI: r2 r4
  0x0135: PHI (r2v2 int) = (r2v1 int), (r2v4 int) binds: [B:59:0x00b8, B:83:0x0110] A[DONT_GENERATE, DONT_INLINE]
  0x0135: PHI (r4v2 int) = (r4v1 int), (r4v4 int) binds: [B:59:0x00b8, B:83:0x0110] A[DONT_GENERATE, DONT_INLINE]] */
    public int getOffsetAfter(CharSequence charSequence, int i) {
        int iCharCount;
        int iCharCount2;
        int iCharCount3;
        int length = charSequence.length();
        int i2 = length - 1;
        if (i >= i2) {
            return length;
        }
        int iCodePointAt = Character.codePointAt(charSequence, i);
        int iCharCount4 = Character.charCount(iCodePointAt);
        int iCharCount5 = i + iCharCount4;
        int i3 = 0;
        if (iCharCount5 == 0) {
            return 0;
        }
        if (iCodePointAt == 10) {
            if (Character.codePointAt(charSequence, iCharCount5) == 13) {
                iCharCount4++;
            }
            return i + iCharCount4;
        }
        if (isRegionalIndicatorSymbol(iCodePointAt)) {
            if (iCharCount5 >= i2 || !isRegionalIndicatorSymbol(Character.codePointAt(charSequence, iCharCount5))) {
                return iCharCount5;
            }
            int iCharCount6 = i;
            while (iCharCount6 > 0 && isRegionalIndicatorSymbol(Character.codePointBefore(charSequence, i))) {
                iCharCount6 -= Character.charCount(Character.codePointBefore(charSequence, i));
                i3++;
            }
            if (i3 % 2 == 0) {
                iCharCount4 += 2;
            }
            return i + iCharCount4;
        }
        if (isKeycapBase(iCodePointAt)) {
            iCharCount4 += Character.charCount(iCodePointAt);
        }
        if (iCodePointAt == 8419) {
            int iCodePointBefore = Character.codePointBefore(charSequence, iCharCount5);
            int iCharCount7 = iCharCount5 + Character.charCount(iCodePointBefore);
            if (iCharCount7 < length && isVariationSelector(iCodePointBefore)) {
                int iCodePointAt2 = Character.codePointAt(charSequence, iCharCount7);
                if (isKeycapBase(iCodePointAt2)) {
                    iCharCount3 = Character.charCount(iCodePointBefore) + Character.charCount(iCodePointAt2);
                    iCharCount4 += iCharCount3;
                }
            } else if (isKeycapBase(iCodePointBefore)) {
                iCharCount3 = Character.charCount(iCodePointBefore);
                iCharCount4 += iCharCount3;
            }
            return i + iCharCount4;
        }
        if (isEmoji(iCodePointAt)) {
            boolean z = false;
            int i4 = 0;
            do {
                if (z) {
                    iCharCount4 += Character.charCount(iCodePointAt) + i4 + 1;
                    z = false;
                }
                if (isEmojiModifier(iCodePointAt)) {
                    break;
                }
                if (iCharCount5 < length) {
                    iCodePointAt = Character.codePointAt(charSequence, iCharCount5);
                    iCharCount5 += Character.charCount(iCodePointAt);
                    if (iCodePointAt != 8419) {
                        if (!isEmojiModifier(iCodePointAt)) {
                            if (!isVariationSelector(iCodePointAt)) {
                                if (iCodePointAt == 8205) {
                                    iCodePointAt = Character.codePointAt(charSequence, iCharCount5);
                                    iCharCount5 += Character.charCount(iCodePointAt);
                                    if (iCharCount5 >= length || !isVariationSelector(iCodePointAt)) {
                                        i4 = 0;
                                    } else {
                                        iCodePointAt = Character.codePointAt(charSequence, iCharCount5);
                                        int iCharCount8 = Character.charCount(iCodePointAt);
                                        iCharCount5 += Character.charCount(iCodePointAt);
                                        i4 = iCharCount8;
                                    }
                                    z = true;
                                } else {
                                    i4 = 0;
                                }
                                if (iCharCount5 < length || !z) {
                                    break;
                                }
                            } else {
                                iCharCount2 = Character.charCount(iCodePointAt);
                            }
                        } else {
                            iCharCount2 = Character.charCount(iCodePointAt);
                        }
                        iCharCount4 += iCharCount2;
                        break;
                    }
                    int iCodePointBefore2 = Character.codePointBefore(charSequence, iCharCount5);
                    int iCharCount9 = iCharCount5 + Character.charCount(iCodePointBefore2);
                    if (iCharCount9 < length && isVariationSelector(iCodePointBefore2)) {
                        int iCodePointAt3 = Character.codePointAt(charSequence, iCharCount9);
                        if (isKeycapBase(iCodePointAt3)) {
                            iCharCount = Character.charCount(iCodePointBefore2) + Character.charCount(iCodePointAt3);
                            iCharCount4 += iCharCount;
                        }
                    } else if (isKeycapBase(iCodePointBefore2)) {
                        iCharCount = Character.charCount(iCodePointBefore2);
                        iCharCount4 += iCharCount;
                    }
                    return i + iCharCount4;
                }
                i4 = 0;
                if (iCharCount5 < length) {
                    break;
                }
            } while (isEmoji(iCodePointAt));
        }
        return i + iCharCount4;
    }

    /* JADX WARN: Code duplicated, block: B:91:0x0148 A[PHI: r2 r4
  0x0148: PHI (r2v6 int) = (r2v3 int), (r2v8 int) binds: [B:81:0x0116, B:83:0x0123] A[DONT_GENERATE, DONT_INLINE]
  0x0148: PHI (r4v5 int) = (r4v3 int), (r4v7 int) binds: [B:81:0x0116, B:83:0x0123] A[DONT_GENERATE, DONT_INLINE]] */
    public int getOffsetBefore(CharSequence charSequence, int i) {
        int iCodePointBefore;
        int iCharCount;
        int iCharCount2;
        int iCharCount3;
        int iCharCount4 = 0;
        int i2 = 1;
        if (i <= 1 || (iCharCount2 = i - (iCharCount = Character.charCount((iCodePointBefore = Character.codePointBefore(charSequence, i))))) == 0) {
            return 0;
        }
        if (iCodePointBefore == 10) {
            if (Character.codePointBefore(charSequence, iCharCount2) == 13) {
                iCharCount++;
            }
            return i - iCharCount;
        }
        if (isRegionalIndicatorSymbol(iCodePointBefore)) {
            int iCodePointBefore2 = Character.codePointBefore(charSequence, iCharCount2);
            int iCharCount5 = iCharCount2 - Character.charCount(iCodePointBefore2);
            while (iCharCount5 > 0 && isRegionalIndicatorSymbol(iCodePointBefore2)) {
                iCodePointBefore2 = Character.codePointBefore(charSequence, iCharCount5);
                iCharCount5 -= Character.charCount(iCodePointBefore2);
                i2++;
            }
            if (i2 % 2 == 0) {
                iCharCount += 2;
            }
            return i - iCharCount;
        }
        if (iCodePointBefore == 8419) {
            int iCodePointBefore3 = Character.codePointBefore(charSequence, iCharCount2);
            int iCharCount6 = iCharCount2 - Character.charCount(iCodePointBefore3);
            if (iCharCount6 > 0 && isVariationSelector(iCodePointBefore3)) {
                int iCodePointBefore4 = Character.codePointBefore(charSequence, iCharCount6);
                if (isKeycapBase(iCodePointBefore4)) {
                    iCharCount3 = Character.charCount(iCodePointBefore3) + Character.charCount(iCodePointBefore4);
                    iCharCount += iCharCount3;
                }
            } else if (isKeycapBase(iCodePointBefore3)) {
                iCharCount3 = Character.charCount(iCodePointBefore3);
                iCharCount += iCharCount3;
            }
            return i - iCharCount;
        }
        if (iCodePointBefore == 917631) {
            iCodePointBefore = Character.codePointBefore(charSequence, iCharCount2);
            int iCharCount7 = Character.charCount(iCodePointBefore);
            while (true) {
                iCharCount2 -= iCharCount7;
                if (iCharCount2 <= 0 || !isTagSpecChar(iCodePointBefore)) {
                    break;
                }
                iCharCount += Character.charCount(iCodePointBefore);
                iCodePointBefore = Character.codePointBefore(charSequence, iCharCount2);
                iCharCount7 = Character.charCount(iCodePointBefore);
            }
            if (!isEmoji(iCodePointBefore)) {
                return i - 2;
            }
            iCharCount += Character.charCount(iCodePointBefore);
        }
        if (isVariationSelector(iCodePointBefore)) {
            iCodePointBefore = Character.codePointBefore(charSequence, iCharCount2);
            if (!isEmoji(iCodePointBefore)) {
                return i - iCharCount;
            }
            iCharCount += Character.charCount(iCodePointBefore);
            iCharCount2 -= iCharCount;
        }
        if (isEmoji(iCodePointBefore)) {
            boolean z = false;
            int i3 = 0;
            do {
                if (z) {
                    iCharCount += Character.charCount(iCodePointBefore) + i3 + 1;
                    z = false;
                }
                if (!isEmojiModifier(iCodePointBefore)) {
                    if (iCharCount2 > 0) {
                        iCodePointBefore = Character.codePointBefore(charSequence, iCharCount2);
                        iCharCount2 -= Character.charCount(iCodePointBefore);
                        if (iCodePointBefore == 8205) {
                            iCodePointBefore = Character.codePointBefore(charSequence, iCharCount2);
                            iCharCount2 -= Character.charCount(iCodePointBefore);
                            if (iCharCount2 <= 0 || !isVariationSelector(iCodePointBefore)) {
                                i3 = 0;
                            } else {
                                iCodePointBefore = Character.codePointBefore(charSequence, iCharCount2);
                                int iCharCount8 = Character.charCount(iCodePointBefore);
                                iCharCount2 -= Character.charCount(iCodePointBefore);
                                i3 = iCharCount8;
                            }
                            z = true;
                        } else {
                            i3 = 0;
                        }
                    } else {
                        i3 = 0;
                    }
                    if (iCharCount2 == 0 || !z) {
                        break;
                    }
                } else {
                    int iCodePointBefore5 = Character.codePointBefore(charSequence, iCharCount2);
                    int iCharCount9 = iCharCount2 - Character.charCount(iCodePointBefore5);
                    if (iCharCount9 > 0 && isVariationSelector(iCodePointBefore5)) {
                        iCodePointBefore5 = Character.codePointBefore(charSequence, iCharCount9);
                        if (!isEmoji(iCodePointBefore5)) {
                            return i - iCharCount;
                        }
                        iCharCount4 = Character.charCount(iCodePointBefore5);
                        Character.charCount(iCodePointBefore5);
                    }
                    if (!isEmojiModifierBase(iCodePointBefore5)) {
                        break;
                    }
                    iCharCount += iCharCount4 + Character.charCount(iCodePointBefore5);
                    break;
                }
            } while (isEmoji(iCodePointBefore));
        }
        return i - iCharCount;
    }

    public boolean isEmoji(int i) {
        return this.flutterJNI.isCodePointEmoji(i);
    }

    public boolean isEmojiModifier(int i) {
        return this.flutterJNI.isCodePointEmojiModifier(i);
    }

    public boolean isEmojiModifierBase(int i) {
        return this.flutterJNI.isCodePointEmojiModifierBase(i);
    }

    public boolean isKeycapBase(int i) {
        return (48 <= i && i <= 57) || i == 35 || i == 42;
    }

    public boolean isRegionalIndicatorSymbol(int i) {
        return this.flutterJNI.isCodePointRegionalIndicator(i);
    }

    public boolean isTagSpecChar(int i) {
        return 917536 <= i && i <= 917630;
    }

    public boolean isVariationSelector(int i) {
        return this.flutterJNI.isCodePointVariantSelector(i);
    }
}
