package com.disney.wdpro.opp.dine.data.services.order.moo.model;

import com.disney.wdpro.opp.dine.data.services.util.OppSerializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/MooGeolocationCoordinates;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppSerializable;", "lat", "", "long", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;)V", "getLat", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLong", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MooGeolocationCoordinates implements OppSerializable {
    public static final int $stable = 0;

    @Nullable
    private final Double lat;

    @Nullable
    private final Double long;

    public MooGeolocationCoordinates(@Nullable Double d, @Nullable Double d2) {
        this.lat = d;
        this.long = d2;
    }

    @Nullable
    public final Double getLat() {
        return this.lat;
    }

    @Nullable
    public final Double getLong() {
        return this.long;
    }
}
