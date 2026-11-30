package kk;

import android.os.ParcelUuid;
import android.util.SparseArray;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u001a3\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001`\u0004*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a9\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u0002j\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001`\u0004*\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\f*\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000e\u001a\u0011\u0010\u0010\u001a\u00020\t*\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0011¨\u0006\u0014"}, d2 = {"Landroid/util/SparseArray;", C4Constants.LogDomain.DEFAULT, "Ljava/util/HashMap;", C4Constants.LogDomain.DEFAULT, "Lkotlin/collections/HashMap;", "a", "(Landroid/util/SparseArray;)Ljava/util/HashMap;", C4Constants.LogDomain.DEFAULT, "Landroid/os/ParcelUuid;", C4Constants.LogDomain.DEFAULT, "b", "(Ljava/util/Map;)Ljava/util/HashMap;", C4Constants.LogDomain.DEFAULT, "d", "(Ljava/util/List;)Ljava/util/List;", C4Constants.LogDomain.DEFAULT, "c", "(Ljava/lang/Object;)Ljava/lang/String;", "uuid", "e", "chassis_permissions_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nextensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 extensions.kt\ncom/disney/chassis_permissions/extension/ExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,86:1\n1563#2:87\n1634#2,3:88\n*S KotlinDebug\n*F\n+ 1 extensions.kt\ncom/disney/chassis_permissions/extension/ExtensionsKt\n*L\n31#1:87\n31#1:88,3\n*E\n"})
public final class a {
    @NotNull
    public static final HashMap<Integer, byte[]> a(@NotNull SparseArray<byte[]> sparseArray) {
        Intrinsics.checkNotNullParameter(sparseArray, "<this>");
        HashMap<Integer, byte[]> map = new HashMap<>();
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            map.put(Integer.valueOf(iKeyAt), sparseArray.valueAt(i));
        }
        return map;
    }

    @NotNull
    public static final HashMap<String, byte[]> b(@NotNull Map<ParcelUuid, byte[]> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        HashMap<String, byte[]> map2 = new HashMap<>();
        for (Map.Entry<ParcelUuid, byte[]> entry : map.entrySet()) {
            ParcelUuid key = entry.getKey();
            byte[] value = entry.getValue();
            UUID uuid = key.getUuid();
            Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
            map2.put(c(uuid), value);
        }
        return map2;
    }

    @NotNull
    public static final String c(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        String strE = e(obj);
        if (StringsKt.startsWith$default(strE, "0000", false, 2, (Object) null) && StringsKt.endsWith$default(strE, "-0000-1000-8000-00805f9b34fb", false, 2, (Object) null)) {
            String strSubstring = strE.substring(4, 8);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        if (!StringsKt.endsWith$default(strE, "-0000-1000-8000-00805f9b34fb", false, 2, (Object) null)) {
            return strE;
        }
        String strSubstring2 = strE.substring(0, 8);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2;
    }

    @NotNull
    public static final List<String> d(@Nullable List<ParcelUuid> list) {
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        List<ParcelUuid> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            UUID uuid = ((ParcelUuid) it.next()).getUuid();
            Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
            arrayList.add(c(uuid));
        }
        return arrayList;
    }

    private static final String e(Object obj) {
        if (!(obj instanceof UUID) && !(obj instanceof String)) {
            throw new IllegalArgumentException("Input must be UUID or String");
        }
        String string = obj.toString();
        int length = string.length();
        if (length == 4) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("0000%s-0000-1000-8000-00805f9b34fb", Arrays.copyOf(new Object[]{string}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
        if (length != 8) {
            Locale locale2 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
            String lowerCase2 = string.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            return lowerCase2;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format("%s-0000-1000-8000-00805f9b34fb", Arrays.copyOf(new Object[]{string}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        Locale locale3 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale3, "getDefault(...)");
        String lowerCase3 = str2.toLowerCase(locale3);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        return lowerCase3;
    }
}
