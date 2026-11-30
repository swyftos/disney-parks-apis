package g80;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.service.business.UserApiClientImpl;
import com.disney.wdpro.support.ftue.FtueActivity;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\b¨\u0006\t"}, d2 = {"Lg80/j;", "Lcom/disney/wdpro/commons/deeplink/b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "c", "()Lg80/j;", "Landroid/content/Context;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j extends com.disney.wdpro.commons.deeplink.b {
    private final Context context;

    public j(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry d(j jVar, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intent intent = new Intent(jVar.context, (Class<?>) FtueActivity.class);
        intent.setAction("ftue_start_lob");
        intent.putExtra(UserApiClientImpl.PARAM_EPC_FEATURE_KEY, uri.getQueryParameter(UserApiClientImpl.PARAM_EPC_FEATURE_KEY));
        String queryParameter = uri.getQueryParameter("success");
        if (queryParameter != null) {
            intent.putExtra("success", queryParameter);
        }
        String queryParameter2 = uri.getQueryParameter("ignoreOptionals");
        if (queryParameter2 != null) {
            Locale locale = Locale.US;
            Intrinsics.checkNotNullExpressionValue(locale, "US");
            String lowerCase = queryParameter2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            boolean z = true;
            if (!Intrinsics.areEqual(lowerCase, UserApiClientImpl.PARAM_EPC_ANDROID_DEFAULT_VALUE) && Intrinsics.areEqual(lowerCase, "false")) {
                z = false;
            }
            intent.putExtra("ignoreOptionals", z);
        }
        return new IntentNavigationEntry.b(intent).m();
    }

    public final j c() {
        register(com.disney.wdpro.commons.deeplink.p.FLOW.getLink(), new Function1() { // from class: g80.i
            public final Object invoke(Object obj) {
                return j.d(this.a, (Uri) obj);
            }
        });
        return this;
    }
}
