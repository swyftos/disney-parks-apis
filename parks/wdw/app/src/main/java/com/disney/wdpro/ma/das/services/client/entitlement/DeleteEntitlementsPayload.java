package com.disney.wdpro.ma.das.services.client.entitlement;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/das/services/client/entitlement/DeleteEntitlementsPayload;", _UrlKt.FRAGMENT_ENCODE_SET, "pathParameters", "Lcom/disney/wdpro/ma/das/services/client/entitlement/DeleteEntitlementsPayload$PathParameters;", "<init>", "(Lcom/disney/wdpro/ma/das/services/client/entitlement/DeleteEntitlementsPayload$PathParameters;)V", "getPathParameters", "()Lcom/disney/wdpro/ma/das/services/client/entitlement/DeleteEntitlementsPayload$PathParameters;", "component1", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "PathParameters", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DeleteEntitlementsPayload {

    @NotNull
    private final PathParameters pathParameters;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/das/services/client/entitlement/DeleteEntitlementsPayload$PathParameters;", _UrlKt.FRAGMENT_ENCODE_SET, "entitlementIds", _UrlKt.FRAGMENT_ENCODE_SET, _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/util/List;)V", "getEntitlementIds", "()Ljava/util/List;", "component1", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PathParameters {

        @NotNull
        private final List<String> entitlementIds;

        public PathParameters(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, "entitlementIds");
            this.entitlementIds = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PathParameters copy$default(PathParameters pathParameters, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = pathParameters.entitlementIds;
            }
            return pathParameters.copy(list);
        }

        @NotNull
        public final List<String> component1() {
            return this.entitlementIds;
        }

        @NotNull
        public final PathParameters copy(@NotNull List<String> entitlementIds) {
            Intrinsics.checkNotNullParameter(entitlementIds, "entitlementIds");
            return new PathParameters(entitlementIds);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PathParameters) && Intrinsics.areEqual(this.entitlementIds, ((PathParameters) other).entitlementIds);
        }

        @NotNull
        public final List<String> getEntitlementIds() {
            return this.entitlementIds;
        }

        public int hashCode() {
            return this.entitlementIds.hashCode();
        }

        @NotNull
        public String toString() {
            return "PathParameters(entitlementIds=" + this.entitlementIds + ")";
        }
    }

    public DeleteEntitlementsPayload(@NotNull PathParameters pathParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        this.pathParameters = pathParameters;
    }

    public static /* synthetic */ DeleteEntitlementsPayload copy$default(DeleteEntitlementsPayload deleteEntitlementsPayload, PathParameters pathParameters, int i, Object obj) {
        if ((i & 1) != 0) {
            pathParameters = deleteEntitlementsPayload.pathParameters;
        }
        return deleteEntitlementsPayload.copy(pathParameters);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PathParameters getPathParameters() {
        return this.pathParameters;
    }

    @NotNull
    public final DeleteEntitlementsPayload copy(@NotNull PathParameters pathParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        return new DeleteEntitlementsPayload(pathParameters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DeleteEntitlementsPayload) && Intrinsics.areEqual(this.pathParameters, ((DeleteEntitlementsPayload) other).pathParameters);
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
        return "DeleteEntitlementsPayload(pathParameters=" + this.pathParameters + ")";
    }
}
