package f00;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lf00/p;", "", "<init>", "()V", "", "name", "detail", "", "a", "(Ljava/lang/String;Ljava/lang/String;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nWasabiFoodPodDebugLog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WasabiFoodPodDebugLog.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodDebugLog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n1#2:130\n*E\n"})
public final class p {
    public static final p INSTANCE = new p();
    public static final int $stable = 8;

    private p() {
    }

    @JvmStatic
    public static final void a(String name, String detail) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(detail, "detail");
        LogInstrumentation.d("WasabiFoodPodDbg", name + " | " + detail);
    }
}
