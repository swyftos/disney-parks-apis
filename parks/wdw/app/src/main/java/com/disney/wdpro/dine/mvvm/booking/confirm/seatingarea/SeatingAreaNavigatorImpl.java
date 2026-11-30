package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea;

import android.app.Activity;
import android.content.Context;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.dine.mvvm.assistance.KCallForAssistanceFragment;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnFragment;
import com.disney.wdpro.dine.mvvm.booking.confirm.partymix.PartyMixFragment;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmFragment;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionFragment;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionModel;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.support.anim.f;
import com.disney.wdpro.support.anim.g;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u000bH\u0016J\b\u0010\u0013\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaNavigatorImpl;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaNavigator;", "context", "Landroid/content/Context;", "navigatorProvider", "Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "toAddOns", "", "toPartyMix", "toConfirm", "toCallForAssistance", "toConflictResolution", "conflictResolutionModel", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;", "toLogIn", "exitFlow", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SeatingAreaNavigatorImpl implements SeatingAreaNavigator {

    @NotNull
    private final Context context;

    @NotNull
    private final NavigatorProvider navigatorProvider;

    @NotNull
    private final ProfileConfiguration profileConfiguration;

    @Inject
    public SeatingAreaNavigatorImpl(@NotNull Context context, @NotNull NavigatorProvider navigatorProvider, @NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(navigatorProvider, "navigatorProvider");
        Intrinsics.checkNotNullParameter(profileConfiguration, "profileConfiguration");
        this.context = context;
        this.navigatorProvider = navigatorProvider;
        this.profileConfiguration = profileConfiguration;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaNavigator
    public void exitFlow() {
        this.navigatorProvider.finishNavigatorActivity();
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaNavigator
    public void toAddOns() {
        com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(AddOnFragment.INSTANCE.createNavigationEntry(true, false, true));
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaNavigator
    public void toCallForAssistance() {
        FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(KCallForAssistanceFragment.INSTANCE.newInstance(2)).m().l().k();
        com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(fragmentNavigationEntryK);
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaNavigator
    public void toConfirm() {
        com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(BookingConfirmFragment.INSTANCE.createNavigationEntry(true, false));
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaNavigator
    public void toConflictResolution(@NotNull ConflictResolutionModel conflictResolutionModel) {
        Intrinsics.checkNotNullParameter(conflictResolutionModel, "conflictResolutionModel");
        FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(ConflictResolutionFragment.INSTANCE.newInstance(conflictResolutionModel, true)).withAnimations(new g()).k();
        com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(fragmentNavigationEntryK);
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaNavigator
    public void toLogIn() {
        final com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(this.profileConfiguration.getProfileNavEntriesBuilderProvider().getNavigationEntryForSecondarySignIn(this.context).withAnimations(new f()).withCallbacks(new LightBoxCallbacks() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaNavigatorImpl$toLogIn$1$navigationEntry$1
                public boolean onCancel() {
                    Activity activityH = navigator.h();
                    if (activityH == null) {
                        return true;
                    }
                    activityH.finish();
                    return true;
                }

                public boolean onError() {
                    Activity activityH = navigator.h();
                    if (activityH == null) {
                        return true;
                    }
                    activityH.finish();
                    return true;
                }

                public /* bridge */ boolean onSuccess() {
                    return super.onSuccess();
                }
            }).build());
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaNavigator
    public void toPartyMix() {
        com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(PartyMixFragment.INSTANCE.createNavigationEntry(true, false, true));
        }
    }
}
