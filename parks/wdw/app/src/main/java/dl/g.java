package dl;

import android.util.Log;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\t\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Ldl/g;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "exception", C4Constants.LogDomain.DEFAULT, "b", "(Ljava/lang/Throwable;)Ljava/util/List;", "a", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/Object;Ljava/lang/Object;)Z", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nThemeApi.g.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThemeApi.g.kt\ncom/disney/vista_theme_engine/bridge/ThemeApiPigeonUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,470:1\n1740#2,3:471\n1740#2,3:474\n168#3,3:477\n*S KotlinDebug\n*F\n+ 1 ThemeApi.g.kt\ncom/disney/vista_theme_engine/bridge/ThemeApiPigeonUtils\n*L\n55#1:471,3\n59#1:474,3\n62#1:477,3\n*E\n"})
final class g {

    @NotNull
    public static final g a = new g();

    private g() {
    }

    public final boolean a(@Nullable Object a2, @Nullable Object b) {
        if ((a2 instanceof byte[]) && (b instanceof byte[])) {
            return Arrays.equals((byte[]) a2, (byte[]) b);
        }
        if ((a2 instanceof int[]) && (b instanceof int[])) {
            return Arrays.equals((int[]) a2, (int[]) b);
        }
        if ((a2 instanceof long[]) && (b instanceof long[])) {
            return Arrays.equals((long[]) a2, (long[]) b);
        }
        if ((a2 instanceof double[]) && (b instanceof double[])) {
            return Arrays.equals((double[]) a2, (double[]) b);
        }
        if ((a2 instanceof Object[]) && (b instanceof Object[])) {
            Object[] objArr = (Object[]) a2;
            Object[] objArr2 = (Object[]) b;
            if (objArr.length == objArr2.length) {
                Collection indices = ArraysKt.getIndices(objArr);
                if (!(indices instanceof Collection) || !indices.isEmpty()) {
                    IntIterator it = indices.iterator();
                    while (it.hasNext()) {
                        int iNextInt = it.nextInt();
                        if (!a.a(objArr[iNextInt], objArr2[iNextInt])) {
                        }
                    }
                }
                return true;
            }
            return false;
        }
        if ((a2 instanceof List) && (b instanceof List)) {
            List list = (List) a2;
            List list2 = (List) b;
            if (list.size() == list2.size()) {
                Collection indices2 = CollectionsKt.getIndices((Collection) a2);
                if (!(indices2 instanceof Collection) || !indices2.isEmpty()) {
                    IntIterator it2 = indices2.iterator();
                    while (it2.hasNext()) {
                        int iNextInt2 = it2.nextInt();
                        if (!a.a(list.get(iNextInt2), list2.get(iNextInt2))) {
                        }
                    }
                }
                return true;
            }
            return false;
        }
        if (!(a2 instanceof Map) || !(b instanceof Map)) {
            return Intrinsics.areEqual(a2, b);
        }
        Map map = (Map) a2;
        Map map2 = (Map) b;
        if (map.size() == map2.size()) {
            if (!map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    if (!map2.containsKey(entry.getKey()) || !a.a(entry.getValue(), map2.get(entry.getKey()))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @NotNull
    public final List<Object> b(@NotNull Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (exception instanceof b) {
            b bVar = (b) exception;
            return CollectionsKt.listOf(new Object[]{bVar.a(), bVar.getMessage(), bVar.b()});
        }
        return CollectionsKt.listOf(new String[]{exception.getClass().getSimpleName(), exception.toString(), "Cause: " + exception.getCause() + ", Stacktrace: " + Log.getStackTraceString(exception)});
    }
}
