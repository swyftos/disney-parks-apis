package com.disney.wdpro.glimmer.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.disney.wdpro.glimmer.R$styleable;
import com.disney.wdpro.glimmer.databinding.ViewBindTicketFailedBinding;
import com.disney.wdpro.glimmer.utils.ColorUtils;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rJ\u0012\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002J.\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0014J\u0006\u0010\u0018\u001a\u00020\u000fJ\u0006\u0010\u0019\u001a\u00020\u000fR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/glimmer/widget/BindTicketAlertView;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewBinding", "Lcom/disney/wdpro/glimmer/databinding/ViewBindTicketFailedBinding;", "onActionListener", "Lcom/disney/wdpro/glimmer/widget/BindTicketAlertView$OnActionListener;", "setOnActionListener", "", "listener", "initAttrsAndContent", "setViewsCopy", "title", "", "content", "firstButton", "secondButton", "dismiss", "show", "OnActionListener", "glimmer-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BindTicketAlertView extends RelativeLayout {
    private OnActionListener onActionListener;
    private ViewBindTicketFailedBinding viewBinding;

    public interface OnActionListener {
        void onLater();

        void onRefresh();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BindTicketAlertView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindTicketAlertView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewBinding = ViewBindTicketFailedBinding.inflate(LayoutInflater.from(context), this, true);
        initAttrsAndContent(attributeSet);
        dismiss();
        this.viewBinding.btnRefresh.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.glimmer.widget.BindTicketAlertView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BindTicketAlertView._init_$lambda$0(this.f$0, view);
            }
        });
        this.viewBinding.btnLater.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.glimmer.widget.BindTicketAlertView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BindTicketAlertView._init_$lambda$1(this.f$0, view);
            }
        });
    }

    public /* synthetic */ BindTicketAlertView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(BindTicketAlertView bindTicketAlertView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        OnActionListener onActionListener = bindTicketAlertView.onActionListener;
        if (onActionListener != null) {
            onActionListener.onRefresh();
        }
        bindTicketAlertView.dismiss();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(BindTicketAlertView bindTicketAlertView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        OnActionListener onActionListener = bindTicketAlertView.onActionListener;
        if (onActionListener != null) {
            onActionListener.onLater();
        }
        bindTicketAlertView.dismiss();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void initAttrsAndContent(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.BindTicketAlertView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.BindTicketAlertView_alert_title);
        String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.BindTicketAlertView_alert_content);
        String string3 = typedArrayObtainStyledAttributes.getString(R$styleable.BindTicketAlertView_alert_firstButton);
        String string4 = typedArrayObtainStyledAttributes.getString(R$styleable.BindTicketAlertView_alert_secondButton);
        typedArrayObtainStyledAttributes.recycle();
        ViewBindTicketFailedBinding viewBindTicketFailedBinding = this.viewBinding;
        viewBindTicketFailedBinding.errorTitleTextView.setText(string);
        viewBindTicketFailedBinding.contentTextView.setText(string2);
        viewBindTicketFailedBinding.btnRefresh.setText(string3);
        viewBindTicketFailedBinding.btnLater.setText(string4);
    }

    public final void dismiss() {
        this.viewBinding.getRoot().setVisibility(8);
    }

    public final void setOnActionListener(OnActionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onActionListener = listener;
    }

    public final void setViewsCopy(String title, String content, String firstButton, String secondButton) {
        ViewBindTicketFailedBinding viewBindTicketFailedBinding = this.viewBinding;
        viewBindTicketFailedBinding.errorTitleTextView.setText(title);
        viewBindTicketFailedBinding.contentTextView.setText(content);
        viewBindTicketFailedBinding.btnRefresh.setText(firstButton);
        viewBindTicketFailedBinding.btnLater.setText(secondButton);
        ColorUtils colorUtils = ColorUtils.INSTANCE;
        MaterialTextView errorTitleTextView = viewBindTicketFailedBinding.errorTitleTextView;
        Intrinsics.checkNotNullExpressionValue(errorTitleTextView, "errorTitleTextView");
        colorUtils.setTextViewStyles(errorTitleTextView, new float[]{0.02f, 0.31f, 0.64f, 0.99f});
    }

    public final void show() {
        this.viewBinding.getRoot().setVisibility(0);
    }
}
