package com.disney.wdpro.dinecheckin.services.walkup.model;

import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\u0004\b\t\u0010\nR\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR!\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/walkup/model/WalkUpReservationsResponse;", "Ljava/io/Serializable;", "links", "", "", CheckInServiceConstantsKt.PATH_RESERVATIONS, "Ljava/util/ArrayList;", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/Reservation;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/util/Map;Ljava/util/ArrayList;)V", "getLinks", "()Ljava/util/Map;", "getReservations", "()Ljava/util/ArrayList;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WalkUpReservationsResponse implements Serializable {
    public static final int $stable = 8;

    @Nullable
    private final Map<String, String> links;

    @NotNull
    private final ArrayList<Reservation> reservations;

    public WalkUpReservationsResponse(@Nullable Map<String, String> map, @NotNull ArrayList<Reservation> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, CheckInServiceConstantsKt.PATH_RESERVATIONS);
        this.links = map;
        this.reservations = arrayList;
    }

    @Nullable
    public final Map<String, String> getLinks() {
        return this.links;
    }

    @NotNull
    public final ArrayList<Reservation> getReservations() {
        return this.reservations;
    }
}
