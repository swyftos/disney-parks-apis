package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/CreateFlexBookingRequestBodyV2;", "", "disneyInternalUse01", "", "disneyInternalUse02", "disneyInternalUse03", "offerId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDisneyInternalUse01", "()Ljava/lang/String;", "getDisneyInternalUse02", "getDisneyInternalUse03", "getOfferId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreateFlexBookingRequestBodyV2 {

    @NotNull
    private final String disneyInternalUse01;

    @NotNull
    private final String disneyInternalUse02;

    @NotNull
    private final String disneyInternalUse03;

    @NotNull
    private final String offerId;

    public CreateFlexBookingRequestBodyV2(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "disneyInternalUse01");
        Intrinsics.checkNotNullParameter(str2, "disneyInternalUse02");
        Intrinsics.checkNotNullParameter(str3, "disneyInternalUse03");
        Intrinsics.checkNotNullParameter(str4, "offerId");
        this.disneyInternalUse01 = str;
        this.disneyInternalUse02 = str2;
        this.disneyInternalUse03 = str3;
        this.offerId = str4;
    }

    public static /* synthetic */ CreateFlexBookingRequestBodyV2 copy$default(CreateFlexBookingRequestBodyV2 createFlexBookingRequestBodyV2, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = createFlexBookingRequestBodyV2.disneyInternalUse01;
        }
        if ((i & 2) != 0) {
            str2 = createFlexBookingRequestBodyV2.disneyInternalUse02;
        }
        if ((i & 4) != 0) {
            str3 = createFlexBookingRequestBodyV2.disneyInternalUse03;
        }
        if ((i & 8) != 0) {
            str4 = createFlexBookingRequestBodyV2.offerId;
        }
        return createFlexBookingRequestBodyV2.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDisneyInternalUse01() {
        return this.disneyInternalUse01;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisneyInternalUse02() {
        return this.disneyInternalUse02;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisneyInternalUse03() {
        return this.disneyInternalUse03;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    @NotNull
    public final CreateFlexBookingRequestBodyV2 copy(@NotNull String disneyInternalUse01, @NotNull String disneyInternalUse02, @NotNull String disneyInternalUse03, @NotNull String offerId) {
        Intrinsics.checkNotNullParameter(disneyInternalUse01, "disneyInternalUse01");
        Intrinsics.checkNotNullParameter(disneyInternalUse02, "disneyInternalUse02");
        Intrinsics.checkNotNullParameter(disneyInternalUse03, "disneyInternalUse03");
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        return new CreateFlexBookingRequestBodyV2(disneyInternalUse01, disneyInternalUse02, disneyInternalUse03, offerId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateFlexBookingRequestBodyV2)) {
            return false;
        }
        CreateFlexBookingRequestBodyV2 createFlexBookingRequestBodyV2 = (CreateFlexBookingRequestBodyV2) other;
        return Intrinsics.areEqual(this.disneyInternalUse01, createFlexBookingRequestBodyV2.disneyInternalUse01) && Intrinsics.areEqual(this.disneyInternalUse02, createFlexBookingRequestBodyV2.disneyInternalUse02) && Intrinsics.areEqual(this.disneyInternalUse03, createFlexBookingRequestBodyV2.disneyInternalUse03) && Intrinsics.areEqual(this.offerId, createFlexBookingRequestBodyV2.offerId);
    }

    @NotNull
    public final String getDisneyInternalUse01() {
        return this.disneyInternalUse01;
    }

    @NotNull
    public final String getDisneyInternalUse02() {
        return this.disneyInternalUse02;
    }

    @NotNull
    public final String getDisneyInternalUse03() {
        return this.disneyInternalUse03;
    }

    @NotNull
    public final String getOfferId() {
        return this.offerId;
    }

    public int hashCode() {
        return (((((this.disneyInternalUse01.hashCode() * 31) + this.disneyInternalUse02.hashCode()) * 31) + this.disneyInternalUse03.hashCode()) * 31) + this.offerId.hashCode();
    }

    @NotNull
    public String toString() {
        return "CreateFlexBookingRequestBodyV2(disneyInternalUse01=" + this.disneyInternalUse01 + ", disneyInternalUse02=" + this.disneyInternalUse02 + ", disneyInternalUse03=" + this.disneyInternalUse03 + ", offerId=" + this.offerId + ")";
    }

    public /* synthetic */ CreateFlexBookingRequestBodyV2(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, str4);
    }
}
