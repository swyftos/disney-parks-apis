package com.disney.wdpro.eservices_ui.resort.mvp.presenter;

import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.mvp.view.ResortCheckInCheckOutView;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.CheckInCheckOutAdapter;
import com.disney.wdpro.service.model.resort.Accommodation;
import java.text.ParseException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u001c\u0010\n\u001a\u00020\t2\n\u0010\u000b\u001a\u00060\fR\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/CheckInCheckOutAdapterPresenter;", "", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;)V", "view", "Lcom/disney/wdpro/eservices_ui/resort/mvp/view/ResortCheckInCheckOutView;", "setView", "", "setViewAndModel", "holder", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/CheckInCheckOutAdapter$FacilityCheckInCheckOutInfoViewHolder;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/CheckInCheckOutAdapter;", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "getCheckInTimeFromAccommodations", "", "getCheckOutTimeFromAccommodations", "getTimeAsString", "time", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInCheckOutAdapterPresenter {

    @NotNull
    private final DateTimeUtils dateTimeUtils;
    private ResortCheckInCheckOutView view;

    @Inject
    public CheckInCheckOutAdapterPresenter(@NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        this.dateTimeUtils = dateTimeUtils;
    }

    private final String getCheckInTimeFromAccommodations(ResortReservationModel model) {
        Accommodation accommodation;
        if (model == null || (accommodation = model.getAccommodation()) == null) {
            return null;
        }
        return getTimeAsString(accommodation.getResortCheckInTime());
    }

    private final String getCheckOutTimeFromAccommodations(ResortReservationModel model) {
        Accommodation accommodation;
        if (model == null || (accommodation = model.getAccommodation()) == null) {
            return null;
        }
        return getTimeAsString(accommodation.getResortCheckOutTime());
    }

    private final String getTimeAsString(String time) {
        try {
            return this.dateTimeUtils.convertToAMPMFormat(time);
        } catch (ParseException unused) {
            return null;
        }
    }

    public final void setView(@NotNull ResortCheckInCheckOutView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    public final void setViewAndModel(@NotNull CheckInCheckOutAdapter.FacilityCheckInCheckOutInfoViewHolder holder, @Nullable ResortReservationModel model) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        setView(holder);
        String checkInTimeFromAccommodations = getCheckInTimeFromAccommodations(model);
        String checkOutTimeFromAccommodations = getCheckOutTimeFromAccommodations(model);
        ResortCheckInCheckOutView resortCheckInCheckOutView = null;
        if (checkInTimeFromAccommodations != null && checkInTimeFromAccommodations.length() != 0) {
            ResortCheckInCheckOutView resortCheckInCheckOutView2 = this.view;
            if (resortCheckInCheckOutView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
                resortCheckInCheckOutView2 = null;
            }
            resortCheckInCheckOutView2.setCheckInTime(checkInTimeFromAccommodations);
        }
        if (checkOutTimeFromAccommodations != null && checkOutTimeFromAccommodations.length() != 0) {
            ResortCheckInCheckOutView resortCheckInCheckOutView3 = this.view;
            if (resortCheckInCheckOutView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
                resortCheckInCheckOutView3 = null;
            }
            resortCheckInCheckOutView3.setCheckOutTime(checkOutTimeFromAccommodations);
        }
        if (checkInTimeFromAccommodations == null || checkInTimeFromAccommodations.length() == 0) {
            if (checkOutTimeFromAccommodations == null || checkOutTimeFromAccommodations.length() == 0) {
                ResortCheckInCheckOutView resortCheckInCheckOutView4 = this.view;
                if (resortCheckInCheckOutView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("view");
                } else {
                    resortCheckInCheckOutView = resortCheckInCheckOutView4;
                }
                resortCheckInCheckOutView.hideCheckInCheckOutParentView();
            }
        }
    }
}
