package androidx.compose.ui;

import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import x2.c0;
import z2.e0;

/* JADX INFO: renamed from: androidx.compose.ui.f, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u000f\u001a\u00020\f*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0006¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/f;", "Lz2/e0;", "Landroidx/compose/ui/e$c;", "", "zIndex", "<init>", "(F)V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "", "toString", "()Ljava/lang/String;", "a", "F", "M2", "()F", "N2", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZIndexModifier extends e.c implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private float zIndex;

    /* JADX INFO: renamed from: androidx.compose.ui.f$a */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<v.a, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ v f4956l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ ZIndexModifier f4957p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(v vVar, ZIndexModifier zIndexModifier) {
            super(1);
            this.f4956l = vVar;
            this.f4957p = zIndexModifier;
        }

        public final void a(v.a aVar) {
            aVar.H(this.f4956l, 0, 0, this.f4957p.getZIndex());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((v.a) obj);
            return Unit.INSTANCE;
        }
    }

    public ZIndexModifier(float f6) {
        this.zIndex = f6;
    }

    /* JADX INFO: renamed from: M2, reason: from getter */
    public final float getZIndex() {
        return this.zIndex;
    }

    public final void N2(float f6) {
        this.zIndex = f6;
    }

    @Override // z2.e0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public x2.e0 mo0measure3p2s80s(@NotNull m mVar, @NotNull c0 c0Var, long j6) {
        v vVarU0 = c0Var.u0(j6);
        return m.s1(mVar, vVarU0.getWidth(), vVarU0.getHeight(), null, new a(vVarU0, this), 4, null);
    }

    @NotNull
    public String toString() {
        return "ZIndexModifier(zIndex=" + this.zIndex + ')';
    }
}
