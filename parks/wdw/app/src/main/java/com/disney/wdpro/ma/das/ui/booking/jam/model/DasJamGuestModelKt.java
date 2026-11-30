package com.disney.wdpro.ma.das.ui.booking.jam.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"isPrimaryAndConflicted", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/ui/booking/jam/model/DasJamGuestModel;", "ma-das-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DasJamGuestModelKt {
    public static final boolean isPrimaryAndConflicted(@NotNull DasJamGuestModel dasJamGuestModel) {
        Intrinsics.checkNotNullParameter(dasJamGuestModel, "<this>");
        return dasJamGuestModel.isDasPrimary() && dasJamGuestModel.getConflictType() != DasJamConflictType.ELIGIBLE;
    }
}
