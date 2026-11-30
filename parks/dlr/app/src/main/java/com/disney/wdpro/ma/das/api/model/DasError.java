package com.disney.wdpro.ma.das.api.model;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/das/api/model/DasError;", "", "errorBody", "Lcom/disney/wdpro/ma/das/api/model/DasLocalizedErrorBody;", "<init>", "(Lcom/disney/wdpro/ma/das/api/model/DasLocalizedErrorBody;)V", "getErrorBody", "()Lcom/disney/wdpro/ma/das/api/model/DasLocalizedErrorBody;", "NotEligible", "ServiceError", "UnknownError", "Lcom/disney/wdpro/ma/das/api/model/DasError$NotEligible;", "Lcom/disney/wdpro/ma/das/api/model/DasError$ServiceError;", "Lcom/disney/wdpro/ma/das/api/model/DasError$UnknownError;", "ma-das-api_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public abstract class DasError {

    @NotNull
    private final DasLocalizedErrorBody errorBody;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/das/api/model/DasError$NotEligible;", "Lcom/disney/wdpro/ma/das/api/model/DasError;", "errorBody", "Lcom/disney/wdpro/ma/das/api/model/DasLocalizedErrorBody;", "<init>", "(Lcom/disney/wdpro/ma/das/api/model/DasLocalizedErrorBody;)V", "getErrorBody", "()Lcom/disney/wdpro/ma/das/api/model/DasLocalizedErrorBody;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ma-das-api_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final /* data */ class NotEligible extends DasError {

        @NotNull
        private final DasLocalizedErrorBody errorBody;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotEligible(@NotNull DasLocalizedErrorBody dasLocalizedErrorBody) {
            super(dasLocalizedErrorBody, null);
            Intrinsics.checkNotNullParameter(dasLocalizedErrorBody, "errorBody");
            this.errorBody = dasLocalizedErrorBody;
        }

        public static /* synthetic */ NotEligible copy$default(NotEligible notEligible, DasLocalizedErrorBody dasLocalizedErrorBody, int i, Object obj) {
            if ((i & 1) != 0) {
                dasLocalizedErrorBody = notEligible.errorBody;
            }
            return notEligible.copy(dasLocalizedErrorBody);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DasLocalizedErrorBody getErrorBody() {
            return this.errorBody;
        }

        @NotNull
        public final NotEligible copy(@NotNull DasLocalizedErrorBody errorBody) {
            Intrinsics.checkNotNullParameter(errorBody, "errorBody");
            return new NotEligible(errorBody);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NotEligible) && Intrinsics.areEqual(this.errorBody, ((NotEligible) other).errorBody);
        }

        @Override // com.disney.wdpro.ma.das.api.model.DasError
        @NotNull
        public DasLocalizedErrorBody getErrorBody() {
            return this.errorBody;
        }

        public int hashCode() {
            return this.errorBody.hashCode();
        }

        @NotNull
        public String toString() {
            return "NotEligible(errorBody=" + this.errorBody + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/das/api/model/DasError$ServiceError;", "Lcom/disney/wdpro/ma/das/api/model/DasError;", "errorBody", "Lcom/disney/wdpro/ma/das/api/model/DasLocalizedErrorBody;", "statusCode", "", "<init>", "(Lcom/disney/wdpro/ma/das/api/model/DasLocalizedErrorBody;I)V", "getErrorBody", "()Lcom/disney/wdpro/ma/das/api/model/DasLocalizedErrorBody;", "getStatusCode", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "ma-das-api_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final /* data */ class ServiceError extends DasError {

        @NotNull
        private final DasLocalizedErrorBody errorBody;
        private final int statusCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ServiceError(@NotNull DasLocalizedErrorBody dasLocalizedErrorBody, int i) {
            super(dasLocalizedErrorBody, null);
            Intrinsics.checkNotNullParameter(dasLocalizedErrorBody, "errorBody");
            this.errorBody = dasLocalizedErrorBody;
            this.statusCode = i;
        }

        public static /* synthetic */ ServiceError copy$default(ServiceError serviceError, DasLocalizedErrorBody dasLocalizedErrorBody, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                dasLocalizedErrorBody = serviceError.errorBody;
            }
            if ((i2 & 2) != 0) {
                i = serviceError.statusCode;
            }
            return serviceError.copy(dasLocalizedErrorBody, i);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DasLocalizedErrorBody getErrorBody() {
            return this.errorBody;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getStatusCode() {
            return this.statusCode;
        }

        @NotNull
        public final ServiceError copy(@NotNull DasLocalizedErrorBody errorBody, int statusCode) {
            Intrinsics.checkNotNullParameter(errorBody, "errorBody");
            return new ServiceError(errorBody, statusCode);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ServiceError)) {
                return false;
            }
            ServiceError serviceError = (ServiceError) other;
            return Intrinsics.areEqual(this.errorBody, serviceError.errorBody) && this.statusCode == serviceError.statusCode;
        }

        @Override // com.disney.wdpro.ma.das.api.model.DasError
        @NotNull
        public DasLocalizedErrorBody getErrorBody() {
            return this.errorBody;
        }

        public final int getStatusCode() {
            return this.statusCode;
        }

        public int hashCode() {
            return (this.errorBody.hashCode() * 31) + Integer.hashCode(this.statusCode);
        }

        @NotNull
        public String toString() {
            return "ServiceError(errorBody=" + this.errorBody + ", statusCode=" + this.statusCode + ")";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\r\u0010\u000e\u001a\u00060\u0005j\u0002`\u0006HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/das/api/model/DasError$UnknownError;", "Lcom/disney/wdpro/ma/das/api/model/DasError;", "errorBody", "Lcom/disney/wdpro/ma/das/api/model/DasLocalizedErrorBody;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Lcom/disney/wdpro/ma/das/api/model/DasLocalizedErrorBody;Ljava/lang/Exception;)V", "getErrorBody", "()Lcom/disney/wdpro/ma/das/api/model/DasLocalizedErrorBody;", "getE", "()Ljava/lang/Exception;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ma-das-api_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final /* data */ class UnknownError extends DasError {

        @NotNull
        private final Exception e;

        @NotNull
        private final DasLocalizedErrorBody errorBody;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnknownError(@NotNull DasLocalizedErrorBody dasLocalizedErrorBody, @NotNull Exception exc) {
            super(dasLocalizedErrorBody, null);
            Intrinsics.checkNotNullParameter(dasLocalizedErrorBody, "errorBody");
            Intrinsics.checkNotNullParameter(exc, "e");
            this.errorBody = dasLocalizedErrorBody;
            this.e = exc;
        }

        public static /* synthetic */ UnknownError copy$default(UnknownError unknownError, DasLocalizedErrorBody dasLocalizedErrorBody, Exception exc, int i, Object obj) {
            if ((i & 1) != 0) {
                dasLocalizedErrorBody = unknownError.errorBody;
            }
            if ((i & 2) != 0) {
                exc = unknownError.e;
            }
            return unknownError.copy(dasLocalizedErrorBody, exc);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DasLocalizedErrorBody getErrorBody() {
            return this.errorBody;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Exception getE() {
            return this.e;
        }

        @NotNull
        public final UnknownError copy(@NotNull DasLocalizedErrorBody errorBody, @NotNull Exception e) {
            Intrinsics.checkNotNullParameter(errorBody, "errorBody");
            Intrinsics.checkNotNullParameter(e, "e");
            return new UnknownError(errorBody, e);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UnknownError)) {
                return false;
            }
            UnknownError unknownError = (UnknownError) other;
            return Intrinsics.areEqual(this.errorBody, unknownError.errorBody) && Intrinsics.areEqual(this.e, unknownError.e);
        }

        @NotNull
        public final Exception getE() {
            return this.e;
        }

        @Override // com.disney.wdpro.ma.das.api.model.DasError
        @NotNull
        public DasLocalizedErrorBody getErrorBody() {
            return this.errorBody;
        }

        public int hashCode() {
            return (this.errorBody.hashCode() * 31) + this.e.hashCode();
        }

        @NotNull
        public String toString() {
            return "UnknownError(errorBody=" + this.errorBody + ", e=" + this.e + ")";
        }
    }

    public /* synthetic */ DasError(DasLocalizedErrorBody dasLocalizedErrorBody, DefaultConstructorMarker defaultConstructorMarker) {
        this(dasLocalizedErrorBody);
    }

    @NotNull
    public DasLocalizedErrorBody getErrorBody() {
        return this.errorBody;
    }

    private DasError(DasLocalizedErrorBody dasLocalizedErrorBody) {
        this.errorBody = dasLocalizedErrorBody;
    }
}
