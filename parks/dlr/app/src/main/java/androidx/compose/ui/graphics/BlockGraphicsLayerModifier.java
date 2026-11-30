package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B \u0012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0015\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u0006*\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR3\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010\nR\u001a\u0010&\u001a\u00020!8\u0016X\u0096D¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010%¨\u0006)"}, d2 = {"Landroidx/compose/ui/graphics/BlockGraphicsLayerModifier;", "Lz2/e0;", "Lz2/c2;", "Landroidx/compose/ui/e$c;", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/x0;", "", "Lkotlin/ExtensionFunctionType;", "layerBlock", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "N2", "()V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "", "toString", "()Ljava/lang/String;", "Lg3/g0;", "C0", "(Lg3/g0;)V", "a", "Lkotlin/jvm/functions/Function1;", "M2", "()Lkotlin/jvm/functions/Function1;", "O2", "", "b", "Z", "S0", "()Z", "isImportantForBounds", "q2", "shouldAutoInvalidate", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGraphicsLayerModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayerModifier.kt\nandroidx/compose/ui/graphics/BlockGraphicsLayerModifier\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,827:1\n82#2:828\n*S KotlinDebug\n*F\n+ 1 GraphicsLayerModifier.kt\nandroidx/compose/ui/graphics/BlockGraphicsLayerModifier\n*L\n709#1:828\n*E\n"})
public final class BlockGraphicsLayerModifier extends androidx.compose.ui.e.c implements z2.e0, z2.c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f5048c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private Function1<? super x0, Unit> block;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean isImportantForBounds;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<androidx.compose.ui.layout.v.a, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.v f5051l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ BlockGraphicsLayerModifier f5052p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.ui.layout.v vVar, BlockGraphicsLayerModifier blockGraphicsLayerModifier) {
            super(1);
            this.f5051l = vVar;
            this.f5052p = blockGraphicsLayerModifier;
        }

        public final void a(androidx.compose.ui.layout.v.a aVar) {
            androidx.compose.ui.layout.v.a.l0(aVar, this.f5051l, 0, 0, 0.0f, this.f5052p.M2(), 4, null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((androidx.compose.ui.layout.v.a) obj);
            return Unit.INSTANCE;
        }
    }

    public BlockGraphicsLayerModifier(@NotNull Function1<? super x0, Unit> function1) {
        this.block = function1;
    }

    @Override // z2.c2
    public void C0(@NotNull p002g3.g0 g0Var) {
    }

    @NotNull
    public final Function1<x0, Unit> M2() {
        return this.block;
    }

    public final void N2() {
        z2.f1 wrapped = z2.k.k(this, z2.h1.a(2)).getWrapped();
        if (wrapped != null) {
            wrapped.N3(this.block, true);
        }
    }

    public final void O2(@NotNull Function1<? super x0, Unit> function1) {
        this.block = function1;
    }

    @Override // z2.c2
    /* JADX INFO: renamed from: S0, reason: from getter */
    public boolean getIsImportantForBounds() {
        return this.isImportantForBounds;
    }

    @Override // z2.e0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public x2.e0 mo0measure3p2s80s(@NotNull androidx.compose.ui.layout.m mVar, @NotNull x2.c0 c0Var, long j6) {
        androidx.compose.ui.layout.v vVarU0 = c0Var.u0(j6);
        return androidx.compose.ui.layout.m.s1(mVar, vVarU0.getWidth(), vVarU0.getHeight(), null, new a(vVarU0, this), 4, null);
    }

    @Override // androidx.compose.ui.e.c
    /* JADX INFO: renamed from: q2 */
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @NotNull
    public String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.block + ')';
    }
}
