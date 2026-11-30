package com.disney.wdpro.my_plans_ui.util;

import android.text.style.ClickableSpan;
import android.view.View;
import com.disney.wdpro.support.views.n;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/util/DebouncedClickableSpan;", "Landroid/text/style/ClickableSpan;", "", "minimumInterval", "<init>", "(J)V", "Landroid/view/View;", "widget", "", "onClick", "(Landroid/view/View;)V", "onDebouncedSpanClick", "Lcom/disney/wdpro/support/views/n;", "debouncedOnClickListener", "Lcom/disney/wdpro/support/views/n;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class DebouncedClickableSpan extends ClickableSpan {

    @NotNull
    private final n debouncedOnClickListener;

    public DebouncedClickableSpan(long j) {
        this.debouncedOnClickListener = new n(j) { // from class: com.disney.wdpro.my_plans_ui.util.DebouncedClickableSpan.1
            public void onDebouncedClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.onDebouncedSpanClick(v);
            }
        };
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NotNull View widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.debouncedOnClickListener.onClick(widget);
    }

    public abstract void onDebouncedSpanClick(@NotNull View widget);
}
