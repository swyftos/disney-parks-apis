package jq0;

import com.inmobile.InMobileFailedException;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/inmobile/sse/utilities/CheckExistsReqDependencies;", "", "<init>", "()V", "", "checkSDKDependencies", "", "TAG", "Ljava/lang/String;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
public final class r1 {

    @NotNull
    public static final r1 a = new r1();

    @NotNull
    private static final String b;
    public static int c = 67;
    public static int d = 0;
    public static int e = 1;
    public static int f = 2;

    static {
        int iB = b();
        if ((iB * (e + iB)) % f != 0) {
            c = 19;
            d = b();
        }
        b = "CheckDependencies";
    }

    private r1() {
    }

    public static int b() {
        return 83;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    public final void a() throws InMobileFailedException {
        try {
            OkHttpClient.Companion companion = OkHttpClient.Companion;
            int i = c;
            int i2 = e;
            int i3 = (i + i2) * i;
            int i4 = f;
            if (i3 % i4 != d) {
                c = 14;
                d = 44;
            }
            int i5 = c;
            if (((i2 + i5) * i5) % i4 != d) {
                c = b();
                d = 33;
            }
        } catch (Exception e2) {
            LogInstrumentation.e(b, "Missing dependency: com.squareup.okhttp3:okhttp", e2);
            throw new InMobileFailedException("MISSING_DEPENDENCY_OKHTTP", "Missing dependency: com.squareup.okhttp3:okhttp");
        }
    }
}
