package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/MenuCategoryGridCopyModel;", OppStringUtils.EMPTY_STRING, "seeAllCategoriesCta", OppStringUtils.EMPTY_STRING, "<init>", "(Ljava/lang/String;)V", "getSeeAllCategoriesCta", "()Ljava/lang/String;", "component1", "copy", "equals", OppStringUtils.EMPTY_STRING, "other", "hashCode", OppStringUtils.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MenuCategoryGridCopyModel {
    public static final int $stable = 0;

    @NotNull
    private final String seeAllCategoriesCta;

    public MenuCategoryGridCopyModel(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "seeAllCategoriesCta");
        this.seeAllCategoriesCta = str;
    }

    public static /* synthetic */ MenuCategoryGridCopyModel copy$default(MenuCategoryGridCopyModel menuCategoryGridCopyModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = menuCategoryGridCopyModel.seeAllCategoriesCta;
        }
        return menuCategoryGridCopyModel.copy(str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSeeAllCategoriesCta() {
        return this.seeAllCategoriesCta;
    }

    @NotNull
    public final MenuCategoryGridCopyModel copy(@NotNull String seeAllCategoriesCta) {
        Intrinsics.checkNotNullParameter(seeAllCategoriesCta, "seeAllCategoriesCta");
        return new MenuCategoryGridCopyModel(seeAllCategoriesCta);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MenuCategoryGridCopyModel) && Intrinsics.areEqual(this.seeAllCategoriesCta, ((MenuCategoryGridCopyModel) other).seeAllCategoriesCta);
    }

    @NotNull
    public final String getSeeAllCategoriesCta() {
        return this.seeAllCategoriesCta;
    }

    public int hashCode() {
        return this.seeAllCategoriesCta.hashCode();
    }

    @NotNull
    public String toString() {
        return "MenuCategoryGridCopyModel(seeAllCategoriesCta=" + this.seeAllCategoriesCta + ")";
    }
}
