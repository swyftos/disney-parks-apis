package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class wy4 extends wt {
    public static final Appendable g(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, hx hxVar) {
        vc0.j(iterable, "<this>");
        vc0.j(charSequence, "separator");
        vc0.j(charSequence2, "prefix");
        vc0.j(charSequence3, "postfix");
        vc0.j(charSequence4, "truncated");
        sb.append(charSequence2);
        Iterator it = iterable.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i2++;
            if (i2 > 1) {
                sb.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            if (hxVar != null) {
                sb.append((CharSequence) hxVar.a(next));
            } else {
                if (next != null ? next instanceof CharSequence : true) {
                    sb.append((CharSequence) next);
                } else if (next instanceof Character) {
                    sb.append(((Character) next).charValue());
                } else {
                    sb.append((CharSequence) String.valueOf(next));
                }
            }
        }
        if (i >= 0 && i2 > i) {
            sb.append(charSequence4);
        }
        sb.append(charSequence3);
        return sb;
    }

    public static Object h(Collection collection) {
        vc0.j(collection, "<this>");
        if (collection instanceof List) {
            return o((List) collection);
        }
        Iterator it = collection.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static String i(Iterable iterable, String str, String str2, String str3, hx hxVar, int i) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i & 2) != 0 ? Utils.Str.EMPTY_STRING : str2;
        String str6 = (i & 4) != 0 ? Utils.Str.EMPTY_STRING : str3;
        if ((i & 32) != 0) {
            hxVar = null;
        }
        vc0.j(iterable, "<this>");
        vc0.j(str4, "separator");
        vc0.j(str5, "prefix");
        vc0.j(str6, "postfix");
        String string = ((StringBuilder) g(iterable, new StringBuilder(), str4, str5, str6, -1, "...", hxVar)).toString();
        vc0.i(string, "joinTo(StringBuilder(), …ed, transform).toString()");
        return string;
    }

    public static ArrayList j(List list, List list2) {
        vc0.j(list, "<this>");
        vc0.j(list2, "elements");
        ArrayList arrayList = new ArrayList(list2.size() + list.size());
        arrayList.addAll(list);
        arrayList.addAll(list2);
        return arrayList;
    }

    public static final Collection k(Iterable iterable, AbstractCollection abstractCollection) {
        vc0.j(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
        return abstractCollection;
    }

    public static List l(int i, List list) {
        if (i < 0) {
            throw new IllegalArgumentException(ax3.a("Requested element count ", i, " is less than zero.").toString());
        }
        if (i == 0) {
            return m(list);
        }
        int size = list.size() - i;
        if (size <= 0) {
            return y7.a;
        }
        if (size == 1) {
            if (list.isEmpty()) {
                throw new NoSuchElementException("List is empty.");
            }
            List listSingletonList = Collections.singletonList(list.get(list.size() - 1));
            vc0.i(listSingletonList, "singletonList(element)");
            return listSingletonList;
        }
        ArrayList arrayList = new ArrayList(size);
        if (list instanceof RandomAccess) {
            int size2 = list.size();
            while (i < size2) {
                arrayList.add(list.get(i));
                i++;
            }
        } else {
            ListIterator listIterator = list.listIterator(i);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static List m(Iterable iterable) {
        vc0.j(iterable, "<this>");
        boolean z = iterable instanceof Collection;
        if (!z) {
            return ss5.b(z ? new ArrayList((Collection) iterable) : (List) k(iterable, new ArrayList()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return y7.a;
        }
        if (size != 1) {
            return new ArrayList(collection);
        }
        List listSingletonList = Collections.singletonList(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        vc0.i(listSingletonList, "singletonList(element)");
        return listSingletonList;
    }

    public static List n(Collection collection, Comparator comparator) {
        vc0.j(collection, "<this>");
        vc0.j(comparator, "comparator");
        if (collection.size() <= 1) {
            return m(collection);
        }
        Object[] array = collection.toArray(new Object[0]);
        vc0.j(array, "<this>");
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        List listAsList = Arrays.asList(array);
        vc0.i(listAsList, "asList(this)");
        return listAsList;
    }

    public static Object o(List list) {
        vc0.j(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static List p(int i, List list) {
        if (i < 0) {
            throw new IllegalArgumentException(ax3.a("Requested element count ", i, " is less than zero.").toString());
        }
        if (i == 0) {
            return y7.a;
        }
        if (i >= list.size()) {
            return m(list);
        }
        if (i == 1) {
            List listSingletonList = Collections.singletonList(h(list));
            vc0.i(listSingletonList, "singletonList(element)");
            return listSingletonList;
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return ss5.b(arrayList);
    }

    public static List q(Iterable iterable, Collection collection) {
        vc0.j(iterable, "<this>");
        if (collection.isEmpty()) {
            return m(iterable);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!collection.contains(obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Set r(Collection collection) {
        vc0.j(collection, "<this>");
        int size = collection.size();
        if (size == 0) {
            return d30.a;
        }
        if (size != 1) {
            return (Set) k(collection, new LinkedHashSet(i45.a(collection.size())));
        }
        Set setSingleton = Collections.singleton(collection instanceof List ? ((List) collection).get(0) : collection.iterator().next());
        vc0.i(setSingleton, "singleton(element)");
        return setSingleton;
    }

    public static Object s(List list) {
        vc0.j(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }
}
