package com.disney.wdpro.facilityui.search;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.facilityui.o2;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uo.SuggestedSearchCellModel;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0018\u001a\n \u0017*\u0004\u0018\u00010\u00160\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/facilityui/search/o0;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "view", "Lcom/disney/wdpro/facilityui/search/p0$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Landroid/view/View;Lcom/disney/wdpro/facilityui/search/p0$a;)V", "Luo/b;", "searchSuggestion", "", "itemPosition", "accessibilityCount", "", "d", "(Luo/b;II)V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lcom/disney/wdpro/facilityui/search/p0$a;", "getListener", "()Lcom/disney/wdpro/facilityui/search/p0$a;", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "searchSuggestionCellText", "Landroid/widget/TextView;", "f", "()Landroid/widget/TextView;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class o0 extends RecyclerView.g0 {

    @NotNull
    private final p0.a listener;
    private final TextView searchSuggestionCellText;

    @NotNull
    private final View view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(@NotNull View view, @NotNull p0.a aVar) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.view = view;
        this.listener = aVar;
        this.searchSuggestionCellText = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.suggested_search_cell_text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(o0 o0Var, SuggestedSearchCellModel suggestedSearchCellModel, int i, View view) {
        o0Var.listener.B(suggestedSearchCellModel, i);
    }

    public final void d(@NotNull final SuggestedSearchCellModel searchSuggestion, final int itemPosition, int accessibilityCount) {
        Intrinsics.checkNotNullParameter(searchSuggestion, "searchSuggestion");
        String text = searchSuggestion.getText();
        if (searchSuggestion.getIsHeader()) {
            this.view.setOnClickListener(null);
            View view = this.view;
            view.setContentDescription(com.disney.wdpro.commons.utils.m.e(view.getContext().getString(n2.accessibility_heading), new Object[]{text}));
            androidx.core.widget.i.n(this.searchSuggestionCellText, o2.TWDCFont_Light_B2_G);
        } else {
            this.view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.search.n0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    o0.e(this.a, searchSuggestion, itemPosition, view2);
                }
            });
            com.disney.wdpro.support.util.b.g(this.view, com.disney.wdpro.commons.utils.m.e(this.view.getContext().getString(n2.accessibility_search_list), new Object[]{text, Integer.valueOf(itemPosition), Integer.valueOf(accessibilityCount - 1)}));
            androidx.core.widget.i.n(this.searchSuggestionCellText, o2.TWDCFont_Light_B2_B);
        }
        this.searchSuggestionCellText.setText(text);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final TextView getSearchSuggestionCellText() {
        return this.searchSuggestionCellText;
    }
}
