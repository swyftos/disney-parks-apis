package p005g1;

import a1.SelectionColors;
import a1.q2;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.h1;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k1;
import androidx.compose.ui.graphics.s;
import androidx.compose.ui.graphics.x1;
import c2.d;
import e0.k;
import e2.g;
import g2.c;
import g2.f;
import j1.a0;
import j1.w;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.j;
import w2.h;
import w2.i;
import w2.m;
import z.l;
import z.o;
import z.p3;
import z.r;
import z.v2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002BC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015JI\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0015R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0005\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0016\u0010\"\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001aR\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R$\u0010/\u001a\u0010\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R(\u00105\u001a\u0004\u0018\u00010\n2\b\u00100\u001a\u0004\u0018\u00010\n8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b1\u00102\"\u0004\b3\u00104R \u00108\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u0002060*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010.R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\t\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lg1/n7;", "Lw2/m;", "Lw2/h;", "", "enabled", "isError", "Le0/k;", "interactionSource", "Lg1/he;", "colors", "Landroidx/compose/ui/graphics/x1;", "textFieldShape", "Lu3/h;", "focusedIndicatorWidth", "unfocusedIndicatorWidth", "<init>", "(ZZLe0/k;Lg1/he;Landroidx/compose/ui/graphics/x1;FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "l3", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j3", "()V", "m3", "(ZZLe0/k;Lg1/he;Landroidx/compose/ui/graphics/x1;FF)V", "v2", "c", "Z", "d", "e", "Le0/k;", "f", "F", "g", "h", "focused", "Lkotlinx/coroutines/f2;", "i", "Lkotlinx/coroutines/f2;", "trackFocusStateJob", "j", "Lg1/he;", "_colors", "Lz/b;", "Landroidx/compose/ui/graphics/i0;", "Lz/r;", "k", "Lz/b;", "colorAnimatable", "value", "l", "Landroidx/compose/ui/graphics/x1;", "k3", "(Landroidx/compose/ui/graphics/x1;)V", "_shape", "Lz/o;", "m", "widthAnimatable", "Lc2/c;", "n", "Lc2/c;", "drawWithCacheModifierNode", "h3", "()Lg1/he;", "i3", "()Landroidx/compose/ui/graphics/x1;", "shape", "q2", "()Z", "shouldAutoInvalidate", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextField.kt\nandroidx/compose/material3/IndicatorLineNode\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1663:1\n61#2:1664\n57#2:1667\n61#2:1670\n70#3:1665\n60#3:1668\n70#3:1671\n22#4:1666\n22#4:1669\n22#4:1672\n*S KotlinDebug\n*F\n+ 1 TextField.kt\nandroidx/compose/material3/IndicatorLineNode\n*L\n1644#1:1664\n1645#1:1667\n1646#1:1670\n1644#1:1665\n1645#1:1668\n1646#1:1671\n1644#1:1666\n1645#1:1669\n1646#1:1672\n*E\n"})
public final class n7 extends m implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean enabled;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isError;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private k interactionSource;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private float focusedIndicatorWidth;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private float unfocusedIndicatorWidth;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean focused;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private f2 trackFocusStateJob;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private he _colors;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private z.b<i0, r> colorAnimatable;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private x1 _shape;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final z.b<u3.h, o> widthAnimatable;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final c2.c drawWithCacheModifierNode;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.IndicatorLineNode$invalidateIndicator$1", f = "TextField.kt", i = {}, l = {1599}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f14256j;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n7.this.new a(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14256j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                z.b bVar = n7.this.colorAnimatable;
                if (bVar != null) {
                    i0 i0VarL = i0.l(n7.this.h3().h(n7.this.enabled, n7.this.isError, n7.this.focused));
                    z.k kVarA = n7.this.enabled ? n9.a((m9) i.a(n7.this, u7.f14993a.b()), a0.FastEffects) : l.h(0, 1, null);
                    this.f14256j = 1;
                    obj = z.b.f(bVar, i0VarL, kVarA, null, null, this, 12, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.IndicatorLineNode$invalidateIndicator$2", f = "TextField.kt", i = {}, l = {1611}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f14258j;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n7.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14258j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                z.b bVar = n7.this.widthAnimatable;
                u3.h hVarE = u3.h.e((n7.this.focused && n7.this.enabled) ? n7.this.focusedIndicatorWidth : n7.this.unfocusedIndicatorWidth);
                z.k kVarA = n7.this.enabled ? n9.a((m9) i.a(n7.this, u7.f14993a.b()), a0.FastSpatial) : l.h(0, 1, null);
                this.f14258j = 1;
                if (z.b.f(bVar, hVarE, kVarA, null, null, this, 12, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.IndicatorLineNode$onAttach$1", f = "TextField.kt", i = {}, l = {1569}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f14260j;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n7.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14260j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                n7 n7Var = n7.this;
                this.f14260j = 1;
                if (n7Var.l3(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d<T> implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List<e0.d> f14262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n7 f14263b;

        d(List<e0.d> list, n7 n7Var) {
            this.f14262a = list;
            this.f14263b = n7Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(e0.j jVar, Continuation<? super Unit> continuation) {
            if (jVar instanceof e0.d) {
                this.f14262a.add(jVar);
            } else if (jVar instanceof e0.e) {
                this.f14262a.remove(((e0.e) jVar).getFocus());
            }
            boolean z6 = !this.f14262a.isEmpty();
            if (z6 != this.f14263b.focused) {
                this.f14263b.focused = z6;
                this.f14263b.j3();
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.IndicatorLineNode$update$1", f = "TextField.kt", i = {}, l = {1537}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f14264j;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n7.this.new e(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14264j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                n7 n7Var = n7.this;
                this.f14264j = 1;
                if (n7Var.l3(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ n7(boolean z6, boolean z7, k kVar, he heVar, x1 x1Var, float f6, float f7, DefaultConstructorMarker defaultConstructorMarker) {
        this(z6, z7, kVar, heVar, x1Var, f6, f7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final c2.i f3(final n7 n7Var, c2.d dVar) throws NoWhenBranchMatchedException {
        float fV1 = dVar.V1(n7Var.widthAnimatable.m().getValue());
        k1 k1VarA = s.a();
        h1.a(k1VarA, n7Var.i3().a(dVar.b(), dVar.getLayoutDirection(), dVar));
        k1 k1VarA2 = s.a();
        k1.r(k1VarA2, new g(0.0f, Float.intBitsToFloat((int) (dVar.b() & 4294967295L)) - fV1, Float.intBitsToFloat((int) (dVar.b() >> 32)), Float.intBitsToFloat((int) (dVar.b() & 4294967295L))), null, 2, null);
        final k1 k1VarI = k1VarA2.i(k1VarA);
        return dVar.q(new Function1() { // from class: g1.m7
            public final Object invoke(Object obj) {
                return n7.g3(k1VarI, n7Var, (c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g3(k1 k1Var, n7 n7Var, g2.c cVar) {
        cVar.M0();
        z.b<i0, r> bVar = n7Var.colorAnimatable;
        Intrinsics.checkNotNull(bVar);
        f.b1(cVar, k1Var, new SolidColor(bVar.m().getValue(), null), 0.0f, null, null, 0, 60, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final he h3() {
        he heVar = this._colors;
        return heVar == null ? ke.f13800a.m((ColorScheme) i.a(this, d2.m()), (SelectionColors) i.a(this, q2.c())) : heVar;
    }

    private final x1 i3() {
        x1 x1Var = this._shape;
        return x1Var == null ? bc.g((Shapes) i.a(this, bc.h()), w.f18247a.d()) : x1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j3() {
        kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (r0) null, new a(null), 3, (Object) null);
        kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (r0) null, new b(null), 3, (Object) null);
    }

    private final void k3(x1 x1Var) {
        if (Intrinsics.areEqual(this._shape, x1Var)) {
            return;
        }
        this._shape = x1Var;
        this.drawWithCacheModifierNode.B1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object l3(Continuation<? super Unit> continuation) {
        this.focused = false;
        Object objCollect = this.interactionSource.c().collect(new d(new ArrayList(), this), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final void m3(boolean enabled, boolean isError, k interactionSource, he colors, x1 textFieldShape, float focusedIndicatorWidth, float unfocusedIndicatorWidth) {
        boolean z6;
        boolean z7 = true;
        if (this.enabled != enabled) {
            this.enabled = enabled;
            z6 = true;
        } else {
            z6 = false;
        }
        if (this.isError != isError) {
            this.isError = isError;
            z6 = true;
        }
        if (this.interactionSource != interactionSource) {
            this.interactionSource = interactionSource;
            f2 f2Var = this.trackFocusStateJob;
            if (f2Var != null) {
                f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
            }
            this.trackFocusStateJob = kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (r0) null, new e(null), 3, (Object) null);
        }
        if (!Intrinsics.areEqual(this._colors, colors)) {
            this._colors = colors;
            z6 = true;
        }
        if (!Intrinsics.areEqual(this._shape, textFieldShape)) {
            k3(textFieldShape);
            z6 = true;
        }
        if (!u3.h.l(this.focusedIndicatorWidth, focusedIndicatorWidth)) {
            this.focusedIndicatorWidth = focusedIndicatorWidth;
            z6 = true;
        }
        if (u3.h.l(this.unfocusedIndicatorWidth, unfocusedIndicatorWidth)) {
            z7 = z6;
        } else {
            this.unfocusedIndicatorWidth = unfocusedIndicatorWidth;
        }
        if (z7) {
            j3();
        }
    }

    @Override // androidx.compose.ui.Modifier.c
    /* JADX INFO: renamed from: q2 */
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // androidx.compose.ui.Modifier.c
    public void v2() {
        this.trackFocusStateJob = kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (r0) null, new c(null), 3, (Object) null);
        if (this.colorAnimatable == null) {
            long jH = h3().h(this.enabled, this.isError, this.focused);
            this.colorAnimatable = new z.b<>(i0.l(jH), (v2) p010y.Function1.a(i0.INSTANCE).invoke(i0.u(jH)), null, null, 12, null);
        }
    }

    private n7(boolean z6, boolean z7, k kVar, he heVar, x1 x1Var, float f6, float f7) {
        this.enabled = z6;
        this.isError = z7;
        this.interactionSource = kVar;
        this.focusedIndicatorWidth = f6;
        this.unfocusedIndicatorWidth = f7;
        this._colors = heVar;
        this._shape = x1Var;
        this.widthAnimatable = new z.b<>(u3.h.e((this.focused && this.enabled) ? this.focusedIndicatorWidth : this.unfocusedIndicatorWidth), p3.Q(u3.h.INSTANCE), null, null, 12, null);
        this.drawWithCacheModifierNode = (c2.c) M2(androidx.compose.ui.draw.b.a(new Function1() { // from class: g1.l7
            public final Object invoke(Object obj) {
                return n7.f3(this.f13875a, (d) obj);
            }
        }));
    }
}
