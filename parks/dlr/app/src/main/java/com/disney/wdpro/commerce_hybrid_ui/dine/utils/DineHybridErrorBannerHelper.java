package com.disney.wdpro.commerce_hybrid_ui.dine.utils;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import com.disney.wdpro.commerce_hybrid_ui.R;
import com.disney.wdpro.commerce_hybrid_ui.common.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.google.common.base.y;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0018\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/dine/utils/DineHybridErrorBannerHelper;", "", "Landroidx/fragment/app/r;", "activity", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "globalResourceManager", "<init>", "(Landroidx/fragment/app/r;Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;)V", "", "message", "Landroid/content/Context;", "context", "getAccessibilityErrorPrefix", "(Ljava/lang/String;Landroid/content/Context;)Ljava/lang/String;", "", "showGenericErrorBanner", "()V", "showConnectivityErrorBanner", "Landroidx/fragment/app/r;", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment;", "errorBannerFragment", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment;", "", "isErrorBannerDisplayed", "()Z", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineHybridErrorBannerHelper {

    @NotNull
    private final r activity;
    private ErrorBannerFragment errorBannerFragment;

    @NotNull
    private final GlobalResourceManager globalResourceManager;

    public DineHybridErrorBannerHelper(@NotNull r rVar, @NotNull GlobalResourceManager globalResourceManager) {
        Intrinsics.checkNotNullParameter(rVar, "activity");
        Intrinsics.checkNotNullParameter(globalResourceManager, "globalResourceManager");
        this.activity = rVar;
        this.globalResourceManager = globalResourceManager;
    }

    private final String getAccessibilityErrorPrefix(String message, Context context) {
        String strE = y.e(message);
        if (com.disney.wdpro.support.util.b.r(context).u()) {
            strE = context.getString(R.string.accessibility_error) + " " + strE;
        }
        Intrinsics.checkNotNull(strE);
        return strE;
    }

    public final boolean isErrorBannerDisplayed() {
        Fragment fragment = this.errorBannerFragment;
        if (fragment == null) {
            return false;
        }
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorBannerFragment");
            fragment = null;
        }
        return fragment.isAdded();
    }

    public final void showConnectivityErrorBanner() {
        ErrorBannerFragment errorBannerFragment = null;
        if (isErrorBannerDisplayed()) {
            ErrorBannerFragment errorBannerFragment2 = this.errorBannerFragment;
            if (errorBannerFragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorBannerFragment");
                errorBannerFragment2 = null;
            }
            errorBannerFragment2.dismiss();
        }
        ErrorBannerFragment errorBannerFragmentF = com.disney.wdpro.support.dialog.c.j(this.activity).g().f();
        Intrinsics.checkNotNullExpressionValue(errorBannerFragmentF, "build(...)");
        this.errorBannerFragment = errorBannerFragmentF;
        if (errorBannerFragmentF == null) {
            try {
                Intrinsics.throwUninitializedPropertyAccessException("errorBannerFragment");
            } catch (IllegalStateException e) {
                e.printStackTrace();
                return;
            }
        } else {
            errorBannerFragment = errorBannerFragmentF;
        }
        errorBannerFragment.show(this.activity.getSupportFragmentManager(), this.activity.getLocalClassName());
    }

    public final void showGenericErrorBanner() {
        ErrorBannerFragment errorBannerFragment = null;
        if (isErrorBannerDisplayed()) {
            ErrorBannerFragment errorBannerFragment2 = this.errorBannerFragment;
            if (errorBannerFragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorBannerFragment");
                errorBannerFragment2 = null;
            }
            errorBannerFragment2.dismiss();
        }
        ErrorBannerFragment errorBannerFragmentF = com.disney.wdpro.support.dialog.c.g(getAccessibilityErrorPrefix(this.globalResourceManager.getHybridText(CouchbaseResourceConstants.HybridConstants.COMMON_ERROR_MESSAGE), this.activity), this.activity).g().c(new ErrorBannerFragment.d() { // from class: com.disney.wdpro.commerce_hybrid_ui.dine.utils.DineHybridErrorBannerHelper$showGenericErrorBanner$errorBannerListener$1
            public void onErrorBannerDismiss(String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                this.this$0.activity.finish();
            }

            public void onErrorBannerRetry(String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }
        }).f();
        Intrinsics.checkNotNullExpressionValue(errorBannerFragmentF, "build(...)");
        this.errorBannerFragment = errorBannerFragmentF;
        if (errorBannerFragmentF == null) {
            try {
                Intrinsics.throwUninitializedPropertyAccessException("errorBannerFragment");
            } catch (IllegalStateException e) {
                e.printStackTrace();
                return;
            }
        } else {
            errorBannerFragment = errorBannerFragmentF;
        }
        errorBannerFragment.show(this.activity.getSupportFragmentManager(), this.activity.getLocalClassName());
    }
}
