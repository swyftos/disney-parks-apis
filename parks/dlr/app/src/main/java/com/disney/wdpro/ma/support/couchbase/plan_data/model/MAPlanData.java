package com.disney.wdpro.ma.support.couchbase.plan_data.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0002\f\rB'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/plan_data/model/MAPlanData;", "", "titusInvoiceData", "", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/model/MAPlanData$TitusInvoiceData;", "levelnEntitlementsData", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/model/MAPlanData$EntitlementsData;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getTitusInvoiceData", "()Ljava/util/List;", "getLevelnEntitlementsData", "TitusInvoiceData", "EntitlementsData", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAPlanData {

    @Nullable
    private final List<EntitlementsData> levelnEntitlementsData;

    @Nullable
    private final List<TitusInvoiceData> titusInvoiceData;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/plan_data/model/MAPlanData$EntitlementsData;", "", "entitlementType", "", "levelNProducts", "", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/model/MAPlanData$EntitlementsData$Product;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getEntitlementType", "()Ljava/lang/String;", "getLevelNProducts", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Product", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class EntitlementsData {

        @Nullable
        private final String entitlementType;

        @Nullable
        private final List<Product> levelNProducts;

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/plan_data/model/MAPlanData$EntitlementsData$Product;", "", "type", "", "features", "", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/model/MAPlanData$EntitlementsData$Product$Feature;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "getFeatures", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Feature", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Product {

            @Nullable
            private final List<Feature> features;

            @Nullable
            private final String type;

            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/plan_data/model/MAPlanData$EntitlementsData$Product$Feature;", "", "type", "", "<init>", "(Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Feature {

                @Nullable
                private final String type;

                public Feature(@Nullable String str) {
                    this.type = str;
                }

                public static /* synthetic */ Feature copy$default(Feature feature, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = feature.type;
                    }
                    return feature.copy(str);
                }

                @Nullable
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getType() {
                    return this.type;
                }

                @NotNull
                public final Feature copy(@Nullable String type) {
                    return new Feature(type);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Feature) && Intrinsics.areEqual(this.type, ((Feature) other).type);
                }

                @Nullable
                public final String getType() {
                    return this.type;
                }

                public int hashCode() {
                    String str = this.type;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Feature(type=" + this.type + ")";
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

        public EntitlementsData(@Nullable String str, @Nullable List<Product> list) {
            this.entitlementType = str;
            this.levelNProducts = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ EntitlementsData copy$default(EntitlementsData entitlementsData, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = entitlementsData.entitlementType;
            }
            if ((i & 2) != 0) {
                list = entitlementsData.levelNProducts;
            }
            return entitlementsData.copy(str, list);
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

        @NotNull
        public final EntitlementsData copy(@Nullable String entitlementType, @Nullable List<Product> levelNProducts) {
            return new EntitlementsData(entitlementType, levelNProducts);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EntitlementsData)) {
                return false;
            }
            EntitlementsData entitlementsData = (EntitlementsData) other;
            return Intrinsics.areEqual(this.entitlementType, entitlementsData.entitlementType) && Intrinsics.areEqual(this.levelNProducts, entitlementsData.levelNProducts);
        }

        @Nullable
        public final String getEntitlementType() {
            return this.entitlementType;
        }

        @Nullable
        public final List<Product> getLevelNProducts() {
            return this.levelNProducts;
        }

        public int hashCode() {
            String str = this.entitlementType;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<Product> list = this.levelNProducts;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "EntitlementsData(entitlementType=" + this.entitlementType + ", levelNProducts=" + this.levelNProducts + ")";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003J?\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/plan_data/model/MAPlanData$TitusInvoiceData;", "", "productDate", "", "productEndDate", "guestIds", "", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/model/MAPlanData$TitusInvoiceData$Guest;", "product", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/model/MAPlanData$TitusInvoiceData$Product;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/ma/support/couchbase/plan_data/model/MAPlanData$TitusInvoiceData$Product;)V", "getProductDate", "()Ljava/lang/String;", "getProductEndDate", "getGuestIds", "()Ljava/util/List;", "getProduct", "()Lcom/disney/wdpro/ma/support/couchbase/plan_data/model/MAPlanData$TitusInvoiceData$Product;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Guest", "Product", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TitusInvoiceData {

        @Nullable
        private final List<Guest> guestIds;

        @Nullable
        private final Product product;

        @Nullable
        private final String productDate;

        @Nullable
        private final String productEndDate;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/plan_data/model/MAPlanData$TitusInvoiceData$Guest;", "", "type", "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getValue", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/plan_data/model/MAPlanData$TitusInvoiceData$Product;", "", "name", "", "productId", "productType", "productSubtype", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getProductId", "getProductType", "getProductSubtype", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public MAPlanData(@Nullable List<TitusInvoiceData> list, @Nullable List<EntitlementsData> list2) {
        this.titusInvoiceData = list;
        this.levelnEntitlementsData = list2;
    }

    @Nullable
    public final List<EntitlementsData> getLevelnEntitlementsData() {
        return this.levelnEntitlementsData;
    }

    @Nullable
    public final List<TitusInvoiceData> getTitusInvoiceData() {
        return this.titusInvoiceData;
    }
}
