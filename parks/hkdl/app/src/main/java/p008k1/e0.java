package p008k1;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import x1.l;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lk1/e0;", "", "Lx1/l;", "observer", "", "root", "Lk1/t;", "parent", "<init>", "(Lx1/l;ZLk1/t;)V", "a", "()Lx1/l;", "Z", "getRoot", "()Z", "setRoot", "(Z)V", "b", "Lk1/t;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean root;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final t parent;

    public e0(l lVar, boolean z6, t tVar) {
        this.root = z6;
        this.parent = tVar;
    }

    public final l a() {
        if (this.root) {
            return null;
        }
        this.parent.getObserverHolder();
        Intrinsics.areEqual((Object) null, (Object) null);
        return null;
    }

    public /* synthetic */ e0(l lVar, boolean z6, t tVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? null : lVar, (i6 & 2) != 0 ? false : z6, tVar);
    }
}
