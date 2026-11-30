package com.disney.wdpro.photopass.services.model.titus.request;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/titus/request/TitusItemGuestRequest;", "", "guestIdType", "", "guestIdValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getGuestIdType", "()Ljava/lang/String;", "getGuestIdValue", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class TitusItemGuestRequest {

    @NotNull
    private final String guestIdType;

    @Nullable
    private final String guestIdValue;

    public TitusItemGuestRequest(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "guestIdType");
        this.guestIdType = str;
        this.guestIdValue = str2;
    }

    public static /* synthetic */ TitusItemGuestRequest copy$default(TitusItemGuestRequest titusItemGuestRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = titusItemGuestRequest.guestIdType;
        }
        if ((i & 2) != 0) {
            str2 = titusItemGuestRequest.guestIdValue;
        }
        return titusItemGuestRequest.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestIdType() {
        return this.guestIdType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGuestIdValue() {
        return this.guestIdValue;
    }

    @NotNull
    public final TitusItemGuestRequest copy(@NotNull String guestIdType, @Nullable String guestIdValue) {
        Intrinsics.checkNotNullParameter(guestIdType, "guestIdType");
        return new TitusItemGuestRequest(guestIdType, guestIdValue);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TitusItemGuestRequest)) {
            return false;
        }
        TitusItemGuestRequest titusItemGuestRequest = (TitusItemGuestRequest) other;
        return Intrinsics.areEqual(this.guestIdType, titusItemGuestRequest.guestIdType) && Intrinsics.areEqual(this.guestIdValue, titusItemGuestRequest.guestIdValue);
    }

    @NotNull
    public final String getGuestIdType() {
        return this.guestIdType;
    }

    @Nullable
    public final String getGuestIdValue() {
        return this.guestIdValue;
    }

    public int hashCode() {
        int iHashCode = this.guestIdType.hashCode() * 31;
        String str = this.guestIdValue;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "TitusItemGuestRequest(guestIdType=" + this.guestIdType + ", guestIdValue=" + this.guestIdValue + ")";
    }
}
