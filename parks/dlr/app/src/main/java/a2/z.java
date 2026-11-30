package a2;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.SlotWriter;
import p008n1.f1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La2/z;", "La2/a;", "Ln1/d4;", "writer", "<init>", "(Ln1/d4;)V", "Ln1/b;", "anchor", "Ln1/f1;", "h", "(Ln1/b;)Ln1/f1;", "", "d", "(Ln1/b;)I", "b", "Ln1/d4;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class z extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final SlotWriter writer;

    public z(@NotNull SlotWriter slotWriter) {
        this.writer = slotWriter;
    }

    @Override // a2.a
    public int d(@NotNull p008n1.b anchor) {
        SlotWriter slotWriter = this.writer;
        return slotWriter.i0(slotWriter.C(anchor));
    }

    @Override // a2.a
    @Nullable
    public f1 h(@NotNull p008n1.b anchor) {
        SlotWriter slotWriter = this.writer;
        return slotWriter.g1(slotWriter.C(anchor));
    }
}
