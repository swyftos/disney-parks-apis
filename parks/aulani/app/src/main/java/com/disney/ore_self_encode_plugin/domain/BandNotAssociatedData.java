package com.disney.ore_self_encode_plugin.domain;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfEncodeEvents.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/ore_self_encode_plugin/domain/BandNotAssociatedData;", "", SelfEncodeEventsKt.VISUAL_ID_ATTRIBUTE, "", "<init>", "(Ljava/lang/String;)V", "getVisualId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ore_self_encode_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class BandNotAssociatedData {
    private final String visualId;

    public static /* synthetic */ BandNotAssociatedData copy$default(BandNotAssociatedData bandNotAssociatedData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bandNotAssociatedData.visualId;
        }
        return bandNotAssociatedData.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVisualId() {
        return this.visualId;
    }

    public final BandNotAssociatedData copy(String visualId) {
        Intrinsics.checkNotNullParameter(visualId, SelfEncodeEventsKt.VISUAL_ID_ATTRIBUTE);
        return new BandNotAssociatedData(visualId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BandNotAssociatedData) && Intrinsics.areEqual(this.visualId, ((BandNotAssociatedData) other).visualId);
    }

    public int hashCode() {
        return this.visualId.hashCode();
    }

    public String toString() {
        return "BandNotAssociatedData(visualId=" + this.visualId + ")";
    }

    public BandNotAssociatedData(String str) {
        Intrinsics.checkNotNullParameter(str, SelfEncodeEventsKt.VISUAL_ID_ATTRIBUTE);
        this.visualId = str;
    }

    public final String getVisualId() {
        return this.visualId;
    }
}
