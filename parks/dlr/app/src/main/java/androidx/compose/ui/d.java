package androidx.compose.ui;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p008n1.i0;
import z2.k;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR*\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u0005¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/d;", "Landroidx/compose/ui/e$c;", "Ln1/i0;", "map", "<init>", "(Ln1/i0;)V", "", "v2", "()V", "value", "a", "Ln1/i0;", "getMap", "()Ln1/i0;", "M2", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d extends e.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private i0 map;

    public d(@NotNull i0 i0Var) {
        this.map = i0Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final void M2(@NotNull i0 i0Var) throws KotlinNothingValueException {
        this.map = i0Var;
        k.p(this).e(i0Var);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // androidx.compose.ui.e.c
    public void v2() throws KotlinNothingValueException {
        k.p(this).e(this.map);
    }
}
