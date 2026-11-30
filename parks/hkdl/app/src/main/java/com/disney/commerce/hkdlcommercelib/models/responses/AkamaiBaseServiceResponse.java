package com.disney.commerce.hkdlcommercelib.models.responses;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.squareup.moshi.d;
import com.squareup.moshi.e;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@e(generateAdapter = true)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B)\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000e\u0010\u0013\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u000fJ6\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0003\u0010\u0007\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/responses/AkamaiBaseServiceResponse;", "T", C4Constants.LogDomain.DEFAULT, "lastUpdatedTime", "Ljava/util/Date;", "conversationId", C4Constants.LogDomain.DEFAULT, MethodChannelParams.DATA, "<init>", "(Ljava/util/Date;Ljava/lang/String;Ljava/lang/Object;)V", "getLastUpdatedTime", "()Ljava/util/Date;", "getConversationId", "()Ljava/lang/String;", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "component3", "copy", "(Ljava/util/Date;Ljava/lang/String;Ljava/lang/Object;)Lcom/disney/commerce/hkdlcommercelib/models/responses/AkamaiBaseServiceResponse;", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class AkamaiBaseServiceResponse<T> {
    public static final int $stable = 8;
    private final String conversationId;
    private final T data;
    private final Date lastUpdatedTime;

    public AkamaiBaseServiceResponse(@d(name = "lastUpdatedTime") Date date, @d(name = "conversationId") String str, @d(name = MethodChannelParams.DATA) T t) {
        this.lastUpdatedTime = date;
        this.conversationId = str;
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AkamaiBaseServiceResponse copy$default(AkamaiBaseServiceResponse akamaiBaseServiceResponse, Date date, String str, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            date = akamaiBaseServiceResponse.lastUpdatedTime;
        }
        if ((i & 2) != 0) {
            str = akamaiBaseServiceResponse.conversationId;
        }
        if ((i & 4) != 0) {
            obj = akamaiBaseServiceResponse.data;
        }
        return akamaiBaseServiceResponse.copy(date, str, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Date getLastUpdatedTime() {
        return this.lastUpdatedTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    public final T component3() {
        return this.data;
    }

    public final AkamaiBaseServiceResponse<T> copy(@d(name = "lastUpdatedTime") Date lastUpdatedTime, @d(name = "conversationId") String conversationId, @d(name = MethodChannelParams.DATA) T data) {
        return new AkamaiBaseServiceResponse<>(lastUpdatedTime, conversationId, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AkamaiBaseServiceResponse)) {
            return false;
        }
        AkamaiBaseServiceResponse akamaiBaseServiceResponse = (AkamaiBaseServiceResponse) other;
        return Intrinsics.areEqual(this.lastUpdatedTime, akamaiBaseServiceResponse.lastUpdatedTime) && Intrinsics.areEqual(this.conversationId, akamaiBaseServiceResponse.conversationId) && Intrinsics.areEqual(this.data, akamaiBaseServiceResponse.data);
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final T getData() {
        return this.data;
    }

    public final Date getLastUpdatedTime() {
        return this.lastUpdatedTime;
    }

    public int hashCode() {
        Date date = this.lastUpdatedTime;
        int iHashCode = (date == null ? 0 : date.hashCode()) * 31;
        String str = this.conversationId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        T t = this.data;
        return iHashCode2 + (t != null ? t.hashCode() : 0);
    }

    public String toString() {
        return "AkamaiBaseServiceResponse(lastUpdatedTime=" + this.lastUpdatedTime + ", conversationId=" + this.conversationId + ", data=" + this.data + ")";
    }
}
