package h1;

import androidx.compose.ui.Modifier;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B \u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u0005*\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rR3\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\t¨\u0006\u0013"}, d2 = {"Lh1/b1;", "Landroidx/compose/ui/Modifier$c;", "Lw2/c2;", "Lkotlin/Function1;", "Ld3/f0;", "", "Lkotlin/ExtensionFunctionType;", "properties", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "D0", "(Ld3/f0;)V", "w2", "()V", "a", "Lkotlin/jvm/functions/Function1;", "getProperties", "()Lkotlin/jvm/functions/Function1;", "Q2", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b1 extends Modifier.c implements w2.c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Function1<? super p004d3.f0, Unit> properties;

    public b1(Function1<? super p004d3.f0, Unit> function1) {
        this.properties = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean O2(p004d3.f0 f0Var, w2.k2 k2Var) {
        Intrinsics.checkNotNull(k2Var, "null cannot be cast to non-null type androidx.compose.material3.internal.ParentSemanticsNode");
        ((t1) k2Var).M2(f0Var);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean P2(w2.k2 k2Var) {
        Intrinsics.checkNotNull(k2Var, "null cannot be cast to non-null type androidx.compose.material3.internal.ParentSemanticsNode");
        ((t1) k2Var).N2();
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // w2.c2
    public void D0(final p004d3.f0 f0Var) throws KotlinNothingValueException {
        w2.l2.c(this, u1.f16416a, new Function1() { // from class: h1.z0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(b1.O2(f0Var, (w2.k2) obj));
            }
        });
        this.properties.invoke(f0Var);
    }

    public final void Q2(Function1<? super p004d3.f0, Unit> function1) {
        this.properties = function1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // androidx.compose.ui.Modifier.c
    public void w2() throws KotlinNothingValueException {
        super.w2();
        w2.l2.c(this, u1.f16416a, new Function1() { // from class: h1.a1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(b1.P2((w2.k2) obj));
            }
        });
    }
}
