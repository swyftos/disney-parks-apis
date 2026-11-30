package com.disney.wdpro.ma.detail.services.models.input.entitlement;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/detail/services/models/input/entitlement/CancelEntitlementsPayload;", "", "pathParameters", "Lcom/disney/wdpro/ma/detail/services/models/input/entitlement/CancelEntitlementsPayload$PathParameters;", "<init>", "(Lcom/disney/wdpro/ma/detail/services/models/input/entitlement/CancelEntitlementsPayload$PathParameters;)V", "getPathParameters", "()Lcom/disney/wdpro/ma/detail/services/models/input/entitlement/CancelEntitlementsPayload$PathParameters;", "component1", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "hashCode", "", "toString", "", "PathParameters", "ma-detail-services_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class CancelEntitlementsPayload {

    @NotNull
    private final PathParameters pathParameters;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/detail/services/models/input/entitlement/CancelEntitlementsPayload$PathParameters;", "", "activeGuestSwid", "", "entitlementIds", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getActiveGuestSwid", "()Ljava/lang/String;", "getEntitlementIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "hashCode", "", "toString", "ma-detail-services_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class PathParameters {

        @NotNull
        private final String activeGuestSwid;

        @NotNull
        private final List<String> entitlementIds;

        public PathParameters(@NotNull String str, @NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(str, "activeGuestSwid");
            Intrinsics.checkNotNullParameter(list, "entitlementIds");
            this.activeGuestSwid = str;
            this.entitlementIds = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PathParameters copy$default(PathParameters pathParameters, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pathParameters.activeGuestSwid;
            }
            if ((i & 2) != 0) {
                list = pathParameters.entitlementIds;
            }
            return pathParameters.copy(str, list);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getActiveGuestSwid() {
            return this.activeGuestSwid;
        }

        @NotNull
        public final List<String> component2() {
            return this.entitlementIds;
        }

        @NotNull
        public final PathParameters copy(@NotNull String activeGuestSwid, @NotNull List<String> entitlementIds) {
            Intrinsics.checkNotNullParameter(activeGuestSwid, "activeGuestSwid");
            Intrinsics.checkNotNullParameter(entitlementIds, "entitlementIds");
            return new PathParameters(activeGuestSwid, entitlementIds);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PathParameters)) {
                return false;
            }
            PathParameters pathParameters = (PathParameters) other;
            return Intrinsics.areEqual(this.activeGuestSwid, pathParameters.activeGuestSwid) && Intrinsics.areEqual(this.entitlementIds, pathParameters.entitlementIds);
        }

        @NotNull
        public final String getActiveGuestSwid() {
            return this.activeGuestSwid;
        }

        @NotNull
        public final List<String> getEntitlementIds() {
            return this.entitlementIds;
        }

        public int hashCode() {
            return (this.activeGuestSwid.hashCode() * 31) + this.entitlementIds.hashCode();
        }

        @NotNull
        public String toString() {
            return "PathParameters(activeGuestSwid=" + this.activeGuestSwid + ", entitlementIds=" + this.entitlementIds + ")";
        }
    }

    public CancelEntitlementsPayload(@NotNull PathParameters pathParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        this.pathParameters = pathParameters;
    }

    public static /* synthetic */ CancelEntitlementsPayload copy$default(CancelEntitlementsPayload cancelEntitlementsPayload, PathParameters pathParameters, int i, Object obj) {
        if ((i & 1) != 0) {
            pathParameters = cancelEntitlementsPayload.pathParameters;
        }
        return cancelEntitlementsPayload.copy(pathParameters);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PathParameters getPathParameters() {
        return this.pathParameters;
    }

    @NotNull
    public final CancelEntitlementsPayload copy(@NotNull PathParameters pathParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        return new CancelEntitlementsPayload(pathParameters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CancelEntitlementsPayload) && Intrinsics.areEqual(this.pathParameters, ((CancelEntitlementsPayload) other).pathParameters);
    }

    @NotNull
    public final PathParameters getPathParameters() {
        return this.pathParameters;
    }

    public int hashCode() {
        return this.pathParameters.hashCode();
    }

    @NotNull
    public String toString() {
        return "CancelEntitlementsPayload(pathParameters=" + this.pathParameters + ")";
    }
}
