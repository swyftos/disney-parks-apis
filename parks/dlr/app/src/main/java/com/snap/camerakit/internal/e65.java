package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import io.jsonwebtoken.JwtParser;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class e65 {
    public static final TimeZone a = TimeZone.getTimeZone("UTC");

    public static int a(String str, int i, int i2) {
        int i3;
        int i4;
        if (i < 0 || i2 > str.length() || i > i2) {
            throw new NumberFormatException(str);
        }
        if (i < i2) {
            i4 = i + 1;
            int iDigit = Character.digit(str.charAt(i), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i, i2));
            }
            i3 = -iDigit;
        } else {
            i3 = 0;
            i4 = i;
        }
        while (i4 < i2) {
            int i5 = i4 + 1;
            int iDigit2 = Character.digit(str.charAt(i4), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i, i2));
            }
            i3 = (i3 * 10) - iDigit2;
            i4 = i5;
        }
        return -i3;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00f0 A[Catch: IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x004a, TryCatch #0 {IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x004a, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0036, B:13:0x003c, B:19:0x0054, B:21:0x0064, B:22:0x0066, B:24:0x0072, B:25:0x0075, B:27:0x007b, B:31:0x0085, B:36:0x0095, B:38:0x009d, B:39:0x00a1, B:41:0x00a7, B:46:0x00b4, B:49:0x00bf, B:60:0x00ea, B:62:0x00f0, B:64:0x00f6, B:89:0x01a6, B:69:0x0102, B:70:0x011d, B:71:0x011e, B:75:0x013b, B:77:0x0148, B:80:0x0151, B:82:0x0170, B:85:0x017f, B:86:0x01a1, B:88:0x01a4, B:74:0x012a, B:91:0x01d7, B:92:0x01de, B:53:0x00cf, B:54:0x00d2, B:48:0x00bb), top: B:103:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00f6 A[Catch: IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x004a, TryCatch #0 {IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x004a, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0036, B:13:0x003c, B:19:0x0054, B:21:0x0064, B:22:0x0066, B:24:0x0072, B:25:0x0075, B:27:0x007b, B:31:0x0085, B:36:0x0095, B:38:0x009d, B:39:0x00a1, B:41:0x00a7, B:46:0x00b4, B:49:0x00bf, B:60:0x00ea, B:62:0x00f0, B:64:0x00f6, B:89:0x01a6, B:69:0x0102, B:70:0x011d, B:71:0x011e, B:75:0x013b, B:77:0x0148, B:80:0x0151, B:82:0x0170, B:85:0x017f, B:86:0x01a1, B:88:0x01a4, B:74:0x012a, B:91:0x01d7, B:92:0x01de, B:53:0x00cf, B:54:0x00d2, B:48:0x00bb), top: B:103:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:73:0x0129  */
    /* JADX WARN: Code duplicated, block: B:74:0x012a A[Catch: IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x004a, TryCatch #0 {IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x004a, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0036, B:13:0x003c, B:19:0x0054, B:21:0x0064, B:22:0x0066, B:24:0x0072, B:25:0x0075, B:27:0x007b, B:31:0x0085, B:36:0x0095, B:38:0x009d, B:39:0x00a1, B:41:0x00a7, B:46:0x00b4, B:49:0x00bf, B:60:0x00ea, B:62:0x00f0, B:64:0x00f6, B:89:0x01a6, B:69:0x0102, B:70:0x011d, B:71:0x011e, B:75:0x013b, B:77:0x0148, B:80:0x0151, B:82:0x0170, B:85:0x017f, B:86:0x01a1, B:88:0x01a4, B:74:0x012a, B:91:0x01d7, B:92:0x01de, B:53:0x00cf, B:54:0x00d2, B:48:0x00bb), top: B:103:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01a4 A[Catch: IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x004a, TryCatch #0 {IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x004a, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0036, B:13:0x003c, B:19:0x0054, B:21:0x0064, B:22:0x0066, B:24:0x0072, B:25:0x0075, B:27:0x007b, B:31:0x0085, B:36:0x0095, B:38:0x009d, B:39:0x00a1, B:41:0x00a7, B:46:0x00b4, B:49:0x00bf, B:60:0x00ea, B:62:0x00f0, B:64:0x00f6, B:89:0x01a6, B:69:0x0102, B:70:0x011d, B:71:0x011e, B:75:0x013b, B:77:0x0148, B:80:0x0151, B:82:0x0170, B:85:0x017f, B:86:0x01a1, B:88:0x01a4, B:74:0x012a, B:91:0x01d7, B:92:0x01de, B:53:0x00cf, B:54:0x00d2, B:48:0x00bb), top: B:103:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01d7 A[Catch: IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x004a, TryCatch #0 {IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x004a, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0036, B:13:0x003c, B:19:0x0054, B:21:0x0064, B:22:0x0066, B:24:0x0072, B:25:0x0075, B:27:0x007b, B:31:0x0085, B:36:0x0095, B:38:0x009d, B:39:0x00a1, B:41:0x00a7, B:46:0x00b4, B:49:0x00bf, B:60:0x00ea, B:62:0x00f0, B:64:0x00f6, B:89:0x01a6, B:69:0x0102, B:70:0x011d, B:71:0x011e, B:75:0x013b, B:77:0x0148, B:80:0x0151, B:82:0x0170, B:85:0x017f, B:86:0x01a1, B:88:0x01a4, B:74:0x012a, B:91:0x01d7, B:92:0x01de, B:53:0x00cf, B:54:0x00d2, B:48:0x00bb), top: B:103:0x0004 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:74:0x012a, please report this as an issue */
    public static Date b(String str, ParsePosition parsePosition) throws ParseException {
        String str2;
        int i;
        int i2;
        int iA;
        int iA2;
        char cCharAt;
        String strSubstring;
        int length;
        TimeZone timeZone;
        char cCharAt2;
        int length2;
        try {
            int index = parsePosition.getIndex();
            int i3 = index + 4;
            int iA3 = a(str, index, i3);
            if (c(str, i3, '-')) {
                i3 = index + 5;
            }
            int i4 = i3 + 2;
            int iA4 = a(str, i3, i4);
            if (c(str, i4, '-')) {
                i4 = i3 + 3;
            }
            int i5 = i4 + 2;
            int iA5 = a(str, i4, i5);
            boolean zC = c(str, i5, 'T');
            if (!zC && str.length() <= i5) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(iA3, iA4 - 1, iA5);
                parsePosition.setIndex(i5);
                return gregorianCalendar.getTime();
            }
            if (zC) {
                int i6 = i4 + 5;
                int iA6 = a(str, i4 + 3, i6);
                if (c(str, i6, ':')) {
                    i6 = i4 + 6;
                }
                int i7 = i6 + 2;
                int iA7 = a(str, i6, i7);
                if (c(str, i7, ':')) {
                    i7 = i6 + 3;
                }
                if (str.length() <= i7 || (cCharAt2 = str.charAt(i7)) == 'Z' || cCharAt2 == '+' || cCharAt2 == '-') {
                    i5 = i7;
                    i = iA6;
                    i2 = iA7;
                } else {
                    int i8 = i7 + 2;
                    iA2 = a(str, i7, i8);
                    if (iA2 > 59 && iA2 < 63) {
                        iA2 = 59;
                    }
                    if (c(str, i8, JwtParser.SEPARATOR_CHAR)) {
                        int i9 = i7 + 3;
                        int i10 = i7 + 4;
                        while (true) {
                            if (i10 >= str.length()) {
                                length2 = str.length();
                                break;
                            }
                            char cCharAt3 = str.charAt(i10);
                            if (cCharAt3 >= '0' && cCharAt3 <= '9') {
                                i10++;
                            }
                            length2 = i10;
                            break;
                        }
                        int iMin = Math.min(length2, i7 + 6);
                        iA = a(str, i9, iMin);
                        int i11 = iMin - i9;
                        if (i11 == 1) {
                            iA *= 100;
                        } else if (i11 == 2) {
                            iA *= 10;
                        }
                        i = iA6;
                        i5 = length2;
                        i2 = iA7;
                    } else {
                        i = iA6;
                        i5 = i8;
                        i2 = iA7;
                        iA = 0;
                    }
                }
                if (str.length() > i5) {
                    throw new IllegalArgumentException("No time zone indicator");
                }
                cCharAt = str.charAt(i5);
                if (cCharAt == 'Z') {
                    timeZone = a;
                    length = i5 + 1;
                } else {
                    if (cCharAt != '+' && cCharAt != '-') {
                        throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt + "'");
                    }
                    strSubstring = str.substring(i5);
                    if (strSubstring.length() >= 5) {
                        strSubstring = strSubstring + "00";
                    }
                    length = i5 + strSubstring.length();
                    if (!"+0000".equals(strSubstring) || "+00:00".equals(strSubstring)) {
                        timeZone = a;
                    } else {
                        String str3 = "GMT" + strSubstring;
                        TimeZone timeZone2 = TimeZone.getTimeZone(str3);
                        String id = timeZone2.getID();
                        if (!id.equals(str3) && !id.replace(":", Utils.Str.EMPTY_STRING).equals(str3)) {
                            throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str3 + " given, resolves to " + timeZone2.getID());
                        }
                        timeZone = timeZone2;
                    }
                }
                GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
                gregorianCalendar2.setLenient(false);
                gregorianCalendar2.set(1, iA3);
                gregorianCalendar2.set(2, iA4 - 1);
                gregorianCalendar2.set(5, iA5);
                gregorianCalendar2.set(11, i);
                gregorianCalendar2.set(12, i2);
                gregorianCalendar2.set(13, iA2);
                gregorianCalendar2.set(14, iA);
                parsePosition.setIndex(length);
                return gregorianCalendar2.getTime();
            }
            i = 0;
            i2 = 0;
            iA = 0;
            iA2 = 0;
            if (str.length() > i5) {
                throw new IllegalArgumentException("No time zone indicator");
            }
            cCharAt = str.charAt(i5);
            if (cCharAt == 'Z') {
                timeZone = a;
                length = i5 + 1;
            } else {
                if (cCharAt != '+') {
                    throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt + "'");
                }
                strSubstring = str.substring(i5);
                if (strSubstring.length() >= 5) {
                    strSubstring = strSubstring + "00";
                }
                length = i5 + strSubstring.length();
                if ("+0000".equals(strSubstring)) {
                    timeZone = a;
                } else {
                    timeZone = a;
                }
            }
            GregorianCalendar gregorianCalendar3 = new GregorianCalendar(timeZone);
            gregorianCalendar3.setLenient(false);
            gregorianCalendar3.set(1, iA3);
            gregorianCalendar3.set(2, iA4 - 1);
            gregorianCalendar3.set(5, iA5);
            gregorianCalendar3.set(11, i);
            gregorianCalendar3.set(12, i2);
            gregorianCalendar3.set(13, iA2);
            gregorianCalendar3.set(14, iA);
            parsePosition.setIndex(length);
            return gregorianCalendar3.getTime();
        } catch (IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException e) {
            if (str == null) {
                str2 = null;
            } else {
                str2 = "\"" + str + '\"';
            }
            String message = e.getMessage();
            if (message == null || message.isEmpty()) {
                message = "(" + e.getClass().getName() + ")";
            }
            ParseException parseException = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException.initCause(e);
            throw parseException;
        }
    }

    public static boolean c(String str, int i, char c) {
        return i < str.length() && str.charAt(i) == c;
    }
}
