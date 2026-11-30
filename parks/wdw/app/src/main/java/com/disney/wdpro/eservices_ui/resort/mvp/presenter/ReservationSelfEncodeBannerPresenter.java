package com.disney.wdpro.eservices_ui.resort.mvp.presenter;

import com.disney.wdpro.eservices_ui.key.utils.PreferencesUtils;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.SelfEncodeBannerContent;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.SelfEncodeCTABanner;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.adapters.ResortSelfEncodeBannerAdapter;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.adapters.SelfEncodeBannerItem;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.view.ResortSelfEncodeBannerView;
import com.disney.wdpro.service.model.resort.ResortItem;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u001c\u0010\n\u001a\u00020\t2\n\u0010\u000b\u001a\u00060\fR\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/ReservationSelfEncodeBannerPresenter;", "", "preferencesUtils", "Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;", "<init>", "(Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;)V", "view", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/view/ResortSelfEncodeBannerView;", "setView", "", "setViewAndHolder", "holder", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/adapters/ResortSelfEncodeBannerAdapter$ResortSelfEncodeBannerViewHolder;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/adapters/ResortSelfEncodeBannerAdapter;", "item", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/adapters/SelfEncodeBannerItem;", "onCancelIconTap", "resortItem", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationSelfEncodeBannerPresenter {

    @NotNull
    private final PreferencesUtils preferencesUtils;

    @Nullable
    private ResortSelfEncodeBannerView view;

    @Inject
    public ReservationSelfEncodeBannerPresenter(@NotNull PreferencesUtils preferencesUtils) {
        Intrinsics.checkNotNullParameter(preferencesUtils, "preferencesUtils");
        this.preferencesUtils = preferencesUtils;
    }

    public final void onCancelIconTap(@Nullable ResortItem resortItem) {
        this.preferencesUtils.saveBannerValue(resortItem != null ? resortItem.getReservationNumber() : null, false);
        ResortSelfEncodeBannerView resortSelfEncodeBannerView = this.view;
        if (resortSelfEncodeBannerView != null) {
            resortSelfEncodeBannerView.hideBanner(resortItem);
        }
    }

    public final void setView(@NotNull ResortSelfEncodeBannerView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    public final void setViewAndHolder(@NotNull ResortSelfEncodeBannerAdapter.ResortSelfEncodeBannerViewHolder holder, @Nullable SelfEncodeBannerItem item) {
        SelfEncodeBannerContent reservationBannerInfo;
        ResortItem reservation;
        ResortItem reservation2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        setView(holder);
        if (item == null || (reservationBannerInfo = item.getReservationBannerInfo()) == null) {
            return;
        }
        String title = reservationBannerInfo.getTitle();
        String titleAccessibility = reservationBannerInfo.getTitleAccessibility();
        String description = reservationBannerInfo.getDescription();
        String descriptionAccessibility = reservationBannerInfo.getDescriptionAccessibility();
        ResortSelfEncodeBannerView resortSelfEncodeBannerView = this.view;
        if (resortSelfEncodeBannerView != null) {
            if (title.length() > 0 && titleAccessibility.length() > 0) {
                resortSelfEncodeBannerView.setBannerTitle(title, titleAccessibility);
            }
            if (description.length() > 0) {
                resortSelfEncodeBannerView.setBannerDescription(description, descriptionAccessibility);
                ResortReservationModel resortReservationModel = item.getResortReservationModel();
                String reservationNumber = (resortReservationModel == null || (reservation2 = resortReservationModel.getReservation()) == null) ? null : reservation2.getReservationNumber();
                ResortReservationModel resortReservationModel2 = item.getResortReservationModel();
                String facilityId = (resortReservationModel2 == null || (reservation = resortReservationModel2.getReservation()) == null) ? null : reservation.getFacilityId();
                SelfEncodeCTABanner selfEncodeCTABanner = (SelfEncodeCTABanner) CollectionsKt.firstOrNull(item.getReservationBannerInfo().getCta());
                ResortReservationModel resortReservationModel3 = item.getResortReservationModel();
                resortSelfEncodeBannerView.setBannerLinkOnDescription(reservationNumber, facilityId, selfEncodeCTABanner, resortReservationModel3 != null ? resortReservationModel3.getReservation() : null);
            }
        }
    }
}
