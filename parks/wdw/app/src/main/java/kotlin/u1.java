package kotlin;

import android.os.Bundle;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import n9.c;
import n9.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t4.e;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\b\b\u0017\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0014\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00122\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lu8/u1;", "Lu8/l2;", "Lu8/o1;", "Lu8/m2;", "navigatorProvider", "<init>", "(Lu8/m2;)V", "Lu8/f0;", "entry", "Lu8/y1;", "navOptions", "Lu8/l2$a;", "navigatorExtras", ResidentOffersDataFactory.EMPTY_STRING, "r", "(Lu8/f0;Lu8/y1;Lu8/l2$a;)V", "q", "()Lu8/o1;", ResidentOffersDataFactory.EMPTY_STRING, "entries", "g", "(Ljava/util/List;Lu8/y1;Lu8/l2$a;)V", "d", "Lu8/m2;", "e", "a", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@l2.b("navigation")
@SourceDebugExtension({"SMAP\nNavGraphNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphNavigator.kt\nandroidx/navigation/NavGraphNavigator\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 3 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n90#2:135\n106#2:156\n90#2:158\n27#3:136\n46#3:137\n32#3,4:138\n31#3,7:148\n126#4:142\n153#4,3:143\n37#5,2:146\n1#6:155\n1#6:157\n*S KotlinDebug\n*F\n+ 1 NavGraphNavigator.kt\nandroidx/navigation/NavGraphNavigator\n*L\n93#1:135\n94#1:156\n107#1:158\n94#1:136\n94#1:137\n94#1:138,4\n94#1:148,7\n94#1:142\n94#1:143,3\n94#1:146,2\n94#1:155\n*E\n"})
public class u1 extends l2<o1> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final m2 navigatorProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(@NotNull m2 m2Var) {
        super("navigation");
        Intrinsics.checkNotNullParameter(m2Var, "navigatorProvider");
        this.navigatorProvider = m2Var;
    }

    private final void r(f0 entry, y1 navOptions, l2.a navigatorExtras) {
        Pair[] pairArr;
        k1 destination = entry.getDestination();
        Intrinsics.checkNotNull(destination, "null cannot be cast to non-null type androidx.navigation.NavGraph");
        o1 o1Var = (o1) destination;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = entry.b();
        int iN = o1Var.N();
        String strO = o1Var.O();
        if (iN == 0 && strO == null) {
            throw new IllegalStateException(("no start destination defined via app:startDestination for " + o1Var.o()).toString());
        }
        k1 k1VarJ = strO != null ? o1Var.J(strO, false) : (k1) o1Var.L().e(iN);
        if (k1VarJ == null) {
            throw new IllegalArgumentException("navigation destination " + o1Var.M() + " is not a direct child of this NavGraph");
        }
        if (strO != null) {
            if (!Intrinsics.areEqual(strO, k1VarJ.t())) {
                k1.b bVarW = k1VarJ.w(strO);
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
            if (!k1VarJ.k().isEmpty()) {
                List<String> listA = d0.a(k1VarJ.k(), new Function1() { // from class: u8.t1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(u1.s(objectRef, (String) obj));
                    }
                });
                if (!listA.isEmpty()) {
                    throw new IllegalArgumentException(("Cannot navigate to startDestination " + k1VarJ + ". Missing required arguments [" + listA + ']').toString());
                }
            }
        }
        this.navigatorProvider.e(k1VarJ.getNavigatorName()).g(CollectionsKt.listOf(d().b(k1VarJ, k1VarJ.g((Bundle) objectRef.element))), navOptions, navigatorExtras);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s(Ref.ObjectRef objectRef, String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = objectRef.element;
        return obj == null || !c.b(c.a((Bundle) obj), str);
    }

    @Override // kotlin.l2
    public void g(@NotNull List<f0> entries, @Nullable y1 navOptions, @Nullable l2.a navigatorExtras) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Iterator<f0> it = entries.iterator();
        while (it.hasNext()) {
            r(it.next(), navOptions, navigatorExtras);
        }
    }

    @Override // kotlin.l2
    @NotNull
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public o1 c() {
        return new o1(this);
    }
}
