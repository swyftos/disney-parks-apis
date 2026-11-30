package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.di;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.accessibility.MADefaultAccessibilityManager;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.park_select.OrionGenieParkSelectV2ScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.park_select.OrionGeniePlusParkSelectV2ScreenContentRepository;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.navigation.OrionEligibleExperiencesActivityNavigator;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.navigation.OrionEligibleExperiencesScreenNavigator;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.OrionGeniePlusParkSelectFragment;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0007J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0001¢\u0006\u0002\b\fJ\u001b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0001¢\u0006\u0002\b\u0012J\u0015\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0001¢\u0006\u0002\b\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/di/OrionGeniePlusParkSelectFragmentModule;", "", "fragment", "Landroidx/fragment/app/Fragment;", "<init>", "(Landroidx/fragment/app/Fragment;)V", "provideCallingClass", "", "provideMAAccessibilityManager", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "context", "Landroid/content/Context;", "provideMAAccessibilityManager$orion_ui_release", "provideScreenContentRepository", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/park_select/OrionGenieParkSelectV2ScreenContent;", "screenContentRepository", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/park_select/OrionGeniePlusParkSelectV2ScreenContentRepository;", "provideScreenContentRepository$orion_ui_release", "provideEligibleExperiencesNavigator", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/navigation/OrionEligibleExperiencesScreenNavigator;", "helper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "provideEligibleExperiencesNavigator$orion_ui_release", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusParkSelectFragmentModule {
    public static final int $stable = 8;

    @NotNull
    private final Fragment fragment;

    public OrionGeniePlusParkSelectFragmentModule(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @MACallingClass
    @NotNull
    public final String provideCallingClass() {
        String simpleName = OrionGeniePlusParkSelectFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final OrionEligibleExperiencesScreenNavigator provideEligibleExperiencesNavigator$orion_ui_release(@NotNull ScreenNavigationHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        Context context = this.fragment.getContext();
        if (context != null) {
            return new OrionEligibleExperiencesActivityNavigator(context, helper);
        }
        throw new IllegalStateException("Fragment not attached to a context");
    }

    @NotNull
    public final MAAccessibilityManager provideMAAccessibilityManager$orion_ui_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        return new MADefaultAccessibilityManager((AccessibilityManager) systemService);
    }

    @NotNull
    public final MAScreenContentSuspendRepository<OrionGenieParkSelectV2ScreenContent> provideScreenContentRepository$orion_ui_release(@NotNull OrionGeniePlusParkSelectV2ScreenContentRepository screenContentRepository) {
        Intrinsics.checkNotNullParameter(screenContentRepository, "screenContentRepository");
        return screenContentRepository;
    }
}
