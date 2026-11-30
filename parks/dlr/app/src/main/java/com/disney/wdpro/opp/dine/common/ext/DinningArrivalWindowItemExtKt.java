package com.disney.wdpro.opp.dine.common.ext;

import java.util.List;
import jo.i;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ljo/i;", "", "isEmpty", "(Ljo/i;)Z", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DinningArrivalWindowItemExtKt {
    public static final boolean isEmpty(@NotNull i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        return Intrinsics.areEqual(iVar, new i((List) null, false, 0L, 7, (DefaultConstructorMarker) null));
    }
}
