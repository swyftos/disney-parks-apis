package z0;

import androidx.compose.ui.platform.p2;
import j3.TextLayoutResult;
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
import o3.ImeOptions;
import o3.TextFieldValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00062\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJM\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0018\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J!\u0010\u0019\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJK\u0010(\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001bH\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010\u0003R\u0018\u0010-\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010.R\u001e\u00102\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u00101R\u001c\u00105\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00066"}, d2 = {"Lz0/c;", "Lz0/h1;", "<init>", "()V", "Lkotlin/Function1;", "Lz0/m1;", "", "initializeRequest", "r", "(Lkotlin/jvm/functions/Function1;)V", "Lo3/t0;", "value", "Lo3/u;", "imeOptions", "", "Lo3/j;", "onEditCommand", "Lo3/t;", "onImeActionPerformed", "e", "(Lo3/t0;Lo3/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "d", "a", "oldValue", "newValue", "c", "(Lo3/t0;Lo3/t0;)V", "Lh2/g;", "rect", "g", "(Lh2/g;)V", "textFieldValue", "Lo3/i0;", "offsetMapping", "Lj3/b3;", "textLayoutResult", "Landroidx/compose/ui/graphics/e1;", "textFieldToRootTransform", "innerTextFieldBounds", "decorationBoxBounds", "b", "(Lo3/t0;Lo3/i0;Lj3/b3;Lkotlin/jvm/functions/Function1;Lh2/g;Lh2/g;)V", "k", "Lkotlinx/coroutines/f2;", "Lkotlinx/coroutines/f2;", "job", "Lz0/m1;", "currentRequest", "Lpo0/c0;", "Lpo0/c0;", "backingStylusHandwritingTrigger", "q", "()Lpo0/c0;", "stylusHandwritingTrigger", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLegacyPlatformTextInputServiceAdapter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegacyPlatformTextInputServiceAdapter.android.kt\nandroidx/compose/foundation/text/input/internal/AndroidLegacyPlatformTextInputServiceAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,434:1\n1#2:435\n*E\n"})
public final class c extends h1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private f2 job;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private m1 currentRequest;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private po0.c0<Unit> backingStylusHandwritingTrigger;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/p2;", "", "<anonymous>", "(Landroidx/compose/ui/platform/p2;)Ljava/lang/Void;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2", f = "LegacyPlatformTextInputServiceAdapter.android.kt", i = {}, l = {125}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p2, Continuation<?>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f22394o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f22395p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function1<m1, Unit> f22396q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ c f22397r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ h1.a f22398s;

        /* JADX INFO: renamed from: z0.c$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/Void;"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1", f = "LegacyPlatformTextInputServiceAdapter.android.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {})
        static final class C0287a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<?>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f22399o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private /* synthetic */ Object f22400p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ p2 f22401q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ Function1<m1, Unit> f22402r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ c f22403s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ h1.a f22404t;

            /* JADX INFO: renamed from: z0.c$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1", f = "LegacyPlatformTextInputServiceAdapter.android.kt", i = {}, l = {140, 141}, m = "invokeSuspend", n = {}, s = {})
            static final class C0288a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f22405o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ c f22406p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ b1 f22407q;

                /* JADX INFO: renamed from: z0.c$a$a$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                static final class C0289a<T> implements po0.j {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ b1 f22408a;

                    C0289a(b1 b1Var) {
                        this.f22408a = b1Var;
                    }

                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                        this.f22408a.startStylusHandwriting();
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0288a(c cVar, b1 b1Var, Continuation<? super C0288a> continuation) {
                    super(2, continuation);
                    this.f22406p = cVar;
                    this.f22407q = b1Var;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit d(long j6) {
                    return Unit.INSTANCE;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0288a(this.f22406p, this.f22407q, continuation);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
                /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
                
                    if (r5.collect(r1, r4) == r0) goto L17;
                 */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r5) throws kotlin.KotlinNothingValueException {
                    /*
                        r4 = this;
                        java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r1 = r4.f22405o
                        r2 = 2
                        r3 = 1
                        if (r1 == 0) goto L1e
                        if (r1 == r3) goto L1a
                        if (r1 == r2) goto L16
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L16:
                        kotlin.ResultKt.throwOnFailure(r5)
                        goto L47
                    L1a:
                        kotlin.ResultKt.throwOnFailure(r5)
                        goto L2f
                    L1e:
                        kotlin.ResultKt.throwOnFailure(r5)
                        z0.b r5 = new z0.b
                        r5.<init>()
                        r4.f22405o = r3
                        java.lang.Object r5 = p008n1.t1.b(r5, r4)
                        if (r5 != r0) goto L2f
                        goto L46
                    L2f:
                        z0.c r5 = r4.f22406p
                        po0.c0 r5 = z0.c.n(r5)
                        if (r5 == 0) goto L4d
                        z0.c$a$a$a$a r1 = new z0.c$a$a$a$a
                        z0.b1 r3 = r4.f22407q
                        r1.<init>(r3)
                        r4.f22405o = r2
                        java.lang.Object r4 = r5.collect(r1, r4)
                        if (r4 != r0) goto L47
                    L46:
                        return r0
                    L47:
                        kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
                        r4.<init>()
                        throw r4
                    L4d:
                        kotlin.Unit r4 = kotlin.Unit.INSTANCE
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: z0.c.a.C0287a.C0288a.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: z0.c$a$a$b */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            /* synthetic */ class b extends FunctionReferenceImpl implements Function1<androidx.compose.ui.graphics.e1, Unit> {

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                final /* synthetic */ h1.a f22409l;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(h1.a aVar) {
                    super(1, Intrinsics.Kotlin.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
                    this.f22409l = aVar;
                }

                public final void a(float[] fArr) {
                    c.t(this.f22409l, fArr);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a(((androidx.compose.ui.graphics.e1) obj).getValues());
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0287a(p2 p2Var, Function1<? super m1, Unit> function1, c cVar, h1.a aVar, Continuation<? super C0287a> continuation) {
                super(2, continuation);
                this.f22401q = p2Var;
                this.f22402r = function1;
                this.f22403s = cVar;
                this.f22404t = aVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0287a c0287a = new C0287a(this.f22401q, this.f22402r, this.f22403s, this.f22404t, continuation);
                c0287a.f22400p = obj;
                return c0287a;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f22399o;
                try {
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.f22400p;
                        b1 b1Var = (b1) i1.c().invoke(this.f22401q.getView());
                        m1 m1Var = new m1(this.f22401q.getView(), new b(this.f22404t), b1Var);
                        if (x0.b.a()) {
                            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C0288a(this.f22403s, b1Var, null), 3, (Object) null);
                        }
                        Function1<m1, Unit> function1 = this.f22402r;
                        if (function1 != null) {
                            function1.invoke(m1Var);
                        }
                        this.f22403s.currentRequest = m1Var;
                        p2 p2Var = this.f22401q;
                        this.f22399o = 1;
                        if (p2Var.a(m1Var, this) == coroutine_suspended) {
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
                    this.f22403s.currentRequest = null;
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
            this.f22396q = function1;
            this.f22397r = cVar;
            this.f22398s = aVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p2 p2Var, Continuation<?> continuation) {
            return create(p2Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f22396q, this.f22397r, this.f22398s, continuation);
            aVar.f22395p = obj;
            return aVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f22394o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                C0287a c0287a = new C0287a((p2) this.f22395p, this.f22396q, this.f22397r, this.f22398s, null);
                this.f22394o = 1;
                if (kotlinx.coroutines.q0.g(c0287a, this) == coroutine_suspended) {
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
    public final po0.c0<Unit> q() {
        po0.c0<Unit> c0Var = this.backingStylusHandwritingTrigger;
        if (c0Var != null) {
            return c0Var;
        }
        if (!x0.b.a()) {
            return null;
        }
        po0.c0<Unit> c0VarB = po0.j0.b(1, 0, oo0.a.DROP_LATEST, 2, (Object) null);
        this.backingStylusHandwritingTrigger = c0VarB;
        return c0VarB;
    }

    private final void r(Function1<? super m1, Unit> initializeRequest) {
        h1.a textInputModifierNode = getTextInputModifierNode();
        if (textInputModifierNode == null) {
            return;
        }
        this.job = textInputModifierNode.H1(new a(initializeRequest, this, textInputModifierNode, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(TextFieldValue textFieldValue, c cVar, ImeOptions imeOptions, Function1 function1, Function1 function2, m1 m1Var) {
        m1Var.q(textFieldValue, cVar.getTextInputModifierNode(), imeOptions, function1, function2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(h1.a aVar, float[] fArr) {
        x2.r rVarD0 = aVar.d0();
        if (rVarD0 != null) {
            if (!rVarD0.t()) {
                rVarD0 = null;
            }
            if (rVarD0 == null) {
                return;
            }
            rVarD0.o0(fArr);
        }
    }

    @Override // o3.m0
    public void a() {
        f2 f2Var = this.job;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.job = null;
        po0.c0<Unit> c0VarQ = q();
        if (c0VarQ != null) {
            c0VarQ.g();
        }
    }

    @Override // o3.m0
    public void b(@NotNull TextFieldValue textFieldValue, @NotNull o3.i0 offsetMapping, @NotNull TextLayoutResult textLayoutResult, @NotNull Function1<? super androidx.compose.ui.graphics.e1, Unit> textFieldToRootTransform, @NotNull h2.g innerTextFieldBounds, @NotNull h2.g decorationBoxBounds) {
        m1 m1Var = this.currentRequest;
        if (m1Var != null) {
            m1Var.s(textFieldValue, offsetMapping, textLayoutResult, innerTextFieldBounds, decorationBoxBounds);
        }
    }

    @Override // o3.m0
    public void c(@Nullable TextFieldValue oldValue, @NotNull TextFieldValue newValue) {
        m1 m1Var = this.currentRequest;
        if (m1Var != null) {
            m1Var.r(oldValue, newValue);
        }
    }

    @Override // o3.m0
    public void d() {
        r(null);
    }

    @Override // o3.m0
    public void e(@NotNull final TextFieldValue value, @NotNull final ImeOptions imeOptions, @NotNull final Function1<? super List<? extends o3.j>, Unit> onEditCommand, @NotNull final Function1<? super o3.t, Unit> onImeActionPerformed) {
        r(new Function1() { // from class: z0.a
            public final Object invoke(Object obj) {
                return c.s(value, this, imeOptions, onEditCommand, onImeActionPerformed, (m1) obj);
            }
        });
    }

    @Override // o3.m0
    public void g(@NotNull h2.g rect) {
        m1 m1Var = this.currentRequest;
        if (m1Var != null) {
            m1Var.m(rect);
        }
    }

    @Override // z0.h1
    public void k() {
        po0.c0<Unit> c0VarQ = q();
        if (c0VarQ != null) {
            c0VarQ.h(Unit.INSTANCE);
        }
    }
}
