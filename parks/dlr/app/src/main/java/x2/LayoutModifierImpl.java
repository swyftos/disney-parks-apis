package x2;

import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: x2.y, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B,\u0012#\u0010\t\u001a\u001f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\u0002\b\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R?\u0010\t\u001a\u001f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\u0002\b\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, d2 = {"Lx2/y;", "Lz2/e0;", "Landroidx/compose/ui/e$c;", "Lkotlin/Function3;", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "Lx3/b;", "Lx2/e0;", "Lkotlin/ExtensionFunctionType;", "measureBlock", "<init>", "(Lkotlin/jvm/functions/Function3;)V", "measurable", "constraints", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "", "toString", "()Ljava/lang/String;", "a", "Lkotlin/jvm/functions/Function3;", "getMeasureBlock", "()Lkotlin/jvm/functions/Function3;", "M2", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LayoutModifierImpl extends androidx.compose.ui.e.c implements z2.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private Function3<? super androidx.compose.ui.layout.m, ? super c0, ? super x3.b, ? extends e0> measureBlock;

    public LayoutModifierImpl(@NotNull Function3<? super androidx.compose.ui.layout.m, ? super c0, ? super x3.b, ? extends e0> function3) {
        this.measureBlock = function3;
    }

    public final void M2(@NotNull Function3<? super androidx.compose.ui.layout.m, ? super c0, ? super x3.b, ? extends e0> function3) {
        this.measureBlock = function3;
    }

    @Override // z2.e0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public e0 mo0measure3p2s80s(@NotNull androidx.compose.ui.layout.m mVar, @NotNull c0 c0Var, long j6) {
        return (e0) this.measureBlock.invoke(mVar, c0Var, x3.b.a(j6));
    }

    @NotNull
    public String toString() {
        return "LayoutModifierImpl(measureBlock=" + this.measureBlock + ')';
    }
}
