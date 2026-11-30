package fb0;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@Instrumented
final class n implements j {
    static Object c(ClassLoader classLoader) {
        return z.b(classLoader, "pathList", Object.class).a();
    }

    static boolean d(ClassLoader classLoader, File file, File file2, boolean z, m mVar, String str, l lVar) {
        ArrayList arrayList = new ArrayList();
        Object objC = c(classLoader);
        x xVarA = z.a(objC, "dexElements", Object.class);
        List listAsList = Arrays.asList((Object[]) xVarA.a());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            arrayList2.add((File) z.b(it.next(), str, File.class).a());
        }
        if (arrayList2.contains(file2)) {
            return true;
        }
        if (!z && !lVar.a(objC, file2, file)) {
            LogInstrumentation.w("SplitCompat", "Should be optimized ".concat(String.valueOf(file2.getPath())));
            return false;
        }
        xVarA.d(Arrays.asList(mVar.a(objC, new ArrayList(Collections.singleton(file2)), file, arrayList)));
        if (arrayList.isEmpty()) {
            return true;
        }
        w wVar = new w("DexPathList.makeDexElement failed");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            IOException iOException = (IOException) arrayList.get(i);
            LogInstrumentation.e("SplitCompat", "DexPathList.makeDexElement failed", iOException);
            try {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(wVar, iOException);
            } catch (Exception unused) {
            }
        }
        z.a(objC, "dexElementsSuppressedExceptions", IOException.class).d(arrayList);
        throw wVar;
    }
}
