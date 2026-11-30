package com.disney.wdpro.opp.dine.ui.widget.expandable;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.opp.dine.R;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class CommonExpandableContainerWithHeader extends CommonExpandableLayout {
    protected static final int NO_RESOURCE_FOUND = -1;
    protected boolean containerHeaderFireExpandActions;
    protected int expandableContentResourceId;
    protected ViewGroup expandableHeaderContainer;
    protected int headerResourceId;

    public CommonExpandableContainerWithHeader(Context context) {
        super(context);
    }

    @Override // com.disney.wdpro.opp.dine.ui.widget.expandable.CommonExpandableLayout
    protected void extractArgs(Context context, AttributeSet attributeSet) {
        super.extractArgs(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CommonExpandableContainerWithHeader, 0, 0);
        try {
            this.headerResourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.CommonExpandableContainerWithHeader_headerResourceId, -1);
            this.expandableContentResourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.CommonExpandableContainerWithHeader_expandableContentResourceId, -1);
            this.containerHeaderFireExpandActions = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CommonExpandableContainerWithHeader_headerContainerFiresExpandActions, false);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // com.disney.wdpro.opp.dine.ui.widget.expandable.CommonExpandableLayout
    protected void inflateView(Context context) {
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        this.inflaterService = layoutInflater;
        layoutInflater.inflate(R.layout.common_custom_expandable_container_with_header, (ViewGroup) this, true);
    }

    @Override // com.disney.wdpro.opp.dine.ui.widget.expandable.CommonExpandableLayout
    protected void init(Context context, AttributeSet attributeSet, int i) {
        super.init(context, attributeSet, i);
        this.expandableHeaderContainer = (FrameLayout) findViewById(R.id.expandable_visible_header);
        setHeaderAndContent();
        if (this.containerHeaderFireExpandActions) {
            ((CommonExpandableLayout) this.expandableContainer).setViewToFireExpandCollapseActions(this.expandableHeaderContainer);
        }
    }

    public void setExpandableView(int i) {
        if (this.expandableContainer.getChildCount() > 0) {
            this.expandableContainer.removeAllViews();
        }
        this.inflaterService.inflate(i, (ViewGroup) this.expandableContainer, true);
    }

    protected void setHeaderAndContent() {
        int i = this.headerResourceId;
        if (i != -1) {
            setHeaderView(i);
        }
        int i2 = this.expandableContentResourceId;
        if (i2 != -1) {
            setExpandableView(i2);
        }
    }

    public void setHeaderView(int i) {
        if (this.expandableHeaderContainer.getChildCount() > 0) {
            this.expandableContainer.removeAllViews();
        }
        this.inflaterService.inflate(i, this.expandableHeaderContainer, true);
    }

    public CommonExpandableContainerWithHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CommonExpandableContainerWithHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
