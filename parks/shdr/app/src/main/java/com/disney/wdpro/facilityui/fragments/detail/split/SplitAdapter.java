package com.disney.wdpro.facilityui.fragments.detail.split;

import android.app.Activity;
import android.util.DisplayMetrics;
import android.view.ViewGroup;
import androidx.collection.SparseArrayCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.BaseRecyclerViewAdapter;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.fragments.detail.FacilitySection;
import com.disney.wdpro.facilityui.fragments.detail.adapter.DetailRecyclerAdapter;
import com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter;
import com.disney.wdpro.support.sticky_header.StickyHeadersAdapter;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class SplitAdapter extends DetailRecyclerAdapter implements StickyHeadersAdapter {
    private final int longDelay;
    private final SplitRecyclerView recyclerView;
    private final int shortDelay;
    private SplitListener splitListener;
    private boolean splitScrollPerformed;
    private boolean splitted;
    private final FacilitySection transparentViewType;
    private FacilitySection viewTypeForSplit;
    private final FacilitySection viewTypeToStick;
    private int viewTypeForSplitPos = -1;
    private int viewTypeToStickPos = -1;

    public interface SplitListener {
        void onSplit();

        void onUnSplit();
    }

    protected SplitAdapter(Activity activity, SplitRecyclerView splitRecyclerView, FacilitySection facilitySection, FacilitySection facilitySection2) {
        FacilitySection facilitySection3 = new FacilitySection(FacilitySection.TRANSPARENT_SECTION);
        this.transparentViewType = facilitySection3;
        this.recyclerView = splitRecyclerView;
        this.viewTypeToStick = facilitySection;
        this.viewTypeForSplit = facilitySection2;
        enableSplitState(false);
        this.shortDelay = activity.getResources().getInteger(R.integer.split_delay_short);
        this.longDelay = activity.getResources().getInteger(R.integer.split_delay_long);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        SparseArrayCompat sparseArrayCompat = new SparseArrayCompat();
        this.delegateAdapters = sparseArrayCompat;
        sparseArrayCompat.put(facilitySection3.getViewType(), new TransparentDelegateAdapter(displayMetrics.heightPixels));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enableSplitState(boolean z) {
        this.splitted = z;
        this.recyclerView.enableTouchEvents(!z);
    }

    private void initViewTypeForSplitPosition() {
        if (this.viewTypeForSplitPos == -1) {
            this.viewTypeForSplitPos = this.items.indexOf(this.viewTypeForSplit);
        }
        if (this.viewTypeToStickPos == -1) {
            this.viewTypeToStickPos = this.items.indexOf(this.viewTypeToStick);
        }
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeadersAdapter
    public int getHeaderType(int i) {
        if (!this.splitted || i < this.items.indexOf(this.viewTypeToStick)) {
            return -1;
        }
        return this.viewTypeToStick.getViewType();
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeadersAdapter
    public int getNextHeaderOffset() {
        return 0;
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeadersAdapter
    public boolean isHeader(int i) {
        return this.splitted && this.items.get(i).getViewType() == this.viewTypeToStick.getViewType();
    }

    public boolean isSplitted() {
        return this.splitted;
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeadersAdapter
    public void onBindHeaderViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        initViewTypeForSplitPosition();
        RecyclerViewType recyclerViewType = this.items.get(this.viewTypeToStickPos);
        if (recyclerViewType != null) {
            ((DelegateAdapter) this.delegateAdapters.get(recyclerViewType.getViewType())).onBindViewHolder(viewHolder, recyclerViewType);
        }
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeadersAdapter
    public void onBindStickyHeaderViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        initViewTypeForSplitPosition();
        if (this.items.get(this.viewTypeToStickPos) != null) {
            ((StickyHeaderDelegateAdapter) this.delegateAdapters.get(i)).onBindStickyHeaderViewHolder(viewHolder, this.recyclerViewType);
        }
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeadersAdapter
    public RecyclerView.ViewHolder onCreateHeaderViewHolder(ViewGroup viewGroup, int i) {
        return onCreateViewHolder(viewGroup, i);
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.adapter.DetailRecyclerAdapter, com.disney.wdpro.commons.adapter.BaseRecyclerViewAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return ((DelegateAdapter) this.delegateAdapters.get(i)).onCreateViewHolder(viewGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow(viewHolder);
        if (this.splitScrollPerformed || !(viewHolder instanceof TransparentDelegateAdapter.TransparentViewHolder)) {
            return;
        }
        this.splitScrollPerformed = true;
        this.recyclerView.smoothScrollToPosition(viewHolder.getLayoutPosition());
    }

    public void setSplitListener(SplitListener splitListener) {
        this.splitListener = splitListener;
    }

    public void split() {
        if (this.splitted) {
            return;
        }
        initViewTypeForSplitPosition();
        this.recyclerView.postDelayed(new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.detail.split.SplitAdapter.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SplitAdapter.this.enableSplitState(true);
                ((BaseRecyclerViewAdapter) SplitAdapter.this).items.add(SplitAdapter.this.viewTypeForSplitPos, SplitAdapter.this.transparentViewType);
                SplitAdapter splitAdapter = SplitAdapter.this;
                splitAdapter.notifyItemInserted(splitAdapter.viewTypeForSplitPos);
                SplitAdapter.this.recyclerView.postDelayed(new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.detail.split.SplitAdapter.1.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        int iFindFirstVisibleItemPosition = ((LinearLayoutManager) SplitAdapter.this.recyclerView.getLayoutManager()).findFirstVisibleItemPosition();
                        if (!SplitAdapter.this.splitScrollPerformed && iFindFirstVisibleItemPosition == SplitAdapter.this.viewTypeForSplitPos + 1) {
                            SplitAdapter.this.splitScrollPerformed = true;
                            SplitAdapter.this.recyclerView.smoothScrollToPosition(SplitAdapter.this.viewTypeForSplitPos);
                        }
                        if (SplitAdapter.this.splitListener != null) {
                            SplitAdapter.this.splitListener.onSplit();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }, SplitAdapter.this.shortDelay);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, this.shortDelay);
    }

    public void unSplit() {
        int iIndexOf = this.items.indexOf(this.transparentViewType);
        if (iIndexOf != -1) {
            this.items.remove(iIndexOf);
            notifyItemRemoved(iIndexOf);
            this.recyclerView.postDelayed(new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.detail.split.SplitAdapter.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    SplitAdapter.this.recyclerView.smoothScrollToPosition(0);
                    SplitAdapter.this.splitScrollPerformed = false;
                    SplitAdapter.this.recyclerView.postDelayed(new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.detail.split.SplitAdapter.2.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            SplitAdapter.this.enableSplitState(false);
                            if (SplitAdapter.this.splitListener != null) {
                                SplitAdapter.this.splitListener.onUnSplit();
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }, SplitAdapter.this.longDelay);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, this.shortDelay);
        }
    }

    public void updateViewTypeForSplit(FacilitySection facilitySection) {
        this.viewTypeForSplit = facilitySection;
    }
}
