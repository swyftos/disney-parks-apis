package androidx.compose.material3;

import a0.h0;
import androidx.compose.ui.layout.v;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import m1.u0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.c0;
import z2.e0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0017\u001a\u00020\u0014*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u000eR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010 R$\u00101\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020.\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R$\u00103\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020.\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00100R\u0016\u00106\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00108\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00105R\u0014\u0010:\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\"¨\u0006;"}, d2 = {"Landroidx/compose/material3/p;", "Landroidx/compose/ui/e$c;", "Lz2/e0;", "Lf0/k;", "interactionSource", "", "checked", "La0/h0;", "", "animationSpec", "<init>", "(Lf0/k;ZLa0/h0;)V", "", "v2", "()V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "Y2", "a", "Lf0/k;", "T2", "()Lf0/k;", "X2", "(Lf0/k;)V", "b", "Z", "S2", "()Z", "W2", "(Z)V", "c", "La0/h0;", "R2", "()La0/h0;", "V2", "(La0/h0;)V", "d", "isPressed", "La0/b;", "La0/o;", "e", "La0/b;", "offsetAnim", "f", "sizeAnim", "g", "F", "initialOffset", "h", "initialSize", "q2", "shouldAutoInvalidate", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSwitch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Switch.kt\nandroidx/compose/material3/ThumbNode\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,631:1\n52#2,7:632\n52#2:639\n*S KotlinDebug\n*F\n+ 1 Switch.kt\nandroidx/compose/material3/ThumbNode\n*L\n258#1:632,7\n260#1:639\n*E\n"})
final class p extends androidx.compose.ui.e.c implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private f0.k interactionSource;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean checked;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private h0<Float> animationSpec;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isPressed;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private a0.b<Float, a0.o> offsetAnim;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private a0.b<Float, a0.o> sizeAnim;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private float initialOffset = Float.NaN;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private float initialSize = Float.NaN;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ThumbNode$measure$1", f = "Switch.kt", i = {}, l = {272}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f4785o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ float f4787q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(float f6, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f4787q = f6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return p.this.new a(this.f4787q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4785o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a0.b bVar = p.this.sizeAnim;
                if (bVar != null) {
                    Float fBoxFloat = Boxing.boxFloat(this.f4787q);
                    h0<Float> h0VarR2 = p.this.isPressed ? n.f4773f : p.this.R2();
                    this.f4785o = 1;
                    obj = a0.b.g(bVar, fBoxFloat, h0VarR2, null, null, this, 12, null);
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
    @DebugMetadata(c = "androidx.compose.material3.ThumbNode$measure$2", f = "Switch.kt", i = {}, l = {278}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f4788o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ float f4790q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(float f6, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f4790q = f6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return p.this.new b(this.f4790q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4788o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a0.b bVar = p.this.offsetAnim;
                if (bVar != null) {
                    Float fBoxFloat = Boxing.boxFloat(this.f4790q);
                    h0<Float> h0VarR2 = p.this.isPressed ? n.f4773f : p.this.R2();
                    this.f4788o = 1;
                    obj = a0.b.g(bVar, fBoxFloat, h0VarR2, null, null, this, 12, null);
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
    @DebugMetadata(c = "androidx.compose.material3.ThumbNode$onAttach$1", f = "Switch.kt", i = {}, l = {227}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f4791o;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a<T> implements zm0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Ref.IntRef f4793a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p f4794b;

            a(Ref.IntRef intRef, p pVar) {
                this.f4793a = intRef;
                this.f4794b = pVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(f0.j jVar, Continuation<? super Unit> continuation) {
                if (jVar instanceof f0.o.b) {
                    this.f4793a.element++;
                } else if (jVar instanceof f0.o.c) {
                    this.f4793a.element--;
                } else if (jVar instanceof f0.o.a) {
                    this.f4793a.element--;
                }
                boolean z5 = this.f4793a.element > 0;
                if (this.f4794b.isPressed != z5) {
                    this.f4794b.isPressed = z5;
                    z2.h0.b(this.f4794b);
                }
                return Unit.INSTANCE;
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return p.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4791o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.IntRef intRef = new Ref.IntRef();
                zm0.i<f0.j> iVarC = p.this.getInteractionSource().c();
                a aVar = new a(intRef, p.this);
                this.f4791o = 1;
                if (iVarC.collect(aVar, this) == coroutine_suspended) {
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

    public p(@NotNull f0.k kVar, boolean z5, @NotNull h0<Float> h0Var) {
        this.interactionSource = kVar;
        this.checked = z5;
        this.animationSpec = h0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U2(v vVar, p pVar, float f6, v.a aVar) {
        a0.b<Float, a0.o> bVar = pVar.offsetAnim;
        v.a.Q(aVar, vVar, bVar != null ? (int) bVar.n().floatValue() : (int) f6, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    @NotNull
    public final h0<Float> R2() {
        return this.animationSpec;
    }

    /* JADX INFO: renamed from: S2, reason: from getter */
    public final boolean getChecked() {
        return this.checked;
    }

    @NotNull
    /* JADX INFO: renamed from: T2, reason: from getter */
    public final f0.k getInteractionSource() {
        return this.interactionSource;
    }

    public final void V2(@NotNull h0<Float> h0Var) {
        this.animationSpec = h0Var;
    }

    public final void W2(boolean z5) {
        this.checked = z5;
    }

    public final void X2(@NotNull f0.k kVar) {
        this.interactionSource = kVar;
    }

    public final void Y2() {
        if (this.sizeAnim == null && !Float.isNaN(this.initialSize)) {
            this.sizeAnim = a0.c.b(this.initialSize, 0.0f, 2, null);
        }
        if (this.offsetAnim != null || Float.isNaN(this.initialOffset)) {
            return;
        }
        this.offsetAnim = a0.c.b(this.initialOffset, 0.0f, 2, null);
    }

    @Override // z2.e0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public x2.e0 mo0measure3p2s80s(@NotNull androidx.compose.ui.layout.m mVar, @NotNull c0 c0Var, long j6) {
        float fK;
        boolean z5 = (c0Var.X(x3.b.l(j6)) == 0 || c0Var.t0(x3.b.k(j6)) == 0) ? false : true;
        if (this.isPressed) {
            fK = u0.f18796a.n();
        } else {
            fK = (z5 || this.checked) ? n.k() : n.l();
        }
        float fT1 = mVar.T1(fK);
        a0.b<Float, a0.o> bVar = this.sizeAnim;
        int iFloatValue = (int) (bVar != null ? bVar.n().floatValue() : fT1);
        final v vVarU0 = c0Var.u0(x3.b.INSTANCE.c(iFloatValue, iFloatValue));
        final float fT2 = mVar.T1(x3.h.h(x3.h.h(n.f4771d - mVar.w0(fT1)) / 2.0f));
        float fT3 = mVar.T1(x3.h.h(x3.h.h(n.f4770c - n.k()) - n.f4772e));
        boolean z6 = this.isPressed;
        if (z6 && this.checked) {
            fT2 = fT3 - mVar.T1(u0.f18796a.u());
        } else if (z6 && !this.checked) {
            fT2 = mVar.T1(u0.f18796a.u());
        } else if (this.checked) {
            fT2 = fT3;
        }
        a0.b<Float, a0.o> bVar2 = this.sizeAnim;
        if (!Intrinsics.areEqual(bVar2 != null ? bVar2.l() : null, fT1)) {
            kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (r0) null, new a(fT1, null), 3, (Object) null);
        }
        a0.b<Float, a0.o> bVar3 = this.offsetAnim;
        if (!Intrinsics.areEqual(bVar3 != null ? bVar3.l() : null, fT2)) {
            kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (r0) null, new b(fT2, null), 3, (Object) null);
        }
        if (Float.isNaN(this.initialSize) && Float.isNaN(this.initialOffset)) {
            this.initialSize = fT1;
            this.initialOffset = fT2;
        }
        return androidx.compose.ui.layout.m.s1(mVar, iFloatValue, iFloatValue, null, new Function1() { // from class: androidx.compose.material3.o
            public final Object invoke(Object obj) {
                return p.U2(vVarU0, this, fT2, (v.a) obj);
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.e.c
    /* JADX INFO: renamed from: q2 */
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // androidx.compose.ui.e.c
    public void v2() {
        kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (r0) null, new c(null), 3, (Object) null);
    }
}
