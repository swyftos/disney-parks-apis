package com.disney.wdpro.eservices_ui.resort.ui.ctas;

import android.content.Context;
import com.disney.wdpro.aligator.DialogFragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAnalyticsUtils;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.f;
import com.disney.wdpro.support.views.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u001b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/CallResortCTA;", "Lcom/disney/wdpro/support/views/j;", "Landroid/content/Context;", "context", "", "callToBookPhoneNumber", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;", "resortAnalyticsUtils", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;)V", CallDialogFragment.PHONE_NUMBER_ARGS, "Lcom/disney/wdpro/aligator/NavigationEntry;", "getCallNavigationEntry", "(Ljava/lang/String;Landroid/content/Context;)Lcom/disney/wdpro/aligator/NavigationEntry;", "getNavigationEntry", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "", "iconStringResource", "()I", "textResource", "text", "(Landroid/content/Context;)Ljava/lang/String;", "Landroid/content/Context;", "Ljava/lang/String;", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CallResortCTA extends j {

    @Nullable
    private final String callToBookPhoneNumber;

    @NotNull
    private final Context context;

    @NotNull
    private final ResortAnalyticsUtils resortAnalyticsUtils;

    public CallResortCTA(@NotNull Context context, @Nullable String str, @NotNull ResortAnalyticsUtils resortAnalyticsUtils) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resortAnalyticsUtils, "resortAnalyticsUtils");
        this.context = context;
        this.callToBookPhoneNumber = str;
        this.resortAnalyticsUtils = resortAnalyticsUtils;
    }

    private final NavigationEntry<?> getCallNavigationEntry(String phoneNumber, Context context) {
        if (!context.getPackageManager().hasSystemFeature("android.hardware.telephony")) {
            DialogFragmentNavigationEntry dialogFragmentNavigationEntryF = new DialogFragmentNavigationEntry.b(Banner.from(GlueTextUtilKt.asEServicesGlueText(context.getString(R.string.common_not_supported)), "NO_TELEPHONY").g().f()).i("NO_TELEPHONY").f();
            Intrinsics.checkNotNull(dialogFragmentNavigationEntryF);
            return dialogFragmentNavigationEntryF;
        }
        f.a aVarE = new f.a().e(phoneNumber);
        if (phoneNumber == null) {
            phoneNumber = "";
        }
        DialogFragmentNavigationEntry dialogFragmentNavigationEntryF2 = new DialogFragmentNavigationEntry.b(aVarE.f(phoneNumber).d()).f();
        Intrinsics.checkNotNull(dialogFragmentNavigationEntryF2);
        return dialogFragmentNavigationEntryF2;
    }

    @NotNull
    public NavigationEntry<?> getNavigationEntry() {
        this.resortAnalyticsUtils.trackCallClickedAction();
        return getCallNavigationEntry(this.callToBookPhoneNumber, this.context);
    }

    public int iconStringResource() {
        return R.string.icon_call;
    }

    @Nullable
    public String text(@Nullable Context context) {
        return GlueTextUtilKt.asEServicesGlueText(context != null ? context.getString(textResource()) : null);
    }

    public int textResource() {
        return R.string.call_to_drc_cta_name;
    }
}
