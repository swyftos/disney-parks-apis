package fb0;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class q implements j {
    public static void c(ClassLoader classLoader, Set set, p pVar) {
        if (set.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(((File) it.next()).getParentFile());
        }
        Object objC = n.c(classLoader);
        y yVarB = z.b(objC, "nativeLibraryDirectories", List.class);
        synchronized (eb0.e0.class) {
            ArrayList arrayList = new ArrayList((Collection) yVarB.a());
            hashSet.removeAll(arrayList);
            arrayList.addAll(hashSet);
            yVarB.c(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        Object[] objArrA = pVar.a(objC, new ArrayList(hashSet), null, arrayList2);
        if (arrayList2.isEmpty()) {
            synchronized (eb0.e0.class) {
                z.a(objC, "nativeLibraryPathElements", Object.class).e(Arrays.asList(objArrA));
            }
            return;
        }
        w wVar = new w("Error in makePathElements");
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            try {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(wVar, (IOException) arrayList2.get(i));
            } catch (Exception unused) {
            }
        }
        throw wVar;
    }
}
