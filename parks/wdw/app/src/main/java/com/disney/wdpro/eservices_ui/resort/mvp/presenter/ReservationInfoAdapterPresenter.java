package com.disney.wdpro.eservices_ui.resort.mvp.presenter;

import android.content.Context;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.mvp.view.ResortFacilityInfoView;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeAnalyticsUtils;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.ReservationInfoAdapter;
import com.disney.wdpro.service.model.resort.ResortItem;
import gp.x;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u001e\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0018\u00010\u000eR\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0013H\u0002J\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/ReservationInfoAdapterPresenter;", "", "context", "Landroid/content/Context;", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;)V", "view", "Lcom/disney/wdpro/eservices_ui/resort/mvp/view/ResortFacilityInfoView;", "setView", "", "setViewAndModel", "holder", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ReservationInfoAdapter$FacilityResortInfoViewHolder;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ReservationInfoAdapter;", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "getResortName", "", "getResortArea", "getCheckInDatesContentDescription", "checkInDates", "getFormattedDates", "getDateAsString", "date", "Ljava/util/Date;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationInfoAdapterPresenter {

    @NotNull
    private final Context context;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @Nullable
    private ResortFacilityInfoView view;

    @Inject
    public ReservationInfoAdapterPresenter(@NotNull Context context, @NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        this.context = context;
        this.dateTimeUtils = dateTimeUtils;
    }

    private final String getCheckInDatesContentDescription(String checkInDates) {
        return StringsKt.replace$default(checkInDates, SelfEncodeAnalyticsUtils.DEFAULT_EMPTY_VALUE, GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.check_in_dates_to)), false, 4, (Object) null);
    }

    private final String getDateAsString(Date date) {
        if (date != null) {
            return this.dateTimeUtils.getFormattedDate(date);
        }
        return null;
    }

    private final String getFormattedDates(ResortReservationModel model) {
        ResortItem reservation;
        ResortItem reservation2;
        String dateAsString = getDateAsString((model == null || (reservation2 = model.getReservation()) == null) ? null : reservation2.getStartDateTime());
        String dateAsString2 = getDateAsString((model == null || (reservation = model.getReservation()) == null) ? null : reservation.getEndDateTime());
        if (dateAsString == null || dateAsString2 == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(dateAsString);
        if (sb.length() > 0 && dateAsString2.length() > 0) {
            sb.append(" - ");
        }
        sb.append(dateAsString2);
        return sb.toString();
    }

    private final String getResortArea(ResortReservationModel model) {
        ResortItem reservation;
        x finderItem;
        String ancestorResortArea;
        if (model != null && (finderItem = model.getFinderItem()) != null && (ancestorResortArea = finderItem.getAncestorResortArea()) != null) {
            return ancestorResortArea;
        }
        if (model == null || (reservation = model.getReservation()) == null) {
            return null;
        }
        return reservation.getResortArea();
    }

    private final String getResortName(ResortReservationModel model) {
        ResortItem reservation;
        x finderItem;
        String name;
        if (model != null && (finderItem = model.getFinderItem()) != null && (name = finderItem.getName()) != null) {
            return name;
        }
        if (model == null || (reservation = model.getReservation()) == null) {
            return null;
        }
        return reservation.getName();
    }

    public final void setView(@Nullable ResortFacilityInfoView view) {
        this.view = view;
    }

    public final void setViewAndModel(@Nullable ReservationInfoAdapter.FacilityResortInfoViewHolder holder, @Nullable ResortReservationModel model) {
        ResortFacilityInfoView resortFacilityInfoView;
        ResortFacilityInfoView resortFacilityInfoView2;
        setView(holder);
        String resortName = getResortName(model);
        String resortArea = getResortArea(model);
        String formattedDates = getFormattedDates(model);
        if (resortName != null && resortName.length() != 0 && (resortFacilityInfoView2 = this.view) != null) {
            resortFacilityInfoView2.setResortName(resortName);
        }
        if (resortArea != null && resortArea.length() != 0 && (resortFacilityInfoView = this.view) != null) {
            resortFacilityInfoView.setResortArea(resortArea);
        }
        if (formattedDates == null || formattedDates.length() == 0) {
            return;
        }
        ResortFacilityInfoView resortFacilityInfoView3 = this.view;
        if (resortFacilityInfoView3 != null) {
            resortFacilityInfoView3.setResortDates(formattedDates);
        }
        ResortFacilityInfoView resortFacilityInfoView4 = this.view;
        if (resortFacilityInfoView4 != null) {
            resortFacilityInfoView4.setResortDatesContentDescription(getCheckInDatesContentDescription(formattedDates));
        }
    }
}
