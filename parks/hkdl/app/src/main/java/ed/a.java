package ed;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
class a implements u {
    a() {
    }

    @Override // ed.u
    public void a(String str, String str2) {
        LogInstrumentation.d("AdobeExperienceSDK", str + " - " + str2);
    }

    @Override // ed.u
    public void b(String str, String str2) {
        LogInstrumentation.v("AdobeExperienceSDK", str + " - " + str2);
    }

    @Override // ed.u
    public void c(String str, String str2) {
        LogInstrumentation.e("AdobeExperienceSDK", str + " - " + str2);
    }

    @Override // ed.u
    public void d(String str, String str2) {
        LogInstrumentation.w("AdobeExperienceSDK", str + " - " + str2);
    }
}
