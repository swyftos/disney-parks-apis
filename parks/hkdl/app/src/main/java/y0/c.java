package y0;

import androidx.compose.ui.platform.n2;
import g3.TextLayoutResult;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import l3.ImeOptions;
import l3.TextFieldValue;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00062\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJM\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0018\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J!\u0010\u0019\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJK\u0010(\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001bH\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010\u0003R\u0018\u0010-\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010.R\u001e\u00102\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00101R\u001c\u00105\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00066"}, d2 = {"Ly0/c;", "Ly0/h1;", "<init>", "()V", "Lkotlin/Function1;", "Ly0/m1;", "", "initializeRequest", "r", "(Lkotlin/jvm/functions/Function1;)V", "Ll3/t0;", "value", "Ll3/u;", "imeOptions", "", "Ll3/j;", "onEditCommand", "Ll3/t;", "onImeActionPerformed", "b", "(Ll3/t0;Ll3/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "e", "a", "oldValue", "newValue", "h", "(Ll3/t0;Ll3/t0;)V", "Le2/g;", "rect", "d", "(Le2/g;)V", "textFieldValue", "Ll3/i0;", "offsetMapping", "Lg3/u2;", "textLayoutResult", "Landroidx/compose/ui/graphics/e1;", "textFieldToRootTransform", "innerTextFieldBounds", "decorationBoxBounds", "c", "(Ll3/t0;Ll3/i0;Lg3/u2;Lkotlin/jvm/functions/Function1;Le2/g;Le2/g;)V", "k", "Lkotlinx/coroutines/f2;", "Lkotlinx/coroutines/f2;", "job", "Ly0/m1;", "currentRequest", "Lln0/c0;", "Lln0/c0;", "backingStylusHandwritingTrigger", "q", "()Lln0/c0;", "stylusHandwritingTrigger", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLegacyPlatformTextInputServiceAdapter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegacyPlatformTextInputServiceAdapter.android.kt\nandroidx/compose/foundation/text/input/internal/AndroidLegacyPlatformTextInputServiceAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,434:1\n1#2:435\n*E\n"})
public final class c extends h1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private f2 job;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private m1 currentRequest;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ln0.c0<Unit> backingStylusHandwritingTrigger;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "<anonymous>", "(Landroidx/compose/ui/platform/n2;)Ljava/lang/Void;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2", f = "LegacyPlatformTextInputServiceAdapter.android.kt", i = {}, l = {125}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<n2, Continuation<?>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f23598j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f23599k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function1<m1, Unit> f23600l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ c f23601m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ h1.a f23602n;

        /* JADX INFO: renamed from: y0.c$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/Void;"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1", f = "LegacyPlatformTextInputServiceAdapter.android.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {})
        static final class C0307a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<?>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f23603j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private /* synthetic */ Object f23604k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ n2 f23605l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ Function1<m1, Unit> f23606m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ c f23607n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            final /* synthetic */ h1.a f23608o;

            /* JADX INFO: renamed from: y0.c$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1", f = "LegacyPlatformTextInputServiceAdapter.android.kt", i = {}, l = {140, 141}, m = "invokeSuspend", n = {}, s = {})
            static final class C0308a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                int f23609j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                final /* synthetic */ c f23610k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                final /* synthetic */ b1 f23611l;

                /* JADX INFO: renamed from: y0.c$a$a$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                static final class C0309a<T> implements ln0.j {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ b1 f23612a;

                    C0309a(b1 b1Var) {
                        this.f23612a = b1Var;
                    }

                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                        this.f23612a.startStylusHandwriting();
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0308a(c cVar, b1 b1Var, Continuation<? super C0308a> continuation) {
                    super(2, continuation);
                    this.f23610k = cVar;
                    this.f23611l = b1Var;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit d(long j6) {
                    return Unit.INSTANCE;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0308a(this.f23610k, this.f23611l, continuation);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
                /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
                
                    if (r5.collect(r1, r4) == r0) goto L17;
                 */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f23609j;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function1 function1 = new Function1() { // from class: y0.b
                            public final Object invoke(Object obj2) {
                                return c.a.C0307a.C0308a.d(((Long) obj2).longValue());
                            }
                        };
                        this.f23609j = 1;
                        if (p008k1.g1.b(function1, this) != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    }
                    if (i6 == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i6 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new KotlinNothingValueException();
                    ln0.c0 c0VarQ = this.f23610k.q();
                    if (c0VarQ == null) {
                        return Unit.INSTANCE;
                    }
                    C0309a c0309a = new C0309a(this.f23611l);
                    this.f23609j = 2;
                }

                public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: y0.c$a$a$b */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            /* synthetic */ class b extends FunctionReferenceImpl implements Function1<androidx.compose.ui.graphics.e1, Unit> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ h1.a f23613a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(h1.a aVar) {
                    super(1, Intrinsics.Kotlin.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
                    this.f23613a = aVar;
                }

                public final void a(float[] fArr) {
                    c.t(this.f23613a, fArr);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a(((androidx.compose.ui.graphics.e1) obj).getValues());
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0307a(n2 n2Var, Function1<? super m1, Unit> function1, c cVar, h1.a aVar, Continuation<? super C0307a> continuation) {
                super(2, continuation);
                this.f23605l = n2Var;
                this.f23606m = function1;
                this.f23607n = cVar;
                this.f23608o = aVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0307a c0307a = new C0307a(this.f23605l, this.f23606m, this.f23607n, this.f23608o, continuation);
                c0307a.f23604k = obj;
                return c0307a;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f23603j;
                try {
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.f23604k;
                        b1 b1Var = (b1) i1.c().invoke(this.f23605l.getView());
                        m1 m1Var = new m1(this.f23605l.getView(), new b(this.f23608o), b1Var);
                        if (w0.b.a()) {
                            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C0308a(this.f23607n, b1Var, null), 3, (Object) null);
                        }
                        Function1<m1, Unit> function1 = this.f23606m;
                        if (function1 != null) {
                            function1.invoke(m1Var);
                        }
                        this.f23607n.currentRequest = m1Var;
                        n2 n2Var = this.f23605l;
                        this.f23603j = 1;
                        if (n2Var.a(m1Var, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i6 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new KotlinNothingValueException();
                } catch (Throwable th) {
                    this.f23607n.currentRequest = null;
                    throw th;
                }
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<?> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super m1, Unit> function1, c cVar, h1.a aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f23600l = function1;
            this.f23601m = cVar;
            this.f23602n = aVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n2 n2Var, Continuation<?> continuation) {
            return create(n2Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f23600l, this.f23601m, this.f23602n, continuation);
            aVar.f23599k = obj;
            return aVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f23598j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                C0307a c0307a = new C0307a((n2) this.f23599k, this.f23600l, this.f23601m, this.f23602n, null);
                this.f23598j = 1;
                if (kotlinx.coroutines.q0.g(c0307a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ln0.c0<Unit> q() {
        ln0.c0<Unit> c0Var = this.backingStylusHandwritingTrigger;
        if (c0Var != null) {
            return c0Var;
        }
        if (!w0.b.a()) {
            return null;
        }
        ln0.c0<Unit> c0VarB = ln0.j0.b(1, 0, kn0.a.DROP_LATEST, 2, (Object) null);
        this.backingStylusHandwritingTrigger = c0VarB;
        return c0VarB;
    }

    private final void r(Function1<? super m1, Unit> initializeRequest) {
        h1.a textInputModifierNode = getTextInputModifierNode();
        if (textInputModifierNode == null) {
            return;
        }
        this.job = textInputModifierNode.G1(new a(initializeRequest, this, textInputModifierNode, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(TextFieldValue textFieldValue, c cVar, ImeOptions imeOptions, Function1 function1, Function1 function2, m1 m1Var) {
        m1Var.q(textFieldValue, cVar.getTextInputModifierNode(), imeOptions, function1, function2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(h1.a aVar, float[] fArr) {
        u2.r rVarB0 = aVar.b0();
        if (rVarB0 != null) {
            if (!rVarB0.t()) {
                rVarB0 = null;
            }
            if (rVarB0 == null) {
                return;
            }
            rVarB0.j0(fArr);
        }
    }

    @Override // l3.m0
    public void a() {
        f2 f2Var = this.job;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.job = null;
        ln0.c0<Unit> c0VarQ = q();
        if (c0VarQ != null) {
            c0VarQ.g();
        }
    }

    @Override // l3.m0
    public void b(final TextFieldValue value, final ImeOptions imeOptions, final Function1<? super List<? extends l3.j>, Unit> onEditCommand, final Function1<? super l3.t, Unit> onImeActionPerformed) {
        r(new Function1() { // from class: y0.a
            public final Object invoke(Object obj) {
                return c.s(value, this, imeOptions, onEditCommand, onImeActionPerformed, (m1) obj);
            }
        });
    }

    @Override // l3.m0
    public void c(TextFieldValue textFieldValue, l3.i0 offsetMapping, TextLayoutResult textLayoutResult, Function1<? super androidx.compose.ui.graphics.e1, Unit> textFieldToRootTransform, e2.g innerTextFieldBounds, e2.g decorationBoxBounds) {
        m1 m1Var = this.currentRequest;
        if (m1Var != null) {
            m1Var.s(textFieldValue, offsetMapping, textLayoutResult, innerTextFieldBounds, decorationBoxBounds);
        }
    }

    @Override // l3.m0
    public void d(e2.g rect) {
        m1 m1Var = this.currentRequest;
        if (m1Var != null) {
            m1Var.m(rect);
        }
    }

    @Override // l3.m0
    public void e() {
        r(null);
    }

    @Override // l3.m0
    public void h(TextFieldValue oldValue, TextFieldValue newValue) {
        m1 m1Var = this.currentRequest;
        if (m1Var != null) {
            m1Var.r(oldValue, newValue);
        }
    }

    @Override // y0.h1
    public void k() {
        ln0.c0<Unit> c0VarQ = q();
        if (c0VarQ != null) {
            c0VarQ.h(Unit.INSTANCE);
        }
    }
}
