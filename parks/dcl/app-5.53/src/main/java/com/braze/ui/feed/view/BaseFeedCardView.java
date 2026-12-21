package com.braze.ui.feed.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.ViewSwitcher;
import com.braze.models.cards.Card;
import com.braze.models.cards.ICardListener;
import com.braze.support.BrazeLogger;
import com.braze.ui.R;
import com.braze.ui.actions.IAction;
import com.braze.ui.feed.BrazeFeedManager;
import com.braze.ui.feed.BrazeImageSwitcher;
import com.braze.ui.widget.BaseCardView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class BaseFeedCardView<T extends Card> extends BaseCardView<T> {
    private static final String TAG = BrazeLogger.getBrazeLogTag((Class<?>) BaseCardView.class);

    protected abstract int getLayoutResource();

    protected abstract void onSetCard(T t);

    public BaseFeedCardView(Context context) {
        BrazeImageSwitcher brazeImageSwitcher;
        super(context);
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(getLayoutResource(), this);
        BrazeImageSwitcher brazeImageSwitcher2 = (BrazeImageSwitcher) findViewById(R.id.com_braze_newsfeed_item_read_indicator_image_switcher);
        this.imageSwitcher = brazeImageSwitcher2;
        if (brazeImageSwitcher2 != null) {
            brazeImageSwitcher2.setFactory(new ViewSwitcher.ViewFactory() { // from class: com.braze.ui.feed.view.BaseFeedCardView$$ExternalSyntheticLambda0
                @Override // android.widget.ViewSwitcher.ViewFactory
                public final View makeView() {
                    return BaseFeedCardView.$r8$lambda$iWDKoSQZqze7eVjLxh4XUDhfHF4(this.f$0);
                }
            });
        }
        if (getIsUnreadCardVisualIndicatorEnabled() || (brazeImageSwitcher = this.imageSwitcher) == null) {
            return;
        }
        brazeImageSwitcher.setVisibility(8);
    }

    public static /* synthetic */ View $r8$lambda$iWDKoSQZqze7eVjLxh4XUDhfHF4(BaseFeedCardView baseFeedCardView) {
        baseFeedCardView.getClass();
        return new ImageView(baseFeedCardView.applicationContext);
    }

    public View getProperViewFromInflatedStub(int i) {
        ((ViewStub) findViewById(i)).inflate();
        return findViewById(R.id.com_braze_stubbed_feed_image_view);
    }

    public void setCard(T t) {
        this.card = t;
        onSetCard(t);
        this.card.setListener(new ICardListener() { // from class: com.braze.ui.feed.view.BaseFeedCardView$$ExternalSyntheticLambda1
            @Override // com.braze.models.cards.ICardListener
            public final void onCardUpdate() {
                BaseFeedCardView baseFeedCardView = this.f$0;
                baseFeedCardView.setCardViewedIndicator(baseFeedCardView.imageSwitcher, baseFeedCardView.getCard());
            }
        });
        setCardViewedIndicator(this.imageSwitcher, getCard());
    }

    public Card getCard() {
        return this.card;
    }

    @Override // com.braze.ui.widget.BaseCardView
    protected boolean isClickHandled(Context context, Card card, IAction iAction) {
        return BrazeFeedManager.getInstance().getFeedCardClickActionListener().onFeedCardClicked(context, card, iAction);
    }
}
