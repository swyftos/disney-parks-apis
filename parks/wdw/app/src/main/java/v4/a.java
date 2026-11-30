package v4;

import android.text.SpannableStringBuilder;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final d f21864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f21865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f21866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final a f21867g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final a f21868h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f21869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f21871c;

    /* JADX INFO: renamed from: v4.a$a, reason: collision with other inner class name */
    public static final class C0275a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f21872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f21873b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f21874c;

        public C0275a() {
            c(a.e(Locale.getDefault()));
        }

        private static a b(boolean z5) {
            return z5 ? a.f21868h : a.f21867g;
        }

        private void c(boolean z5) {
            this.f21872a = z5;
            this.f21874c = a.f21864d;
            this.f21873b = 2;
        }

        public a a() {
            return (this.f21873b == 2 && this.f21874c == a.f21864d) ? b(this.f21872a) : new a(this.f21872a, this.f21873b, this.f21874c);
        }
    }

    private static class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f21875f = new byte[1792];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CharSequence f21876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f21877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f21878c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f21879d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private char f21880e;

        static {
            for (int i6 = 0; i6 < 1792; i6++) {
                f21875f[i6] = Character.getDirectionality(i6);
            }
        }

        b(CharSequence charSequence, boolean z5) {
            this.f21876a = charSequence;
            this.f21877b = z5;
            this.f21878c = charSequence.length();
        }

        private static byte c(char c6) {
            return c6 < 1792 ? f21875f[c6] : Character.getDirectionality(c6);
        }

        private byte f() {
            char cCharAt;
            int i6 = this.f21879d;
            do {
                int i7 = this.f21879d;
                if (i7 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f21876a;
                int i8 = i7 - 1;
                this.f21879d = i8;
                cCharAt = charSequence.charAt(i8);
                this.f21880e = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.f21879d = i6;
            this.f21880e = ';';
            return (byte) 13;
        }

        private byte g() {
            char cCharAt;
            do {
                int i6 = this.f21879d;
                if (i6 >= this.f21878c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f21876a;
                this.f21879d = i6 + 1;
                cCharAt = charSequence.charAt(i6);
                this.f21880e = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        private byte h() {
            char cCharAt;
            int i6 = this.f21879d;
            while (true) {
                int i7 = this.f21879d;
                if (i7 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f21876a;
                int i8 = i7 - 1;
                this.f21879d = i8;
                char cCharAt2 = charSequence.charAt(i8);
                this.f21880e = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i9 = this.f21879d;
                        if (i9 <= 0) {
                            break;
                        }
                        CharSequence charSequence2 = this.f21876a;
                        int i10 = i9 - 1;
                        this.f21879d = i10;
                        cCharAt = charSequence2.charAt(i10);
                        this.f21880e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
            this.f21879d = i6;
            this.f21880e = '>';
            return (byte) 13;
        }

        private byte i() {
            char cCharAt;
            int i6 = this.f21879d;
            while (true) {
                int i7 = this.f21879d;
                if (i7 >= this.f21878c) {
                    this.f21879d = i6;
                    this.f21880e = '<';
                    return (byte) 13;
                }
                CharSequence charSequence = this.f21876a;
                this.f21879d = i7 + 1;
                char cCharAt2 = charSequence.charAt(i7);
                this.f21880e = cCharAt2;
                if (cCharAt2 == '>') {
                    return (byte) 12;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i8 = this.f21879d;
                        if (i8 >= this.f21878c) {
                            break;
                        }
                        CharSequence charSequence2 = this.f21876a;
                        this.f21879d = i8 + 1;
                        cCharAt = charSequence2.charAt(i8);
                        this.f21880e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
        }

        byte a() {
            char cCharAt = this.f21876a.charAt(this.f21879d - 1);
            this.f21880e = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f21876a, this.f21879d);
                this.f21879d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f21879d--;
            byte bC = c(this.f21880e);
            if (this.f21877b) {
                char c6 = this.f21880e;
                if (c6 == '>') {
                    return h();
                }
                if (c6 == ';') {
                    return f();
                }
            }
            return bC;
        }

        byte b() {
            char cCharAt = this.f21876a.charAt(this.f21879d);
            this.f21880e = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f21876a, this.f21879d);
                this.f21879d += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.f21879d++;
            byte bC = c(this.f21880e);
            if (this.f21877b) {
                char c6 = this.f21880e;
                if (c6 == '<') {
                    return i();
                }
                if (c6 == '&') {
                    return g();
                }
            }
            return bC;
        }

        int d() {
            this.f21879d = 0;
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            while (this.f21879d < this.f21878c && i6 == 0) {
                byte b6 = b();
                if (b6 != 0) {
                    if (b6 == 1 || b6 == 2) {
                        if (i8 == 0) {
                            return 1;
                        }
                    } else if (b6 != 9) {
                        switch (b6) {
                            case 14:
                            case 15:
                                i8++;
                                i7 = -1;
                                continue;
                            case 16:
                            case 17:
                                i8++;
                                i7 = 1;
                                continue;
                            case 18:
                                i8--;
                                i7 = 0;
                                continue;
                        }
                    }
                } else if (i8 == 0) {
                    return -1;
                }
                i6 = i8;
            }
            if (i6 == 0) {
                return 0;
            }
            if (i7 != 0) {
                return i7;
            }
            while (this.f21879d > 0) {
                switch (a()) {
                    case 14:
                    case 15:
                        if (i6 == i8) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i6 == i8) {
                            return 1;
                        }
                        break;
                    case 18:
                        i8++;
                        continue;
                    default:
                        continue;
                }
                i8--;
            }
            return 0;
        }

        int e() {
            this.f21879d = this.f21878c;
            int i6 = 0;
            while (true) {
                int i7 = i6;
                while (this.f21879d > 0) {
                    byte bA = a();
                    if (bA == 0) {
                        if (i6 == 0) {
                            return -1;
                        }
                        if (i7 == 0) {
                        }
                    } else if (bA == 1 || bA == 2) {
                        if (i6 == 0) {
                            return 1;
                        }
                        if (i7 == 0) {
                        }
                    } else if (bA != 9) {
                        switch (bA) {
                            case 14:
                            case 15:
                                if (i7 == i6) {
                                    return -1;
                                }
                                i6--;
                                break;
                            case 16:
                            case 17:
                                if (i7 == i6) {
                                    return 1;
                                }
                                i6--;
                                break;
                            case 18:
                                i6++;
                                break;
                            default:
                                if (i7 != 0) {
                                }
                                break;
                        }
                    } else {
                        continue;
                    }
                }
                return 0;
            }
        }
    }

    static {
        d dVar = e.f21891c;
        f21864d = dVar;
        f21865e = Character.toString((char) 8206);
        f21866f = Character.toString((char) 8207);
        f21867g = new a(false, 2, dVar);
        f21868h = new a(true, 2, dVar);
    }

    a(boolean z5, int i6, d dVar) {
        this.f21869a = z5;
        this.f21870b = i6;
        this.f21871c = dVar;
    }

    private static int a(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    private static int b(CharSequence charSequence) {
        return new b(charSequence, false).e();
    }

    public static a c() {
        return new C0275a().a();
    }

    static boolean e(Locale locale) {
        return f.a(locale) == 1;
    }

    private String f(CharSequence charSequence, d dVar) {
        boolean zIsRtl = dVar.isRtl(charSequence, 0, charSequence.length());
        if (!this.f21869a && (zIsRtl || b(charSequence) == 1)) {
            return f21865e;
        }
        if (this.f21869a) {
            return (!zIsRtl || b(charSequence) == -1) ? f21866f : "";
        }
        return "";
    }

    private String g(CharSequence charSequence, d dVar) {
        boolean zIsRtl = dVar.isRtl(charSequence, 0, charSequence.length());
        if (!this.f21869a && (zIsRtl || a(charSequence) == 1)) {
            return f21865e;
        }
        if (this.f21869a) {
            return (!zIsRtl || a(charSequence) == -1) ? f21866f : "";
        }
        return "";
    }

    public boolean d() {
        return (this.f21870b & 2) != 0;
    }

    public CharSequence h(CharSequence charSequence) {
        return i(charSequence, this.f21871c, true);
    }

    public CharSequence i(CharSequence charSequence, d dVar, boolean z5) {
        if (charSequence == null) {
            return null;
        }
        boolean zIsRtl = dVar.isRtl(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (d() && z5) {
            spannableStringBuilder.append((CharSequence) g(charSequence, zIsRtl ? e.f21890b : e.f21889a));
        }
        if (zIsRtl != this.f21869a) {
            spannableStringBuilder.append(zIsRtl ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z5) {
            spannableStringBuilder.append((CharSequence) f(charSequence, zIsRtl ? e.f21890b : e.f21889a));
        }
        return spannableStringBuilder;
    }

    public String j(String str) {
        return k(str, this.f21871c, true);
    }

    public String k(String str, d dVar, boolean z5) {
        if (str == null) {
            return null;
        }
        return i(str, dVar, z5).toString();
    }
}
