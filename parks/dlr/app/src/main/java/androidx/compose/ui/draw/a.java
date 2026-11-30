package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.v0;
import f2.i;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.s;
import x3.t;
import z2.h1;
import z2.k;
import z2.k1;
import z2.l1;
import z2.u;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B(\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0013J\u000f\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0013J\u000f\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u0013J\u0013\u0010\u001a\u001a\u00020\u0011*\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$RL\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t2\u0017\u0010&\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0014\u00100\u001a\u00020-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00107\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u00106R\u0011\u0010;\u001a\u0002088F¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006<"}, d2 = {"Landroidx/compose/ui/draw/a;", "Landroidx/compose/ui/e$c;", "Lf2/c;", "Lz2/k1;", "Lf2/b;", "Lf2/d;", "cacheDrawScope", "Lkotlin/Function1;", "Lf2/i;", "Lkotlin/ExtensionFunctionType;", "block", "<init>", "(Lf2/d;Lkotlin/jvm/functions/Function1;)V", "Lj2/c;", "contentDrawScope", "O2", "(Lj2/c;)Lf2/i;", "", "w2", "()V", "x2", "u0", "p1", "B1", "E", "j1", "q", "(Lj2/c;)V", "a", "Lf2/d;", "", "b", "Z", "isCacheValid", "Landroidx/compose/ui/draw/f;", "c", "Landroidx/compose/ui/draw/f;", "cachedGraphicsContext", "value", "d", "Lkotlin/jvm/functions/Function1;", "M2", "()Lkotlin/jvm/functions/Function1;", "P2", "(Lkotlin/jvm/functions/Function1;)V", "Lx3/d;", "getDensity", "()Lx3/d;", "density", "Lx3/t;", "getLayoutDirection", "()Lx3/t;", "layoutDirection", "Lh2/k;", "()J", "size", "Landroidx/compose/ui/graphics/v0;", "N2", "()Landroidx/compose/ui/graphics/v0;", "graphicsContext", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDrawModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawModifier.kt\nandroidx/compose/ui/draw/CacheDrawModifierNodeImpl\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,475:1\n106#2:476\n1#3:477\n78#4,5:478\n*S KotlinDebug\n*F\n+ 1 DrawModifier.kt\nandroidx/compose/ui/draw/CacheDrawModifierNodeImpl\n*L\n266#1:476\n322#1:478,5\n*E\n"})
final class a extends androidx.compose.ui.e.c implements f2.c, k1, f2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final f2.d cacheDrawScope;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean isCacheValid;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private f cachedGraphicsContext;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function1<? super f2.d, i> block;

    /* JADX INFO: renamed from: androidx.compose.ui.draw.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/graphics/v0;", "f", "()Landroidx/compose/ui/graphics/v0;"}, k = 3, mv = {2, 0, 0})
    static final class C0057a extends Lambda implements Function0<v0> {
        C0057a() {
            super(0);
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final v0 invoke() {
            return a.this.N2();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ f2.d f4942p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(f2.d dVar) {
            super(0);
            this.f4942p = dVar;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m16invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m16invoke() {
            a.this.M2().invoke(this.f4942p);
        }
    }

    public a(@NotNull f2.d dVar, @NotNull Function1<? super f2.d, i> function1) {
        this.cacheDrawScope = dVar;
        this.block = function1;
        dVar.t(this);
        dVar.E(new C0057a());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final i O2(j2.c contentDrawScope) throws KotlinNothingValueException {
        if (!this.isCacheValid) {
            f2.d dVar = this.cacheDrawScope;
            dVar.x(null);
            dVar.v(contentDrawScope);
            l1.a(this, new b(dVar));
            if (dVar.getDrawResult() == null) {
                w2.a.c("DrawResult not defined, did you forget to call onDraw?");
                throw new KotlinNothingValueException();
            }
            this.isCacheValid = true;
        }
        i drawResult = this.cacheDrawScope.getDrawResult();
        Intrinsics.checkNotNull(drawResult);
        return drawResult;
    }

    @Override // f2.c
    public void B1() {
        f fVar = this.cachedGraphicsContext;
        if (fVar != null) {
            fVar.d();
        }
        this.isCacheValid = false;
        this.cacheDrawScope.x(null);
        u.a(this);
    }

    @Override // z2.j, z2.x1
    public void E() {
        B1();
    }

    @NotNull
    public final Function1<f2.d, i> M2() {
        return this.block;
    }

    @NotNull
    public final v0 N2() {
        f fVar = this.cachedGraphicsContext;
        if (fVar == null) {
            fVar = new f();
            this.cachedGraphicsContext = fVar;
        }
        if (fVar.getGraphicsContext() == null) {
            fVar.e(k.m(this));
        }
        return fVar;
    }

    public final void P2(@NotNull Function1<? super f2.d, i> function1) {
        this.block = function1;
        B1();
    }

    @Override // f2.b
    public long b() {
        return s.d(k.k(this, h1.a(128)).a());
    }

    @Override // f2.b
    @NotNull
    public x3.d getDensity() {
        return k.l(this);
    }

    @Override // f2.b
    @NotNull
    public t getLayoutDirection() {
        return k.o(this);
    }

    @Override // z2.j
    public void j1() {
        B1();
    }

    @Override // z2.k1
    public void p1() {
        B1();
    }

    @Override // z2.t
    public void q(@NotNull j2.c cVar) {
        O2(cVar).a().invoke(cVar);
    }

    @Override // z2.t
    public void u0() {
        B1();
    }

    @Override // androidx.compose.ui.e.c
    public void w2() {
        super.w2();
        f fVar = this.cachedGraphicsContext;
        if (fVar != null) {
            fVar.d();
        }
    }

    @Override // androidx.compose.ui.e.c
    public void x2() {
        super.x2();
        B1();
    }
}
