package com.disney.wdpro.photopass.services.model.lambdareporting;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/lambdareporting/AnalyticsResponse;", "", "<init>", "()V", "Success", "BadRequest", "ServiceError", "Lcom/disney/wdpro/photopass/services/model/lambdareporting/AnalyticsResponse$BadRequest;", "Lcom/disney/wdpro/photopass/services/model/lambdareporting/AnalyticsResponse$ServiceError;", "Lcom/disney/wdpro/photopass/services/model/lambdareporting/AnalyticsResponse$Success;", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public abstract class AnalyticsResponse {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/lambdareporting/AnalyticsResponse$BadRequest;", "Lcom/disney/wdpro/photopass/services/model/lambdareporting/AnalyticsResponse;", "<init>", "()V", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final class BadRequest extends AnalyticsResponse {

        @NotNull
        public static final BadRequest INSTANCE = new BadRequest();

        private BadRequest() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\u000e\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004HÆ\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ,\u0010\u0010\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/lambdareporting/AnalyticsResponse$ServiceError;", "Lcom/disney/wdpro/photopass/services/model/lambdareporting/AnalyticsResponse;", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "statusCode", "", "<init>", "(Ljava/lang/Exception;Ljava/lang/Integer;)V", "getException", "()Ljava/lang/Exception;", "getStatusCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/Exception;Ljava/lang/Integer;)Lcom/disney/wdpro/photopass/services/model/lambdareporting/AnalyticsResponse$ServiceError;", "equals", "", "other", "", "hashCode", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final /* data */ class ServiceError extends AnalyticsResponse {

        @Nullable
        private final Exception exception;

        @Nullable
        private final Integer statusCode;

        /* JADX WARN: Multi-variable type inference failed */
        public ServiceError() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ ServiceError copy$default(ServiceError serviceError, Exception exc, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                exc = serviceError.exception;
            }
            if ((i & 2) != 0) {
                num = serviceError.statusCode;
            }
            return serviceError.copy(exc, num);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Exception getException() {
            return this.exception;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getStatusCode() {
            return this.statusCode;
        }

        @NotNull
        public final ServiceError copy(@Nullable Exception exception, @Nullable Integer statusCode) {
            return new ServiceError(exception, statusCode);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ServiceError)) {
                return false;
            }
            ServiceError serviceError = (ServiceError) other;
            return Intrinsics.areEqual(this.exception, serviceError.exception) && Intrinsics.areEqual(this.statusCode, serviceError.statusCode);
        }

        @Nullable
        public final Exception getException() {
            return this.exception;
        }

        @Nullable
        public final Integer getStatusCode() {
            return this.statusCode;
        }

        public int hashCode() {
            Exception exc = this.exception;
            int iHashCode = (exc == null ? 0 : exc.hashCode()) * 31;
            Integer num = this.statusCode;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ServiceError(exception=" + this.exception + ", statusCode=" + this.statusCode + ")";
        }

        public ServiceError(@Nullable Exception exc, @Nullable Integer num) {
            super(null);
            this.exception = exc;
            this.statusCode = num;
        }

        public /* synthetic */ ServiceError(Exception exc, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : exc, (i & 2) != 0 ? null : num);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/lambdareporting/AnalyticsResponse$Success;", "Lcom/disney/wdpro/photopass/services/model/lambdareporting/AnalyticsResponse;", "<init>", "()V", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final class Success extends AnalyticsResponse {

        @NotNull
        public static final Success INSTANCE = new Success();

        private Success() {
            super(null);
        }
    }

    public /* synthetic */ AnalyticsResponse(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AnalyticsResponse() {
    }
}
