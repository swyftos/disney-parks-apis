package ak;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class le {

    @NotNull
    public final ze a;

    public le(@NotNull ze zeVar) {
        Intrinsics.checkNotNullParameter(zeVar, "pathFilter");
        this.a = zeVar;
    }

    @NotNull
    public final String a(@Nullable View view) {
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
            int childAdapterPosition = 0;
            while (true) {
                if (i >= childCount) {
                    childAdapterPosition = -1;
                    break;
                }
                View childAt = viewGroup.getChildAt(i);
                if (childAt == view) {
                    break;
                }
                ze zeVar = this.a;
                Intrinsics.checkNotNullExpressionValue(childAt, "child");
                if (!zeVar.a(childAt, viewGroup)) {
                    childAdapterPosition++;
                }
                i++;
            }
            if (childAdapterPosition != -1) {
                if (z) {
                    sb.append('>');
                }
                sb.append(view.getClass().getSimpleName());
                if (viewGroup instanceof RecyclerView) {
                    childAdapterPosition = ((RecyclerView) viewGroup).getChildAdapterPosition(view);
                }
                sb.append(":eq(");
                sb.append(childAdapterPosition);
                sb.append(")");
                String strA = wi.a(view, ResidentOffersDataFactory.EMPTY_STRING);
                Intrinsics.checkNotNullExpressionValue(strA, "getResourceEntryName(chi…rceUtils.EMPTY_STRING_ID)");
                if (strA.length() > 0) {
                    sb.append('#');
                    sb.append(strA);
                }
            }
        }
    }
}
