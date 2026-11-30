package com.disney.wdpro.ma.support.couchbase.plan_data;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u0016\u0017\u0018B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContent;", "", "products", "", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContent$MAPlanDataProduct;", "entitlements", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContent$MAEntitlementsData;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getProducts", "()Ljava/util/List;", "getEntitlements", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "MAPlanDataProduct", "MAPlanDataGuestIdentifier", "MAEntitlementsData", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAPlanDataContent {
    private final List<MAEntitlementsData> entitlements;
    private final List<MAPlanDataProduct> products;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContent$MAEntitlementsData;", "", "entitlementType", "", "levelNProducts", "", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContent$MAEntitlementsData$MAEntitlementsProduct;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getEntitlementType", "()Ljava/lang/String;", "getLevelNProducts", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "MAEntitlementsProduct", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAEntitlementsData {
        private final String entitlementType;
        private final List<MAEntitlementsProduct> levelNProducts;

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContent$MAEntitlementsData$MAEntitlementsProduct;", "", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "features", "", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContent$MAEntitlementsData$MAEntitlementsProduct$Feature;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "getFeatures", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Feature", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class MAEntitlementsProduct {
            private final List<Feature> features;
            private final String type;

            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContent$MAEntitlementsData$MAEntitlementsProduct$Feature;", "", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "<init>", "(Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Feature {
                private final String type;

                public Feature(String str) {
                    this.type = str;
                }

                public static /* synthetic */ Feature copy$default(Feature feature, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = feature.type;
                    }
                    return feature.copy(str);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getType() {
                    return this.type;
                }

                public final Feature copy(String type) {
                    return new Feature(type);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Feature) && Intrinsics.areEqual(this.type, ((Feature) other).type);
                }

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

                public String toString() {
                    return "Feature(type=" + this.type + ")";
                }
            }

            public MAEntitlementsProduct(String str, List<Feature> list) {
                this.type = str;
                this.features = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ MAEntitlementsProduct copy$default(MAEntitlementsProduct mAEntitlementsProduct, String str, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = mAEntitlementsProduct.type;
                }
                if ((i & 2) != 0) {
                    list = mAEntitlementsProduct.features;
                }
                return mAEntitlementsProduct.copy(str, list);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getType() {
                return this.type;
            }

            public final List<Feature> component2() {
                return this.features;
            }

            public final MAEntitlementsProduct copy(String type, List<Feature> features) {
                return new MAEntitlementsProduct(type, features);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MAEntitlementsProduct)) {
                    return false;
                }
                MAEntitlementsProduct mAEntitlementsProduct = (MAEntitlementsProduct) other;
                return Intrinsics.areEqual(this.type, mAEntitlementsProduct.type) && Intrinsics.areEqual(this.features, mAEntitlementsProduct.features);
            }

            public final List<Feature> getFeatures() {
                return this.features;
            }

            public final String getType() {
                return this.type;
            }

            public int hashCode() {
                String str = this.type;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                List<Feature> list = this.features;
                return iHashCode + (list != null ? list.hashCode() : 0);
            }

            public String toString() {
                return "MAEntitlementsProduct(type=" + this.type + ", features=" + this.features + ")";
            }
        }

        public MAEntitlementsData(String str, List<MAEntitlementsProduct> list) {
            this.entitlementType = str;
            this.levelNProducts = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MAEntitlementsData copy$default(MAEntitlementsData mAEntitlementsData, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mAEntitlementsData.entitlementType;
            }
            if ((i & 2) != 0) {
                list = mAEntitlementsData.levelNProducts;
            }
            return mAEntitlementsData.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEntitlementType() {
            return this.entitlementType;
        }

        public final List<MAEntitlementsProduct> component2() {
            return this.levelNProducts;
        }

        public final MAEntitlementsData copy(String entitlementType, List<MAEntitlementsProduct> levelNProducts) {
            return new MAEntitlementsData(entitlementType, levelNProducts);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAEntitlementsData)) {
                return false;
            }
            MAEntitlementsData mAEntitlementsData = (MAEntitlementsData) other;
            return Intrinsics.areEqual(this.entitlementType, mAEntitlementsData.entitlementType) && Intrinsics.areEqual(this.levelNProducts, mAEntitlementsData.levelNProducts);
        }

        public final String getEntitlementType() {
            return this.entitlementType;
        }

        public final List<MAEntitlementsProduct> getLevelNProducts() {
            return this.levelNProducts;
        }

        public int hashCode() {
            String str = this.entitlementType;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<MAEntitlementsProduct> list = this.levelNProducts;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            return "MAEntitlementsData(entitlementType=" + this.entitlementType + ", levelNProducts=" + this.levelNProducts + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContent$MAPlanDataGuestIdentifier;", "", DistributedTracing.NR_ID_ATTRIBUTE, "", AnalyticsAttribute.TYPE_ATTRIBUTE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAPlanDataGuestIdentifier {
        private final String id;
        private final String type;

        public MAPlanDataGuestIdentifier(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, DistributedTracing.NR_ID_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(str2, AnalyticsAttribute.TYPE_ATTRIBUTE);
            this.id = str;
            this.type = str2;
        }

        public static /* synthetic */ MAPlanDataGuestIdentifier copy$default(MAPlanDataGuestIdentifier mAPlanDataGuestIdentifier, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mAPlanDataGuestIdentifier.id;
            }
            if ((i & 2) != 0) {
                str2 = mAPlanDataGuestIdentifier.type;
            }
            return mAPlanDataGuestIdentifier.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getType() {
            return this.type;
        }

        public final MAPlanDataGuestIdentifier copy(String id, String type) {
            Intrinsics.checkNotNullParameter(id, DistributedTracing.NR_ID_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(type, AnalyticsAttribute.TYPE_ATTRIBUTE);
            return new MAPlanDataGuestIdentifier(id, type);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAPlanDataGuestIdentifier)) {
                return false;
            }
            MAPlanDataGuestIdentifier mAPlanDataGuestIdentifier = (MAPlanDataGuestIdentifier) other;
            return Intrinsics.areEqual(this.id, mAPlanDataGuestIdentifier.id) && Intrinsics.areEqual(this.type, mAPlanDataGuestIdentifier.type);
        }

        public final String getId() {
            return this.id;
        }

        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.type.hashCode();
        }

        public String toString() {
            return "MAPlanDataGuestIdentifier(id=" + this.id + ", type=" + this.type + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContent$MAPlanDataProduct;", "", DistributedTracing.NR_ID_ATTRIBUTE, "", AnalyticsAttribute.TYPE_ATTRIBUTE, "subtype", "date", "guestIdentifiers", "", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContent$MAPlanDataGuestIdentifier;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getType", "getSubtype", "getDate", "getGuestIdentifiers", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAPlanDataProduct {
        private final String date;
        private final List<MAPlanDataGuestIdentifier> guestIdentifiers;
        private final String id;
        private final String subtype;
        private final String type;

        public MAPlanDataProduct(String str, String str2, String str3, String str4, List<MAPlanDataGuestIdentifier> list) {
            Intrinsics.checkNotNullParameter(str, DistributedTracing.NR_ID_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(str2, AnalyticsAttribute.TYPE_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(str3, "subtype");
            Intrinsics.checkNotNullParameter(str4, "date");
            Intrinsics.checkNotNullParameter(list, "guestIdentifiers");
            this.id = str;
            this.type = str2;
            this.subtype = str3;
            this.date = str4;
            this.guestIdentifiers = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MAPlanDataProduct copy$default(MAPlanDataProduct mAPlanDataProduct, String str, String str2, String str3, String str4, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mAPlanDataProduct.id;
            }
            if ((i & 2) != 0) {
                str2 = mAPlanDataProduct.type;
            }
            if ((i & 4) != 0) {
                str3 = mAPlanDataProduct.subtype;
            }
            if ((i & 8) != 0) {
                str4 = mAPlanDataProduct.date;
            }
            if ((i & 16) != 0) {
                list = mAPlanDataProduct.guestIdentifiers;
            }
            List list2 = list;
            String str5 = str3;
            return mAPlanDataProduct.copy(str, str2, str5, str4, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSubtype() {
            return this.subtype;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDate() {
            return this.date;
        }

        public final List<MAPlanDataGuestIdentifier> component5() {
            return this.guestIdentifiers;
        }

        public final MAPlanDataProduct copy(String id, String type, String subtype, String date, List<MAPlanDataGuestIdentifier> guestIdentifiers) {
            Intrinsics.checkNotNullParameter(id, DistributedTracing.NR_ID_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(type, AnalyticsAttribute.TYPE_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(subtype, "subtype");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(guestIdentifiers, "guestIdentifiers");
            return new MAPlanDataProduct(id, type, subtype, date, guestIdentifiers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAPlanDataProduct)) {
                return false;
            }
            MAPlanDataProduct mAPlanDataProduct = (MAPlanDataProduct) other;
            return Intrinsics.areEqual(this.id, mAPlanDataProduct.id) && Intrinsics.areEqual(this.type, mAPlanDataProduct.type) && Intrinsics.areEqual(this.subtype, mAPlanDataProduct.subtype) && Intrinsics.areEqual(this.date, mAPlanDataProduct.date) && Intrinsics.areEqual(this.guestIdentifiers, mAPlanDataProduct.guestIdentifiers);
        }

        public final String getDate() {
            return this.date;
        }

        public final List<MAPlanDataGuestIdentifier> getGuestIdentifiers() {
            return this.guestIdentifiers;
        }

        public final String getId() {
            return this.id;
        }

        public final String getSubtype() {
            return this.subtype;
        }

        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            return (((((((this.id.hashCode() * 31) + this.type.hashCode()) * 31) + this.subtype.hashCode()) * 31) + this.date.hashCode()) * 31) + this.guestIdentifiers.hashCode();
        }

        public String toString() {
            return "MAPlanDataProduct(id=" + this.id + ", type=" + this.type + ", subtype=" + this.subtype + ", date=" + this.date + ", guestIdentifiers=" + this.guestIdentifiers + ")";
        }
    }

    public MAPlanDataContent(List<MAPlanDataProduct> list, List<MAEntitlementsData> list2) {
        Intrinsics.checkNotNullParameter(list, "products");
        Intrinsics.checkNotNullParameter(list2, "entitlements");
        this.products = list;
        this.entitlements = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MAPlanDataContent copy$default(MAPlanDataContent mAPlanDataContent, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mAPlanDataContent.products;
        }
        if ((i & 2) != 0) {
            list2 = mAPlanDataContent.entitlements;
        }
        return mAPlanDataContent.copy(list, list2);
    }

    public final List<MAPlanDataProduct> component1() {
        return this.products;
    }

    public final List<MAEntitlementsData> component2() {
        return this.entitlements;
    }

    public final MAPlanDataContent copy(List<MAPlanDataProduct> products, List<MAEntitlementsData> entitlements) {
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(entitlements, "entitlements");
        return new MAPlanDataContent(products, entitlements);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAPlanDataContent)) {
            return false;
        }
        MAPlanDataContent mAPlanDataContent = (MAPlanDataContent) other;
        return Intrinsics.areEqual(this.products, mAPlanDataContent.products) && Intrinsics.areEqual(this.entitlements, mAPlanDataContent.entitlements);
    }

    public final List<MAEntitlementsData> getEntitlements() {
        return this.entitlements;
    }

    public final List<MAPlanDataProduct> getProducts() {
        return this.products;
    }

    public int hashCode() {
        return (this.products.hashCode() * 31) + this.entitlements.hashCode();
    }

    public String toString() {
        return "MAPlanDataContent(products=" + this.products + ", entitlements=" + this.entitlements + ")";
    }
}
