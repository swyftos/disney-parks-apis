package com.launchdarkly.sdk.android;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h1 {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[tf0.b.values().length];
            a = iArr;
            try {
                iArr[tf0.b.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[tf0.b.INFO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[tf0.b.WARN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[tf0.b.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final class b implements tf0.a, tf0.a.b {
        private final boolean a;

        b(boolean z) {
            this.a = z;
        }

        @Override // tf0.a
        public tf0.a.InterfaceC0199a a(String str) {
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

        @Override // tf0.a.InterfaceC0199a
        public boolean c(tf0.b bVar) {
            return true;
        }

        @Override // com.launchdarkly.sdk.android.u0.c
        protected void f(tf0.b bVar, String str) {
            yr0.a.b bVarB = yr0.a.b(this.a);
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

    public static tf0.a a() {
        return new b(true);
    }
}
