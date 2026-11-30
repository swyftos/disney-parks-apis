package com.disney.id.android.network;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B?\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\rJ\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0019\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\bHÆ\u0003JL\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\tHÖ\u0001R\u001a\u0010\u0003\u001a\u0004\u0018\u00018\u00008\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R&\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/disney/id/android/network/OrchestrationResponse;", "T", "", "data", "errors", "", "Lcom/disney/id/android/network/Error;", "extensions", "", "", "<init>", "(Ljava/lang/Object;Ljava/util/List;Ljava/util/Map;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getErrors", "()Ljava/util/List;", "getExtensions", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "(Ljava/lang/Object;Ljava/util/List;Ljava/util/Map;)Lcom/disney/id/android/network/OrchestrationResponse;", "equals", "", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrchestrationResponse<T> {
    public static final int $stable = 8;

    @SerializedName("data")
    private final T data;

    @SerializedName("errors")
    private final List<Error> errors;

    @SerializedName("extensions")
    private final Map<String, Object> extensions;

    public OrchestrationResponse() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrchestrationResponse copy$default(OrchestrationResponse orchestrationResponse, Object obj, List list, Map map, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = orchestrationResponse.data;
        }
        if ((i & 2) != 0) {
            list = orchestrationResponse.errors;
        }
        if ((i & 4) != 0) {
            map = orchestrationResponse.extensions;
        }
        return orchestrationResponse.copy(obj, list, map);
    }

    public final T component1() {
        return this.data;
    }

    public final List<Error> component2() {
        return this.errors;
    }

    public final Map<String, Object> component3() {
        return this.extensions;
    }

    public final OrchestrationResponse<T> copy(T data, List<Error> errors, Map<String, ? extends Object> extensions) {
        return new OrchestrationResponse<>(data, errors, extensions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrchestrationResponse)) {
            return false;
        }
        OrchestrationResponse orchestrationResponse = (OrchestrationResponse) other;
        return Intrinsics.areEqual(this.data, orchestrationResponse.data) && Intrinsics.areEqual(this.errors, orchestrationResponse.errors) && Intrinsics.areEqual(this.extensions, orchestrationResponse.extensions);
    }

    public final T getData() {
        return this.data;
    }

    public final List<Error> getErrors() {
        return this.errors;
    }

    public final Map<String, Object> getExtensions() {
        return this.extensions;
    }

    public int hashCode() {
        T t = this.data;
        int iHashCode = (t == null ? 0 : t.hashCode()) * 31;
        List<Error> list = this.errors;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, Object> map = this.extensions;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "OrchestrationResponse(data=" + this.data + ", errors=" + this.errors + ", extensions=" + this.extensions + ")";
    }

    public OrchestrationResponse(T t, List<Error> list, Map<String, ? extends Object> map) {
        this.data = t;
        this.errors = list;
        this.extensions = map;
    }

    public /* synthetic */ OrchestrationResponse(Object obj, List list, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : obj, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : map);
    }
}
