package r4;

import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r4.d f21414a = new C0277e(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r4.d f21415b = new C0277e(null, true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r4.d f21416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r4.d f21417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r4.d f21418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final r4.d f21419f;

    private static class a implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final a f21420b = new a(true);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f21421a;

        private a(boolean z6) {
            this.f21421a = z6;
        }

        @Override // r4.e.c
        public int a(CharSequence charSequence, int i6, int i7) {
            int i8 = i7 + i6;
            boolean z6 = false;
            while (i6 < i8) {
                int iA = e.a(Character.getDirectionality(charSequence.charAt(i6)));
                if (iA != 0) {
                    if (iA != 1) {
                        continue;
                    } else if (!this.f21421a) {
                        return 1;
                    }
                    i6++;
                    z6 = z6;
                } else if (this.f21421a) {
                    return 0;
                }
                z6 = true;
                i6++;
                z6 = z6;
            }
            if (z6) {
                return this.f21421a ? 1 : 0;
            }
            return 2;
        }
    }

    private static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f21422a = new b();

        private b() {
        }

        @Override // r4.e.c
        public int a(CharSequence charSequence, int i6, int i7) {
            int i8 = i7 + i6;
            int iB = 2;
            while (i6 < i8 && iB == 2) {
                iB = e.b(Character.getDirectionality(charSequence.charAt(i6)));
                i6++;
            }
            return iB;
        }
    }

    private interface c {
        int a(CharSequence charSequence, int i6, int i7);
    }

    private static abstract class d implements r4.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f21423a;

        d(c cVar) {
            this.f21423a = cVar;
        }

        private boolean b(CharSequence charSequence, int i6, int i7) {
            int iA = this.f21423a.a(charSequence, i6, i7);
            if (iA == 0) {
                return true;
            }
            if (iA != 1) {
                return a();
            }
            return false;
        }

        protected abstract boolean a();

        @Override // r4.d
        public boolean isRtl(CharSequence charSequence, int i6, int i7) {
            if (charSequence == null || i6 < 0 || i7 < 0 || charSequence.length() - i7 < i6) {
                throw new IllegalArgumentException();
            }
            return this.f21423a == null ? a() : b(charSequence, i6, i7);
        }
    }

    /* JADX INFO: renamed from: r4.e$e, reason: collision with other inner class name */
    private static class C0277e extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f21424b;

        C0277e(c cVar, boolean z6) {
            super(cVar);
            this.f21424b = z6;
        }

        @Override // r4.e.d
        protected boolean a() {
            return this.f21424b;
        }
    }

    private static class f extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final f f21425b = new f();

        f() {
            super(null);
        }

        @Override // r4.e.d
        protected boolean a() {
            return r4.f.a(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f21422a;
        f21416c = new C0277e(bVar, false);
        f21417d = new C0277e(bVar, true);
        f21418e = new C0277e(a.f21420b, false);
        f21419f = f.f21425b;
    }

    static int a(int i6) {
        if (i6 != 0) {
            return (i6 == 1 || i6 == 2) ? 0 : 2;
        }
        return 1;
    }

    static int b(int i6) {
        if (i6 != 0) {
            if (i6 == 1 || i6 == 2) {
                return 0;
            }
            switch (i6) {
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
