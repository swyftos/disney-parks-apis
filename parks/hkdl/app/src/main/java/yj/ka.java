package yj;

import android.view.View;
import android.view.ViewGroup;
import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class ka {
    public final a a;
    public final t4.k<View> b;

    public interface a {
        void a(View view);
    }

    public ka(a aVar, t4.k kVar) {
        this.a = aVar;
        this.b = kVar;
    }

    public final void a(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (this.b.test(viewGroup)) {
            return;
        }
        this.a.a(viewGroup);
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                if (childAt instanceof ViewGroup) {
                    a((ViewGroup) childAt);
                } else if (!this.b.test(childAt)) {
                    a aVar = this.a;
                    Intrinsics.checkNotNullExpressionValue(childAt, MapBundleKey.OfflineMapKey.OFFLINE_CHILD);
                    aVar.a(childAt);
                }
            }
        }
    }
}
