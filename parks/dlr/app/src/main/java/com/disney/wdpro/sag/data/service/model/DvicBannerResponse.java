package com.disney.wdpro.sag.data.service.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/sag/data/service/model/DvicBannerResponse;", "", "dvicContent", "Lcom/disney/wdpro/sag/data/service/model/DvicBannerContent;", "error", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Lcom/disney/wdpro/sag/data/service/model/DvicBannerContent;Ljava/lang/Exception;)V", "getDvicContent", "()Lcom/disney/wdpro/sag/data/service/model/DvicBannerContent;", "getError", "()Ljava/lang/Exception;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class DvicBannerResponse {
    public static final int $stable = 8;

    @Nullable
    private final DvicBannerContent dvicContent;

    @Nullable
    private final Exception error;

    public DvicBannerResponse(@Nullable DvicBannerContent dvicBannerContent, @Nullable Exception exc) {
        this.dvicContent = dvicBannerContent;
        this.error = exc;
    }

    public static /* synthetic */ DvicBannerResponse copy$default(DvicBannerResponse dvicBannerResponse, DvicBannerContent dvicBannerContent, Exception exc, int i, Object obj) {
        if ((i & 1) != 0) {
            dvicBannerContent = dvicBannerResponse.dvicContent;
        }
        if ((i & 2) != 0) {
            exc = dvicBannerResponse.error;
        }
        return dvicBannerResponse.copy(dvicBannerContent, exc);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DvicBannerContent getDvicContent() {
        return this.dvicContent;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Exception getError() {
        return this.error;
    }

    @NotNull
    public final DvicBannerResponse copy(@Nullable DvicBannerContent dvicContent, @Nullable Exception error) {
        return new DvicBannerResponse(dvicContent, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DvicBannerResponse)) {
            return false;
        }
        DvicBannerResponse dvicBannerResponse = (DvicBannerResponse) other;
        return Intrinsics.areEqual(this.dvicContent, dvicBannerResponse.dvicContent) && Intrinsics.areEqual(this.error, dvicBannerResponse.error);
    }

    @Nullable
    public final DvicBannerContent getDvicContent() {
        return this.dvicContent;
    }

    @Nullable
    public final Exception getError() {
        return this.error;
    }

    public int hashCode() {
        DvicBannerContent dvicBannerContent = this.dvicContent;
        int iHashCode = (dvicBannerContent == null ? 0 : dvicBannerContent.hashCode()) * 31;
        Exception exc = this.error;
        return iHashCode + (exc != null ? exc.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DvicBannerResponse(dvicContent=" + this.dvicContent + ", error=" + this.error + ")";
    }
}
