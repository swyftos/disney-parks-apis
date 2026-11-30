package v4;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v4.d f21889a = new C0276e(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final v4.d f21890b = new C0276e(null, true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final v4.d f21891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final v4.d f21892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final v4.d f21893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final v4.d f21894f;

    private static class a implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final a f21895b = new a(true);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f21896a;

        private a(boolean z5) {
            this.f21896a = z5;
        }

        @Override // v4.e.c
        public int a(CharSequence charSequence, int i6, int i7) {
            int i8 = i7 + i6;
            boolean z5 = false;
            while (i6 < i8) {
                int iA = e.a(Character.getDirectionality(charSequence.charAt(i6)));
                if (iA != 0) {
                    if (iA != 1) {
                        continue;
                    } else if (!this.f21896a) {
                        return 1;
                    }
                    i6++;
                    z5 = z5;
                } else if (this.f21896a) {
                    return 0;
                }
                z5 = true;
                i6++;
                z5 = z5;
            }
            if (z5) {
                return this.f21896a ? 1 : 0;
            }
            return 2;
        }
    }

    private static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f21897a = new b();

        private b() {
        }

        @Override // v4.e.c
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

    private static abstract class d implements v4.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f21898a;

        d(c cVar) {
            this.f21898a = cVar;
        }

        private boolean b(CharSequence charSequence, int i6, int i7) {
            int iA = this.f21898a.a(charSequence, i6, i7);
            if (iA == 0) {
                return true;
            }
            if (iA != 1) {
                return a();
            }
            return false;
        }

        protected abstract boolean a();

        @Override // v4.d
        public boolean isRtl(CharSequence charSequence, int i6, int i7) {
            if (charSequence == null || i6 < 0 || i7 < 0 || charSequence.length() - i7 < i6) {
                throw new IllegalArgumentException();
            }
            return this.f21898a == null ? a() : b(charSequence, i6, i7);
        }
    }

    /* JADX INFO: renamed from: v4.e$e, reason: collision with other inner class name */
    private static class C0276e extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f21899b;

        C0276e(c cVar, boolean z5) {
            super(cVar);
            this.f21899b = z5;
        }

        @Override // v4.e.d
        protected boolean a() {
            return this.f21899b;
        }
    }

    private static class f extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final f f21900b = new f();

        f() {
            super(null);
        }

        @Override // v4.e.d
        protected boolean a() {
            return v4.f.a(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f21897a;
        f21891c = new C0276e(bVar, false);
        f21892d = new C0276e(bVar, true);
        f21893e = new C0276e(a.f21895b, false);
        f21894f = f.f21900b;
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
