package com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/FoodPodPickupQrData;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "qrCodeData", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "refreshIntervalSeconds", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "shortOrderId", "expirationDate", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getQrCodeData", "()Ljava/lang/String;", "getRefreshIntervalSeconds", "()I", "getShortOrderId", "getExpirationDate", "component1", "component2", "component3", "component4", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FoodPodPickupQrData {
    public static final int $stable = 0;

    @Nullable
    private final String expirationDate;

    @NotNull
    private final String qrCodeData;
    private final int refreshIntervalSeconds;

    @Nullable
    private final String shortOrderId;

    public FoodPodPickupQrData(@NotNull String str, int i, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(str, "qrCodeData");
        this.qrCodeData = str;
        this.refreshIntervalSeconds = i;
        this.shortOrderId = str2;
        this.expirationDate = str3;
    }

    public static /* synthetic */ FoodPodPickupQrData copy$default(FoodPodPickupQrData foodPodPickupQrData, String str, int i, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = foodPodPickupQrData.qrCodeData;
        }
        if ((i2 & 2) != 0) {
            i = foodPodPickupQrData.refreshIntervalSeconds;
        }
        if ((i2 & 4) != 0) {
            str2 = foodPodPickupQrData.shortOrderId;
        }
        if ((i2 & 8) != 0) {
            str3 = foodPodPickupQrData.expirationDate;
        }
        return foodPodPickupQrData.copy(str, i, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQrCodeData() {
        return this.qrCodeData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRefreshIntervalSeconds() {
        return this.refreshIntervalSeconds;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getShortOrderId() {
        return this.shortOrderId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getExpirationDate() {
        return this.expirationDate;
    }

    @NotNull
    public final FoodPodPickupQrData copy(@NotNull String qrCodeData, int refreshIntervalSeconds, @Nullable String shortOrderId, @Nullable String expirationDate) {
        Intrinsics.checkNotNullParameter(qrCodeData, "qrCodeData");
        return new FoodPodPickupQrData(qrCodeData, refreshIntervalSeconds, shortOrderId, expirationDate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FoodPodPickupQrData)) {
            return false;
        }
        FoodPodPickupQrData foodPodPickupQrData = (FoodPodPickupQrData) other;
        return Intrinsics.areEqual(this.qrCodeData, foodPodPickupQrData.qrCodeData) && this.refreshIntervalSeconds == foodPodPickupQrData.refreshIntervalSeconds && Intrinsics.areEqual(this.shortOrderId, foodPodPickupQrData.shortOrderId) && Intrinsics.areEqual(this.expirationDate, foodPodPickupQrData.expirationDate);
    }

    @Nullable
    public final String getExpirationDate() {
        return this.expirationDate;
    }

    @NotNull
    public final String getQrCodeData() {
        return this.qrCodeData;
    }

    public final int getRefreshIntervalSeconds() {
        return this.refreshIntervalSeconds;
    }

    @Nullable
    public final String getShortOrderId() {
        return this.shortOrderId;
    }

    public int hashCode() {
        int iHashCode = ((this.qrCodeData.hashCode() * 31) + Integer.hashCode(this.refreshIntervalSeconds)) * 31;
        String str = this.shortOrderId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.expirationDate;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FoodPodPickupQrData(qrCodeData=" + this.qrCodeData + ", refreshIntervalSeconds=" + this.refreshIntervalSeconds + ", shortOrderId=" + this.shortOrderId + ", expirationDate=" + this.expirationDate + ")";
    }

    public /* synthetic */ FoodPodPickupQrData(String str, int i, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3);
    }
}
