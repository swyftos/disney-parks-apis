package j1;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B \u0012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u00020\u0006*\u00020\u0005¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fR3\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\nR\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001e\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lj1/t1;", "Landroidx/compose/ui/e$c;", "Lz2/k2;", "Lz2/c2;", "Lkotlin/Function1;", "Lg3/g0;", "", "Lkotlin/ExtensionFunctionType;", "properties", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "C0", "(Lg3/g0;)V", "M2", "N2", "()V", "a", "Lkotlin/jvm/functions/Function1;", "getProperties", "()Lkotlin/jvm/functions/Function1;", "O2", "", "b", "Z", "semanticsConsumed", "", "c", "Ljava/lang/Object;", "V0", "()Ljava/lang/Object;", "traverseKey", "M0", "()Z", "shouldMergeDescendantSemantics", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class t1 extends androidx.compose.ui.e.c implements z2.k2, z2.c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function1<? super p002g3.g0, Unit> properties;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean semanticsConsumed;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Object traverseKey = u1.f16777a;

    public t1(@NotNull Function1<? super p002g3.g0, Unit> function1) {
        this.properties = function1;
    }

    @Override // z2.c2
    public void C0(@NotNull p002g3.g0 g0Var) {
        if (this.semanticsConsumed) {
            return;
        }
        this.properties.invoke(g0Var);
    }

    @Override // z2.c2
    /* JADX INFO: renamed from: M0 */
    public boolean getMergeDescendants() {
        return true;
    }

    public final void M2(@NotNull p002g3.g0 g0Var) {
        this.semanticsConsumed = true;
        this.properties.invoke(g0Var);
        z2.d2.b(this);
    }

    public final void N2() {
        this.semanticsConsumed = false;
        z2.d2.b(this);
    }

    public final void O2(@NotNull Function1<? super p002g3.g0, Unit> function1) {
        this.properties = function1;
    }

    @Override // z2.k2
    @NotNull
    /* JADX INFO: renamed from: V0, reason: from getter */
    public Object getTraverseKey() {
        return this.traverseKey;
    }
}
