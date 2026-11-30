package com.disney.wdpro.ma.detail.ui.detail.di;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commons.deeplink.a0;
import com.disney.wdpro.commons.deeplink.w;
import com.disney.wdpro.ma.detail.ui.common.MADetailConstants;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.MANonStandardPassDetailsActivity;
import com.disney.wdpro.ma.detail.ui.detail.standard.MAParkPassDetailsActivity;
import java.util.List;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/di/MADetailDeepLinkModule;", "", "<init>", "()V", "Landroid/net/Uri;", "uri", "", "", "getEntitlementIds", "(Landroid/net/Uri;)Ljava/util/List;", "Landroid/content/Context;", "context", "entitlementIds", "", "detailRequestCode", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getParkPassDetailsNavigationEntry", "(Landroid/content/Context;Ljava/util/List;I)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "completionDeepLink", "getNonStandardDetailsNavigationEntry", "(Landroid/content/Context;Ljava/util/List;ILjava/lang/String;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Lcom/disney/wdpro/commons/deeplink/a0;", "provideDetailDeepLinks$ma_detail_ui_release", "(Landroid/content/Context;)Lcom/disney/wdpro/commons/deeplink/a0;", "provideDetailDeepLinks", "Companion", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MADetailDeepLinkModule {

    @NotNull
    public static final String MA_DETAIL_REQUEST_CODE_KEY = "cancelRequestCode";

    private final List<String> getEntitlementIds(Uri uri) {
        String queryParameter = uri.getQueryParameter("entitlementIds");
        if (queryParameter == null) {
            queryParameter = "";
        }
        return StringsKt.split$default(queryParameter, new String[]{","}, false, 0, 6, (Object) null);
    }

    private final IntentNavigationEntry getNonStandardDetailsNavigationEntry(Context context, List<String> entitlementIds, int detailRequestCode, String completionDeepLink) {
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(MANonStandardPassDetailsActivity.INSTANCE.newInstance(context, entitlementIds, completionDeepLink)).w(d.FOUNDATION).withLoginCheck().v(detailRequestCode).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    private final IntentNavigationEntry getParkPassDetailsNavigationEntry(Context context, List<String> entitlementIds, int detailRequestCode) {
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(MAParkPassDetailsActivity.INSTANCE.newInstance(context, entitlementIds)).w(d.FOUNDATION).withLoginCheck().v(detailRequestCode).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDetailDeepLinks$lambda$0$0(MADetailDeepLinkModule mADetailDeepLinkModule, Context context, Uri uri) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(uri, "uri");
        List<String> entitlementIds = mADetailDeepLinkModule.getEntitlementIds(uri);
        String queryParameter = uri.getQueryParameter(MA_DETAIL_REQUEST_CODE_KEY);
        return mADetailDeepLinkModule.getParkPassDetailsNavigationEntry(context, entitlementIds, (queryParameter == null || (intOrNull = StringsKt.toIntOrNull(queryParameter)) == null) ? MADetailConstants.MA_DETAIL_REQUEST_CODE : intOrNull.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDetailDeepLinks$lambda$0$1(MADetailDeepLinkModule mADetailDeepLinkModule, Context context, Uri uri) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(uri, "uri");
        List<String> entitlementIds = mADetailDeepLinkModule.getEntitlementIds(uri);
        String queryParameter = uri.getQueryParameter(MA_DETAIL_REQUEST_CODE_KEY);
        return mADetailDeepLinkModule.getNonStandardDetailsNavigationEntry(context, entitlementIds, (queryParameter == null || (intOrNull = StringsKt.toIntOrNull(queryParameter)) == null) ? MADetailConstants.MA_DETAIL_REQUEST_CODE : intOrNull.intValue(), uri.getQueryParameter("completionDeepLink"));
    }

    @Singleton
    @NotNull
    public final a0 provideDetailDeepLinks$ma_detail_ui_release(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        bVar.register(w.PARK_PASS_DETAIL.getLink(), new Function1() { // from class: com.disney.wdpro.ma.detail.ui.detail.di.a
            public final Object invoke(Object obj) {
                return MADetailDeepLinkModule.provideDetailDeepLinks$lambda$0$0(this.a, context, (Uri) obj);
            }
        });
        bVar.register(w.NON_STANDARD_DETAIL.getLink(), new Function1() { // from class: com.disney.wdpro.ma.detail.ui.detail.di.b
            public final Object invoke(Object obj) {
                return MADetailDeepLinkModule.provideDetailDeepLinks$lambda$0$1(this.a, context, (Uri) obj);
            }
        });
        return bVar;
    }
}
