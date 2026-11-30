package com.disney.wdpro.recommender.ui.tab;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.recommender.ui.common.TabMenuGridCategoryAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001B?\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0006\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0007\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u000e\"\u0004\b\u001b\u0010\u001cR\"\u0010\n\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0012\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/tab/TabMenuCategoryGridModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "Lcom/disney/wdpro/recommender/ui/tab/TabMenuGridCategoryRecyclerModel;", "categories", "", "isShowAllCategoriesEnabled", "showAllCategoriesButton", "", "currentPosition", "announceAccessibility", "<init>", "(Ljava/util/List;ZZIZ)V", "getViewType", "()I", "Ljava/util/List;", "getCategories", "()Ljava/util/List;", "Z", "isShowAllCategoriesEnabled$recommender_lib_release", "()Z", "setShowAllCategoriesEnabled$recommender_lib_release", "(Z)V", "getShowAllCategoriesButton$recommender_lib_release", "setShowAllCategoriesButton$recommender_lib_release", "I", "getCurrentPosition", "setCurrentPosition", "(I)V", "getAnnounceAccessibility", "setAnnounceAccessibility", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class TabMenuCategoryGridModel implements g {
    public static final int $stable = 8;
    private boolean announceAccessibility;

    @NotNull
    private final List<TabMenuGridCategoryRecyclerModel> categories;
    private int currentPosition;
    private boolean isShowAllCategoriesEnabled;
    private boolean showAllCategoriesButton;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TabMenuCategoryGridModel(@NotNull List<TabMenuGridCategoryRecyclerModel> list) {
        this(list, false, false, 0, false, 30, null);
        Intrinsics.checkNotNullParameter(list, "categories");
    }

    public final boolean getAnnounceAccessibility() {
        return this.announceAccessibility;
    }

    @NotNull
    public final List<TabMenuGridCategoryRecyclerModel> getCategories() {
        return this.categories;
    }

    public final int getCurrentPosition() {
        return this.currentPosition;
    }

    /* JADX INFO: renamed from: getShowAllCategoriesButton$recommender_lib_release, reason: from getter */
    public final boolean getShowAllCategoriesButton() {
        return this.showAllCategoriesButton;
    }

    public int getViewType() {
        return TabMenuGridCategoryAdapter.TAB_MENU_GRID_CATEGORY_VIEW_TYPE;
    }

    /* JADX INFO: renamed from: isShowAllCategoriesEnabled$recommender_lib_release, reason: from getter */
    public final boolean getIsShowAllCategoriesEnabled() {
        return this.isShowAllCategoriesEnabled;
    }

    public final void setAnnounceAccessibility(boolean z) {
        this.announceAccessibility = z;
    }

    public final void setCurrentPosition(int i) {
        this.currentPosition = i;
    }

    public final void setShowAllCategoriesButton$recommender_lib_release(boolean z) {
        this.showAllCategoriesButton = z;
    }

    public final void setShowAllCategoriesEnabled$recommender_lib_release(boolean z) {
        this.isShowAllCategoriesEnabled = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TabMenuCategoryGridModel(@NotNull List<TabMenuGridCategoryRecyclerModel> list, boolean z) {
        this(list, z, false, 0, false, 28, null);
        Intrinsics.checkNotNullParameter(list, "categories");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TabMenuCategoryGridModel(@NotNull List<TabMenuGridCategoryRecyclerModel> list, boolean z, boolean z2) {
        this(list, z, z2, 0, false, 24, null);
        Intrinsics.checkNotNullParameter(list, "categories");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TabMenuCategoryGridModel(@NotNull List<TabMenuGridCategoryRecyclerModel> list, boolean z, boolean z2, int i) {
        this(list, z, z2, i, false, 16, null);
        Intrinsics.checkNotNullParameter(list, "categories");
    }

    @JvmOverloads
    public TabMenuCategoryGridModel(@NotNull List<TabMenuGridCategoryRecyclerModel> list, boolean z, boolean z2, int i, boolean z3) {
        Intrinsics.checkNotNullParameter(list, "categories");
        this.categories = list;
        this.isShowAllCategoriesEnabled = z;
        this.showAllCategoriesButton = z2;
        this.currentPosition = i;
        this.announceAccessibility = z3;
    }

    public /* synthetic */ TabMenuCategoryGridModel(List list, boolean z, boolean z2, int i, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? -1 : i, (i2 & 16) != 0 ? false : z3);
    }
}
