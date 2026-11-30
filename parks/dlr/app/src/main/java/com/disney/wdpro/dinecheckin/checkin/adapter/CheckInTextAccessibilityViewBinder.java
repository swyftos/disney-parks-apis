package com.disney.wdpro.dinecheckin.checkin.adapter;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.dinecheckin.dine.adapter.da.CacheViewHolder;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredAccessibilityViewBinder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/adapter/CheckInTextAccessibilityViewBinder;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/WiredAccessibilityViewBinder;", "Lcom/disney/wdpro/dinecheckin/checkin/adapter/CheckInTextViewBinder$Model;", "<init>", "()V", "onBindViewHolderAccessibility", "", "holder", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/CacheViewHolder;", "item", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInTextAccessibilityViewBinder extends WiredAccessibilityViewBinder<CheckInTextViewBinder.Model> {
    public static final int $stable = 0;

    @Inject
    public CheckInTextAccessibilityViewBinder() {
    }

    @Override // com.disney.wdpro.dinecheckin.dine.adapter.da.WiredAccessibilityViewBinder
    public void onBindViewHolderAccessibility(@NotNull CacheViewHolder holder, @NotNull CheckInTextViewBinder.Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        View view = ((RecyclerView.g0) holder).itemView;
        TextView textView = view instanceof TextView ? (TextView) view : null;
        if (textView != null) {
            textView.setContentDescription(item.getText());
            if (item.getSendAccessibilityFocusOnInitialBind()) {
                item.setSendAccessibilityFocusOnInitialBind(false);
                ViewExtKt.sendAccessibilityFocusDelayed$default(textView, 0L, 1, null);
            }
        }
    }
}
