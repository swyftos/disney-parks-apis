package androidx.compose.ui.platform;

import android.content.res.Resources;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import p004d3.AccessibilityAction;
import p004d3.ProgressBarRangeInfo;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a)\u0010\u0004\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a5\u0010\u000f\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a!\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a!\u0010\u001b\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001a\u001a\u0017\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001e\u001a\u00020\u0002*\u00020\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u001d\u001a\u001b\u0010!\u001a\u00020\u0002*\u00020\u00112\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"\u001a\u0013\u0010#\u001a\u00020\u0002*\u00020\u0011H\u0002¢\u0006\u0004\b#\u0010\u001d\u001a!\u0010'\u001a\u00020\u0002*\u0006\u0012\u0002\b\u00030$2\b\u0010&\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b'\u0010(\"\u0018\u0010*\u001a\u00020\u0002*\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u001d¨\u0006+"}, d2 = {"Lw2/j0;", "Lkotlin/Function1;", "", "selector", "p", "(Lw2/j0;Lkotlin/jvm/functions/Function1;)Lw2/j0;", "Landroidx/collection/r;", "Ld3/x;", "currentSemanticsNodes", "Landroidx/collection/h0;", "outputBeforeMap", "outputAfterMap", "Landroid/content/res/Resources;", "resources", "", "w", "(Landroidx/collection/r;Landroidx/collection/h0;Landroidx/collection/h0;Landroid/content/res/Resources;)V", "Ld3/v;", "node", "u", "(Ld3/v;Landroid/content/res/Resources;)Z", "Lg3/e;", "s", "(Ld3/v;)Lg3/e;", "", "r", "(Ld3/v;Landroid/content/res/Resources;)Ljava/lang/String;", "m", "q", "(Ld3/v;)Z", "n", "Ld3/o;", "oldConfig", "v", "(Ld3/v;Ld3/o;)Z", "o", "Ld3/a;", "", "other", "l", "(Ld3/a;Ljava/lang/Object;)Z", "t", "isRtl", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidComposeViewAccessibilityDelegateCompat.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat_androidKt\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3354:1\n65#2,10:3355\n26#3:3365\n1#4:3366\n*S KotlinDebug\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat_androidKt\n*L\n3238#1:3355,10\n3245#1:3365\n*E\n"})
public final class y {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6028a;

        static {
            int[] iArr = new int[f3.a.values().length];
            try {
                iArr[f3.a.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f3.a.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[f3.a.Indeterminate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f6028a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lw2/j0;", "it", "", "a", "(Lw2/j0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function1<w2.j0, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f6029a = new b();

        b() {
            super(1);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX WARN: Code duplicated, block: B:9:0x001a  */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(w2.j0 j0Var) throws KotlinNothingValueException {
            boolean z6;
            p004d3.o oVarB = j0Var.b();
            if (oVarB != null) {
                z6 = oVarB.getIsMergingSemanticsOfDescendants() && oVarB.f(p004d3.a0.f11719a.g());
            }
            return Boolean.valueOf(z6);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ld3/v;", "it", "", "a", "(Ld3/v;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class c extends Lambda implements Function1<p004d3.v, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.collection.r<p004d3.x> f6030a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(androidx.collection.r<p004d3.x> rVar) {
            super(1);
            this.f6030a = rVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(p004d3.v vVar) {
            return Boolean.valueOf(this.f6030a.a(vVar.getId()));
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ld3/v;", "it", "", "a", "(Ld3/v;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class d extends Lambda implements Function1<p004d3.v, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Resources f6031a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Resources resources) {
            super(1);
            this.f6031a = resources;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(p004d3.v vVar) {
            return Boolean.valueOf(y.u(vVar, this.f6031a));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(AccessibilityAction<?> accessibilityAction, Object obj) {
        if (accessibilityAction == obj) {
            return true;
        }
        if (!(obj instanceof AccessibilityAction)) {
            return false;
        }
        AccessibilityAction accessibilityAction2 = (AccessibilityAction) obj;
        if (!Intrinsics.areEqual(accessibilityAction.getLabel(), accessibilityAction2.getLabel())) {
            return false;
        }
        if (accessibilityAction.a() != null || accessibilityAction2.a() == null) {
            return accessibilityAction.a() == null || accessibilityAction2.a() != null;
        }
        return false;
    }

    private static final String m(p004d3.v vVar, Resources resources) {
        p004d3.o oVarP = vVar.b().p();
        p004d3.a0 a0Var = p004d3.a0.f11719a;
        Collection collection = (Collection) p004d3.p.a(oVarP, a0Var.d());
        if (collection != null && !collection.isEmpty()) {
            return null;
        }
        Collection collection2 = (Collection) p004d3.p.a(oVarP, a0Var.J());
        if (collection2 != null && !collection2.isEmpty()) {
            return null;
        }
        CharSequence charSequence = (CharSequence) p004d3.p.a(oVarP, a0Var.g());
        if (charSequence == null || charSequence.length() == 0) {
            return resources.getString(y1.m.f23810m);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(p004d3.v vVar) {
        return !vVar.p().f(p004d3.a0.f11719a.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final boolean o(p004d3.v vVar) throws KotlinNothingValueException {
        p004d3.o unmergedConfig = vVar.getUnmergedConfig();
        p004d3.a0 a0Var = p004d3.a0.f11719a;
        if (unmergedConfig.f(a0Var.g()) && !Intrinsics.areEqual(p004d3.p.a(vVar.getUnmergedConfig(), a0Var.i()), Boolean.TRUE)) {
            return true;
        }
        w2.j0 j0VarP = p(vVar.getLayoutNode(), b.f6029a);
        if (j0VarP != null) {
            p004d3.o oVarB = j0VarP.b();
            if (!(oVarB != null ? Intrinsics.areEqual(p004d3.p.a(oVarB, a0Var.i()), Boolean.TRUE) : false)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w2.j0 p(w2.j0 j0Var, Function1<? super w2.j0, Boolean> function1) {
        for (w2.j0 j0VarA0 = j0Var.A0(); j0VarA0 != null; j0VarA0 = j0VarA0.A0()) {
            if (((Boolean) function1.invoke(j0VarA0)).booleanValue()) {
                return j0VarA0;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(p004d3.v vVar) {
        p004d3.o unmergedConfig = vVar.getUnmergedConfig();
        p004d3.a0 a0Var = p004d3.a0.f11719a;
        f3.a aVar = (f3.a) p004d3.p.a(unmergedConfig, a0Var.M());
        p004d3.j jVar = (p004d3.j) p004d3.p.a(vVar.getUnmergedConfig(), a0Var.D());
        boolean z6 = aVar != null;
        if (((Boolean) p004d3.p.a(vVar.getUnmergedConfig(), a0Var.F())) != null) {
            if (!(jVar != null ? p004d3.j.m(jVar.getValue(), p004d3.j.INSTANCE.h()) : false)) {
                return true;
            }
        }
        return z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final String r(p004d3.v vVar, Resources resources) throws NoWhenBranchMatchedException {
        p004d3.o unmergedConfig = vVar.getUnmergedConfig();
        p004d3.a0 a0Var = p004d3.a0.f11719a;
        Object objA = p004d3.p.a(unmergedConfig, a0Var.H());
        f3.a aVar = (f3.a) p004d3.p.a(vVar.getUnmergedConfig(), a0Var.M());
        p004d3.j jVar = (p004d3.j) p004d3.p.a(vVar.getUnmergedConfig(), a0Var.D());
        int iCoerceIn = 0;
        if (aVar != null) {
            int i6 = a.f6028a[aVar.ordinal()];
            if (i6 == 1) {
                if ((jVar == null ? false : p004d3.j.m(jVar.getValue(), p004d3.j.INSTANCE.g())) && objA == null) {
                    objA = resources.getString(y1.m.f23812o);
                }
            } else if (i6 == 2) {
                if ((jVar == null ? false : p004d3.j.m(jVar.getValue(), p004d3.j.INSTANCE.g())) && objA == null) {
                    objA = resources.getString(y1.m.f23811n);
                }
            } else {
                if (i6 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (objA == null) {
                    objA = resources.getString(y1.m.f23804g);
                }
            }
        }
        Boolean bool = (Boolean) p004d3.p.a(vVar.getUnmergedConfig(), a0Var.F());
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (!(jVar == null ? false : p004d3.j.m(jVar.getValue(), p004d3.j.INSTANCE.h())) && objA == null) {
                objA = zBooleanValue ? resources.getString(y1.m.f23809l) : resources.getString(y1.m.f23806i);
            }
        }
        ProgressBarRangeInfo progressBarRangeInfo = (ProgressBarRangeInfo) p004d3.p.a(vVar.getUnmergedConfig(), a0Var.C());
        if (progressBarRangeInfo != null) {
            if (progressBarRangeInfo != ProgressBarRangeInfo.INSTANCE.a()) {
                if (objA == null) {
                    ClosedFloatingPointRange<Float> closedFloatingPointRangeC = progressBarRangeInfo.c();
                    float current = ((((Number) closedFloatingPointRangeC.getEndInclusive()).floatValue() - ((Number) closedFloatingPointRangeC.getStart()).floatValue()) > 0.0f ? 1 : ((((Number) closedFloatingPointRangeC.getEndInclusive()).floatValue() - ((Number) closedFloatingPointRangeC.getStart()).floatValue()) == 0.0f ? 0 : -1)) == 0 ? 0.0f : (progressBarRangeInfo.getCurrent() - ((Number) closedFloatingPointRangeC.getStart()).floatValue()) / (((Number) closedFloatingPointRangeC.getEndInclusive()).floatValue() - ((Number) closedFloatingPointRangeC.getStart()).floatValue());
                    if (current < 0.0f) {
                        current = 0.0f;
                    }
                    if (current > 1.0f) {
                        current = 1.0f;
                    }
                    if (!(current == 0.0f)) {
                        iCoerceIn = (current == 1.0f ? 1 : 0) != 0 ? 100 : RangesKt.coerceIn(Math.round(current * 100), 1, 99);
                    }
                    objA = resources.getString(y1.m.f23815r, Integer.valueOf(iCoerceIn));
                }
            } else if (objA == null) {
                objA = resources.getString(y1.m.f23803f);
            }
        }
        if (vVar.getUnmergedConfig().f(a0Var.g())) {
            objA = m(vVar, resources);
        }
        return (String) objA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g3.e s(p004d3.v vVar) {
        p004d3.o unmergedConfig = vVar.getUnmergedConfig();
        p004d3.a0 a0Var = p004d3.a0.f11719a;
        g3.e eVar = (g3.e) p004d3.p.a(unmergedConfig, a0Var.g());
        List list = (List) p004d3.p.a(vVar.getUnmergedConfig(), a0Var.J());
        return eVar == null ? list != null ? (g3.e) CollectionsKt.firstOrNull(list) : null : eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(p004d3.v vVar) {
        return vVar.r().getLayoutDirection() == u3.t.Rtl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u(p004d3.v vVar, Resources resources) {
        List list = (List) p004d3.p.a(vVar.getUnmergedConfig(), p004d3.a0.f11719a.d());
        return !p004d3.z.c(vVar) && (vVar.getUnmergedConfig().getIsMergingSemanticsOfDescendants() || (vVar.C() && ((list != null ? (String) CollectionsKt.firstOrNull(list) : null) != null || s(vVar) != null || r(vVar, resources) != null || q(vVar))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(p004d3.v vVar, p004d3.o oVar) {
        Iterator<Map.Entry<? extends p004d3.e0<?>, ? extends Object>> it = oVar.iterator();
        while (it.hasNext()) {
            if (!vVar.p().f(it.next().getKey())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(androidx.collection.r<p004d3.x> rVar, androidx.collection.h0 h0Var, androidx.collection.h0 h0Var2, Resources resources) {
        h0Var.i();
        h0Var2.i();
        p004d3.x xVarB = rVar.b(-1);
        p004d3.v semanticsNode = xVarB != null ? xVarB.getSemanticsNode() : null;
        Intrinsics.checkNotNull(semanticsNode);
        List<p004d3.v> listF = p004d3.j0.f(semanticsNode, new c(rVar), new d(resources), CollectionsKt.listOf(semanticsNode));
        int lastIndex = CollectionsKt.getLastIndex(listF);
        int i6 = 1;
        if (1 > lastIndex) {
            return;
        }
        while (true) {
            int id = listF.get(i6 - 1).getId();
            int id2 = listF.get(i6).getId();
            h0Var.t(id, id2);
            h0Var2.t(id2, id);
            if (i6 == lastIndex) {
                return;
            } else {
                i6++;
            }
        }
    }
}
