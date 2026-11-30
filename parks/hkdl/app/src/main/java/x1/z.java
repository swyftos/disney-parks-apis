package x1;

import androidx.compose.runtime.SlotWriter;
import kotlin.Metadata;
import p008k1.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lx1/z;", "Lx1/a;", "Landroidx/compose/runtime/v;", "writer", "<init>", "(Landroidx/compose/runtime/v;)V", "Lk1/b;", "anchor", "Lk1/t0;", "h", "(Lk1/b;)Lk1/t0;", "", "d", "(Lk1/b;)I", "b", "Landroidx/compose/runtime/v;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class z extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SlotWriter writer;

    public z(SlotWriter slotWriter) {
        this.writer = slotWriter;
    }

    @Override // x1.a
    public int d(p008k1.b anchor) {
        SlotWriter slotWriter = this.writer;
        return slotWriter.i0(slotWriter.C(anchor));
    }

    @Override // x1.a
    public t0 h(p008k1.b anchor) {
        SlotWriter slotWriter = this.writer;
        return slotWriter.g1(slotWriter.C(anchor));
    }
}
