package com.disney.wdpro.my_plans_ui.decorator;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.support.recyclerview.c;
import com.disney.wdpro.support.recyclerview.f;
import com.disney.wdpro.support.recyclerview.j;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class SwipeableCardDelegateDecorator extends c {
    protected final f swipeNavigationEntryProvider;

    public class SwipeCardViewHolderDecorator extends j {
        private final f recyclerViewNavigationEntryProvider;
        private g recyclerViewType;
        public final View swipeableIndicatorButton;
        public final View swipeableMainContainer;

        public SwipeCardViewHolderDecorator(RecyclerView.g0 g0Var, ViewGroup viewGroup, f fVar) {
            super(g0Var, viewGroup);
            this.swipeableMainContainer = ((RecyclerView.g0) this).itemView.findViewById(R.id.swipeable_parent_container);
            this.swipeableIndicatorButton = ((RecyclerView.g0) this).itemView.findViewById(R.id.swipeable_indicator_button);
            this.recyclerViewNavigationEntryProvider = fVar;
        }

        public NavigationEntry getSwipeNavigationEntry() {
            f fVar = this.recyclerViewNavigationEntryProvider;
            if (fVar == null) {
                return null;
            }
            return fVar.getNavigationEntry(this.recyclerViewType);
        }

        public View getSwipeTriggerButton() {
            return this.swipeableIndicatorButton;
        }

        public View getSwipeableMainContainer() {
            return this.swipeableMainContainer;
        }

        public void setRecyclerViewItem(g gVar) {
            this.recyclerViewType = gVar;
        }
    }

    public SwipeableCardDelegateDecorator(com.disney.wdpro.commons.adapter.c cVar, f fVar) {
        super(cVar);
        this.swipeNavigationEntryProvider = fVar;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super/*com.disney.wdpro.commons.adapter.c*/.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolder(RecyclerView.g0 g0Var, g gVar) {
        SwipeCardViewHolderDecorator swipeCardViewHolderDecorator = (SwipeCardViewHolderDecorator) g0Var;
        super.onBindViewHolder(swipeCardViewHolderDecorator.getViewHolder(), gVar);
        swipeCardViewHolderDecorator.setRecyclerViewItem(gVar);
    }

    public SwipeCardViewHolderDecorator onCreateViewHolder(ViewGroup viewGroup) {
        ViewGroup viewGroup2 = (ViewGroup) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.dashboard_swipeable_card_container, viewGroup, false);
        ViewGroup viewGroup3 = (ViewGroup) viewGroup2.findViewById(R.id.swipeable_container);
        RecyclerView.g0 g0VarOnCreateViewHolder = super.onCreateViewHolder(viewGroup3);
        SwipeCardViewHolderDecorator swipeCardViewHolderDecorator = new SwipeCardViewHolderDecorator(g0VarOnCreateViewHolder, viewGroup2, this.swipeNavigationEntryProvider);
        viewGroup3.addView(g0VarOnCreateViewHolder.itemView);
        return swipeCardViewHolderDecorator;
    }
}
