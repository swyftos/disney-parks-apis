package com.disney.wdpro.recommender.cms.database.dto.model.dashboard;

import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0003\u0016\u0017\u0018B'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/RecommenderPlanDataData;", "", "titusInvoiceData", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/RecommenderPlanDataData$TitusInvoiceData;", "levelnEntitlementsData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/RecommenderPlanDataData$EntitlementsData;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getTitusInvoiceData", "()Ljava/util/List;", "getLevelnEntitlementsData", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "TitusInvoiceData", "EntitlementsData", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderPlanDataData {

    @NotNull
    public static final String TICKET_VISUAL_ID = "ticket-visual-id";

    @Nullable
    private final List<EntitlementsData> levelnEntitlementsData;

    @Nullable
    private final List<TitusInvoiceData> titusInvoiceData;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002 !BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000e¨\u0006\""}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/RecommenderPlanDataData$EntitlementsData;", "", "entitlementType", "", "levelNProducts", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/RecommenderPlanDataData$EntitlementsData$Product;", "externalReferences", "Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/RecommenderPlanDataData$EntitlementsData$ExternalReference;", "startDateTime", "endDateTime", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getEntitlementType", "()Ljava/lang/String;", "getLevelNProducts", "()Ljava/util/List;", "getExternalReferences", "getStartDateTime", "getEndDateTime", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "ExternalReference", "Product", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class EntitlementsData {

        @Nullable
        private final String endDateTime;

        @Nullable
        private final String entitlementType;

        @Nullable
        private final List<ExternalReference> externalReferences;

        @Nullable
        private final List<Product> levelNProducts;

        @Nullable
        private final String startDateTime;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/RecommenderPlanDataData$EntitlementsData$ExternalReference;", "", "key", "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getValue", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ExternalReference {

            @Nullable
            private final String key;

            @Nullable
            private final String value;

            public ExternalReference(@Nullable String str, @Nullable String str2) {
                this.key = str;
                this.value = str2;
            }

            public static /* synthetic */ ExternalReference copy$default(ExternalReference externalReference, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = externalReference.key;
                }
                if ((i & 2) != 0) {
                    str2 = externalReference.value;
                }
                return externalReference.copy(str, str2);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getKey() {
                return this.key;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            @NotNull
            public final ExternalReference copy(@Nullable String key, @Nullable String value) {
                return new ExternalReference(key, value);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ExternalReference)) {
                    return false;
                }
                ExternalReference externalReference = (ExternalReference) other;
                return Intrinsics.areEqual(this.key, externalReference.key) && Intrinsics.areEqual(this.value, externalReference.value);
            }

            @Nullable
            public final String getKey() {
                return this.key;
            }

            @Nullable
            public final String getValue() {
                return this.value;
            }

            public int hashCode() {
                String str = this.key;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.value;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "ExternalReference(key=" + this.key + ", value=" + this.value + ")";
            }
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/RecommenderPlanDataData$EntitlementsData$Product;", "", RecommenderThemerConstants.TYPE, "", "features", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/RecommenderPlanDataData$EntitlementsData$Product$Feature;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "getFeatures", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Feature", "EligibilityDate", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Product {

            @Nullable
            private final List<Feature> features;

            @Nullable
            private final String type;

            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/RecommenderPlanDataData$EntitlementsData$Product$EligibilityDate;", "", "eligibilityEndDate", "", "eligibilityStartDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getEligibilityEndDate", "()Ljava/lang/String;", "getEligibilityStartDate", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class EligibilityDate {

                @Nullable
                private final String eligibilityEndDate;

                @Nullable
                private final String eligibilityStartDate;

                public EligibilityDate(@Nullable String str, @Nullable String str2) {
                    this.eligibilityEndDate = str;
                    this.eligibilityStartDate = str2;
                }

                public static /* synthetic */ EligibilityDate copy$default(EligibilityDate eligibilityDate, String str, String str2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = eligibilityDate.eligibilityEndDate;
                    }
                    if ((i & 2) != 0) {
                        str2 = eligibilityDate.eligibilityStartDate;
                    }
                    return eligibilityDate.copy(str, str2);
                }

                @Nullable
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getEligibilityEndDate() {
                    return this.eligibilityEndDate;
                }

                @Nullable
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getEligibilityStartDate() {
                    return this.eligibilityStartDate;
                }

                @NotNull
                public final EligibilityDate copy(@Nullable String eligibilityEndDate, @Nullable String eligibilityStartDate) {
                    return new EligibilityDate(eligibilityEndDate, eligibilityStartDate);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof EligibilityDate)) {
                        return false;
                    }
                    EligibilityDate eligibilityDate = (EligibilityDate) other;
                    return Intrinsics.areEqual(this.eligibilityEndDate, eligibilityDate.eligibilityEndDate) && Intrinsics.areEqual(this.eligibilityStartDate, eligibilityDate.eligibilityStartDate);
                }

                @Nullable
                public final String getEligibilityEndDate() {
                    return this.eligibilityEndDate;
                }

                @Nullable
                public final String getEligibilityStartDate() {
                    return this.eligibilityStartDate;
                }

                public int hashCode() {
                    String str = this.eligibilityEndDate;
                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                    String str2 = this.eligibilityStartDate;
                    return iHashCode + (str2 != null ? str2.hashCode() : 0);
                }

                @NotNull
                public String toString() {
                    return "EligibilityDate(eligibilityEndDate=" + this.eligibilityEndDate + ", eligibilityStartDate=" + this.eligibilityStartDate + ")";
                }
            }

            @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/RecommenderPlanDataData$EntitlementsData$Product$Feature;", "", RecommenderThemerConstants.TYPE, "", "eligibilityDates", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/RecommenderPlanDataData$EntitlementsData$Product$EligibilityDate;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "getEligibilityDates", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Feature {

                @Nullable
                private final List<EligibilityDate> eligibilityDates;

                @Nullable
                private final String type;

                public Feature(@Nullable String str, @Nullable List<EligibilityDate> list) {
                    this.type = str;
                    this.eligibilityDates = list;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ Feature copy$default(Feature feature, String str, List list, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = feature.type;
                    }
                    if ((i & 2) != 0) {
                        list = feature.eligibilityDates;
                    }
                    return feature.copy(str, list);
                }

                @Nullable
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getType() {
                    return this.type;
                }

                @Nullable
                public final List<EligibilityDate> component2() {
                    return this.eligibilityDates;
                }

                @NotNull
                public final Feature copy(@Nullable String type, @Nullable List<EligibilityDate> eligibilityDates) {
                    return new Feature(type, eligibilityDates);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Feature)) {
                        return false;
                    }
                    Feature feature = (Feature) other;
                    return Intrinsics.areEqual(this.type, feature.type) && Intrinsics.areEqual(this.eligibilityDates, feature.eligibilityDates);
                }

                @Nullable
                public final List<EligibilityDate> getEligibilityDates() {
                    return this.eligibilityDates;
                }

                @Nullable
                public final String getType() {
                    return this.type;
                }

                public int hashCode() {
                    String str = this.type;
                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                    List<EligibilityDate> list = this.eligibilityDates;
                    return iHashCode + (list != null ? list.hashCode() : 0);
                }

                @NotNull
                public String toString() {
                    return "Feature(type=" + this.type + ", eligibilityDates=" + this.eligibilityDates + ")";
                }
            }

            public Product(@Nullable String str, @Nullable List<Feature> list) {
                this.type = str;
                this.features = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Product copy$default(Product product, String str, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = product.type;
                }
                if ((i & 2) != 0) {
                    list = product.features;
                }
                return product.copy(str, list);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getType() {
                return this.type;
            }

            @Nullable
            public final List<Feature> component2() {
                return this.features;
            }

            @NotNull
            public final Product copy(@Nullable String type, @Nullable List<Feature> features) {
                return new Product(type, features);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Product)) {
                    return false;
                }
                Product product = (Product) other;
                return Intrinsics.areEqual(this.type, product.type) && Intrinsics.areEqual(this.features, product.features);
            }

            @Nullable
            public final List<Feature> getFeatures() {
                return this.features;
            }

            @Nullable
            public final String getType() {
                return this.type;
            }

            public int hashCode() {
                String str = this.type;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                List<Feature> list = this.features;
                return iHashCode + (list != null ? list.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "Product(type=" + this.type + ", features=" + this.features + ")";
            }
        }

        public EntitlementsData(@Nullable String str, @Nullable List<Product> list, @Nullable List<ExternalReference> list2, @Nullable String str2, @Nullable String str3) {
            this.entitlementType = str;
            this.levelNProducts = list;
            this.externalReferences = list2;
            this.startDateTime = str2;
            this.endDateTime = str3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ EntitlementsData copy$default(EntitlementsData entitlementsData, String str, List list, List list2, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = entitlementsData.entitlementType;
            }
            if ((i & 2) != 0) {
                list = entitlementsData.levelNProducts;
            }
            if ((i & 4) != 0) {
                list2 = entitlementsData.externalReferences;
            }
            if ((i & 8) != 0) {
                str2 = entitlementsData.startDateTime;
            }
            if ((i & 16) != 0) {
                str3 = entitlementsData.endDateTime;
            }
            String str4 = str3;
            List list3 = list2;
            return entitlementsData.copy(str, list, list3, str2, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEntitlementType() {
            return this.entitlementType;
        }

        @Nullable
        public final List<Product> component2() {
            return this.levelNProducts;
        }

        @Nullable
        public final List<ExternalReference> component3() {
            return this.externalReferences;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getStartDateTime() {
            return this.startDateTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getEndDateTime() {
            return this.endDateTime;
        }

        @NotNull
        public final EntitlementsData copy(@Nullable String entitlementType, @Nullable List<Product> levelNProducts, @Nullable List<ExternalReference> externalReferences, @Nullable String startDateTime, @Nullable String endDateTime) {
            return new EntitlementsData(entitlementType, levelNProducts, externalReferences, startDateTime, endDateTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EntitlementsData)) {
                return false;
            }
            EntitlementsData entitlementsData = (EntitlementsData) other;
            return Intrinsics.areEqual(this.entitlementType, entitlementsData.entitlementType) && Intrinsics.areEqual(this.levelNProducts, entitlementsData.levelNProducts) && Intrinsics.areEqual(this.externalReferences, entitlementsData.externalReferences) && Intrinsics.areEqual(this.startDateTime, entitlementsData.startDateTime) && Intrinsics.areEqual(this.endDateTime, entitlementsData.endDateTime);
        }

        @Nullable
        public final String getEndDateTime() {
            return this.endDateTime;
        }

        @Nullable
        public final String getEntitlementType() {
            return this.entitlementType;
        }

        @Nullable
        public final List<ExternalReference> getExternalReferences() {
            return this.externalReferences;
        }

        @Nullable
        public final List<Product> getLevelNProducts() {
            return this.levelNProducts;
        }

        @Nullable
        public final String getStartDateTime() {
            return this.startDateTime;
        }

        public int hashCode() {
            String str = this.entitlementType;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<Product> list = this.levelNProducts;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List<ExternalReference> list2 = this.externalReferences;
            int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
            String str2 = this.startDateTime;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.endDateTime;
            return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "EntitlementsData(entitlementType=" + this.entitlementType + ", levelNProducts=" + this.levelNProducts + ", externalReferences=" + this.externalReferences + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ")";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003J?\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/RecommenderPlanDataData$TitusInvoiceData;", "", "productDate", "", "productEndDate", "guestIds", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/RecommenderPlanDataData$TitusInvoiceData$Guest;", "product", "Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/RecommenderPlanDataData$TitusInvoiceData$Product;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/RecommenderPlanDataData$TitusInvoiceData$Product;)V", "getProductDate", "()Ljava/lang/String;", "getProductEndDate", "getGuestIds", "()Ljava/util/List;", "getProduct", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/RecommenderPlanDataData$TitusInvoiceData$Product;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Guest", "Product", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TitusInvoiceData {

        @Nullable
        private final List<Guest> guestIds;

        @Nullable
        private final Product product;

        @Nullable
        private final String productDate;

        @Nullable
        private final String productEndDate;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/RecommenderPlanDataData$TitusInvoiceData$Guest;", "", RecommenderThemerConstants.TYPE, "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getValue", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Guest {

            @Nullable
            private final String type;

            @Nullable
            private final String value;

            public Guest(@Nullable String str, @Nullable String str2) {
                this.type = str;
                this.value = str2;
            }

            public static /* synthetic */ Guest copy$default(Guest guest, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = guest.type;
                }
                if ((i & 2) != 0) {
                    str2 = guest.value;
                }
                return guest.copy(str, str2);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getType() {
                return this.type;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            @NotNull
            public final Guest copy(@Nullable String type, @Nullable String value) {
                return new Guest(type, value);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Guest)) {
                    return false;
                }
                Guest guest = (Guest) other;
                return Intrinsics.areEqual(this.type, guest.type) && Intrinsics.areEqual(this.value, guest.value);
            }

            @Nullable
            public final String getType() {
                return this.type;
            }

            @Nullable
            public final String getValue() {
                return this.value;
            }

            public int hashCode() {
                String str = this.type;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.value;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "Guest(type=" + this.type + ", value=" + this.value + ")";
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/RecommenderPlanDataData$TitusInvoiceData$Product;", "", RecommenderThemerConstants.NAME, "", RecommenderConstants.PRODUCT_ID, "productType", "productSubtype", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getProductId", "getProductType", "getProductSubtype", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Product {

            @Nullable
            private final String name;

            @Nullable
            private final String productId;

            @Nullable
            private final String productSubtype;

            @Nullable
            private final String productType;

            public Product(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
                this.name = str;
                this.productId = str2;
                this.productType = str3;
                this.productSubtype = str4;
            }

            public static /* synthetic */ Product copy$default(Product product, String str, String str2, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = product.name;
                }
                if ((i & 2) != 0) {
                    str2 = product.productId;
                }
                if ((i & 4) != 0) {
                    str3 = product.productType;
                }
                if ((i & 8) != 0) {
                    str4 = product.productSubtype;
                }
                return product.copy(str, str2, str3, str4);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getName() {
                return this.name;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getProductId() {
                return this.productId;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getProductType() {
                return this.productType;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getProductSubtype() {
                return this.productSubtype;
            }

            @NotNull
            public final Product copy(@Nullable String name, @Nullable String productId, @Nullable String productType, @Nullable String productSubtype) {
                return new Product(name, productId, productType, productSubtype);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Product)) {
                    return false;
                }
                Product product = (Product) other;
                return Intrinsics.areEqual(this.name, product.name) && Intrinsics.areEqual(this.productId, product.productId) && Intrinsics.areEqual(this.productType, product.productType) && Intrinsics.areEqual(this.productSubtype, product.productSubtype);
            }

            @Nullable
            public final String getName() {
                return this.name;
            }

            @Nullable
            public final String getProductId() {
                return this.productId;
            }

            @Nullable
            public final String getProductSubtype() {
                return this.productSubtype;
            }

            @Nullable
            public final String getProductType() {
                return this.productType;
            }

            public int hashCode() {
                String str = this.name;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.productId;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.productType;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.productSubtype;
                return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "Product(name=" + this.name + ", productId=" + this.productId + ", productType=" + this.productType + ", productSubtype=" + this.productSubtype + ")";
            }
        }

        public TitusInvoiceData(@Nullable String str, @Nullable String str2, @Nullable List<Guest> list, @Nullable Product product) {
            this.productDate = str;
            this.productEndDate = str2;
            this.guestIds = list;
            this.product = product;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TitusInvoiceData copy$default(TitusInvoiceData titusInvoiceData, String str, String str2, List list, Product product, int i, Object obj) {
            if ((i & 1) != 0) {
                str = titusInvoiceData.productDate;
            }
            if ((i & 2) != 0) {
                str2 = titusInvoiceData.productEndDate;
            }
            if ((i & 4) != 0) {
                list = titusInvoiceData.guestIds;
            }
            if ((i & 8) != 0) {
                product = titusInvoiceData.product;
            }
            return titusInvoiceData.copy(str, str2, list, product);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProductDate() {
            return this.productDate;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProductEndDate() {
            return this.productEndDate;
        }

        @Nullable
        public final List<Guest> component3() {
            return this.guestIds;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Product getProduct() {
            return this.product;
        }

        @NotNull
        public final TitusInvoiceData copy(@Nullable String productDate, @Nullable String productEndDate, @Nullable List<Guest> guestIds, @Nullable Product product) {
            return new TitusInvoiceData(productDate, productEndDate, guestIds, product);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TitusInvoiceData)) {
                return false;
            }
            TitusInvoiceData titusInvoiceData = (TitusInvoiceData) other;
            return Intrinsics.areEqual(this.productDate, titusInvoiceData.productDate) && Intrinsics.areEqual(this.productEndDate, titusInvoiceData.productEndDate) && Intrinsics.areEqual(this.guestIds, titusInvoiceData.guestIds) && Intrinsics.areEqual(this.product, titusInvoiceData.product);
        }

        @Nullable
        public final List<Guest> getGuestIds() {
            return this.guestIds;
        }

        @Nullable
        public final Product getProduct() {
            return this.product;
        }

        @Nullable
        public final String getProductDate() {
            return this.productDate;
        }

        @Nullable
        public final String getProductEndDate() {
            return this.productEndDate;
        }

        public int hashCode() {
            String str = this.productDate;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.productEndDate;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<Guest> list = this.guestIds;
            int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
            Product product = this.product;
            return iHashCode3 + (product != null ? product.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TitusInvoiceData(productDate=" + this.productDate + ", productEndDate=" + this.productEndDate + ", guestIds=" + this.guestIds + ", product=" + this.product + ")";
        }
    }

    public RecommenderPlanDataData(@Nullable List<TitusInvoiceData> list, @Nullable List<EntitlementsData> list2) {
        this.titusInvoiceData = list;
        this.levelnEntitlementsData = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderPlanDataData copy$default(RecommenderPlanDataData recommenderPlanDataData, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = recommenderPlanDataData.titusInvoiceData;
        }
        if ((i & 2) != 0) {
            list2 = recommenderPlanDataData.levelnEntitlementsData;
        }
        return recommenderPlanDataData.copy(list, list2);
    }

    @Nullable
    public final List<TitusInvoiceData> component1() {
        return this.titusInvoiceData;
    }

    @Nullable
    public final List<EntitlementsData> component2() {
        return this.levelnEntitlementsData;
    }

    @NotNull
    public final RecommenderPlanDataData copy(@Nullable List<TitusInvoiceData> titusInvoiceData, @Nullable List<EntitlementsData> levelnEntitlementsData) {
        return new RecommenderPlanDataData(titusInvoiceData, levelnEntitlementsData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderPlanDataData)) {
            return false;
        }
        RecommenderPlanDataData recommenderPlanDataData = (RecommenderPlanDataData) other;
        return Intrinsics.areEqual(this.titusInvoiceData, recommenderPlanDataData.titusInvoiceData) && Intrinsics.areEqual(this.levelnEntitlementsData, recommenderPlanDataData.levelnEntitlementsData);
    }

    @Nullable
    public final List<EntitlementsData> getLevelnEntitlementsData() {
        return this.levelnEntitlementsData;
    }

    @Nullable
    public final List<TitusInvoiceData> getTitusInvoiceData() {
        return this.titusInvoiceData;
    }

    public int hashCode() {
        List<TitusInvoiceData> list = this.titusInvoiceData;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<EntitlementsData> list2 = this.levelnEntitlementsData;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RecommenderPlanDataData(titusInvoiceData=" + this.titusInvoiceData + ", levelnEntitlementsData=" + this.levelnEntitlementsData + ")";
    }
}
