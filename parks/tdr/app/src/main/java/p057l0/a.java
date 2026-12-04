package p057l0;

import android.text.SpannableStringBuilder;
import java.util.Locale;

/* JADX INFO: compiled from: BidiFormatter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final d f18003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f18004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f18005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final a f18006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final a f18007h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f18008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f18009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f18010c;

    /* JADX INFO: renamed from: l0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BidiFormatter.java */
    public static final class C0188a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f18011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f18012b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f18013c;

        public C0188a() {
            c(a.e(Locale.getDefault()));
        }

        private static a b(boolean z4) {
            return z4 ? a.f18007h : a.f18006g;
        }

        private void c(boolean z4) {
            this.f18011a = z4;
            this.f18013c = a.f18003d;
            this.f18012b = 2;
        }

        public a a() {
            return (this.f18012b == 2 && this.f18013c == a.f18003d) ? b(this.f18011a) : new a(this.f18011a, this.f18012b, this.f18013c);
        }
    }

    /* JADX INFO: compiled from: BidiFormatter.java */
    private static class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f18014f = new byte[1792];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CharSequence f18015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f18016b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f18017c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f18018d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private char f18019e;

        static {
            for (int i5 = 0; i5 < 1792; i5++) {
                f18014f[i5] = Character.getDirectionality(i5);
            }
        }

        b(CharSequence charSequence, boolean z4) {
            this.f18015a = charSequence;
            this.f18016b = z4;
            this.f18017c = charSequence.length();
        }

        private static byte c(char c5) {
            return c5 < 1792 ? f18014f[c5] : Character.getDirectionality(c5);
        }

        private byte f() {
            char cCharAt;
            int i5 = this.f18018d;
            do {
                int i6 = this.f18018d;
                if (i6 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f18015a;
                int i7 = i6 - 1;
                this.f18018d = i7;
                cCharAt = charSequence.charAt(i7);
                this.f18019e = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.f18018d = i5;
            this.f18019e = ';';
            return (byte) 13;
        }

        private byte g() {
            char cCharAt;
            do {
                int i5 = this.f18018d;
                if (i5 >= this.f18017c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f18015a;
                this.f18018d = i5 + 1;
                cCharAt = charSequence.charAt(i5);
                this.f18019e = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        private byte h() {
            char cCharAt;
            int i5 = this.f18018d;
            while (true) {
                int i6 = this.f18018d;
                if (i6 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f18015a;
                int i7 = i6 - 1;
                this.f18018d = i7;
                char cCharAt2 = charSequence.charAt(i7);
                this.f18019e = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i8 = this.f18018d;
                        if (i8 <= 0) {
                            break;
                        }
                        CharSequence charSequence2 = this.f18015a;
                        int i9 = i8 - 1;
                        this.f18018d = i9;
                        cCharAt = charSequence2.charAt(i9);
                        this.f18019e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
            this.f18018d = i5;
            this.f18019e = '>';
            return (byte) 13;
        }

        private byte i() {
            char cCharAt;
            int i5 = this.f18018d;
            while (true) {
                int i6 = this.f18018d;
                if (i6 >= this.f18017c) {
                    this.f18018d = i5;
                    this.f18019e = '<';
                    return (byte) 13;
                }
                CharSequence charSequence = this.f18015a;
                this.f18018d = i6 + 1;
                char cCharAt2 = charSequence.charAt(i6);
                this.f18019e = cCharAt2;
                if (cCharAt2 == '>') {
                    return (byte) 12;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i7 = this.f18018d;
                        if (i7 >= this.f18017c) {
                            break;
                        }
                        CharSequence charSequence2 = this.f18015a;
                        this.f18018d = i7 + 1;
                        cCharAt = charSequence2.charAt(i7);
                        this.f18019e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
        }

        byte a() {
            char cCharAt = this.f18015a.charAt(this.f18018d - 1);
            this.f18019e = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f18015a, this.f18018d);
                this.f18018d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f18018d--;
            byte bC = c(this.f18019e);
            if (this.f18016b) {
                char c5 = this.f18019e;
                if (c5 == '>') {
                    return h();
                }
                if (c5 == ';') {
                    return f();
                }
            }
            return bC;
        }

        byte b() {
            char cCharAt = this.f18015a.charAt(this.f18018d);
            this.f18019e = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f18015a, this.f18018d);
                this.f18018d += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.f18018d++;
            byte bC = c(this.f18019e);
            if (this.f18016b) {
                char c5 = this.f18019e;
                if (c5 == '<') {
                    return i();
                }
                if (c5 == '&') {
                    return g();
                }
            }
            return bC;
        }

        int d() {
            this.f18018d = 0;
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            while (this.f18018d < this.f18017c && i5 == 0) {
                byte b5 = b();
                if (b5 != 0) {
                    if (b5 == 1 || b5 == 2) {
                        if (i7 == 0) {
                            return 1;
                        }
                    } else if (b5 != 9) {
                        switch (b5) {
                            case 14:
                            case 15:
                                i7++;
                                i6 = -1;
                                continue;
                            case 16:
                            case 17:
                                i7++;
                                i6 = 1;
                                continue;
                            case 18:
                                i7--;
                                i6 = 0;
                                continue;
                        }
                    }
                } else if (i7 == 0) {
                    return -1;
                }
                i5 = i7;
            }
            if (i5 == 0) {
                return 0;
            }
            if (i6 != 0) {
                return i6;
            }
            while (this.f18018d > 0) {
                switch (a()) {
                    case 14:
                    case 15:
                        if (i5 == i7) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i5 == i7) {
                            return 1;
                        }
                        break;
                    case 18:
                        i7++;
                        continue;
                    default:
                        continue;
                }
                i7--;
            }
            return 0;
        }

        int e() {
            this.f18018d = this.f18017c;
            int i5 = 0;
            while (true) {
                int i6 = i5;
                while (this.f18018d > 0) {
                    byte bA = a();
                    if (bA == 0) {
                        if (i5 == 0) {
                            return -1;
                        }
                        if (i6 == 0) {
                        }
                    } else if (bA == 1 || bA == 2) {
                        if (i5 == 0) {
                            return 1;
                        }
                        if (i6 == 0) {
                        }
                    } else if (bA != 9) {
                        switch (bA) {
                            case 14:
                            case 15:
                                if (i6 == i5) {
                                    return -1;
                                }
                                i5--;
                                break;
                            case 16:
                            case 17:
                                if (i6 == i5) {
                                    return 1;
                                }
                                i5--;
                                break;
                            case 18:
                                i5++;
                                break;
                            default:
                                if (i6 != 0) {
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
        d dVar = e.f18030c;
        f18003d = dVar;
        f18004e = Character.toString((char) 8206);
        f18005f = Character.toString((char) 8207);
        f18006g = new a(false, 2, dVar);
        f18007h = new a(true, 2, dVar);
    }

    a(boolean z4, int i5, d dVar) {
        this.f18008a = z4;
        this.f18009b = i5;
        this.f18010c = dVar;
    }

    private static int a(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    private static int b(CharSequence charSequence) {
        return new b(charSequence, false).e();
    }

    public static a c() {
        return new C0188a().a();
    }

    static boolean e(Locale locale) {
        return f.a(locale) == 1;
    }

    private String f(CharSequence charSequence, d dVar) {
        boolean zA = dVar.a(charSequence, 0, charSequence.length());
        if (!this.f18008a && (zA || b(charSequence) == 1)) {
            return f18004e;
        }
        if (this.f18008a) {
            return (!zA || b(charSequence) == -1) ? f18005f : "";
        }
        return "";
    }

    private String g(CharSequence charSequence, d dVar) {
        boolean zA = dVar.a(charSequence, 0, charSequence.length());
        if (!this.f18008a && (zA || a(charSequence) == 1)) {
            return f18004e;
        }
        if (this.f18008a) {
            return (!zA || a(charSequence) == -1) ? f18005f : "";
        }
        return "";
    }

    public boolean d() {
        return (this.f18009b & 2) != 0;
    }

    public CharSequence h(CharSequence charSequence) {
        return i(charSequence, this.f18010c, true);
    }

    public CharSequence i(CharSequence charSequence, d dVar, boolean z4) {
        if (charSequence == null) {
            return null;
        }
        boolean zA = dVar.a(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (d() && z4) {
            spannableStringBuilder.append((CharSequence) g(charSequence, zA ? e.f18029b : e.f18028a));
        }
        if (zA != this.f18008a) {
            spannableStringBuilder.append(zA ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z4) {
            spannableStringBuilder.append((CharSequence) f(charSequence, zA ? e.f18029b : e.f18028a));
        }
        return spannableStringBuilder;
    }

    public String j(String str) {
        return k(str, this.f18010c, true);
    }

    public String k(String str, d dVar, boolean z4) {
        if (str == null) {
            return null;
        }
        return i(str, dVar, z4).toString();
    }
}
