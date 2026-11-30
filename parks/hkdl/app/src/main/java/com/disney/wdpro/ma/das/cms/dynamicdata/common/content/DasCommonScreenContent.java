package com.disney.wdpro.ma.das.cms.dynamicdata.common.content;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\"BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JQ\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/content/DasCommonScreenContent;", "", "requiredGuestQualifier", "", "currentUserSuffix", "dlrAdmissionTypes", "", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/content/DasCommonScreenContent$DasAdmissionType;", "norgiExpandedAccessibility", "norgiCollapsedAccessibility", "idEnding", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRequiredGuestQualifier", "()Ljava/lang/String;", "getCurrentUserSuffix", "getDlrAdmissionTypes", "()Ljava/util/Map;", "getNorgiExpandedAccessibility", "getNorgiCollapsedAccessibility", "getIdEnding", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "DasAdmissionType", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasCommonScreenContent {
    private final String currentUserSuffix;
    private final Map<String, DasAdmissionType> dlrAdmissionTypes;
    private final String idEnding;
    private final String norgiCollapsedAccessibility;
    private final String norgiExpandedAccessibility;
    private final String requiredGuestQualifier;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/content/DasCommonScreenContent$DasAdmissionType;", "", "assetId", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAssetId", "()Ljava/lang/String;", "getMessage", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DasAdmissionType {
        private final String assetId;
        private final String message;

        public DasAdmissionType(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "assetId");
            Intrinsics.checkNotNullParameter(str2, "message");
            this.assetId = str;
            this.message = str2;
        }

        public static /* synthetic */ DasAdmissionType copy$default(DasAdmissionType dasAdmissionType, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dasAdmissionType.assetId;
            }
            if ((i & 2) != 0) {
                str2 = dasAdmissionType.message;
            }
            return dasAdmissionType.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final DasAdmissionType copy(String assetId, String message) {
            Intrinsics.checkNotNullParameter(assetId, "assetId");
            Intrinsics.checkNotNullParameter(message, "message");
            return new DasAdmissionType(assetId, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DasAdmissionType)) {
                return false;
            }
            DasAdmissionType dasAdmissionType = (DasAdmissionType) other;
            return Intrinsics.areEqual(this.assetId, dasAdmissionType.assetId) && Intrinsics.areEqual(this.message, dasAdmissionType.message);
        }

        public final String getAssetId() {
            return this.assetId;
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return (this.assetId.hashCode() * 31) + this.message.hashCode();
        }

        public String toString() {
            return "DasAdmissionType(assetId=" + this.assetId + ", message=" + this.message + ")";
        }
    }

    public DasCommonScreenContent(String str, String str2, Map<String, DasAdmissionType> map, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "requiredGuestQualifier");
        Intrinsics.checkNotNullParameter(str2, "currentUserSuffix");
        Intrinsics.checkNotNullParameter(map, "dlrAdmissionTypes");
        Intrinsics.checkNotNullParameter(str3, "norgiExpandedAccessibility");
        Intrinsics.checkNotNullParameter(str4, "norgiCollapsedAccessibility");
        Intrinsics.checkNotNullParameter(str5, "idEnding");
        this.requiredGuestQualifier = str;
        this.currentUserSuffix = str2;
        this.dlrAdmissionTypes = map;
        this.norgiExpandedAccessibility = str3;
        this.norgiCollapsedAccessibility = str4;
        this.idEnding = str5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DasCommonScreenContent copy$default(DasCommonScreenContent dasCommonScreenContent, String str, String str2, Map map, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasCommonScreenContent.requiredGuestQualifier;
        }
        if ((i & 2) != 0) {
            str2 = dasCommonScreenContent.currentUserSuffix;
        }
        if ((i & 4) != 0) {
            map = dasCommonScreenContent.dlrAdmissionTypes;
        }
        if ((i & 8) != 0) {
            str3 = dasCommonScreenContent.norgiExpandedAccessibility;
        }
        if ((i & 16) != 0) {
            str4 = dasCommonScreenContent.norgiCollapsedAccessibility;
        }
        if ((i & 32) != 0) {
            str5 = dasCommonScreenContent.idEnding;
        }
        String str6 = str4;
        String str7 = str5;
        return dasCommonScreenContent.copy(str, str2, map, str3, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequiredGuestQualifier() {
        return this.requiredGuestQualifier;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCurrentUserSuffix() {
        return this.currentUserSuffix;
    }

    public final Map<String, DasAdmissionType> component3() {
        return this.dlrAdmissionTypes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNorgiExpandedAccessibility() {
        return this.norgiExpandedAccessibility;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNorgiCollapsedAccessibility() {
        return this.norgiCollapsedAccessibility;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIdEnding() {
        return this.idEnding;
    }

    public final DasCommonScreenContent copy(String requiredGuestQualifier, String currentUserSuffix, Map<String, DasAdmissionType> dlrAdmissionTypes, String norgiExpandedAccessibility, String norgiCollapsedAccessibility, String idEnding) {
        Intrinsics.checkNotNullParameter(requiredGuestQualifier, "requiredGuestQualifier");
        Intrinsics.checkNotNullParameter(currentUserSuffix, "currentUserSuffix");
        Intrinsics.checkNotNullParameter(dlrAdmissionTypes, "dlrAdmissionTypes");
        Intrinsics.checkNotNullParameter(norgiExpandedAccessibility, "norgiExpandedAccessibility");
        Intrinsics.checkNotNullParameter(norgiCollapsedAccessibility, "norgiCollapsedAccessibility");
        Intrinsics.checkNotNullParameter(idEnding, "idEnding");
        return new DasCommonScreenContent(requiredGuestQualifier, currentUserSuffix, dlrAdmissionTypes, norgiExpandedAccessibility, norgiCollapsedAccessibility, idEnding);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasCommonScreenContent)) {
            return false;
        }
        DasCommonScreenContent dasCommonScreenContent = (DasCommonScreenContent) other;
        return Intrinsics.areEqual(this.requiredGuestQualifier, dasCommonScreenContent.requiredGuestQualifier) && Intrinsics.areEqual(this.currentUserSuffix, dasCommonScreenContent.currentUserSuffix) && Intrinsics.areEqual(this.dlrAdmissionTypes, dasCommonScreenContent.dlrAdmissionTypes) && Intrinsics.areEqual(this.norgiExpandedAccessibility, dasCommonScreenContent.norgiExpandedAccessibility) && Intrinsics.areEqual(this.norgiCollapsedAccessibility, dasCommonScreenContent.norgiCollapsedAccessibility) && Intrinsics.areEqual(this.idEnding, dasCommonScreenContent.idEnding);
    }

    public final String getCurrentUserSuffix() {
        return this.currentUserSuffix;
    }

    public final Map<String, DasAdmissionType> getDlrAdmissionTypes() {
        return this.dlrAdmissionTypes;
    }

    public final String getIdEnding() {
        return this.idEnding;
    }

    public final String getNorgiCollapsedAccessibility() {
        return this.norgiCollapsedAccessibility;
    }

    public final String getNorgiExpandedAccessibility() {
        return this.norgiExpandedAccessibility;
    }

    public final String getRequiredGuestQualifier() {
        return this.requiredGuestQualifier;
    }

    public int hashCode() {
        return (((((((((this.requiredGuestQualifier.hashCode() * 31) + this.currentUserSuffix.hashCode()) * 31) + this.dlrAdmissionTypes.hashCode()) * 31) + this.norgiExpandedAccessibility.hashCode()) * 31) + this.norgiCollapsedAccessibility.hashCode()) * 31) + this.idEnding.hashCode();
    }

    public String toString() {
        return "DasCommonScreenContent(requiredGuestQualifier=" + this.requiredGuestQualifier + ", currentUserSuffix=" + this.currentUserSuffix + ", dlrAdmissionTypes=" + this.dlrAdmissionTypes + ", norgiExpandedAccessibility=" + this.norgiExpandedAccessibility + ", norgiCollapsedAccessibility=" + this.norgiCollapsedAccessibility + ", idEnding=" + this.idEnding + ")";
    }
}
