package com.disney.wdpro.opp.dine.ui.widget.expandable;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.util.AnimUtils;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.support.font.a;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class SnowballExpandableWithHeaderView extends CommonExpandableContainerWithHeader implements CommonExpandableLayout.BeforeStartAnimationListener, CommonExpandableLayout.OnExpandableViewToggleListener {
    private static final float ARROW_DEGREES_FROM = 180.0f;
    private static final float ARROW_DEGREES_TO = 0.0f;
    protected ImageView clickableArrowImg;
    private ExpandableViewActions expandableViewActions;
    protected int headerStyleFont;
    protected int headerStyleResId;
    protected int headerValueResId;
    protected TextView txtViewTitle;

    public interface ExpandableViewActions {
        void onExpandableViewItemClick();
    }

    public SnowballExpandableWithHeaderView(Context context) {
        super(context);
    }

    @Override // com.disney.wdpro.opp.dine.ui.widget.expandable.CommonExpandableLayout.BeforeStartAnimationListener
    public List<Animator> addPropertiesToAnimate(boolean z) {
        ObjectAnimator objectAnimatorOfFloat = z ? ObjectAnimator.ofFloat(this.clickableArrowImg, "rotation", AnimUtils.SCALE_DOWN, ARROW_DEGREES_FROM) : ObjectAnimator.ofFloat(this.clickableArrowImg, "rotation", ARROW_DEGREES_FROM, AnimUtils.SCALE_DOWN);
        ArrayList arrayListI = n1.i();
        arrayListI.add(objectAnimatorOfFloat);
        return arrayListI;
    }

    @Override // com.disney.wdpro.opp.dine.ui.widget.expandable.CommonExpandableContainerWithHeader, com.disney.wdpro.opp.dine.ui.widget.expandable.CommonExpandableLayout
    protected void extractArgs(Context context, AttributeSet attributeSet) {
        super.extractArgs(context, attributeSet);
        if (-1 == this.expandableContentResourceId) {
            throw new IllegalArgumentException("You must set a 'expandableContentResourceId' in the layout");
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SnowballExpandableWithHeaderView, 0, 0);
        try {
            this.headerValueResId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SnowballExpandableWithHeaderView_oppHeaderText, -1);
            this.headerStyleResId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SnowballExpandableWithHeaderView_oppHeaderTextStyle, R.style.TWDCFont_Light_B2_B);
            this.headerStyleFont = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SnowballExpandableWithHeaderView_oppHeaderTextFont, R.font.twdc_font_light);
            typedArrayObtainStyledAttributes.recycle();
            if (-1 == this.headerResourceId) {
                this.headerResourceId = R.layout.common_custom_expandable_header;
            }
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // com.disney.wdpro.opp.dine.ui.widget.expandable.CommonExpandableContainerWithHeader, com.disney.wdpro.opp.dine.ui.widget.expandable.CommonExpandableLayout
    protected void init(Context context, AttributeSet attributeSet, int i) {
        super.init(context, attributeSet, i);
        this.txtViewTitle = (TextView) findViewById(R.id.expandable_copy_title);
        this.clickableArrowImg = (ImageView) findViewById(R.id.expandable_copy_arrow);
        setTxtViewTitle(this.headerValueResId);
        CommonExpandableLayout commonExpandableLayout = (CommonExpandableLayout) this.expandableContainer;
        commonExpandableLayout.setBeforeStartAnimationListener(this);
        commonExpandableLayout.setOnExpandableViewToggleListener(this);
    }

    @Override // com.disney.wdpro.opp.dine.ui.widget.expandable.CommonExpandableLayout.OnExpandableViewToggleListener
    public void onCollapsed(boolean z) {
        ExpandableViewActions expandableViewActions = this.expandableViewActions;
        if (expandableViewActions != null) {
            expandableViewActions.onExpandableViewItemClick();
        }
    }

    @Override // com.disney.wdpro.opp.dine.ui.widget.expandable.CommonExpandableLayout.OnExpandableViewToggleListener
    public void onExpanded(boolean z) {
        if (!z) {
            this.expandableHeaderContainer.post(new Runnable() { // from class: com.disney.wdpro.opp.dine.ui.widget.expandable.SnowballExpandableWithHeaderView.1
                @Override // java.lang.Runnable
                public void run() {
                    SnowballExpandableWithHeaderView.this.expandableHeaderContainer.requestFocus();
                    SnowballExpandableWithHeaderView.this.expandableHeaderContainer.sendAccessibilityEvent(8);
                }
            });
        }
        ExpandableViewActions expandableViewActions = this.expandableViewActions;
        if (expandableViewActions != null) {
            expandableViewActions.onExpandableViewItemClick();
        }
    }

    public void setExpandableViewActions(ExpandableViewActions expandableViewActions) {
        this.expandableViewActions = expandableViewActions;
    }

    @Override // com.disney.wdpro.opp.dine.ui.widget.expandable.CommonExpandableLayout
    public void setOnExpandableViewToggleListener(CommonExpandableLayout.OnExpandableViewToggleListener onExpandableViewToggleListener) {
        ((CommonExpandableLayout) this.expandableContainer).setOnExpandableViewToggleListener(onExpandableViewToggleListener);
    }

    public void setTxtViewTitle(int i) {
        Context context = this.txtViewTitle.getContext();
        if (i != -1) {
            this.txtViewTitle.setText(i);
            d dVar = new d(context);
            dVar.f(context.getString(i));
            dVar.a(R.string.accessibility_button_suffix);
            this.txtViewTitle.setContentDescription(dVar.p());
            this.txtViewTitle.setTextAppearance(getContext(), this.headerStyleResId);
            this.txtViewTitle.setTypeface(a.h(getContext(), this.headerStyleFont));
        }
    }

    public SnowballExpandableWithHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SnowballExpandableWithHeaderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
