package com.disney.wdpro.photopass.services.dto;

import com.google.ar.core.ImageMetadata;
import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\b\u0018\u00010\u0004R\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\b\u001a\f\u0012\b\u0012\u00060\u0004R\u00020\u00000\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0087D¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/AssociationResponseDTO;", "Ljava/io/Serializable;", "<init>", "()V", "Lcom/disney/wdpro/photopass/services/dto/AssociationResponseDTO$MediaLinkDTO;", "getMediaLinkDTO", "()Lcom/disney/wdpro/photopass/services/dto/AssociationResponseDTO$MediaLinkDTO;", "Lcom/google/common/base/p;", "mediaLinkDTO", "Lcom/google/common/base/p;", "", "mediaCount", "I", "MediaLinkDTO", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class AssociationResponseDTO implements Serializable {

    @JvmField
    public final int mediaCount;

    @SerializedName("mediaLinkId")
    @NotNull
    private p<MediaLinkDTO> mediaLinkDTO;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/AssociationResponseDTO$MediaLinkDTO;", "Ljava/io/Serializable;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/AssociationResponseDTO;)V", "", "getPhotoPassId", "()Ljava/lang/Boolean;", "Lcom/google/common/base/p;", "photoPassId", "Lcom/google/common/base/p;", "", "type", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "value", "getValue", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public final class MediaLinkDTO implements Serializable {

        @SerializedName("photoPassId")
        @NotNull
        private p<Boolean> photoPassId;

        @Nullable
        private final String type;

        @Nullable
        private final String value;

        public MediaLinkDTO() {
            p<Boolean> pVarA = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA, "absent(...)");
            this.photoPassId = pVarA;
        }

        @Nullable
        public final Boolean getPhotoPassId() {
            p<Boolean> pVar = this.photoPassId;
            if (pVar == null || !pVar.d()) {
                return null;
            }
            return (Boolean) this.photoPassId.c();
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        @Nullable
        public final String getValue() {
            return this.value;
        }
    }

    public AssociationResponseDTO() {
        p<MediaLinkDTO> pVarA = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA, "absent(...)");
        this.mediaLinkDTO = pVarA;
    }

    @Nullable
    public final MediaLinkDTO getMediaLinkDTO() {
        if (this.mediaLinkDTO.d()) {
            return (MediaLinkDTO) this.mediaLinkDTO.c();
        }
        return null;
    }
}
