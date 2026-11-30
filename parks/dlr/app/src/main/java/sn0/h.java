package sn0;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Instrumented
final class h extends a {
    h() {
    }

    @Override // sn0.f
    public void a(String str, String str2, Object... objArr) {
        LogInstrumentation.i(str, g(str2, objArr));
    }

    @Override // sn0.f
    public void b(Throwable th, String str, String str2, Object... objArr) {
        LogInstrumentation.w(str, g(str2, objArr), th);
    }

    @Override // sn0.f
    public void c(String str, String str2, Object... objArr) {
        LogInstrumentation.d(str, g(str2, objArr));
    }

    @Override // sn0.f
    public void d(String str, String str2, Object... objArr) {
        LogInstrumentation.e(str, g(str2, objArr));
    }

    @Override // sn0.f
    public void e(String str, String str2, Object... objArr) {
        LogInstrumentation.w(str, g(str2, objArr));
    }

    @Override // sn0.f
    public void f(Throwable th, String str, String str2, Object... objArr) {
        LogInstrumentation.e(str, g(str2, objArr), th);
    }
}
