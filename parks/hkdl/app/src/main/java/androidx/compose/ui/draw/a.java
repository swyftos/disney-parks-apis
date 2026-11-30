package androidx.compose.ui.draw;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.v0;
import c2.i;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.s;
import u3.t;
import w2.h1;
import w2.k;
import w2.k1;
import w2.l1;
import w2.u;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B(\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0013J\u000f\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0013J\u000f\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u0013J\u0013\u0010\u001a\u001a\u00020\u0011*\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$RL\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t2\u0017\u0010&\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0014\u00100\u001a\u00020-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00107\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u00106R\u0011\u0010;\u001a\u0002088F¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006<"}, d2 = {"Landroidx/compose/ui/draw/a;", "Landroidx/compose/ui/Modifier$c;", "Lc2/c;", "Lw2/k1;", "Lc2/b;", "Lc2/d;", "cacheDrawScope", "Lkotlin/Function1;", "Lc2/i;", "Lkotlin/ExtensionFunctionType;", "block", "<init>", "(Lc2/d;Lkotlin/jvm/functions/Function1;)V", "Lg2/c;", "contentDrawScope", "O2", "(Lg2/c;)Lc2/i;", "", "w2", "()V", "x2", "y0", "m1", "B1", "F", "f1", "j", "(Lg2/c;)V", "a", "Lc2/d;", "", "b", "Z", "isCacheValid", "Landroidx/compose/ui/draw/f;", "c", "Landroidx/compose/ui/draw/f;", "cachedGraphicsContext", "value", "d", "Lkotlin/jvm/functions/Function1;", "M2", "()Lkotlin/jvm/functions/Function1;", "P2", "(Lkotlin/jvm/functions/Function1;)V", "Lu3/d;", "getDensity", "()Lu3/d;", "density", "Lu3/t;", "getLayoutDirection", "()Lu3/t;", "layoutDirection", "Le2/k;", "()J", "size", "Landroidx/compose/ui/graphics/v0;", "N2", "()Landroidx/compose/ui/graphics/v0;", "graphicsContext", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDrawModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawModifier.kt\nandroidx/compose/ui/draw/CacheDrawModifierNodeImpl\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,475:1\n106#2:476\n1#3:477\n78#4,5:478\n*S KotlinDebug\n*F\n+ 1 DrawModifier.kt\nandroidx/compose/ui/draw/CacheDrawModifierNodeImpl\n*L\n266#1:476\n322#1:478,5\n*E\n"})
final class a extends Modifier.c implements c2.c, k1, c2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final c2.d cacheDrawScope;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean isCacheValid;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private f cachedGraphicsContext;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Function1<? super c2.d, i> block;

    /* JADX INFO: renamed from: androidx.compose.ui.draw.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/graphics/v0;", "a", "()Landroidx/compose/ui/graphics/v0;"}, k = 3, mv = {2, 0, 0})
    static final class C0060a extends Lambda implements Function0<v0> {
        C0060a() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final v0 invoke() {
            return a.this.N2();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c2.d f4889b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(c2.d dVar) {
            super(0);
            this.f4889b = dVar;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m12invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m12invoke() {
            a.this.M2().invoke(this.f4889b);
        }
    }

    public a(c2.d dVar, Function1<? super c2.d, i> function1) {
        this.cacheDrawScope = dVar;
        this.block = function1;
        dVar.t(this);
        dVar.C(new C0060a());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final i O2(g2.c contentDrawScope) throws KotlinNothingValueException {
        if (!this.isCacheValid) {
            c2.d dVar = this.cacheDrawScope;
            dVar.x(null);
            dVar.u(contentDrawScope);
            l1.a(this, new b(dVar));
            if (dVar.getDrawResult() == null) {
                t2.a.c("DrawResult not defined, did you forget to call onDraw?");
                throw new KotlinNothingValueException();
            }
            this.isCacheValid = true;
        }
        i drawResult = this.cacheDrawScope.getDrawResult();
        Intrinsics.checkNotNull(drawResult);
        return drawResult;
    }

    @Override // c2.c
    public void B1() {
        f fVar = this.cachedGraphicsContext;
        if (fVar != null) {
            fVar.d();
        }
        this.isCacheValid = false;
        this.cacheDrawScope.x(null);
        u.a(this);
    }

    @Override // w2.j, w2.x1
    public void F() {
        B1();
    }

    public final Function1<c2.d, i> M2() {
        return this.block;
    }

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

    public final void P2(Function1<? super c2.d, i> function1) {
        this.block = function1;
        B1();
    }

    @Override // c2.b
    public long b() {
        return s.d(k.k(this, h1.a(128)).a());
    }

    @Override // w2.j
    public void f1() {
        B1();
    }

    @Override // c2.b
    public u3.d getDensity() {
        return k.l(this);
    }

    @Override // c2.b
    public t getLayoutDirection() {
        return k.o(this);
    }

    @Override // w2.t
    public void j(g2.c cVar) {
        O2(cVar).a().invoke(cVar);
    }

    @Override // w2.k1
    public void m1() {
        B1();
    }

    @Override // androidx.compose.ui.Modifier.c
    public void w2() {
        super.w2();
        f fVar = this.cachedGraphicsContext;
        if (fVar != null) {
            fVar.d();
        }
    }

    @Override // androidx.compose.ui.Modifier.c
    public void x2() {
        super.x2();
        B1();
    }

    @Override // w2.t
    public void y0() {
        B1();
    }
}
