package com.disney.wdpro.facilityui.search;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.n2;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import uo.SAYTCell;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/facilityui/search/c;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "view", "Lcom/disney/wdpro/facilityui/search/p0$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Landroid/view/View;Lcom/disney/wdpro/facilityui/search/p0$a;)V", "Luo/a;", "saytCell", "", "accessibilityPosition", "accessibilityCount", "", "c", "(Luo/a;II)V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lcom/disney/wdpro/facilityui/search/p0$a;", "getListener", "()Lcom/disney/wdpro/facilityui/search/p0$a;", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSAYTCellViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SAYTCellViewHolder.kt\ncom/disney/wdpro/facilityui/search/SAYTCellViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,62:1\n1#2:63\n*E\n"})
public final class c extends RecyclerView.g0 {

    @NotNull
    public static final String PARSE_PREFIX = "0x";

    @NotNull
    private final p0.a listener;

    @NotNull
    private final View view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull View view, @NotNull p0.a aVar) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.view = view;
        this.listener = aVar;
    }

    public final void c(@NotNull SAYTCell saytCell, int accessibilityPosition, int accessibilityCount) {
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
            textView2.setTypeface(saytCell.getIsSearchButton() ? com.disney.wdpro.support.font.a.e(this.view.getContext()) : com.disney.wdpro.support.font.a.d(this.view.getContext()));
        }
        if (saytCell.getIsSearchButton()) {
            strE = com.disney.wdpro.commons.utils.m.a(this.view.getContext().getString(n2.accessibility_search_for_button));
        } else if (saytCell.getText() != null) {
            String string2 = this.view.getContext().getString(n2.accessibility_sayt_list);
            Context context2 = this.view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            strE = com.disney.wdpro.commons.utils.m.e(string2, new Object[]{saytCell.g(context2).toString(), Integer.valueOf(accessibilityPosition + 1), Integer.valueOf(accessibilityCount - 1)});
        }
        if (strE != null) {
            com.disney.wdpro.support.util.b.g(this.view, strE);
        }
    }
}
