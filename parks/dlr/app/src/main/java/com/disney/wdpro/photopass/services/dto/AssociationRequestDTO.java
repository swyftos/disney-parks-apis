package com.disney.wdpro.photopass.services.dto;

import com.google.ar.core.ImageMetadata;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/AssociationRequestDTO;", "Ljava/io/Serializable;", "photoPassIds", "", "", "<init>", "(Ljava/util/List;)V", "getPhotoPassIds", "()Ljava/util/List;", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class AssociationRequestDTO implements Serializable {

    @SerializedName("photopass-id")
    @NotNull
    private final List<String> photoPassIds;

    public AssociationRequestDTO(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "photoPassIds");
        this.photoPassIds = list;
    }

    @NotNull
    public final List<String> getPhotoPassIds() {
        return this.photoPassIds;
    }
}
