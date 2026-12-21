package com.disney.cruise.disneycruise.feature.menu.scroll;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiningMenuDetailsOnCategoryDetectedListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0003\u0012\u0013\u0014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/scroll/DiningMenuDetailsOnCategoryDetectedListener;", "Lcom/disney/cruise/disneycruise/feature/menu/scroll/DiningMenuDetailsOnScrollListener$OnViewHolderDetectedListener;", "categoryAdapterPosition", "Lcom/disney/cruise/disneycruise/feature/menu/scroll/DiningMenuDetailsOnCategoryDetectedListener$CategoryAdapterPosition;", "menuCategoryListener", "Lcom/disney/cruise/disneycruise/feature/menu/scroll/DiningMenuDetailsOnCategoryDetectedListener$MenuCategoryListener;", "<init>", "(Lcom/disney/cruise/disneycruise/feature/menu/scroll/DiningMenuDetailsOnCategoryDetectedListener$CategoryAdapterPosition;Lcom/disney/cruise/disneycruise/feature/menu/scroll/DiningMenuDetailsOnCategoryDetectedListener$MenuCategoryListener;)V", "lastItemAdapterPosition", "", "lastCategoryTabPosition", "isDetectionEnabled", "", "enableDetection", "", "disableDetection", "onViewReachedThreshold", "itemAdapterPosition", "Companion", "CategoryAdapterPosition", "MenuCategoryListener", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DiningMenuDetailsOnCategoryDetectedListener implements DiningMenuDetailsOnScrollListener.OnViewHolderDetectedListener {
    private final CategoryAdapterPosition categoryAdapterPosition;
    private boolean isDetectionEnabled;
    private int lastCategoryTabPosition;
    private int lastItemAdapterPosition;
    private final MenuCategoryListener menuCategoryListener;

    /* JADX INFO: compiled from: DiningMenuDetailsOnCategoryDetectedListener.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/scroll/DiningMenuDetailsOnCategoryDetectedListener$CategoryAdapterPosition;", "", "getCategoryTabPositionByAdapterPosition", "", "itemAdapterPosition", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface CategoryAdapterPosition {
        int getCategoryTabPositionByAdapterPosition(int itemAdapterPosition);
    }

    /* JADX INFO: compiled from: DiningMenuDetailsOnCategoryDetectedListener.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/scroll/DiningMenuDetailsOnCategoryDetectedListener$MenuCategoryListener;", "", "onCategoryReveal", "", "onCategoryLeave", "onCategoryChange", "prevCategoryTabPosition", "", "newCategoryTabPosition", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface MenuCategoryListener {
        void onCategoryChange(int prevCategoryTabPosition, int newCategoryTabPosition);

        void onCategoryLeave();

        void onCategoryReveal();
    }

    public DiningMenuDetailsOnCategoryDetectedListener(CategoryAdapterPosition categoryAdapterPosition, MenuCategoryListener menuCategoryListener) {
        Intrinsics.checkNotNullParameter(categoryAdapterPosition, "categoryAdapterPosition");
        Intrinsics.checkNotNullParameter(menuCategoryListener, "menuCategoryListener");
        this.categoryAdapterPosition = categoryAdapterPosition;
        this.menuCategoryListener = menuCategoryListener;
        this.lastItemAdapterPosition = -1;
        this.lastCategoryTabPosition = -1;
        this.isDetectionEnabled = true;
    }

    public final void enableDetection() {
        this.isDetectionEnabled = true;
    }

    public final void disableDetection() {
        this.isDetectionEnabled = false;
    }

    @Override // com.disney.cruise.disneycruise.feature.menu.scroll.DiningMenuDetailsOnScrollListener.OnViewHolderDetectedListener
    public void onViewReachedThreshold(int itemAdapterPosition) {
        if (itemAdapterPosition == 0) {
            this.lastCategoryTabPosition = -1;
            this.lastItemAdapterPosition = -1;
            this.menuCategoryListener.onCategoryLeave();
            return;
        }
        if (this.lastItemAdapterPosition == itemAdapterPosition) {
            return;
        }
        int categoryTabPositionByAdapterPosition = this.categoryAdapterPosition.getCategoryTabPositionByAdapterPosition(itemAdapterPosition);
        if (this.lastCategoryTabPosition == categoryTabPositionByAdapterPosition) {
            this.lastItemAdapterPosition = itemAdapterPosition;
            return;
        }
        if (categoryTabPositionByAdapterPosition > -1) {
            this.menuCategoryListener.onCategoryReveal();
        } else {
            this.menuCategoryListener.onCategoryLeave();
        }
        int i = this.lastCategoryTabPosition;
        this.lastCategoryTabPosition = categoryTabPositionByAdapterPosition;
        this.lastItemAdapterPosition = itemAdapterPosition;
        if (!this.isDetectionEnabled || categoryTabPositionByAdapterPosition < 0) {
            return;
        }
        this.menuCategoryListener.onCategoryChange(i, categoryTabPositionByAdapterPosition);
    }
}
