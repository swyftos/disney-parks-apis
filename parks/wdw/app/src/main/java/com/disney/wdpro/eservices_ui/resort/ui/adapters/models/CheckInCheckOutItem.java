package com.disney.wdpro.eservices_ui.resort.ui.adapters.models;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.eservices_ui.resort.config.ResortSection;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/models/CheckInCheckOutItem;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "resortReservationModel", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;)V", "", "getViewType", "()I", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "getResortReservationModel", "()Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInCheckOutItem implements g {

    @Nullable
    private final ResortReservationModel resortReservationModel;

    public CheckInCheckOutItem(@Nullable ResortReservationModel resortReservationModel) {
        this.resortReservationModel = resortReservationModel;
    }

    @Nullable
    public final ResortReservationModel getResortReservationModel() {
        return this.resortReservationModel;
    }

    public int getViewType() {
        return ResortSection.CHECK_IN_CHECK_OUT_TIMES_SECTION;
    }
}
