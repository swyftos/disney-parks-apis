package yj;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class le {
    public final ze a;

    public le(ze zeVar) {
        Intrinsics.checkNotNullParameter(zeVar, "pathFilter");
        this.a = zeVar;
    }

    public final String a(View view) {
        StringBuilder sb = new StringBuilder("[root]");
        if (view != null) {
            b(view, sb);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "data.toString()");
        return string;
    }

    public final void b(View view, StringBuilder sb) {
        Object parent = view.getParent();
        if (parent instanceof ViewGroup) {
            String string = view.getClass().toString();
            Intrinsics.checkNotNullExpressionValue(string, "view.javaClass.toString()");
            if (StringsKt.endsWith$default(string, "DecorView", false, 2, (Object) null)) {
                return;
            }
            b((View) parent, sb);
            c(view, sb, true);
        }
    }

    public final void c(View view, StringBuilder sb, boolean z) {
        ViewParent parent = view.getParent();
        String string = view.getClass().toString();
        Intrinsics.checkNotNullExpressionValue(string, "view.javaClass.toString()");
        int i = 0;
        if (StringsKt.endsWith$default(string, "DecorView", false, 2, (Object) null)) {
            sb.append("[root]");
            return;
        }
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            int childCount = viewGroup.getChildCount();
            int iX0 = 0;
            while (true) {
                if (i >= childCount) {
                    iX0 = -1;
                    break;
                }
                View childAt = viewGroup.getChildAt(i);
                if (childAt == view) {
                    break;
                }
                ze zeVar = this.a;
                Intrinsics.checkNotNullExpressionValue(childAt, MapBundleKey.OfflineMapKey.OFFLINE_CHILD);
                if (!zeVar.a(childAt, viewGroup)) {
                    iX0++;
                }
                i++;
            }
            if (iX0 != -1) {
                if (z) {
                    sb.append('>');
                }
                sb.append(view.getClass().getSimpleName());
                if (viewGroup instanceof RecyclerView) {
                    iX0 = ((RecyclerView) viewGroup).x0(view);
                }
                sb.append(":eq(");
                sb.append(iX0);
                sb.append(")");
                String strA = wi.a(view, "");
                Intrinsics.checkNotNullExpressionValue(strA, "getResourceEntryName(chi…rceUtils.EMPTY_STRING_ID)");
                if (strA.length() > 0) {
                    sb.append('#');
                    sb.append(strA);
                }
            }
        }
    }
}
