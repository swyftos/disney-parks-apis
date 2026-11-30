package com.disney.wdpro.dinecheckin.dine.adapter.da;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.dinecheckin.R;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/dine/adapter/da/ResultsHeaderAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/ResultsHeaderRecyclerModel;", "<init>", "()V", "holder", "item", "", "onBindViewHolderAccessibility", "(Landroidx/recyclerview/widget/RecyclerView$g0;Lcom/disney/wdpro/dinecheckin/dine/adapter/da/ResultsHeaderRecyclerModel;)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResultsHeaderAccessibilityDA implements com.disney.wdpro.commons.adapter.a<RecyclerView.g0, ResultsHeaderRecyclerModel> {
    public static final int $stable = 0;

    @Inject
    public ResultsHeaderAccessibilityDA() {
    }

    public void onBindViewHolderAccessibility(@NotNull RecyclerView.g0 holder, @NotNull ResultsHeaderRecyclerModel item) {
        TextView textView;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        View view = holder.itemView;
        if (view == null || (textView = (TextView) view.findViewById(R.id.diningSearchResultTitle)) == null || !item.getFocusOnAccessibility()) {
            return;
        }
        item.setFocusOnAccessibility(false);
        ViewExtKt.sendAccessibilityFocusDelayed$default(textView, 0L, 1, null);
    }
}
