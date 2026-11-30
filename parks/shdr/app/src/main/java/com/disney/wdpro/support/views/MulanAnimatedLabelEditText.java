package com.disney.wdpro.support.views;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.view.ViewGroupKt;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.disney.wdpro.support.R;
import com.google.android.material.textview.MaterialTextView;
import com.mobile.auth.gatewayauth.Constant;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u00100\u001a\u00020(H\u0016J\u001a\u00101\u001a\u00020(2\u0006\u00102\u001a\u00020\u00072\b\u00103\u001a\u0004\u0018\u000104H\u0016J\u0018\u00105\u001a\u00020\u001b2\u0006\u00106\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u0007H\u0014J0\u00108\u001a\u00020\u001b2\u0006\u00109\u001a\u00020(2\u0006\u0010:\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u0007H\u0014J\u0006\u0010>\u001a\u00020\u001bJ\u0006\u0010?\u001a\u00020\u001bR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u001e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0016@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u0018\u0010\u0019R$\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u001c8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\"\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u001c8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R$\u0010%\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u001c8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010!R$\u0010)\u001a\u00020(2\u0006\u0010\u0015\u001a\u00020(@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010.\u001a\u00020(2\u0006\u0010\u0015\u001a\u00020(@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010+\"\u0004\b/\u0010-¨\u0006@"}, d2 = {"Lcom/disney/wdpro/support/views/MulanAnimatedLabelEditText;", "Landroid/view/ViewGroup;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "hiddenLabelTv", "Lcom/google/android/material/textview/MaterialTextView;", "labelTv", "innerEditText", "Landroidx/appcompat/widget/AppCompatEditText;", "getInnerEditText", "()Landroidx/appcompat/widget/AppCompatEditText;", "animator", "Landroid/animation/ObjectAnimator;", "kotlin.jvm.PlatformType", "Landroid/animation/ObjectAnimator;", UIProperty.action_value, "", "fraction", "setFraction", "(F)V", "animateByFraction", "", "", "text", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "labelText", "getLabelText", "setLabelText", "hintText", "getHintText", "setHintText", "", "enableLabel", "getEnableLabel", "()Z", "setEnableLabel", "(Z)V", Constant.API_PARAMS_KEY_ENABLE, "setEnable", "isFocused", "requestFocus", "direction", "previouslyFocusedRect", "Landroid/graphics/Rect;", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onLayout", "changed", CmcdData.Factory.STREAM_TYPE_LIVE, "t", UIProperty.r, "b", "animateLabelToTop", "animateLabelToCenter", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MulanAnimatedLabelEditText extends ViewGroup {
    private final ObjectAnimator animator;
    private boolean enableLabel;
    private float fraction;
    private final MaterialTextView hiddenLabelTv;
    private final AppCompatEditText innerEditText;
    private boolean isEnable;
    private final MaterialTextView labelTv;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MulanAnimatedLabelEditText(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MulanAnimatedLabelEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MulanAnimatedLabelEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "fraction", 0.0f);
        objectAnimatorOfFloat.setInterpolator(new FastOutSlowInInterpolator());
        objectAnimatorOfFloat.setDuration(350L);
        this.animator = objectAnimatorOfFloat;
        View viewInflate = View.inflate(context, R.layout.mulan_animated_laybel_edit_text, this);
        this.hiddenLabelTv = (MaterialTextView) viewInflate.findViewById(R.id.hiddenLabelTv);
        this.labelTv = (MaterialTextView) viewInflate.findViewById(R.id.labelTv);
        this.innerEditText = (AppCompatEditText) viewInflate.findViewById(R.id.innerEditText);
        this.enableLabel = true;
        this.isEnable = true;
    }

    public /* synthetic */ MulanAnimatedLabelEditText(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void animateByFraction() {
        this.labelTv.setTextSize(((1.0f - this.fraction) * 6.0f) + 10.0f);
        this.innerEditText.setAlpha(this.fraction);
    }

    private final void setFraction(float f) {
        this.fraction = f;
        animateByFraction();
    }

    public final void animateLabelToCenter() {
        if (this.enableLabel) {
            this.animator.setFloatValues(this.fraction, 0.0f);
            this.animator.start();
        }
    }

    public final void animateLabelToTop() {
        if (this.enableLabel) {
            this.animator.setFloatValues(this.fraction, 1.0f);
            this.animator.start();
        }
    }

    public final boolean getEnableLabel() {
        return this.enableLabel;
    }

    public final String getHintText() {
        return this.innerEditText.getHint().toString();
    }

    public final AppCompatEditText getInnerEditText() {
        return this.innerEditText;
    }

    public final String getLabelText() {
        return this.labelTv.getText().toString();
    }

    public final String getText() {
        return String.valueOf(this.innerEditText.getText());
    }

    /* JADX INFO: renamed from: isEnable, reason: from getter */
    public final boolean getIsEnable() {
        return this.isEnable;
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.innerEditText.isFocused();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        if (!this.enableLabel) {
            AppCompatEditText appCompatEditText = this.innerEditText;
            appCompatEditText.layout(0, 0, appCompatEditText.getMeasuredWidth(), getHeight());
            return;
        }
        int height = (int) (((getHeight() - this.labelTv.getMeasuredHeight()) / 2) * (1 - this.fraction));
        this.labelTv.layout(0, height, this.labelTv.getMeasuredWidth(), this.labelTv.getMeasuredHeight() + height);
        MaterialTextView materialTextView = this.hiddenLabelTv;
        materialTextView.layout(0, 0, materialTextView.getMeasuredWidth(), this.hiddenLabelTv.getMeasuredHeight());
        this.innerEditText.layout(0, getHeight() - this.innerEditText.getMeasuredHeight(), this.innerEditText.getMeasuredWidth(), getHeight());
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        Iterator it = ViewGroupKt.getChildren(this).iterator();
        while (it.hasNext()) {
            measureChild((View) it.next(), ViewGroup.getChildMeasureSpec(widthMeasureSpec, getPaddingStart() + getPaddingEnd(), -1), ViewGroup.getChildMeasureSpec(heightMeasureSpec, getPaddingTop() + getPaddingBottom(), -2));
        }
        if (this.enableLabel) {
            setMeasuredDimension(this.innerEditText.getMeasuredWidth(), this.hiddenLabelTv.getMeasuredHeight() + this.innerEditText.getMeasuredHeight());
        } else {
            setMeasuredDimension(this.innerEditText.getMeasuredWidth(), this.innerEditText.getMeasuredHeight());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int direction, Rect previouslyFocusedRect) {
        return this.innerEditText.requestFocus(direction, previouslyFocusedRect);
    }

    public final void setEnable(boolean z) {
        this.isEnable = z;
        this.innerEditText.setEnabled(z);
    }

    public final void setEnableLabel(boolean z) {
        this.enableLabel = z;
        if (z) {
            this.labelTv.setVisibility(0);
        } else {
            setFraction(1.0f);
            this.labelTv.setVisibility(4);
        }
        requestLayout();
    }

    public final void setHintText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.innerEditText.setHint(value);
    }

    public final void setLabelText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.labelTv.setText(value);
        this.hiddenLabelTv.setText(value);
    }

    public final void setText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.innerEditText.setText(value);
    }
}
