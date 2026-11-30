package com.disney.wdpro.dine.mvvm.modify.confirm;

import android.app.Activity;
import android.content.Context;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import com.disney.wdpro.dine.mvvm.guestpolicies.GuestPoliciesFragment;
import com.disney.wdpro.dine.mvvm.guestpolicies.GuestPoliciesModel;
import com.disney.wdpro.dine.mvvm.reservation.ReservationDetailStackActivity;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.service.business.dining.DineOrderConfirmation;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.dining.DiningItemsOrder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ8\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u000bH\u0016J\b\u0010\u0019\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmNavigatorImpl;", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmNavigator;", "context", "Landroid/content/Context;", "navigatorProvider", "Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "toConfirmationScreen", "", "diningItem", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningAsset", "", "diningItemsOrder", "Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;", "dineOrderConfirmation", "Lcom/disney/wdpro/service/business/dining/DineOrderConfirmation;", DineConstants.DEEP_LINK_COMPLETION_DEEP_LINK, "toGuestPolicies", "guestPoliciesModel", "Lcom/disney/wdpro/dine/mvvm/guestpolicies/GuestPoliciesModel;", "navigateBackToBeginning", "navigateToLogIn", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ModifyConfirmNavigatorImpl implements ModifyConfirmNavigator {

    @NotNull
    private final Context context;

    @NotNull
    private final NavigatorProvider navigatorProvider;

    @NotNull
    private final ProfileConfiguration profileConfiguration;

    @Inject
    public ModifyConfirmNavigatorImpl(@NotNull Context context, @NotNull NavigatorProvider navigatorProvider, @NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(navigatorProvider, "navigatorProvider");
        Intrinsics.checkNotNullParameter(profileConfiguration, "profileConfiguration");
        this.context = context;
        this.navigatorProvider = navigatorProvider;
        this.profileConfiguration = profileConfiguration;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.confirm.ModifyConfirmNavigator
    public void navigateBackToBeginning() {
        com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.d();
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.confirm.ModifyConfirmNavigator
    public void navigateToLogIn() {
        final com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(this.profileConfiguration.getProfileNavEntriesBuilderProvider().getNavigationEntryForSecondarySignIn(this.context).withAnimations(new com.disney.wdpro.support.anim.d()).withCallbacks(new LightBoxCallbacks() { // from class: com.disney.wdpro.dine.mvvm.modify.confirm.ModifyConfirmNavigatorImpl$navigateToLogIn$1$navigationEntry$1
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

    @Override // com.disney.wdpro.dine.mvvm.modify.confirm.ModifyConfirmNavigator
    public void toConfirmationScreen(@NotNull DiningItem diningItem, @Nullable String diningAsset, @Nullable DiningItemsOrder diningItemsOrder, @Nullable DineOrderConfirmation dineOrderConfirmation, @Nullable String completionDeepLink) {
        Intrinsics.checkNotNullParameter(diningItem, "diningItem");
        com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            ReservationDetailStackActivity.Companion companion = ReservationDetailStackActivity.INSTANCE;
            Activity activityH = navigator.h();
            Intrinsics.checkNotNullExpressionValue(activityH, "getActivity(...)");
            navigator.w(ReservationDetailStackActivity.Companion.createIntent$default(companion, activityH, diningItem, diningAsset, diningItemsOrder, dineOrderConfirmation, completionDeepLink, null, 64, null)).withAnimations(new com.disney.wdpro.support.anim.e()).w(com.disney.wdpro.aligator.d.STACK).navigate();
            Activity activityH2 = navigator.h();
            activityH2.setResult(-1);
            activityH2.finish();
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.confirm.ModifyConfirmNavigator
    public void toGuestPolicies(@NotNull GuestPoliciesModel guestPoliciesModel) {
        Intrinsics.checkNotNullParameter(guestPoliciesModel, "guestPoliciesModel");
        com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(GuestPoliciesFragment.INSTANCE.createNavigationEntry(guestPoliciesModel));
        }
    }
}
