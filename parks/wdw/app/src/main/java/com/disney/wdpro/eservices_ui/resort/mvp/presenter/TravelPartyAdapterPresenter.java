package com.disney.wdpro.eservices_ui.resort.mvp.presenter;

import android.content.Context;
import android.view.View;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.dto.RoomAttributes;
import com.disney.wdpro.eservices_ui.commons.dto.RoomDetails;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.resort.domain.TravelParty;
import com.disney.wdpro.eservices_ui.resort.domain.TravelPartyMember;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.mvp.view.ResortTravelPartyView;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.TravelPartyAdapter;
import com.disney.wdpro.eservices_ui.resort.ui.views.TravelPartySection;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAccessibilityUtils;
import com.disney.wdpro.service.model.resort.Accommodation;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001-B\u0019\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u001c\u0010\u0015\u001a\u00020\u00142\n\u0010\u0016\u001a\u00060\u0017R\u00020\u00182\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0016\u0010\u0019\u001a\u00020\u00142\f\u0010\u0016\u001a\b\u0018\u00010\u0017R\u00020\u0018H\u0002J\u0014\u0010\u001a\u001a\u00020\u00142\n\u0010\u0016\u001a\u00060\u0017R\u00020\u0018H\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J2\u0010!\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u001c2\b\u0010#\u001a\u0004\u0018\u00010\u001c2\u0006\u0010$\u001a\u00020 2\u0006\u0010%\u001a\u00020 H\u0002J:\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000f2\u0010\u0010'\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010(\u0018\u00010\u000f2\u0018\u0010)\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u000f0*H\u0002J\u0010\u0010,\u001a\u00020\u00142\b\u0010\n\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006."}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/TravelPartyAdapterPresenter;", "", "context", "Landroid/content/Context;", "resortAccessibilityUtils", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAccessibilityUtils;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAccessibilityUtils;)V", "view", "Lcom/disney/wdpro/eservices_ui/resort/mvp/view/ResortTravelPartyView;", "roomDetails", "Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "travelPartyViews", "", "Landroid/view/View;", "getTravelPartyViews", "()Ljava/util/List;", "setView", "", "setViewAndModel", "holder", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/TravelPartyAdapter$FacilityTravelPartySectionViewHolder;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/TravelPartyAdapter;", "updateTravelPartyViews", "setTravelPartyViews", "getTravelPartyDescription", "", "travelParty", "Lcom/disney/wdpro/eservices_ui/resort/domain/TravelParty;", "size", "", "getTravelPartyView", "travelPartyTitle", "roomNumber", "roomIndex", "totalRooms", "accommodationsToTravelParties", "accommodations", "Lcom/disney/wdpro/service/model/resort/Accommodation;", "partyMembers", "", "Lcom/disney/wdpro/eservices_ui/resort/domain/TravelPartyMember;", "onRoomDetailsReceived", "TravelPartyWrongCountException", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTravelPartyAdapterPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TravelPartyAdapterPresenter.kt\ncom/disney/wdpro/eservices_ui/resort/mvp/presenter/TravelPartyAdapterPresenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,214:1\n1878#2,3:215\n1869#2,2:218\n1878#2,2:220\n1878#2,3:222\n1880#2:225\n*S KotlinDebug\n*F\n+ 1 TravelPartyAdapterPresenter.kt\ncom/disney/wdpro/eservices_ui/resort/mvp/presenter/TravelPartyAdapterPresenter\n*L\n44#1:215,3\n114#1:218,2\n168#1:220,2\n175#1:222,3\n168#1:225\n*E\n"})
public final class TravelPartyAdapterPresenter {

    @NotNull
    private final Context context;

    @Nullable
    private ResortReservationModel model;

    @NotNull
    private final ResortAccessibilityUtils resortAccessibilityUtils;

    @Nullable
    private RoomDetails roomDetails;

    @Nullable
    private ResortTravelPartyView view;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/TravelPartyAdapterPresenter$TravelPartyWrongCountException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/TravelPartyAdapterPresenter;)V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class TravelPartyWrongCountException extends Exception {
        public TravelPartyWrongCountException() {
            super("Travel party views count is not the same as travel parties to update");
        }
    }

    @Inject
    public TravelPartyAdapterPresenter(@NotNull Context context, @NotNull ResortAccessibilityUtils resortAccessibilityUtils) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resortAccessibilityUtils, "resortAccessibilityUtils");
        this.context = context;
        this.resortAccessibilityUtils = resortAccessibilityUtils;
    }

    private final List<TravelParty> accommodationsToTravelParties(List<? extends Accommodation> accommodations, Map<Integer, ? extends List<TravelPartyMember>> partyMembers) {
        int i;
        List matchingRoomAttributesForAccommodation;
        ArrayList arrayListI = q1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        if (accommodations != null) {
            int i2 = 0;
            for (Object obj : accommodations) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Accommodation accommodation = (Accommodation) obj;
                if (accommodation != null) {
                    String strValueOf = String.valueOf(i3);
                    RoomDetails roomDetails = this.roomDetails;
                    if (roomDetails == null || (matchingRoomAttributesForAccommodation = roomDetails.getMatchingRoomAttributesForAccommodation(accommodation)) == null) {
                        i = 0;
                    } else {
                        i = 0;
                        int i4 = 0;
                        for (Object obj2 : matchingRoomAttributesForAccommodation) {
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            String strComponent1 = ((RoomAttributes) obj2).component1();
                            if (i4 == 0) {
                                strValueOf = String.valueOf(strComponent1);
                            } else if (i4 == matchingRoomAttributesForAccommodation.size() - 1) {
                                strValueOf = ((Object) strValueOf) + " and " + strComponent1;
                            } else {
                                strValueOf = ((Object) strValueOf) + " , " + strComponent1;
                            }
                            i++;
                            i4 = i5;
                        }
                    }
                    arrayListI.add(new TravelParty.Builder().withRoomNumber(strValueOf).withTravelParty((List) MapsKt.getValue(partyMembers, Integer.valueOf(i2))).withNumberOfRooms(i != 0 ? i : 1).build());
                }
                i2 = i3;
            }
        }
        return arrayListI;
    }

    private final String getTravelPartyDescription(TravelParty travelParty, int size) {
        return travelParty.getNumberOfRooms() == 1 ? GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getResources().getQuantityString(R.plurals.travel_party_count, size), new Object[]{travelParty.getRoomNumber(), Integer.valueOf(travelParty.getPartyMembers().size())}) : GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getResources().getQuantityString(R.plurals.travel_party_count_more_than_one_room, size), new Object[]{travelParty.getRoomNumber(), Integer.valueOf(travelParty.getPartyMembers().size())});
    }

    private final View getTravelPartyView(TravelParty travelParty, String travelPartyTitle, String roomNumber, int roomIndex, int totalRooms) {
        TravelPartySection travelPartySection = new TravelPartySection(this.context, roomNumber, this.resortAccessibilityUtils, null, 8, null);
        travelPartySection.setTravelParty(travelParty.getPartyMembers(), travelPartyTitle);
        travelPartySection.setTravelPartyContentDescription(this.resortAccessibilityUtils.getTravelPartyContentDescription(travelParty, roomNumber, roomIndex, totalRooms));
        return travelPartySection;
    }

    private final List<View> getTravelPartyViews() {
        ArrayList arrayListI = q1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        ResortReservationModel resortReservationModel = this.model;
        if (resortReservationModel != null) {
            ResortItem reservation = resortReservationModel.getReservation();
            List<TravelParty> listAccommodationsToTravelParties = accommodationsToTravelParties(reservation != null ? reservation.getAccommodations() : null, resortReservationModel.getPartyMembers());
            int size = listAccommodationsToTravelParties.size();
            int i = 0;
            for (Object obj : listAccommodationsToTravelParties) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                TravelParty travelParty = (TravelParty) obj;
                TravelPartyAdapterPresenter travelPartyAdapterPresenter = this;
                arrayListI.add(travelPartyAdapterPresenter.getTravelPartyView(travelParty, this.getTravelPartyDescription(travelParty, listAccommodationsToTravelParties.size()), travelParty.getRoomNumber(), i2, size));
                this = travelPartyAdapterPresenter;
                i = i2;
            }
        }
        return arrayListI;
    }

    private final void setTravelPartyViews(TravelPartyAdapter.FacilityTravelPartySectionViewHolder holder) {
        Iterator<T> it = getTravelPartyViews().iterator();
        while (it.hasNext()) {
            holder.getTravelPartySectionParentLayout().addView((View) it.next());
        }
        ResortTravelPartyView resortTravelPartyView = this.view;
        if (resortTravelPartyView != null) {
            resortTravelPartyView.setDividers();
        }
    }

    private final void updateTravelPartyViews(TravelPartyAdapter.FacilityTravelPartySectionViewHolder holder) throws TravelPartyWrongCountException {
        ResortReservationModel resortReservationModel = this.model;
        if (resortReservationModel == null || holder == null) {
            return;
        }
        int childCount = holder.getTravelPartySectionParentLayout().getChildCount();
        ResortItem reservation = resortReservationModel.getReservation();
        List<TravelParty> listAccommodationsToTravelParties = accommodationsToTravelParties(reservation != null ? reservation.getAccommodations() : null, resortReservationModel.getPartyMembers());
        if (childCount != listAccommodationsToTravelParties.size()) {
            throw new TravelPartyWrongCountException();
        }
        int i = 0;
        while (i < childCount) {
            TravelParty travelParty = listAccommodationsToTravelParties.get(i);
            String travelPartyDescription = getTravelPartyDescription(travelParty, listAccommodationsToTravelParties.size());
            View childAt = holder.getTravelPartySectionParentLayout().getChildAt(i);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.resort.ui.views.TravelPartySection");
            ((TravelPartySection) childAt).updateTitle(travelPartyDescription);
            int i2 = i + 1;
            String travelPartyContentDescription = this.resortAccessibilityUtils.getTravelPartyContentDescription(travelParty, travelParty.getRoomNumber(), i2, listAccommodationsToTravelParties.size());
            View childAt2 = holder.getTravelPartySectionParentLayout().getChildAt(i);
            Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.resort.ui.views.TravelPartySection");
            ((TravelPartySection) childAt2).setTravelPartyContentDescription(travelPartyContentDescription);
            i = i2;
        }
    }

    public final void onRoomDetailsReceived(@Nullable RoomDetails roomDetails) {
        this.roomDetails = roomDetails;
        ResortTravelPartyView resortTravelPartyView = this.view;
        Intrinsics.checkNotNull(resortTravelPartyView, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.resort.ui.adapters.TravelPartyAdapter.FacilityTravelPartySectionViewHolder");
        updateTravelPartyViews((TravelPartyAdapter.FacilityTravelPartySectionViewHolder) resortTravelPartyView);
    }

    public final void setView(@Nullable ResortTravelPartyView view) {
        this.view = view;
    }

    public final void setViewAndModel(@NotNull TravelPartyAdapter.FacilityTravelPartySectionViewHolder holder, @Nullable ResortReservationModel model) throws TravelPartyWrongCountException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        setView(holder);
        this.model = model;
        if (holder.getTravelPartySectionParentLayout().getChildCount() != 0) {
            updateTravelPartyViews(holder);
        } else {
            this.roomDetails = null;
            setTravelPartyViews(holder);
        }
    }
}
