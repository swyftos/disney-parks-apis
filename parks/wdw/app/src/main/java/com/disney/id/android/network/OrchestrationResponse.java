package com.disney.id.android.network;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\fJ\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J>\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u001a\u0010\u0003\u001a\u0004\u0018\u00018\u00008\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/id/android/network/OrchestrationResponse;", "T", C4Constants.LogDomain.DEFAULT, "data", "errors", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/network/Error;", "extensions", "Lcom/disney/id/android/network/OrchestrationResponseExtensions;", "<init>", "(Ljava/lang/Object;Ljava/util/List;Lcom/disney/id/android/network/OrchestrationResponseExtensions;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getErrors", "()Ljava/util/List;", "getExtensions", "()Lcom/disney/id/android/network/OrchestrationResponseExtensions;", "component1", "component2", "component3", "copy", "(Ljava/lang/Object;Ljava/util/List;Lcom/disney/id/android/network/OrchestrationResponseExtensions;)Lcom/disney/id/android/network/OrchestrationResponse;", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OrchestrationResponse<T> {
    public static final int $stable = 8;

    @SerializedName("data")
    @Nullable
    private final T data;

    @SerializedName("errors")
    @Nullable
    private final List<Error> errors;

    @SerializedName("extensions")
    @Nullable
    private final OrchestrationResponseExtensions extensions;

    public OrchestrationResponse() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrchestrationResponse copy$default(OrchestrationResponse orchestrationResponse, Object obj, List list, OrchestrationResponseExtensions orchestrationResponseExtensions, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = orchestrationResponse.data;
        }
        if ((i & 2) != 0) {
            list = orchestrationResponse.errors;
        }
        if ((i & 4) != 0) {
            orchestrationResponseExtensions = orchestrationResponse.extensions;
        }
        return orchestrationResponse.copy(obj, list, orchestrationResponseExtensions);
    }

    @Nullable
    public final T component1() {
        return this.data;
    }

    @Nullable
    public final List<Error> component2() {
        return this.errors;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrchestrationResponseExtensions getExtensions() {
        return this.extensions;
    }

    @NotNull
    public final OrchestrationResponse<T> copy(@Nullable T data, @Nullable List<Error> errors, @Nullable OrchestrationResponseExtensions extensions) {
        return new OrchestrationResponse<>(data, errors, extensions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrchestrationResponse)) {
            return false;
        }
        OrchestrationResponse orchestrationResponse = (OrchestrationResponse) other;
        return Intrinsics.areEqual(this.data, orchestrationResponse.data) && Intrinsics.areEqual(this.errors, orchestrationResponse.errors) && Intrinsics.areEqual(this.extensions, orchestrationResponse.extensions);
    }

    @Nullable
    public final T getData() {
        return this.data;
    }

    @Nullable
    public final List<Error> getErrors() {
        return this.errors;
    }

    @Nullable
    public final OrchestrationResponseExtensions getExtensions() {
        return this.extensions;
    }

    public int hashCode() {
        T t = this.data;
        int iHashCode = (t == null ? 0 : t.hashCode()) * 31;
        List<Error> list = this.errors;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        OrchestrationResponseExtensions orchestrationResponseExtensions = this.extensions;
        return iHashCode2 + (orchestrationResponseExtensions != null ? orchestrationResponseExtensions.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrchestrationResponse(data=" + this.data + ", errors=" + this.errors + ", extensions=" + this.extensions + ")";
    }

    public OrchestrationResponse(@Nullable T t, @Nullable List<Error> list, @Nullable OrchestrationResponseExtensions orchestrationResponseExtensions) {
        this.data = t;
        this.errors = list;
        this.extensions = orchestrationResponseExtensions;
    }

    public /* synthetic */ OrchestrationResponse(Object obj, List list, OrchestrationResponseExtensions orchestrationResponseExtensions, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : obj, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : orchestrationResponseExtensions);
    }
}
