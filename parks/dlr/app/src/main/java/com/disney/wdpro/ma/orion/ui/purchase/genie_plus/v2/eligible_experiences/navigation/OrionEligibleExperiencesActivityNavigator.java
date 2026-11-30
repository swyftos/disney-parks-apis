package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.navigation;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalActivityV2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/navigation/OrionEligibleExperiencesActivityNavigator;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/navigation/OrionEligibleExperiencesScreenNavigator;", "context", "Landroid/content/Context;", "helper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;)V", "navigateToEligibleExperiences", "", "parkIds", "", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionEligibleExperiencesActivityNavigator implements OrionEligibleExperiencesScreenNavigator {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final ScreenNavigationHelper helper;

    public OrionEligibleExperiencesActivityNavigator(@NotNull Context context, @NotNull ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "helper");
        this.context = context;
        this.helper = screenNavigationHelper;
    }

    @Override // com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.navigation.OrionEligibleExperiencesScreenNavigator
    public void navigateToEligibleExperiences(@NotNull List<String> parkIds) {
        Intrinsics.checkNotNullParameter(parkIds, "parkIds");
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(OrionEligibleExperiencesModalActivityV2.INSTANCE.createIntent(this.context, new OrionEligibleExperiencesNavData(parkIds))).w(d.STACK).o().q().m();
        c navigator = this.helper.getNavigator();
        if (navigator != null) {
            navigator.o(intentNavigationEntryM);
        }
    }
}
