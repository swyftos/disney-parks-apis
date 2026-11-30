package com.disney.wdpro.ma.orion.cms.dynamicdata.common;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionPartyIneligibleReason;", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getDescription", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPartyIneligibleReason {

    @NotNull
    private final TextWithAccessibility description;

    public OrionPartyIneligibleReason(@NotNull TextWithAccessibility textWithAccessibility) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
        this.description = textWithAccessibility;
    }

    public static /* synthetic */ OrionPartyIneligibleReason copy$default(OrionPartyIneligibleReason orionPartyIneligibleReason, TextWithAccessibility textWithAccessibility, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionPartyIneligibleReason.description;
        }
        return orionPartyIneligibleReason.copy(textWithAccessibility);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getDescription() {
        return this.description;
    }

    @NotNull
    public final OrionPartyIneligibleReason copy(@NotNull TextWithAccessibility description) {
        Intrinsics.checkNotNullParameter(description, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
        return new OrionPartyIneligibleReason(description);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OrionPartyIneligibleReason) && Intrinsics.areEqual(this.description, ((OrionPartyIneligibleReason) other).description);
    }

    @NotNull
    public final TextWithAccessibility getDescription() {
        return this.description;
    }

    public int hashCode() {
        return this.description.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionPartyIneligibleReason(description=" + this.description + ")";
    }
}
