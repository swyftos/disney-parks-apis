package p032kotlin.collections;

import Ka.l;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.V;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: kotlin.collections.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MutableCollections.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u001f\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0010\u001d\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0007\u001a-\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a/\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0007¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\r\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\r\u0010\u0006\u001a-\u0010\u000e\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u000e\u0010\u0006\u001a1\u0010\u0012\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a1\u0010\u0014\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0010¢\u0006\u0004\b\u0014\u0010\u0013\u001a;\u0010\u0016\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00102\u0006\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u0019\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a1\u0010\u001b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00182\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0010¢\u0006\u0004\b\u001b\u0010\u001c\u001a;\u0010\u001d\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00182\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00102\u0006\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"T", "", "", "elements", "", "B", "(Ljava/util/Collection;Ljava/lang/Iterable;)Z", "", "C", "(Ljava/util/Collection;[Ljava/lang/Object;)Z", "", "D", "(Ljava/lang/Iterable;)Ljava/util/Collection;", "H", "L", "", "Lkotlin/Function1;", "predicate", "G", "(Ljava/lang/Iterable;LKa/l;)Z", "K", "predicateResultToRemove", "E", "(Ljava/lang/Iterable;LKa/l;Z)Z", "", "J", "(Ljava/util/List;)Ljava/lang/Object;", "I", "(Ljava/util/List;LKa/l;)Z", "F", "(Ljava/util/List;LKa/l;Z)Z", "kotlin-stdlib"}, k = 5, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 49, xs = "kotlin/collections/CollectionsKt")
public class C1327x extends C1326w {
    public static <T> boolean B(Collection<? super T> collection, Iterable<? extends T> elements) {
        C1346t.f(collection, "<this>");
        C1346t.f(elements, "elements");
        if (elements instanceof Collection) {
            return collection.addAll((Collection) elements);
        }
        Iterator<? extends T> it = elements.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z = true;
            }
        }
        return z;
    }

    public static <T> boolean C(Collection<? super T> collection, T[] elements) {
        C1346t.f(collection, "<this>");
        C1346t.f(elements, "elements");
        return collection.addAll(C1317m.d(elements));
    }

    public static final <T> Collection<T> D(Iterable<? extends T> iterable) {
        C1346t.f(iterable, "<this>");
        return iterable instanceof Collection ? (Collection) iterable : C.c1(iterable);
    }

    private static final <T> boolean E(Iterable<? extends T> iterable, l<? super T, Boolean> lVar, boolean z) {
        Iterator<? extends T> it = iterable.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (lVar.invoke(it.next()).booleanValue() == z) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }

    private static final <T> boolean F(List<T> list, l<? super T, Boolean> lVar, boolean z) {
        int i;
        if (!(list instanceof RandomAccess)) {
            C1346t.d(list, "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>");
            return E(V.b(list), lVar, z);
        }
        int iM = C1322s.m(list);
        if (iM >= 0) {
            int i2 = 0;
            i = 0;
            while (true) {
                T t = list.get(i2);
                if (lVar.invoke(t).booleanValue() != z) {
                    if (i != i2) {
                        list.set(i, t);
                    }
                    i++;
                }
                if (i2 == iM) {
                    break;
                }
                i2++;
            }
        } else {
            i = 0;
        }
        if (i >= list.size()) {
            return false;
        }
        int iM2 = C1322s.m(list);
        if (i > iM2) {
            return true;
        }
        while (true) {
            list.remove(iM2);
            if (iM2 == i) {
                return true;
            }
            iM2--;
        }
    }

    public static <T> boolean G(Iterable<? extends T> iterable, l<? super T, Boolean> predicate) {
        C1346t.f(iterable, "<this>");
        C1346t.f(predicate, "predicate");
        return E(iterable, predicate, true);
    }

    public static final <T> boolean H(Collection<? super T> collection, Iterable<? extends T> elements) {
        C1346t.f(collection, "<this>");
        C1346t.f(elements, "elements");
        return collection.removeAll(D(elements));
    }

    public static <T> boolean I(List<T> list, l<? super T, Boolean> predicate) {
        C1346t.f(list, "<this>");
        C1346t.f(predicate, "predicate");
        return F(list, predicate, true);
    }

    public static <T> T J(List<T> list) {
        C1346t.f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(C1322s.m(list));
    }

    public static <T> boolean K(Iterable<? extends T> iterable, l<? super T, Boolean> predicate) {
        C1346t.f(iterable, "<this>");
        C1346t.f(predicate, "predicate");
        return E(iterable, predicate, false);
    }

    public static final <T> boolean L(Collection<? super T> collection, Iterable<? extends T> elements) {
        C1346t.f(collection, "<this>");
        C1346t.f(elements, "elements");
        return collection.retainAll(D(elements));
    }
}
