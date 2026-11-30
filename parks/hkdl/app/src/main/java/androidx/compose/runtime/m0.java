package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import p008k1.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0016R\u0016\u0010$\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u0016¨\u0006%"}, d2 = {"Landroidx/compose/runtime/m0;", "", "Lx1/k;", "Landroidx/compose/runtime/t;", "table", "", "parent", "Lk1/t0;", "group", "Landroidx/compose/runtime/n0;", "path", "<init>", "(Landroidx/compose/runtime/t;ILk1/t0;Landroidx/compose/runtime/n0;)V", "", "hasNext", "()Z", "b", "()Lx1/k;", "a", "Landroidx/compose/runtime/t;", "getTable", "()Landroidx/compose/runtime/t;", "I", "getParent", "()I", "c", "Lk1/t0;", "getGroup", "()Lk1/t0;", "d", "Landroidx/compose/runtime/n0;", "getPath", "()Landroidx/compose/runtime/n0;", "e", "version", "f", "index", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/SourceInformationGroupIterator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,4061:1\n1#2:4062\n*E\n"})
final class m0 implements Iterator<x1.k>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final t table;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int parent;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final t0 group;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final n0 path;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int version;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int index;

    public m0(t tVar, int i6, t0 t0Var, n0 n0Var) {
        this.table = tVar;
        this.parent = i6;
        this.group = t0Var;
        this.path = n0Var;
        this.version = tVar.getVersion();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // java.util.Iterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x1.k next() throws KotlinNothingValueException {
        Object obj;
        ArrayList<Object> arrayListF = this.group.f();
        if (arrayListF != null) {
            int i6 = this.index;
            this.index = i6 + 1;
            obj = arrayListF.get(i6);
        } else {
            obj = null;
        }
        if (obj instanceof p008k1.b) {
            return new u(this.table, ((p008k1.b) obj).getLocation(), this.version);
        }
        if (obj instanceof t0) {
            return new o0(this.table, this.parent, (t0) obj, new r(this.path, this.index - 1));
        }
        d.w("Unexpected group information structure");
        throw new KotlinNothingValueException();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        ArrayList<Object> arrayListF = this.group.f();
        return arrayListF != null && this.index < arrayListF.size();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
