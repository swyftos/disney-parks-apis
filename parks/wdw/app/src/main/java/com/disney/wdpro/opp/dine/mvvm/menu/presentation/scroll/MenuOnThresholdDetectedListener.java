package com.disney.wdpro.opp.dine.mvvm.menu.presentation.scroll;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0003\u0012\u0013\u0014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/scroll/MenuOnThresholdDetectedListener;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/scroll/MenuOnScrollListener$OnViewHolderDetectedListener;", "categoryAdapterPosition", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/scroll/MenuOnThresholdDetectedListener$CategoryAdapterPosition;", "menuCategoryListener", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/scroll/MenuOnThresholdDetectedListener$MenuCategoryListener;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/scroll/MenuOnThresholdDetectedListener$CategoryAdapterPosition;Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/scroll/MenuOnThresholdDetectedListener$MenuCategoryListener;)V", "lastItemAdapterPosition", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "lastCategoryTabPosition", "isDetectionEnabled", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "enableDetection", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "disableDetection", "onViewReachedThreshold", "itemAdapterPosition", "Companion", "CategoryAdapterPosition", "MenuCategoryListener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MenuOnThresholdDetectedListener implements MenuOnScrollListener.OnViewHolderDetectedListener {
    private static final int NO_ADAPTER_POSITION = -1;
    public static final int NO_CATEGORY = -1;

    @NotNull
    private final CategoryAdapterPosition categoryAdapterPosition;
    private boolean isDetectionEnabled;
    private int lastCategoryTabPosition;
    private int lastItemAdapterPosition;

    @NotNull
    private final MenuCategoryListener menuCategoryListener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/scroll/MenuOnThresholdDetectedListener$CategoryAdapterPosition;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getCategoryTabPositionByAdapterPosition", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "itemAdapterPosition", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface CategoryAdapterPosition {
        int getCategoryTabPositionByAdapterPosition(int itemAdapterPosition);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/scroll/MenuOnThresholdDetectedListener$MenuCategoryListener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onCategoryReveal", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onCategoryLeave", "onCategoryChange", "prevCategoryTabPosition", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "newCategoryTabPosition", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface MenuCategoryListener {
        void onCategoryChange(int prevCategoryTabPosition, int newCategoryTabPosition);

        void onCategoryLeave();

        void onCategoryReveal();
    }

    public MenuOnThresholdDetectedListener(@NotNull CategoryAdapterPosition categoryAdapterPosition, @NotNull MenuCategoryListener menuCategoryListener) {
        Intrinsics.checkNotNullParameter(categoryAdapterPosition, "categoryAdapterPosition");
        Intrinsics.checkNotNullParameter(menuCategoryListener, "menuCategoryListener");
        this.categoryAdapterPosition = categoryAdapterPosition;
        this.menuCategoryListener = menuCategoryListener;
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

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.scroll.MenuOnScrollListener.OnViewHolderDetectedListener
    public void onViewReachedThreshold(int itemAdapterPosition) {
        if (this.lastItemAdapterPosition == itemAdapterPosition) {
            return;
        }
        int categoryTabPositionByAdapterPosition = this.categoryAdapterPosition.getCategoryTabPositionByAdapterPosition(itemAdapterPosition);
        int i = this.lastCategoryTabPosition;
        if (i == categoryTabPositionByAdapterPosition) {
            this.lastItemAdapterPosition = itemAdapterPosition;
            return;
        }
        if (categoryTabPositionByAdapterPosition == -1 && i > -1) {
            this.menuCategoryListener.onCategoryLeave();
        } else if (categoryTabPositionByAdapterPosition != -1 && i == -1) {
            this.menuCategoryListener.onCategoryReveal();
        }
        int i2 = this.lastCategoryTabPosition;
        this.lastCategoryTabPosition = categoryTabPositionByAdapterPosition;
        this.lastItemAdapterPosition = itemAdapterPosition;
        if (!this.isDetectionEnabled || categoryTabPositionByAdapterPosition < 0) {
            return;
        }
        this.menuCategoryListener.onCategoryChange(i2, categoryTabPositionByAdapterPosition);
    }
}
