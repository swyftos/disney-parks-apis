package f9;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lf9/w;", "", "other", "", "a", "(Lf9/w;Ljava/lang/Object;)Z", "", "b", "(Lf9/w;)I", "", "c", "(Lf9/w;)Ljava/lang/String;", "room-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class x {
    public static final boolean a(w wVar, Object obj) {
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(wVar, "<this>");
        if (wVar == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar2 = (w) obj;
        if (Intrinsics.areEqual(wVar.com.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String, wVar2.com.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String)) {
            String str = wVar.sql;
            if (str != null) {
                zAreEqual = Intrinsics.areEqual(str, wVar2.sql);
            } else {
                zAreEqual = wVar2.sql == null;
            }
            if (zAreEqual) {
                return true;
            }
        }
        return false;
    }

    public static final int b(w wVar) {
        Intrinsics.checkNotNullParameter(wVar, "<this>");
        int iHashCode = wVar.com.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String.hashCode() * 31;
        String str = wVar.sql;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public static final String c(w wVar) {
        Intrinsics.checkNotNullParameter(wVar, "<this>");
        return StringsKt.trimMargin$default("\n            |ViewInfo {\n            |   name = '" + wVar.com.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String + "',\n            |   sql = '" + wVar.sql + "'\n            |}\n        ", (String) null, 1, (Object) null);
    }
}
