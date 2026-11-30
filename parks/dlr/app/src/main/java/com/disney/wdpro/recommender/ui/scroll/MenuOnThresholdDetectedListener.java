package com.disney.wdpro.recommender.ui.scroll;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0004\u0016\u0017\u0018\u0019B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0011J\u0018\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/recommender/ui/scroll/MenuOnThresholdDetectedListener;", "Lcom/disney/wdpro/recommender/ui/scroll/MenuOnScrollListener$OnViewHolderDetectedListener;", "categoryAdapterPosition", "Lcom/disney/wdpro/recommender/ui/scroll/MenuOnThresholdDetectedListener$CategoryAdapterPosition;", "menuCategoryChangeListener", "Lcom/disney/wdpro/recommender/ui/scroll/MenuOnThresholdDetectedListener$MenuCategoryChangeListener;", "minimumItemAdapterPosition", "", "menuValidCategoryListener", "Lcom/disney/wdpro/recommender/ui/scroll/MenuOnThresholdDetectedListener$MenuValidCategoryListener;", "<init>", "(Lcom/disney/wdpro/recommender/ui/scroll/MenuOnThresholdDetectedListener$CategoryAdapterPosition;Lcom/disney/wdpro/recommender/ui/scroll/MenuOnThresholdDetectedListener$MenuCategoryChangeListener;ILcom/disney/wdpro/recommender/ui/scroll/MenuOnThresholdDetectedListener$MenuValidCategoryListener;)V", "lastItemAdapterPosition", "lastCategoryTabPosition", "isDetectionEnabled", "", "enableDetection", "", "disableDetection", "onViewReachedThreshold", "itemAdapterPosition", "lastVisibleItem", "Companion", "CategoryAdapterPosition", "MenuCategoryChangeListener", "MenuValidCategoryListener", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class MenuOnThresholdDetectedListener implements MenuOnScrollListener.OnViewHolderDetectedListener {
    private static final int NO_ADAPTER_POSITION = -1;
    public static final int NO_CATEGORY = -1;

    @NotNull
    private final CategoryAdapterPosition categoryAdapterPosition;
    private boolean isDetectionEnabled;
    private int lastCategoryTabPosition;
    private int lastItemAdapterPosition;

    @NotNull
    private final MenuCategoryChangeListener menuCategoryChangeListener;

    @Nullable
    private final MenuValidCategoryListener menuValidCategoryListener;
    private final int minimumItemAdapterPosition;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/scroll/MenuOnThresholdDetectedListener$CategoryAdapterPosition;", "", "getCategoryTabPositionByAdapterPosition", "", "itemAdapterPosition", "hasReachedBottom", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface CategoryAdapterPosition {
        int getCategoryTabPositionByAdapterPosition(int itemAdapterPosition);

        boolean hasReachedBottom();
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/scroll/MenuOnThresholdDetectedListener$MenuCategoryChangeListener;", "", "onCategoryChange", "", "prevCategoryTabPosition", "", "newCategoryTabPosition", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface MenuCategoryChangeListener {
        void onCategoryChange(int prevCategoryTabPosition, int newCategoryTabPosition);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/scroll/MenuOnThresholdDetectedListener$MenuValidCategoryListener;", "", "onValidCategory", "", "categoryTabPosition", "", "onInvalidCategory", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface MenuValidCategoryListener {
        void onInvalidCategory();

        void onValidCategory(int categoryTabPosition);
    }

    public MenuOnThresholdDetectedListener(@NotNull CategoryAdapterPosition categoryAdapterPosition, @NotNull MenuCategoryChangeListener menuCategoryChangeListener, int i, @Nullable MenuValidCategoryListener menuValidCategoryListener) {
        Intrinsics.checkNotNullParameter(categoryAdapterPosition, "categoryAdapterPosition");
        Intrinsics.checkNotNullParameter(menuCategoryChangeListener, "menuCategoryChangeListener");
        this.categoryAdapterPosition = categoryAdapterPosition;
        this.menuCategoryChangeListener = menuCategoryChangeListener;
        this.minimumItemAdapterPosition = i;
        this.menuValidCategoryListener = menuValidCategoryListener;
        this.lastItemAdapterPosition = -1;
        this.lastCategoryTabPosition = -1;
        this.isDetectionEnabled = true;
    }

    public final void disableDetection() {
        this.isDetectionEnabled = false;
    }

    public final void enableDetection() {
        this.isDetectionEnabled = true;
    }

    @Override // com.disney.wdpro.recommender.ui.scroll.MenuOnScrollListener.OnViewHolderDetectedListener
    public void onViewReachedThreshold(int itemAdapterPosition, int lastVisibleItem) {
        MenuValidCategoryListener menuValidCategoryListener;
        MenuValidCategoryListener menuValidCategoryListener2;
        int i = this.lastCategoryTabPosition;
        int i2 = this.minimumItemAdapterPosition;
        if (i2 > -1 && itemAdapterPosition <= i2) {
            itemAdapterPosition = 0;
        }
        if (this.categoryAdapterPosition.hasReachedBottom()) {
            int categoryTabPositionByAdapterPosition = this.categoryAdapterPosition.getCategoryTabPositionByAdapterPosition(lastVisibleItem);
            this.lastCategoryTabPosition = categoryTabPositionByAdapterPosition;
            this.lastItemAdapterPosition = itemAdapterPosition;
            this.menuCategoryChangeListener.onCategoryChange(i, categoryTabPositionByAdapterPosition);
            return;
        }
        if (this.lastItemAdapterPosition == itemAdapterPosition) {
            return;
        }
        int categoryTabPositionByAdapterPosition2 = this.categoryAdapterPosition.getCategoryTabPositionByAdapterPosition(itemAdapterPosition);
        int i3 = this.lastCategoryTabPosition;
        if (i3 == categoryTabPositionByAdapterPosition2) {
            this.lastItemAdapterPosition = itemAdapterPosition;
            return;
        }
        if (categoryTabPositionByAdapterPosition2 == -2 && i3 != -2 && (menuValidCategoryListener2 = this.menuValidCategoryListener) != null) {
            menuValidCategoryListener2.onInvalidCategory();
        }
        if (this.lastCategoryTabPosition <= -1 && -1 < categoryTabPositionByAdapterPosition2 && (menuValidCategoryListener = this.menuValidCategoryListener) != null) {
            menuValidCategoryListener.onValidCategory(categoryTabPositionByAdapterPosition2);
        }
        int i4 = this.lastCategoryTabPosition;
        this.lastCategoryTabPosition = categoryTabPositionByAdapterPosition2;
        this.lastItemAdapterPosition = itemAdapterPosition;
        if (!this.isDetectionEnabled || categoryTabPositionByAdapterPosition2 < 0) {
            return;
        }
        this.menuCategoryChangeListener.onCategoryChange(i4, categoryTabPositionByAdapterPosition2);
    }

    public /* synthetic */ MenuOnThresholdDetectedListener(CategoryAdapterPosition categoryAdapterPosition, MenuCategoryChangeListener menuCategoryChangeListener, int i, MenuValidCategoryListener menuValidCategoryListener, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(categoryAdapterPosition, menuCategoryChangeListener, (i2 & 4) != 0 ? -1 : i, (i2 & 8) != 0 ? null : menuValidCategoryListener);
    }
}
