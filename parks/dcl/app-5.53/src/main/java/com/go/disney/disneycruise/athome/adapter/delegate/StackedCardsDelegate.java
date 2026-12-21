package com.go.disney.disneycruise.athome.adapter.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewSwitcher;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.Card;
import com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.StackedCardsManager;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class StackedCardsDelegate implements Delegate<ViewHolder, Object> {
    private int ackCardListSize;
    private StackedCardsManager.OnStackItemChangeListener listener;
    private StackedCardsManager.SecondaryCardListener secondaryCardListener;
    private List<Card> stackedCards;
    private StackedCardsManager stackedCardsManager;
    private int totalCountCards;

    public StackedCardsDelegate(StackedCardsManager.OnStackItemChangeListener listener, StackedCardsManager.SecondaryCardListener secondaryCardListener, List<Card> stackedCards, int ackCardListSize, int totalCountCards) {
        this.listener = listener;
        this.secondaryCardListener = secondaryCardListener;
        this.stackedCards = stackedCards;
        this.ackCardListSize = ackCardListSize;
        this.totalCountCards = totalCountCards;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.cards_view_switcher, parent, false));
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, Object obj) {
        if (this.stackedCardsManager == null) {
            this.stackedCardsManager = new StackedCardsManager(this.stackedCards, this.listener, this.secondaryCardListener, this.ackCardListSize, this.totalCountCards);
        }
        this.stackedCardsManager.setViewHolder(holder.switcher);
    }

    public void updateList(List<Integer> cards) {
        StackedCardsManager stackedCardsManager = this.stackedCardsManager;
        if (stackedCardsManager != null) {
            stackedCardsManager.updatedList(cards);
            return;
        }
        ListIterator<Card> listIterator = this.stackedCards.listIterator();
        while (listIterator.hasNext()) {
            if (cards.contains(Integer.valueOf(listIterator.next().getCardType()))) {
                listIterator.remove();
            }
        }
        if (this.stackedCards.size() == 1 && this.stackedCards.get(0).getCardType() == 13) {
            this.stackedCards.remove(0);
        }
        if (this.stackedCards.isEmpty()) {
            this.listener.onAllCardsFinished();
        }
        this.ackCardListSize = cards.size();
    }

    public void doAcknowledgeCard(String confirmationNo, int cardType) {
        StackedCardsManager stackedCardsManager = this.stackedCardsManager;
        if (stackedCardsManager != null) {
            stackedCardsManager.doAcknowledgeCard(confirmationNo, cardType, true);
        }
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ViewSwitcher switcher;

        public ViewHolder(View itemView) {
            super(itemView);
            this.switcher = (ViewSwitcher) itemView;
        }

        public void resumeAnimation() {
            if (StackedCardsDelegate.this.stackedCardsManager != null) {
                StackedCardsDelegate.this.stackedCardsManager.resumeLottie();
            }
        }
    }
}
