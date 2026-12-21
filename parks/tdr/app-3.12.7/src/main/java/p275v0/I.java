package p275v0;

import Ca.i;
import Ka.p;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: DataStoreImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\fB\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000eR\u0018\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lv0/I;", "LCa/i$b;", "parent", "Lv0/j;", "instance", "<init>", "(Lv0/I;Lv0/j;)V", "Lv0/h;", "candidate", "Lza/G;", "b", "(Lv0/h;)V", "a", "Lv0/I;", "Lv0/j;", "LCa/i$c;", "getKey", "()LCa/i$c;", "key", "c", "datastore-core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class I implements i.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f56835d = "Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.";

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final I parent;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final C5350j<?> instance;

    public I(I i10, C5350j<?> instance) {
        C4448t.f(instance, "instance");
        this.parent = i10;
        this.instance = instance;
    }

    public final void b(InterfaceC5348h<?> candidate) {
        C4448t.f(candidate, "candidate");
        if (this.instance == candidate) {
            throw new IllegalStateException(f56835d.toString());
        }
        I i10 = this.parent;
        if (i10 != null) {
            i10.b(candidate);
        }
    }

    @Override // Ca.i
    public <R> R fold(R r10, p<? super R, ? super i.b, ? extends R> pVar) {
        return (R) i.b.a.a(this, r10, pVar);
    }

    @Override // Ca.i.b, Ca.i
    public <E extends i.b> E get(i.c<E> cVar) {
        return (E) i.b.a.b(this, cVar);
    }

    @Override // Ca.i.b
    public i.c<?> getKey() {
        return Companion.C0530a.f56838a;
    }

    @Override // Ca.i
    public i minusKey(i.c<?> cVar) {
        return i.b.a.c(this, cVar);
    }

    @Override // Ca.i
    public i plus(i iVar) {
        return i.b.a.d(this, iVar);
    }
}
