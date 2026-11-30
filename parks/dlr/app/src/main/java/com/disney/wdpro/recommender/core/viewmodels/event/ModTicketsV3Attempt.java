package com.disney.wdpro.recommender.core.viewmodels.event;

import com.disney.wdpro.recommender.services.model.V3TicketModsResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/recommender/core/viewmodels/event/ModTicketsV3Attempt;", "", "modticketsResponse", "Lcom/disney/wdpro/recommender/services/model/V3TicketModsResponse;", "error", "", "<init>", "(Lcom/disney/wdpro/recommender/services/model/V3TicketModsResponse;Ljava/lang/String;)V", "getModticketsResponse", "()Lcom/disney/wdpro/recommender/services/model/V3TicketModsResponse;", "getError", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ModTicketsV3Attempt {
    public static final int $stable = 8;

    @Nullable
    private final String error;

    @Nullable
    private final V3TicketModsResponse modticketsResponse;

    /* JADX WARN: Illegal instructions before constructor call */
    public ModTicketsV3Attempt() {
        V3TicketModsResponse v3TicketModsResponse = null;
        this(v3TicketModsResponse, v3TicketModsResponse, 3, v3TicketModsResponse);
    }

    public static /* synthetic */ ModTicketsV3Attempt copy$default(ModTicketsV3Attempt modTicketsV3Attempt, V3TicketModsResponse v3TicketModsResponse, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            v3TicketModsResponse = modTicketsV3Attempt.modticketsResponse;
        }
        if ((i & 2) != 0) {
            str = modTicketsV3Attempt.error;
        }
        return modTicketsV3Attempt.copy(v3TicketModsResponse, str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final V3TicketModsResponse getModticketsResponse() {
        return this.modticketsResponse;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getError() {
        return this.error;
    }

    @NotNull
    public final ModTicketsV3Attempt copy(@Nullable V3TicketModsResponse modticketsResponse, @Nullable String error) {
        return new ModTicketsV3Attempt(modticketsResponse, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModTicketsV3Attempt)) {
            return false;
        }
        ModTicketsV3Attempt modTicketsV3Attempt = (ModTicketsV3Attempt) other;
        return Intrinsics.areEqual(this.modticketsResponse, modTicketsV3Attempt.modticketsResponse) && Intrinsics.areEqual(this.error, modTicketsV3Attempt.error);
    }

    @Nullable
    public final String getError() {
        return this.error;
    }

    @Nullable
    public final V3TicketModsResponse getModticketsResponse() {
        return this.modticketsResponse;
    }

    public int hashCode() {
        V3TicketModsResponse v3TicketModsResponse = this.modticketsResponse;
        int iHashCode = (v3TicketModsResponse == null ? 0 : v3TicketModsResponse.hashCode()) * 31;
        String str = this.error;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ModTicketsV3Attempt(modticketsResponse=" + this.modticketsResponse + ", error=" + this.error + ")";
    }

    public ModTicketsV3Attempt(@Nullable V3TicketModsResponse v3TicketModsResponse, @Nullable String str) {
        this.modticketsResponse = v3TicketModsResponse;
        this.error = str;
    }

    public /* synthetic */ ModTicketsV3Attempt(V3TicketModsResponse v3TicketModsResponse, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : v3TicketModsResponse, (i & 2) != 0 ? null : str);
    }
}
