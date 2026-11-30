package com.disney.wdpro.sag.util;

import androidx.fragment.app.r;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.find_merchandise.hybrid.FindMerchHybridPlugin;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jg\u0010\u0012\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013Jg\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u0015\u0010\u0016Jg\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/sag/util/BannerUtils;", "", "<init>", "()V", "Landroidx/fragment/app/r;", "activity", "", "title", "message", "", "autoDismissDelayTime", "Lcom/disney/wdpro/support/dialog/c$c;", "hierarchy", "Lkotlin/Function0;", "", "onRetry", "onDismiss", "Lcom/disney/wdpro/support/dialog/c$b;", "getBannerBuilder", "(Landroidx/fragment/app/r;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/disney/wdpro/support/dialog/c$c;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/support/dialog/c$b;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment;", "showBanner", "(Landroidx/fragment/app/r;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/disney/wdpro/support/dialog/c$c;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/support/dialog/ErrorBannerFragment;", FindMerchHybridPlugin.KEY_NAME_SHOW_ERROR_BANNER, "(Landroidx/fragment/app/r;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/disney/wdpro/support/dialog/c$c;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class BannerUtils {
    public static final int $stable = 0;

    @NotNull
    public static final BannerUtils INSTANCE = new BannerUtils();

    private BannerUtils() {
    }

    private final com.disney.wdpro.support.dialog.c.b getBannerBuilder(r activity, String title, String message, Integer autoDismissDelayTime, com.disney.wdpro.support.dialog.c.c hierarchy, final Function0<Unit> onRetry, final Function0<Unit> onDismiss) {
        com.disney.wdpro.support.dialog.c.b bVar = new com.disney.wdpro.support.dialog.c.b(message, activity != null ? activity.getLocalClassName() : null, activity);
        if (title != null) {
            bVar.C(title);
        }
        if (onRetry != null) {
            bVar.B();
        }
        bVar.c(new ErrorBannerFragment.d() { // from class: com.disney.wdpro.sag.util.BannerUtils$getBannerBuilder$1$2
            public void onErrorBannerDismiss(String tag) {
                Function0<Unit> function0 = onDismiss;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            public void onErrorBannerRetry(String tag) {
                Function0<Unit> function0 = onRetry;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }).g().w(com.disney.wdpro.support.dialog.c.a.ERROR).x(hierarchy);
        if (autoDismissDelayTime != null) {
            bVar.e(autoDismissDelayTime.intValue());
        }
        return bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ com.disney.wdpro.support.dialog.c.b getBannerBuilder$default(BannerUtils bannerUtils, r rVar, String str, String str2, Integer num, com.disney.wdpro.support.dialog.c.c cVar, Function0 function0, Function0 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            cVar = com.disney.wdpro.support.dialog.c.c.SERVICE_ERROR;
        }
        if ((i & 32) != 0) {
            function0 = null;
        }
        if ((i & 64) != 0) {
            function1 = null;
        }
        return bannerUtils.getBannerBuilder(rVar, str, str2, num, cVar, function0, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ErrorBannerFragment showBanner$default(BannerUtils bannerUtils, r rVar, String str, String str2, Integer num, com.disney.wdpro.support.dialog.c.c cVar, Function0 function0, Function0 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            cVar = com.disney.wdpro.support.dialog.c.c.SERVICE_ERROR;
        }
        if ((i & 32) != 0) {
            function0 = null;
        }
        if ((i & 64) != 0) {
            function1 = null;
        }
        return bannerUtils.showBanner(rVar, str, str2, num, cVar, function0, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showErrorBanner$default(BannerUtils bannerUtils, r rVar, String str, String str2, Integer num, com.disney.wdpro.support.dialog.c.c cVar, Function0 function0, Function0 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        String str3 = str;
        Integer num2 = (i & 8) != 0 ? null : num;
        if ((i & 16) != 0) {
            cVar = com.disney.wdpro.support.dialog.c.c.SERVICE_ERROR;
        }
        bannerUtils.showErrorBanner(rVar, str3, str2, num2, cVar, (i & 32) != 0 ? null : function0, (i & 64) != 0 ? null : function1);
    }

    @Nullable
    public final ErrorBannerFragment showBanner(@Nullable r activity, @Nullable String title, @Nullable String message, @Nullable Integer autoDismissDelayTime, @NotNull com.disney.wdpro.support.dialog.c.c hierarchy, @Nullable Function0<Unit> onRetry, @Nullable Function0<Unit> onDismiss) {
        Intrinsics.checkNotNullParameter(hierarchy, "hierarchy");
        if (activity == null) {
            return null;
        }
        ErrorBannerFragment errorBannerFragment = ErrorBannerFragment.getInstance(getBannerBuilder(activity, title, message, autoDismissDelayTime, hierarchy, onRetry, onDismiss));
        errorBannerFragment.show(activity.getSupportFragmentManager(), activity.getLocalClassName());
        return errorBannerFragment;
    }

    public final void showErrorBanner(@Nullable r activity, @Nullable String title, @Nullable String message, @Nullable Integer autoDismissDelayTime, @NotNull com.disney.wdpro.support.dialog.c.c hierarchy, @Nullable Function0<Unit> onRetry, @Nullable Function0<Unit> onDismiss) {
        Intrinsics.checkNotNullParameter(hierarchy, "hierarchy");
        if (activity == null) {
            return;
        }
        com.disney.wdpro.support.dialog.c.n(getBannerBuilder(activity, title, message, autoDismissDelayTime, hierarchy, onRetry, onDismiss), activity.getSupportFragmentManager(), ScanAndGoConstants.INSTANCE.getERROR_BANNER_TAG());
    }
}
