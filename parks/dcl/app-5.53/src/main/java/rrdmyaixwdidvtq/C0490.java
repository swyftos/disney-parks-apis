package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.inmobile.InMobileFailedException;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import okhttp3.OkHttpClient;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕϕϕϕΰΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/inmobile/sse/utilities/CheckExistsReqDependencies;", "", "()V", "TAG", "", "checkSDKDependencies", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final class C0490 {

    /* JADX INFO: renamed from: ф04440444ф0444фф, reason: contains not printable characters */
    public static int f1996044404440444 = 1;

    /* JADX INFO: renamed from: ф0444фф0444фф, reason: contains not printable characters */
    public static int f199704440444 = 67;

    /* JADX INFO: renamed from: фф0444ф0444фф, reason: contains not printable characters */
    public static int f199804440444 = 0;

    /* JADX INFO: renamed from: ффф04440444фф, reason: contains not printable characters */
    public static int f199904440444 = 2;

    /* JADX INFO: renamed from: Ѹ04780478Ѹ04780478Ѹ, reason: contains not printable characters */
    public static final C0490 f20000478047804780478 = new C0490();

    /* JADX INFO: renamed from: ѸѸѸ047804780478Ѹ, reason: contains not printable characters */
    private static final String f2001047804780478;

    static {
        int iM4004044404440444 = m4004044404440444();
        if ((iM4004044404440444 * (f1996044404440444 + iM4004044404440444)) % f199904440444 != 0) {
            f199704440444 = 19;
            f199804440444 = m4004044404440444();
        }
        f2001047804780478 = "CheckDependencies";
    }

    private C0490() {
    }

    /* JADX INFO: renamed from: ф0444ф04440444фф, reason: contains not printable characters */
    public static int m4004044404440444() {
        return 83;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: renamed from: Ѓ040304030403ЃЃЃ, reason: contains not printable characters */
    public final void m4005040304030403() throws InMobileFailedException {
        try {
            OkHttpClient.Companion companion = OkHttpClient.Companion;
            int i = f199704440444;
            int i2 = f1996044404440444;
            int i3 = (i + i2) * i;
            int i4 = f199904440444;
            if (i3 % i4 != f199804440444) {
                f199704440444 = 14;
                f199804440444 = 44;
            }
            int i5 = f199704440444;
            if (((i2 + i5) * i5) % i4 != f199804440444) {
                f199704440444 = m4004044404440444();
                f199804440444 = 33;
            }
        } catch (Exception e) {
            LogInstrumentation.e(f2001047804780478, "Missing dependency: com.squareup.okhttp3:okhttp", e);
            throw new InMobileFailedException("MISSING_DEPENDENCY_OKHTTP", "Missing dependency: com.squareup.okhttp3:okhttp");
        }
    }
}
