package com.disney.wdpro.support.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.adapter.CTAAdapter;
import com.disney.wdpro.support.decorators.CTAItemDecorator;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class CTASection extends LinearLayout {
    private CTAAdapter ctaAdapter;
    private CTAInlineTooltipView ctaInlineTooltipView;
    private RecyclerView ctaRecyclerView;
    private boolean redrawItems;
    private RecyclerView.OnScrollListener scrollListener;

    public interface CTAListener {
        void onCallToActionClicked(CallToAction callToAction);
    }

    public CTASection(Context context) {
        this(context, null, 0);
    }

    public CTASection(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public CTASection(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.scrollListener = new RecyclerView.OnScrollListener() { // from class: com.disney.wdpro.support.views.CTASection.1
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
                CTASection.this.ctaInlineTooltipView.fadeOutTooltipArrow();
            }
        };
        init(context);
    }

    private void init(Context context) {
        if (isInEditMode()) {
            return;
        }
        setOrientation(1);
        ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.cta_section_layout, (ViewGroup) this, true);
        this.ctaInlineTooltipView = (CTAInlineTooltipView) findViewById(R.id.cta_tooltip_view);
        this.ctaAdapter = new CTAAdapter(this.ctaInlineTooltipView);
        RecyclerView recyclerViewFindViewById = findViewById(R.id.cta_section_recyclerview);
        this.ctaRecyclerView = recyclerViewFindViewById;
        recyclerViewFindViewById.setHasFixedSize(true);
        this.ctaRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.ctaRecyclerView.setAdapter(this.ctaAdapter);
        this.ctaRecyclerView.addItemDecoration(new CTAItemDecorator(context));
        handleRecyclerViewListener();
        this.ctaRecyclerView.setAccessibilityDelegateCompat(new RecyclerViewAccessibilityDelegate(this.ctaRecyclerView) { // from class: com.disney.wdpro.support.views.CTASection.2
            private int previousItemPosition = 0;

            public boolean onRequestSendAccessibilityEvent(ViewGroup host, View child, AccessibilityEvent event) {
                if (event.getEventType() == 32768) {
                    if (!(host instanceof RecyclerView)) {
                        return true;
                    }
                    RecyclerView recyclerView = (RecyclerView) host;
                    int childAdapterPosition = recyclerView.getChildAdapterPosition(child);
                    int i = this.previousItemPosition;
                    if (i < childAdapterPosition) {
                        recyclerView.smoothScrollToPosition(childAdapterPosition + 1);
                    } else if (i > childAdapterPosition) {
                        recyclerView.smoothScrollToPosition(Math.max(0, childAdapterPosition - 1));
                    }
                    this.previousItemPosition = childAdapterPosition;
                    return true;
                }
                return super.onRequestSendAccessibilityEvent(host, child, event);
            }
        });
    }

    private void handleRecyclerViewListener() {
        this.ctaRecyclerView.post(new Runnable() { // from class: com.disney.wdpro.support.views.CTASection$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m147xd6ac3991();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$handleRecyclerViewListener$0$com-disney-wdpro-support-views-CTASection, reason: not valid java name */
    /* synthetic */ void m147xd6ac3991() {
        if (hasRecyclerViewContentToScroll()) {
            this.ctaRecyclerView.addOnScrollListener(this.scrollListener);
        } else {
            this.ctaRecyclerView.clearOnScrollListeners();
        }
    }

    private boolean hasRecyclerViewContentToScroll() {
        return this.ctaRecyclerView.getLayoutManager().findLastCompletelyVisibleItemPosition() != this.ctaRecyclerView.getAdapter().getItemCount() - 1;
    }

    public void setUpCTAs(List<? extends CallToAction> callToActionList) {
        this.ctaAdapter.addItems(callToActionList);
        handleRecyclerViewListener();
    }

    public void setUpCTAs(CTAProvider ctaProvider) {
        this.ctaAdapter.addItems(ctaProvider.getCTAs());
    }

    public void setCtaListener(CTAListener listener) {
        this.ctaAdapter.setCtaListener(listener);
    }

    public void scrollToPosition(int position) {
        this.ctaRecyclerView.scrollToPosition(position);
    }

    public void focusFirstElement() {
        this.ctaRecyclerView.sendAccessibilityEvent(8);
    }

    @Override // android.view.View
    protected void onSizeChanged(int width, int height, int oldWidth, int oldHeight) {
        super.onSizeChanged(width, height, oldWidth, oldHeight);
        if (width <= 0 || width == oldWidth) {
            return;
        }
        this.redrawItems = true;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        if (this.redrawItems) {
            this.redrawItems = false;
            this.ctaAdapter.notifyDataSetChanged();
        }
    }

    public void forceRedraw() {
        this.redrawItems = true;
        requestLayout();
    }
}
