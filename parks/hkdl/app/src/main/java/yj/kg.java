package yj;

import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class kg implements Function1 {
    public final Object invoke(Object obj) {
        Intrinsics.checkNotNullParameter(obj, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        String name = obj.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "obj.javaClass.name");
        return name;
    }
}
