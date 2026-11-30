package kotlin;

import a0.k;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.w1;
import androidx.compose.ui.platform.y1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.C0305u0;
import p001d0.j1;
import p001d0.v0;
import p008n1.Function0;
import p008n1.m;
import p008n1.w;
import x1.z;
import x3.d;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010 \n\u0002\b\t\u001a\\\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032#\b\u0002\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a³\u0001\u0010\"\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0001*\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0016\u001a\u00020\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u001728\b\u0002\u0010\u001d\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u001c0\u00192\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#\u001a+\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040&2\u0006\u0010$\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040%H\u0002¢\u0006\u0004\b'\u0010(\u001aW\u0010+\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040%2\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00192\u0006\u0010*\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010,\u001a/\u0010-\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010\u0010\u001a\u00028\u0000H\u0002¢\u0006\u0004\b-\u0010.¨\u0006/"}, d2 = {"", "T", "initialValue", "La0/k;", "", "animationSpec", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "newValue", "", "confirmStateChange", "Lc1/h8;", "i", "(Ljava/lang/Object;La0/k;Lkotlin/jvm/functions/Function1;Ln1/m;II)Lc1/h8;", "Landroidx/compose/ui/e;", "state", "", "anchors", "Ld0/j1;", "orientation", "enabled", "reverseDirection", "Lf0/m;", "interactionSource", "Lkotlin/Function2;", "from", "to", "Lc1/pa;", "thresholds", "Lc1/c6;", "resistance", "Lx3/h;", "velocityThreshold", "l", "(Landroidx/compose/ui/e;Lc1/h8;Ljava/util/Map;Ld0/j1;ZZLf0/m;Lkotlin/jvm/functions/Function2;Lc1/c6;F)Landroidx/compose/ui/e;", "offset", "", "", "g", "(FLjava/util/Set;)Ljava/util/List;", "lastValue", "velocity", "f", "(FFLjava/util/Set;Lkotlin/jvm/functions/Function2;FF)F", "h", "(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,881:1\n1282#2,6:882\n1282#2,6:888\n1282#2,6:894\n1282#2,6:900\n1282#2,6:906\n1282#2,6:912\n110#3:918\n774#4:919\n865#4,2:920\n774#4:935\n865#4,2:936\n295#4,2:951\n168#5,13:922\n503#5,13:938\n66#6,5:953\n113#7:958\n*S KotlinDebug\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableKt\n*L\n466#1:882,6\n474#1:888,6\n499#1:894,6\n506#1:900,6\n507#1:906,6\n512#1:912,6\n573#1:918\n733#1:919\n733#1:920,2\n734#1:935\n734#1:936,2\n791#1:951,2\n733#1:922,13\n734#1:938,13\n517#1:953,5\n567#1:958\n*E\n"})
public final class b8 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableKt$swipeable$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,881:1\n1#2:882\n75#3:883\n1282#4,6:884\n1282#4,6:890\n*S KotlinDebug\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableKt$swipeable$3\n*L\n590#1:883\n592#1:884,6\n611#1:890,6\n*E\n"})
    static final class a implements Function3<e, m, Integer, e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map<Float, T> f8768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h8<T> f8769b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ResistanceConfig f8770c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<T, T, pa> f8771d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f8772e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ j1 f8773f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f8774g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ f0.m f8775h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f8776i;

        /* JADX INFO: renamed from: c1.b8$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material.SwipeableKt$swipeable$3$3$1", f = "Swipeable.kt", i = {}, l = {602}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableKt$swipeable$3$3$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,881:1\n1#2:882\n*E\n"})
        static final class C0115a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f8777o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ h8<T> f8778p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Map<Float, T> f8779q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ ResistanceConfig f8780r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ d f8781s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ Function2<T, T, pa> f8782t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ float f8783u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0115a(h8<T> h8Var, Map<Float, ? extends T> map, ResistanceConfig resistanceConfig, d dVar, Function2<? super T, ? super T, ? extends pa> function2, float f6, Continuation<? super C0115a> continuation) {
                super(2, continuation);
                this.f8778p = h8Var;
                this.f8779q = map;
                this.f8780r = resistanceConfig;
                this.f8781s = dVar;
                this.f8782t = function2;
                this.f8783u = f6;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final float c(Map map, Function2 function2, d dVar, float f6, float f7) {
                return ((pa) function2.invoke(MapsKt.getValue(map, Float.valueOf(f6)), MapsKt.getValue(map, Float.valueOf(f7)))).a(dVar, f6, f7);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0115a(this.f8778p, this.f8779q, this.f8780r, this.f8781s, this.f8782t, this.f8783u, continuation);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f8777o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Map mapN = this.f8778p.n();
                    this.f8778p.B(this.f8779q);
                    this.f8778p.E(this.f8780r);
                    h8<T> h8Var = this.f8778p;
                    final Map<Float, T> map = this.f8779q;
                    final Function2<T, T, pa> function2 = this.f8782t;
                    final d dVar = this.f8781s;
                    h8Var.F(new Function2() { // from class: c1.a8
                        public final Object invoke(Object obj2, Object obj3) {
                            return Float.valueOf(b8.a.C0115a.c(map, function2, dVar, ((Float) obj2).floatValue(), ((Float) obj3).floatValue()));
                        }
                    });
                    this.f8778p.G(this.f8781s.T1(this.f8783u));
                    h8<T> h8Var2 = this.f8778p;
                    Object obj2 = this.f8779q;
                    this.f8777o = 1;
                    if (h8Var2.A(mapN, obj2, this) == coroutine_suspended) {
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

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "", "velocity", "", "<anonymous>", "(Lkotlinx/coroutines/p0;F)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material.SwipeableKt$swipeable$3$4$1", f = "Swipeable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function3<p0, Float, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f8784o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private /* synthetic */ Object f8785p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            /* synthetic */ float f8786q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ h8<T> f8787r;

            /* JADX INFO: renamed from: c1.b8$a$b$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material.SwipeableKt$swipeable$3$4$1$1", f = "Swipeable.kt", i = {}, l = {611}, m = "invokeSuspend", n = {}, s = {})
            static final class C0116a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f8788o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ h8<T> f8789p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ float f8790q;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0116a(h8<T> h8Var, float f6, Continuation<? super C0116a> continuation) {
                    super(2, continuation);
                    this.f8789p = h8Var;
                    this.f8790q = f6;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0116a(this.f8789p, this.f8790q, continuation);
                }

                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f8788o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        h8<T> h8Var = this.f8789p;
                        float f6 = this.f8790q;
                        this.f8788o = 1;
                        if (h8Var.z(f6, this) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(h8<T> h8Var, Continuation<? super b> continuation) {
                super(3, continuation);
                this.f8787r = h8Var;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((p0) obj, ((Number) obj2).floatValue(), (Continuation<? super Unit>) obj3);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f8784o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                i.d((p0) this.f8785p, (CoroutineContext) null, (r0) null, new C0116a(this.f8787r, this.f8786q, null), 3, (Object) null);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, float f6, Continuation<? super Unit> continuation) {
                b bVar = new b(this.f8787r, continuation);
                bVar.f8785p = p0Var;
                bVar.f8786q = f6;
                return bVar.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(Map<Float, ? extends T> map, h8<T> h8Var, ResistanceConfig resistanceConfig, Function2<? super T, ? super T, ? extends pa> function2, float f6, j1 j1Var, boolean z5, f0.m mVar, boolean z6) {
            this.f8768a = map;
            this.f8769b = h8Var;
            this.f8770c = resistanceConfig;
            this.f8771d = function2;
            this.f8772e = f6;
            this.f8773f = j1Var;
            this.f8774g = z5;
            this.f8775h = mVar;
            this.f8776i = z6;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final e a(e eVar, m mVar, int i6) {
            mVar.s(43594985);
            if (w.P()) {
                w.Y(43594985, i6, -1, "androidx.compose.material.swipeable.<anonymous> (Swipeable.kt:585)");
            }
            if (this.f8768a.isEmpty()) {
                throw new IllegalArgumentException("You must have at least one anchor.");
            }
            if (CollectionsKt.distinct(this.f8768a.values()).size() != this.f8768a.size()) {
                throw new IllegalArgumentException("You cannot have two anchors mapped to the same state.");
            }
            d dVar = (d) mVar.l(g1.f());
            this.f8769b.m(this.f8768a);
            Object obj = this.f8768a;
            Object obj2 = this.f8769b;
            boolean zChanged = mVar.changed(obj2) | mVar.P(this.f8768a) | mVar.changed(this.f8770c) | mVar.changed(this.f8771d) | mVar.changed(dVar) | mVar.u(this.f8772e);
            h8<T> h8Var = this.f8769b;
            Map<Float, T> map = this.f8768a;
            ResistanceConfig resistanceConfig = this.f8770c;
            Function2<T, T, pa> function2 = this.f8771d;
            float f6 = this.f8772e;
            Object objN = mVar.N();
            if (zChanged || objN == m.INSTANCE.a()) {
                Object c0115a = new C0115a(h8Var, map, resistanceConfig, dVar, function2, f6, null);
                mVar.G(c0115a);
                objN = c0115a;
            }
            Function0.f(obj, obj2, (Function2) objN, mVar, 0);
            e.Companion companion = e.INSTANCE;
            boolean zX = this.f8769b.x();
            v0 v0VarR = this.f8769b.r();
            j1 j1Var = this.f8773f;
            boolean z5 = this.f8774g;
            f0.m mVar2 = this.f8775h;
            boolean zChanged2 = mVar.changed(this.f8769b);
            h8<T> h8Var2 = this.f8769b;
            Object objN2 = mVar.N();
            if (zChanged2 || objN2 == m.INSTANCE.a()) {
                objN2 = new b(h8Var2, null);
                mVar.G(objN2);
            }
            e eVarI = C0305u0.i(companion, v0VarR, j1Var, z5, mVar2, zX, null, (Function3) objN2, this.f8776i, 32, null);
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return eVarI;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((e) obj, (m) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Swipeable.kt\nandroidx/compose/material/SwipeableKt\n*L\n1#1,110:1\n574#2,11:111\n*E\n"})
    public static final class b extends Lambda implements Function1<y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ h8 f8791l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Map f8792p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ j1 f8793q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ boolean f8794r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ boolean f8795s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ f0.m f8796t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Function2 f8797u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ ResistanceConfig f8798v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ float f8799w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(h8 h8Var, Map map, j1 j1Var, boolean z5, boolean z6, f0.m mVar, Function2 function2, ResistanceConfig resistanceConfig, float f6) {
            super(1);
            this.f8791l = h8Var;
            this.f8792p = map;
            this.f8793q = j1Var;
            this.f8794r = z5;
            this.f8795s = z6;
            this.f8796t = mVar;
            this.f8797u = function2;
            this.f8798v = resistanceConfig;
            this.f8799w = f6;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(y1 y1Var) {
            y1Var.d("swipeable");
            y1Var.getProperties().a("state", this.f8791l);
            y1Var.getProperties().a("anchors", this.f8792p);
            y1Var.getProperties().a("orientation", this.f8793q);
            y1Var.getProperties().a("enabled", Boolean.valueOf(this.f8794r));
            y1Var.getProperties().a("reverseDirection", Boolean.valueOf(this.f8795s));
            y1Var.getProperties().a("interactionSource", this.f8796t);
            y1Var.getProperties().a("thresholds", this.f8797u);
            y1Var.getProperties().a("resistance", this.f8798v);
            y1Var.getProperties().a("velocityThreshold", h.e(this.f8799w));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float f(float f6, float f7, Set<Float> set, Function2<? super Float, ? super Float, Float> function2, float f8, float f9) {
        List<Float> listG = g(f6, set);
        int size = listG.size();
        if (size == 0) {
            return f7;
        }
        if (size == 1) {
            return listG.get(0).floatValue();
        }
        float fFloatValue = listG.get(0).floatValue();
        float fFloatValue2 = listG.get(1).floatValue();
        return (f7 > f6 ? f8 > (-f9) && f6 > ((Number) function2.invoke(Float.valueOf(fFloatValue2), Float.valueOf(fFloatValue))).floatValue() : f8 >= f9 || f6 >= ((Number) function2.invoke(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2))).floatValue()) ? fFloatValue2 : fFloatValue;
    }

    private static final List<Float> g(float f6, Set<Float> set) {
        Object obj;
        Set<Float> set2 = set;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : set2) {
            if (((Number) obj2).floatValue() <= ((double) f6) + 0.001d) {
                arrayList.add(obj2);
            }
        }
        Object obj3 = null;
        int i6 = 1;
        if (!arrayList.isEmpty()) {
            obj = arrayList.get(0);
            float fFloatValue = ((Number) obj).floatValue();
            int lastIndex = CollectionsKt.getLastIndex(arrayList);
            if (1 <= lastIndex) {
                int i7 = 1;
                while (true) {
                    Object obj4 = arrayList.get(i7);
                    float fFloatValue2 = ((Number) obj4).floatValue();
                    if (Float.compare(fFloatValue, fFloatValue2) < 0) {
                        obj = obj4;
                        fFloatValue = fFloatValue2;
                    }
                    if (i7 == lastIndex) {
                        break;
                    }
                    i7++;
                }
            }
        } else {
            obj = null;
        }
        Float f7 = (Float) obj;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj5 : set2) {
            if (((Number) obj5).floatValue() >= ((double) f6) - 0.001d) {
                arrayList2.add(obj5);
            }
        }
        if (!arrayList2.isEmpty()) {
            Object obj6 = arrayList2.get(0);
            float fFloatValue3 = ((Number) obj6).floatValue();
            int lastIndex2 = CollectionsKt.getLastIndex(arrayList2);
            if (1 <= lastIndex2) {
                while (true) {
                    Object obj7 = arrayList2.get(i6);
                    float fFloatValue4 = ((Number) obj7).floatValue();
                    if (Float.compare(fFloatValue3, fFloatValue4) > 0) {
                        obj6 = obj7;
                        fFloatValue3 = fFloatValue4;
                    }
                    if (i6 == lastIndex2) {
                        break;
                    }
                    i6++;
                }
            }
            obj3 = obj6;
        }
        Float f8 = (Float) obj3;
        if (f7 == null) {
            return CollectionsKt.listOfNotNull(f8);
        }
        if (f8 != null && !Intrinsics.areEqual(f7, f8)) {
            return CollectionsKt.listOf(new Float[]{f7, f8});
        }
        return CollectionsKt.listOf(f7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> Float h(Map<Float, ? extends T> map, T t5) {
        T next;
        Iterator<T> it = map.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Map.Entry) next).getValue(), t5));
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (Float) entry.getKey();
        }
        return null;
    }

    @Deprecated(message = "Material's Swipeable has been replaced by Foundation's AnchoredDraggable APIs. Please see developer.android.com for an overview of the changes and a migration guide.")
    @NotNull
    public static final <T> h8<T> i(@NotNull final T t5, @Nullable final k<Float> kVar, @Nullable final Function1<? super T, Boolean> function1, @Nullable m mVar, int i6, int i7) {
        if ((i7 & 2) != 0) {
            kVar = w7.f10054a.a();
        }
        if ((i7 & 4) != 0) {
            Object objN = mVar.N();
            if (objN == m.INSTANCE.a()) {
                objN = new Function1() { // from class: c1.x7
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(b8.j(obj));
                    }
                };
                mVar.G(objN);
            }
            function1 = (Function1) objN;
        }
        if (w.P()) {
            w.Y(-1237755169, i6, -1, "androidx.compose.material.rememberSwipeableState (Swipeable.kt:466)");
        }
        Object[] objArr = new Object[0];
        z<h8<T>, T> zVarC = h8.f9077q.c(kVar, function1);
        boolean z5 = true;
        boolean zP = ((((i6 & 14) ^ 6) > 4 && mVar.P(t5)) || (i6 & 6) == 4) | mVar.P(kVar);
        if ((((i6 & 896) ^ 384) <= 256 || !mVar.changed(function1)) && (i6 & 384) != 256) {
            z5 = false;
        }
        boolean z6 = zP | z5;
        Object objN2 = mVar.N();
        if (z6 || objN2 == m.INSTANCE.a()) {
            objN2 = new kotlin.jvm.functions.Function0() { // from class: c1.y7
                public final Object invoke() {
                    return b8.k(t5, kVar, function1);
                }
            };
            mVar.G(objN2);
        }
        h8<T> h8Var = (h8) x1.h.i(objArr, zVarC, (kotlin.jvm.functions.Function0) objN2, mVar, 0);
        if (w.P()) {
            w.X();
        }
        return h8Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j(Object obj) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h8 k(Object obj, k kVar, Function1 function1) {
        return new h8(obj, kVar, function1);
    }

    @Deprecated(message = "Material's Swipeable has been replaced by Foundation's AnchoredDraggable APIs. Please see developer.android.com for an overview of the changes and a migration guide.")
    @NotNull
    public static final <T> e l(@NotNull e eVar, @NotNull h8<T> h8Var, @NotNull Map<Float, ? extends T> map, @NotNull j1 j1Var, boolean z5, boolean z6, @Nullable f0.m mVar, @NotNull Function2<? super T, ? super T, ? extends pa> function2, @Nullable ResistanceConfig resistanceConfig, float f6) {
        return c.b(eVar, w1.b() ? new b(h8Var, map, j1Var, z5, z6, mVar, function2, resistanceConfig, f6) : w1.a(), new a(map, h8Var, resistanceConfig, function2, f6, j1Var, z5, mVar, z6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FixedThreshold n(Object obj, Object obj2) {
        return new FixedThreshold(h.h(56), null);
    }
}
