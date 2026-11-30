package com.disney.wdpro.virtualqueue.service.model;

import com.disney.wdpro.transportation.car_finder_ui.util.AESDecryptionHandler;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0002\u001a\u00020\u00038F¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u00020\u00058F¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0017R\u0013\u0010\u0006\u001a\u00020\u00038F¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\u0007\u001a\u00020\u00038F¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\b\u001a\u00020\u00038F¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0013\u0010\t\u001a\u00020\u00038F¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0013\u0010\n\u001a\u00020\u00058F¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0013\u0010\u000b\u001a\u00020\u00038F¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0013\u0010\f\u001a\u00020\u00038F¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0011\u001a\u00020\u00038F¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0013\u0010\u0012\u001a\u00020\u00058F¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0017¨\u0006$"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/model/TripGuest;", "Ljava/io/Serializable;", "id", "", "isSelected", "", "displayName", "firstName", "lastName", "characterId", "primary", "passNumber", "ticketType", "orderDetails", "Lcom/disney/wdpro/virtualqueue/service/model/TripGuestOrderDetails;", "ineligibleReason", "Lcom/disney/wdpro/virtualqueue/service/model/TripGuestIneligibleReason;", "segment", "isOnboarded", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/virtualqueue/service/model/TripGuestOrderDetails;Lcom/disney/wdpro/virtualqueue/service/model/TripGuestIneligibleReason;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "()Z", "getDisplayName", "getFirstName", "getLastName", "getCharacterId", "getPrimary", "getPassNumber", "getTicketType", "getOrderDetails", "()Lcom/disney/wdpro/virtualqueue/service/model/TripGuestOrderDetails;", "getIneligibleReason", "()Lcom/disney/wdpro/virtualqueue/service/model/TripGuestIneligibleReason;", "getSegment", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TripGuest implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private final String characterId;

    @NotNull
    private final String displayName;

    @NotNull
    private final String firstName;

    @NotNull
    private final String id;

    @Nullable
    private final TripGuestIneligibleReason ineligibleReason;
    private final boolean isOnboarded;
    private final boolean isSelected;

    @NotNull
    private final String lastName;

    @Nullable
    private final TripGuestOrderDetails orderDetails;

    @NotNull
    private final String passNumber;
    private final boolean primary;

    @NotNull
    private final String segment;

    @NotNull
    private final String ticketType;

    public TripGuest() {
        this(null, false, null, null, null, null, false, null, null, null, null, null, false, 8191, null);
    }

    @NotNull
    public final String getCharacterId() {
        String str = this.characterId;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getDisplayName() {
        String str = this.displayName;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getFirstName() {
        String str = this.firstName;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getId() {
        String str = this.id;
        return str == null ? "" : str;
    }

    @Nullable
    public final TripGuestIneligibleReason getIneligibleReason() {
        return this.ineligibleReason;
    }

    @NotNull
    public final String getLastName() {
        String str = this.lastName;
        return str == null ? "" : str;
    }

    @Nullable
    public final TripGuestOrderDetails getOrderDetails() {
        return this.orderDetails;
    }

    @NotNull
    public final String getPassNumber() {
        String str = this.passNumber;
        return str == null ? "" : str;
    }

    public final boolean getPrimary() {
        return this.primary;
    }

    @NotNull
    public final String getSegment() {
        String str = this.segment;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getTicketType() {
        String str = this.ticketType;
        return str == null ? "TICKET" : str;
    }

    /* JADX INFO: renamed from: isOnboarded, reason: from getter */
    public final boolean getIsOnboarded() {
        return this.isOnboarded;
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public TripGuest(@NotNull String str, boolean z, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, boolean z2, @NotNull String str6, @NotNull String str7, @Nullable TripGuestOrderDetails tripGuestOrderDetails, @Nullable TripGuestIneligibleReason tripGuestIneligibleReason, @NotNull String str8, boolean z3) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "displayName");
        Intrinsics.checkNotNullParameter(str3, "firstName");
        Intrinsics.checkNotNullParameter(str4, "lastName");
        Intrinsics.checkNotNullParameter(str5, "characterId");
        Intrinsics.checkNotNullParameter(str6, "passNumber");
        Intrinsics.checkNotNullParameter(str7, "ticketType");
        Intrinsics.checkNotNullParameter(str8, "segment");
        this.id = str;
        this.isSelected = z;
        this.displayName = str2;
        this.firstName = str3;
        this.lastName = str4;
        this.characterId = str5;
        this.primary = z2;
        this.passNumber = str6;
        this.ticketType = str7;
        this.orderDetails = tripGuestOrderDetails;
        this.ineligibleReason = tripGuestIneligibleReason;
        this.segment = str8;
        this.isOnboarded = z3;
    }

    public /* synthetic */ TripGuest(String str, boolean z, String str2, String str3, String str4, String str5, boolean z2, String str6, String str7, TripGuestOrderDetails tripGuestOrderDetails, TripGuestIneligibleReason tripGuestIneligibleReason, String str8, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? "" : str5, (i & 64) != 0 ? false : z2, (i & AESDecryptionHandler.AUTHENTICATION_TAG_LENGTH) != 0 ? "" : str6, (i & 256) != 0 ? "TICKET" : str7, (i & 512) != 0 ? null : tripGuestOrderDetails, (i & 1024) == 0 ? tripGuestIneligibleReason : null, (i & 2048) == 0 ? str8 : "", (i & 4096) != 0 ? false : z3);
    }
}
