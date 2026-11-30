package pq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: pq.p, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lpq/p;", "", "Lxq/h;", "parentSection", "Lpq/l;", "listener", "", "zLayer", "<init>", "(Lxq/h;Lpq/l;F)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lxq/h;", "b", "()Lxq/h;", "Lpq/l;", "a", "()Lpq/l;", "F", "c", "()F", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class StandaloneMessageSectionData {
    private final l listener;
    private final xq.h parentSection;
    private final float zLayer;

    public StandaloneMessageSectionData(xq.h hVar, l lVar, float f) {
        Intrinsics.checkNotNullParameter(hVar, "parentSection");
        Intrinsics.checkNotNullParameter(lVar, "listener");
        this.parentSection = hVar;
        this.listener = lVar;
        this.zLayer = f;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final l getListener() {
        return this.listener;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final xq.h getParentSection() {
        return this.parentSection;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final float getZLayer() {
        return this.zLayer;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StandaloneMessageSectionData)) {
            return false;
        }
        StandaloneMessageSectionData standaloneMessageSectionData = (StandaloneMessageSectionData) other;
        return Intrinsics.areEqual(this.parentSection, standaloneMessageSectionData.parentSection) && Intrinsics.areEqual(this.listener, standaloneMessageSectionData.listener) && Float.compare(this.zLayer, standaloneMessageSectionData.zLayer) == 0;
    }

    public int hashCode() {
        return (((this.parentSection.hashCode() * 31) + this.listener.hashCode()) * 31) + Float.hashCode(this.zLayer);
    }

    public String toString() {
        return "StandaloneMessageSectionData(parentSection=" + this.parentSection + ", listener=" + this.listener + ", zLayer=" + this.zLayer + ")";
    }
}
