package com.disney.wdpro.ma.orion.ui.experiences.parkselector.navigation;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.experiences.parkselector.OrionParkSelectorModalActivity;
import com.disney.wdpro.support.anim.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/parkselector/navigation/OrionParkSelectorActivityNavigator;", "Lcom/disney/wdpro/ma/orion/ui/experiences/parkselector/navigation/OrionParkSelectorScreenNavigator;", "context", "Landroid/content/Context;", "helper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;)V", "navigateToParkSelection", "", "title", "", "parks", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionParkSelectorActivityNavigator implements OrionParkSelectorScreenNavigator {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final ScreenNavigationHelper helper;

    public OrionParkSelectorActivityNavigator(@NotNull Context context, @NotNull ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "helper");
        this.context = context;
        this.helper = screenNavigationHelper;
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.parkselector.navigation.OrionParkSelectorScreenNavigator
    public void navigateToParkSelection(@NotNull String title, @NotNull List<OrionParkUiModel> parks) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(parks, "parks");
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(OrionParkSelectorModalActivity.INSTANCE.createIntent(this.context, title, parks)).w(d.STACK).v(OrionParkSelectorModalActivity.SELECT_PARK_REQUEST_CODE).o().q().withAnimations(new c()).m();
        com.disney.wdpro.aligator.c navigator = this.helper.getNavigator();
        if (navigator != null) {
            navigator.o(intentNavigationEntryM);
        }
    }
}
