package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.error;

import android.content.Context;
import androidx.fragment.app.r;
import com.disney.wdpro.commerce_hybrid_ui.R;
import com.disney.wdpro.commerce_hybrid_ui.annual_passes.activities.APHybridActivity;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.dine.activities.DineHybridActivity;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.activities.EnchantingExtrasActivity;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.activities.TicketSalesHybridActivity;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.UniversalCheckoutActivity;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConfiguration;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.dialog.c;
import com.disney.wdpro.support.util.b;
import com.google.common.base.y;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0013J\r\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001f\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/error/UniversalCheckoutErrorBannerHelper;", "", "Landroidx/fragment/app/r;", "activity", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutConfiguration;", "configuration", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "globalResourceManager", "", "helpDeskPhoneNumber", "<init>", "(Landroidx/fragment/app/r;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutConfiguration;Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;Ljava/lang/String;)V", "message", "Landroid/content/Context;", "context", "getAccessibilityErrorPrefix", "(Ljava/lang/String;Landroid/content/Context;)Ljava/lang/String;", "", "showUnderAgeErrorBanner", "()V", "showCreateOrderErrorBanner", "showConnectivityErrorBanner", "showErrorBannerExitUC", "Landroidx/fragment/app/r;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutConfiguration;", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "Ljava/lang/String;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment;", "errorBannerFragment", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment;", "", "isErrorBannerDisplayed", "()Z", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UniversalCheckoutErrorBannerHelper {

    @NotNull
    private final r activity;

    @NotNull
    private final UniversalCheckoutConfiguration configuration;

    @Nullable
    private ErrorBannerFragment errorBannerFragment;

    @Nullable
    private final GlobalResourceManager globalResourceManager;

    @Nullable
    private final String helpDeskPhoneNumber;

    public UniversalCheckoutErrorBannerHelper(@NotNull r rVar, @NotNull UniversalCheckoutConfiguration universalCheckoutConfiguration, @Nullable GlobalResourceManager globalResourceManager, @Nullable String str) {
        Intrinsics.checkNotNullParameter(rVar, "activity");
        Intrinsics.checkNotNullParameter(universalCheckoutConfiguration, "configuration");
        this.activity = rVar;
        this.configuration = universalCheckoutConfiguration;
        this.globalResourceManager = globalResourceManager;
        this.helpDeskPhoneNumber = str;
    }

    private final String getAccessibilityErrorPrefix(String message, Context context) {
        String strE = y.e(message);
        if (b.r(context).u()) {
            strE = context.getString(R.string.accessibility_error) + " " + strE;
        }
        Intrinsics.checkNotNull(strE);
        return strE;
    }

    public final boolean isErrorBannerDisplayed() {
        ErrorBannerFragment errorBannerFragment = this.errorBannerFragment;
        if (errorBannerFragment == null) {
            return false;
        }
        Intrinsics.checkNotNull(errorBannerFragment);
        return errorBannerFragment.isVisible();
    }

    public final void showConnectivityErrorBanner() {
        if (isErrorBannerDisplayed()) {
            ErrorBannerFragment errorBannerFragment = this.errorBannerFragment;
            Intrinsics.checkNotNull(errorBannerFragment);
            errorBannerFragment.dismiss();
        }
        ErrorBannerFragment errorBannerFragmentF = c.j(this.activity).g().f();
        this.errorBannerFragment = errorBannerFragmentF;
        Intrinsics.checkNotNull(errorBannerFragmentF);
        errorBannerFragmentF.show(this.activity.getSupportFragmentManager(), this.activity.getLocalClassName());
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002c  */
    public final void showCreateOrderErrorBanner() {
        String helpDeskNumber;
        String hybridText;
        if (isErrorBannerDisplayed()) {
            return;
        }
        ErrorBannerFragment.d dVar = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.error.UniversalCheckoutErrorBannerHelper$showCreateOrderErrorBanner$errorBannerListener$1
            public void onErrorBannerDismiss(String tag) {
            }

            public void onErrorBannerRetry(String tag) {
            }
        };
        String str = this.helpDeskPhoneNumber;
        String strReplace$default = null;
        if (str == null || str.length() == 0) {
            r rVar = this.activity;
            if (rVar instanceof DineHybridActivity) {
                GlobalResourceManager globalResourceManager = this.globalResourceManager;
                if (globalResourceManager != null) {
                    helpDeskNumber = globalResourceManager.getHelpDeskNumber(CouchbaseResourceConstants.HelpDeskConstants.DINE);
                } else {
                    helpDeskNumber = null;
                }
            } else if ((rVar instanceof UniversalCheckoutActivity) || (rVar instanceof TicketSalesHybridActivity)) {
                GlobalResourceManager globalResourceManager2 = this.globalResourceManager;
                if (globalResourceManager2 != null) {
                    helpDeskNumber = globalResourceManager2.getHelpDeskNumber(CouchbaseResourceConstants.HelpDeskConstants.TICKETS);
                } else {
                    helpDeskNumber = null;
                }
            } else if (rVar instanceof APHybridActivity) {
                GlobalResourceManager globalResourceManager3 = this.globalResourceManager;
                if (globalResourceManager3 != null) {
                    helpDeskNumber = globalResourceManager3.getHelpDeskNumber(CouchbaseResourceConstants.HelpDeskConstants.ANNUAL_PASSES);
                } else {
                    helpDeskNumber = null;
                }
            } else if (rVar instanceof EnchantingExtrasActivity) {
                GlobalResourceManager globalResourceManager4 = this.globalResourceManager;
                if (globalResourceManager4 != null) {
                    helpDeskNumber = globalResourceManager4.getHelpDeskNumber("eec");
                } else {
                    helpDeskNumber = null;
                }
            } else {
                GlobalResourceManager globalResourceManager5 = this.globalResourceManager;
                if (globalResourceManager5 != null) {
                    helpDeskNumber = globalResourceManager5.getHelpDeskNumber(CouchbaseResourceConstants.HelpDeskConstants.TICKETS);
                } else {
                    helpDeskNumber = null;
                }
            }
        } else {
            helpDeskNumber = this.helpDeskPhoneNumber;
        }
        GlobalResourceManager globalResourceManager6 = this.globalResourceManager;
        if (globalResourceManager6 != null && (hybridText = globalResourceManager6.getHybridText(CouchbaseResourceConstants.HybridConstants.COMMON_ERROR_MESSAGE_WITH_PHONE_NUMBER)) != null) {
            if (helpDeskNumber == null) {
                helpDeskNumber = "";
            }
            strReplace$default = StringsKt.replace$default(hybridText, CommerceHybridConstants.HELP_DESK_NUMBER_KEY, helpDeskNumber, false, 4, (Object) null);
        }
        ErrorBannerFragment errorBannerFragmentF = c.g(getAccessibilityErrorPrefix(strReplace$default, this.activity), this.activity).g().c(dVar).f();
        this.errorBannerFragment = errorBannerFragmentF;
        Intrinsics.checkNotNull(errorBannerFragmentF);
        errorBannerFragmentF.show(this.activity.getSupportFragmentManager(), this.activity.getLocalClassName());
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002c  */
    public final void showErrorBannerExitUC() {
        String helpDeskNumber;
        String hybridText;
        if (isErrorBannerDisplayed()) {
            return;
        }
        ErrorBannerFragment.d dVar = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.error.UniversalCheckoutErrorBannerHelper$showErrorBannerExitUC$errorBannerListener$1
            public void onErrorBannerDismiss(String tag) {
                this.this$0.activity.finish();
            }

            public void onErrorBannerRetry(String tag) {
            }
        };
        String str = this.helpDeskPhoneNumber;
        String strReplace$default = null;
        if (str == null || str.length() == 0) {
            r rVar = this.activity;
            if (rVar instanceof DineHybridActivity) {
                GlobalResourceManager globalResourceManager = this.globalResourceManager;
                if (globalResourceManager != null) {
                    helpDeskNumber = globalResourceManager.getHelpDeskNumber(CouchbaseResourceConstants.HelpDeskConstants.DINE);
                } else {
                    helpDeskNumber = null;
                }
            } else if ((rVar instanceof UniversalCheckoutActivity) || (rVar instanceof TicketSalesHybridActivity)) {
                GlobalResourceManager globalResourceManager2 = this.globalResourceManager;
                if (globalResourceManager2 != null) {
                    helpDeskNumber = globalResourceManager2.getHelpDeskNumber(CouchbaseResourceConstants.HelpDeskConstants.TICKETS);
                } else {
                    helpDeskNumber = null;
                }
            } else if (rVar instanceof APHybridActivity) {
                GlobalResourceManager globalResourceManager3 = this.globalResourceManager;
                if (globalResourceManager3 != null) {
                    helpDeskNumber = globalResourceManager3.getHelpDeskNumber(CouchbaseResourceConstants.HelpDeskConstants.ANNUAL_PASSES);
                } else {
                    helpDeskNumber = null;
                }
            } else if (rVar instanceof EnchantingExtrasActivity) {
                GlobalResourceManager globalResourceManager4 = this.globalResourceManager;
                if (globalResourceManager4 != null) {
                    helpDeskNumber = globalResourceManager4.getHelpDeskNumber("eec");
                } else {
                    helpDeskNumber = null;
                }
            } else {
                GlobalResourceManager globalResourceManager5 = this.globalResourceManager;
                if (globalResourceManager5 != null) {
                    helpDeskNumber = globalResourceManager5.getHelpDeskNumber(CouchbaseResourceConstants.HelpDeskConstants.TICKETS);
                } else {
                    helpDeskNumber = null;
                }
            }
        } else {
            helpDeskNumber = this.helpDeskPhoneNumber;
        }
        GlobalResourceManager globalResourceManager6 = this.globalResourceManager;
        if (globalResourceManager6 != null && (hybridText = globalResourceManager6.getHybridText(CouchbaseResourceConstants.HybridConstants.COMMON_ERROR_MESSAGE_WITH_PHONE_NUMBER)) != null) {
            if (helpDeskNumber == null) {
                helpDeskNumber = "";
            }
            strReplace$default = StringsKt.replace$default(hybridText, CommerceHybridConstants.HELP_DESK_NUMBER_KEY, helpDeskNumber, false, 4, (Object) null);
        }
        ErrorBannerFragment errorBannerFragmentF = c.g(getAccessibilityErrorPrefix(strReplace$default, this.activity), this.activity).g().c(dVar).f();
        this.errorBannerFragment = errorBannerFragmentF;
        Intrinsics.checkNotNull(errorBannerFragmentF);
        errorBannerFragmentF.show(this.activity.getSupportFragmentManager(), this.activity.getLocalClassName());
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002c  */
    public final void showUnderAgeErrorBanner() {
        String helpDeskNumber;
        String hybridText;
        if (isErrorBannerDisplayed()) {
            return;
        }
        ErrorBannerFragment.d dVar = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.error.UniversalCheckoutErrorBannerHelper$showUnderAgeErrorBanner$errorBannerListener$1
            public void onErrorBannerDismiss(String tag) {
            }

            public void onErrorBannerRetry(String tag) {
            }
        };
        String str = this.helpDeskPhoneNumber;
        String strReplace$default = null;
        if (str == null || str.length() == 0) {
            r rVar = this.activity;
            if (rVar instanceof DineHybridActivity) {
                GlobalResourceManager globalResourceManager = this.globalResourceManager;
                if (globalResourceManager != null) {
                    helpDeskNumber = globalResourceManager.getHelpDeskNumber(CouchbaseResourceConstants.HelpDeskConstants.DINE);
                } else {
                    helpDeskNumber = null;
                }
            } else if ((rVar instanceof UniversalCheckoutActivity) || (rVar instanceof TicketSalesHybridActivity)) {
                GlobalResourceManager globalResourceManager2 = this.globalResourceManager;
                if (globalResourceManager2 != null) {
                    helpDeskNumber = globalResourceManager2.getHelpDeskNumber(CouchbaseResourceConstants.HelpDeskConstants.TICKETS);
                } else {
                    helpDeskNumber = null;
                }
            } else if (rVar instanceof APHybridActivity) {
                GlobalResourceManager globalResourceManager3 = this.globalResourceManager;
                if (globalResourceManager3 != null) {
                    helpDeskNumber = globalResourceManager3.getHelpDeskNumber(CouchbaseResourceConstants.HelpDeskConstants.ANNUAL_PASSES);
                } else {
                    helpDeskNumber = null;
                }
            } else if (rVar instanceof EnchantingExtrasActivity) {
                GlobalResourceManager globalResourceManager4 = this.globalResourceManager;
                if (globalResourceManager4 != null) {
                    helpDeskNumber = globalResourceManager4.getHelpDeskNumber("eec");
                } else {
                    helpDeskNumber = null;
                }
            } else {
                GlobalResourceManager globalResourceManager5 = this.globalResourceManager;
                if (globalResourceManager5 != null) {
                    helpDeskNumber = globalResourceManager5.getHelpDeskNumber(CouchbaseResourceConstants.HelpDeskConstants.TICKETS);
                } else {
                    helpDeskNumber = null;
                }
            }
        } else {
            helpDeskNumber = this.helpDeskPhoneNumber;
        }
        GlobalResourceManager globalResourceManager6 = this.globalResourceManager;
        if (globalResourceManager6 != null && (hybridText = globalResourceManager6.getHybridText(CouchbaseResourceConstants.HybridConstants.UNDERAGE_ERROR_MESSAGE)) != null) {
            if (helpDeskNumber == null) {
                helpDeskNumber = "";
            }
            strReplace$default = StringsKt.replace$default(hybridText, CommerceHybridConstants.HELP_DESK_NUMBER_KEY, helpDeskNumber, false, 4, (Object) null);
        }
        ErrorBannerFragment errorBannerFragmentF = c.g(getAccessibilityErrorPrefix(strReplace$default, this.activity), this.activity).g().c(dVar).f();
        this.errorBannerFragment = errorBannerFragmentF;
        Intrinsics.checkNotNull(errorBannerFragmentF);
        errorBannerFragmentF.show(this.activity.getSupportFragmentManager(), this.activity.getLocalClassName());
    }

    public /* synthetic */ UniversalCheckoutErrorBannerHelper(r rVar, UniversalCheckoutConfiguration universalCheckoutConfiguration, GlobalResourceManager globalResourceManager, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(rVar, universalCheckoutConfiguration, (i & 4) != 0 ? null : globalResourceManager, str);
    }
}
