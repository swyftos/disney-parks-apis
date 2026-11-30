package com.disney.commerce.hkdlcommercelib.models.responses;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.squareup.moshi.d;
import com.squareup.moshi.e;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@e(generateAdapter = true)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B/\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\bHÆ\u0003J7\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/responses/AkamaiBaseServiceListResponse;", "T", C4Constants.LogDomain.DEFAULT, "lastUpdatedTime", "Ljava/util/Date;", "conversationId", C4Constants.LogDomain.DEFAULT, MethodChannelParams.DATA, C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/util/Date;Ljava/lang/String;Ljava/util/List;)V", "getLastUpdatedTime", "()Ljava/util/Date;", "getConversationId", "()Ljava/lang/String;", "getData", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class AkamaiBaseServiceListResponse<T> {
    public static final int $stable = 8;
    private final String conversationId;
    private final List<T> data;
    private final Date lastUpdatedTime;

    /* JADX WARN: Multi-variable type inference failed */
    public AkamaiBaseServiceListResponse(@d(name = "lastUpdatedTime") Date date, @d(name = "conversationId") String str, @d(name = MethodChannelParams.DATA) List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, MethodChannelParams.DATA);
        this.lastUpdatedTime = date;
        this.conversationId = str;
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AkamaiBaseServiceListResponse copy$default(AkamaiBaseServiceListResponse akamaiBaseServiceListResponse, Date date, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            date = akamaiBaseServiceListResponse.lastUpdatedTime;
        }
        if ((i & 2) != 0) {
            str = akamaiBaseServiceListResponse.conversationId;
        }
        if ((i & 4) != 0) {
            list = akamaiBaseServiceListResponse.data;
        }
        return akamaiBaseServiceListResponse.copy(date, str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Date getLastUpdatedTime() {
        return this.lastUpdatedTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    public final List<T> component3() {
        return this.data;
    }

    public final AkamaiBaseServiceListResponse<T> copy(@d(name = "lastUpdatedTime") Date lastUpdatedTime, @d(name = "conversationId") String conversationId, @d(name = MethodChannelParams.DATA) List<? extends T> data) {
        Intrinsics.checkNotNullParameter(data, MethodChannelParams.DATA);
        return new AkamaiBaseServiceListResponse<>(lastUpdatedTime, conversationId, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AkamaiBaseServiceListResponse)) {
            return false;
        }
        AkamaiBaseServiceListResponse akamaiBaseServiceListResponse = (AkamaiBaseServiceListResponse) other;
        return Intrinsics.areEqual(this.lastUpdatedTime, akamaiBaseServiceListResponse.lastUpdatedTime) && Intrinsics.areEqual(this.conversationId, akamaiBaseServiceListResponse.conversationId) && Intrinsics.areEqual(this.data, akamaiBaseServiceListResponse.data);
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final List<T> getData() {
        return this.data;
    }

    public final Date getLastUpdatedTime() {
        return this.lastUpdatedTime;
    }

    public int hashCode() {
        Date date = this.lastUpdatedTime;
        int iHashCode = (date == null ? 0 : date.hashCode()) * 31;
        String str = this.conversationId;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "AkamaiBaseServiceListResponse(lastUpdatedTime=" + this.lastUpdatedTime + ", conversationId=" + this.conversationId + ", data=" + this.data + ")";
    }
}
