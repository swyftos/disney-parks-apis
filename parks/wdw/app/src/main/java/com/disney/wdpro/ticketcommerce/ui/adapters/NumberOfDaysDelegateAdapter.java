package com.disney.wdpro.ticketcommerce.ui.adapters;

import android.graphics.PointF;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.decorators.DaySelectorItemDecoration;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.viewitems.DayItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.NumberOfDaysItem;
import com.disney.wdpro.ticketcommerce.util.animations.AnimationUtils;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class NumberOfDaysDelegateAdapter implements com.disney.wdpro.commons.adapter.c<NumberOfDaysSelectionViewHolder, NumberOfDaysItem> {
    private static final float CONTROL_X_1 = 0.215f;
    private static final float CONTROL_X_2 = 0.355f;
    private static final float CONTROL_Y_1 = 0.61f;
    private static final float CONTROL_Y_2 = 1.0f;
    private static final long SLIDE_PRICE_ANIMATION_DURATION = 1000;
    private boolean animationShown;
    private CouchbaseResourceManager couchbaseResourceManager;
    private int lateralMargin;
    private NumberOfDaysDelegateListener listener;
    private int marginFirstItem;
    private TicketCommerceResourceProvider ticketCommerceResourceProvider;

    public interface NumberOfDaysDelegateListener {
        void onDaySelected(DayItem dayItem, int i);
    }

    public class NumberOfDaysSelectionViewHolder extends RecyclerView.g0 implements NumberOfDaysAdapter.NumberOfDaysAdapterListener {
        private NumberOfDaysAdapter adapter;
        private LinearLayoutManager linearLayoutManager;
        private RecyclerView.v onScrollListener;
        private RecyclerView recyclerView;

        public NumberOfDaysSelectionViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_number_of_days, viewGroup, false));
            this.adapter = new NumberOfDaysAdapter(this, NumberOfDaysDelegateAdapter.this.ticketCommerceResourceProvider, NumberOfDaysDelegateAdapter.this.couchbaseResourceManager);
            this.recyclerView = ((RecyclerView.g0) this).itemView.findViewById(R.id.recyclerView);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(((RecyclerView.g0) this).itemView.getContext(), 0, false);
            this.linearLayoutManager = linearLayoutManager;
            this.recyclerView.setLayoutManager(linearLayoutManager);
            this.recyclerView.setAdapter(this.adapter);
            this.recyclerView.addItemDecoration(new DaySelectorItemDecoration(((RecyclerView.g0) this).itemView.getContext(), R.dimen.margin_medium, NumberOfDaysDelegateAdapter.this.lateralMargin, R.dimen.margin_medium, NumberOfDaysDelegateAdapter.this.marginFirstItem));
            if (NumberOfDaysDelegateAdapter.this.animationShown) {
                return;
            }
            startAnimation(viewGroup.getWidth());
            NumberOfDaysDelegateAdapter.this.animationShown = true;
        }

        private void requestFocusAfterSelection(int i) {
            RecyclerView.g0 g0VarFindViewHolderForAdapterPosition = this.recyclerView.findViewHolderForAdapterPosition(i);
            if (g0VarFindViewHolderForAdapterPosition != null) {
                View view = g0VarFindViewHolderForAdapterPosition.itemView;
                view.requestFocus();
                view.sendAccessibilityEvent(8);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void restoreState(NumberOfDaysItem numberOfDaysItem) {
            if (numberOfDaysItem.getRecyclerViewState() != null) {
                this.linearLayoutManager.onRestoreInstanceState(numberOfDaysItem.getRecyclerViewState());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setupOnScrollListener(final NumberOfDaysItem numberOfDaysItem) {
            if (this.onScrollListener == null) {
                RecyclerView.v vVar = new RecyclerView.v() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.NumberOfDaysDelegateAdapter.NumberOfDaysSelectionViewHolder.1
                    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                        super.onScrollStateChanged(recyclerView, i);
                        if (i == 0) {
                            numberOfDaysItem.setRecyclerViewState(NumberOfDaysSelectionViewHolder.this.linearLayoutManager.onSaveInstanceState());
                        }
                    }
                };
                this.onScrollListener = vVar;
                this.recyclerView.addOnScrollListener(vVar);
            }
        }

        private void startAnimation(int i) {
            float f = i;
            ((RecyclerView.g0) this).itemView.setX(f);
            AnimationUtils.slideFromLeftToRightBezier(f, ((RecyclerView.g0) this).itemView, new PointF(NumberOfDaysDelegateAdapter.CONTROL_X_1, NumberOfDaysDelegateAdapter.CONTROL_Y_1), new PointF(NumberOfDaysDelegateAdapter.CONTROL_X_2, 1.0f), NumberOfDaysDelegateAdapter.SLIDE_PRICE_ANIMATION_DURATION).start();
        }

        @Override // com.disney.wdpro.ticketcommerce.ui.adapters.NumberOfDaysAdapter.NumberOfDaysAdapterListener
        public void onDaySelected(DayItem dayItem, int i) {
            if (NumberOfDaysDelegateAdapter.this.listener == null || i == -1) {
                return;
            }
            NumberOfDaysDelegateAdapter.this.listener.onDaySelected(dayItem, i);
            requestFocusAfterSelection(i);
        }
    }

    public NumberOfDaysDelegateAdapter(NumberOfDaysDelegateListener numberOfDaysDelegateListener, TicketCommerceResourceProvider ticketCommerceResourceProvider, CouchbaseResourceManager couchbaseResourceManager, int i, int i2) {
        this.listener = numberOfDaysDelegateListener;
        this.ticketCommerceResourceProvider = ticketCommerceResourceProvider;
        this.couchbaseResourceManager = couchbaseResourceManager;
        this.lateralMargin = i;
        this.marginFirstItem = i2;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public NumberOfDaysSelectionViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new NumberOfDaysSelectionViewHolder(viewGroup);
    }

    public void onBindViewHolder(NumberOfDaysSelectionViewHolder numberOfDaysSelectionViewHolder, NumberOfDaysItem numberOfDaysItem) {
        numberOfDaysSelectionViewHolder.adapter.removeAll();
        numberOfDaysSelectionViewHolder.adapter.addDays(numberOfDaysItem.getDayItemList());
        if (!com.disney.wdpro.commons.utils.d.a(numberOfDaysItem.getDayItemList())) {
            numberOfDaysSelectionViewHolder.adapter.setAgeGroup(numberOfDaysItem.getDayItemList().get(0).getAgeGroup());
        }
        numberOfDaysSelectionViewHolder.setupOnScrollListener(numberOfDaysItem);
        numberOfDaysSelectionViewHolder.restoreState(numberOfDaysItem);
    }
}
