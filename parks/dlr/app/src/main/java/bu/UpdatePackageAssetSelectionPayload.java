package bu;

import eu.UpdateProductAssetsBody;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: bu.f, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0018\u0015B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lbu/f;", StringUtils.EMPTY, "Lbu/f$a;", "pathParameters", "Lbu/f$b;", "queryParameters", "Leu/e;", "requestBody", "<init>", "(Lbu/f$a;Lbu/f$b;Leu/e;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lbu/f$a;", "a", "()Lbu/f$a;", "Lbu/f$b;", "b", "()Lbu/f$b;", "Leu/e;", "c", "()Leu/e;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UpdatePackageAssetSelectionPayload {

    @NotNull
    private final PathParameters pathParameters;

    @NotNull
    private final QueryParameters queryParameters;

    @NotNull
    private final UpdateProductAssetsBody requestBody;

    /* JADX INFO: renamed from: bu.f$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0011"}, d2 = {"Lbu/f$a;", StringUtils.EMPTY, StringUtils.EMPTY, "publicId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PathParameters {

        @NotNull
        private final String publicId;

        public PathParameters(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "publicId");
            this.publicId = str;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getPublicId() {
            return this.publicId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PathParameters) && Intrinsics.areEqual(this.publicId, ((PathParameters) other).publicId);
        }

        public int hashCode() {
            return this.publicId.hashCode();
        }

        @NotNull
        public String toString() {
            return "PathParameters(publicId=" + this.publicId + ")";
        }
    }

    /* JADX INFO: renamed from: bu.f$b, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lbu/f$b;", StringUtils.EMPTY, StringUtils.EMPTY, "skipImdmCache", "<init>", "(Ljava/lang/Boolean;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "a", "()Ljava/lang/Boolean;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class QueryParameters {

        @Nullable
        private final Boolean skipImdmCache;

        public QueryParameters(@Nullable Boolean bool) {
            this.skipImdmCache = bool;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Boolean getSkipImdmCache() {
            return this.skipImdmCache;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof QueryParameters) && Intrinsics.areEqual(this.skipImdmCache, ((QueryParameters) other).skipImdmCache);
        }

        public int hashCode() {
            Boolean bool = this.skipImdmCache;
            if (bool == null) {
                return 0;
            }
            return bool.hashCode();
        }

        @NotNull
        public String toString() {
            return "QueryParameters(skipImdmCache=" + this.skipImdmCache + ")";
        }
    }

    public UpdatePackageAssetSelectionPayload(@NotNull PathParameters pathParameters, @NotNull QueryParameters queryParameters, @NotNull UpdateProductAssetsBody updateProductAssetsBody) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        Intrinsics.checkNotNullParameter(updateProductAssetsBody, "requestBody");
        this.pathParameters = pathParameters;
        this.queryParameters = queryParameters;
        this.requestBody = updateProductAssetsBody;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final PathParameters getPathParameters() {
        return this.pathParameters;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final QueryParameters getQueryParameters() {
        return this.queryParameters;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final UpdateProductAssetsBody getRequestBody() {
        return this.requestBody;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdatePackageAssetSelectionPayload)) {
            return false;
        }
        UpdatePackageAssetSelectionPayload updatePackageAssetSelectionPayload = (UpdatePackageAssetSelectionPayload) other;
        return Intrinsics.areEqual(this.pathParameters, updatePackageAssetSelectionPayload.pathParameters) && Intrinsics.areEqual(this.queryParameters, updatePackageAssetSelectionPayload.queryParameters) && Intrinsics.areEqual(this.requestBody, updatePackageAssetSelectionPayload.requestBody);
    }

    public int hashCode() {
        return (((this.pathParameters.hashCode() * 31) + this.queryParameters.hashCode()) * 31) + this.requestBody.hashCode();
    }

    @NotNull
    public String toString() {
        return "UpdatePackageAssetSelectionPayload(pathParameters=" + this.pathParameters + ", queryParameters=" + this.queryParameters + ", requestBody=" + this.requestBody + ")";
    }
}
