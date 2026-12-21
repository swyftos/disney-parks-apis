package p132k0;

import android.text.SpannableStringBuilder;
import java.util.Locale;

/* JADX INFO: compiled from: BidiFormatter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final d f46965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f46966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f46967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final a f46968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final a f46969h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f46970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f46971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f46972c;

    /* JADX INFO: renamed from: k0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BidiFormatter.java */
    public static final class C0434a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f46973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f46974b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f46975c;

        public C0434a() {
            c(a.e(Locale.getDefault()));
        }

        private static a b(boolean z10) {
            return z10 ? a.f46969h : a.f46968g;
        }

        private void c(boolean z10) {
            this.f46973a = z10;
            this.f46975c = a.f46965d;
            this.f46974b = 2;
        }

        public a a() {
            return (this.f46974b == 2 && this.f46975c == a.f46965d) ? b(this.f46973a) : new a(this.f46973a, this.f46974b, this.f46975c);
        }
    }

    /* JADX INFO: compiled from: BidiFormatter.java */
    private static class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f46976f = new byte[1792];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CharSequence f46977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f46978b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f46979c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f46980d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private char f46981e;

        static {
            for (int i10 = 0; i10 < 1792; i10++) {
                f46976f[i10] = Character.getDirectionality(i10);
            }
        }

        b(CharSequence charSequence, boolean z10) {
            this.f46977a = charSequence;
            this.f46978b = z10;
            this.f46979c = charSequence.length();
        }

        private static byte c(char c10) {
            return c10 < 1792 ? f46976f[c10] : Character.getDirectionality(c10);
        }

        private byte f() {
            char cCharAt;
            int i10 = this.f46980d;
            do {
                int i11 = this.f46980d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f46977a;
                int i12 = i11 - 1;
                this.f46980d = i12;
                cCharAt = charSequence.charAt(i12);
                this.f46981e = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.f46980d = i10;
            this.f46981e = ';';
            return (byte) 13;
        }

        private byte g() {
            char cCharAt;
            do {
                int i10 = this.f46980d;
                if (i10 >= this.f46979c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f46977a;
                this.f46980d = i10 + 1;
                cCharAt = charSequence.charAt(i10);
                this.f46981e = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        private byte h() {
            char cCharAt;
            int i10 = this.f46980d;
            while (true) {
                int i11 = this.f46980d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f46977a;
                int i12 = i11 - 1;
                this.f46980d = i12;
                char cCharAt2 = charSequence.charAt(i12);
                this.f46981e = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i13 = this.f46980d;
                        if (i13 <= 0) {
                            break;
                        }
                        CharSequence charSequence2 = this.f46977a;
                        int i14 = i13 - 1;
                        this.f46980d = i14;
                        cCharAt = charSequence2.charAt(i14);
                        this.f46981e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
            this.f46980d = i10;
            this.f46981e = '>';
            return (byte) 13;
        }

        private byte i() {
            char cCharAt;
            int i10 = this.f46980d;
            while (true) {
                int i11 = this.f46980d;
                if (i11 >= this.f46979c) {
                    this.f46980d = i10;
                    this.f46981e = '<';
                    return (byte) 13;
                }
                CharSequence charSequence = this.f46977a;
                this.f46980d = i11 + 1;
                char cCharAt2 = charSequence.charAt(i11);
                this.f46981e = cCharAt2;
                if (cCharAt2 == '>') {
                    return (byte) 12;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i12 = this.f46980d;
                        if (i12 >= this.f46979c) {
                            break;
                        }
                        CharSequence charSequence2 = this.f46977a;
                        this.f46980d = i12 + 1;
                        cCharAt = charSequence2.charAt(i12);
                        this.f46981e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
        }

        byte a() {
            char cCharAt = this.f46977a.charAt(this.f46980d - 1);
            this.f46981e = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f46977a, this.f46980d);
                this.f46980d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f46980d--;
            byte bC = c(this.f46981e);
            if (this.f46978b) {
                char c10 = this.f46981e;
                if (c10 == '>') {
                    return h();
                }
                if (c10 == ';') {
                    return f();
                }
            }
            return bC;
        }

        byte b() {
            char cCharAt = this.f46977a.charAt(this.f46980d);
            this.f46981e = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f46977a, this.f46980d);
                this.f46980d += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.f46980d++;
            byte bC = c(this.f46981e);
            if (this.f46978b) {
                char c10 = this.f46981e;
                if (c10 == '<') {
                    return i();
                }
                if (c10 == '&') {
                    return g();
                }
            }
            return bC;
        }

        int d() {
            this.f46980d = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (this.f46980d < this.f46979c && i10 == 0) {
                byte b10 = b();
                if (b10 != 0) {
                    if (b10 == 1 || b10 == 2) {
                        if (i12 == 0) {
                            return 1;
                        }
                    } else if (b10 != 9) {
                        switch (b10) {
                            case 14:
                            case 15:
                                i12++;
                                i11 = -1;
                                continue;
                            case 16:
                            case 17:
                                i12++;
                                i11 = 1;
                                continue;
                            case 18:
                                i12--;
                                i11 = 0;
                                continue;
                        }
                    }
                } else if (i12 == 0) {
                    return -1;
                }
                i10 = i12;
            }
            if (i10 == 0) {
                return 0;
            }
            if (i11 != 0) {
                return i11;
            }
            while (this.f46980d > 0) {
                switch (a()) {
                    case 14:
                    case 15:
                        if (i10 == i12) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i10 == i12) {
                            return 1;
                        }
                        break;
                    case 18:
                        i12++;
                        continue;
                    default:
                        continue;
                }
                i12--;
            }
            return 0;
        }

        int e() {
            this.f46980d = this.f46979c;
            int i10 = 0;
            while (true) {
                int i11 = i10;
                while (this.f46980d > 0) {
                    byte bA = a();
                    if (bA == 0) {
                        if (i10 == 0) {
                            return -1;
                        }
                        if (i11 == 0) {
                        }
                    } else if (bA == 1 || bA == 2) {
                        if (i10 == 0) {
                            return 1;
                        }
                        if (i11 == 0) {
                        }
                    } else if (bA != 9) {
                        switch (bA) {
                            case 14:
                            case 15:
                                if (i11 == i10) {
                                    return -1;
                                }
                                i10--;
                                break;
                            case 16:
                            case 17:
                                if (i11 == i10) {
                                    return 1;
                                }
                                i10--;
                                break;
                            case 18:
                                i10++;
                                break;
                            default:
                                if (i11 != 0) {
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
        d dVar = e.f46992c;
        f46965d = dVar;
        f46966e = Character.toString((char) 8206);
        f46967f = Character.toString((char) 8207);
        f46968g = new a(false, 2, dVar);
        f46969h = new a(true, 2, dVar);
    }

    a(boolean z10, int i10, d dVar) {
        this.f46970a = z10;
        this.f46971b = i10;
        this.f46972c = dVar;
    }

    private static int a(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    private static int b(CharSequence charSequence) {
        return new b(charSequence, false).e();
    }

    public static a c() {
        return new C0434a().a();
    }

    static boolean e(Locale locale) {
        return f.a(locale) == 1;
    }

    private String f(CharSequence charSequence, d dVar) {
        boolean zA = dVar.a(charSequence, 0, charSequence.length());
        if (!this.f46970a && (zA || b(charSequence) == 1)) {
            return f46966e;
        }
        if (this.f46970a) {
            return (!zA || b(charSequence) == -1) ? f46967f : "";
        }
        return "";
    }

    private String g(CharSequence charSequence, d dVar) {
        boolean zA = dVar.a(charSequence, 0, charSequence.length());
        if (!this.f46970a && (zA || a(charSequence) == 1)) {
            return f46966e;
        }
        if (this.f46970a) {
            return (!zA || a(charSequence) == -1) ? f46967f : "";
        }
        return "";
    }

    public boolean d() {
        return (this.f46971b & 2) != 0;
    }

    public CharSequence h(CharSequence charSequence) {
        return i(charSequence, this.f46972c, true);
    }

    public CharSequence i(CharSequence charSequence, d dVar, boolean z10) {
        if (charSequence == null) {
            return null;
        }
        boolean zA = dVar.a(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (d() && z10) {
            spannableStringBuilder.append((CharSequence) g(charSequence, zA ? e.f46991b : e.f46990a));
        }
        if (zA != this.f46970a) {
            spannableStringBuilder.append(zA ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z10) {
            spannableStringBuilder.append((CharSequence) f(charSequence, zA ? e.f46991b : e.f46990a));
        }
        return spannableStringBuilder;
    }

    public String j(String str) {
        return k(str, this.f46972c, true);
    }

    public String k(String str, d dVar, boolean z10) {
        if (str == null) {
            return null;
        }
        return i(str, dVar, z10).toString();
    }
}
