package com.disney.wdpro.ma.orion.cms.dynamicdata.pricing_segments;

import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionLegalDetailsScreenContent;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pricing_segments/OrionPricingSegmentProductType;", "", "productName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getProductName", "()Ljava/lang/String;", OrionLegalDetailsScreenContent.GENIE_PLUS, "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum OrionPricingSegmentProductType {
    GENIE_PLUS(OrionLegalDetailsScreenContent.GENIE_PLUS);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String productName;

    OrionPricingSegmentProductType(String str) {
        this.productName = str;
    }

    @NotNull
    public static EnumEntries<OrionPricingSegmentProductType> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getProductName() {
        return this.productName;
    }
}
