package p004w5;

import androidx.recyclerview.widget.RecyclerView;
import androidx.security.crypto.MasterKey;
import androidx.view.b0;
import androidx.view.e0;
import androidx.view.u;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.j4;
import n1.m;
import n1.v0;
import n1.v4;
import n1.w;
import n1.w0;
import n1.w3;
import n1.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001aF\u0010\u0011\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a8\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\r2\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a<\u0010\u0018\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\f¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a8\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00162\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\f¢\u0006\u0002\b\u000fH\u0003¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001d²\u0006\u0012\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/lifecycle/u$a;", "event", "Landroidx/lifecycle/e0;", "lifecycleOwner", "Lkotlin/Function0;", ResidentOffersDataFactory.EMPTY_STRING, "onEvent", "l", "(Landroidx/lifecycle/u$a;Landroidx/lifecycle/e0;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", ResidentOffersDataFactory.EMPTY_STRING, "key1", "key2", "Lkotlin/Function1;", "Lw5/p;", "Lw5/q;", "Lkotlin/ExtensionFunctionType;", "effects", "w", "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/e0;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "scope", "y", "(Landroidx/lifecycle/e0;Lw5/p;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "Lw5/o;", "Lw5/n;", "q", "(Ljava/lang/Object;Landroidx/lifecycle/e0;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "s", "(Landroidx/lifecycle/e0;Lw5/o;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "currentOnEvent", "lifecycle-runtime-compose"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLifecycleEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,719:1\n75#2:720\n75#2:727\n75#2:734\n75#2:741\n75#2:748\n75#2:759\n75#2:766\n75#2:773\n75#2:780\n75#2:787\n75#2:798\n1282#3,6:721\n1282#3,6:728\n1282#3,6:735\n1282#3,6:742\n1282#3,6:753\n1282#3,6:760\n1282#3,6:767\n1282#3,6:774\n1282#3,6:781\n1282#3,6:792\n1282#3,6:799\n85#4,4:749\n85#4,4:788\n85#5:805\n66#6,5:806\n66#6,5:811\n66#6,5:817\n1#7:816\n*S KotlinDebug\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt\n*L\n54#1:720\n128#1:727\n186#1:734\n249#1:741\n307#1:748\n332#1:759\n446#1:766\n505#1:773\n569#1:780\n628#1:787\n655#1:798\n67#1:721,6\n132#1:728,6\n190#1:735,6\n253#1:742,6\n311#1:753,6\n342#1:760,6\n450#1:767,6\n509#1:774,6\n573#1:781,6\n632#1:792,6\n665#1:799,6\n311#1:749,4\n632#1:788,4\n66#1:805\n76#1:806,5\n357#1:811,5\n680#1:817,5\n*E\n"})
public final class m {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"w5/m$a", "Ln1/v0;", ResidentOffersDataFactory.EMPTY_STRING, "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt\n*L\n1#1,69:1\n76#2:70\n*E\n"})
    public static final class a implements v0 {
        final /* synthetic */ e0 a;
        final /* synthetic */ b0 b;

        public a(e0 e0Var, b0 b0Var) {
            this.a = e0Var;
            this.b = b0Var;
        }

        public void dispose() {
            this.a.getLifecycle().d(this.b);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"w5/m$b", "Ln1/v0;", ResidentOffersDataFactory.EMPTY_STRING, "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt\n*L\n1#1,69:1\n681#2,3:70\n*E\n"})
    public static final class b implements v0 {
        final /* synthetic */ e0 a;
        final /* synthetic */ b0 b;
        final /* synthetic */ Ref.ObjectRef c;

        public b(e0 e0Var, b0 b0Var, Ref.ObjectRef objectRef) {
            this.a = e0Var;
            this.b = b0Var;
            this.c = objectRef;
        }

        public void dispose() {
            this.a.getLifecycle().d(this.b);
            n nVar = (n) this.c.element;
            if (nVar != null) {
                nVar.a();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"w5/m$c", "Ln1/v0;", ResidentOffersDataFactory.EMPTY_STRING, "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt\n*L\n1#1,69:1\n358#2,3:70\n*E\n"})
    public static final class c implements v0 {
        final /* synthetic */ e0 a;
        final /* synthetic */ b0 b;
        final /* synthetic */ Ref.ObjectRef c;

        public c(e0 e0Var, b0 b0Var, Ref.ObjectRef objectRef) {
            this.a = e0Var;
            this.b = b0Var;
            this.c = objectRef;
        }

        public void dispose() {
            this.a.getLifecycle().d(this.b);
            q qVar = (q) this.c.element;
            if (qVar != null) {
                qVar.a();
            }
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[u.a.values().length];
            try {
                iArr[u.a.ON_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[u.a.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[u.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[u.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(p pVar, Ref.ObjectRef objectRef, Function1 function1, e0 e0Var, u.a aVar) {
        int i = d.a[aVar.ordinal()];
        if (i == 1) {
            objectRef.element = function1.invoke(pVar);
        } else {
            if (i != 2) {
                return;
            }
            q qVar = (q) objectRef.element;
            if (qVar != null) {
                qVar.a();
            }
            objectRef.element = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(e0 e0Var, p pVar, Function1 function1, int i, n1.m mVar, int i2) {
        y(e0Var, pVar, function1, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void l(@NotNull final u.a aVar, @Nullable final e0 e0Var, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        n1.m mVarA = mVar.A(-709389590);
        if ((i & 6) == 0) {
            i3 = (mVarA.w(aVar.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ((i2 & 2) == 0 && mVarA.P(e0Var)) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0 && !mVarA.p()) {
                mVarA.n();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
            } else if ((i2 & 2) != 0) {
                e0Var = (e0) mVarA.l(w2.c());
                i3 &= -113;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(-709389590, i3, -1, "androidx.lifecycle.compose.LifecycleEventEffect (LifecycleEffect.kt:55)");
            }
            if (aVar == u.a.ON_DESTROY) {
                throw new IllegalArgumentException("LifecycleEventEffect cannot be used to listen for Lifecycle.Event.ON_DESTROY, since Compose disposes of the composition before ON_DESTROY observers are invoked.");
            }
            final v4 v4VarO = j4.o(function0, mVarA, (i3 >> 6) & 14);
            boolean zChanged = mVarA.changed(v4VarO) | ((i3 & 14) == 4) | mVarA.P(e0Var);
            Object objN = mVarA.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: w5.h
                    public final Object invoke(Object obj) {
                        return m.n(e0Var, aVar, v4VarO, (w0) obj);
                    }
                };
                mVarA.G(objN);
            }
            z0.c(e0Var, (Function1) objN, mVarA, (i3 >> 3) & 14);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        final e0 e0Var2 = e0Var;
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: w5.i
                public final Object invoke(Object obj, Object obj2) {
                    return m.p(aVar, e0Var2, function0, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Function0<Unit> m(v4<? extends Function0<Unit>> v4Var) {
        return (Function0) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v0 n(e0 e0Var, final u.a aVar, final v4 v4Var, w0 w0Var) {
        b0 b0Var = new b0() { // from class: w5.j
            @Override // androidx.view.b0
            public final void onStateChanged(e0 e0Var2, u.a aVar2) {
                m.o(aVar, v4Var, e0Var2, aVar2);
            }
        };
        e0Var.getLifecycle().a(b0Var);
        return new a(e0Var, b0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(u.a aVar, v4 v4Var, e0 e0Var, u.a aVar2) {
        if (aVar2 == aVar) {
            m(v4Var).invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(u.a aVar, e0 e0Var, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        l(aVar, e0Var, function0, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void q(@Nullable final Object obj, @Nullable e0 e0Var, @NotNull final Function1<? super o, ? extends n> function1, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        n1.m mVarA = mVar.A(1220373486);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(obj) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ((i2 & 2) == 0 && mVarA.P(e0Var)) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0 && !mVarA.p()) {
                mVarA.n();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
            } else if ((i2 & 2) != 0) {
                e0Var = (e0) mVarA.l(w2.c());
                i3 &= -113;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(1220373486, i3, -1, "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:447)");
            }
            boolean zChanged = mVarA.changed(obj) | mVarA.changed(e0Var);
            Object objN = mVarA.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new o(e0Var.getLifecycle());
                mVarA.G(objN);
            }
            s(e0Var, (o) objN, function1, mVarA, ((i3 >> 3) & 14) | (i3 & 896));
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        final e0 e0Var2 = e0Var;
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: w5.b
                public final Object invoke(Object obj2, Object obj3) {
                    return m.r(obj, e0Var2, function1, i, i2, (m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(Object obj, e0 e0Var, Function1 function1, int i, int i2, n1.m mVar, int i3) {
        q(obj, e0Var, function1, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void s(final e0 e0Var, final o oVar, final Function1<? super o, ? extends n> function1, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(912823238);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(e0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(oVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(function1) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (w.P()) {
                w.Y(912823238, i2, -1, "androidx.lifecycle.compose.LifecycleResumeEffectImpl (LifecycleEffect.kt:663)");
            }
            boolean zP = mVarA.P(oVar) | ((i2 & 896) == 256) | mVarA.P(e0Var);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: w5.d
                    public final Object invoke(Object obj) {
                        return m.t(e0Var, oVar, function1, (w0) obj);
                    }
                };
                mVarA.G(objN);
            }
            z0.b(e0Var, oVar, (Function1) objN, mVarA, i2 & 126);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: w5.e
                public final Object invoke(Object obj, Object obj2) {
                    return m.v(e0Var, oVar, function1, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v0 t(e0 e0Var, final o oVar, final Function1 function1, w0 w0Var) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        b0 b0Var = new b0() { // from class: w5.f
            @Override // androidx.view.b0
            public final void onStateChanged(e0 e0Var2, u.a aVar) {
                m.u(oVar, objectRef, function1, e0Var2, aVar);
            }
        };
        e0Var.getLifecycle().a(b0Var);
        return new b(e0Var, b0Var, objectRef);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(o oVar, Ref.ObjectRef objectRef, Function1 function1, e0 e0Var, u.a aVar) {
        int i = d.a[aVar.ordinal()];
        if (i == 3) {
            objectRef.element = function1.invoke(oVar);
        } else {
            if (i != 4) {
                return;
            }
            n nVar = (n) objectRef.element;
            if (nVar != null) {
                nVar.a();
            }
            objectRef.element = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(e0 e0Var, o oVar, Function1 function1, int i, n1.m mVar, int i2) {
        s(e0Var, oVar, function1, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void w(@Nullable final Object obj, @Nullable final Object obj2, @Nullable e0 e0Var, @NotNull final Function1<? super p, ? extends q> function1, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        n1.m mVarA = mVar.A(696924721);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(obj) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(obj2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ((i2 & 4) == 0 && mVarA.P(e0Var)) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function1) ? RecyclerView.n.FLAG_MOVED : 1024;
        }
        if (mVarA.e((i3 & 1171) != 1170, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0 && !mVarA.p()) {
                mVarA.n();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            } else if ((i2 & 4) != 0) {
                e0Var = (e0) mVarA.l(w2.c());
                i3 &= -897;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(696924721, i3, -1, "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:187)");
            }
            boolean zChanged = mVarA.changed(obj) | mVarA.changed(obj2) | mVarA.changed(e0Var);
            Object objN = mVarA.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new p(e0Var.getLifecycle());
                mVarA.G(objN);
            }
            y(e0Var, (p) objN, function1, mVarA, ((i3 >> 6) & 14) | ((i3 >> 3) & 896));
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        final e0 e0Var2 = e0Var;
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: w5.g
                public final Object invoke(Object obj3, Object obj4) {
                    return m.x(obj, obj2, e0Var2, function1, i, i2, (m) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(Object obj, Object obj2, e0 e0Var, Function1 function1, int i, int i2, n1.m mVar, int i3) {
        w(obj, obj2, e0Var, function1, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void y(final e0 e0Var, final p pVar, final Function1<? super p, ? extends q> function1, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(228371534);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(e0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(pVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(function1) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (w.P()) {
                w.Y(228371534, i2, -1, "androidx.lifecycle.compose.LifecycleStartEffectImpl (LifecycleEffect.kt:340)");
            }
            boolean zP = mVarA.P(pVar) | ((i2 & 896) == 256) | mVarA.P(e0Var);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: w5.k
                    public final Object invoke(Object obj) {
                        return m.z(e0Var, pVar, function1, (w0) obj);
                    }
                };
                mVarA.G(objN);
            }
            z0.b(e0Var, pVar, (Function1) objN, mVarA, i2 & 126);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: w5.l
                public final Object invoke(Object obj, Object obj2) {
                    return m.B(e0Var, pVar, function1, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v0 z(e0 e0Var, final p pVar, final Function1 function1, w0 w0Var) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        b0 b0Var = new b0() { // from class: w5.c
            @Override // androidx.view.b0
            public final void onStateChanged(e0 e0Var2, u.a aVar) {
                m.A(pVar, objectRef, function1, e0Var2, aVar);
            }
        };
        e0Var.getLifecycle().a(b0Var);
        return new c(e0Var, b0Var, objectRef);
    }
}
