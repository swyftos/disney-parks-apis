package com.disney.hkdlcore.models.bases;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\u000e\u0010\u000e\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u000bJ(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/hkdlcore/models/bases/UDSBaseObjectResponse;", "T", C4Constants.LogDomain.DEFAULT, "conversationId", C4Constants.LogDomain.DEFAULT, MethodChannelParams.DATA, "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "getConversationId", "()Ljava/lang/String;", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/disney/hkdlcore/models/bases/UDSBaseObjectResponse;", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class UDSBaseObjectResponse<T> {
    public static final int $stable = 0;
    private final String conversationId;
    private final T data;

    public UDSBaseObjectResponse(String str, T t) {
        Intrinsics.checkNotNullParameter(str, "conversationId");
        this.conversationId = str;
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UDSBaseObjectResponse copy$default(UDSBaseObjectResponse uDSBaseObjectResponse, String str, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = uDSBaseObjectResponse.conversationId;
        }
        if ((i & 2) != 0) {
            obj = uDSBaseObjectResponse.data;
        }
        return uDSBaseObjectResponse.copy(str, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    public final T component2() {
        return this.data;
    }

    public final UDSBaseObjectResponse<T> copy(String conversationId, T data) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return new UDSBaseObjectResponse<>(conversationId, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UDSBaseObjectResponse)) {
            return false;
        }
        UDSBaseObjectResponse uDSBaseObjectResponse = (UDSBaseObjectResponse) other;
        return Intrinsics.areEqual(this.conversationId, uDSBaseObjectResponse.conversationId) && Intrinsics.areEqual(this.data, uDSBaseObjectResponse.data);
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final T getData() {
        return this.data;
    }

    public int hashCode() {
        int iHashCode = this.conversationId.hashCode() * 31;
        T t = this.data;
        return iHashCode + (t == null ? 0 : t.hashCode());
    }

    public String toString() {
        return "UDSBaseObjectResponse(conversationId=" + this.conversationId + ", data=" + this.data + ")";
    }

    public /* synthetic */ UDSBaseObjectResponse(String str, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? C4Constants.LogDomain.DEFAULT : str, obj);
    }
}
