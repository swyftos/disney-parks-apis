package com.disney.wdpro.ma.orion.cms.dynamicdata.common;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0003J=\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionYourPartySection;", "", "eligiblePartyTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "ineligiblePartyTitle", "changePartyButton", "state", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;)V", "getEligiblePartyTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getIneligiblePartyTitle", "getChangePartyButton", "getState", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionYourPartySection {

    @NotNull
    public static final String EMPTY_ELIGIBLE_PARTY_KEY = "EMPTY_ELIGIBLE_PARTY";

    @NotNull
    public static final String INELIGIBLE_TO_BOOK_KEY = "INELIGIBLE_TO_BOOK";

    @NotNull
    public static final String INELIGIBLE_TO_PURCHASE_DESCRIPTION_KEY = "INELIGIBLE_TO_PURCHASE_DESCRIPTION";

    @NotNull
    public static final String INELIGIBLE_TO_PURCHASE_TITLE_KEY = "INELIGIBLE_TO_PURCHASE_TITLE";

    @NotNull
    private final TextWithAccessibility changePartyButton;

    @NotNull
    private final TextWithAccessibility eligiblePartyTitle;

    @NotNull
    private final TextWithAccessibility ineligiblePartyTitle;

    @NotNull
    private final Map<String, OrionTextWithIcon> state;

    public OrionYourPartySection(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull Map<String, OrionTextWithIcon> map) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "eligiblePartyTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "ineligiblePartyTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "changePartyButton");
        Intrinsics.checkNotNullParameter(map, "state");
        this.eligiblePartyTitle = textWithAccessibility;
        this.ineligiblePartyTitle = textWithAccessibility2;
        this.changePartyButton = textWithAccessibility3;
        this.state = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionYourPartySection copy$default(OrionYourPartySection orionYourPartySection, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionYourPartySection.eligiblePartyTitle;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = orionYourPartySection.ineligiblePartyTitle;
        }
        if ((i & 4) != 0) {
            textWithAccessibility3 = orionYourPartySection.changePartyButton;
        }
        if ((i & 8) != 0) {
            map = orionYourPartySection.state;
        }
        return orionYourPartySection.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, map);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getEligiblePartyTitle() {
        return this.eligiblePartyTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getIneligiblePartyTitle() {
        return this.ineligiblePartyTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getChangePartyButton() {
        return this.changePartyButton;
    }

    @NotNull
    public final Map<String, OrionTextWithIcon> component4() {
        return this.state;
    }

    @NotNull
    public final OrionYourPartySection copy(@NotNull TextWithAccessibility eligiblePartyTitle, @NotNull TextWithAccessibility ineligiblePartyTitle, @NotNull TextWithAccessibility changePartyButton, @NotNull Map<String, OrionTextWithIcon> state) {
        Intrinsics.checkNotNullParameter(eligiblePartyTitle, "eligiblePartyTitle");
        Intrinsics.checkNotNullParameter(ineligiblePartyTitle, "ineligiblePartyTitle");
        Intrinsics.checkNotNullParameter(changePartyButton, "changePartyButton");
        Intrinsics.checkNotNullParameter(state, "state");
        return new OrionYourPartySection(eligiblePartyTitle, ineligiblePartyTitle, changePartyButton, state);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionYourPartySection)) {
            return false;
        }
        OrionYourPartySection orionYourPartySection = (OrionYourPartySection) other;
        return Intrinsics.areEqual(this.eligiblePartyTitle, orionYourPartySection.eligiblePartyTitle) && Intrinsics.areEqual(this.ineligiblePartyTitle, orionYourPartySection.ineligiblePartyTitle) && Intrinsics.areEqual(this.changePartyButton, orionYourPartySection.changePartyButton) && Intrinsics.areEqual(this.state, orionYourPartySection.state);
    }

    @NotNull
    public final TextWithAccessibility getChangePartyButton() {
        return this.changePartyButton;
    }

    @NotNull
    public final TextWithAccessibility getEligiblePartyTitle() {
        return this.eligiblePartyTitle;
    }

    @NotNull
    public final TextWithAccessibility getIneligiblePartyTitle() {
        return this.ineligiblePartyTitle;
    }

    @NotNull
    public final Map<String, OrionTextWithIcon> getState() {
        return this.state;
    }

    public int hashCode() {
        return (((((this.eligiblePartyTitle.hashCode() * 31) + this.ineligiblePartyTitle.hashCode()) * 31) + this.changePartyButton.hashCode()) * 31) + this.state.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionYourPartySection(eligiblePartyTitle=" + this.eligiblePartyTitle + ", ineligiblePartyTitle=" + this.ineligiblePartyTitle + ", changePartyButton=" + this.changePartyButton + ", state=" + this.state + ")";
    }
}
