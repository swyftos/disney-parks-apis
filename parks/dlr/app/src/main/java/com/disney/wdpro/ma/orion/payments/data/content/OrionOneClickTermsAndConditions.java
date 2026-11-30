package com.disney.wdpro.ma.orion.payments.data.content;

import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001bB1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u001b\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00052\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR#\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickTermsAndConditions;", MAAnalyticsSList.EMPTY, "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "legalItems", MAAnalyticsSList.EMPTY, MAAnalyticsSList.EMPTY, MAAnalyticsSList.EMPTY, "Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickTermsAndConditions$LegalItem;", "agreementCta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLegalItems", "()Ljava/util/Map;", "getAgreementCta", "component1", "component2", "component3", "copy", "equals", MAAnalyticsSList.EMPTY, "other", "hashCode", MAAnalyticsSList.EMPTY, "toString", "LegalItem", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionOneClickTermsAndConditions {

    @NotNull
    private final TextWithAccessibility agreementCta;

    @NotNull
    private final Map<String, List<LegalItem>> legalItems;

    @NotNull
    private final TextWithAccessibility screenTitle;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickTermsAndConditions$LegalItem;", MAAnalyticsSList.EMPTY, "heading", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "paragraph", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getHeading", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getParagraph", "component1", "component2", "copy", "equals", MAAnalyticsSList.EMPTY, "other", "hashCode", MAAnalyticsSList.EMPTY, "toString", MAAnalyticsSList.EMPTY, "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LegalItem {

        @Nullable
        private final TextWithAccessibility heading;

        @Nullable
        private final TextWithAccessibility paragraph;

        public LegalItem(@Nullable TextWithAccessibility textWithAccessibility, @Nullable TextWithAccessibility textWithAccessibility2) {
            this.heading = textWithAccessibility;
            this.paragraph = textWithAccessibility2;
        }

        public static /* synthetic */ LegalItem copy$default(LegalItem legalItem, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = legalItem.heading;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = legalItem.paragraph;
            }
            return legalItem.copy(textWithAccessibility, textWithAccessibility2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getHeading() {
            return this.heading;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getParagraph() {
            return this.paragraph;
        }

        @NotNull
        public final LegalItem copy(@Nullable TextWithAccessibility heading, @Nullable TextWithAccessibility paragraph) {
            return new LegalItem(heading, paragraph);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LegalItem)) {
                return false;
            }
            LegalItem legalItem = (LegalItem) other;
            return Intrinsics.areEqual(this.heading, legalItem.heading) && Intrinsics.areEqual(this.paragraph, legalItem.paragraph);
        }

        @Nullable
        public final TextWithAccessibility getHeading() {
            return this.heading;
        }

        @Nullable
        public final TextWithAccessibility getParagraph() {
            return this.paragraph;
        }

        public int hashCode() {
            TextWithAccessibility textWithAccessibility = this.heading;
            int iHashCode = (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode()) * 31;
            TextWithAccessibility textWithAccessibility2 = this.paragraph;
            return iHashCode + (textWithAccessibility2 != null ? textWithAccessibility2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LegalItem(heading=" + this.heading + ", paragraph=" + this.paragraph + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OrionOneClickTermsAndConditions(@NotNull TextWithAccessibility textWithAccessibility, @NotNull Map<String, ? extends List<LegalItem>> map, @NotNull TextWithAccessibility textWithAccessibility2) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(map, "legalItems");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "agreementCta");
        this.screenTitle = textWithAccessibility;
        this.legalItems = map;
        this.agreementCta = textWithAccessibility2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionOneClickTermsAndConditions copy$default(OrionOneClickTermsAndConditions orionOneClickTermsAndConditions, TextWithAccessibility textWithAccessibility, Map map, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionOneClickTermsAndConditions.screenTitle;
        }
        if ((i & 2) != 0) {
            map = orionOneClickTermsAndConditions.legalItems;
        }
        if ((i & 4) != 0) {
            textWithAccessibility2 = orionOneClickTermsAndConditions.agreementCta;
        }
        return orionOneClickTermsAndConditions.copy(textWithAccessibility, map, textWithAccessibility2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final Map<String, List<LegalItem>> component2() {
        return this.legalItems;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getAgreementCta() {
        return this.agreementCta;
    }

    @NotNull
    public final OrionOneClickTermsAndConditions copy(@NotNull TextWithAccessibility screenTitle, @NotNull Map<String, ? extends List<LegalItem>> legalItems, @NotNull TextWithAccessibility agreementCta) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(legalItems, "legalItems");
        Intrinsics.checkNotNullParameter(agreementCta, "agreementCta");
        return new OrionOneClickTermsAndConditions(screenTitle, legalItems, agreementCta);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionOneClickTermsAndConditions)) {
            return false;
        }
        OrionOneClickTermsAndConditions orionOneClickTermsAndConditions = (OrionOneClickTermsAndConditions) other;
        return Intrinsics.areEqual(this.screenTitle, orionOneClickTermsAndConditions.screenTitle) && Intrinsics.areEqual(this.legalItems, orionOneClickTermsAndConditions.legalItems) && Intrinsics.areEqual(this.agreementCta, orionOneClickTermsAndConditions.agreementCta);
    }

    @NotNull
    public final TextWithAccessibility getAgreementCta() {
        return this.agreementCta;
    }

    @NotNull
    public final Map<String, List<LegalItem>> getLegalItems() {
        return this.legalItems;
    }

    @NotNull
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    public int hashCode() {
        return (((this.screenTitle.hashCode() * 31) + this.legalItems.hashCode()) * 31) + this.agreementCta.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionOneClickTermsAndConditions(screenTitle=" + this.screenTitle + ", legalItems=" + this.legalItems + ", agreementCta=" + this.agreementCta + ")";
    }
}
