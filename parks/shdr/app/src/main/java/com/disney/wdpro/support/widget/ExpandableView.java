package com.disney.wdpro.support.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.support.R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class ExpandableView extends FrameLayout {
    public static final int ANIMATION_DURATION = 600;
    private View expandableDividerView;
    private boolean expanded;
    private OnExpandableViewToggleListener listener;
    private ImageView mArrow;
    private int mCollapsedResId;
    private LinearLayout mContent;
    private int mExpandedResId;
    private ImageView mIcon;
    LayoutInflater mInflater;
    private String mTag;
    private TextView mTitle;
    private LinearLayout mViewContainer;

    public interface OnExpandableViewToggleListener {
        void onExpandableViewToggled(ExpandableView expandableView, boolean z);
    }

    public ExpandableView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        this.mInflater = layoutInflater;
        layoutInflater.inflate(R.layout.finder_detail_expandable_view, (ViewGroup) this, true);
        init();
        this.mViewContainer.setOnClickListener(getOnClickListener());
    }

    private View.OnClickListener getOnClickListener() {
        return new View.OnClickListener() { // from class: com.disney.wdpro.support.widget.ExpandableView.1
            @Override // android.view.View.OnClickListener
            @SensorsDataInstrumented
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                ExpandableView expandableView = ExpandableView.this;
                expandableView.toggleExpandedView(expandableView.expanded);
                ExpandableView expandableView2 = ExpandableView.this;
                expandableView2.expanded = !expandableView2.expanded;
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
            }
        };
    }

    private void init() {
        this.mIcon = (ImageView) findViewById(R.id.expandable_view_icon);
        this.mTitle = (TextView) findViewById(R.id.expandable_view_title);
        this.mArrow = (ImageView) findViewById(R.id.expandable_view_arrow);
        this.mContent = (LinearLayout) findViewById(R.id.expandable_view_expanded_view);
        this.mViewContainer = (LinearLayout) findViewById(R.id.expandable_view);
        this.expandableDividerView = findViewById(R.id.expandableDividerView);
        this.expanded = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toggleExpandedView(boolean z) {
        if (z) {
            this.mContent.setVisibility(8);
            this.mArrow.setImageResource(this.mCollapsedResId);
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mContent, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(600L);
            this.mContent.setVisibility(0);
            objectAnimatorOfFloat.start();
            this.mArrow.setImageResource(this.mExpandedResId);
        }
        OnExpandableViewToggleListener onExpandableViewToggleListener = this.listener;
        if (onExpandableViewToggleListener != null) {
            onExpandableViewToggleListener.onExpandableViewToggled(this, !z);
        }
        postDelayed(new Runnable() { // from class: com.disney.wdpro.support.widget.ExpandableView.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ExpandableView.this.sendAccessibilityEvent(32768);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, 600L);
    }

    public String getTagString() {
        return this.mTag;
    }

    public void setOnExpandableViewToggleListener(OnExpandableViewToggleListener onExpandableViewToggleListener) {
        this.listener = onExpandableViewToggleListener;
    }

    public void setTagString(String str) {
        this.mTag = str;
    }

    public void setTitleContentDescription(int i) {
        this.mTitle.setContentDescription(getContext().getString(i));
    }

    public void setTitleContentDescription(String str) {
        this.mTitle.setContentDescription(str);
    }

    public void setValues(int i, String str, int i2, int i3, int i4, View view) {
        this.mViewContainer.setVisibility(0);
        this.mTitle.setText(str);
        if (i < 0) {
            this.mIcon.setVisibility(8);
        } else {
            this.mIcon.setImageResource(i);
        }
        this.mArrow.setImageResource(i2);
        if (view != null) {
            this.mContent.removeAllViews();
            this.mContent.addView(view);
            this.mViewContainer.setOnClickListener(getOnClickListener());
        } else {
            this.mArrow.setVisibility(8);
            this.mViewContainer.setOnClickListener(null);
        }
        this.mCollapsedResId = i2;
        this.mExpandedResId = i3;
        if (i4 != 0) {
            this.mTitle.setTextColor(i4);
        }
    }

    public void setValues(String str, int i, int i2, int i3, View view) {
        setValues(-1, str, i, i2, i3, view);
    }

    public void setValues(String str, View view) {
        setValues(-1, str, R.drawable.shdr_mulan_arrow_down_icon, R.drawable.shdr_mulan_arrow_up_icon, getContext().getColor(R.color.shdr_mulan_gray_eighty), view);
    }

    public void showExpandableDivider(boolean z) {
        this.expandableDividerView.setVisibility(z ? 0 : 8);
    }
}
