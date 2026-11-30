package p009o0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.k0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.baidu.location.BDLocation;
import e0.j;
import e0.m;
import e0.o;
import e2.e;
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
import p002c0.d2;
import p002c0.k1;
import p008k1.Function0;
import p008k1.m0;
import p008k1.n0;
import p008k1.n3;
import p008k1.o1;
import q2.j0;
import q2.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a;\u0010\t\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/Modifier;", "Le0/m;", "interactionSource", "", "enabled", "Lkotlin/Function1;", "Le2/e;", "", "onTap", "a", "(Landroidx/compose/ui/Modifier;Le0/m;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class l4 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldPressGestureFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldPressGestureFilter.kt\nandroidx/compose/foundation/text/TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,86:1\n607#2:87\n604#2,6:88\n1282#3,3:94\n1285#3,3:98\n1282#3,6:101\n1282#3,6:107\n1282#3,6:113\n605#4:97\n66#5,5:119\n*S KotlinDebug\n*F\n+ 1 TextFieldPressGestureFilter.kt\nandroidx/compose/foundation/text/TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1\n*L\n41#1:87\n41#1:88,6\n41#1:94,3\n41#1:98,3\n42#1:101,6\n44#1:107,6\n53#1:113,6\n41#1:97\n45#1:119,5\n*E\n"})
    static final class a implements Function3<Modifier, Composer, Integer, Modifier> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<e, Unit> f20147a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f20148b;

        /* JADX INFO: renamed from: o0.l4$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0252a implements PointerInputEventHandler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p0 f20149a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ o1<o.b> f20150b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ m f20151c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ n3<Function1<e, Unit>> f20152d;

            /* JADX INFO: renamed from: o0.l4$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lc0/k1;", "Le2/e;", "it", "", "<anonymous>", "(Lc0/k1;Le2/e;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1", f = "TextFieldPressGestureFilter.kt", i = {}, l = {BDLocation.TypeOffLineLocationFail}, m = "invokeSuspend", n = {}, s = {})
            static final class C0253a extends SuspendLambda implements Function3<k1, e, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                int f20153j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                private /* synthetic */ Object f20154k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                /* synthetic */ long f20155l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                final /* synthetic */ p0 f20156m;

                /* JADX INFO: renamed from: n, reason: collision with root package name */
                final /* synthetic */ o1<o.b> f20157n;

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                final /* synthetic */ m f20158o;

                /* JADX INFO: renamed from: o0.l4$a$a$a$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
                @DebugMetadata(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$1", f = "TextFieldPressGestureFilter.kt", i = {1}, l = {60, 64}, m = "invokeSuspend", n = {"interaction"}, s = {"L$0"})
                static final class C0254a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    Object f20159j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f20160k;

                    /* JADX INFO: renamed from: l, reason: collision with root package name */
                    final /* synthetic */ o1<o.b> f20161l;

                    /* JADX INFO: renamed from: m, reason: collision with root package name */
                    final /* synthetic */ long f20162m;

                    /* JADX INFO: renamed from: n, reason: collision with root package name */
                    final /* synthetic */ m f20163n;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0254a(o1<o.b> o1Var, long j6, m mVar, Continuation<? super C0254a> continuation) {
                        super(2, continuation);
                        this.f20161l = o1Var;
                        this.f20162m = j6;
                        this.f20163n = mVar;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0254a(this.f20161l, this.f20162m, this.f20163n, continuation);
                    }

                    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
                    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
                    public final Object invokeSuspend(Object obj) {
                        o1<o.b> o1Var;
                        o1<o.b> o1Var2;
                        o.b bVar;
                        m mVar;
                        o.b bVar2;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i6 = this.f20160k;
                        if (i6 != 0) {
                            if (i6 == 1) {
                                o1Var2 = (o1) this.f20159j;
                                ResultKt.throwOnFailure(obj);
                            } else {
                                if (i6 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                bVar2 = (o.b) this.f20159j;
                                ResultKt.throwOnFailure(obj);
                            }
                            bVar = bVar2;
                            this.f20161l.setValue(bVar);
                            return Unit.INSTANCE;
                        }
                        ResultKt.throwOnFailure(obj);
                        o.b value = this.f20161l.getValue();
                        if (value == null) {
                            bVar = new o.b(this.f20162m, null);
                            mVar = this.f20163n;
                            if (mVar != null) {
                                this.f20159j = bVar;
                                this.f20160k = 2;
                                if (mVar.b(bVar, this) != coroutine_suspended) {
                                    bVar2 = bVar;
                                    bVar = bVar2;
                                }
                            }
                            this.f20161l.setValue(bVar);
                            return Unit.INSTANCE;
                        }
                        m mVar2 = this.f20163n;
                        o1Var = this.f20161l;
                        o.a aVar = new o.a(value);
                        if (mVar2 == null) {
                            o1Var.setValue(null);
                            bVar = new o.b(this.f20162m, null);
                            mVar = this.f20163n;
                            if (mVar != null) {
                                this.f20159j = bVar;
                                this.f20160k = 2;
                                if (mVar.b(bVar, this) != coroutine_suspended) {
                                    bVar2 = bVar;
                                    bVar = bVar2;
                                }
                            }
                            this.f20161l.setValue(bVar);
                            return Unit.INSTANCE;
                        }
                        this.f20159j = o1Var;
                        this.f20160k = 1;
                        if (mVar2.b(aVar, this) != coroutine_suspended) {
                            o1Var2 = o1Var;
                        }
                        return coroutine_suspended;
                        o1Var = o1Var2;
                        o1Var.setValue(null);
                        bVar = new o.b(this.f20162m, null);
                        mVar = this.f20163n;
                        if (mVar != null) {
                            this.f20159j = bVar;
                            this.f20160k = 2;
                            if (mVar.b(bVar, this) != coroutine_suspended) {
                                bVar2 = bVar;
                                bVar = bVar2;
                            }
                            return coroutine_suspended;
                        }
                        this.f20161l.setValue(bVar);
                        return Unit.INSTANCE;
                    }

                    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX INFO: renamed from: o0.l4$a$a$a$b */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
                @DebugMetadata(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$2", f = "TextFieldPressGestureFilter.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
                static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    Object f20164j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f20165k;

                    /* JADX INFO: renamed from: l, reason: collision with root package name */
                    final /* synthetic */ o1<o.b> f20166l;

                    /* JADX INFO: renamed from: m, reason: collision with root package name */
                    final /* synthetic */ boolean f20167m;

                    /* JADX INFO: renamed from: n, reason: collision with root package name */
                    final /* synthetic */ m f20168n;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    b(o1<o.b> o1Var, boolean z6, m mVar, Continuation<? super b> continuation) {
                        super(2, continuation);
                        this.f20166l = o1Var;
                        this.f20167m = z6;
                        this.f20168n = mVar;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new b(this.f20166l, this.f20167m, this.f20168n, continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        o1<o.b> o1Var;
                        o1<o.b> o1Var2;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i6 = this.f20165k;
                        if (i6 == 0) {
                            ResultKt.throwOnFailure(obj);
                            o.b value = this.f20166l.getValue();
                            if (value != null) {
                                boolean z6 = this.f20167m;
                                m mVar = this.f20168n;
                                o1Var = this.f20166l;
                                j cVar = z6 ? new o.c(value) : new o.a(value);
                                if (mVar != null) {
                                    this.f20164j = o1Var;
                                    this.f20165k = 1;
                                    if (mVar.b(cVar, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    o1Var2 = o1Var;
                                }
                                o1Var.setValue(null);
                            }
                            return Unit.INSTANCE;
                        }
                        if (i6 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o1Var2 = (o1) this.f20164j;
                        ResultKt.throwOnFailure(obj);
                        o1Var = o1Var2;
                        o1Var.setValue(null);
                        return Unit.INSTANCE;
                    }

                    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0253a(p0 p0Var, o1<o.b> o1Var, m mVar, Continuation<? super C0253a> continuation) {
                    super(3, continuation);
                    this.f20156m = p0Var;
                    this.f20157n = o1Var;
                    this.f20158o = mVar;
                }

                public final Object a(k1 k1Var, long j6, Continuation<? super Unit> continuation) {
                    C0253a c0253a = new C0253a(this.f20156m, this.f20157n, this.f20158o, continuation);
                    c0253a.f20154k = k1Var;
                    c0253a.f20155l = j6;
                    return c0253a.invokeSuspend(Unit.INSTANCE);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return a((k1) obj, ((e) obj2).getPackedValue(), (Continuation) obj3);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f20153j;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        k1 k1Var = (k1) this.f20154k;
                        i.d(this.f20156m, (CoroutineContext) null, (r0) null, new C0254a(this.f20157n, this.f20155l, this.f20158o, null), 3, (Object) null);
                        this.f20153j = 1;
                        obj = k1Var.r1(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i6 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    i.d(this.f20156m, (CoroutineContext) null, (r0) null, new b(this.f20157n, ((Boolean) obj).booleanValue(), this.f20158o, null), 3, (Object) null);
                    return Unit.INSTANCE;
                }
            }

            C0252a(p0 p0Var, o1<o.b> o1Var, m mVar, n3<? extends Function1<? super e, Unit>> n3Var) {
                this.f20149a = p0Var;
                this.f20150b = o1Var;
                this.f20151c = mVar;
                this.f20152d = n3Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit b(n3 n3Var, e eVar) {
                ((Function1) n3Var.getValue()).invoke(eVar);
                return Unit.INSTANCE;
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
            public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
                C0253a c0253a = new C0253a(this.f20149a, this.f20150b, this.f20151c, null);
                final n3<Function1<e, Unit>> n3Var = this.f20152d;
                Object objI = d2.i(j0Var, c0253a, new Function1() { // from class: o0.k4
                    public final Object invoke(Object obj) {
                        return l4.a.C0252a.b(n3Var, (e) obj);
                    }
                }, continuation);
                return objI == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objI : Unit.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"o0/l4$a$b", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 TextFieldPressGestureFilter.kt\nandroidx/compose/foundation/text/TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1\n*L\n1#1,69:1\n46#2,6:70\n*E\n"})
        public static final class b implements m0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ o1 f20169a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ m f20170b;

            public b(o1 o1Var, m mVar) {
                this.f20169a = o1Var;
                this.f20170b = mVar;
            }

            @Override // p008k1.m0
            public void dispose() {
                o.b bVar = (o.b) this.f20169a.getValue();
                if (bVar != null) {
                    o.a aVar = new o.a(bVar);
                    m mVar = this.f20170b;
                    if (mVar != null) {
                        mVar.a(aVar);
                    }
                    this.f20169a.setValue(null);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super e, Unit> function1, m mVar) {
            this.f20147a = function1;
            this.f20148b = mVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final m0 c(o1 o1Var, m mVar, n0 n0Var) {
            return new b(o1Var, mVar);
        }

        public final Modifier b(Modifier modifier, Composer composer, int i6) {
            composer.v(-102778667);
            if (d.P()) {
                d.Y(-102778667, i6, -1, "androidx.compose.foundation.text.tapPressTextFieldModifier.<anonymous> (TextFieldPressGestureFilter.kt:40)");
            }
            Object objO = composer.O();
            Composer.Companion companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = Function0.k(EmptyCoroutineContext.INSTANCE, composer);
                composer.I(objO);
            }
            p0 p0Var = (p0) objO;
            Object objO2 = composer.O();
            if (objO2 == companion.a()) {
                objO2 = k0.d(null, null, 2, null);
                composer.I(objO2);
            }
            final o1 o1Var = (o1) objO2;
            n3 n3VarO = d0.o(this.f20147a, composer, 0);
            Object obj = this.f20148b;
            boolean zChanged = composer.changed(obj);
            final m mVar = this.f20148b;
            Object objO3 = composer.O();
            if (zChanged || objO3 == companion.a()) {
                objO3 = new Function1() { // from class: o0.j4
                    public final Object invoke(Object obj2) {
                        return l4.a.c(o1Var, mVar, (n0) obj2);
                    }
                };
                composer.I(objO3);
            }
            Function0.c(obj, (Function1) objO3, composer, 0);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            m mVar2 = this.f20148b;
            boolean zR = composer.R(p0Var) | composer.changed(this.f20148b) | composer.changed(n3VarO);
            m mVar3 = this.f20148b;
            Object objO4 = composer.O();
            if (zR || objO4 == companion.a()) {
                objO4 = new C0252a(p0Var, o1Var, mVar3, n3VarO);
                composer.I(objO4);
            }
            Modifier modifierC = t0.c(companion2, mVar2, (PointerInputEventHandler) objO4);
            if (d.P()) {
                d.X();
            }
            composer.t();
            return modifierC;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    public static final Modifier a(Modifier modifier, m mVar, boolean z6, Function1<? super e, Unit> function1) {
        return z6 ? c.c(modifier, null, new a(function1, mVar), 1, null) : modifier;
    }
}
