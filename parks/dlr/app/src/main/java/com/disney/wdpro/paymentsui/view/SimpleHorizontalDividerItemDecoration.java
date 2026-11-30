package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/SimpleHorizontalDividerItemDecoration;", "Landroidx/recyclerview/widget/i;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SimpleHorizontalDividerItemDecoration extends androidx.recyclerview.widget.i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleHorizontalDividerItemDecoration(@NotNull Context context) {
        super(context, 1);
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawable = context.getDrawable(com.disney.wdpro.d.payment_list_gray_line_separator);
        if (drawable != null) {
            setDrawable(drawable);
        }
    }
}
