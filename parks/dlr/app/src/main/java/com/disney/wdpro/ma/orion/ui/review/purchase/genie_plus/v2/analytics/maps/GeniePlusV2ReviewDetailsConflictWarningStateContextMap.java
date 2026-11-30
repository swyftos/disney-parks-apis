package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics.maps;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/maps/GeniePlusV2ReviewDetailsConflictWarningStateContextMap;", "", "alertMessage", "", "<init>", "(Ljava/lang/String;)V", "build", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GeniePlusV2ReviewDetailsConflictWarningStateContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String alertMessage;

    public GeniePlusV2ReviewDetailsConflictWarningStateContextMap(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "alertMessage");
        this.alertMessage = str;
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("alert.message", this.alertMessage), TuplesKt.to("user.alert", "CONFLICT")});
    }
}
