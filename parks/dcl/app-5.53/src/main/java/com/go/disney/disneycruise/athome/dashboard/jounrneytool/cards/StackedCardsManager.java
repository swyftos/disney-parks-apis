package com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.secondarycard.GetStartedCard;
import com.go.disney.disneycruise.athome.utils.CardUtils;
import com.go.disney.disneycruise.athome.views.StackItemContainer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class StackedCardsManager implements CardFactory.CardActionListener, StackItemContainer.AnimationListener {
    private int currentPosition;
    private Card initialCard;
    private boolean isFirstTime;
    private Queue<Card> loadedItems = new LinkedList();
    private SecondaryCardListener secondaryCardListener;
    private OnStackItemChangeListener stackItemChangeListener;
    private int totalItemCount;
    private ViewSwitcher viewHolder;
    private int visibleCardType;

    public interface OnStackItemChangeListener {
        void onAllCardsFinished();
    }

    public interface SecondaryCardListener {
        void onCardChanged(int cardType, String actionText);

        void onSecondaryAction(int cardType, String actionText);
    }

    public StackedCardsManager(List<Card> items, OnStackItemChangeListener stackItemChangeListener, SecondaryCardListener secondaryCardListener, int ackCardListSize, int totalCountCards) {
        this.currentPosition = 0;
        if (!items.isEmpty()) {
            this.stackItemChangeListener = stackItemChangeListener;
            this.secondaryCardListener = secondaryCardListener;
            this.loadedItems.addAll(items);
            if (items.get(0) instanceof GetStartedCard) {
                this.totalItemCount = totalCountCards <= 0 ? (this.loadedItems.size() - 1) + ackCardListSize : totalCountCards;
                this.currentPosition = ackCardListSize + 1;
            } else {
                this.currentPosition = ackCardListSize + 1;
                this.totalItemCount = totalCountCards <= 0 ? items.size() + ackCardListSize : totalCountCards;
            }
            this.isFirstTime = true;
            return;
        }
        stackItemChangeListener.onAllCardsFinished();
    }

    public void setViewHolder(ViewSwitcher viewHolder) {
        this.viewHolder = viewHolder;
        addInitialItems();
    }

    private void addInitialItems() {
        if (this.viewHolder.getChildCount() != 1) {
            if (this.isFirstTime) {
                this.isFirstTime = false;
                this.initialCard = this.loadedItems.poll();
            }
            Card card = this.initialCard;
            if (card != null) {
                this.visibleCardType = card.getCardType();
                View cardView = getCardView(this.initialCard);
                cardView.bringToFront();
                this.viewHolder.bringChildToFront(cardView);
                this.viewHolder.addView(cardView);
            }
        }
    }

    private View getCardView(Card card) {
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this.viewHolder.getContext()).inflate(card.getViewLayout(), (ViewGroup) null);
        viewGroup.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        return CardFactory.createView(viewGroup, card, this);
    }

    private void showNextCard(boolean showLottie) {
        StackItemContainer stackItemContainer = (StackItemContainer) this.viewHolder.getCurrentView();
        stackItemContainer.bringToFront();
        if (showLottie) {
            stackItemContainer.showAcknowledgementLottie(this);
        } else {
            stackItemContainer.removeCard(this);
        }
    }

    private boolean hasNextItem() {
        return !this.loadedItems.isEmpty();
    }

    @Override // com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.CardFactory.CardActionListener
    public void onPrimaryButtonAction(String confirmationNo, int cardType, String actionText) {
        this.secondaryCardListener.onCardChanged(cardType, actionText);
    }

    @Override // com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.CardFactory.CardActionListener
    public void onSecondaryButtonAction(String confirmationNo, int cardType, boolean showLottie, String actionText) {
        this.secondaryCardListener.onSecondaryAction(cardType, actionText);
        doAcknowledgeCard(confirmationNo, cardType, showLottie);
    }

    public void doAcknowledgeCard(String confirmationNo, int cardType, boolean showLottie) {
        if (this.stackItemChangeListener == null || this.viewHolder.getChildCount() == 2) {
            return;
        }
        if (confirmationNo != null) {
            CardUtils.insertSelectedCard(this.viewHolder.getContext(), confirmationNo, cardType);
        }
        showNextCard(showLottie);
    }

    @Override // com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.CardFactory.CardActionListener
    public String getCardPositionContent() {
        return this.viewHolder.getContext().getString(R.string.position_of_total, Integer.valueOf(this.currentPosition), Integer.valueOf(this.totalItemCount));
    }

    @Override // com.go.disney.disneycruise.athome.views.StackItemContainer.AnimationListener
    public void onOutAnimationStart() {
        if (!hasNextItem() || this.viewHolder == null) {
            return;
        }
        Card cardPoll = this.loadedItems.poll();
        this.initialCard = cardPoll;
        if (this.visibleCardType != 13) {
            this.currentPosition++;
        }
        this.visibleCardType = cardPoll.getCardType();
        View cardView = getCardView(cardPoll);
        StackItemContainer stackItemContainer = (StackItemContainer) this.viewHolder.getCurrentView();
        this.viewHolder.addView(cardView);
        this.viewHolder.bringChildToFront(stackItemContainer);
        ((StackItemContainer) cardView).showCard();
    }

    @Override // com.go.disney.disneycruise.athome.views.StackItemContainer.AnimationListener
    public void onOutAnimationEnd() {
        if (this.viewHolder.getChildCount() != 1) {
            this.viewHolder.removeViewAt(1);
        } else {
            this.stackItemChangeListener.onAllCardsFinished();
        }
    }

    @Override // com.go.disney.disneycruise.athome.views.StackItemContainer.AnimationListener
    public void onLottieAnimationEnd() {
        ((StackItemContainer) this.viewHolder.getCurrentView()).removeCard(this);
    }

    public void resumeLottie() {
        StackItemContainer stackItemContainer;
        ViewSwitcher viewSwitcher = this.viewHolder;
        if (viewSwitcher == null || (stackItemContainer = (StackItemContainer) viewSwitcher.getCurrentView()) == null) {
            return;
        }
        stackItemContainer.resumeLottieAnimation();
    }

    public void updatedList(List<Integer> cards) {
        this.currentPosition = cards.size() + 1;
        Iterator<Card> it = this.loadedItems.iterator();
        while (it.hasNext()) {
            if (cards.contains(Integer.valueOf(it.next().getCardType()))) {
                it.remove();
            }
        }
        if (!hasNextItem()) {
            if (cards.contains(Integer.valueOf(this.visibleCardType)) || this.visibleCardType == 13) {
                this.stackItemChangeListener.onAllCardsFinished();
                return;
            }
        } else if (cards.contains(Integer.valueOf(this.visibleCardType))) {
            this.viewHolder.removeViewAt(0);
            Card cardPoll = this.loadedItems.poll();
            this.initialCard = cardPoll;
            this.visibleCardType = cardPoll.getCardType();
            this.viewHolder.addView(getCardView(cardPoll));
        }
        if (this.visibleCardType != 13) {
            ((TextView) this.viewHolder.getCurrentView().findViewById(R.id.txt_card_position)).setText(getCardPositionContent());
        }
    }
}
