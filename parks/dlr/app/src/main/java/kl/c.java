package kl;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.async_messaging.salesforce.SalesForceActivity;
import com.disney.wdpro.async_messaging.salesforce.s;
import com.disney.wdpro.commons.config.LiveConfigurations;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\f¨\u0006\r"}, d2 = {"Lkl/c;", "Lcom/disney/wdpro/commons/deeplink/b;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/commons/utils/a;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lcom/disney/wdpro/commons/utils/a;", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class c extends com.disney.wdpro.commons.deeplink.b {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final Context context;

    @NotNull
    private final LiveConfigurations liveConfigurations;

    public c(@NotNull Context context, @NotNull LiveConfigurations liveConfigurations, @NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        this.context = context;
        this.liveConfigurations = liveConfigurations;
        this.appVersionUtils = aVar;
        register(com.disney.wdpro.commons.deeplink.e.ASYNC_MESSAGING.getLink(), new Function1() { // from class: kl.b
            public final Object invoke(Object obj) {
                return c.c(this.a, (Uri) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry c(c cVar, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (!cVar.liveConfigurations.isAsyncMessagingEnabled(cVar.appVersionUtils)) {
            return null;
        }
        Intent intent = new Intent(cVar.context, (Class<?>) SalesForceActivity.class);
        String queryParameter = uri.getQueryParameter(s.EXTRA_PAGE_NAME);
        if (queryParameter != null) {
            intent.putExtra(s.EXTRA_PAGE_NAME, queryParameter);
        }
        return new IntentNavigationEntry.b(intent).withLoginCheck().m();
    }
}
