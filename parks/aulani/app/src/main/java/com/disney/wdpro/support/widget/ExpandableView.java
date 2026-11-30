package com.disney.wdpro.support.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.AnimUtils;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class ExpandableView extends FrameLayout {
    public static final int ANIMATION_DURATION = 600;
    private int accessibilityExpandableSuffixId;
    private ImageView arrow;
    private int collapsedResId;
    private LinearLayout content;
    private boolean expanded;
    private int expandedResId;
    private View header;
    private AccessibilityDelegateCompat headerAccessibilityDelegate;
    private ImageView icon;
    LayoutInflater inflater;
    private OnExpandableViewToggleListener listener;
    private String tag;
    public String titleText;
    private TextView tvTitle;
    private LinearLayout viewContainer;

    public interface OnExpandableViewToggleListener {
        void onExpandableViewToggled(ExpandableView view, boolean isExpanded);
    }

    public ExpandableView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.headerAccessibilityDelegate = new AccessibilityDelegateCompat() { // from class: com.disney.wdpro.support.widget.ExpandableView.1
            public void onInitializeAccessibilityEvent(View host, AccessibilityEvent event) {
                super.onInitializeAccessibilityEvent(host, event);
                if (event.getEventType() == 32768) {
                    ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(ExpandableView.this.getContext());
                    contentDescriptionBuilder.appendWithSeparator(ExpandableView.this.titleText);
                    if (!ExpandableView.this.expanded) {
                        contentDescriptionBuilder.appendWithSeparator(ExpandableView.this.accessibilityExpandableSuffixId);
                    }
                    AccessibilityUtil.addButtonSuffix(host, contentDescriptionBuilder.toString());
                }
            }
        };
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        this.inflater = layoutInflater;
        layoutInflater.inflate(R.layout.finder_detail_expandable_view, (ViewGroup) this, true);
        init();
        this.expanded = context.obtainStyledAttributes(attrs, R.styleable.ExpandableView, 0, 0).getBoolean(R.styleable.ExpandableView_expanded, false);
        this.header.setOnClickListener(getOnClickListener());
    }

    public void setOnExpandableViewToggleListener(OnExpandableViewToggleListener listener) {
        this.listener = listener;
    }

    public void setValues(int iconResId, String titleText, int arrowClResId, int arrowExpResId, int textColor, View content, int accessibilityExpandableSuffixId) {
        this.viewContainer.setVisibility(0);
        this.titleText = titleText;
        this.tvTitle.setText(titleText);
        this.accessibilityExpandableSuffixId = accessibilityExpandableSuffixId;
        ViewCompat.setAccessibilityDelegate(this.header, this.headerAccessibilityDelegate);
        if (iconResId < 0) {
            this.icon.setVisibility(8);
        } else {
            this.icon.setImageResource(iconResId);
        }
        this.arrow.setImageResource(this.expanded ? arrowExpResId : arrowClResId);
        if (content != null) {
            this.content.removeAllViews();
            this.content.addView(content);
            this.content.setVisibility(this.expanded ? 0 : 8);
        } else {
            this.arrow.setVisibility(8);
        }
        this.collapsedResId = arrowClResId;
        this.expandedResId = arrowExpResId;
        if (textColor != 0) {
            this.tvTitle.setTextColor(textColor);
        }
    }

    public void setValues(String titleText, int arrowClResId, int arrowExpResId, int textColor, View content) {
        setValues(-1, titleText, arrowClResId, arrowExpResId, textColor, content, R.string.accessibility_expandable_suffix);
    }

    public void setValues(int iconResId, String titleText, int arrowClResId, int arrowExpResId, int textColor, View content) {
        setValues(iconResId, titleText, arrowClResId, arrowExpResId, textColor, content, R.string.accessibility_expandable_suffix);
    }

    public void setValues(String titleText, int arrowClResId, int arrowExpResId, int textColor, View content, AccessibilityDelegateCompat headerAccessibilityDelegate) {
        this.headerAccessibilityDelegate = headerAccessibilityDelegate;
        setValues(-1, titleText, arrowClResId, arrowExpResId, textColor, content, R.string.empty_string);
    }

    public boolean isExpanded() {
        return this.expanded;
    }

    public AccessibilityDelegateCompat getHeaderAccessibilityDelegate() {
        return this.headerAccessibilityDelegate;
    }

    private void init() {
        this.header = findViewById(R.id.expandable_view_header);
        this.icon = (ImageView) findViewById(R.id.expandable_view_icon);
        this.tvTitle = (TextView) findViewById(R.id.expandable_view_title);
        this.arrow = (ImageView) findViewById(R.id.expandable_view_arrow);
        this.content = (LinearLayout) findViewById(R.id.expandable_view_expanded_view);
        this.viewContainer = (LinearLayout) findViewById(R.id.expandable_view);
    }

    private View.OnClickListener getOnClickListener() {
        return new View.OnClickListener() { // from class: com.disney.wdpro.support.widget.ExpandableView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m168x213c929e(view);
            }
        };
    }

    /* JADX INFO: renamed from: lambda$getOnClickListener$0$com-disney-wdpro-support-widget-ExpandableView, reason: not valid java name */
    /* synthetic */ void m168x213c929e(View view) {
        toggleExpandedView();
    }

    private void toggleExpandedView() {
        boolean z = this.expanded;
        this.expanded = !z;
        if (z) {
            this.content.setVisibility(8);
            this.arrow.setImageResource(this.collapsedResId);
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.content, AnimUtils.ALPHA_PROPERTY_NAME, 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(600L);
            this.content.setVisibility(0);
            objectAnimatorOfFloat.start();
            this.arrow.setImageResource(this.expandedResId);
        }
        OnExpandableViewToggleListener onExpandableViewToggleListener = this.listener;
        if (onExpandableViewToggleListener != null) {
            onExpandableViewToggleListener.onExpandableViewToggled(this, !this.expanded);
        }
        postDelayed(new Runnable() { // from class: com.disney.wdpro.support.widget.ExpandableView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m169x4370a7f2();
            }
        }, 600L);
    }

    /* JADX INFO: renamed from: lambda$toggleExpandedView$1$com-disney-wdpro-support-widget-ExpandableView, reason: not valid java name */
    /* synthetic */ void m169x4370a7f2() {
        this.content.sendAccessibilityEvent(8);
    }

    private void toggleExpandedViewWithoutAnimation() {
        boolean z = this.expanded;
        this.expanded = !z;
        if (z) {
            this.content.setVisibility(8);
            this.arrow.setImageResource(this.collapsedResId);
        } else {
            this.content.setVisibility(0);
            this.arrow.setImageResource(this.expandedResId);
        }
        OnExpandableViewToggleListener onExpandableViewToggleListener = this.listener;
        if (onExpandableViewToggleListener != null) {
            onExpandableViewToggleListener.onExpandableViewToggled(this, !this.expanded);
        }
    }

    public String getTagString() {
        return this.tag;
    }

    public void setTagString(String tag) {
        this.tag = tag;
    }

    public void expand(boolean isAnimated) {
        if (this.expanded) {
            return;
        }
        if (isAnimated) {
            toggleExpandedView();
        } else {
            toggleExpandedViewWithoutAnimation();
        }
    }

    public void expand() {
        expand(true);
    }

    public void collapse(boolean isAnimated) {
        if (this.expanded) {
            if (isAnimated) {
                toggleExpandedView();
            } else {
                toggleExpandedViewWithoutAnimation();
            }
        }
    }

    public void collapse() {
        collapse(true);
    }

    public void setTitleContentDescription(String contentDescription) {
        this.titleText = contentDescription;
        this.tvTitle.setContentDescription(contentDescription);
    }

    public void setTitleContentDescription(int contentDescription) {
        setTitleContentDescription(getContext().getString(contentDescription));
    }
}
