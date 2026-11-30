package z2;

import androidx.compose.ui.e.c;
import androidx.compose.ui.platform.ValueElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000H&¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\n*\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lz2/z0;", "Landroidx/compose/ui/e$c;", "N", "Landroidx/compose/ui/e$b;", "Landroidx/compose/ui/platform/v1;", "<init>", "()V", "f", "()Landroidx/compose/ui/e$c;", "node", "", "l", "(Landroidx/compose/ui/e$c;)V", "Landroidx/compose/ui/platform/y1;", "k", "(Landroidx/compose/ui/platform/y1;)V", "d", "Landroidx/compose/ui/platform/y1;", "_inspectorValues", "j", "()Landroidx/compose/ui/platform/y1;", "inspectorValues", "", "e", "()Ljava/lang/String;", "nameFallback", "", "a", "()Ljava/lang/Object;", "valueOverride", "Lkotlin/sequences/Sequence;", "Landroidx/compose/ui/platform/d3;", "c", "()Lkotlin/sequences/Sequence;", "inspectableElements", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModifierNodeElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifierNodeElement.kt\nandroidx/compose/ui/node/ModifierNodeElement\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,106:1\n1#2:107\n*E\n"})
public abstract class z0<N extends androidx.compose.ui.e.c> implements androidx.compose.ui.e.b, androidx.compose.ui.platform.v1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private androidx.compose.ui.platform.y1 _inspectorValues;

    private final androidx.compose.ui.platform.y1 j() {
        androidx.compose.ui.platform.y1 y1Var = this._inspectorValues;
        if (y1Var != null) {
            return y1Var;
        }
        androidx.compose.ui.platform.y1 y1Var2 = new androidx.compose.ui.platform.y1();
        y1Var2.d(Reflection.getOrCreateKotlinClass(getClass()).getSimpleName());
        k(y1Var2);
        this._inspectorValues = y1Var2;
        return y1Var2;
    }

    @Override // androidx.compose.ui.platform.v1
    @Nullable
    public final Object a() {
        return j().getValue();
    }

    @Override // androidx.compose.ui.platform.v1
    @NotNull
    public final Sequence<ValueElement> c() {
        return j().getProperties();
    }

    @Override // androidx.compose.ui.platform.v1
    @Nullable
    public final String e() {
        return j().getName();
    }

    @NotNull
    public abstract N f();

    public void k(@NotNull androidx.compose.ui.platform.y1 y1Var) {
        b2.d.c(y1Var, this);
    }

    public abstract void l(@NotNull N node);
}
