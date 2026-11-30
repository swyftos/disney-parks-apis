package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0006\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0007\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/MenuCategoryGridModel;", "Lcom/disney/wdpro/commons/adapter/g;", OppStringUtils.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/MenuGridCategoryRecyclerModel;", "categories", OppStringUtils.EMPTY_STRING, "isShowAllCategoriesEnabled", "showAllCategoriesButton", "Lcom/disney/wdpro/opp/dine/ui/model/MenuCategoryGridCopyModel;", "copyModel", "<init>", "(Ljava/util/List;ZZLcom/disney/wdpro/opp/dine/ui/model/MenuCategoryGridCopyModel;)V", OppStringUtils.EMPTY_STRING, "getViewType", "()I", "Ljava/util/List;", "getCategories", "()Ljava/util/List;", "Z", "isShowAllCategoriesEnabled$opp_dine_ui_release", "()Z", "setShowAllCategoriesEnabled$opp_dine_ui_release", "(Z)V", "getShowAllCategoriesButton$opp_dine_ui_release", "setShowAllCategoriesButton$opp_dine_ui_release", "Lcom/disney/wdpro/opp/dine/ui/model/MenuCategoryGridCopyModel;", "getCopyModel", "()Lcom/disney/wdpro/opp/dine/ui/model/MenuCategoryGridCopyModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MenuCategoryGridModel implements com.disney.wdpro.commons.adapter.g {
    public static final int $stable = 8;

    @NotNull
    private final List<MenuGridCategoryRecyclerModel> categories;

    @NotNull
    private final MenuCategoryGridCopyModel copyModel;
    private boolean isShowAllCategoriesEnabled;
    private boolean showAllCategoriesButton;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MenuCategoryGridModel(@NotNull List<MenuGridCategoryRecyclerModel> list, @NotNull MenuCategoryGridCopyModel menuCategoryGridCopyModel) {
        this(list, false, false, menuCategoryGridCopyModel, 6, null);
        Intrinsics.checkNotNullParameter(list, "categories");
        Intrinsics.checkNotNullParameter(menuCategoryGridCopyModel, "copyModel");
    }

    @NotNull
    public final List<MenuGridCategoryRecyclerModel> getCategories() {
        return this.categories;
    }

    @NotNull
    public final MenuCategoryGridCopyModel getCopyModel() {
        return this.copyModel;
    }

    /* JADX INFO: renamed from: getShowAllCategoriesButton$opp_dine_ui_release, reason: from getter */
    public final boolean getShowAllCategoriesButton() {
        return this.showAllCategoriesButton;
    }

    public int getViewType() {
        return OPPAdapterConstants.MENU_CATEGORY_GRID_VIEW_TYPE;
    }

    /* JADX INFO: renamed from: isShowAllCategoriesEnabled$opp_dine_ui_release, reason: from getter */
    public final boolean getIsShowAllCategoriesEnabled() {
        return this.isShowAllCategoriesEnabled;
    }

    public final void setShowAllCategoriesButton$opp_dine_ui_release(boolean z) {
        this.showAllCategoriesButton = z;
    }

    public final void setShowAllCategoriesEnabled$opp_dine_ui_release(boolean z) {
        this.isShowAllCategoriesEnabled = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MenuCategoryGridModel(@NotNull List<MenuGridCategoryRecyclerModel> list, boolean z, @NotNull MenuCategoryGridCopyModel menuCategoryGridCopyModel) {
        this(list, z, false, menuCategoryGridCopyModel, 4, null);
        Intrinsics.checkNotNullParameter(list, "categories");
        Intrinsics.checkNotNullParameter(menuCategoryGridCopyModel, "copyModel");
    }

    @JvmOverloads
    public MenuCategoryGridModel(@NotNull List<MenuGridCategoryRecyclerModel> list, boolean z, boolean z2, @NotNull MenuCategoryGridCopyModel menuCategoryGridCopyModel) {
        Intrinsics.checkNotNullParameter(list, "categories");
        Intrinsics.checkNotNullParameter(menuCategoryGridCopyModel, "copyModel");
        this.categories = list;
        this.isShowAllCategoriesEnabled = z;
        this.showAllCategoriesButton = z2;
        this.copyModel = menuCategoryGridCopyModel;
    }

    public /* synthetic */ MenuCategoryGridModel(List list, boolean z, boolean z2, MenuCategoryGridCopyModel menuCategoryGridCopyModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, menuCategoryGridCopyModel);
    }
}
