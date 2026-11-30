package com.disney.wdpro.dine.mvvm.reservation.navigator;

import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import com.disney.wdpro.dine.mvvm.assistance.CallForAssistanceDineReservation;
import com.disney.wdpro.dine.mvvm.guestpolicies.GuestPoliciesModel;
import com.disney.wdpro.dine.mvvm.modify.model.ModifySession;
import com.disney.wdpro.dine.mvvm.restaurant.ViewMenuModel;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.service.model.dining.DiningItem;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\fH&¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0004H&¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$H&¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H&¢\u0006\u0004\b*\u0010+J5\u0010/\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010,\u001a\u0004\u0018\u00010\f2\b\u0010-\u001a\u0004\u0018\u00010\f2\b\u0010.\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u00042\u0006\u00101\u001a\u00020\fH&¢\u0006\u0004\b2\u0010\u000f¨\u00063À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/navigator/ReservationDetailActivityNavigator;", "", "Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession;", "modifySession", "", "toModifyFlow", "(Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession;)V", "toModifyHybridFlow", "Lcom/disney/wdpro/dine/mvvm/restaurant/ViewMenuModel;", "viewMenuModel", "toViewMenu", "(Lcom/disney/wdpro/dine/mvvm/restaurant/ViewMenuModel;)V", "", "url", "toCakeLearnMore", "(Ljava/lang/String;)V", CBDineDetailConstants.NUMBER, "toCakeCallToOrder", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningItem", "toUpdatePartyFlow", "(Lcom/disney/wdpro/service/model/dining/DiningItem;)V", "", "assistanceType", "Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceDineReservation;", "callForAssistanceDineReservation", "", "asStack", "toCallForAssistance", "(ILcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceDineReservation;Z)V", "Lro/x;", "finderItem", "toFindOnMap", "(Lro/x;)V", "exitFlow", "()V", "Lcom/disney/wdpro/dine/mvvm/guestpolicies/GuestPoliciesModel;", "guestPoliciesModel", "toGuestPolicies", "(Lcom/disney/wdpro/dine/mvvm/guestpolicies/GuestPoliciesModel;)V", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "toReservationCheckIn", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)V", "title", CBDineDetailConstants.SUBTITLE, "headerTitle", "toLocationPermissionPrompt", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", DineConstants.DEEP_LINK_COMPLETION_DEEP_LINK, "toCompletionDeepLink", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ReservationDetailActivityNavigator {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void toCallForAssistance$default(ReservationDetailActivityNavigator reservationDetailActivityNavigator, int i, CallForAssistanceDineReservation callForAssistanceDineReservation, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCallForAssistance");
        }
        if ((i2 & 4) != 0) {
            z = true;
        }
        reservationDetailActivityNavigator.toCallForAssistance(i, callForAssistanceDineReservation, z);
    }

    void exitFlow();

    void toCakeCallToOrder(@NotNull String number);

    void toCakeLearnMore(@NotNull String url);

    void toCallForAssistance(int assistanceType, @NotNull CallForAssistanceDineReservation callForAssistanceDineReservation, boolean asStack);

    void toCompletionDeepLink(@NotNull String completionDeepLink);

    void toFindOnMap(@NotNull x finderItem);

    void toGuestPolicies(@NotNull GuestPoliciesModel guestPoliciesModel);

    void toLocationPermissionPrompt(@NotNull DiningItem diningItem, @Nullable String title, @Nullable String subtitle, @Nullable String headerTitle);

    void toModifyFlow(@NotNull ModifySession modifySession);

    void toModifyHybridFlow(@NotNull ModifySession modifySession);

    void toReservationCheckIn(@NotNull CheckInSession checkInSession);

    void toUpdatePartyFlow(@NotNull DiningItem diningItem);

    void toViewMenu(@NotNull ViewMenuModel viewMenuModel);
}
