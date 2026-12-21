package com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;
import com.go.disney.disneycruise.onboard.content.R;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.adapter.SpotlightCardDelegate;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.adapter.SpotlightCardsCarouselAdapter;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.vo.SpotlightItem;
import java.util.List;
import ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class SpotlightCardsCarousel extends LinearLayout {
    private final LinearLayoutManager layoutManager;
    private OnInteractionListener listener;
    private int prevPosition;
    private final RecyclerView recyclerView;
    private final SnapHelper snapHelper;
    private final SpotlightCardsCarouselAdapter spotlightAdapter;

    public interface OnInteractionListener extends SpotlightCardDelegate.OnSpotlightCardClickListener {
        void onSpotlightCardsCarouselScrolled(SpotlightItem spotlightItem, int position);
    }

    public void setSpotlightPosition(final int position) {
        if (position != -1) {
            this.recyclerView.scrollToPosition(position);
            this.recyclerView.post(new Runnable() { // from class: com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.view.SpotlightCardsCarousel$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$setSpotlightPosition$0(position);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setSpotlightPosition$0(int i) {
        int[] iArrCalculateDistanceToFinalSnap;
        View viewFindViewByPosition = this.layoutManager.findViewByPosition(i);
        if (viewFindViewByPosition == null || (iArrCalculateDistanceToFinalSnap = this.snapHelper.calculateDistanceToFinalSnap(this.layoutManager, viewFindViewByPosition)) == null) {
            return;
        }
        int i2 = iArrCalculateDistanceToFinalSnap[0];
        if (i2 == 0 && iArrCalculateDistanceToFinalSnap[1] == 0) {
            return;
        }
        this.recyclerView.scrollBy(i2, iArrCalculateDistanceToFinalSnap[1]);
    }

    public SpotlightCardsCarousel(Context context) {
        this(context, null);
    }

    public SpotlightCardsCarousel(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public SpotlightCardsCarousel(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.prevPosition = -1;
        SpotlightCardsCarouselAdapter spotlightCardsCarouselAdapter = new SpotlightCardsCarouselAdapter();
        this.spotlightAdapter = spotlightCardsCarouselAdapter;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        this.layoutManager = linearLayoutManager;
        linearLayoutManager.setOrientation(0);
        LinearSnapHelper linearSnapHelper = new LinearSnapHelper();
        this.snapHelper = linearSnapHelper;
        View.inflate(context, R.layout.view_spotlight_cards_carousel, this);
        RecyclerView recyclerViewFindViewById = findViewById(R.id.spotlight_section_carousel);
        this.recyclerView = recyclerViewFindViewById;
        recyclerViewFindViewById.setLayoutManager(linearLayoutManager);
        recyclerViewFindViewById.setAdapter(spotlightCardsCarouselAdapter);
        recyclerViewFindViewById.setItemAnimator((RecyclerView.ItemAnimator) null);
        recyclerViewFindViewById.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.view.SpotlightCardsCarousel.1
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                int adapterPosition;
                if (newState != 0 || (adapterPosition = ((RecyclerView.ViewHolder) SpotlightCardsCarousel.this.snapHelper.findSnapView(SpotlightCardsCarousel.this.layoutManager).getTag()).getAdapterPosition()) == SpotlightCardsCarousel.this.prevPosition || adapterPosition < 0 || adapterPosition >= SpotlightCardsCarousel.this.spotlightAdapter.getItemCount()) {
                    return;
                }
                SpotlightCardsCarousel.this.prevPosition = adapterPosition;
                if (SpotlightCardsCarousel.this.listener != null) {
                    SpotlightCardsCarousel.this.listener.onSpotlightCardsCarouselScrolled((SpotlightItem) SpotlightCardsCarousel.this.spotlightAdapter.getItem(adapterPosition), adapterPosition + 1);
                }
            }
        });
        ScrollingPagerIndicator scrollingPagerIndicator = (ScrollingPagerIndicator) findViewById(R.id.spotlight_pager_indicator);
        setOrientation(1);
        linearSnapHelper.attachToRecyclerView(recyclerViewFindViewById);
        scrollingPagerIndicator.attachToRecyclerView(recyclerViewFindViewById);
    }

    public void setSpotlightCards(List<SpotlightItem> spotlightCards) {
        this.layoutManager.scrollToPositionWithOffset(0, 0);
        this.spotlightAdapter.setSpotlightItems(spotlightCards);
    }

    public void setOnInteractionListener(OnInteractionListener listener) {
        this.listener = listener;
        this.spotlightAdapter.setOnSpotlightCardClickListener(listener);
    }

    public void setPlaceHolderImageIdForShip(int placeHolderImageIdForShip) {
        this.spotlightAdapter.setPlaceHolderImageIdForShip(placeHolderImageIdForShip);
    }
}
