package com.launchdarkly.sdk.android;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract class u0 {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ff0.b.values().length];
            a = iArr;
            try {
                iArr[ff0.b.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ff0.b.INFO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ff0.b.WARN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ff0.b.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static final class b implements ff0.a {
        private final boolean a;

        @Instrumented
        private final class a extends c {
            public a(String str) {
                super(str);
            }

            private int g(ff0.b bVar) {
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

            @Override // ff0.a.InterfaceC0064a
            public boolean e(ff0.b bVar) {
                return b.this.a || Log.isLoggable(this.a, g(bVar));
            }

            @Override // com.launchdarkly.sdk.android.u0.c
            protected void f(ff0.b bVar, String str) {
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

        @Override // ff0.a
        public ff0.a.InterfaceC0064a a(String str) {
            return new a(str);
        }
    }

    static abstract class c implements ff0.a.InterfaceC0064a {
        protected final String a;

        public c(String str) {
            this.a = str;
        }

        @Override // ff0.a.InterfaceC0064a
        public void a(ff0.b bVar, String str, Object obj) {
            if (e(bVar)) {
                f(bVar, ff0.h.a(str, obj));
            }
        }

        @Override // ff0.a.InterfaceC0064a
        public void b(ff0.b bVar, Object obj) {
            if (e(bVar)) {
                f(bVar, obj == null ? null : obj.toString());
            }
        }

        @Override // ff0.a.InterfaceC0064a
        public void c(ff0.b bVar, String str, Object... objArr) {
            if (e(bVar)) {
                f(bVar, ff0.h.c(str, objArr));
            }
        }

        @Override // ff0.a.InterfaceC0064a
        public void d(ff0.b bVar, String str, Object obj, Object obj2) {
            if (e(bVar)) {
                f(bVar, ff0.h.b(str, obj, obj2));
            }
        }

        protected abstract void f(ff0.b bVar, String str);
    }

    public static ff0.a a() {
        return new b(false);
    }
}
