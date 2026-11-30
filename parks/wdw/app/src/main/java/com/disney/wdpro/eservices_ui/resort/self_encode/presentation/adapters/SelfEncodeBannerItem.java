package com.disney.wdpro.eservices_ui.resort.self_encode.presentation.adapters;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.eservices_ui.resort.config.ResortSection;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.SelfEncodeBannerContent;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/adapters/SelfEncodeBannerItem;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeBannerContent;", "reservationBannerInfo", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "resortReservationModel", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeBannerContent;Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;)V", "", "getViewType", "()I", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeBannerContent;", "getReservationBannerInfo", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeBannerContent;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "getResortReservationModel", "()Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SelfEncodeBannerItem implements g {

    @Nullable
    private final SelfEncodeBannerContent reservationBannerInfo;

    @Nullable
    private final ResortReservationModel resortReservationModel;

    public SelfEncodeBannerItem(@Nullable SelfEncodeBannerContent selfEncodeBannerContent, @Nullable ResortReservationModel resortReservationModel) {
        this.reservationBannerInfo = selfEncodeBannerContent;
        this.resortReservationModel = resortReservationModel;
    }

    @Nullable
    public final SelfEncodeBannerContent getReservationBannerInfo() {
        return this.reservationBannerInfo;
    }

    @Nullable
    public final ResortReservationModel getResortReservationModel() {
        return this.resortReservationModel;
    }

    public int getViewType() {
        return ResortSection.SELF_ENCODE_BANNER_SECTION;
    }
}
