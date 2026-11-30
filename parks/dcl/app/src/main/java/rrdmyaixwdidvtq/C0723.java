package rrdmyaixwdidvtq;

import com.inmobile.InMobileFailedException;
import com.inmobile.MMEConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import okhttp3.OkHttpClient;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕϕϕϕΰΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/inmobile/sse/utilities/CheckExistsReqDependencies;", "", "()V", "TAG", "", "checkSDKDependencies", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
public final class C0723 {

    /* JADX INFO: renamed from: ф04440444ф0444фф, reason: contains not printable characters */
    public static int f4659044404440444 = 1;

    /* JADX INFO: renamed from: ф0444фф0444фф, reason: contains not printable characters */
    public static int f466004440444 = 67;

    /* JADX INFO: renamed from: фф0444ф0444фф, reason: contains not printable characters */
    public static int f466104440444 = 0;

    /* JADX INFO: renamed from: ффф04440444фф, reason: contains not printable characters */
    public static int f466204440444 = 2;

    /* JADX INFO: renamed from: Ѹ04780478Ѹ04780478Ѹ, reason: contains not printable characters */
    public static final C0723 f46630478047804780478 = new C0723();

    /* JADX INFO: renamed from: ѸѸѸ047804780478Ѹ, reason: contains not printable characters */
    private static final String f4664047804780478;

    static {
        int iM11334044404440444 = m11334044404440444();
        if ((iM11334044404440444 * (f4659044404440444 + iM11334044404440444)) % f466204440444 != 0) {
            f466004440444 = 19;
            f466104440444 = m11334044404440444();
        }
        f4664047804780478 = "CheckDependencies";
    }

    private C0723() {
    }

    /* JADX INFO: renamed from: ф0444ф04440444фф, reason: contains not printable characters */
    public static int m11334044404440444() {
        return 83;
    }

    /* JADX INFO: renamed from: Ѓ040304030403ЃЃЃ, reason: contains not printable characters */
    public final void m11335040304030403() {
        try {
            OkHttpClient.Companion companion = OkHttpClient.INSTANCE;
            int i = f466004440444;
            int i2 = f4659044404440444;
            int i3 = (i + i2) * i;
            int i4 = f466204440444;
            if (i3 % i4 != f466104440444) {
                f466004440444 = 14;
                f466104440444 = 44;
            }
            int i5 = f466004440444;
            if (((i2 + i5) * i5) % i4 != f466104440444) {
                f466004440444 = m11334044404440444();
                f466104440444 = 33;
            }
        } catch (Exception e) {
            LogInstrumentation.e(f4664047804780478, "Missing dependency: com.squareup.okhttp3:okhttp", e);
            throw new InMobileFailedException(MMEConstants.MISSING_DEPENDENCY_OKHTTP, "Missing dependency: com.squareup.okhttp3:okhttp");
        }
    }
}
