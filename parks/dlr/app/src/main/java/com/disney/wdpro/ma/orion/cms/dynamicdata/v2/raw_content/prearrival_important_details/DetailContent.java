package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/DetailContent;", "", "items", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/Item;", "name", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/BannerTextWithAccessibility;", "cta", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/Cta;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/BannerTextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/Cta;)V", "getItems", "()Ljava/util/List;", "getName", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/BannerTextWithAccessibility;", "getCta", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/Cta;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DetailContent {

    @Nullable
    private final Cta cta;

    @Nullable
    private final List<Item> items;

    @Nullable
    private final BannerTextWithAccessibility name;

    public DetailContent(@Nullable List<Item> list, @Nullable BannerTextWithAccessibility bannerTextWithAccessibility, @Nullable Cta cta) {
        this.items = list;
        this.name = bannerTextWithAccessibility;
        this.cta = cta;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DetailContent copy$default(DetailContent detailContent, List list, BannerTextWithAccessibility bannerTextWithAccessibility, Cta cta, int i, Object obj) {
        if ((i & 1) != 0) {
            list = detailContent.items;
        }
        if ((i & 2) != 0) {
            bannerTextWithAccessibility = detailContent.name;
        }
        if ((i & 4) != 0) {
            cta = detailContent.cta;
        }
        return detailContent.copy(list, bannerTextWithAccessibility, cta);
    }

    @Nullable
    public final List<Item> component1() {
        return this.items;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BannerTextWithAccessibility getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final DetailContent copy(@Nullable List<Item> items, @Nullable BannerTextWithAccessibility name, @Nullable Cta cta) {
        return new DetailContent(items, name, cta);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailContent)) {
            return false;
        }
        DetailContent detailContent = (DetailContent) other;
        return Intrinsics.areEqual(this.items, detailContent.items) && Intrinsics.areEqual(this.name, detailContent.name) && Intrinsics.areEqual(this.cta, detailContent.cta);
    }

    @Nullable
    public final Cta getCta() {
        return this.cta;
    }

    @Nullable
    public final List<Item> getItems() {
        return this.items;
    }

    @Nullable
    public final BannerTextWithAccessibility getName() {
        return this.name;
    }

    public int hashCode() {
        List<Item> list = this.items;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        BannerTextWithAccessibility bannerTextWithAccessibility = this.name;
        int iHashCode2 = (iHashCode + (bannerTextWithAccessibility == null ? 0 : bannerTextWithAccessibility.hashCode())) * 31;
        Cta cta = this.cta;
        return iHashCode2 + (cta != null ? cta.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DetailContent(items=" + this.items + ", name=" + this.name + ", cta=" + this.cta + ")";
    }
}
