package com.disney.wdpro.opp.dine.mvvm.home.domain.entity;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/QuickFiltersModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "viewFiltersText", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hideFiltersText", "showListText", "quickFiltersText", "quickFiltersOptions", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/QuickFilterToggleModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getViewFiltersText", "()Ljava/lang/String;", "getHideFiltersText", "getShowListText", "getQuickFiltersText", "getQuickFiltersOptions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class QuickFiltersModel {
    public static final int $stable = 8;

    @NotNull
    private final String hideFiltersText;

    @NotNull
    private final List<QuickFilterToggleModel> quickFiltersOptions;

    @NotNull
    private final String quickFiltersText;

    @NotNull
    private final String showListText;

    @NotNull
    private final String viewFiltersText;

    public QuickFiltersModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull List<QuickFilterToggleModel> list) {
        Intrinsics.checkNotNullParameter(str, "viewFiltersText");
        Intrinsics.checkNotNullParameter(str2, "hideFiltersText");
        Intrinsics.checkNotNullParameter(str3, "showListText");
        Intrinsics.checkNotNullParameter(str4, "quickFiltersText");
        Intrinsics.checkNotNullParameter(list, "quickFiltersOptions");
        this.viewFiltersText = str;
        this.hideFiltersText = str2;
        this.showListText = str3;
        this.quickFiltersText = str4;
        this.quickFiltersOptions = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuickFiltersModel copy$default(QuickFiltersModel quickFiltersModel, String str, String str2, String str3, String str4, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = quickFiltersModel.viewFiltersText;
        }
        if ((i & 2) != 0) {
            str2 = quickFiltersModel.hideFiltersText;
        }
        if ((i & 4) != 0) {
            str3 = quickFiltersModel.showListText;
        }
        if ((i & 8) != 0) {
            str4 = quickFiltersModel.quickFiltersText;
        }
        if ((i & 16) != 0) {
            list = quickFiltersModel.quickFiltersOptions;
        }
        List list2 = list;
        String str5 = str3;
        return quickFiltersModel.copy(str, str2, str5, str4, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getViewFiltersText() {
        return this.viewFiltersText;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHideFiltersText() {
        return this.hideFiltersText;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getShowListText() {
        return this.showListText;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getQuickFiltersText() {
        return this.quickFiltersText;
    }

    @NotNull
    public final List<QuickFilterToggleModel> component5() {
        return this.quickFiltersOptions;
    }

    @NotNull
    public final QuickFiltersModel copy(@NotNull String viewFiltersText, @NotNull String hideFiltersText, @NotNull String showListText, @NotNull String quickFiltersText, @NotNull List<QuickFilterToggleModel> quickFiltersOptions) {
        Intrinsics.checkNotNullParameter(viewFiltersText, "viewFiltersText");
        Intrinsics.checkNotNullParameter(hideFiltersText, "hideFiltersText");
        Intrinsics.checkNotNullParameter(showListText, "showListText");
        Intrinsics.checkNotNullParameter(quickFiltersText, "quickFiltersText");
        Intrinsics.checkNotNullParameter(quickFiltersOptions, "quickFiltersOptions");
        return new QuickFiltersModel(viewFiltersText, hideFiltersText, showListText, quickFiltersText, quickFiltersOptions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickFiltersModel)) {
            return false;
        }
        QuickFiltersModel quickFiltersModel = (QuickFiltersModel) other;
        return Intrinsics.areEqual(this.viewFiltersText, quickFiltersModel.viewFiltersText) && Intrinsics.areEqual(this.hideFiltersText, quickFiltersModel.hideFiltersText) && Intrinsics.areEqual(this.showListText, quickFiltersModel.showListText) && Intrinsics.areEqual(this.quickFiltersText, quickFiltersModel.quickFiltersText) && Intrinsics.areEqual(this.quickFiltersOptions, quickFiltersModel.quickFiltersOptions);
    }

    @NotNull
    public final String getHideFiltersText() {
        return this.hideFiltersText;
    }

    @NotNull
    public final List<QuickFilterToggleModel> getQuickFiltersOptions() {
        return this.quickFiltersOptions;
    }

    @NotNull
    public final String getQuickFiltersText() {
        return this.quickFiltersText;
    }

    @NotNull
    public final String getShowListText() {
        return this.showListText;
    }

    @NotNull
    public final String getViewFiltersText() {
        return this.viewFiltersText;
    }

    public int hashCode() {
        return (((((((this.viewFiltersText.hashCode() * 31) + this.hideFiltersText.hashCode()) * 31) + this.showListText.hashCode()) * 31) + this.quickFiltersText.hashCode()) * 31) + this.quickFiltersOptions.hashCode();
    }

    @NotNull
    public String toString() {
        return "QuickFiltersModel(viewFiltersText=" + this.viewFiltersText + ", hideFiltersText=" + this.hideFiltersText + ", showListText=" + this.showListText + ", quickFiltersText=" + this.quickFiltersText + ", quickFiltersOptions=" + this.quickFiltersOptions + ")";
    }

    public /* synthetic */ QuickFiltersModel(String str, String str2, String str3, String str4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str, (i & 2) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str2, (i & 4) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str3, str4, list);
    }
}
