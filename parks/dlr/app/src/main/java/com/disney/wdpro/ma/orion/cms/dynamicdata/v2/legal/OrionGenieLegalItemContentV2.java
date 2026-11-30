package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionGenieLegalItemContentV2;", "", "header", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "paragraph", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getHeader", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getParagraph", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGenieLegalItemContentV2 {

    @Nullable
    private final TextWithAccessibility header;

    @Nullable
    private final TextWithAccessibility paragraph;

    public OrionGenieLegalItemContentV2(@Nullable TextWithAccessibility textWithAccessibility, @Nullable TextWithAccessibility textWithAccessibility2) {
        this.header = textWithAccessibility;
        this.paragraph = textWithAccessibility2;
    }

    public static /* synthetic */ OrionGenieLegalItemContentV2 copy$default(OrionGenieLegalItemContentV2 orionGenieLegalItemContentV2, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionGenieLegalItemContentV2.header;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = orionGenieLegalItemContentV2.paragraph;
        }
        return orionGenieLegalItemContentV2.copy(textWithAccessibility, textWithAccessibility2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getHeader() {
        return this.header;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getParagraph() {
        return this.paragraph;
    }

    @NotNull
    public final OrionGenieLegalItemContentV2 copy(@Nullable TextWithAccessibility header, @Nullable TextWithAccessibility paragraph) {
        return new OrionGenieLegalItemContentV2(header, paragraph);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGenieLegalItemContentV2)) {
            return false;
        }
        OrionGenieLegalItemContentV2 orionGenieLegalItemContentV2 = (OrionGenieLegalItemContentV2) other;
        return Intrinsics.areEqual(this.header, orionGenieLegalItemContentV2.header) && Intrinsics.areEqual(this.paragraph, orionGenieLegalItemContentV2.paragraph);
    }

    @Nullable
    public final TextWithAccessibility getHeader() {
        return this.header;
    }

    @Nullable
    public final TextWithAccessibility getParagraph() {
        return this.paragraph;
    }

    public int hashCode() {
        TextWithAccessibility textWithAccessibility = this.header;
        int iHashCode = (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode()) * 31;
        TextWithAccessibility textWithAccessibility2 = this.paragraph;
        return iHashCode + (textWithAccessibility2 != null ? textWithAccessibility2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionGenieLegalItemContentV2(header=" + this.header + ", paragraph=" + this.paragraph + ")";
    }
}
