package com.snap.camerakit.internal;

import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class oa6 {
    public final String a;
    public final int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public char[] g;

    public oa6(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.a = name;
        this.b = name.length();
    }

    public final char a() {
        int i;
        int i2;
        int i3 = this.c + 1;
        this.c = i3;
        if (i3 == this.b) {
            throw new IllegalStateException("Unexpected end of DN: " + this.a);
        }
        char c = this.g[i3];
        if (c != ' ' && c != '%' && c != '\\' && c != '_' && c != '\"' && c != '#') {
            switch (c) {
                default:
                    switch (c) {
                        case n36.PUSH_CAMPAIGN_GROUPING_EVENT_FIELD_NUMBER /* 59 */:
                        case n36.PUSH_CAMPAIGN_NOTIFICATION_EVENT_FIELD_NUMBER /* 60 */:
                        case n36.SNAPCAMERA_SESSION_ACTION_FIELD_NUMBER /* 61 */:
                        case n36.SNAPCAMERA_LENS_ACTION_FIELD_NUMBER /* 62 */:
                            break;
                        default:
                            int iB = b(i3);
                            this.c++;
                            if (iB < 128) {
                                return (char) iB;
                            }
                            if (iB < 192 || iB > 247) {
                                return '?';
                            }
                            if (iB <= 223) {
                                i = iB & 31;
                                i2 = 1;
                            } else if (iB <= 239) {
                                i = iB & 15;
                                i2 = 2;
                            } else {
                                i = iB & 7;
                                i2 = 3;
                            }
                            for (int i4 = 0; i4 < i2; i4++) {
                                int i5 = this.c;
                                int i6 = i5 + 1;
                                this.c = i6;
                                if (i6 == this.b || this.g[i6] != '\\') {
                                    return '?';
                                }
                                int i7 = i5 + 2;
                                this.c = i7;
                                int iB2 = b(i7);
                                this.c++;
                                if ((iB2 & n36.BITMOJI_APP_FRIEND_PICKER_OPEN_FIELD_NUMBER) != 128) {
                                    return '?';
                                }
                                i = (i << 6) + (iB2 & 63);
                            }
                            return (char) i;
                    }
                case n36.STREAK_SERVER_EVENT_FIELD_NUMBER /* 42 */:
                case n36.PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 43 */:
                case n36.LENSSTUDIO_GIPHY_SEARCH_FIELD_NUMBER /* 44 */:
                    return c;
            }
        }
        return c;
    }

    public final int b(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        if (i4 >= this.b) {
            throw new IllegalStateException("Malformed DN: " + this.a);
        }
        char[] cArr = this.g;
        char c = cArr[i];
        if (c >= '0' && c <= '9') {
            i2 = c - '0';
        } else if (c >= 'a' && c <= 'f') {
            i2 = c - 'W';
        } else {
            if (c < 'A' || c > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.a);
            }
            i2 = c - '7';
        }
        char c2 = cArr[i4];
        if (c2 >= '0' && c2 <= '9') {
            i3 = c2 - '0';
        } else if (c2 >= 'a' && c2 <= 'f') {
            i3 = c2 - 'W';
        } else {
            if (c2 < 'A' || c2 > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.a);
            }
            i3 = c2 - '7';
        }
        return (i2 << 4) + i3;
    }

    public final String c() {
        int i;
        int i2;
        int i3;
        int i4;
        char c;
        char c2;
        char c3;
        int i5;
        int i6;
        char c4;
        char c5;
        while (true) {
            i = this.c;
            i2 = this.b;
            if (i >= i2 || this.g[i] != ' ') {
                break;
            }
            this.c = i + 1;
        }
        if (i == i2) {
            return null;
        }
        this.d = i;
        this.c = i + 1;
        while (true) {
            i3 = this.c;
            i4 = this.b;
            if (i3 >= i4 || (c5 = this.g[i3]) == '=' || c5 == ' ') {
                break;
            }
            this.c = i3 + 1;
        }
        if (i3 >= i4) {
            throw new IllegalStateException("Unexpected end of DN: " + this.a);
        }
        this.e = i3;
        if (this.g[i3] == ' ') {
            while (true) {
                i5 = this.c;
                i6 = this.b;
                if (i5 >= i6 || (c4 = this.g[i5]) == '=' || c4 != ' ') {
                    break;
                }
                this.c = i5 + 1;
            }
            if (this.g[i5] != '=' || i5 == i6) {
                throw new IllegalStateException("Unexpected end of DN: " + this.a);
            }
        }
        this.c++;
        while (true) {
            int i7 = this.c;
            if (i7 >= this.b || this.g[i7] != ' ') {
                break;
            }
            this.c = i7 + 1;
        }
        int i8 = this.e;
        int i9 = this.d;
        if (i8 - i9 > 4) {
            char[] cArr = this.g;
            if (cArr[i9 + 3] == '.' && (((c = cArr[i9]) == 'O' || c == 'o') && (((c2 = cArr[i9 + 1]) == 'I' || c2 == 'i') && ((c3 = cArr[i9 + 2]) == 'D' || c3 == 'd')))) {
                this.d = i9 + 4;
            }
        }
        char[] cArr2 = this.g;
        int i10 = this.d;
        return new String(cArr2, i10, i8 - i10);
    }
}
