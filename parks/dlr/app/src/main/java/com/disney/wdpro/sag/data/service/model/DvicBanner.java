package com.disney.wdpro.sag.data.service.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/sag/data/service/model/DvicBanner;", "", "banner", "Lcom/disney/wdpro/sag/data/service/model/DvicBannerContent;", "<init>", "(Lcom/disney/wdpro/sag/data/service/model/DvicBannerContent;)V", "getBanner", "()Lcom/disney/wdpro/sag/data/service/model/DvicBannerContent;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class DvicBanner {
    public static final int $stable = 8;

    @Nullable
    private final DvicBannerContent banner;

    public DvicBanner(@Nullable DvicBannerContent dvicBannerContent) {
        this.banner = dvicBannerContent;
    }

    public static /* synthetic */ DvicBanner copy$default(DvicBanner dvicBanner, DvicBannerContent dvicBannerContent, int i, Object obj) {
        if ((i & 1) != 0) {
            dvicBannerContent = dvicBanner.banner;
        }
        return dvicBanner.copy(dvicBannerContent);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DvicBannerContent getBanner() {
        return this.banner;
    }

    @NotNull
    public final DvicBanner copy(@Nullable DvicBannerContent banner) {
        return new DvicBanner(banner);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DvicBanner) && Intrinsics.areEqual(this.banner, ((DvicBanner) other).banner);
    }

    @Nullable
    public final DvicBannerContent getBanner() {
        return this.banner;
    }

    public int hashCode() {
        DvicBannerContent dvicBannerContent = this.banner;
        if (dvicBannerContent == null) {
            return 0;
        }
        return dvicBannerContent.hashCode();
    }

    @NotNull
    public String toString() {
        return "DvicBanner(banner=" + this.banner + ")";
    }
}
