package com.disney.id.android.network;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.Guest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OrchestrationResponse.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\u000bJ>\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00018\u0000HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0015\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/id/android/network/OrchestrationResponse;", "T", "", Guest.DATA, "errors", "", "Lcom/disney/id/android/network/Error;", "extensions", "<init>", "(Ljava/lang/Object;Ljava/util/List;Ljava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getErrors", "()Ljava/util/List;", "getExtensions", "component1", "component2", "component3", "copy", "(Ljava/lang/Object;Ljava/util/List;Ljava/lang/Object;)Lcom/disney/id/android/network/OrchestrationResponse;", "equals", "", "other", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class OrchestrationResponse<T> {
    public static final int $stable = 8;
    private final T data;
    private final List<Error> errors;
    private final T extensions;

    public OrchestrationResponse() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrchestrationResponse copy$default(OrchestrationResponse orchestrationResponse, Object obj, List list, Object obj2, int i, Object obj3) {
        if ((i & 1) != 0) {
            obj = orchestrationResponse.data;
        }
        if ((i & 2) != 0) {
            list = orchestrationResponse.errors;
        }
        if ((i & 4) != 0) {
            obj2 = orchestrationResponse.extensions;
        }
        return orchestrationResponse.copy(obj, list, obj2);
    }

    public final T component1() {
        return this.data;
    }

    public final List<Error> component2() {
        return this.errors;
    }

    public final T component3() {
        return this.extensions;
    }

    public final OrchestrationResponse<T> copy(T data, List<Error> errors, T extensions) {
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

    public int hashCode() {
        T t = this.data;
        int iHashCode = (t == null ? 0 : t.hashCode()) * 31;
        List<Error> list = this.errors;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        T t2 = this.extensions;
        return iHashCode2 + (t2 != null ? t2.hashCode() : 0);
    }

    public String toString() {
        return "OrchestrationResponse(data=" + this.data + ", errors=" + this.errors + ", extensions=" + this.extensions + ")";
    }

    public OrchestrationResponse(T t, List<Error> list, T t2) {
        this.data = t;
        this.errors = list;
        this.extensions = t2;
    }

    public /* synthetic */ OrchestrationResponse(Object obj, List list, Object obj2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : obj, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : obj2);
    }

    public final T getData() {
        return this.data;
    }

    public final List<Error> getErrors() {
        return this.errors;
    }

    public final T getExtensions() {
        return this.extensions;
    }
}
