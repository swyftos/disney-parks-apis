package com.disney.wdpro.myplanrevamp.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.Glide;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.databinding.DisneyTitleBarLayoutBinding;
import com.disney.wdpro.support.util.ColorUtil;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010#\u001a\u00020\f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u001c\u0010%\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'J\u0010\u0010)\u001a\u00020\f2\b\u0010*\u001a\u0004\u0018\u00010'J\u0016\u0010+\u001a\u00020\f2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020-J\u0012\u0010/\u001a\u00020\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u00100\u001a\u00020\fH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\"\u0010 ¨\u00061"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/widget/DisneyTitleBarView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "bindingView", "Lcom/disney/wdpro/myplanrevamp/databinding/DisneyTitleBarLayoutBinding;", "onRightLayoutClick", "Lkotlin/Function0;", "", "backIv", "Landroid/widget/ImageView;", "getBackIv", "()Landroid/widget/ImageView;", "rightIv", "getRightIv", "secondRightIv", "getSecondRightIv", "titleTv", "Landroid/widget/TextView;", "getTitleTv", "()Landroid/widget/TextView;", "titleBarCl", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getTitleBarCl", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "bottomDivider", "Landroid/view/View;", "getBottomDivider", "()Landroid/view/View;", "matchBottomDivider", "getMatchBottomDivider", "setRightLayoutOnClickListener", "listener", "setRightText", "text", "", "textColor", "setRightIcon", "iconUrl", "setRightIconSize", UIProperty.width, "", UIProperty.height, "initView", "initViewClickListener", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DisneyTitleBarView extends FrameLayout {
    private DisneyTitleBarLayoutBinding bindingView;
    private Function0 onRightLayoutClick;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisneyTitleBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.bindingView = DisneyTitleBarLayoutBinding.inflate(LayoutInflater.from(context), this, true);
        initView(attributeSet);
        initViewClickListener();
    }

    private final void initView(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.DisneyTitleBarView);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.DisneyTitleBarView_title_bar_left_icon, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.DisneyTitleBarView_title_bar_right_icon, 0);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.DisneyTitleBarView_title_bar_second_right_icon, 0);
        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.DisneyTitleBarView_title_bar_title, 0);
        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.DisneyTitleBarView_title_bar_right_text, 0);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.DisneyTitleBarView_title_bar_divider_is_visible, false);
        this.bindingView.rightLl.setVisibility(8);
        if (resourceId != 0) {
            this.bindingView.backIv.setImageResource(resourceId);
        }
        if (resourceId2 != 0) {
            this.bindingView.rightLl.setVisibility(0);
            this.bindingView.rightIv.setImageResource(resourceId2);
        } else {
            this.bindingView.rightIv.setVisibility(8);
        }
        if (resourceId3 != 0) {
            this.bindingView.rightLl.setVisibility(0);
            this.bindingView.secondRightIv.setVisibility(0);
            this.bindingView.secondRightIv.setImageResource(resourceId3);
        }
        if (resourceId4 != 0) {
            this.bindingView.titleTv.setText(getContext().getString(resourceId4));
        }
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.DisneyTitleBarView_title_bar_title_color, 0);
        if (color != 0) {
            this.bindingView.titleTv.setTextColor(color);
        }
        if (resourceId5 != 0) {
            this.bindingView.rightLl.setVisibility(0);
            this.bindingView.rightTv.setText(getContext().getString(resourceId5));
        }
        int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.DisneyTitleBarView_title_bar_background_color, 0);
        if (color2 != 0) {
            this.bindingView.titleBarCl.setBackgroundColor(color2);
        }
        this.bindingView.bottomDivider.setVisibility(z ? 0 : 8);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void initViewClickListener() {
        this.bindingView.rightLl.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.widget.DisneyTitleBarView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DisneyTitleBarView.initViewClickListener$lambda$1(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initViewClickListener$lambda$1(DisneyTitleBarView disneyTitleBarView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        Function0 function0 = disneyTitleBarView.onRightLayoutClick;
        if (function0 != null) {
            function0.mo3339invoke();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public static /* synthetic */ void setRightText$default(DisneyTitleBarView disneyTitleBarView, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        disneyTitleBarView.setRightText(str, str2);
    }

    public final ImageView getBackIv() {
        AppCompatImageView backIv = this.bindingView.backIv;
        Intrinsics.checkNotNullExpressionValue(backIv, "backIv");
        return backIv;
    }

    public final View getBottomDivider() {
        View bottomDivider = this.bindingView.bottomDivider;
        Intrinsics.checkNotNullExpressionValue(bottomDivider, "bottomDivider");
        return bottomDivider;
    }

    public final View getMatchBottomDivider() {
        View matchBottomDivider = this.bindingView.matchBottomDivider;
        Intrinsics.checkNotNullExpressionValue(matchBottomDivider, "matchBottomDivider");
        return matchBottomDivider;
    }

    public final ImageView getRightIv() {
        AppCompatImageView rightIv = this.bindingView.rightIv;
        Intrinsics.checkNotNullExpressionValue(rightIv, "rightIv");
        return rightIv;
    }

    public final ImageView getSecondRightIv() {
        AppCompatImageView secondRightIv = this.bindingView.secondRightIv;
        Intrinsics.checkNotNullExpressionValue(secondRightIv, "secondRightIv");
        return secondRightIv;
    }

    public final ConstraintLayout getTitleBarCl() {
        ConstraintLayout titleBarCl = this.bindingView.titleBarCl;
        Intrinsics.checkNotNullExpressionValue(titleBarCl, "titleBarCl");
        return titleBarCl;
    }

    public final TextView getTitleTv() {
        MaterialTextView titleTv = this.bindingView.titleTv;
        Intrinsics.checkNotNullExpressionValue(titleTv, "titleTv");
        return titleTv;
    }

    public final void setRightIcon(String iconUrl) {
        if (iconUrl == null || iconUrl.length() == 0) {
            return;
        }
        this.bindingView.rightIv.setVisibility(0);
        this.bindingView.rightLl.setVisibility(0);
        Glide.with(getContext()).load(iconUrl).into(this.bindingView.rightIv);
    }

    public final void setRightIconSize(int width, int height) {
        if (width <= 0 || height <= 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.bindingView.rightIv.getLayoutParams();
        layoutParams.width = width;
        layoutParams.height = height;
        this.bindingView.rightIv.setLayoutParams(layoutParams);
    }

    public final void setRightLayoutOnClickListener(Function0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onRightLayoutClick = listener;
    }

    public final void setRightText(String text, String textColor) {
        this.bindingView.rightTv.setText(text != null ? text : "");
        if (ColorUtil.INSTANCE.isValidColorFormat(textColor)) {
            MaterialTextView materialTextView = this.bindingView.rightTv;
            Intrinsics.checkNotNull(textColor);
            materialTextView.setTextColor(Color.parseColor(textColor));
        }
        this.bindingView.rightLl.setVisibility((text == null || text.length() == 0) ? 8 : 0);
    }
}
