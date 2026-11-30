package com.launchdarkly.sdk.android;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public abstract class h1 {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[le0.b.values().length];
            a = iArr;
            try {
                iArr[le0.b.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[le0.b.INFO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[le0.b.WARN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[le0.b.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final class b implements le0.a, le0.a.b {
        private final boolean a;

        b(boolean z) {
            this.a = z;
        }

        @Override // le0.a
        public le0.a.InterfaceC0087a a(String str) {
            return new c(str, this.a);
        }
    }

    private static final class c extends u0.c {
        private static final AtomicBoolean b = new AtomicBoolean(false);

        c(String str, boolean z) {
            super(str);
            if (z) {
                b.getAndSet(true);
            }
        }

        @Override // le0.a.InterfaceC0087a
        public boolean c(le0.b bVar) {
            return true;
        }

        @Override // com.launchdarkly.sdk.android.u0.c
        protected void f(le0.b bVar, String str) {
            lq0.a.b bVarB = lq0.a.b(this.a);
            int i = a.a[bVar.ordinal()];
            if (i == 1) {
                bVarB.a(str, new Object[0]);
                return;
            }
            if (i == 2) {
                bVarB.d(str, new Object[0]);
            } else if (i == 3) {
                bVarB.e(str, new Object[0]);
            } else {
                if (i != 4) {
                    return;
                }
                bVarB.b(str, new Object[0]);
            }
        }
    }

    public static le0.a a() {
        return new b(true);
    }
}
