package eu;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import fu.SAYTCell;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ls.j2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Leu/c;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/view/View;", "view", "Leu/p0$a;", "listener", "<init>", "(Landroid/view/View;Leu/p0$a;)V", "Lfu/a;", "saytCell", "", "accessibilityPosition", "accessibilityCount", "", "f", "(Lfu/a;II)V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Leu/p0$a;", "getListener", "()Leu/p0$a;", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSAYTCellViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SAYTCellViewHolder.kt\ncom/disney/wdpro/facilityui/search/SAYTCellViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,62:1\n1#2:63\n*E\n"})
public final class c extends RecyclerView.f0 {
    private final p0.a listener;
    private final View view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(View view, p0.a aVar) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(aVar, "listener");
        this.view = view;
        this.listener = aVar;
    }

    public final void f(SAYTCell saytCell, int accessibilityPosition, int accessibilityCount) {
        String string;
        Intrinsics.checkNotNullParameter(saytCell, "saytCell");
        TextView textView = (TextView) this.view.findViewById(j2.icon);
        String strE = null;
        if (saytCell.getIcon() != null) {
            string = this.view.getContext().getResources().getString(saytCell.getIcon().intValue());
        } else if (TextUtils.isEmpty(saytCell.getStringIcon())) {
            string = this.view.getContext().getResources().getString(n2.icon_all_categories);
        } else {
            String stringIcon = saytCell.getStringIcon();
            Intrinsics.checkNotNull(stringIcon);
            Integer intOrNull = StringsKt.toIntOrNull(StringsKt.removePrefix(stringIcon, "0x"), 16);
            string = String.valueOf(intOrNull != null ? Character.valueOf((char) intOrNull.intValue()) : null);
        }
        textView.setText(string);
        if (saytCell.getText() != null) {
            TextView textView2 = (TextView) this.view.findViewById(j2.emphasized_text);
            Context context = this.view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView2.setText(saytCell.g(context));
            textView2.setTypeface(saytCell.getIsSearchButton() ? com.disney.wdpro.support.font.a.d(this.view.getContext()) : com.disney.wdpro.support.font.a.c(this.view.getContext()));
        }
        if (saytCell.getIsSearchButton()) {
            strE = bp.m.a(this.view.getContext().getString(n2.accessibility_search_for_button));
        } else if (saytCell.getText() != null) {
            String string2 = this.view.getContext().getString(n2.accessibility_sayt_list);
            Context context2 = this.view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            strE = bp.m.e(string2, saytCell.g(context2).toString(), Integer.valueOf(accessibilityPosition + 1), Integer.valueOf(accessibilityCount - 1));
        }
        if (strE != null) {
            v80.b.e(this.view, strE);
        }
    }
}
