package com.disney.wdpro.photopass.services.model.titus.request;

import com.disney.wdpro.photopass.services.utils.PhotoPassConstants;
import com.google.ar.core.ImageMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003JA\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006 "}, d2 = {"Lcom/disney/wdpro/photopass/services/model/titus/request/TitusConfirmOrderRequest;", "", "session", "Lcom/disney/wdpro/photopass/services/model/titus/request/ConfirmOrderSessionData;", "payments", "", "", "pointOfOrigin", PhotoPassConstants.DESTINATION_ID_KEY, "distributionChannel", "<init>", "(Lcom/disney/wdpro/photopass/services/model/titus/request/ConfirmOrderSessionData;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSession", "()Lcom/disney/wdpro/photopass/services/model/titus/request/ConfirmOrderSessionData;", "getPayments", "()Ljava/util/List;", "getPointOfOrigin", "()Ljava/lang/String;", "getDestinationId", "getDistributionChannel", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class TitusConfirmOrderRequest {

    @NotNull
    private final String destinationId;

    @NotNull
    private final String distributionChannel;

    @NotNull
    private final List<String> payments;

    @NotNull
    private final String pointOfOrigin;

    @NotNull
    private final ConfirmOrderSessionData session;

    public TitusConfirmOrderRequest(@NotNull ConfirmOrderSessionData confirmOrderSessionData, @NotNull List<String> list, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(confirmOrderSessionData, "session");
        Intrinsics.checkNotNullParameter(list, "payments");
        Intrinsics.checkNotNullParameter(str, "pointOfOrigin");
        Intrinsics.checkNotNullParameter(str2, PhotoPassConstants.DESTINATION_ID_KEY);
        Intrinsics.checkNotNullParameter(str3, "distributionChannel");
        this.session = confirmOrderSessionData;
        this.payments = list;
        this.pointOfOrigin = str;
        this.destinationId = str2;
        this.distributionChannel = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TitusConfirmOrderRequest copy$default(TitusConfirmOrderRequest titusConfirmOrderRequest, ConfirmOrderSessionData confirmOrderSessionData, List list, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            confirmOrderSessionData = titusConfirmOrderRequest.session;
        }
        if ((i & 2) != 0) {
            list = titusConfirmOrderRequest.payments;
        }
        if ((i & 4) != 0) {
            str = titusConfirmOrderRequest.pointOfOrigin;
        }
        if ((i & 8) != 0) {
            str2 = titusConfirmOrderRequest.destinationId;
        }
        if ((i & 16) != 0) {
            str3 = titusConfirmOrderRequest.distributionChannel;
        }
        String str4 = str3;
        String str5 = str;
        return titusConfirmOrderRequest.copy(confirmOrderSessionData, list, str5, str2, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ConfirmOrderSessionData getSession() {
        return this.session;
    }

    @NotNull
    public final List<String> component2() {
        return this.payments;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPointOfOrigin() {
        return this.pointOfOrigin;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDestinationId() {
        return this.destinationId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDistributionChannel() {
        return this.distributionChannel;
    }

    @NotNull
    public final TitusConfirmOrderRequest copy(@NotNull ConfirmOrderSessionData session, @NotNull List<String> payments, @NotNull String pointOfOrigin, @NotNull String destinationId, @NotNull String distributionChannel) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(payments, "payments");
        Intrinsics.checkNotNullParameter(pointOfOrigin, "pointOfOrigin");
        Intrinsics.checkNotNullParameter(destinationId, PhotoPassConstants.DESTINATION_ID_KEY);
        Intrinsics.checkNotNullParameter(distributionChannel, "distributionChannel");
        return new TitusConfirmOrderRequest(session, payments, pointOfOrigin, destinationId, distributionChannel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TitusConfirmOrderRequest)) {
            return false;
        }
        TitusConfirmOrderRequest titusConfirmOrderRequest = (TitusConfirmOrderRequest) other;
        return Intrinsics.areEqual(this.session, titusConfirmOrderRequest.session) && Intrinsics.areEqual(this.payments, titusConfirmOrderRequest.payments) && Intrinsics.areEqual(this.pointOfOrigin, titusConfirmOrderRequest.pointOfOrigin) && Intrinsics.areEqual(this.destinationId, titusConfirmOrderRequest.destinationId) && Intrinsics.areEqual(this.distributionChannel, titusConfirmOrderRequest.distributionChannel);
    }

    @NotNull
    public final String getDestinationId() {
        return this.destinationId;
    }

    @NotNull
    public final String getDistributionChannel() {
        return this.distributionChannel;
    }

    @NotNull
    public final List<String> getPayments() {
        return this.payments;
    }

    @NotNull
    public final String getPointOfOrigin() {
        return this.pointOfOrigin;
    }

    @NotNull
    public final ConfirmOrderSessionData getSession() {
        return this.session;
    }

    public int hashCode() {
        return (((((((this.session.hashCode() * 31) + this.payments.hashCode()) * 31) + this.pointOfOrigin.hashCode()) * 31) + this.destinationId.hashCode()) * 31) + this.distributionChannel.hashCode();
    }

    @NotNull
    public String toString() {
        return "TitusConfirmOrderRequest(session=" + this.session + ", payments=" + this.payments + ", pointOfOrigin=" + this.pointOfOrigin + ", destinationId=" + this.destinationId + ", distributionChannel=" + this.distributionChannel + ")";
    }
}
