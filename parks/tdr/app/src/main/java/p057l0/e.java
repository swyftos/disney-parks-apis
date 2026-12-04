package p057l0;

import java.util.Locale;

/* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p057l0.d f18028a = new C0189e(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p057l0.d f18029b = new C0189e(null, true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p057l0.d f18030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p057l0.d f18031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p057l0.d f18032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p057l0.d f18033f;

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static class a implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final a f18034b = new a(true);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f18035a;

        private a(boolean z4) {
            this.f18035a = z4;
        }

        @Override // l0.e.c
        public int a(CharSequence charSequence, int i5, int i6) {
            int i7 = i6 + i5;
            boolean z4 = false;
            while (i5 < i7) {
                int iA = e.a(Character.getDirectionality(charSequence.charAt(i5)));
                if (iA != 0) {
                    if (iA != 1) {
                        continue;
                    } else if (!this.f18035a) {
                        return 1;
                    }
                    i5++;
                    z4 = z4;
                } else if (this.f18035a) {
                    return 0;
                }
                z4 = true;
                i5++;
                z4 = z4;
            }
            if (z4) {
                return this.f18035a ? 1 : 0;
            }
            return 2;
        }
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f18036a = new b();

        private b() {
        }

        @Override // l0.e.c
        public int a(CharSequence charSequence, int i5, int i6) {
            int i7 = i6 + i5;
            int iB = 2;
            while (i5 < i7 && iB == 2) {
                iB = e.b(Character.getDirectionality(charSequence.charAt(i5)));
                i5++;
            }
            return iB;
        }
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private interface c {
        int a(CharSequence charSequence, int i5, int i6);
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static abstract class d implements p057l0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f18037a;

        d(c cVar) {
            this.f18037a = cVar;
        }

        private boolean c(CharSequence charSequence, int i5, int i6) {
            int iA = this.f18037a.a(charSequence, i5, i6);
            if (iA == 0) {
                return true;
            }
            if (iA != 1) {
                return b();
            }
            return false;
        }

        @Override // p057l0.d
        public boolean a(CharSequence charSequence, int i5, int i6) {
            if (charSequence == null || i5 < 0 || i6 < 0 || charSequence.length() - i6 < i5) {
                throw new IllegalArgumentException();
            }
            return this.f18037a == null ? b() : c(charSequence, i5, i6);
        }

        protected abstract boolean b();
    }

    /* JADX INFO: renamed from: l0.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static class C0189e extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f18038b;

        C0189e(c cVar, boolean z4) {
            super(cVar);
            this.f18038b = z4;
        }

        @Override // l0.e.d
        protected boolean b() {
            return this.f18038b;
        }
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static class f extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final f f18039b = new f();

        f() {
            super(null);
        }

        @Override // l0.e.d
        protected boolean b() {
            return p057l0.f.a(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f18036a;
        f18030c = new C0189e(bVar, false);
        f18031d = new C0189e(bVar, true);
        f18032e = new C0189e(a.f18034b, false);
        f18033f = f.f18039b;
    }

    static int a(int i5) {
        if (i5 != 0) {
            return (i5 == 1 || i5 == 2) ? 0 : 2;
        }
        return 1;
    }

    static int b(int i5) {
        if (i5 != 0) {
            if (i5 == 1 || i5 == 2) {
                return 0;
            }
            switch (i5) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
