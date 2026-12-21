package com.go.disney.disneycruise.athome.adapter.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.gifts.GiftAndAmenitiesItem;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.widget.CarouselView;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DashboardGiftsDelegate implements Delegate<ViewHolder, GiftAndAmenitiesItem> {
    private static final String CAROUSEL_CONTENT_DESCRIPTION = "%1$s, %2$d of %3$d in list";
    private DashboardGiftsListener dashboardGiftsListener;
    private Item item;
    private LifecycleOwner lifecycleOwner;

    public interface DashboardGiftsListener {
        void onGiftCarouselPageChangeListener(String carouselTitle, int carouselPage, int pages, CarouselView view);

        void onShopLinkClickedListener();
    }

    public DashboardGiftsDelegate(Item item, LifecycleOwner lifecycleOwner, DashboardGiftsListener dashboardGiftsListener) {
        this.item = item;
        this.lifecycleOwner = lifecycleOwner;
        this.dashboardGiftsListener = dashboardGiftsListener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        ((AtHomeComponentProvider) parent.getContext().getApplicationContext()).getAtHomeComponent().inject(this);
        return new ViewHolder(parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, GiftAndAmenitiesItem item) {
        holder.bind(item, this.item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getPlaceHolderImageIdByShipName(String shipName) {
        if (Constants.DISNEY_FANTASY.equalsIgnoreCase(shipName)) {
            return R$drawable.fantasy_placeholder;
        }
        if (Constants.DISNEY_WONDER.equalsIgnoreCase(shipName)) {
            return R$drawable.wonder_placeholder;
        }
        if (Constants.DISNEY_DREAM.equalsIgnoreCase(shipName)) {
            return R$drawable.dream_placeholder;
        }
        if (Constants.DISNEY_MAGIC.equalsIgnoreCase(shipName)) {
            return R$drawable.magic_placeholder;
        }
        if (Constants.DISNEY_WISH.equalsIgnoreCase(shipName)) {
            return R$drawable.wish_placeholder;
        }
        if (Constants.DISNEY_TREASURE.equalsIgnoreCase(shipName)) {
            return R$drawable.treasure_placeholder;
        }
        if (Constants.DISNEY_ADVENTURE.equalsIgnoreCase(shipName)) {
            return R$drawable.adventure_placeholder;
        }
        if (Constants.DISNEY_DESTINY.equalsIgnoreCase(shipName)) {
            return R$drawable.destiny_placeholder;
        }
        return 0;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private AccessibilityManager accessibilityManager;
        final CardView cardView;
        private final CarouselView carouselView;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R.layout.dashboard_gifts_and_amanities, parent, false));
            this.carouselView = (CarouselView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.gift_carousel_images);
            this.accessibilityManager = (AccessibilityManager) ((RecyclerView.ViewHolder) this).itemView.getContext().getSystemService("accessibility");
            CardView cardViewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.card_view);
            this.cardView = cardViewFindViewById;
            cardViewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.DashboardGiftsDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$new$0(view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(View view) {
            DashboardGiftsDelegate.this.dashboardGiftsListener.onShopLinkClickedListener();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(GiftAndAmenitiesItem giftItem, Item item) {
            if (!this.carouselView.getIsEmpty() || this.carouselView.getAnimStarted()) {
                return;
            }
            boolean z = true;
            if (giftItem.getCarouselPages() != null && !giftItem.getCarouselPages().isEmpty()) {
                this.carouselView.setContentDescription(String.format(Locale.getDefault(), DashboardGiftsDelegate.CAROUSEL_CONTENT_DESCRIPTION, giftItem.getCarouselPages().get(0).getTitle(), 1, Integer.valueOf(giftItem.getCarouselPages().size())));
            }
            this.carouselView.setLifecycleOwner(DashboardGiftsDelegate.this.lifecycleOwner);
            this.carouselView.setPlaceholderResId(DashboardGiftsDelegate.this.getPlaceHolderImageIdByShipName(item.getSailingAsset().getResShip().getName()));
            this.carouselView.showTitle(false);
            this.carouselView.setPages(giftItem.getCarouselPages());
            CarouselView carouselView = this.carouselView;
            if (this.accessibilityManager.isEnabled() && this.accessibilityManager.isTouchExplorationEnabled()) {
                z = false;
            }
            carouselView.setProgressAnimationEnabled(z);
            this.carouselView.setOnPageChangeListener(new CarouselView.OnCarouselPageListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.DashboardGiftsDelegate$ViewHolder$$ExternalSyntheticLambda1
                @Override // com.go.disney.disneycruise.widget.CarouselView.OnCarouselPageListener
                public final void onPageSelected(int i, String str, int i2) {
                    this.f$0.lambda$bind$1(i, str, i2);
                }
            });
            this.carouselView.setUserInteractionEnabled(false);
            this.carouselView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.DashboardGiftsDelegate$ViewHolder$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bind$2(view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$1(int i, String str, int i2) {
            this.carouselView.setContentDescription(String.format(Locale.getDefault(), DashboardGiftsDelegate.CAROUSEL_CONTENT_DESCRIPTION, str, Integer.valueOf(i), Integer.valueOf(i2)));
            DashboardGiftsDelegate.this.dashboardGiftsListener.onGiftCarouselPageChangeListener(str, i, i2, this.carouselView);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$2(View view) {
            DashboardGiftsDelegate.this.dashboardGiftsListener.onShopLinkClickedListener();
        }

        public void resumeAnimation() {
            this.carouselView.start();
        }
    }
}
