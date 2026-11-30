package com.disney.wdpro.photopass.services.dto;

import com.google.ar.core.ImageMetadata;
import com.google.common.base.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/ExternalReferences;", "", "<init>", "()V", "Lcom/google/common/base/p;", "", "externalBookingSource", "Lcom/google/common/base/p;", "getExternalBookingSource", "()Lcom/google/common/base/p;", "setExternalBookingSource", "(Lcom/google/common/base/p;)V", "externalReservationId", "getExternalReservationId", "setExternalReservationId", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class ExternalReferences {

    @NotNull
    private p<String> externalBookingSource;

    @NotNull
    private p<String> externalReservationId;

    public ExternalReferences() {
        p<String> pVarA = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA, "absent(...)");
        this.externalBookingSource = pVarA;
        p<String> pVarA2 = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA2, "absent(...)");
        this.externalReservationId = pVarA2;
    }

    @NotNull
    public final p<String> getExternalBookingSource() {
        return this.externalBookingSource;
    }

    @NotNull
    public final p<String> getExternalReservationId() {
        return this.externalReservationId;
    }

    public final void setExternalBookingSource(@NotNull p<String> pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.externalBookingSource = pVar;
    }

    public final void setExternalReservationId(@NotNull p<String> pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.externalReservationId = pVar;
    }
}
