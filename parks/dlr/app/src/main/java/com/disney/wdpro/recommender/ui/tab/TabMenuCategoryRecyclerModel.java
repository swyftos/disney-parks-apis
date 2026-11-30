package com.disney.wdpro.recommender.ui.tab;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.recommender.ui.common.CategoryHeaderAdapter;
import com.disney.wdpro.recommender.ui.interfaces.CategoryTabInfo;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0007\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/recommender/ui/tab/TabMenuCategoryRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/recommender/ui/interfaces/CategoryTabInfo;", "", "title", "", "noOfInterests", "categoryTabPosition", "<init>", "(Ljava/lang/String;II)V", "getViewType", "()I", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "I", "getNoOfInterests", "setNoOfInterests", "(I)V", "getCategoryTabPosition", "setCategoryTabPosition", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class TabMenuCategoryRecyclerModel implements g, CategoryTabInfo {
    public static final int $stable = 8;
    private int categoryTabPosition;
    private int noOfInterests;

    @Nullable
    private String title;

    public TabMenuCategoryRecyclerModel(@Nullable String str, int i, int i2) {
        this.title = str;
        this.noOfInterests = i;
        this.categoryTabPosition = i2;
    }

    @Override // com.disney.wdpro.recommender.ui.interfaces.CategoryTabInfo
    public int getCategoryTabPosition() {
        return this.categoryTabPosition;
    }

    public final int getNoOfInterests() {
        return this.noOfInterests;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int getViewType() {
        return CategoryHeaderAdapter.CATEGORY_HEADER_VIEW_TYPE;
    }

    @Override // com.disney.wdpro.recommender.ui.interfaces.CategoryTabInfo
    public void setCategoryTabPosition(int i) {
        this.categoryTabPosition = i;
    }

    public final void setNoOfInterests(int i) {
        this.noOfInterests = i;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    public /* synthetic */ TabMenuCategoryRecyclerModel(String str, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2);
    }
}
