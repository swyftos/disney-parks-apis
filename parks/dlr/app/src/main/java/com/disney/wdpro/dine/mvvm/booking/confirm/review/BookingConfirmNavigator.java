package com.disney.wdpro.dine.mvvm.booking.confirm.review;

import com.disney.wdpro.dine.mvvm.guestpolicies.GuestPoliciesModel;
import com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsModel;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.service.business.dining.DineOrderConfirmation;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.dining.DiningItemsOrder;
import com.disney.wdpro.support.permissions.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJU\u0010\u0019\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H&¢\u0006\u0004\b\u001d\u0010\u001cJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u0004H&¢\u0006\u0004\b#\u0010\u001cJ\u000f\u0010$\u001a\u00020\u0004H&¢\u0006\u0004\b$\u0010\u001cJ\u000f\u0010%\u001a\u00020\u0004H&¢\u0006\u0004\b%\u0010\u001c¨\u0006&À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmNavigator;", "Lcom/disney/wdpro/support/permissions/s;", "Lcom/disney/wdpro/dine/mvvm/guestpolicies/GuestPoliciesModel;", "guestPoliciesModel", "", "navigateToGuestPolicies", "(Lcom/disney/wdpro/dine/mvvm/guestpolicies/GuestPoliciesModel;)V", "Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsModel;", "specialRequestsModel", "navigateToSpecialRequests", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsModel;)V", "", "url", "navigateToWebPage", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningItem", "diningAsset", "Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;", "diningItemsOrder", "Lcom/disney/wdpro/service/business/dining/DineOrderConfirmation;", "dineOrderConfirmation", DineConstants.DEEP_LINK_COMPLETION_DEEP_LINK, "Lcom/disney/wdpro/payments/models/ProcessedCards;", "processedCards", "navigateToBookingConfirmation", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Ljava/lang/String;Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;Lcom/disney/wdpro/service/business/dining/DineOrderConfirmation;Ljava/lang/String;Lcom/disney/wdpro/payments/models/ProcessedCards;)V", "navigateBack", "()V", "navigateToSeatingArea", "", "isFromSeatingArea", "navigateToAddOns", "(Z)V", "navigateToPartyMix", "navigateToReviewAndConfirm", "navigateToLogIn", "exitFlow", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BookingConfirmNavigator extends s {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void denied(@NotNull BookingConfirmNavigator bookingConfirmNavigator, @NotNull jm.f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "permission");
            BookingConfirmNavigator.super.denied(fVar);
        }

        @Deprecated
        public static void deniedPermanently(@NotNull BookingConfirmNavigator bookingConfirmNavigator, @NotNull jm.f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "permission");
            BookingConfirmNavigator.super.deniedPermanently(fVar);
        }

        @Deprecated
        public static void granted(@NotNull BookingConfirmNavigator bookingConfirmNavigator, @NotNull jm.f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "permission");
            BookingConfirmNavigator.super.granted(fVar);
        }
    }

    static /* synthetic */ void navigateToBookingConfirmation$default(BookingConfirmNavigator bookingConfirmNavigator, DiningItem diningItem, String str, DiningItemsOrder diningItemsOrder, DineOrderConfirmation dineOrderConfirmation, String str2, ProcessedCards processedCards, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateToBookingConfirmation");
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            diningItemsOrder = null;
        }
        if ((i & 8) != 0) {
            dineOrderConfirmation = null;
        }
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            processedCards = null;
        }
        bookingConfirmNavigator.navigateToBookingConfirmation(diningItem, str, diningItemsOrder, dineOrderConfirmation, str2, processedCards);
    }

    /* bridge */ /* synthetic */ default void denied(@NotNull jm.f fVar) {
        super.denied(fVar);
    }

    /* bridge */ /* synthetic */ default void deniedPermanently(@NotNull jm.f fVar) {
        super.deniedPermanently(fVar);
    }

    void exitFlow();

    /* bridge */ /* synthetic */ default void granted(@NotNull jm.f fVar) {
        super.granted(fVar);
    }

    void navigateBack();

    void navigateToAddOns(boolean isFromSeatingArea);

    void navigateToBookingConfirmation(@Nullable DiningItem diningItem, @Nullable String diningAsset, @Nullable DiningItemsOrder diningItemsOrder, @Nullable DineOrderConfirmation dineOrderConfirmation, @Nullable String completionDeepLink, @Nullable ProcessedCards processedCards);

    void navigateToGuestPolicies(@NotNull GuestPoliciesModel guestPoliciesModel);

    void navigateToLogIn();

    void navigateToPartyMix(boolean isFromSeatingArea);

    void navigateToReviewAndConfirm();

    void navigateToSeatingArea();

    void navigateToSpecialRequests(@NotNull SpecialRequestsModel specialRequestsModel);

    void navigateToWebPage(@NotNull String url);
}
