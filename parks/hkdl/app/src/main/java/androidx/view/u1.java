package androidx.view;

import android.os.Bundle;
import com.baidu.mapsdkplatform.comapi.d;
import g9.c;
import g9.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import p4.e;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\b\u0017\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u000e\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00122\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroidx/navigation/u1;", "Landroidx/navigation/m2;", "Landroidx/navigation/o1;", "Landroidx/navigation/n2;", "navigatorProvider", "<init>", "(Landroidx/navigation/n2;)V", "Landroidx/navigation/f0;", "entry", "Landroidx/navigation/y1;", "navOptions", "Landroidx/navigation/m2$a;", "navigatorExtras", "", "navigate", "(Landroidx/navigation/f0;Landroidx/navigation/y1;Landroidx/navigation/m2$a;)V", d.a, "()Landroidx/navigation/o1;", "", "entries", "(Ljava/util/List;Landroidx/navigation/y1;Landroidx/navigation/m2$a;)V", "a", "Landroidx/navigation/n2;", "b", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@m2.b("navigation")
@SourceDebugExtension({"SMAP\nNavGraphNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphNavigator.kt\nandroidx/navigation/NavGraphNavigator\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 3 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n90#2:135\n106#2:156\n90#2:158\n27#3:136\n46#3:137\n32#3,4:138\n31#3,7:148\n126#4:142\n153#4,3:143\n37#5,2:146\n1#6:155\n1#6:157\n*S KotlinDebug\n*F\n+ 1 NavGraphNavigator.kt\nandroidx/navigation/NavGraphNavigator\n*L\n93#1:135\n94#1:156\n107#1:158\n94#1:136\n94#1:137\n94#1:138,4\n94#1:148,7\n94#1:142\n94#1:143,3\n94#1:146,2\n94#1:155\n*E\n"})
public class u1 extends m2<o1> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final n2 navigatorProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(n2 n2Var) {
        super("navigation");
        Intrinsics.checkNotNullParameter(n2Var, "navigatorProvider");
        this.navigatorProvider = n2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(Ref.ObjectRef objectRef, String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = objectRef.element;
        return obj == null || !c.b(c.a((Bundle) obj), str);
    }

    @Override // androidx.view.m2
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public o1 createDestination() {
        return new o1(this);
    }

    @Override // androidx.view.m2
    public void navigate(List<f0> entries, y1 navOptions, m2.a navigatorExtras) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Iterator<f0> it = entries.iterator();
        while (it.hasNext()) {
            navigate(it.next(), navOptions, navigatorExtras);
        }
    }

    private final void navigate(f0 entry, y1 navOptions, m2.a navigatorExtras) {
        k1 k1VarK;
        Pair[] pairArr;
        k1 destination = entry.getDestination();
        Intrinsics.checkNotNull(destination, "null cannot be cast to non-null type androidx.navigation.NavGraph");
        o1 o1Var = (o1) destination;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = entry.b();
        int iP = o1Var.P();
        String strQ = o1Var.Q();
        if (iP == 0 && strQ == null) {
            throw new IllegalStateException(("no start destination defined via app:startDestination for " + o1Var.n()).toString());
        }
        if (strQ != null) {
            k1VarK = o1Var.K(strQ, false);
        } else {
            k1VarK = (k1) o1Var.N().e(iP);
        }
        if (k1VarK != null) {
            if (strQ != null) {
                if (!Intrinsics.areEqual(strQ, k1VarK.t())) {
                    k1.b bVarW = k1VarK.w(strQ);
                    Bundle matchingArgs = bVarW != null ? bVarW.getMatchingArgs() : null;
                    if (matchingArgs != null && !c.x(c.a(matchingArgs))) {
                        Map mapEmptyMap = MapsKt.emptyMap();
                        if (mapEmptyMap.isEmpty()) {
                            pairArr = new Pair[0];
                        } else {
                            ArrayList arrayList = new ArrayList(mapEmptyMap.size());
                            for (Map.Entry entry2 : mapEmptyMap.entrySet()) {
                                arrayList.add(TuplesKt.to((String) entry2.getKey(), entry2.getValue()));
                            }
                            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                        }
                        Bundle bundleA = e.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
                        Bundle bundleA2 = k.a(bundleA);
                        k.b(bundleA2, matchingArgs);
                        Bundle bundle = (Bundle) objectRef.element;
                        if (bundle != null) {
                            k.b(bundleA2, bundle);
                        }
                        objectRef.element = bundleA;
                    }
                }
                if (!k1VarK.j().isEmpty()) {
                    List<String> listA = d0.a(k1VarK.j(), new Function1() { // from class: androidx.navigation.t1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(u1.e(objectRef, (String) obj));
                        }
                    });
                    if (!listA.isEmpty()) {
                        throw new IllegalArgumentException(("Cannot navigate to startDestination " + k1VarK + ". Missing required arguments [" + listA + ']').toString());
                    }
                }
            }
            this.navigatorProvider.e(k1VarK.getNavigatorName()).navigate(CollectionsKt.listOf(getState().b(k1VarK, k1VarK.f((Bundle) objectRef.element))), navOptions, navigatorExtras);
            return;
        }
        throw new IllegalArgumentException("navigation destination " + o1Var.O() + " is not a direct child of this NavGraph");
    }
}
