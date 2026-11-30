package com.launchdarkly.sdk.android;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public abstract class u0 {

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

    static final class b implements le0.a {
        private final boolean a;

        @Instrumented
        private final class a extends c {
            public a(String str) {
                super(str);
            }

            private int g(le0.b bVar) {
                int i = a.a[bVar.ordinal()];
                if (i == 1) {
                    return 3;
                }
                if (i == 2) {
                    return 4;
                }
                if (i != 3) {
                    return i != 4 ? 2 : 6;
                }
                return 5;
            }

            @Override // le0.a.InterfaceC0087a
            public boolean c(le0.b bVar) {
                return b.this.a || Log.isLoggable(this.a, g(bVar));
            }

            @Override // com.launchdarkly.sdk.android.u0.c
            protected void f(le0.b bVar, String str) {
                int i = a.a[bVar.ordinal()];
                if (i == 1) {
                    LogInstrumentation.d(this.a, str);
                    return;
                }
                if (i == 2) {
                    LogInstrumentation.i(this.a, str);
                } else if (i == 3) {
                    LogInstrumentation.w(this.a, str);
                } else {
                    if (i != 4) {
                        return;
                    }
                    LogInstrumentation.e(this.a, str);
                }
            }
        }

        b(boolean z) {
            this.a = z;
        }

        @Override // le0.a
        public le0.a.InterfaceC0087a a(String str) {
            return new a(str);
        }
    }

    static abstract class c implements le0.a.InterfaceC0087a {
        protected final String a;

        public c(String str) {
            this.a = str;
        }

        @Override // le0.a.InterfaceC0087a
        public void a(le0.b bVar, String str, Object... objArr) {
            if (c(bVar)) {
                f(bVar, le0.h.c(str, objArr));
            }
        }

        @Override // le0.a.InterfaceC0087a
        public void b(le0.b bVar, String str, Object obj) {
            if (c(bVar)) {
                f(bVar, le0.h.a(str, obj));
            }
        }

        @Override // le0.a.InterfaceC0087a
        public void d(le0.b bVar, String str, Object obj, Object obj2) {
            if (c(bVar)) {
                f(bVar, le0.h.b(str, obj, obj2));
            }
        }

        @Override // le0.a.InterfaceC0087a
        public void e(le0.b bVar, Object obj) {
            if (c(bVar)) {
                f(bVar, obj == null ? null : obj.toString());
            }
        }

        protected abstract void f(le0.b bVar, String str);
    }

    public static le0.a a() {
        return new b(false);
    }
}
