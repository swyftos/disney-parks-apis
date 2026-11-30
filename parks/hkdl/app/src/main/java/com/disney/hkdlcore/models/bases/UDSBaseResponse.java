package com.disney.hkdlcore.models.bases;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006HÆ\u0003J)\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/hkdlcore/models/bases/UDSBaseResponse;", "T", C4Constants.LogDomain.DEFAULT, "conversationId", C4Constants.LogDomain.DEFAULT, MethodChannelParams.DATA, C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getConversationId", "()Ljava/lang/String;", "getData", "()Ljava/util/List;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class UDSBaseResponse<T> {
    public static final int $stable = 8;
    private final String conversationId;
    private final List<T> data;

    /* JADX WARN: Multi-variable type inference failed */
    public UDSBaseResponse(String str, List<? extends T> list) {
        Intrinsics.checkNotNullParameter(str, "conversationId");
        Intrinsics.checkNotNullParameter(list, MethodChannelParams.DATA);
        this.conversationId = str;
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UDSBaseResponse copy$default(UDSBaseResponse uDSBaseResponse, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = uDSBaseResponse.conversationId;
        }
        if ((i & 2) != 0) {
            list = uDSBaseResponse.data;
        }
        return uDSBaseResponse.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    public final List<T> component2() {
        return this.data;
    }

    public final UDSBaseResponse<T> copy(String conversationId, List<? extends T> data) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(data, MethodChannelParams.DATA);
        return new UDSBaseResponse<>(conversationId, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UDSBaseResponse)) {
            return false;
        }
        UDSBaseResponse uDSBaseResponse = (UDSBaseResponse) other;
        return Intrinsics.areEqual(this.conversationId, uDSBaseResponse.conversationId) && Intrinsics.areEqual(this.data, uDSBaseResponse.data);
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final List<T> getData() {
        return this.data;
    }

    public int hashCode() {
        return (this.conversationId.hashCode() * 31) + this.data.hashCode();
    }

    public String toString() {
        return "UDSBaseResponse(conversationId=" + this.conversationId + ", data=" + this.data + ")";
    }

    public /* synthetic */ UDSBaseResponse(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? C4Constants.LogDomain.DEFAULT : str, list);
    }
}
