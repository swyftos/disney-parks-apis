package com.disney.wdpro.eservices_ui.resort.mvp.presenter;

import android.text.TextUtils;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.commons.utils.CommonAccessibilityUtils;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomInfoView;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeAnalyticsUtils;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAccessibilityUtils;
import com.disney.wdpro.service.model.resort.Accommodation;
import com.disney.wdpro.service.model.resort.ResortItem;
import gp.x;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u001c\u0010\r\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002J\u0012\u0010\u0011\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002J\u0012\u0010\u0012\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002J*\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00142\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u000fH\u0002J\u001e\u0010\u0018\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000fH\u0002J\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/RoomInfoAdapterPresenter;", "", "resortAccessibilityUtils", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAccessibilityUtils;", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAccessibilityUtils;)V", "view", "Lcom/disney/wdpro/eservices_ui/resort/mvp/view/ResortRoomInfoView;", "setView", "", "setViewAndModel", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "setRoomViewContent", "confirmationNumber", "", "reservationDetails", "setRoomTypeInfo", "addRoomTypeLayout", "accommodationsToRoomTypes", "", "accommodations", "Lcom/disney/wdpro/service/model/resort/Accommodation;", "resortName", "removeResortNameFromRoomType", "roomType", "getReservationDetails", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRoomInfoAdapterPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomInfoAdapterPresenter.kt\ncom/disney/wdpro/eservices_ui/resort/mvp/presenter/RoomInfoAdapterPresenter\n+ 2 CharSequence.kt\nandroidx/core/text/CharSequenceKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,124:1\n28#2:125\n28#2:126\n1878#3,3:127\n*S KotlinDebug\n*F\n+ 1 RoomInfoAdapterPresenter.kt\ncom/disney/wdpro/eservices_ui/resort/mvp/presenter/RoomInfoAdapterPresenter\n*L\n40#1:125\n46#1:126\n70#1:127,3\n*E\n"})
public final class RoomInfoAdapterPresenter {

    @NotNull
    private final ResortAccessibilityUtils resortAccessibilityUtils;

    @Nullable
    private ResortRoomInfoView view;

    @Inject
    public RoomInfoAdapterPresenter(@NotNull ResortAccessibilityUtils resortAccessibilityUtils) {
        Intrinsics.checkNotNullParameter(resortAccessibilityUtils, "resortAccessibilityUtils");
        this.resortAccessibilityUtils = resortAccessibilityUtils;
    }

    private final List<String> accommodationsToRoomTypes(List<? extends Accommodation> accommodations, String resortName) {
        ArrayList arrayList = new ArrayList();
        for (Accommodation accommodation : accommodations) {
            if (accommodation != null && accommodation.getRoom() != null && resortName != null) {
                arrayList.add(removeResortNameFromRoomType(accommodation.getRoom().getRoomDescription(), resortName));
            }
        }
        return arrayList;
    }

    private final void addRoomTypeLayout(ResortReservationModel model) {
        ResortItem reservation;
        List<? extends Accommodation> listEmptyList;
        ResortItem reservation2;
        String name = null;
        if ((model != null ? model.getFinderItem() : null) != null) {
            x finderItem = model.getFinderItem();
            Intrinsics.checkNotNull(finderItem);
            name = finderItem.getName();
        } else if (model != null && (reservation = model.getReservation()) != null) {
            name = reservation.getName();
        }
        if (model == null || (reservation2 = model.getReservation()) == null || (listEmptyList = reservation2.getAccommodations()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<String> listAccommodationsToRoomTypes = accommodationsToRoomTypes(listEmptyList, name);
        int size = listAccommodationsToRoomTypes.size();
        int i = 0;
        for (Object obj : listAccommodationsToRoomTypes) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            if (str != null && str.length() != 0) {
                String strValueOf = String.valueOf(i2);
                ResortRoomInfoView resortRoomInfoView = this.view;
                if (resortRoomInfoView != null) {
                    resortRoomInfoView.inflateAndAddRoomTypeView(str, size, strValueOf, this.resortAccessibilityUtils.getRoomTypeTitleContentDescription(strValueOf), this.resortAccessibilityUtils.getRoomTypeDescriptionContentDescription(strValueOf));
                }
            }
            i = i2;
        }
    }

    private final String getReservationDetails(List<? extends Accommodation> accommodations) {
        String name;
        if (accommodations.isEmpty()) {
            return null;
        }
        for (Accommodation accommodation : accommodations) {
            if (accommodation.getPackageEntitlement() != null && (name = accommodation.getPackageEntitlement().getName()) != null && name.length() != 0) {
                return accommodation.getPackageEntitlement().getName();
            }
        }
        return null;
    }

    private final String removeResortNameFromRoomType(String roomType, String resortName) {
        if (roomType == null || resortName == null || !StringsKt.startsWith$default(roomType, resortName, false, 2, (Object) null)) {
            return roomType;
        }
        return StringsKt.replace$default(roomType, resortName + SelfEncodeAnalyticsUtils.DEFAULT_EMPTY_VALUE, "", false, 4, (Object) null);
    }

    private final void setRoomTypeInfo(ResortReservationModel model) {
        addRoomTypeLayout(model);
    }

    private final void setRoomViewContent(String confirmationNumber, String reservationDetails) {
        ResortRoomInfoView resortRoomInfoView = this.view;
        if (resortRoomInfoView != null) {
            if (confirmationNumber != null && confirmationNumber.length() != 0) {
                resortRoomInfoView.setConfirmation(confirmationNumber);
                if (TextUtils.isDigitsOnly(confirmationNumber)) {
                    resortRoomInfoView.setConfirmationContentDescription(CommonAccessibilityUtils.getReadableNumber(confirmationNumber));
                }
            }
            if (reservationDetails != null && reservationDetails.length() != 0) {
                resortRoomInfoView.setDetail(reservationDetails);
                if (TextUtils.isDigitsOnly(reservationDetails)) {
                    resortRoomInfoView.setDetailContentDescription(CommonAccessibilityUtils.getReadableNumber(reservationDetails));
                }
            }
            if (confirmationNumber == null || confirmationNumber.length() == 0) {
                if (reservationDetails == null || reservationDetails.length() == 0) {
                    resortRoomInfoView.hideRoomTypeParentView();
                }
            }
        }
    }

    public final void setView(@Nullable ResortRoomInfoView view) {
        this.view = view;
    }

    public final void setViewAndModel(@NotNull ResortRoomInfoView view, @Nullable ResortReservationModel model) {
        List<? extends Accommodation> listEmptyList;
        ResortItem reservation;
        ResortItem reservation2;
        Intrinsics.checkNotNullParameter(view, "view");
        setView(view);
        if (view.getParentChildCount() == 0) {
            setRoomTypeInfo(model);
        }
        String confirmationNumber = (model == null || (reservation2 = model.getReservation()) == null) ? null : reservation2.getConfirmationNumber();
        if (model == null || (reservation = model.getReservation()) == null || (listEmptyList = reservation.getAccommodations()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        setRoomViewContent(confirmationNumber, getReservationDetails(listEmptyList));
    }
}
