package p010z;

import androidx.compose.ui.e;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import x2.n;
import x2.o;
import z2.e0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b!\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\n\u001a\u00020\b*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\u00020\b*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000bJ#\u0010\u000e\u001a\u00020\b*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000bJ#\u0010\u000f\u001a\u00020\b*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lz/q;", "Lz2/e0;", "Landroidx/compose/ui/e$c;", "<init>", "()V", "Lx2/o;", "Lx2/n;", "measurable", "", "height", "minIntrinsicWidth", "(Lx2/o;Lx2/n;I)I", "width", "minIntrinsicHeight", "maxIntrinsicWidth", "maxIntrinsicHeight", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class q extends e.c implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f23084a = e.c.$stable;

    @Override // z2.e0
    public int maxIntrinsicHeight(@NotNull o oVar, @NotNull n nVar, int i6) {
        return nVar.X(i6);
    }

    @Override // z2.e0
    public int maxIntrinsicWidth(@NotNull o oVar, @NotNull n nVar, int i6) {
        return nVar.t0(i6);
    }

    @Override // z2.e0
    public int minIntrinsicHeight(@NotNull o oVar, @NotNull n nVar, int i6) {
        return nVar.m0(i6);
    }

    @Override // z2.e0
    public int minIntrinsicWidth(@NotNull o oVar, @NotNull n nVar, int i6) {
        return nVar.s0(i6);
    }
}
