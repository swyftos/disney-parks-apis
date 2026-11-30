package com.disney.wdpro.photopass.services.dto;

import com.google.ar.core.ImageMetadata;
import com.google.common.base.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\tR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\tR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\tR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0011\u0010\tR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0007\u001a\u0004\b\u0013\u0010\tR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0007\u001a\u0004\b\u0015\u0010\tR\u001a\u0010\u0017\u001a\u00020\u00168\u0006X\u0086D¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/ActivationResponse;", "", "<init>", "()V", "Lcom/google/common/base/p;", "", "entitlementId", "Lcom/google/common/base/p;", "getEntitlementId", "()Lcom/google/common/base/p;", "errorCode", "getErrorCode", "errorMessage", "getErrorMessage", "errorMsg", "getErrorMsg", "errorType", "getErrorType", "httpStatusCode", "getHttpStatusCode", "originResponse", "getOriginResponse", "", "newlyRedeemed", "Z", "getNewlyRedeemed", "()Z", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class ActivationResponse {

    @NotNull
    private final p<String> entitlementId;

    @NotNull
    private final p<String> errorCode;

    @NotNull
    private final p<String> errorMessage;

    @NotNull
    private final p<String> errorMsg;

    @NotNull
    private final p<String> errorType;

    @NotNull
    private final p<String> httpStatusCode;
    private final boolean newlyRedeemed;

    @NotNull
    private final p<String> originResponse;

    public ActivationResponse() {
        p<String> pVarA = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA, "absent(...)");
        this.entitlementId = pVarA;
        p<String> pVarA2 = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA2, "absent(...)");
        this.errorCode = pVarA2;
        p<String> pVarA3 = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA3, "absent(...)");
        this.errorMessage = pVarA3;
        p<String> pVarA4 = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA4, "absent(...)");
        this.errorMsg = pVarA4;
        p<String> pVarA5 = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA5, "absent(...)");
        this.errorType = pVarA5;
        p<String> pVarA6 = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA6, "absent(...)");
        this.httpStatusCode = pVarA6;
        p<String> pVarA7 = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA7, "absent(...)");
        this.originResponse = pVarA7;
    }

    @NotNull
    public final p<String> getEntitlementId() {
        return this.entitlementId;
    }

    @NotNull
    public final p<String> getErrorCode() {
        return this.errorCode;
    }

    @NotNull
    public final p<String> getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final p<String> getErrorMsg() {
        return this.errorMsg;
    }

    @NotNull
    public final p<String> getErrorType() {
        return this.errorType;
    }

    @NotNull
    public final p<String> getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public final boolean getNewlyRedeemed() {
        return this.newlyRedeemed;
    }

    @NotNull
    public final p<String> getOriginResponse() {
        return this.originResponse;
    }
}
