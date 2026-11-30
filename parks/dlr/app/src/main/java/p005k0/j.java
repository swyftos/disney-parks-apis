package p005k0;

import a0.h0;
import androidx.compose.ui.e;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.d;
import x3.n;
import z2.u1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\f*\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR*\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015¨\u0006\u001c"}, d2 = {"Lk0/j;", "Landroidx/compose/ui/e$c;", "Lz2/u1;", "La0/h0;", "", "fadeInSpec", "Lx3/n;", "placementSpec", "fadeOutSpec", "<init>", "(La0/h0;La0/h0;La0/h0;)V", "Lx3/d;", "", "parentData", "v", "(Lx3/d;Ljava/lang/Object;)Ljava/lang/Object;", "a", "La0/h0;", "M2", "()La0/h0;", "P2", "(La0/h0;)V", "b", "O2", "R2", "c", "N2", "Q2", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j extends e.c implements u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private h0<Float> fadeInSpec;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private h0<n> placementSpec;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private h0<Float> fadeOutSpec;

    public j(@Nullable h0<Float> h0Var, @Nullable h0<n> h0Var2, @Nullable h0<Float> h0Var3) {
        this.fadeInSpec = h0Var;
        this.placementSpec = h0Var2;
        this.fadeOutSpec = h0Var3;
    }

    @Nullable
    public final h0<Float> M2() {
        return this.fadeInSpec;
    }

    @Nullable
    public final h0<Float> N2() {
        return this.fadeOutSpec;
    }

    @Nullable
    public final h0<n> O2() {
        return this.placementSpec;
    }

    public final void P2(@Nullable h0<Float> h0Var) {
        this.fadeInSpec = h0Var;
    }

    public final void Q2(@Nullable h0<Float> h0Var) {
        this.fadeOutSpec = h0Var;
    }

    public final void R2(@Nullable h0<n> h0Var) {
        this.placementSpec = h0Var;
    }

    @Override // z2.u1
    @NotNull
    public Object v(@NotNull d dVar, @Nullable Object obj) {
        return this;
    }
}
