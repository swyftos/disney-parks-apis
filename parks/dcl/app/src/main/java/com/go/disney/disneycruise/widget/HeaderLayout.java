package com.go.disney.disneycruise.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$styleable;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: loaded from: classes5.dex */
public class HeaderLayout extends CoordinatorLayout {
    private AppBarLayout headerAppBarLayout;
    private HeaderView headerView;

    public HeaderLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HeaderLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View.inflate(context, R$layout.layout_header, this);
        this.headerAppBarLayout = (AppBarLayout) findViewById(R$id.header_appBarLayout);
        this.headerView = (HeaderView) findViewById(R$id.headerView);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.HeaderLayout, i, 0);
        CharSequence text = typedArrayObtainStyledAttributes.getText(R$styleable.HeaderLayout_headerText);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.HeaderLayout_headerUpNavigationButtonAsCloseButton, false);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.HeaderLayout_scrollable, false);
        typedArrayObtainStyledAttributes.recycle();
        setHeaderText(text);
        setHeaderUpNavigationButtonAsCloseButton(z);
        setScrollable(z2);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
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
                CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.setBehavior(new AppBarLayout.ScrollingViewBehavior());
                childAt.setLayoutParams(layoutParams);
            }
        }
    }

    public final void setHeaderText(int i) {
        this.headerView.setText(i);
    }

    public final void setHeaderText(CharSequence charSequence) {
        this.headerView.setText(charSequence);
    }

    public final void setHeaderUpNavigationButtonAsCloseButton(boolean z) {
        this.headerView.setUpNavigationButtonAsCloseButton(z);
    }

    public HeaderView getHeaderView() {
        return this.headerView;
    }

    public final void setScrollable(boolean z) {
        AppBarLayout.LayoutParams layoutParams = (AppBarLayout.LayoutParams) this.headerView.getLayoutParams();
        if (z) {
            layoutParams.setScrollFlags(5);
        } else {
            layoutParams.setScrollFlags(0);
        }
        this.headerView.setLayoutParams(layoutParams);
    }

    public final void setHeaderId(Integer num) {
        this.headerView.setTitleId(num);
    }
}
