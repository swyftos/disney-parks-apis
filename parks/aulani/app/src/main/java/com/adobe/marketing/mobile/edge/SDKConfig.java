package com.adobe.marketing.mobile.edge;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SDKConfig.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u000fJ\t\u0010\u0011\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/adobe/marketing/mobile/edge/SDKConfig;", "", "datastream", "Lcom/adobe/marketing/mobile/edge/Datastream;", "(Lcom/adobe/marketing/mobile/edge/Datastream;)V", "getDatastream", "()Lcom/adobe/marketing/mobile/edge/Datastream;", "component1", "copy", "equals", "", "other", "hashCode", "", "toMap", "", "", "toString", "edge_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class SDKConfig {
    private final Datastream datastream;

    public static /* synthetic */ SDKConfig copy$default(SDKConfig sDKConfig, Datastream datastream, int i, Object obj) {
        if ((i & 1) != 0) {
            datastream = sDKConfig.datastream;
        }
        return sDKConfig.copy(datastream);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Datastream getDatastream() {
        return this.datastream;
    }

    public final SDKConfig copy(Datastream datastream) {
        Intrinsics.checkNotNullParameter(datastream, "datastream");
        return new SDKConfig(datastream);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SDKConfig) && Intrinsics.areEqual(this.datastream, ((SDKConfig) other).datastream);
    }

    public int hashCode() {
        return this.datastream.hashCode();
    }

    public String toString() {
        return "SDKConfig(datastream=" + this.datastream + ')';
    }

    public SDKConfig(Datastream datastream) {
        Intrinsics.checkNotNullParameter(datastream, "datastream");
        this.datastream = datastream;
    }

    public final Datastream getDatastream() {
        return this.datastream;
    }

    public final Map<String, Object> toMap() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("datastream", this.datastream.toMap())});
    }
}
