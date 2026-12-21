package p132k0;

import java.util.Locale;

/* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p132k0.d f46990a = new C0435e(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p132k0.d f46991b = new C0435e(null, true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p132k0.d f46992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p132k0.d f46993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p132k0.d f46994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p132k0.d f46995f;

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static class a implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final a f46996b = new a(true);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f46997a;

        private a(boolean z10) {
            this.f46997a = z10;
        }

        @Override // k0.e.c
        public int a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            boolean z10 = false;
            while (i10 < i12) {
                int iA = e.a(Character.getDirectionality(charSequence.charAt(i10)));
                if (iA != 0) {
                    if (iA != 1) {
                        continue;
                    } else if (!this.f46997a) {
                        return 1;
                    }
                    i10++;
                    z10 = z10;
                } else if (this.f46997a) {
                    return 0;
                }
                z10 = true;
                i10++;
                z10 = z10;
            }
            if (z10) {
                return this.f46997a ? 1 : 0;
            }
            return 2;
        }
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f46998a = new b();

        private b() {
        }

        @Override // k0.e.c
        public int a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            int iB = 2;
            while (i10 < i12 && iB == 2) {
                iB = e.b(Character.getDirectionality(charSequence.charAt(i10)));
                i10++;
            }
            return iB;
        }
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private interface c {
        int a(CharSequence charSequence, int i10, int i11);
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static abstract class d implements p132k0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f46999a;

        d(c cVar) {
            this.f46999a = cVar;
        }

        private boolean c(CharSequence charSequence, int i10, int i11) {
            int iA = this.f46999a.a(charSequence, i10, i11);
            if (iA == 0) {
                return true;
            }
            if (iA != 1) {
                return b();
            }
            return false;
        }

        @Override // p132k0.d
        public boolean a(CharSequence charSequence, int i10, int i11) {
            if (charSequence == null || i10 < 0 || i11 < 0 || charSequence.length() - i11 < i10) {
                throw new IllegalArgumentException();
            }
            return this.f46999a == null ? b() : c(charSequence, i10, i11);
        }

        protected abstract boolean b();
    }

    /* JADX INFO: renamed from: k0.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static class C0435e extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f47000b;

        C0435e(c cVar, boolean z10) {
            super(cVar);
            this.f47000b = z10;
        }

        @Override // k0.e.d
        protected boolean b() {
            return this.f47000b;
        }
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static class f extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final f f47001b = new f();

        f() {
            super(null);
        }

        @Override // k0.e.d
        protected boolean b() {
            return p132k0.f.a(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f46998a;
        f46992c = new C0435e(bVar, false);
        f46993d = new C0435e(bVar, true);
        f46994e = new C0435e(a.f46996b, false);
        f46995f = f.f47001b;
    }

    static int a(int i10) {
        if (i10 != 0) {
            return (i10 == 1 || i10 == 2) ? 0 : 2;
        }
        return 1;
    }

    static int b(int i10) {
        if (i10 != 0) {
            if (i10 == 1 || i10 == 2) {
                return 0;
            }
            switch (i10) {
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
