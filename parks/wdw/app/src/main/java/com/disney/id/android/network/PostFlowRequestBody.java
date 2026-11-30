package com.disney.id.android.network;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001BC\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003JJ\u0010\u0017\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0004HÖ\u0001R$\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/id/android/network/PostFlowRequestBody;", C4Constants.LogDomain.DEFAULT, "data", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, UXProxyConstants.Telemetry.DEPTH_KEY, C4Constants.LogDomain.DEFAULT, "interactionId", UXProxyConstants.Telemetry.REFERRER_KEY, "<init>", "(Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getData", "()Ljava/util/Map;", "getDepth", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getInteractionId", "()Ljava/lang/String;", "getReferrer", "component1", "component2", "component3", "component4", "copy", "(Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/id/android/network/PostFlowRequestBody;", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class PostFlowRequestBody {
    public static final int $stable = 8;

    @SerializedName("data")
    @Nullable
    private final Map<String, Object> data;

    @SerializedName(UXProxyConstants.Telemetry.DEPTH_KEY)
    @Nullable
    private final Integer depth;

    @SerializedName("interactionId")
    @Nullable
    private final String interactionId;

    @SerializedName(UXProxyConstants.Telemetry.REFERRER_KEY)
    @Nullable
    private final String referrer;

    public PostFlowRequestBody() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PostFlowRequestBody copy$default(PostFlowRequestBody postFlowRequestBody, Map map, Integer num, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            map = postFlowRequestBody.data;
        }
        if ((i & 2) != 0) {
            num = postFlowRequestBody.depth;
        }
        if ((i & 4) != 0) {
            str = postFlowRequestBody.interactionId;
        }
        if ((i & 8) != 0) {
            str2 = postFlowRequestBody.referrer;
        }
        return postFlowRequestBody.copy(map, num, str, str2);
    }

    @Nullable
    public final Map<String, Object> component1() {
        return this.data;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getDepth() {
        return this.depth;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getInteractionId() {
        return this.interactionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReferrer() {
        return this.referrer;
    }

    @NotNull
    public final PostFlowRequestBody copy(@Nullable Map<String, ? extends Object> data, @Nullable Integer depth, @Nullable String interactionId, @Nullable String referrer) {
        return new PostFlowRequestBody(data, depth, interactionId, referrer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostFlowRequestBody)) {
            return false;
        }
        PostFlowRequestBody postFlowRequestBody = (PostFlowRequestBody) other;
        return Intrinsics.areEqual(this.data, postFlowRequestBody.data) && Intrinsics.areEqual(this.depth, postFlowRequestBody.depth) && Intrinsics.areEqual(this.interactionId, postFlowRequestBody.interactionId) && Intrinsics.areEqual(this.referrer, postFlowRequestBody.referrer);
    }

    @Nullable
    public final Map<String, Object> getData() {
        return this.data;
    }

    @Nullable
    public final Integer getDepth() {
        return this.depth;
    }

    @Nullable
    public final String getInteractionId() {
        return this.interactionId;
    }

    @Nullable
    public final String getReferrer() {
        return this.referrer;
    }

    public int hashCode() {
        Map<String, Object> map = this.data;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Integer num = this.depth;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.interactionId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.referrer;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PostFlowRequestBody(data=" + this.data + ", depth=" + this.depth + ", interactionId=" + this.interactionId + ", referrer=" + this.referrer + ")";
    }

    public PostFlowRequestBody(@Nullable Map<String, ? extends Object> map, @Nullable Integer num, @Nullable String str, @Nullable String str2) {
        this.data = map;
        this.depth = num;
        this.interactionId = str;
        this.referrer = str2;
    }

    public /* synthetic */ PostFlowRequestBody(Map map, Integer num, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : map, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2);
    }
}
