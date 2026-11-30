package com.disney.wdpro.dine.mvvm.specialrequests.adapter;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestSelectionModel;", "specialRequests", "<init>", "(Ljava/util/List;)V", "", "getViewType", "()I", "Ljava/util/List;", "getSpecialRequests", "()Ljava/util/List;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DietaryRequestsRecyclerModel implements com.disney.wdpro.commons.adapter.g {

    @Nullable
    private final List<SpecialRequestSelectionModel> specialRequests;

    public DietaryRequestsRecyclerModel(@Nullable List<SpecialRequestSelectionModel> list) {
        this.specialRequests = list;
    }

    @Nullable
    public final List<SpecialRequestSelectionModel> getSpecialRequests() {
        return this.specialRequests;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 301;
    }
}
