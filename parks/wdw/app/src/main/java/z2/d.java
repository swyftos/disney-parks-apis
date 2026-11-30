package z2;

import android.graphics.Canvas;
import androidx.compose.ui.graphics.BlockGraphicsLayerModifier;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.d3;
import androidx.compose.ui.platform.v1;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import d0.j1;
import f2.h;
import g3.a0;
import g3.o;
import g3.p;
import g3.v;
import g3.w;
import h2.g;
import j2.f;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001ni.w2;
import x2.h0;
import x2.s;
import x3.n;
import x3.r;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nComposeUiNodeExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeUiNodeExt.kt\ncom/contentsquare/android/compose/utils/ComposeUiNodeImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 6 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,402:1\n1855#2,2:403\n766#2:405\n857#2,2:406\n1549#2:408\n1620#2,3:409\n1045#2:412\n712#3,6:413\n1161#4,2:419\n146#5:421\n146#5:422\n658#6:423\n739#6,4:424\n658#6:428\n739#6,4:429\n*S KotlinDebug\n*F\n+ 1 ComposeUiNodeExt.kt\ncom/contentsquare/android/compose/utils/ComposeUiNodeImpl\n*L\n141#1:403,2\n228#1:405\n228#1:406,2\n229#1:408\n229#1:409,3\n231#1:412\n250#1:413,6\n320#1:419,2\n321#1:421\n329#1:422\n356#1:423\n356#1:424,4\n373#1:428\n373#1:429,4\n*E\n"})
public final class d implements h2.d {

    @NotNull
    public static final cj.c d;

    @NotNull
    public static final z2.b e;

    @Nullable
    public static final Class<?> f;

    @Nullable
    public static final Class<?> g;

    @Nullable
    public static final Function2<j0, c0, Object> h;

    @NotNull
    public final j0 a;

    @NotNull
    public final Lazy b;

    @NotNull
    public final j0 c;

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0014\u0010\r\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\tR\u0014\u0010\u000f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\tR\u0014\u0010\u0011\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\tR\u0014\u0010\u0012\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\tR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018RH\u0010 \u001a6\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010%\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0018¨\u0006&"}, d2 = {"Loi/d$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "ID_DRAW_KIND", "I", ResidentOffersDataFactory.EMPTY_STRING, "NAME_BACKWARDS_COMPAT_NODE", "Ljava/lang/String;", "NAME_LAYOUT_ID", "NAME_LAYOUT_IN_SCROLL", "NAME_OFFSET", "NAME_SCROLLABLE", "NAME_SCROLLING_CONTAINER", "PARAM_IS_VERTICAL", "PARAM_OFFSET", "PARAM_ORIENTATION", "PARAM_STATE", "Loi/b;", "bgNodeGetter", "Loi/b;", "Ljava/lang/Class;", "blockGraphicsLayerModifier", "Ljava/lang/Class;", "Lkotlin/Function2;", "Lz2/j0;", "Lkotlin/ParameterName;", "name", "node", "Landroidx/compose/ui/graphics/c0;", "canvas", "drawNode", "Lkotlin/jvm/functions/Function2;", "Lcj/c;", "logger", "Lcj/c;", "simpleGraphicsLayerModifierClass", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends Lambda implements Function2<j0, c0, Object> {
        public final /* synthetic */ Method l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Method method) {
            super(2);
            this.l = method;
        }

        public final Object invoke(Object obj, Object obj2) {
            j0 j0Var = (j0) obj;
            c0 c0Var = (c0) obj2;
            Intrinsics.checkNotNullParameter(j0Var, "node");
            Intrinsics.checkNotNullParameter(c0Var, "canvas");
            return this.l.invoke(j0Var, c0Var);
        }
    }

    public static final class c extends Lambda implements Function2<j0, c0, Object> {
        public final /* synthetic */ Method l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Method method) {
            super(2);
            this.l = method;
        }

        public final Object invoke(Object obj, Object obj2) {
            j0 j0Var = (j0) obj;
            c0 c0Var = (c0) obj2;
            Intrinsics.checkNotNullParameter(j0Var, "node");
            Intrinsics.checkNotNullParameter(c0Var, "canvas");
            return this.l.invoke(j0Var, c0Var, null);
        }
    }

    /* JADX INFO: renamed from: oi.d$d, reason: collision with other inner class name */
    @SourceDebugExtension({"SMAP\nComposeUiNodeExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeUiNodeExt.kt\ncom/contentsquare/android/compose/utils/ComposeUiNodeImpl$semanticsNode$2\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 4 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,402:1\n76#2:403\n758#3:404\n689#3,8:405\n712#3,3:413\n697#3,2:416\n690#3:418\n759#3:424\n691#3,11:463\n715#3,3:474\n702#3:477\n692#3:478\n761#3:479\n383#4,5:419\n388#4:425\n393#4,2:427\n395#4,8:432\n403#4,9:443\n412#4,8:455\n261#5:426\n234#6,3:429\n237#6,3:452\n1182#7:440\n1161#7,2:441\n1#8:480\n*S KotlinDebug\n*F\n+ 1 ComposeUiNodeExt.kt\ncom/contentsquare/android/compose/utils/ComposeUiNodeImpl$semanticsNode$2\n*L\n192#1:403\n192#1:404\n192#1:405,8\n192#1:413,3\n192#1:416,2\n192#1:418\n192#1:424\n192#1:463,11\n192#1:474,3\n192#1:477\n192#1:478\n192#1:479\n192#1:419,5\n192#1:425\n192#1:427,2\n192#1:432,8\n192#1:443,9\n192#1:455,8\n192#1:426\n192#1:429,3\n192#1:452,3\n192#1:440\n192#1:441,2\n*E\n"})
    public static final class C0279d extends Lambda implements Function0<v> {
        public C0279d() {
            super(0);
        }

        public final Object invoke() {
            androidx.compose.ui.e.c cVarB;
            d1 d1VarT0 = d.this.a.t0();
            int iA = h1.a(8);
            if ((d1.c(d1VarT0) & iA) == 0) {
                cVarB = null;
                break;
            }
            androidx.compose.ui.e.c cVarK = d1VarT0.k();
            loop0: while (true) {
                if (cVarK != null) {
                    if ((cVarK.n2() & iA) != 0) {
                        cVarB = cVarK;
                        p1.c cVar = null;
                        while (cVarB != null) {
                            if (cVarB instanceof c2) {
                                break loop0;
                            }
                            if ((cVarB.n2() & iA) != 0 && (cVarB instanceof m)) {
                                int i = 0;
                                for (androidx.compose.ui.e.c cVarN2 = ((m) cVarB).N2(); cVarN2 != null; cVarN2 = cVarN2.j2()) {
                                    if ((cVarN2.n2() & iA) != 0) {
                                        i++;
                                        if (i == 1) {
                                            cVarB = cVarN2;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new p1.c(new androidx.compose.ui.e.c[16], 0);
                                            }
                                            if (cVarB != null) {
                                                cVar.d(cVarB);
                                                cVarB = null;
                                            }
                                            cVar.d(cVarN2);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            cVarB = k.b(cVar);
                        }
                    }
                    if ((cVarK.i2() & iA) != 0) {
                        cVarK = cVarK.j2();
                    }
                }
                cVarB = null;
                break;
            }
            c2 c2Var = (c2) cVarB;
            if ((c2Var != null ? c2Var.getNode() : null) != null) {
                return w.a(d.this.a, false);
            }
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", ResidentOffersDataFactory.EMPTY_STRING, "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 ComposeUiNodeExt.kt\ncom/contentsquare/android/compose/utils/ComposeUiNodeImpl\n*L\n1#1,328:1\n231#2:329\n*E\n"})
    public static final class e<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Float.valueOf(((h2.d) t).getBounds().l()), Float.valueOf(((h2.d) t2).getBounds().l()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object obj;
        Object obj2;
        Object obj3;
        new a(0 == true ? 1 : 0);
        d = new cj.c("ComposeUiNodeImpl");
        e = new z2.b();
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(Class.forName("androidx.compose.ui.graphics.SimpleGraphicsLayerModifier"));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            d.i(th3, "Class not loaded.");
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        f = (Class) obj;
        try {
            int i = BlockGraphicsLayerModifier.c;
            obj2 = Result.constructor-impl(BlockGraphicsLayerModifier.class);
        } catch (Throwable th4) {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th4));
        }
        Throwable th5 = Result.exceptionOrNull-impl(obj2);
        if (th5 != null) {
            d.i(th5, "Class not loaded.");
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        g = (Class) obj2;
        try {
            Method declaredMethod = j0.class.getDeclaredMethod("draw$ui_release", c0.class);
            d.f("Method LayoutNode.draw(canvas) found.");
            obj3 = Result.constructor-impl(new b(declaredMethod));
        } catch (Throwable th6) {
            Result.Companion companion4 = Result.Companion;
            obj3 = Result.constructor-impl(ResultKt.createFailure(th6));
        }
        if (Result.exceptionOrNull-impl(obj3) != null) {
            try {
                k2.c.a aVar = k2.c.y;
                Method method = j0.class.getMethod("draw$ui_release", c0.class, k2.c.class);
                d.f("Method LayoutNode.draw(canvas, graphicsLayer) found.");
                obj3 = Result.constructor-impl(new c(method));
            } catch (Throwable th7) {
                Result.Companion companion5 = Result.Companion;
                obj3 = Result.constructor-impl(ResultKt.createFailure(th7));
            }
        }
        Throwable th8 = Result.exceptionOrNull-impl(obj3);
        if (th8 != null) {
            d.i(th8, "Method LayoutNode.draw(...) not found.");
        }
        h = (Function2) (Result.isFailure-impl(obj3) ? null : obj3);
    }

    public d(j0 j0Var) {
        Intrinsics.checkNotNullParameter(j0Var, "node");
        this.a = j0Var;
        this.b = LazyKt.lazy(new C0279d());
        this.c = j0Var;
    }

    public static Float p(z0 z0Var, String str) {
        try {
            Field declaredField = z0Var.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            return Float.valueOf(declaredField.getFloat(z0Var));
        } catch (IllegalAccessException | IllegalArgumentException | NoSuchFieldException unused) {
            return null;
        }
    }

    @Override // h2.d
    @Nullable
    public final Boolean a() {
        Boolean bool;
        o oVarP;
        o oVarP2;
        v vVar = (v) this.b.getValue();
        if (vVar == null || (oVarP2 = vVar.p()) == null || (bool = (Boolean) p.a(oVarP2, p001ni.a.a.a())) == null) {
            bool = (Boolean) this.a.R().b(w2.a());
        }
        if (bool != null) {
            return bool;
        }
        v vVar2 = (v) this.b.getValue();
        if (vVar2 == null || (oVarP = vVar2.p()) == null || !oVarP.g(a0.a.g())) {
            return null;
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d3 A[SYNTHETIC] */
    @Override // h2.d
    @Nullable
    public final Integer b() {
        androidx.compose.ui.e.c cVarN2;
        androidx.compose.ui.graphics.a0 a0VarD;
        float fC;
        Class<?> cls;
        Class<?> cls2;
        long jI = i0.b.i();
        r rVarB = null;
        for (androidx.compose.ui.e.c cVarK = this.a.t0().k(); cVarK != null; cVarK = cVarK.j2()) {
            if (!(cVarK instanceof m) || (cVarN2 = ((m) cVarK).N2()) == null) {
                cVarN2 = cVarK;
            }
            if (rVarB == null) {
                f1 f1VarK2 = cVarN2.k2();
                rVarB = f1VarK2 != null ? r.b(f1VarK2.a()) : null;
            }
            boolean z = true;
            if (!(cVarN2 instanceof t) && (((cls = f) == null || !cls.isInstance(cVarN2)) && ((cls2 = g) == null || !cls2.isInstance(cVarN2)))) {
                z = false;
            }
            z2.b bVar = e;
            boolean zB = bVar.b(cVarN2);
            if (!z || zB) {
                if (zB) {
                    long jE = bVar.e(cVarN2);
                    x1 x1VarF = bVar.f(cVarN2);
                    a0VarD = bVar.d(cVarN2);
                    fC = bVar.c(cVarN2);
                    if (fC == 0.0f && (a0VarD != null || i0.t(jE) != 0.0f)) {
                        if (a0VarD != null && i0.t(jE) > 0.0f && fC > 0.0f && Intrinsics.areEqual(x1VarF, q1.a()) && i0.s(jI, i0.b.i())) {
                            f1 f1VarK3 = cVarN2.k2();
                            r rVarB2 = f1VarK3 != null ? r.b(f1VarK3.a()) : null;
                            if (rVarB2 == null || Intrinsics.areEqual(rVarB2, rVarB)) {
                                jI = jE;
                            }
                        }
                    }
                }
            } else if (cVarN2 instanceof z2.c) {
                androidx.compose.ui.e.b bVarN2 = ((z2.c) cVarN2).N2();
                if ((bVarN2 instanceof h) || (bVarN2 instanceof androidx.compose.foundation.layout.q1)) {
                    if (zB) {
                        long jE2 = bVar.e(cVarN2);
                        x1 x1VarF2 = bVar.f(cVarN2);
                        a0VarD = bVar.d(cVarN2);
                        fC = bVar.c(cVarN2);
                        if (fC == 0.0f) {
                            continue;
                        } else if (a0VarD != null) {
                        }
                    }
                }
            }
            return null;
        }
        return Integer.valueOf(k0.j(jI));
    }

    @Override // ti.b
    @Nullable
    public final si.a c() {
        o oVarP;
        v vVar = (v) this.b.getValue();
        if (vVar == null || (oVarP = vVar.p()) == null) {
            return null;
        }
        return (si.a) p.a(oVarP, hi.a.a.a());
    }

    @Override // ti.b
    public final boolean d() {
        return false;
    }

    @Override // h2.d
    @NotNull
    public final List<androidx.compose.ui.e.c> e() {
        d1 d1VarT0 = this.a.t0();
        ArrayList arrayList = new ArrayList();
        for (androidx.compose.ui.e.c cVarK = d1VarT0.k(); cVarK != null; cVarK = cVarK.j2()) {
            arrayList.add(cVarK);
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return ((d) obj).hashCode() == hashCode();
        }
        return super.equals(obj);
    }

    @Override // h2.d
    public final boolean f() {
        o oVarP;
        Boolean bool;
        v vVar = (v) this.b.getValue();
        return (vVar == null || (oVarP = vVar.p()) == null || (bool = (Boolean) p.a(oVarP, n1.a.a.a())) == null) ? ((Boolean) this.a.R().b(n1.w2.a())).booleanValue() : bool.booleanValue();
    }

    @Override // h2.d
    @Nullable
    public final v g() {
        return (v) this.b.getValue();
    }

    @Override // h2.d
    @NotNull
    public final g getBounds() {
        x2.r rVarP;
        if (!this.a.t()) {
            return new g(0.0f, 0.0f, 0.0f, 0.0f);
        }
        h0 h0Var = (h0) CollectionsKt.firstOrNull(this.a.x());
        if (h0Var == null || (rVarP = h0Var.a()) == null) {
            rVarP = this.a.p();
        }
        return h2.h.c(s.f(rVarP), x3.s.d(rVarP.a()));
    }

    @Override // h2.d, ti.b
    @NotNull
    public final List<h2.d> getChildren() {
        List listQ = this.a.Q();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQ) {
            j0 j0Var = (j0) obj;
            if (j0Var.v() && j0Var.t()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(j0.a((j0) it.next()));
        }
        return CollectionsKt.sortedWith(arrayList2, new e());
    }

    @Override // h2.d
    public final float h() {
        Float fP;
        Iterator it = this.a.x().iterator();
        float fFloatValue = 0.0f;
        while (it.hasNext()) {
            z0 z0VarB = ((h0) it.next()).b();
            if ((z0VarB instanceof z0) && (fP = p(z0VarB, "zIndex")) != null) {
                fFloatValue = fP.floatValue();
            }
        }
        return fFloatValue;
    }

    public final int hashCode() {
        j0 j0Var = this.a;
        if (j0Var != null) {
            return j0Var.hashCode();
        }
        return 0;
    }

    @Override // h2.d
    @NotNull
    public final g i() {
        return s.a(this.a.p());
    }

    @Override // h2.d
    public final boolean isVisible() {
        return !getBounds().q();
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:47:0x010a A[LOOP:1: B:45:0x0104->B:47:0x010a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x0133  */
    /* JADX WARN: Code duplicated, block: B:52:0x013d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0140  */
    /* JADX WARN: Code duplicated, block: B:55:0x0143  */
    /* JADX WARN: Code duplicated, block: B:56:0x0148  */
    /* JADX WARN: Code duplicated, block: B:58:0x0152  */
    /* JADX WARN: Code duplicated, block: B:59:0x0154  */
    /* JADX WARN: Code duplicated, block: B:62:0x0160  */
    /* JADX WARN: Code duplicated, block: B:63:0x0163  */
    /* JADX WARN: Code duplicated, block: B:65:0x0166  */
    /* JADX WARN: Code duplicated, block: B:67:0x016d  */
    /* JADX WARN: Code duplicated, block: B:68:0x016f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // h2.d
    @NotNull
    public final z2.e j() {
        Float fP;
        String strE;
        LinkedHashMap linkedHashMap;
        boolean zBooleanValue;
        Object obj;
        androidx.compose.foundation.w2 w2Var;
        float fP2;
        Object obj2;
        Boolean bool;
        List<h0> listX = this.a.x();
        x3.d density = this.c.getDensity();
        ArrayList arrayList = new ArrayList();
        float fI = 0.0f;
        float f2 = 0.0f;
        float fJ = 0.0f;
        float fFloatValue = 1.0f;
        String str = null;
        float f3 = 0.0f;
        for (h0 h0Var : listX) {
            arrayList.add(new f(h0Var.b().hashCode(), h0Var));
            z0 z0VarB = h0Var.b();
            v1 v1Var = z0VarB instanceof v1 ? (v1) z0VarB : null;
            if (v1Var != null && (strE = v1Var.e()) != null) {
                switch (strE.hashCode()) {
                    case -1681215988:
                        if (strE.equals("scrollingContainer")) {
                            Sequence<d3> sequenceC = v1Var.c();
                            linkedHashMap = new LinkedHashMap();
                            for (d3 d3Var : sequenceC) {
                                Pair pair = TuplesKt.to(d3Var.a(), d3Var.b());
                                linkedHashMap.put(pair.getFirst(), pair.getSecond());
                            }
                            if (Intrinsics.areEqual(v1Var.e(), "layoutInScroll")) {
                                obj2 = linkedHashMap.get("isVertical");
                                if (obj2 instanceof Boolean) {
                                    bool = (Boolean) obj2;
                                } else {
                                    bool = null;
                                }
                                if (bool != null) {
                                    zBooleanValue = bool.booleanValue();
                                } else {
                                    zBooleanValue = false;
                                }
                            } else if (linkedHashMap.get("orientation") == j1.Vertical) {
                                zBooleanValue = true;
                            } else {
                                zBooleanValue = false;
                            }
                            obj = linkedHashMap.get(com.disney.wdpro.analytics.f.KEY_TRACK_STATE);
                            if (obj instanceof androidx.compose.foundation.w2) {
                                w2Var = (androidx.compose.foundation.w2) obj;
                            } else {
                                w2Var = null;
                            }
                            if (w2Var != null) {
                                fP2 = w2Var.p();
                                if (zBooleanValue) {
                                    f2 = fP2;
                                } else {
                                    f3 = fP2;
                                }
                            }
                        }
                        break;
                    case -1655159396:
                        if (strE.equals("layoutInScroll")) {
                            Sequence<d3> sequenceC2 = v1Var.c();
                            linkedHashMap = new LinkedHashMap();
                            while (r2.hasNext()) {
                                Pair pair2 = TuplesKt.to(d3Var.a(), d3Var.b());
                                linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
                            }
                            if (Intrinsics.areEqual(v1Var.e(), "layoutInScroll")) {
                                obj2 = linkedHashMap.get("isVertical");
                                if (obj2 instanceof Boolean) {
                                    bool = (Boolean) obj2;
                                } else {
                                    bool = null;
                                }
                                if (bool != null) {
                                    zBooleanValue = bool.booleanValue();
                                } else {
                                    zBooleanValue = false;
                                }
                            } else if (linkedHashMap.get("orientation") == j1.Vertical) {
                                zBooleanValue = true;
                            } else {
                                zBooleanValue = false;
                            }
                            obj = linkedHashMap.get(com.disney.wdpro.analytics.f.KEY_TRACK_STATE);
                            if (obj instanceof androidx.compose.foundation.w2) {
                                w2Var = (androidx.compose.foundation.w2) obj;
                            } else {
                                w2Var = null;
                            }
                            if (w2Var != null) {
                                fP2 = w2Var.p();
                                if (zBooleanValue) {
                                    f2 = fP2;
                                } else {
                                    f3 = fP2;
                                }
                            }
                        }
                        break;
                    case -1291263515:
                        if (strE.equals("layoutId")) {
                            Object objA = v1Var.a();
                            str = objA instanceof String ? (String) objA : null;
                        }
                        break;
                    case -1019779949:
                        if (strE.equals("offset")) {
                            Sequence<d3> sequenceC3 = v1Var.c();
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            for (d3 d3Var2 : sequenceC3) {
                                Pair pair3 = TuplesKt.to(d3Var2.a(), d3Var2.b());
                                linkedHashMap2.put(pair3.getFirst(), pair3.getSecond());
                            }
                            Object obj3 = linkedHashMap2.get("offset");
                            Function1 function1 = TypeIntrinsics.isFunctionOfArity(obj3, 1) ? (Function1) obj3 : null;
                            if (function1 != null) {
                                long jO = ((n) function1.invoke(density)).o();
                                fI = n.i(jO);
                                fJ = n.j(jO);
                            }
                        }
                        break;
                    case 66669991:
                        if (strE.equals("scrollable")) {
                            Sequence<d3> sequenceC4 = v1Var.c();
                            linkedHashMap = new LinkedHashMap();
                            while (r2.hasNext()) {
                                Pair pair4 = TuplesKt.to(d3Var.a(), d3Var.b());
                                linkedHashMap.put(pair4.getFirst(), pair4.getSecond());
                            }
                            if (Intrinsics.areEqual(v1Var.e(), "layoutInScroll")) {
                                obj2 = linkedHashMap.get("isVertical");
                                if (obj2 instanceof Boolean) {
                                    bool = (Boolean) obj2;
                                } else {
                                    bool = null;
                                }
                                if (bool != null) {
                                    zBooleanValue = bool.booleanValue();
                                } else {
                                    zBooleanValue = false;
                                }
                            } else if (linkedHashMap.get("orientation") == j1.Vertical) {
                                zBooleanValue = true;
                            } else {
                                zBooleanValue = false;
                            }
                            obj = linkedHashMap.get(com.disney.wdpro.analytics.f.KEY_TRACK_STATE);
                            if (obj instanceof androidx.compose.foundation.w2) {
                                w2Var = (androidx.compose.foundation.w2) obj;
                            } else {
                                w2Var = null;
                            }
                            if (w2Var != null) {
                                fP2 = w2Var.p();
                                if (zBooleanValue) {
                                    f2 = fP2;
                                } else {
                                    f3 = fP2;
                                }
                            }
                        }
                        break;
                }
            }
            if ((z0VarB instanceof z0) && (fP = p(z0VarB, "alpha")) != null) {
                fFloatValue *= fP.floatValue();
            }
        }
        return new z2.e(str, fFloatValue, h2.f.a(f3, f2), h2.f.a(fI, fJ), arrayList, null);
    }

    @Override // h2.d
    public final boolean k() {
        o oVarP;
        v vVar = (v) this.b.getValue();
        if (vVar == null || (oVarP = vVar.p()) == null) {
            return false;
        }
        return oVarP.g(g3.n.a.l());
    }

    @Override // h2.d
    public final boolean l(Canvas canvas) {
        p1.c cVarH0;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Function2<j0, c0, Object> function2 = h;
        if (function2 == null) {
            return false;
        }
        c0 c0VarB = androidx.compose.ui.graphics.c.b(canvas);
        p1.c cVar = new p1.c(new j0[16], 0);
        cVar.g(cVar.o(), this.a.H0());
        this.a.H0().j();
        try {
            function2.invoke(this.a, c0VarB);
            return true;
        } finally {
            this.a.H0().j();
            cVarH0 = this.a.H0();
            cVarH0.g(cVarH0.o(), cVar);
        }
    }

    @Override // h2.d
    public final float m() {
        return j().getAlpha();
    }

    @Override // h2.d
    @NotNull
    public final x2.v n() {
        return this.c;
    }

    @Override // h2.d
    @NotNull
    public final g o() {
        x2.r rVarA;
        g gVarA;
        h0 h0Var = (h0) CollectionsKt.firstOrNull(this.a.x());
        return (h0Var == null || (rVarA = h0Var.a()) == null || (gVarA = s.a(rVarA)) == null) ? s.a(this.a.p()) : gVarA;
    }
}
