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
import com.google.common.collect.n1;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class CTASection extends LinearLayout {
    private com.disney.wdpro.support.adapter.b ctaAdapter;
    private CTAInlineTooltipView ctaInlineTooltipView;
    private RecyclerView ctaRecyclerView;
    private List<j> oldCallToActionList;
    private boolean redrawItems;
    private RecyclerView.v scrollListener;

    class a extends RecyclerView.v {
        a() {
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            CTASection.this.ctaInlineTooltipView.e();
        }
    }

    class b extends androidx.recyclerview.widget.w {
        private int previousItemPosition;

        b(RecyclerView recyclerView) {
            super(recyclerView);
            this.previousItemPosition = 0;
        }

        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32768) {
                return super/*androidx.core.view.a*/.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
            if (!(viewGroup instanceof RecyclerView)) {
                return true;
            }
            RecyclerView recyclerView = (RecyclerView) viewGroup;
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            int i = this.previousItemPosition;
            if (i < childAdapterPosition) {
                recyclerView.smoothScrollToPosition(childAdapterPosition + 1);
            } else if (i > childAdapterPosition) {
                recyclerView.smoothScrollToPosition(Math.max(0, childAdapterPosition - 1));
            }
            this.previousItemPosition = childAdapterPosition;
            return true;
        }
    }

    public interface c {
        void onCallToActionClicked(j jVar);
    }

    public CTASection(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void c() {
        this.ctaRecyclerView.post(new Runnable() { // from class: com.disney.wdpro.support.views.i
            @Override // java.lang.Runnable
            public final void run() {
                this.a.g();
            }
        });
    }

    private boolean d() {
        return this.ctaRecyclerView.getLayoutManager().findLastCompletelyVisibleItemPosition() != this.ctaRecyclerView.getAdapter().getItemCount() - 1;
    }

    private void e(Context context) {
        if (isInEditMode()) {
            return;
        }
        setOrientation(1);
        ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(h70.i.cta_section_layout, (ViewGroup) this, true);
        CTAInlineTooltipView cTAInlineTooltipView = (CTAInlineTooltipView) findViewById(h70.g.cta_tooltip_view);
        this.ctaInlineTooltipView = cTAInlineTooltipView;
        this.ctaAdapter = new com.disney.wdpro.support.adapter.b(cTAInlineTooltipView);
        RecyclerView recyclerViewFindViewById = findViewById(h70.g.cta_section_recyclerview);
        this.ctaRecyclerView = recyclerViewFindViewById;
        recyclerViewFindViewById.setHasFixedSize(true);
        this.ctaRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.ctaRecyclerView.setAdapter(this.ctaAdapter);
        this.ctaRecyclerView.addItemDecoration(new q70.a(context));
        c();
        this.ctaRecyclerView.setAccessibilityDelegateCompat(new b(this.ctaRecyclerView));
    }

    private boolean f(List<? extends j> list, List<? extends j> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!list.get(i).getIdentifier().equals(list2.get(i).getIdentifier())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() {
        if (d()) {
            this.ctaRecyclerView.addOnScrollListener(this.scrollListener);
        } else {
            this.ctaRecyclerView.clearOnScrollListeners();
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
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

    public void setCtaListener(c cVar) {
        this.ctaAdapter.M(cVar);
    }

    public void setUpCTAs(List<? extends j> list) {
        if (!f(this.oldCallToActionList, list)) {
            this.ctaAdapter.addItems(list);
            this.oldCallToActionList.clear();
            this.oldCallToActionList.addAll(list);
        }
        c();
    }

    public CTASection(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.oldCallToActionList = n1.i();
        this.scrollListener = new a();
        e(context);
    }

    public void setUpCTAs(h hVar) {
        this.ctaAdapter.addItems(hVar.getCTAs());
    }
}
