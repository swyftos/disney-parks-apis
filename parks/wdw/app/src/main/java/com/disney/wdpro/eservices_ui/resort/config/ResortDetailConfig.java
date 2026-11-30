package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.eservices_ui.commons.checkout.ui.CheckoutAdapterViewModel;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.SelfEncodeBannerContent;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.adapters.SelfEncodeBannerItem;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.models.CheckInCheckOutItem;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.models.DirectToRoomItem;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.models.ReservationInfoItem;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.models.ResortAddressItem;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.models.ResortCtaItem;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.models.ResortOlciItem;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.models.RoomInfoItem;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.models.RoomNumberItem;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.models.TravelPartyItem;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.models.ViewMyPlansItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/config/ResortDetailConfig;", "", "<init>", "()V", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "resortReservationModel", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeBannerContent;", "selfEncodeBannerContent", "", "Lcom/disney/wdpro/commons/adapter/g;", "getSections", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeBannerContent;)Ljava/util/List;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResortDetailConfig {
    @NotNull
    public final List<g> getSections(@Nullable ResortReservationModel resortReservationModel, @Nullable SelfEncodeBannerContent selfEncodeBannerContent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SelfEncodeBannerItem(selfEncodeBannerContent, resortReservationModel));
        arrayList.add(new ReservationInfoItem(resortReservationModel));
        arrayList.add(new DirectToRoomItem(resortReservationModel));
        arrayList.add(new CheckoutAdapterViewModel(resortReservationModel != null ? resortReservationModel.getReservation() : null, (String) null, Integer.valueOf(ResortSection.CHECK_OUT_SECTION)));
        arrayList.add(new ResortOlciItem(resortReservationModel));
        arrayList.add(new RoomNumberItem(resortReservationModel));
        arrayList.add(new ResortCtaItem(resortReservationModel));
        arrayList.add(new RoomInfoItem(resortReservationModel));
        arrayList.add(new TravelPartyItem(resortReservationModel));
        arrayList.add(new ResortAddressItem(resortReservationModel));
        arrayList.add(new CheckInCheckOutItem(resortReservationModel));
        arrayList.add(new ViewMyPlansItem(resortReservationModel));
        return arrayList;
    }
}
