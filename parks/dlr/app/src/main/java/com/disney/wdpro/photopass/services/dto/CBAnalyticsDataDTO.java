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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\b\u0007\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\fHÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\fR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBAnalyticsDataDTO;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "linkCategory", "", "<init>", "(Ljava/lang/String;)V", "getLinkCategory", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBAnalyticsDataDTO implements Parcelable, Serializable {

    @NotNull
    public static final Parcelable.Creator<CBAnalyticsDataDTO> CREATOR = new Creator();

    @Nullable
    private final String linkCategory;

    @Metadata(k = ImageMetadata.COLOR_CORRECTION_ABERRATION_MODE, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CBAnalyticsDataDTO> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CBAnalyticsDataDTO createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CBAnalyticsDataDTO(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CBAnalyticsDataDTO[] newArray(int i) {
            return new CBAnalyticsDataDTO[i];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JsonCreator
    public CBAnalyticsDataDTO() {
        String str = null;
        this(str, 1, str);
    }

    public static /* synthetic */ CBAnalyticsDataDTO copy$default(CBAnalyticsDataDTO cBAnalyticsDataDTO, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cBAnalyticsDataDTO.linkCategory;
        }
        return cBAnalyticsDataDTO.copy(str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLinkCategory() {
        return this.linkCategory;
    }

    @NotNull
    public final CBAnalyticsDataDTO copy(@JsonProperty("linkCategory") @Nullable String linkCategory) {
        return new CBAnalyticsDataDTO(linkCategory);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CBAnalyticsDataDTO) && Intrinsics.areEqual(this.linkCategory, ((CBAnalyticsDataDTO) other).linkCategory);
    }

    @Nullable
    public final String getLinkCategory() {
        return this.linkCategory;
    }

    public int hashCode() {
        String str = this.linkCategory;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return "CBAnalyticsDataDTO(linkCategory=" + this.linkCategory + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.linkCategory);
    }

    @JsonCreator
    public CBAnalyticsDataDTO(@JsonProperty("linkCategory") @Nullable String str) {
        this.linkCategory = str;
    }

    public /* synthetic */ CBAnalyticsDataDTO(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }
}
