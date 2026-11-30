package yj;

import android.graphics.Rect;
import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class bn extends Lambda implements Function1<si.e, Boolean> {
    public final /* synthetic */ vl.a a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn(vl.a aVar) {
        super(1);
        this.a = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    public final Object invoke(Object obj) {
        boolean z;
        si.e eVar = (si.e) obj;
        Intrinsics.checkNotNullParameter(eVar, MapBundleKey.OfflineMapKey.OFFLINE_CHILD);
        if (eVar.getExcludeFromGestureRecognition()) {
            z = false;
        } else {
            Rect bounds = eVar.getBounds();
            vl.a aVar = this.a;
            if (bounds.contains(aVar.b, aVar.c)) {
                z = true;
            } else {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }
}
