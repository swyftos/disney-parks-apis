package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/Errors;", "", "errorOffers", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/FailedOffer;", "errorItinerary", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/FailedItinerary;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/ea/models/response/FailedItinerary;)V", "getErrorOffers", "()Ljava/util/List;", "getErrorItinerary", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/FailedItinerary;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Errors {

    @Nullable
    private final FailedItinerary errorItinerary;

    @Nullable
    private final List<FailedOffer> errorOffers;

    public Errors(@Nullable List<FailedOffer> list, @Nullable FailedItinerary failedItinerary) {
        this.errorOffers = list;
        this.errorItinerary = failedItinerary;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Errors copy$default(Errors errors, List list, FailedItinerary failedItinerary, int i, Object obj) {
        if ((i & 1) != 0) {
            list = errors.errorOffers;
        }
        if ((i & 2) != 0) {
            failedItinerary = errors.errorItinerary;
        }
        return errors.copy(list, failedItinerary);
    }

    @Nullable
    public final List<FailedOffer> component1() {
        return this.errorOffers;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FailedItinerary getErrorItinerary() {
        return this.errorItinerary;
    }

    @NotNull
    public final Errors copy(@Nullable List<FailedOffer> errorOffers, @Nullable FailedItinerary errorItinerary) {
        return new Errors(errorOffers, errorItinerary);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Errors)) {
            return false;
        }
        Errors errors = (Errors) other;
        return Intrinsics.areEqual(this.errorOffers, errors.errorOffers) && Intrinsics.areEqual(this.errorItinerary, errors.errorItinerary);
    }

    @Nullable
    public final FailedItinerary getErrorItinerary() {
        return this.errorItinerary;
    }

    @Nullable
    public final List<FailedOffer> getErrorOffers() {
        return this.errorOffers;
    }

    public int hashCode() {
        List<FailedOffer> list = this.errorOffers;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        FailedItinerary failedItinerary = this.errorItinerary;
        return iHashCode + (failedItinerary != null ? failedItinerary.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Errors(errorOffers=" + this.errorOffers + ", errorItinerary=" + this.errorItinerary + ")";
    }
}
