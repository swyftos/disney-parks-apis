package ld;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Instrumented
class a implements u {
    a() {
    }

    @Override // ld.u
    public void a(String str, String str2) {
        LogInstrumentation.d("AdobeExperienceSDK", str + " - " + str2);
    }

    @Override // ld.u
    public void b(String str, String str2) {
        LogInstrumentation.v("AdobeExperienceSDK", str + " - " + str2);
    }

    @Override // ld.u
    public void c(String str, String str2) {
        LogInstrumentation.e("AdobeExperienceSDK", str + " - " + str2);
    }

    @Override // ld.u
    public void d(String str, String str2) {
        LogInstrumentation.w("AdobeExperienceSDK", str + " - " + str2);
    }
}
