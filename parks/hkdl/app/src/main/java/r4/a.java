package r4;

import android.text.SpannableStringBuilder;
import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final d f21389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f21390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f21391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final a f21392g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final a f21393h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f21394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f21396c;

    /* JADX INFO: renamed from: r4.a$a, reason: collision with other inner class name */
    public static final class C0276a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f21397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f21398b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f21399c;

        public C0276a() {
            c(a.e(Locale.getDefault()));
        }

        private static a b(boolean z6) {
            return z6 ? a.f21393h : a.f21392g;
        }

        private void c(boolean z6) {
            this.f21397a = z6;
            this.f21399c = a.f21389d;
            this.f21398b = 2;
        }

        public a a() {
            return (this.f21398b == 2 && this.f21399c == a.f21389d) ? b(this.f21397a) : new a(this.f21397a, this.f21398b, this.f21399c);
        }
    }

    private static class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f21400f = new byte[1792];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CharSequence f21401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f21402b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f21403c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f21404d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private char f21405e;

        static {
            for (int i6 = 0; i6 < 1792; i6++) {
                f21400f[i6] = Character.getDirectionality(i6);
            }
        }

        b(CharSequence charSequence, boolean z6) {
            this.f21401a = charSequence;
            this.f21402b = z6;
            this.f21403c = charSequence.length();
        }

        private static byte c(char c7) {
            return c7 < 1792 ? f21400f[c7] : Character.getDirectionality(c7);
        }

        private byte f() {
            char cCharAt;
            int i6 = this.f21404d;
            do {
                int i7 = this.f21404d;
                if (i7 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f21401a;
                int i8 = i7 - 1;
                this.f21404d = i8;
                cCharAt = charSequence.charAt(i8);
                this.f21405e = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.f21404d = i6;
            this.f21405e = ';';
            return (byte) 13;
        }

        private byte g() {
            char cCharAt;
            do {
                int i6 = this.f21404d;
                if (i6 >= this.f21403c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f21401a;
                this.f21404d = i6 + 1;
                cCharAt = charSequence.charAt(i6);
                this.f21405e = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        private byte h() {
            char cCharAt;
            int i6 = this.f21404d;
            while (true) {
                int i7 = this.f21404d;
                if (i7 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f21401a;
                int i8 = i7 - 1;
                this.f21404d = i8;
                char cCharAt2 = charSequence.charAt(i8);
                this.f21405e = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i9 = this.f21404d;
                        if (i9 <= 0) {
                            break;
                        }
                        CharSequence charSequence2 = this.f21401a;
                        int i10 = i9 - 1;
                        this.f21404d = i10;
                        cCharAt = charSequence2.charAt(i10);
                        this.f21405e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
            this.f21404d = i6;
            this.f21405e = '>';
            return (byte) 13;
        }

        private byte i() {
            char cCharAt;
            int i6 = this.f21404d;
            while (true) {
                int i7 = this.f21404d;
                if (i7 >= this.f21403c) {
                    this.f21404d = i6;
                    this.f21405e = '<';
                    return (byte) 13;
                }
                CharSequence charSequence = this.f21401a;
                this.f21404d = i7 + 1;
                char cCharAt2 = charSequence.charAt(i7);
                this.f21405e = cCharAt2;
                if (cCharAt2 == '>') {
                    return (byte) 12;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i8 = this.f21404d;
                        if (i8 >= this.f21403c) {
                            break;
                        }
                        CharSequence charSequence2 = this.f21401a;
                        this.f21404d = i8 + 1;
                        cCharAt = charSequence2.charAt(i8);
                        this.f21405e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
        }

        byte a() {
            char cCharAt = this.f21401a.charAt(this.f21404d - 1);
            this.f21405e = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f21401a, this.f21404d);
                this.f21404d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f21404d--;
            byte bC = c(this.f21405e);
            if (this.f21402b) {
                char c7 = this.f21405e;
                if (c7 == '>') {
                    return h();
                }
                if (c7 == ';') {
                    return f();
                }
            }
            return bC;
        }

        byte b() {
            char cCharAt = this.f21401a.charAt(this.f21404d);
            this.f21405e = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f21401a, this.f21404d);
                this.f21404d += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.f21404d++;
            byte bC = c(this.f21405e);
            if (this.f21402b) {
                char c7 = this.f21405e;
                if (c7 == '<') {
                    return i();
                }
                if (c7 == '&') {
                    return g();
                }
            }
            return bC;
        }

        int d() {
            this.f21404d = 0;
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            while (this.f21404d < this.f21403c && i6 == 0) {
                byte b7 = b();
                if (b7 != 0) {
                    if (b7 == 1 || b7 == 2) {
                        if (i8 == 0) {
                            return 1;
                        }
                    } else if (b7 != 9) {
                        switch (b7) {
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
            while (this.f21404d > 0) {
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
            this.f21404d = this.f21403c;
            int i6 = 0;
            while (true) {
                int i7 = i6;
                while (this.f21404d > 0) {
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
        d dVar = e.f21416c;
        f21389d = dVar;
        f21390e = Character.toString((char) 8206);
        f21391f = Character.toString((char) 8207);
        f21392g = new a(false, 2, dVar);
        f21393h = new a(true, 2, dVar);
    }

    a(boolean z6, int i6, d dVar) {
        this.f21394a = z6;
        this.f21395b = i6;
        this.f21396c = dVar;
    }

    private static int a(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    private static int b(CharSequence charSequence) {
        return new b(charSequence, false).e();
    }

    public static a c() {
        return new C0276a().a();
    }

    static boolean e(Locale locale) {
        return f.a(locale) == 1;
    }

    private String f(CharSequence charSequence, d dVar) {
        boolean zIsRtl = dVar.isRtl(charSequence, 0, charSequence.length());
        if (!this.f21394a && (zIsRtl || b(charSequence) == 1)) {
            return f21390e;
        }
        if (this.f21394a) {
            return (!zIsRtl || b(charSequence) == -1) ? f21391f : "";
        }
        return "";
    }

    private String g(CharSequence charSequence, d dVar) {
        boolean zIsRtl = dVar.isRtl(charSequence, 0, charSequence.length());
        if (!this.f21394a && (zIsRtl || a(charSequence) == 1)) {
            return f21390e;
        }
        if (this.f21394a) {
            return (!zIsRtl || a(charSequence) == -1) ? f21391f : "";
        }
        return "";
    }

    public boolean d() {
        return (this.f21395b & 2) != 0;
    }

    public CharSequence h(CharSequence charSequence) {
        return i(charSequence, this.f21396c, true);
    }

    public CharSequence i(CharSequence charSequence, d dVar, boolean z6) {
        if (charSequence == null) {
            return null;
        }
        boolean zIsRtl = dVar.isRtl(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (d() && z6) {
            spannableStringBuilder.append((CharSequence) g(charSequence, zIsRtl ? e.f21415b : e.f21414a));
        }
        if (zIsRtl != this.f21394a) {
            spannableStringBuilder.append(zIsRtl ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z6) {
            spannableStringBuilder.append((CharSequence) f(charSequence, zIsRtl ? e.f21415b : e.f21414a));
        }
        return spannableStringBuilder;
    }

    public String j(String str) {
        return k(str, this.f21396c, true);
    }

    public String k(String str, d dVar, boolean z6) {
        if (str == null) {
            return null;
        }
        return i(str, dVar, z6).toString();
    }
}
