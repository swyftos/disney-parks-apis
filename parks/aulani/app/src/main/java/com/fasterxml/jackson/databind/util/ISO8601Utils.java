package com.fasterxml.jackson.databind.util;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class ISO8601Utils {
    private static final String GMT_ID = "GMT";
    private static final TimeZone TIMEZONE_GMT = TimeZone.getTimeZone(GMT_ID);

    public static TimeZone timeZoneGMT() {
        return TIMEZONE_GMT;
    }

    public static String format(Date date) {
        return format(date, false, TIMEZONE_GMT);
    }

    public static String format(Date date, boolean z) {
        return format(date, z, TIMEZONE_GMT);
    }

    public static String format(Date date, boolean z, TimeZone timeZone) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone, Locale.US);
        gregorianCalendar.setTime(date);
        StringBuilder sb = new StringBuilder("yyyy-MM-ddThh:mm:ss".length() + (z ? ".sss".length() : 0) + (timeZone.getRawOffset() == 0 ? "Z" : "+hh:mm").length());
        padInt(sb, gregorianCalendar.get(1), "yyyy".length());
        sb.append('-');
        padInt(sb, gregorianCalendar.get(2) + 1, "MM".length());
        sb.append('-');
        padInt(sb, gregorianCalendar.get(5), "dd".length());
        sb.append('T');
        padInt(sb, gregorianCalendar.get(11), "hh".length());
        sb.append(':');
        padInt(sb, gregorianCalendar.get(12), "mm".length());
        sb.append(':');
        padInt(sb, gregorianCalendar.get(13), "ss".length());
        if (z) {
            sb.append('.');
            padInt(sb, gregorianCalendar.get(14), "sss".length());
        }
        int offset = timeZone.getOffset(gregorianCalendar.getTimeInMillis());
        if (offset != 0) {
            int i = offset / 60000;
            int iAbs = Math.abs(i / 60);
            int iAbs2 = Math.abs(i % 60);
            sb.append(offset >= 0 ? '+' : '-');
            padInt(sb, iAbs, "hh".length());
            sb.append(':');
            padInt(sb, iAbs2, "mm".length());
        } else {
            sb.append('Z');
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.text.ParsePosition] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.Calendar, java.util.GregorianCalendar] */
    public static Date parse(String str, ParsePosition parsePosition) throws ParseException {
        ?? r2;
        int i;
        int i2;
        int i3;
        int length;
        char cCharAt;
        try {
            int index = parsePosition.getIndex();
            int i4 = index + 4;
            int i5 = parseInt(str, index, i4);
            if (checkOffset(str, i4, '-')) {
                i4 = index + 5;
            }
            int i6 = i4 + 2;
            int i7 = parseInt(str, i4, i6);
            if (checkOffset(str, i6, '-')) {
                i6 = i4 + 3;
            }
            int i8 = i6 + 2;
            int i9 = parseInt(str, i6, i8);
            if (checkOffset(str, i8, 'T')) {
                int i10 = i6 + 5;
                int i11 = parseInt(str, i6 + 3, i10);
                if (checkOffset(str, i10, ':')) {
                    i10 = i6 + 6;
                }
                int i12 = i10 + 2;
                i3 = parseInt(str, i10, i12);
                if (checkOffset(str, i12, ':')) {
                    i12 = i10 + 3;
                }
                if (str.length() <= i12 || (cCharAt = str.charAt(i12)) == 'Z' || cCharAt == '+' || cCharAt == '-') {
                    i8 = i12;
                    r2 = i11;
                    i = 0;
                    i2 = 0;
                } else {
                    int i13 = i12 + 2;
                    i2 = parseInt(str, i12, i13);
                    if (checkOffset(str, i13, '.')) {
                        int i14 = i12 + 3;
                        int i15 = i12 + 6;
                        i = parseInt(str, i14, i15);
                        i8 = i15;
                        r2 = i11;
                    } else {
                        r2 = i11;
                        i8 = i13;
                        i = 0;
                    }
                }
            } else {
                r2 = 0;
                i = 0;
                i2 = 0;
                i3 = 0;
            }
            try {
                if (str.length() <= i8) {
                    throw new IllegalArgumentException("No time zone indicator");
                }
                char cCharAt2 = str.charAt(i8);
                String str2 = GMT_ID;
                if (cCharAt2 == '+' || cCharAt2 == '-') {
                    String strSubstring = str.substring(i8);
                    str2 = GMT_ID + strSubstring;
                    length = i8 + strSubstring.length();
                } else {
                    if (cCharAt2 != 'Z') {
                        throw new IndexOutOfBoundsException("Invalid time zone indicator " + cCharAt2);
                    }
                    length = i8 + 1;
                }
                TimeZone timeZone = TimeZone.getTimeZone(str2);
                if (!timeZone.getID().equals(str2)) {
                    throw new IndexOutOfBoundsException();
                }
                ?? gregorianCalendar = new GregorianCalendar(timeZone);
                gregorianCalendar.setLenient(false);
                gregorianCalendar.set(1, i5);
                gregorianCalendar.set(2, i7 - 1);
                gregorianCalendar.set(5, i9);
                gregorianCalendar.set(11, r2);
                gregorianCalendar.set(12, i3);
                gregorianCalendar.set(13, i2);
                gregorianCalendar.set(14, i);
                parsePosition.setIndex(length);
                return gregorianCalendar.getTime();
            } catch (IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException e) {
                e = e;
                throw new ParseException("Failed to parse date [" + (str == null ? null : "\"" + str + "'") + "]: " + e.getMessage(), r2.getIndex());
            }
        } catch (IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException e2) {
            e = e2;
            r2 = parsePosition;
        }
    }

    private static boolean checkOffset(String str, int i, char c) {
        return i < str.length() && str.charAt(i) == c;
    }

    private static int parseInt(String str, int i, int i2) throws NumberFormatException {
        int i3;
        if (i < 0 || i2 > str.length() || i > i2) {
            throw new NumberFormatException(str);
        }
        if (i < i2) {
            int i4 = i + 1;
            int iDigit = Character.digit(str.charAt(i), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: " + str);
            }
            i3 = -iDigit;
            i = i4;
        } else {
            i3 = 0;
        }
        while (i < i2) {
            int i5 = i + 1;
            int iDigit2 = Character.digit(str.charAt(i), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str);
            }
            i3 = (i3 * 10) - iDigit2;
            i = i5;
        }
        return -i3;
    }

    private static void padInt(StringBuilder sb, int i, int i2) {
        String string = Integer.toString(i);
        for (int length = i2 - string.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(string);
    }
}
