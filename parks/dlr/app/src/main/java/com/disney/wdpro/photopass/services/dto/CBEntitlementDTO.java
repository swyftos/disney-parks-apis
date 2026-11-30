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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BE\b\u0007\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u001aHÖ\u0001J\t\u0010 \u001a\u00020\u0004HÖ\u0001J\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001aR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006&"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBEntitlementDTO;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "title", "", "subtitle", "disclaimer", "caption", "analytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalyticsDTO;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBAnalyticsDTO;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getDisclaimer", "getCaption", "getAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalyticsDTO;", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBEntitlementDTO implements Parcelable, Serializable {

    @NotNull
    public static final Parcelable.Creator<CBEntitlementDTO> CREATOR = new Creator();

    @Nullable
    private final CBAnalyticsDTO analytics;

    @Nullable
    private final String caption;

    @Nullable
    private final String disclaimer;

    @Nullable
    private final String subtitle;

    @Nullable
    private final String title;

    @Metadata(k = ImageMetadata.COLOR_CORRECTION_ABERRATION_MODE, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CBEntitlementDTO> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CBEntitlementDTO createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CBEntitlementDTO(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : CBAnalyticsDTO.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CBEntitlementDTO[] newArray(int i) {
            return new CBEntitlementDTO[i];
        }
    }

    @JsonCreator
    public CBEntitlementDTO() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ CBEntitlementDTO copy$default(CBEntitlementDTO cBEntitlementDTO, String str, String str2, String str3, String str4, CBAnalyticsDTO cBAnalyticsDTO, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cBEntitlementDTO.title;
        }
        if ((i & 2) != 0) {
            str2 = cBEntitlementDTO.subtitle;
        }
        if ((i & 4) != 0) {
            str3 = cBEntitlementDTO.disclaimer;
        }
        if ((i & 8) != 0) {
            str4 = cBEntitlementDTO.caption;
        }
        if ((i & 16) != 0) {
            cBAnalyticsDTO = cBEntitlementDTO.analytics;
        }
        CBAnalyticsDTO cBAnalyticsDTO2 = cBAnalyticsDTO;
        String str5 = str3;
        return cBEntitlementDTO.copy(str, str2, str5, str4, cBAnalyticsDTO2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisclaimer() {
        return this.disclaimer;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCaption() {
        return this.caption;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBAnalyticsDTO getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final CBEntitlementDTO copy(@JsonProperty("title") @Nullable String title, @JsonProperty("subtitle") @Nullable String subtitle, @JsonProperty("disclaimer") @Nullable String disclaimer, @JsonProperty("caption") @Nullable String caption, @JsonProperty("analytics") @Nullable CBAnalyticsDTO analytics) {
        return new CBEntitlementDTO(title, subtitle, disclaimer, caption, analytics);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBEntitlementDTO)) {
            return false;
        }
        CBEntitlementDTO cBEntitlementDTO = (CBEntitlementDTO) other;
        return Intrinsics.areEqual(this.title, cBEntitlementDTO.title) && Intrinsics.areEqual(this.subtitle, cBEntitlementDTO.subtitle) && Intrinsics.areEqual(this.disclaimer, cBEntitlementDTO.disclaimer) && Intrinsics.areEqual(this.caption, cBEntitlementDTO.caption) && Intrinsics.areEqual(this.analytics, cBEntitlementDTO.analytics);
    }

    @Nullable
    public final CBAnalyticsDTO getAnalytics() {
        return this.analytics;
    }

    @Nullable
    public final String getCaption() {
        return this.caption;
    }

    @Nullable
    public final String getDisclaimer() {
        return this.disclaimer;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.disclaimer;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.caption;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        CBAnalyticsDTO cBAnalyticsDTO = this.analytics;
        return iHashCode4 + (cBAnalyticsDTO != null ? cBAnalyticsDTO.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBEntitlementDTO(title=" + this.title + ", subtitle=" + this.subtitle + ", disclaimer=" + this.disclaimer + ", caption=" + this.caption + ", analytics=" + this.analytics + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.title);
        dest.writeString(this.subtitle);
        dest.writeString(this.disclaimer);
        dest.writeString(this.caption);
        CBAnalyticsDTO cBAnalyticsDTO = this.analytics;
        if (cBAnalyticsDTO == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            cBAnalyticsDTO.writeToParcel(dest, flags);
        }
    }

    @JsonCreator
    public CBEntitlementDTO(@JsonProperty("title") @Nullable String str, @JsonProperty("subtitle") @Nullable String str2, @JsonProperty("disclaimer") @Nullable String str3, @JsonProperty("caption") @Nullable String str4, @JsonProperty("analytics") @Nullable CBAnalyticsDTO cBAnalyticsDTO) {
        this.title = str;
        this.subtitle = str2;
        this.disclaimer = str3;
        this.caption = str4;
        this.analytics = cBAnalyticsDTO;
    }

    public /* synthetic */ CBEntitlementDTO(String str, String str2, String str3, String str4, CBAnalyticsDTO cBAnalyticsDTO, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : cBAnalyticsDTO);
    }
}
