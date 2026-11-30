package com.disney.wdpro.my_plans_ui.di;

import com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity;
import com.disney.wdpro.my_plans_ui.ui.activity.MyPlansDetailsScreenActivity;
import com.disney.wdpro.my_plans_ui.ui.activity.MyPlansFilterActivity;
import com.disney.wdpro.my_plans_ui.ui.activity.MyPlansLandingActivity;
import com.disney.wdpro.my_plans_ui.ui.fragment.MyPlansEECDetailScreenFragment;
import com.disney.wdpro.my_plans_ui.ui.fragment.MyPlansFilterFragment;
import com.disney.wdpro.my_plans_ui.ui.fragment.MyPlansLandingFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'J\b\u0010\n\u001a\u00020\u000bH'J\b\u0010\f\u001a\u00020\rH'J\b\u0010\u000e\u001a\u00020\u000fH'J\b\u0010\u0010\u001a\u00020\u0011H'¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/di/MyPlansAbstractUiModule;", "", "<init>", "()V", "contributesMyPlansLandingFragment", "Lcom/disney/wdpro/my_plans_ui/ui/fragment/MyPlansLandingFragment;", "contributesMyPlansFilterFragment", "Lcom/disney/wdpro/my_plans_ui/ui/fragment/MyPlansFilterFragment;", "contributesMyPlansEECDetailScreenFragment", "Lcom/disney/wdpro/my_plans_ui/ui/fragment/MyPlansEECDetailScreenFragment;", "contributeMyPlansLandingActivity", "Lcom/disney/wdpro/my_plans_ui/ui/activity/MyPlansLandingActivity;", "contributesItineraryHybridActivity", "Lcom/disney/wdpro/my_plans_ui/ui/activity/ItineraryHybridActivity;", "contributesMyPlansFilterActivity", "Lcom/disney/wdpro/my_plans_ui/ui/activity/MyPlansFilterActivity;", "contributesMyPlansDetailsScreenActivity", "Lcom/disney/wdpro/my_plans_ui/ui/activity/MyPlansDetailsScreenActivity;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MyPlansAbstractUiModule {
    @NotNull
    public abstract MyPlansLandingActivity contributeMyPlansLandingActivity();

    @NotNull
    public abstract ItineraryHybridActivity contributesItineraryHybridActivity();

    @NotNull
    public abstract MyPlansDetailsScreenActivity contributesMyPlansDetailsScreenActivity();

    @NotNull
    public abstract MyPlansEECDetailScreenFragment contributesMyPlansEECDetailScreenFragment();

    @NotNull
    public abstract MyPlansFilterActivity contributesMyPlansFilterActivity();

    @NotNull
    public abstract MyPlansFilterFragment contributesMyPlansFilterFragment();

    @NotNull
    public abstract MyPlansLandingFragment contributesMyPlansLandingFragment();
}
