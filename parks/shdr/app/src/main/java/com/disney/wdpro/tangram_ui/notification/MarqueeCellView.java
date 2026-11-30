package com.disney.wdpro.tangram_ui.notification;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.tangram_ui.R;
import com.google.android.material.textview.MaterialTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u001e\u001a\u00020\u001fH\u0002R\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/disney/wdpro/tangram_ui/notification/MarqueeCellView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "marqueeView", "Lcom/disney/wdpro/tangram_ui/notification/CustomizeMarqueeView;", "getMarqueeView", "()Lcom/disney/wdpro/tangram_ui/notification/CustomizeMarqueeView;", "setMarqueeView", "(Lcom/disney/wdpro/tangram_ui/notification/CustomizeMarqueeView;)V", "moreLayout", "Landroidx/appcompat/widget/LinearLayoutCompat;", "getMoreLayout", "()Landroidx/appcompat/widget/LinearLayoutCompat;", "setMoreLayout", "(Landroidx/appcompat/widget/LinearLayoutCompat;)V", "titleText", "Lcom/google/android/material/textview/MaterialTextView;", "getTitleText", "()Lcom/google/android/material/textview/MaterialTextView;", "setTitleText", "(Lcom/google/android/material/textview/MaterialTextView;)V", "init", "", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MarqueeCellView extends ConstraintLayout {
    public CustomizeMarqueeView marqueeView;
    public LinearLayoutCompat moreLayout;
    public MaterialTextView titleText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarqueeCellView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        init();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarqueeCellView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        init();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarqueeCellView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        init();
    }

    private final void init() {
        View viewInflate = View.inflate(getContext(), R.layout.view_marquee_cell_wrapper, this);
        setMarqueeView((CustomizeMarqueeView) viewInflate.findViewById(R.id.marquee_view));
        setMoreLayout((LinearLayoutCompat) viewInflate.findViewById(R.id.message_more_layout));
        setTitleText((MaterialTextView) viewInflate.findViewById(R.id.message_title_textview));
        if (AccessibilityUtil.getInstance(getMarqueeView().getContext()).isAccessibilityService()) {
            getMarqueeView().stopFlipping();
        } else {
            getMarqueeView().startFlipping();
        }
    }

    public final CustomizeMarqueeView getMarqueeView() {
        CustomizeMarqueeView customizeMarqueeView = this.marqueeView;
        if (customizeMarqueeView != null) {
            return customizeMarqueeView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("marqueeView");
        return null;
    }

    public final LinearLayoutCompat getMoreLayout() {
        LinearLayoutCompat linearLayoutCompat = this.moreLayout;
        if (linearLayoutCompat != null) {
            return linearLayoutCompat;
        }
        Intrinsics.throwUninitializedPropertyAccessException("moreLayout");
        return null;
    }

    public final MaterialTextView getTitleText() {
        MaterialTextView materialTextView = this.titleText;
        if (materialTextView != null) {
            return materialTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("titleText");
        return null;
    }

    public final void setMarqueeView(CustomizeMarqueeView customizeMarqueeView) {
        Intrinsics.checkNotNullParameter(customizeMarqueeView, "<set-?>");
        this.marqueeView = customizeMarqueeView;
    }

    public final void setMoreLayout(LinearLayoutCompat linearLayoutCompat) {
        Intrinsics.checkNotNullParameter(linearLayoutCompat, "<set-?>");
        this.moreLayout = linearLayoutCompat;
    }

    public final void setTitleText(MaterialTextView materialTextView) {
        Intrinsics.checkNotNullParameter(materialTextView, "<set-?>");
        this.titleText = materialTextView;
    }
}
