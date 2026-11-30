package p004i1;

import a0.l;
import a0.o;
import a0.q3;
import a0.r;
import a0.w2;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.h1;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k1;
import androidx.compose.ui.graphics.s;
import androidx.compose.ui.graphics.x1;
import b1.SelectionColors;
import b1.q2;
import f0.k;
import f2.d;
import h2.g;
import j2.c;
import j2.f;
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
import m1.b0;
import m1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z2.h;
import z2.i;
import z2.m;
import zm0.j;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002BC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015JI\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0015R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0005\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0016\u0010\"\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001aR\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R$\u0010/\u001a\u0010\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R(\u00105\u001a\u0004\u0018\u00010\n2\b\u00100\u001a\u0004\u0018\u00010\n8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b1\u00102\"\u0004\b3\u00104R \u00108\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u0002060*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010.R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\t\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010C¨\u0006E"}, d2 = {"Li1/s7;", "Lz2/m;", "Lz2/h;", "", "enabled", "isError", "Lf0/k;", "interactionSource", "Li1/nf;", "colors", "Landroidx/compose/ui/graphics/x1;", "textFieldShape", "Lx3/h;", "focusedIndicatorWidth", "unfocusedIndicatorWidth", "<init>", "(ZZLf0/k;Li1/nf;Landroidx/compose/ui/graphics/x1;FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "l3", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j3", "()V", "m3", "(ZZLf0/k;Li1/nf;Landroidx/compose/ui/graphics/x1;FF)V", "v2", "c", "Z", "d", "e", "Lf0/k;", "f", "F", "g", "h", "focused", "Lkotlinx/coroutines/f2;", "i", "Lkotlinx/coroutines/f2;", "trackFocusStateJob", "j", "Li1/nf;", "_colors", "La0/b;", "Landroidx/compose/ui/graphics/i0;", "La0/r;", "k", "La0/b;", "colorAnimatable", "value", "l", "Landroidx/compose/ui/graphics/x1;", "k3", "(Landroidx/compose/ui/graphics/x1;)V", "_shape", "La0/o;", "m", "widthAnimatable", "Lf2/c;", "n", "Lf2/c;", "drawWithCacheModifierNode", "h3", "()Li1/nf;", "i3", "()Landroidx/compose/ui/graphics/x1;", "shape", "q2", "()Z", "shouldAutoInvalidate", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextField.kt\nandroidx/compose/material3/IndicatorLineNode\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1663:1\n61#2:1664\n57#2:1667\n61#2:1670\n70#3:1665\n60#3:1668\n70#3:1671\n22#4:1666\n22#4:1669\n22#4:1672\n*S KotlinDebug\n*F\n+ 1 TextField.kt\nandroidx/compose/material3/IndicatorLineNode\n*L\n1644#1:1664\n1645#1:1667\n1646#1:1670\n1644#1:1665\n1645#1:1668\n1646#1:1671\n1644#1:1666\n1645#1:1669\n1646#1:1672\n*E\n"})
public final class s7 extends m implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean enabled;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isError;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private k interactionSource;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private float focusedIndicatorWidth;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private float unfocusedIndicatorWidth;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean focused;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private f2 trackFocusStateJob;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private nf _colors;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private a0.b<i0, r> colorAnimatable;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private x1 _shape;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final a0.b<x3.h, o> widthAnimatable;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final f2.c drawWithCacheModifierNode;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.IndicatorLineNode$invalidateIndicator$1", f = "TextField.kt", i = {}, l = {1599}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f14997o;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return s7.this.new a(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14997o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a0.b bVar = s7.this.colorAnimatable;
                if (bVar != null) {
                    i0 i0VarM = i0.m(s7.this.h3().h(s7.this.enabled, s7.this.isError, s7.this.focused));
                    a0.k kVarA = s7.this.enabled ? s9.a((r9) i.a(s7.this, z7.f15925a.b()), b0.FastEffects) : l.h(0, 1, null);
                    this.f14997o = 1;
                    obj = a0.b.g(bVar, i0VarM, kVarA, null, null, this, 12, null);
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

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f14999o;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return s7.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14999o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a0.b bVar = s7.this.widthAnimatable;
                x3.h hVarE = x3.h.e((s7.this.focused && s7.this.enabled) ? s7.this.focusedIndicatorWidth : s7.this.unfocusedIndicatorWidth);
                a0.k kVarA = s7.this.enabled ? s9.a((r9) i.a(s7.this, z7.f15925a.b()), b0.FastSpatial) : l.h(0, 1, null);
                this.f14999o = 1;
                if (a0.b.g(bVar, hVarE, kVarA, null, null, this, 12, null) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f15001o;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return s7.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f15001o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                s7 s7Var = s7.this;
                this.f15001o = 1;
                if (s7Var.l3(this) == coroutine_suspended) {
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
        final /* synthetic */ List<f0.d> f15003a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s7 f15004b;

        d(List<f0.d> list, s7 s7Var) {
            this.f15003a = list;
            this.f15004b = s7Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(f0.j jVar, Continuation<? super Unit> continuation) {
            if (jVar instanceof f0.d) {
                this.f15003a.add(jVar);
            } else if (jVar instanceof f0.e) {
                this.f15003a.remove(((f0.e) jVar).getFocus());
            }
            boolean z5 = !this.f15003a.isEmpty();
            if (z5 != this.f15004b.focused) {
                this.f15004b.focused = z5;
                this.f15004b.j3();
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.IndicatorLineNode$update$1", f = "TextField.kt", i = {}, l = {1537}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f15005o;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return s7.this.new e(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f15005o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                s7 s7Var = s7.this;
                this.f15005o = 1;
                if (s7Var.l3(this) == coroutine_suspended) {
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

    public /* synthetic */ s7(boolean z5, boolean z6, k kVar, nf nfVar, x1 x1Var, float f6, float f7, DefaultConstructorMarker defaultConstructorMarker) {
        this(z5, z6, kVar, nfVar, x1Var, f6, f7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final f2.i f3(final s7 s7Var, f2.d dVar) throws NoWhenBranchMatchedException {
        float fT1 = dVar.T1(s7Var.widthAnimatable.n().getValue());
        k1 k1VarA = s.a();
        h1.a(k1VarA, s7Var.i3().a(dVar.b(), dVar.getLayoutDirection(), dVar));
        k1 k1VarA2 = s.a();
        k1.e(k1VarA2, new g(0.0f, Float.intBitsToFloat((int) (dVar.b() & 4294967295L)) - fT1, Float.intBitsToFloat((int) (dVar.b() >> 32)), Float.intBitsToFloat((int) (dVar.b() & 4294967295L))), null, 2, null);
        final k1 k1VarI = k1VarA2.i(k1VarA);
        return dVar.q(new Function1() { // from class: i1.r7
            public final Object invoke(Object obj) {
                return s7.g3(k1VarI, s7Var, (c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g3(k1 k1Var, s7 s7Var, j2.c cVar) {
        cVar.O0();
        a0.b<i0, r> bVar = s7Var.colorAnimatable;
        Intrinsics.checkNotNull(bVar);
        f.a1(cVar, k1Var, new SolidColor(bVar.n().getValue(), null), 0.0f, null, null, 0, 60, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final nf h3() {
        nf nfVar = this._colors;
        return nfVar == null ? qf.f14654a.m((ColorScheme) i.a(this, h2.m()), (SelectionColors) i.a(this, q2.c())) : nfVar;
    }

    private final x1 i3() {
        x1 x1Var = this._shape;
        return x1Var == null ? vc.g((Shapes) i.a(this, vc.h()), w.f18858a.d()) : x1Var;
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

    public final void m3(boolean enabled, boolean isError, @NotNull k interactionSource, @Nullable nf colors, @Nullable x1 textFieldShape, float focusedIndicatorWidth, float unfocusedIndicatorWidth) {
        boolean z5;
        boolean z6 = true;
        if (this.enabled != enabled) {
            this.enabled = enabled;
            z5 = true;
        } else {
            z5 = false;
        }
        if (this.isError != isError) {
            this.isError = isError;
            z5 = true;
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
            z5 = true;
        }
        if (!Intrinsics.areEqual(this._shape, textFieldShape)) {
            k3(textFieldShape);
            z5 = true;
        }
        if (!x3.h.j(this.focusedIndicatorWidth, focusedIndicatorWidth)) {
            this.focusedIndicatorWidth = focusedIndicatorWidth;
            z5 = true;
        }
        if (x3.h.j(this.unfocusedIndicatorWidth, unfocusedIndicatorWidth)) {
            z6 = z5;
        } else {
            this.unfocusedIndicatorWidth = unfocusedIndicatorWidth;
        }
        if (z6) {
            j3();
        }
    }

    @Override // androidx.compose.ui.e.c
    /* JADX INFO: renamed from: q2 */
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // androidx.compose.ui.e.c
    public void v2() {
        this.trackFocusStateJob = kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (r0) null, new c(null), 3, (Object) null);
        if (this.colorAnimatable == null) {
            long jH = h3().h(this.enabled, this.isError, this.focused);
            this.colorAnimatable = new a0.b<>(i0.m(jH), (w2) p010z.Function1.a(i0.INSTANCE).invoke(i0.v(jH)), null, null, 12, null);
        }
    }

    private s7(boolean z5, boolean z6, k kVar, nf nfVar, x1 x1Var, float f6, float f7) {
        this.enabled = z5;
        this.isError = z6;
        this.interactionSource = kVar;
        this.focusedIndicatorWidth = f6;
        this.unfocusedIndicatorWidth = f7;
        this._colors = nfVar;
        this._shape = x1Var;
        this.widthAnimatable = new a0.b<>(x3.h.e((this.focused && this.enabled) ? this.focusedIndicatorWidth : this.unfocusedIndicatorWidth), q3.Q(x3.h.INSTANCE), null, null, 12, null);
        this.drawWithCacheModifierNode = (f2.c) M2(androidx.compose.ui.draw.b.a(new Function1() { // from class: i1.q7
            public final Object invoke(Object obj) {
                return s7.f3(this.f14611a, (d) obj);
            }
        }));
    }
}
