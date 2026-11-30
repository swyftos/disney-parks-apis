package com.disney.wdpro.support.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.adapter.CTAAdapter;
import com.disney.wdpro.support.decorators.CTAItemDecorator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class CTASection extends FrameLayout {
    private CTAAdapter ctaAdapter;
    private RecyclerView ctaRecyclerView;
    private boolean redrawItems;

    public interface CTAListener {
        void onCallToActionClicked(CallToAction callToAction);
    }

    public CTASection(Context context) {
        this(context, null, 0);
    }

    public CTASection(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CTASection(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }

    private void init(Context context) {
        if (isInEditMode()) {
            return;
        }
        ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.cta_section_layout, (ViewGroup) this, true);
        this.ctaAdapter = new CTAAdapter();
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.cta_section_recyclerview);
        this.ctaRecyclerView = recyclerView;
        recyclerView.setHasFixedSize(true);
        this.ctaRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.ctaRecyclerView.setAdapter(this.ctaAdapter);
        this.ctaRecyclerView.addItemDecoration(new CTAItemDecorator(context));
    }

    public void addOnScrollListener(RecyclerView.OnScrollListener onScrollListener) {
        this.ctaRecyclerView.addOnScrollListener(onScrollListener);
    }

    public void focusFirstElement() {
        this.ctaRecyclerView.sendAccessibilityEvent(8);
    }

    public void forceRedraw() {
        this.redrawItems = true;
        requestLayout();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.redrawItems) {
            this.redrawItems = false;
            this.ctaAdapter.notifyDataSetChanged();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i <= 0 || i == i3) {
            return;
        }
        this.redrawItems = true;
    }

    public void removeOnScrollListener(RecyclerView.OnScrollListener onScrollListener) {
        this.ctaRecyclerView.removeOnScrollListener(onScrollListener);
    }

    public void scrollToPosition(int i) {
        this.ctaRecyclerView.scrollToPosition(i);
    }

    public void setCtaListener(CTAListener cTAListener) {
        this.ctaAdapter.setCtaListener(cTAListener);
    }

    public void setUpCTAs(List<? extends CallToAction> list) {
        this.ctaAdapter.addItems(list);
    }
}
