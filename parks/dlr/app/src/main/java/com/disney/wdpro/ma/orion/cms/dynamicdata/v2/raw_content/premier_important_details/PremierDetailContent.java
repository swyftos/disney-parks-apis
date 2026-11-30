package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierDetailContent;", "", "items", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierItem;", "name", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierBannerTextWithAccessibility;", "premierCta", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierCta;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierBannerTextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierCta;)V", "getItems", "()Ljava/util/List;", "getName", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierBannerTextWithAccessibility;", "getPremierCta", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierCta;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PremierDetailContent {

    @Nullable
    private final List<PremierItem> items;

    @Nullable
    private final PremierBannerTextWithAccessibility name;

    @SerializedName("cta")
    @Nullable
    private final PremierCta premierCta;

    public PremierDetailContent(@Nullable List<PremierItem> list, @Nullable PremierBannerTextWithAccessibility premierBannerTextWithAccessibility, @Nullable PremierCta premierCta) {
        this.items = list;
        this.name = premierBannerTextWithAccessibility;
        this.premierCta = premierCta;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PremierDetailContent copy$default(PremierDetailContent premierDetailContent, List list, PremierBannerTextWithAccessibility premierBannerTextWithAccessibility, PremierCta premierCta, int i, Object obj) {
        if ((i & 1) != 0) {
            list = premierDetailContent.items;
        }
        if ((i & 2) != 0) {
            premierBannerTextWithAccessibility = premierDetailContent.name;
        }
        if ((i & 4) != 0) {
            premierCta = premierDetailContent.premierCta;
        }
        return premierDetailContent.copy(list, premierBannerTextWithAccessibility, premierCta);
    }

    @Nullable
    public final List<PremierItem> component1() {
        return this.items;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PremierBannerTextWithAccessibility getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PremierCta getPremierCta() {
        return this.premierCta;
    }

    @NotNull
    public final PremierDetailContent copy(@Nullable List<PremierItem> items, @Nullable PremierBannerTextWithAccessibility name, @Nullable PremierCta premierCta) {
        return new PremierDetailContent(items, name, premierCta);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierDetailContent)) {
            return false;
        }
        PremierDetailContent premierDetailContent = (PremierDetailContent) other;
        return Intrinsics.areEqual(this.items, premierDetailContent.items) && Intrinsics.areEqual(this.name, premierDetailContent.name) && Intrinsics.areEqual(this.premierCta, premierDetailContent.premierCta);
    }

    @Nullable
    public final List<PremierItem> getItems() {
        return this.items;
    }

    @Nullable
    public final PremierBannerTextWithAccessibility getName() {
        return this.name;
    }

    @Nullable
    public final PremierCta getPremierCta() {
        return this.premierCta;
    }

    public int hashCode() {
        List<PremierItem> list = this.items;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        PremierBannerTextWithAccessibility premierBannerTextWithAccessibility = this.name;
        int iHashCode2 = (iHashCode + (premierBannerTextWithAccessibility == null ? 0 : premierBannerTextWithAccessibility.hashCode())) * 31;
        PremierCta premierCta = this.premierCta;
        return iHashCode2 + (premierCta != null ? premierCta.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PremierDetailContent(items=" + this.items + ", name=" + this.name + ", premierCta=" + this.premierCta + ")";
    }
}
