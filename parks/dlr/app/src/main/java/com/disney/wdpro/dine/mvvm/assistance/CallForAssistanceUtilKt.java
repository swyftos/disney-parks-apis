package com.disney.wdpro.dine.mvvm.assistance;

import com.disney.wdpro.dine.mvvm.assistance.resources.OgasCantinaResourceWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"getPhoneNumber", "", "facilityId", "diningAssistancePhoneNumber", "wrapper", "Lcom/disney/wdpro/dine/mvvm/assistance/resources/OgasCantinaResourceWrapper;", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CallForAssistanceUtilKt {
    @NotNull
    public static final String getPhoneNumber(@NotNull String str, @NotNull String str2, @NotNull OgasCantinaResourceWrapper ogasCantinaResourceWrapper) {
        Intrinsics.checkNotNullParameter(str, "facilityId");
        Intrinsics.checkNotNullParameter(str2, "diningAssistancePhoneNumber");
        Intrinsics.checkNotNullParameter(ogasCantinaResourceWrapper, "wrapper");
        return Intrinsics.areEqual(ogasCantinaResourceWrapper.getDlrOgasCantinaFacilityId(), str) ? ogasCantinaResourceWrapper.getDlrOgasCantinaPhoneNumber() : str2;
    }
}
