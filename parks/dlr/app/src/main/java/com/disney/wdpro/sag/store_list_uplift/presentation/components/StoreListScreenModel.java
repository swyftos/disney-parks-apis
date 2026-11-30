package com.disney.wdpro.sag.store_list_uplift.presentation.components;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010%\u001a\u00020\u000fHÆ\u0003JY\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020-HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006."}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListScreenModel;", "", "toolbarModel", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListToolbarModel;", "expanded", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListExpandableCta;", "collapsed", "sections", "", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreSection;", "currentStore", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/CurrentStoreSectionModel;", "header", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListHeaderModel;", "needHelp", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/NeedHelpSectionModel;", "<init>", "(Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListToolbarModel;Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListExpandableCta;Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListExpandableCta;Ljava/util/List;Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/CurrentStoreSectionModel;Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListHeaderModel;Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/NeedHelpSectionModel;)V", "getToolbarModel", "()Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListToolbarModel;", "getExpanded", "()Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListExpandableCta;", "getCollapsed", "getSections", "()Ljava/util/List;", "getCurrentStore", "()Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/CurrentStoreSectionModel;", "getHeader", "()Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListHeaderModel;", "getNeedHelp", "()Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/NeedHelpSectionModel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class StoreListScreenModel {
    public static final int $stable = 8;

    @NotNull
    private final StoreListExpandableCta collapsed;

    @Nullable
    private final CurrentStoreSectionModel currentStore;

    @NotNull
    private final StoreListExpandableCta expanded;

    @Nullable
    private final StoreListHeaderModel header;

    @NotNull
    private final NeedHelpSectionModel needHelp;

    @NotNull
    private final List<StoreSection> sections;

    @NotNull
    private final StoreListToolbarModel toolbarModel;

    public StoreListScreenModel(@NotNull StoreListToolbarModel storeListToolbarModel, @NotNull StoreListExpandableCta storeListExpandableCta, @NotNull StoreListExpandableCta storeListExpandableCta2, @NotNull List<StoreSection> list, @Nullable CurrentStoreSectionModel currentStoreSectionModel, @Nullable StoreListHeaderModel storeListHeaderModel, @NotNull NeedHelpSectionModel needHelpSectionModel) {
        Intrinsics.checkNotNullParameter(storeListToolbarModel, "toolbarModel");
        Intrinsics.checkNotNullParameter(storeListExpandableCta, "expanded");
        Intrinsics.checkNotNullParameter(storeListExpandableCta2, "collapsed");
        Intrinsics.checkNotNullParameter(list, "sections");
        Intrinsics.checkNotNullParameter(needHelpSectionModel, "needHelp");
        this.toolbarModel = storeListToolbarModel;
        this.expanded = storeListExpandableCta;
        this.collapsed = storeListExpandableCta2;
        this.sections = list;
        this.currentStore = currentStoreSectionModel;
        this.header = storeListHeaderModel;
        this.needHelp = needHelpSectionModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoreListScreenModel copy$default(StoreListScreenModel storeListScreenModel, StoreListToolbarModel storeListToolbarModel, StoreListExpandableCta storeListExpandableCta, StoreListExpandableCta storeListExpandableCta2, List list, CurrentStoreSectionModel currentStoreSectionModel, StoreListHeaderModel storeListHeaderModel, NeedHelpSectionModel needHelpSectionModel, int i, Object obj) {
        if ((i & 1) != 0) {
            storeListToolbarModel = storeListScreenModel.toolbarModel;
        }
        if ((i & 2) != 0) {
            storeListExpandableCta = storeListScreenModel.expanded;
        }
        if ((i & 4) != 0) {
            storeListExpandableCta2 = storeListScreenModel.collapsed;
        }
        if ((i & 8) != 0) {
            list = storeListScreenModel.sections;
        }
        if ((i & 16) != 0) {
            currentStoreSectionModel = storeListScreenModel.currentStore;
        }
        if ((i & 32) != 0) {
            storeListHeaderModel = storeListScreenModel.header;
        }
        if ((i & 64) != 0) {
            needHelpSectionModel = storeListScreenModel.needHelp;
        }
        StoreListHeaderModel storeListHeaderModel2 = storeListHeaderModel;
        NeedHelpSectionModel needHelpSectionModel2 = needHelpSectionModel;
        CurrentStoreSectionModel currentStoreSectionModel2 = currentStoreSectionModel;
        StoreListExpandableCta storeListExpandableCta3 = storeListExpandableCta2;
        return storeListScreenModel.copy(storeListToolbarModel, storeListExpandableCta, storeListExpandableCta3, list, currentStoreSectionModel2, storeListHeaderModel2, needHelpSectionModel2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StoreListToolbarModel getToolbarModel() {
        return this.toolbarModel;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StoreListExpandableCta getExpanded() {
        return this.expanded;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StoreListExpandableCta getCollapsed() {
        return this.collapsed;
    }

    @NotNull
    public final List<StoreSection> component4() {
        return this.sections;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CurrentStoreSectionModel getCurrentStore() {
        return this.currentStore;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final StoreListHeaderModel getHeader() {
        return this.header;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final NeedHelpSectionModel getNeedHelp() {
        return this.needHelp;
    }

    @NotNull
    public final StoreListScreenModel copy(@NotNull StoreListToolbarModel toolbarModel, @NotNull StoreListExpandableCta expanded, @NotNull StoreListExpandableCta collapsed, @NotNull List<StoreSection> sections, @Nullable CurrentStoreSectionModel currentStore, @Nullable StoreListHeaderModel header, @NotNull NeedHelpSectionModel needHelp) {
        Intrinsics.checkNotNullParameter(toolbarModel, "toolbarModel");
        Intrinsics.checkNotNullParameter(expanded, "expanded");
        Intrinsics.checkNotNullParameter(collapsed, "collapsed");
        Intrinsics.checkNotNullParameter(sections, "sections");
        Intrinsics.checkNotNullParameter(needHelp, "needHelp");
        return new StoreListScreenModel(toolbarModel, expanded, collapsed, sections, currentStore, header, needHelp);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreListScreenModel)) {
            return false;
        }
        StoreListScreenModel storeListScreenModel = (StoreListScreenModel) other;
        return Intrinsics.areEqual(this.toolbarModel, storeListScreenModel.toolbarModel) && Intrinsics.areEqual(this.expanded, storeListScreenModel.expanded) && Intrinsics.areEqual(this.collapsed, storeListScreenModel.collapsed) && Intrinsics.areEqual(this.sections, storeListScreenModel.sections) && Intrinsics.areEqual(this.currentStore, storeListScreenModel.currentStore) && Intrinsics.areEqual(this.header, storeListScreenModel.header) && Intrinsics.areEqual(this.needHelp, storeListScreenModel.needHelp);
    }

    @NotNull
    public final StoreListExpandableCta getCollapsed() {
        return this.collapsed;
    }

    @Nullable
    public final CurrentStoreSectionModel getCurrentStore() {
        return this.currentStore;
    }

    @NotNull
    public final StoreListExpandableCta getExpanded() {
        return this.expanded;
    }

    @Nullable
    public final StoreListHeaderModel getHeader() {
        return this.header;
    }

    @NotNull
    public final NeedHelpSectionModel getNeedHelp() {
        return this.needHelp;
    }

    @NotNull
    public final List<StoreSection> getSections() {
        return this.sections;
    }

    @NotNull
    public final StoreListToolbarModel getToolbarModel() {
        return this.toolbarModel;
    }

    public int hashCode() {
        int iHashCode = ((((((this.toolbarModel.hashCode() * 31) + this.expanded.hashCode()) * 31) + this.collapsed.hashCode()) * 31) + this.sections.hashCode()) * 31;
        CurrentStoreSectionModel currentStoreSectionModel = this.currentStore;
        int iHashCode2 = (iHashCode + (currentStoreSectionModel == null ? 0 : currentStoreSectionModel.hashCode())) * 31;
        StoreListHeaderModel storeListHeaderModel = this.header;
        return ((iHashCode2 + (storeListHeaderModel != null ? storeListHeaderModel.hashCode() : 0)) * 31) + this.needHelp.hashCode();
    }

    @NotNull
    public String toString() {
        return "StoreListScreenModel(toolbarModel=" + this.toolbarModel + ", expanded=" + this.expanded + ", collapsed=" + this.collapsed + ", sections=" + this.sections + ", currentStore=" + this.currentStore + ", header=" + this.header + ", needHelp=" + this.needHelp + ")";
    }

    public /* synthetic */ StoreListScreenModel(StoreListToolbarModel storeListToolbarModel, StoreListExpandableCta storeListExpandableCta, StoreListExpandableCta storeListExpandableCta2, List list, CurrentStoreSectionModel currentStoreSectionModel, StoreListHeaderModel storeListHeaderModel, NeedHelpSectionModel needHelpSectionModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(storeListToolbarModel, storeListExpandableCta, storeListExpandableCta2, list, (i & 16) != 0 ? null : currentStoreSectionModel, storeListHeaderModel, needHelpSectionModel);
    }
}
