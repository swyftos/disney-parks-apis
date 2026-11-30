package com.disney.wdpro.friendsservices.model.dto;

import com.disney.wdpro.friendsservices.model.AccessClassificationType;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/dto/AccessClassificationTypeToDTO;", "Ljava/io/Serializable;", "accessClassification", "Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;", "<init>", "(Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;)V", "getAccessClassification", "()Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;", "setAccessClassification", "component1", "copy", "equals", StringUtils.EMPTY, "other", StringUtils.EMPTY, "hashCode", StringUtils.EMPTY, "toString", StringUtils.EMPTY, "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AccessClassificationTypeToDTO implements Serializable {

    @SerializedName("accessClassificationCode")
    @Nullable
    private AccessClassificationType accessClassification;

    /* JADX WARN: Illegal instructions before constructor call */
    public AccessClassificationTypeToDTO() {
        AccessClassificationType accessClassificationType = null;
        this(accessClassificationType, 1, accessClassificationType);
    }

    public static /* synthetic */ AccessClassificationTypeToDTO copy$default(AccessClassificationTypeToDTO accessClassificationTypeToDTO, AccessClassificationType accessClassificationType, int i, Object obj) {
        if ((i & 1) != 0) {
            accessClassificationType = accessClassificationTypeToDTO.accessClassification;
        }
        return accessClassificationTypeToDTO.copy(accessClassificationType);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AccessClassificationType getAccessClassification() {
        return this.accessClassification;
    }

    @NotNull
    public final AccessClassificationTypeToDTO copy(@Nullable AccessClassificationType accessClassification) {
        return new AccessClassificationTypeToDTO(accessClassification);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AccessClassificationTypeToDTO) && this.accessClassification == ((AccessClassificationTypeToDTO) other).accessClassification;
    }

    @Nullable
    public final AccessClassificationType getAccessClassification() {
        return this.accessClassification;
    }

    public int hashCode() {
        AccessClassificationType accessClassificationType = this.accessClassification;
        if (accessClassificationType == null) {
            return 0;
        }
        return accessClassificationType.hashCode();
    }

    public final void setAccessClassification(@Nullable AccessClassificationType accessClassificationType) {
        this.accessClassification = accessClassificationType;
    }

    @NotNull
    public String toString() {
        return "AccessClassificationTypeToDTO(accessClassification=" + this.accessClassification + ")";
    }

    public AccessClassificationTypeToDTO(@Nullable AccessClassificationType accessClassificationType) {
        this.accessClassification = accessClassificationType;
    }

    public /* synthetic */ AccessClassificationTypeToDTO(AccessClassificationType accessClassificationType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : accessClassificationType);
    }
}
