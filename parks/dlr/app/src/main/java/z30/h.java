package z30;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.disney.wdpro.httpclient.d0;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.w;
import com.disney.wdpro.park.a7;
import com.disney.wdpro.park.o0;
import h70.p;
import java.net.URL;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\t\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R#\u0010\u001b\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001e\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a¨\u0006!"}, d2 = {"Lz30/h;", "Lcom/disney/wdpro/httpclient/w;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/disney/wdpro/httpclient/d0;", "request", "", "intercept", "(Lcom/disney/wdpro/httpclient/d0;)V", "Lcom/disney/wdpro/httpclient/f0;", "response", "(Lcom/disney/wdpro/httpclient/f0;)V", "", "p0", "", "interceptResponse", "(I)Z", "shouldRetryRequest", "()Z", "", "kotlin.jvm.PlatformType", "appInstanceId$delegate", "Lkotlin/Lazy;", "e", "()Ljava/lang/String;", com.disney.wdpro.park.dashboard.utils.e.APP_INSTANCE_ID, "crossAppId$delegate", "f", "crossAppId", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h implements w {

    @NotNull
    public static final String APP_ID_HEADER_KEY = "X-App-Id";

    @NotNull
    public static final String CONVERSATION_ID_HEADER_KEY = "X-Conversation-Id";

    @NotNull
    public static final String CORRELATION_ID_HEADER_KEY = "X-Correlation-ID";

    @NotNull
    public static final String UNDEFINED_VERSION_NAME = "UNDEFINED";

    /* JADX INFO: renamed from: appInstanceId$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy appInstanceId;

    /* JADX INFO: renamed from: crossAppId$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy crossAppId;
    public static final int $stable = 8;

    public h(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.appInstanceId = LazyKt.lazy(new Function0() { // from class: z30.f
            public final Object invoke() {
                return h.c(context);
            }
        });
        this.crossAppId = LazyKt.lazy(new Function0() { // from class: z30.g
            public final Object invoke() {
                return h.d(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String c(Context context) {
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.park.ParkApplication");
        return ((o0) applicationContext).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String d(Context context) {
        PackageInfo packageInfo;
        String str;
        p applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.park.ParkApplication");
        p pVar = (o0) applicationContext;
        try {
            packageInfo = pVar.getPackageManager().getPackageInfo(pVar.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        if (packageInfo == null || (str = packageInfo.versionName) == null) {
            str = UNDEFINED_VERSION_NAME;
        }
        return context.getString(a7.format_cross_app_id, str);
    }

    private final String e() {
        return (String) this.appInstanceId.getValue();
    }

    private final String f() {
        return (String) this.crossAppId.getValue();
    }

    public void intercept(@NotNull d0<?> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        request.k(CORRELATION_ID_HEADER_KEY, String.valueOf(System.currentTimeMillis()));
        request.k(CONVERSATION_ID_HEADER_KEY, e());
        x30.a aVar = x30.a.INSTANCE;
        URL urlI = request.i();
        Intrinsics.checkNotNullExpressionValue(urlI, "getUrl(...)");
        if (aVar.b(urlI, aVar.a())) {
            return;
        }
        request.k(APP_ID_HEADER_KEY, f());
    }

    public boolean interceptResponse(int p0) {
        return false;
    }

    public boolean shouldRetryRequest() {
        return false;
    }

    public void intercept(@Nullable f0<?> response) {
    }
}
