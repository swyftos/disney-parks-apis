package com.disney.wdpro.dine.mvvm.booking.confirm;

import com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&J\n\u0010\b\u001a\u0004\u0018\u00010\u0005H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/SpecialRequestStoreHelper;", "", "saveSpecialRequests", "", "specialRequestsModel", "Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsModel;", "goBack", "", "getSavedSpecialRequests", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SpecialRequestStoreHelper {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void saveSpecialRequests$default(SpecialRequestStoreHelper specialRequestStoreHelper, SpecialRequestsModel specialRequestsModel, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: saveSpecialRequests");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        specialRequestStoreHelper.saveSpecialRequests(specialRequestsModel, z);
    }

    @Nullable
    SpecialRequestsModel getSavedSpecialRequests();

    void saveSpecialRequests(@NotNull SpecialRequestsModel specialRequestsModel, boolean goBack);
}
