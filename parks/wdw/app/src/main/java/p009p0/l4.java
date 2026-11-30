package p009p0;

import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import f0.j;
import f0.o;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.e2;
import p001d0.k1;
import p008n1.Function0;
import p008n1.b2;
import p008n1.j4;
import p008n1.m;
import p008n1.q4;
import p008n1.v0;
import p008n1.v4;
import p008n1.w;
import p008n1.w0;
import t2.j0;
import t2.t0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a;\u0010\t\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/e;", "Lf0/m;", "interactionSource", "", "enabled", "Lkotlin/Function1;", "Lh2/e;", "", "onTap", "a", "(Landroidx/compose/ui/e;Lf0/m;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/e;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class l4 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldPressGestureFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldPressGestureFilter.kt\nandroidx/compose/foundation/text/TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,86:1\n607#2:87\n604#2,6:88\n1282#3,3:94\n1285#3,3:98\n1282#3,6:101\n1282#3,6:107\n1282#3,6:113\n605#4:97\n66#5,5:119\n*S KotlinDebug\n*F\n+ 1 TextFieldPressGestureFilter.kt\nandroidx/compose/foundation/text/TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1\n*L\n41#1:87\n41#1:88,6\n41#1:94,3\n41#1:98,3\n42#1:101,6\n44#1:107,6\n53#1:113,6\n41#1:97\n45#1:119,5\n*E\n"})
    static final class a implements Function3<e, m, Integer, e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<h2.e, Unit> f19988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f0.m f19989b;

        /* JADX INFO: renamed from: p0.l4$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0244a implements PointerInputEventHandler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p0 f19990a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b2<o.b> f19991b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ f0.m f19992c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ v4<Function1<h2.e, Unit>> f19993d;

            /* JADX INFO: renamed from: p0.l4$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ld0/k1;", "Lh2/e;", "it", "", "<anonymous>", "(Ld0/k1;Lh2/e;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1", f = "TextFieldPressGestureFilter.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
            static final class C0245a extends SuspendLambda implements Function3<k1, h2.e, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f19994o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                private /* synthetic */ Object f19995p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                /* synthetic */ long f19996q;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ p0 f19997r;

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                final /* synthetic */ b2<o.b> f19998s;

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                final /* synthetic */ f0.m f19999t;

                /* JADX INFO: renamed from: p0.l4$a$a$a$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
                @DebugMetadata(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$1", f = "TextFieldPressGestureFilter.kt", i = {1}, l = {60, 64}, m = "invokeSuspend", n = {"interaction"}, s = {"L$0"})
                static final class C0246a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: o, reason: collision with root package name */
                    Object f20000o;

                    /* JADX INFO: renamed from: p, reason: collision with root package name */
                    int f20001p;

                    /* JADX INFO: renamed from: q, reason: collision with root package name */
                    final /* synthetic */ b2<o.b> f20002q;

                    /* JADX INFO: renamed from: r, reason: collision with root package name */
                    final /* synthetic */ long f20003r;

                    /* JADX INFO: renamed from: s, reason: collision with root package name */
                    final /* synthetic */ f0.m f20004s;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0246a(b2<o.b> b2Var, long j6, f0.m mVar, Continuation<? super C0246a> continuation) {
                        super(2, continuation);
                        this.f20002q = b2Var;
                        this.f20003r = j6;
                        this.f20004s = mVar;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0246a(this.f20002q, this.f20003r, this.f20004s, continuation);
                    }

                    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
                    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
                    public final Object invokeSuspend(Object obj) {
                        b2<o.b> b2Var;
                        b2<o.b> b2Var2;
                        o.b bVar;
                        f0.m mVar;
                        o.b bVar2;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i6 = this.f20001p;
                        if (i6 != 0) {
                            if (i6 == 1) {
                                b2Var2 = (b2) this.f20000o;
                                ResultKt.throwOnFailure(obj);
                            } else {
                                if (i6 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                bVar2 = (o.b) this.f20000o;
                                ResultKt.throwOnFailure(obj);
                            }
                            bVar = bVar2;
                            this.f20002q.setValue(bVar);
                            return Unit.INSTANCE;
                        }
                        ResultKt.throwOnFailure(obj);
                        o.b value = this.f20002q.getValue();
                        if (value == null) {
                            bVar = new o.b(this.f20003r, null);
                            mVar = this.f20004s;
                            if (mVar != null) {
                                this.f20000o = bVar;
                                this.f20001p = 2;
                                if (mVar.a(bVar, this) != coroutine_suspended) {
                                    bVar2 = bVar;
                                    bVar = bVar2;
                                }
                            }
                            this.f20002q.setValue(bVar);
                            return Unit.INSTANCE;
                        }
                        f0.m mVar2 = this.f20004s;
                        b2Var = this.f20002q;
                        o.a aVar = new o.a(value);
                        if (mVar2 == null) {
                            b2Var.setValue(null);
                            bVar = new o.b(this.f20003r, null);
                            mVar = this.f20004s;
                            if (mVar != null) {
                                this.f20000o = bVar;
                                this.f20001p = 2;
                                if (mVar.a(bVar, this) != coroutine_suspended) {
                                    bVar2 = bVar;
                                    bVar = bVar2;
                                }
                            }
                            this.f20002q.setValue(bVar);
                            return Unit.INSTANCE;
                        }
                        this.f20000o = b2Var;
                        this.f20001p = 1;
                        if (mVar2.a(aVar, this) != coroutine_suspended) {
                            b2Var2 = b2Var;
                        }
                        return coroutine_suspended;
                        b2Var = b2Var2;
                        b2Var.setValue(null);
                        bVar = new o.b(this.f20003r, null);
                        mVar = this.f20004s;
                        if (mVar != null) {
                            this.f20000o = bVar;
                            this.f20001p = 2;
                            if (mVar.a(bVar, this) != coroutine_suspended) {
                                bVar2 = bVar;
                                bVar = bVar2;
                            }
                            return coroutine_suspended;
                        }
                        this.f20002q.setValue(bVar);
                        return Unit.INSTANCE;
                    }

                    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX INFO: renamed from: p0.l4$a$a$a$b */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
                @DebugMetadata(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$2", f = "TextFieldPressGestureFilter.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
                static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: o, reason: collision with root package name */
                    Object f20005o;

                    /* JADX INFO: renamed from: p, reason: collision with root package name */
                    int f20006p;

                    /* JADX INFO: renamed from: q, reason: collision with root package name */
                    final /* synthetic */ b2<o.b> f20007q;

                    /* JADX INFO: renamed from: r, reason: collision with root package name */
                    final /* synthetic */ boolean f20008r;

                    /* JADX INFO: renamed from: s, reason: collision with root package name */
                    final /* synthetic */ f0.m f20009s;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    b(b2<o.b> b2Var, boolean z5, f0.m mVar, Continuation<? super b> continuation) {
                        super(2, continuation);
                        this.f20007q = b2Var;
                        this.f20008r = z5;
                        this.f20009s = mVar;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new b(this.f20007q, this.f20008r, this.f20009s, continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        b2<o.b> b2Var;
                        b2<o.b> b2Var2;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i6 = this.f20006p;
                        if (i6 == 0) {
                            ResultKt.throwOnFailure(obj);
                            o.b value = this.f20007q.getValue();
                            if (value != null) {
                                boolean z5 = this.f20008r;
                                f0.m mVar = this.f20009s;
                                b2Var = this.f20007q;
                                j cVar = z5 ? new o.c(value) : new o.a(value);
                                if (mVar != null) {
                                    this.f20005o = b2Var;
                                    this.f20006p = 1;
                                    if (mVar.a(cVar, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    b2Var2 = b2Var;
                                }
                                b2Var.setValue(null);
                            }
                            return Unit.INSTANCE;
                        }
                        if (i6 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        b2Var2 = (b2) this.f20005o;
                        ResultKt.throwOnFailure(obj);
                        b2Var = b2Var2;
                        b2Var.setValue(null);
                        return Unit.INSTANCE;
                    }

                    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0245a(p0 p0Var, b2<o.b> b2Var, f0.m mVar, Continuation<? super C0245a> continuation) {
                    super(3, continuation);
                    this.f19997r = p0Var;
                    this.f19998s = b2Var;
                    this.f19999t = mVar;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m70invoked4ec7I((k1) obj, ((h2.e) obj2).getPackedValue(), (Continuation) obj3);
                }

                /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
                public final Object m70invoked4ec7I(k1 k1Var, long j6, Continuation<? super Unit> continuation) {
                    C0245a c0245a = new C0245a(this.f19997r, this.f19998s, this.f19999t, continuation);
                    c0245a.f19995p = k1Var;
                    c0245a.f19996q = j6;
                    return c0245a.invokeSuspend(Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f19994o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        k1 k1Var = (k1) this.f19995p;
                        i.d(this.f19997r, (CoroutineContext) null, (r0) null, new C0246a(this.f19998s, this.f19996q, this.f19999t, null), 3, (Object) null);
                        this.f19994o = 1;
                        obj = k1Var.u1(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i6 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    i.d(this.f19997r, (CoroutineContext) null, (r0) null, new b(this.f19998s, ((Boolean) obj).booleanValue(), this.f19999t, null), 3, (Object) null);
                    return Unit.INSTANCE;
                }
            }

            C0244a(p0 p0Var, b2<o.b> b2Var, f0.m mVar, v4<? extends Function1<? super h2.e, Unit>> v4Var) {
                this.f19990a = p0Var;
                this.f19991b = b2Var;
                this.f19992c = mVar;
                this.f19993d = v4Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit b(v4 v4Var, h2.e eVar) {
                ((Function1) v4Var.getValue()).invoke(eVar);
                return Unit.INSTANCE;
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
            public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
                C0245a c0245a = new C0245a(this.f19990a, this.f19991b, this.f19992c, null);
                final v4<Function1<h2.e, Unit>> v4Var = this.f19993d;
                Object objI = e2.i(j0Var, c0245a, new Function1() { // from class: p0.k4
                    public final Object invoke(Object obj) {
                        return l4.a.C0244a.b(v4Var, (h2.e) obj);
                    }
                }, continuation);
                return objI == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objI : Unit.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"p0/l4$a$b", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 TextFieldPressGestureFilter.kt\nandroidx/compose/foundation/text/TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1\n*L\n1#1,69:1\n46#2,6:70\n*E\n"})
        public static final class b implements v0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b2 f20010a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f0.m f20011b;

            public b(b2 b2Var, f0.m mVar) {
                this.f20010a = b2Var;
                this.f20011b = mVar;
            }

            @Override // p008n1.v0
            public void dispose() {
                o.b bVar = (o.b) this.f20010a.getValue();
                if (bVar != null) {
                    o.a aVar = new o.a(bVar);
                    f0.m mVar = this.f20011b;
                    if (mVar != null) {
                        mVar.b(aVar);
                    }
                    this.f20010a.setValue(null);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super h2.e, Unit> function1, f0.m mVar) {
            this.f19988a = function1;
            this.f19989b = mVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final v0 c(b2 b2Var, f0.m mVar, w0 w0Var) {
            return new b(b2Var, mVar);
        }

        public final e b(e eVar, m mVar, int i6) {
            mVar.s(-102778667);
            if (w.P()) {
                w.Y(-102778667, i6, -1, "androidx.compose.foundation.text.tapPressTextFieldModifier.<anonymous> (TextFieldPressGestureFilter.kt:40)");
            }
            Object objN = mVar.N();
            m.Companion companion = m.INSTANCE;
            if (objN == companion.a()) {
                objN = Function0.k(EmptyCoroutineContext.INSTANCE, mVar);
                mVar.G(objN);
            }
            p0 p0Var = (p0) objN;
            Object objN2 = mVar.N();
            if (objN2 == companion.a()) {
                objN2 = q4.d(null, null, 2, null);
                mVar.G(objN2);
            }
            final b2 b2Var = (b2) objN2;
            v4 v4VarO = j4.o(this.f19988a, mVar, 0);
            Object obj = this.f19989b;
            boolean zChanged = mVar.changed(obj);
            final f0.m mVar2 = this.f19989b;
            Object objN3 = mVar.N();
            if (zChanged || objN3 == companion.a()) {
                objN3 = new Function1() { // from class: p0.j4
                    public final Object invoke(Object obj2) {
                        return l4.a.c(b2Var, mVar2, (w0) obj2);
                    }
                };
                mVar.G(objN3);
            }
            Function0.c(obj, (Function1) objN3, mVar, 0);
            e.Companion companion2 = e.INSTANCE;
            f0.m mVar3 = this.f19989b;
            boolean zP = mVar.P(p0Var) | mVar.changed(this.f19989b) | mVar.changed(v4VarO);
            f0.m mVar4 = this.f19989b;
            Object objN4 = mVar.N();
            if (zP || objN4 == companion.a()) {
                objN4 = new C0244a(p0Var, b2Var, mVar4, v4VarO);
                mVar.G(objN4);
            }
            e eVarC = t0.c(companion2, mVar3, (PointerInputEventHandler) objN4);
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return eVarC;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return b((e) obj, (m) obj2, ((Number) obj3).intValue());
        }
    }

    @NotNull
    public static final e a(@NotNull e eVar, @Nullable f0.m mVar, boolean z5, @NotNull Function1<? super h2.e, Unit> function1) {
        return z5 ? c.c(eVar, null, new a(function1, mVar), 1, null) : eVar;
    }
}
