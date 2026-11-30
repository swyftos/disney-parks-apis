package com.disney.wdpro.photopass.services.dto;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B!\b\u0007\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBAnalyticsDTO;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "action", "", "data", "Lcom/disney/wdpro/photopass/services/dto/CBAnalyticsDataDTO;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBAnalyticsDataDTO;)V", "getAction", "()Ljava/lang/String;", "getData", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalyticsDataDTO;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBAnalyticsDTO implements Parcelable, Serializable {

    @NotNull
    public static final Parcelable.Creator<CBAnalyticsDTO> CREATOR = new Creator();

    @Nullable
    private final String action;

    @Nullable
    private final CBAnalyticsDataDTO data;

    @Metadata(k = ImageMetadata.COLOR_CORRECTION_ABERRATION_MODE, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CBAnalyticsDTO> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CBAnalyticsDTO createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CBAnalyticsDTO(parcel.readString(), parcel.readInt() == 0 ? null : CBAnalyticsDataDTO.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CBAnalyticsDTO[] newArray(int i) {
            return new CBAnalyticsDTO[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JsonCreator
    public CBAnalyticsDTO() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CBAnalyticsDTO copy$default(CBAnalyticsDTO cBAnalyticsDTO, String str, CBAnalyticsDataDTO cBAnalyticsDataDTO, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cBAnalyticsDTO.action;
        }
        if ((i & 2) != 0) {
            cBAnalyticsDataDTO = cBAnalyticsDTO.data;
        }
        return cBAnalyticsDTO.copy(str, cBAnalyticsDataDTO);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBAnalyticsDataDTO getData() {
        return this.data;
    }

    @NotNull
    public final CBAnalyticsDTO copy(@JsonProperty("action") @Nullable String action, @JsonProperty("data") @Nullable CBAnalyticsDataDTO data) {
        return new CBAnalyticsDTO(action, data);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBAnalyticsDTO)) {
            return false;
        }
        CBAnalyticsDTO cBAnalyticsDTO = (CBAnalyticsDTO) other;
        return Intrinsics.areEqual(this.action, cBAnalyticsDTO.action) && Intrinsics.areEqual(this.data, cBAnalyticsDTO.data);
    }

    @Nullable
    public final String getAction() {
        return this.action;
    }

    @Nullable
    public final CBAnalyticsDataDTO getData() {
        return this.data;
    }

    public int hashCode() {
        String str = this.action;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CBAnalyticsDataDTO cBAnalyticsDataDTO = this.data;
        return iHashCode + (cBAnalyticsDataDTO != null ? cBAnalyticsDataDTO.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBAnalyticsDTO(action=" + this.action + ", data=" + this.data + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.action);
        CBAnalyticsDataDTO cBAnalyticsDataDTO = this.data;
        if (cBAnalyticsDataDTO == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            cBAnalyticsDataDTO.writeToParcel(dest, flags);
        }
    }

    @JsonCreator
    public CBAnalyticsDTO(@JsonProperty("action") @Nullable String str, @JsonProperty("data") @Nullable CBAnalyticsDataDTO cBAnalyticsDataDTO) {
        this.action = str;
        this.data = cBAnalyticsDataDTO;
    }

    public /* synthetic */ CBAnalyticsDTO(String str, CBAnalyticsDataDTO cBAnalyticsDataDTO, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : cBAnalyticsDataDTO);
    }
}
