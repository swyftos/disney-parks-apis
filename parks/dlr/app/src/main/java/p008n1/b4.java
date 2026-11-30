package p008n1;

import a2.k;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, d2 = {"Ln1/b4;", "La2/k;", "", "Ln1/a4;", "table", "", "group", "version", "<init>", "(Ln1/a4;II)V", "", "d", "()V", "", "iterator", "()Ljava/util/Iterator;", "a", "Ln1/a4;", "getTable", "()Ln1/a4;", "b", "I", "getGroup", "()I", "c", "getVersion", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/SlotTableGroup\n+ 2 SlotTable.kt\nandroidx/compose/runtime/SlotTableKt\n+ 3 SlotTable.kt\nandroidx/compose/runtime/SlotTable\n*L\n1#1,4061:1\n3773#2:4062\n3827#2:4063\n3767#2,4:4064\n3878#2:4075\n3878#2:4076\n159#3,7:4068\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/SlotTableGroup\n*L\n3344#1:4062\n3345#1:4063\n3351#1:4064,4\n3382#1:4075\n3384#1:4076\n3362#1:4068,7\n*E\n"})
final class b4 implements k, Iterable<k>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final a4 table;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int group;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int version;

    public b4(@NotNull a4 a4Var, int i6, int i7) {
        this.table = a4Var;
        this.group = i6;
        this.version = i7;
    }

    private final void d() {
        if (this.table.getVersion() != this.version) {
            c4.u();
        }
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<k> iterator() {
        d();
        f1 f1VarD = this.table.D(this.group);
        if (f1VarD != null) {
            a4 a4Var = this.table;
            int i6 = this.group;
            return new r4(a4Var, i6, f1VarD, new c(i6));
        }
        a4 a4Var2 = this.table;
        int i7 = this.group;
        return new d1(a4Var2, i7 + 1, i7 + c4.o(a4Var2.getGroups(), this.group));
    }
}
