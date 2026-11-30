package com.adobe.marketing.mobile.launch.rulesengine;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RuleMeta.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/RuleMeta;", "", "reEvaluate", "", "(Z)V", "getReEvaluate", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class RuleMeta {
    public static final int $stable = 0;
    private final boolean reEvaluate;

    public RuleMeta() {
        this(false, 1, null);
    }

    public static /* synthetic */ RuleMeta copy$default(RuleMeta ruleMeta, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = ruleMeta.reEvaluate;
        }
        return ruleMeta.copy(z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getReEvaluate() {
        return this.reEvaluate;
    }

    public final RuleMeta copy(boolean reEvaluate) {
        return new RuleMeta(reEvaluate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RuleMeta) && this.reEvaluate == ((RuleMeta) other).reEvaluate;
    }

    public int hashCode() {
        boolean z = this.reEvaluate;
        if (z) {
            return 1;
        }
        return z ? 1 : 0;
    }

    public String toString() {
        return "RuleMeta(reEvaluate=" + this.reEvaluate + ')';
    }

    public RuleMeta(boolean z) {
        this.reEvaluate = z;
    }

    public /* synthetic */ RuleMeta(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }

    public final boolean getReEvaluate() {
        return this.reEvaluate;
    }
}
