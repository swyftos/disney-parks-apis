package com.disney.wdpro.ma.orion.cms.dynamicdata.legal;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/legal/OrionLegalDetailsScreenContent;", "", "productName", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "legalPolicies", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/legal/OrionLegalPolicyContent;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;)V", "getProductName", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLegalPolicies", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionLegalDetailsScreenContent {

    @NotNull
    public static final String ANIMAL_KINGDOM = "ANIMAL_KINGDOM";

    @NotNull
    public static final String EPCOT = "EPCOT";

    @NotNull
    public static final String FLEX = "FLEX";

    @NotNull
    public static final String GENIE_PLUS = "GENIE_PLUS";

    @NotNull
    public static final String GENIE_PLUS_OVERVIEW = "GENIE_PLUS_OVERVIEW";

    @NotNull
    public static final String HOLLYWOOD_STUDIOS = "HOLLYWOOD_STUDIOS";

    @NotNull
    public static final String INDIVIDUAL = "INDIVIDUAL";

    @NotNull
    public static final String MAGIC_KINGDOM = "MAGIC_KINGDOM";

    @NotNull
    public static final String SINGLE_PASS = "SINGLE_PASS";

    @NotNull
    private final Map<String, OrionLegalPolicyContent> legalPolicies;

    @Nullable
    private final TextWithAccessibility productName;

    public OrionLegalDetailsScreenContent(@Nullable TextWithAccessibility textWithAccessibility, @NotNull Map<String, OrionLegalPolicyContent> map) {
        Intrinsics.checkNotNullParameter(map, "legalPolicies");
        this.productName = textWithAccessibility;
        this.legalPolicies = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionLegalDetailsScreenContent copy$default(OrionLegalDetailsScreenContent orionLegalDetailsScreenContent, TextWithAccessibility textWithAccessibility, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionLegalDetailsScreenContent.productName;
        }
        if ((i & 2) != 0) {
            map = orionLegalDetailsScreenContent.legalPolicies;
        }
        return orionLegalDetailsScreenContent.copy(textWithAccessibility, map);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getProductName() {
        return this.productName;
    }

    @NotNull
    public final Map<String, OrionLegalPolicyContent> component2() {
        return this.legalPolicies;
    }

    @NotNull
    public final OrionLegalDetailsScreenContent copy(@Nullable TextWithAccessibility productName, @NotNull Map<String, OrionLegalPolicyContent> legalPolicies) {
        Intrinsics.checkNotNullParameter(legalPolicies, "legalPolicies");
        return new OrionLegalDetailsScreenContent(productName, legalPolicies);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionLegalDetailsScreenContent)) {
            return false;
        }
        OrionLegalDetailsScreenContent orionLegalDetailsScreenContent = (OrionLegalDetailsScreenContent) other;
        return Intrinsics.areEqual(this.productName, orionLegalDetailsScreenContent.productName) && Intrinsics.areEqual(this.legalPolicies, orionLegalDetailsScreenContent.legalPolicies);
    }

    @NotNull
    public final Map<String, OrionLegalPolicyContent> getLegalPolicies() {
        return this.legalPolicies;
    }

    @Nullable
    public final TextWithAccessibility getProductName() {
        return this.productName;
    }

    public int hashCode() {
        TextWithAccessibility textWithAccessibility = this.productName;
        return ((textWithAccessibility == null ? 0 : textWithAccessibility.hashCode()) * 31) + this.legalPolicies.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionLegalDetailsScreenContent(productName=" + this.productName + ", legalPolicies=" + this.legalPolicies + ")";
    }
}
