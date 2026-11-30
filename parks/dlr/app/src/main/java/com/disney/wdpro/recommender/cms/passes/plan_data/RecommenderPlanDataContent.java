package com.disney.wdpro.recommender.cms.passes.plan_data;

import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u0018\u0019\u001aB1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContent;", "", "products", "", "Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContent$PlanDataProduct;", "premierBenefits", "", "multiPassBenefits", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getProducts", "()Ljava/util/List;", "getPremierBenefits", "getMultiPassBenefits", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "PlanDataProduct", "PlanDataGuestIdentifier", "EntitlementType", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderPlanDataContent {

    @NotNull
    private final List<String> multiPassBenefits;

    @NotNull
    private final List<String> premierBenefits;

    @NotNull
    private final List<PlanDataProduct> products;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContent$EntitlementType;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "PREMIER", "MULTI_PASS", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum EntitlementType {
        PREMIER("LLPremier"),
        MULTI_PASS("LLMulti");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String key;

        EntitlementType(String str) {
            this.key = str;
        }

        @NotNull
        public static EnumEntries<EntitlementType> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getKey() {
            return this.key;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContent$PlanDataGuestIdentifier;", "", RecommenderConstants.ID, "", RecommenderThemerConstants.TYPE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PlanDataGuestIdentifier {

        @NotNull
        private final String id;

        @NotNull
        private final String type;

        public PlanDataGuestIdentifier(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, RecommenderConstants.ID);
            Intrinsics.checkNotNullParameter(str2, RecommenderThemerConstants.TYPE);
            this.id = str;
            this.type = str2;
        }

        public static /* synthetic */ PlanDataGuestIdentifier copy$default(PlanDataGuestIdentifier planDataGuestIdentifier, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = planDataGuestIdentifier.id;
            }
            if ((i & 2) != 0) {
                str2 = planDataGuestIdentifier.type;
            }
            return planDataGuestIdentifier.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @NotNull
        public final PlanDataGuestIdentifier copy(@NotNull String id, @NotNull String type) {
            Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
            Intrinsics.checkNotNullParameter(type, RecommenderThemerConstants.TYPE);
            return new PlanDataGuestIdentifier(id, type);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlanDataGuestIdentifier)) {
                return false;
            }
            PlanDataGuestIdentifier planDataGuestIdentifier = (PlanDataGuestIdentifier) other;
            return Intrinsics.areEqual(this.id, planDataGuestIdentifier.id) && Intrinsics.areEqual(this.type, planDataGuestIdentifier.type);
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.type.hashCode();
        }

        @NotNull
        public String toString() {
            return "PlanDataGuestIdentifier(id=" + this.id + ", type=" + this.type + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JK\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContent$PlanDataProduct;", "", RecommenderConstants.ID, "", RecommenderThemerConstants.TYPE, "subtype", "startDate", RecommenderConstants.END_DATE, "guestIdentifiers", "", "Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContent$PlanDataGuestIdentifier;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getType", "getSubtype", "getStartDate", "getEndDate", "getGuestIdentifiers", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PlanDataProduct {

        @NotNull
        private final String endDate;

        @NotNull
        private final List<PlanDataGuestIdentifier> guestIdentifiers;

        @NotNull
        private final String id;

        @NotNull
        private final String startDate;

        @NotNull
        private final String subtype;

        @NotNull
        private final String type;

        public PlanDataProduct(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull List<PlanDataGuestIdentifier> list) {
            Intrinsics.checkNotNullParameter(str, RecommenderConstants.ID);
            Intrinsics.checkNotNullParameter(str2, RecommenderThemerConstants.TYPE);
            Intrinsics.checkNotNullParameter(str3, "subtype");
            Intrinsics.checkNotNullParameter(str4, "startDate");
            Intrinsics.checkNotNullParameter(str5, RecommenderConstants.END_DATE);
            Intrinsics.checkNotNullParameter(list, "guestIdentifiers");
            this.id = str;
            this.type = str2;
            this.subtype = str3;
            this.startDate = str4;
            this.endDate = str5;
            this.guestIdentifiers = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PlanDataProduct copy$default(PlanDataProduct planDataProduct, String str, String str2, String str3, String str4, String str5, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = planDataProduct.id;
            }
            if ((i & 2) != 0) {
                str2 = planDataProduct.type;
            }
            if ((i & 4) != 0) {
                str3 = planDataProduct.subtype;
            }
            if ((i & 8) != 0) {
                str4 = planDataProduct.startDate;
            }
            if ((i & 16) != 0) {
                str5 = planDataProduct.endDate;
            }
            if ((i & 32) != 0) {
                list = planDataProduct.guestIdentifiers;
            }
            String str6 = str5;
            List list2 = list;
            return planDataProduct.copy(str, str2, str3, str4, str6, list2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSubtype() {
            return this.subtype;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getStartDate() {
            return this.startDate;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getEndDate() {
            return this.endDate;
        }

        @NotNull
        public final List<PlanDataGuestIdentifier> component6() {
            return this.guestIdentifiers;
        }

        @NotNull
        public final PlanDataProduct copy(@NotNull String id, @NotNull String type, @NotNull String subtype, @NotNull String startDate, @NotNull String endDate, @NotNull List<PlanDataGuestIdentifier> guestIdentifiers) {
            Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
            Intrinsics.checkNotNullParameter(type, RecommenderThemerConstants.TYPE);
            Intrinsics.checkNotNullParameter(subtype, "subtype");
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, RecommenderConstants.END_DATE);
            Intrinsics.checkNotNullParameter(guestIdentifiers, "guestIdentifiers");
            return new PlanDataProduct(id, type, subtype, startDate, endDate, guestIdentifiers);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlanDataProduct)) {
                return false;
            }
            PlanDataProduct planDataProduct = (PlanDataProduct) other;
            return Intrinsics.areEqual(this.id, planDataProduct.id) && Intrinsics.areEqual(this.type, planDataProduct.type) && Intrinsics.areEqual(this.subtype, planDataProduct.subtype) && Intrinsics.areEqual(this.startDate, planDataProduct.startDate) && Intrinsics.areEqual(this.endDate, planDataProduct.endDate) && Intrinsics.areEqual(this.guestIdentifiers, planDataProduct.guestIdentifiers);
        }

        @NotNull
        public final String getEndDate() {
            return this.endDate;
        }

        @NotNull
        public final List<PlanDataGuestIdentifier> getGuestIdentifiers() {
            return this.guestIdentifiers;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getStartDate() {
            return this.startDate;
        }

        @NotNull
        public final String getSubtype() {
            return this.subtype;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            return (((((((((this.id.hashCode() * 31) + this.type.hashCode()) * 31) + this.subtype.hashCode()) * 31) + this.startDate.hashCode()) * 31) + this.endDate.hashCode()) * 31) + this.guestIdentifiers.hashCode();
        }

        @NotNull
        public String toString() {
            return "PlanDataProduct(id=" + this.id + ", type=" + this.type + ", subtype=" + this.subtype + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", guestIdentifiers=" + this.guestIdentifiers + ")";
        }
    }

    public RecommenderPlanDataContent(@NotNull List<PlanDataProduct> list, @NotNull List<String> list2, @NotNull List<String> list3) {
        Intrinsics.checkNotNullParameter(list, "products");
        Intrinsics.checkNotNullParameter(list2, "premierBenefits");
        Intrinsics.checkNotNullParameter(list3, "multiPassBenefits");
        this.products = list;
        this.premierBenefits = list2;
        this.multiPassBenefits = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderPlanDataContent copy$default(RecommenderPlanDataContent recommenderPlanDataContent, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = recommenderPlanDataContent.products;
        }
        if ((i & 2) != 0) {
            list2 = recommenderPlanDataContent.premierBenefits;
        }
        if ((i & 4) != 0) {
            list3 = recommenderPlanDataContent.multiPassBenefits;
        }
        return recommenderPlanDataContent.copy(list, list2, list3);
    }

    @NotNull
    public final List<PlanDataProduct> component1() {
        return this.products;
    }

    @NotNull
    public final List<String> component2() {
        return this.premierBenefits;
    }

    @NotNull
    public final List<String> component3() {
        return this.multiPassBenefits;
    }

    @NotNull
    public final RecommenderPlanDataContent copy(@NotNull List<PlanDataProduct> products, @NotNull List<String> premierBenefits, @NotNull List<String> multiPassBenefits) {
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(premierBenefits, "premierBenefits");
        Intrinsics.checkNotNullParameter(multiPassBenefits, "multiPassBenefits");
        return new RecommenderPlanDataContent(products, premierBenefits, multiPassBenefits);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderPlanDataContent)) {
            return false;
        }
        RecommenderPlanDataContent recommenderPlanDataContent = (RecommenderPlanDataContent) other;
        return Intrinsics.areEqual(this.products, recommenderPlanDataContent.products) && Intrinsics.areEqual(this.premierBenefits, recommenderPlanDataContent.premierBenefits) && Intrinsics.areEqual(this.multiPassBenefits, recommenderPlanDataContent.multiPassBenefits);
    }

    @NotNull
    public final List<String> getMultiPassBenefits() {
        return this.multiPassBenefits;
    }

    @NotNull
    public final List<String> getPremierBenefits() {
        return this.premierBenefits;
    }

    @NotNull
    public final List<PlanDataProduct> getProducts() {
        return this.products;
    }

    public int hashCode() {
        return (((this.products.hashCode() * 31) + this.premierBenefits.hashCode()) * 31) + this.multiPassBenefits.hashCode();
    }

    @NotNull
    public String toString() {
        return "RecommenderPlanDataContent(products=" + this.products + ", premierBenefits=" + this.premierBenefits + ", multiPassBenefits=" + this.multiPassBenefits + ")";
    }
}
