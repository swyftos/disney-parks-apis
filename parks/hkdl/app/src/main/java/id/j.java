package id;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR*\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0006@@X\u0086.¢\u0006\u0012\n\u0004\b\n\u0010\u0011\u001a\u0004\b\b\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lid/j;", "Lid/n;", "Lod/g;", "settings", "Lod/e;", "eventListener", "<init>", "(Lod/g;Lod/e;)V", "c", "Lod/g;", "e", "()Lod/g;", "d", "Lod/e;", "()Lod/e;", "Lod/d;", "<set-?>", "Lod/d;", "()Lod/d;", "f", "(Lod/d;)V", "eventHandler", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class j extends n<j> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final od.g settings;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final od.e eventListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public od.d eventHandler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(od.g gVar, od.e eVar) {
        super(eVar, null);
        Intrinsics.checkNotNullParameter(gVar, "settings");
        Intrinsics.checkNotNullParameter(eVar, "eventListener");
        this.settings = gVar;
        this.eventListener = eVar;
    }

    public final od.d c() {
        od.d dVar = this.eventHandler;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventHandler");
        return null;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final od.e getEventListener() {
        return this.eventListener;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final od.g getSettings() {
        return this.settings;
    }

    public final void f(od.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<set-?>");
        this.eventHandler = dVar;
    }
}
