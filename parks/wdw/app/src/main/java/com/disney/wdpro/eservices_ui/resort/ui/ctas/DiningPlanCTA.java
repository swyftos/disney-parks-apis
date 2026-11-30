package com.disney.wdpro.eservices_ui.resort.ui.ctas;

import android.content.Context;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.dine_plans.detail.DinePlansDetailFragment;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAnalyticsUtils;
import com.disney.wdpro.support.anim.g;
import com.disney.wdpro.support.views.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/DiningPlanCTA;", "Lcom/disney/wdpro/support/views/j;", "", "reservationNumber", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;", "resortAnalyticsUtils", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;)V", "", "iconStringResource", "()I", "textResource", "Landroid/content/Context;", "context", "text", "(Landroid/content/Context;)Ljava/lang/String;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getNavigationEntry", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "Ljava/lang/String;", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DiningPlanCTA extends j {

    @Nullable
    private final String reservationNumber;

    @NotNull
    private final ResortAnalyticsUtils resortAnalyticsUtils;

    public DiningPlanCTA(@Nullable String str, @NotNull ResortAnalyticsUtils resortAnalyticsUtils) {
        Intrinsics.checkNotNullParameter(resortAnalyticsUtils, "resortAnalyticsUtils");
        this.reservationNumber = str;
        this.resortAnalyticsUtils = resortAnalyticsUtils;
    }

    @Nullable
    public NavigationEntry<?> getNavigationEntry() {
        this.resortAnalyticsUtils.trackDiningPlanCTAButton();
        return new FragmentNavigationEntry.b(DinePlansDetailFragment.Companion.newInstance(this.reservationNumber)).withAnimations(new g()).k();
    }

    public int iconStringResource() {
        return R.string.icon_dining_plan;
    }

    @Nullable
    public String text(@Nullable Context context) {
        return GlueTextUtilKt.asEServicesGlueText(context != null ? context.getString(textResource()) : null);
    }

    public int textResource() {
        return R.string.dining_plans_cta_name;
    }
}
