package com.disney.wdpro.ma.orion.cms.dynamicdata.legal;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/legal/OrionLegalPolicyContent;", "", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "copy", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/legal/OrionLegalItemContent;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCopy", "()Ljava/util/List;", "component1", "component2", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionLegalPolicyContent {

    @NotNull
    private final List<OrionLegalItemContent> copy;

    @NotNull
    private final TextWithAccessibility screenTitle;

    public OrionLegalPolicyContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<OrionLegalItemContent> list) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(list, "copy");
        this.screenTitle = textWithAccessibility;
        this.copy = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionLegalPolicyContent copy$default(OrionLegalPolicyContent orionLegalPolicyContent, TextWithAccessibility textWithAccessibility, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionLegalPolicyContent.screenTitle;
        }
        if ((i & 2) != 0) {
            list = orionLegalPolicyContent.copy;
        }
        return orionLegalPolicyContent.copy(textWithAccessibility, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final List<OrionLegalItemContent> component2() {
        return this.copy;
    }

    @NotNull
    public final OrionLegalPolicyContent copy(@NotNull TextWithAccessibility screenTitle, @NotNull List<OrionLegalItemContent> copy) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(copy, "copy");
        return new OrionLegalPolicyContent(screenTitle, copy);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionLegalPolicyContent)) {
            return false;
        }
        OrionLegalPolicyContent orionLegalPolicyContent = (OrionLegalPolicyContent) other;
        return Intrinsics.areEqual(this.screenTitle, orionLegalPolicyContent.screenTitle) && Intrinsics.areEqual(this.copy, orionLegalPolicyContent.copy);
    }

    @NotNull
    public final List<OrionLegalItemContent> getCopy() {
        return this.copy;
    }

    @NotNull
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    public int hashCode() {
        return (this.screenTitle.hashCode() * 31) + this.copy.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionLegalPolicyContent(screenTitle=" + this.screenTitle + ", copy=" + this.copy + ")";
    }
}
