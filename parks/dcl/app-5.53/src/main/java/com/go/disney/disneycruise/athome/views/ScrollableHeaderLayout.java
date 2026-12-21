package com.go.disney.disneycruise.athome.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.athome.R;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ScrollableHeaderLayout extends CoordinatorLayout {
    private AppBarLayout headerAppBarLayout;
    private TextView headerTextView;

    public ScrollableHeaderLayout(Context context) {
        this(context, null);
    }

    public ScrollableHeaderLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ScrollableHeaderLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View.inflate(context, R.layout.scrollable_header_layout, this);
        this.headerAppBarLayout = findViewById(R.id.header_appBarLayout);
        this.headerTextView = (TextView) findViewById(R.id.header_textView);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R$styleable.HeaderLayout, defStyleAttr, 0);
        CharSequence text = typedArrayObtainStyledAttributes.getText(R$styleable.HeaderLayout_headerText);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.HeaderLayout_scrollable, false);
        typedArrayObtainStyledAttributes.recycle();
        setHeaderText(text);
        setScrollable(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onFinishInflate() {
        super/*android.view.View*/.onFinishInflate();
        if (getChildCount() < 2) {
            throw new IllegalStateException("Content child missing!");
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof AppBarLayout) {
                if (this.headerAppBarLayout.getId() != childAt.getId()) {
                    throw new IllegalStateException("Only the inherent Header AppBarLayout is allowed,there can not be more than one AppBarLayout components");
                }
            } else if ((childAt instanceof ViewGroup) && i == 1) {
                CoordinatorLayout.LayoutParams layoutParams = childAt.getLayoutParams();
                layoutParams.setBehavior(new AppBarLayout.ScrollingViewBehavior());
                childAt.setLayoutParams(layoutParams);
            }
        }
    }

    public final void setHeaderText(int resId) {
        this.headerTextView.setText(resId);
    }

    public final void setHeaderText(CharSequence text) {
        this.headerTextView.setText(text);
    }

    public final void setScrollable(boolean scrollable) {
        ViewGroup.LayoutParams layoutParams = (AppBarLayout.LayoutParams) this.headerTextView.getLayoutParams();
        if (scrollable) {
            layoutParams.setScrollFlags(5);
        } else {
            layoutParams.setScrollFlags(0);
        }
        this.headerTextView.setLayoutParams(layoutParams);
    }

    public void setExpandScrollableHeaderLayout(boolean isExpanded) {
        this.headerAppBarLayout.setExpanded(isExpanded, false);
    }
}
