package com.disney.wdpro.dine.mvvm.booking.confirm;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnFragment;
import com.disney.wdpro.dine.mvvm.booking.confirm.partymix.PartyMixFragment;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmFragment;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmNavigator;
import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaFragment;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import com.disney.wdpro.dine.mvvm.guestpolicies.GuestPoliciesFragment;
import com.disney.wdpro.dine.mvvm.guestpolicies.GuestPoliciesModel;
import com.disney.wdpro.dine.mvvm.reservation.ReservationDetailStackActivity;
import com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsFragment;
import com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsModel;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.service.business.dining.DineOrderConfirmation;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.dining.DiningItemsOrder;
import com.disney.wdpro.support.anim.d;
import com.disney.wdpro.support.anim.e;
import javax.inject.Inject;
import jm.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 82\u00020\u0001:\u00018B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018JK\u0010#\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u00152\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000eH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u000eH\u0016¢\u0006\u0004\b'\u0010&J\u0017\u0010*\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b,\u0010+J\u000f\u0010-\u001a\u00020\u000eH\u0016¢\u0006\u0004\b-\u0010&J\u000f\u0010.\u001a\u00020\u000eH\u0016¢\u0006\u0004\b.\u0010&J\u000f\u0010/\u001a\u00020\u000eH\u0016¢\u0006\u0004\b/\u0010&J\u0017\u00102\u001a\u00020\u000e2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00105R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00106R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00107¨\u00069"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/BookingConfirmActivityNavigator;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmNavigator;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "navigatorProvider", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;Lcom/disney/wdpro/profile_ui/ProfileConfiguration;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/dine/mvvm/guestpolicies/GuestPoliciesModel;", "guestPoliciesModel", "", "navigateToGuestPolicies", "(Lcom/disney/wdpro/dine/mvvm/guestpolicies/GuestPoliciesModel;)V", "Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsModel;", "specialRequestsModel", "navigateToSpecialRequests", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsModel;)V", "", "url", "navigateToWebPage", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningItem", "diningAsset", "Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;", "diningItemsOrder", "Lcom/disney/wdpro/service/business/dining/DineOrderConfirmation;", "dineOrderConfirmation", DineConstants.DEEP_LINK_COMPLETION_DEEP_LINK, "Lcom/disney/wdpro/payments/models/ProcessedCards;", "processedCards", "navigateToBookingConfirmation", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Ljava/lang/String;Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;Lcom/disney/wdpro/service/business/dining/DineOrderConfirmation;Ljava/lang/String;Lcom/disney/wdpro/payments/models/ProcessedCards;)V", "navigateBack", "()V", "navigateToSeatingArea", "", "isFromSeatingArea", "navigateToAddOns", "(Z)V", "navigateToPartyMix", "navigateToReviewAndConfirm", "navigateToLogIn", "exitFlow", "Ljm/f;", "permission", "granted", "(Ljm/f;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "Lcom/disney/wdpro/analytics/o;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BookingConfirmActivityNavigator implements BookingConfirmNavigator {
    public static final int REQUEST_CODE_CAMERA_PERMISSION = 1000;

    @NotNull
    private final Context context;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final NavigatorProvider navigatorProvider;

    @NotNull
    private final ProfileConfiguration profileConfiguration;

    @Inject
    public BookingConfirmActivityNavigator(@NotNull Context context, @NotNull NavigatorProvider navigatorProvider, @NotNull ProfileConfiguration profileConfiguration, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(navigatorProvider, "navigatorProvider");
        Intrinsics.checkNotNullParameter(profileConfiguration, "profileConfiguration");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.context = context;
        this.navigatorProvider = navigatorProvider;
        this.profileConfiguration = profileConfiguration;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmNavigator
    public /* bridge */ void denied(@NotNull f fVar) {
        super.denied(fVar);
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmNavigator
    public /* bridge */ void deniedPermanently(@NotNull f fVar) {
        super.deniedPermanently(fVar);
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmNavigator
    public void exitFlow() {
        this.navigatorProvider.finishNavigatorActivity();
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmNavigator
    public void granted(@NotNull f permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        super.granted(permission);
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmNavigator
    public void navigateBack() {
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.j();
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmNavigator
    public void navigateToAddOns(boolean isFromSeatingArea) {
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(AddOnFragment.INSTANCE.createNavigationEntry(isFromSeatingArea, !isFromSeatingArea, isFromSeatingArea));
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmNavigator
    public void navigateToBookingConfirmation(@Nullable DiningItem diningItem, @Nullable String diningAsset, @Nullable DiningItemsOrder diningItemsOrder, @Nullable DineOrderConfirmation dineOrderConfirmation, @Nullable String completionDeepLink, @Nullable ProcessedCards processedCards) {
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            if (diningItem != null) {
                ReservationDetailStackActivity.Companion companion = ReservationDetailStackActivity.INSTANCE;
                Activity activityH = navigator.h();
                Intrinsics.checkNotNullExpressionValue(activityH, "getActivity(...)");
                navigator.w(companion.createIntent(activityH, diningItem, diningAsset, diningItemsOrder, dineOrderConfirmation, completionDeepLink, processedCards)).withAnimations(new e()).navigate();
            }
            navigator.h().setResult(-1);
            navigator.h().finish();
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmNavigator
    public void navigateToGuestPolicies(@NotNull GuestPoliciesModel guestPoliciesModel) {
        Intrinsics.checkNotNullParameter(guestPoliciesModel, "guestPoliciesModel");
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(GuestPoliciesFragment.INSTANCE.createNavigationEntry(guestPoliciesModel));
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmNavigator
    public void navigateToLogIn() {
        final c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(this.profileConfiguration.getProfileNavEntriesBuilderProvider().getNavigationEntryForSecondarySignIn(this.context).withAnimations(new d()).withCallbacks(new LightBoxCallbacks() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.BookingConfirmActivityNavigator$navigateToLogIn$1$navigationEntry$1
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

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmNavigator
    public void navigateToPartyMix(boolean isFromSeatingArea) {
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(PartyMixFragment.INSTANCE.createNavigationEntry(isFromSeatingArea, !isFromSeatingArea, isFromSeatingArea));
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmNavigator
    public void navigateToReviewAndConfirm() {
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(BookingConfirmFragment.Companion.createNavigationEntry$default(BookingConfirmFragment.INSTANCE, false, false, 3, null));
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmNavigator
    public void navigateToSeatingArea() {
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(SeatingAreaFragment.Companion.createNavigationEntry$default(SeatingAreaFragment.INSTANCE, false, false, 3, null));
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmNavigator
    public void navigateToSpecialRequests(@NotNull SpecialRequestsModel specialRequestsModel) {
        Intrinsics.checkNotNullParameter(specialRequestsModel, "specialRequestsModel");
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(SpecialRequestsFragment.INSTANCE.createNavigationEntry(specialRequestsModel));
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmNavigator
    public void navigateToWebPage(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
            if (intent.resolveActivity(navigator.h().getPackageManager()) != null) {
                navigator.o(navigator.w(intent).m());
            }
        }
    }
}
