package com.disney.wdpro.sag.store_list_uplift.domain.usecase.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/model/ExpandedCollapsedCopyModel;", "", "expanded", "Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/model/ExpandedCollapsedCopyModel$ExpandedCollapsedStateCopy;", "collapsed", "<init>", "(Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/model/ExpandedCollapsedCopyModel$ExpandedCollapsedStateCopy;Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/model/ExpandedCollapsedCopyModel$ExpandedCollapsedStateCopy;)V", "getExpanded", "()Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/model/ExpandedCollapsedCopyModel$ExpandedCollapsedStateCopy;", "getCollapsed", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpandedCollapsedStateCopy", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class ExpandedCollapsedCopyModel {
    public static final int $stable = 0;

    @NotNull
    private final ExpandedCollapsedStateCopy collapsed;

    @NotNull
    private final ExpandedCollapsedStateCopy expanded;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/model/ExpandedCollapsedCopyModel$ExpandedCollapsedStateCopy;", "", "text", "", "icon", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getIcon", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ExpandedCollapsedStateCopy {
        public static final int $stable = 0;

        @NotNull
        private final String icon;

        @NotNull
        private final String text;

        public ExpandedCollapsedStateCopy(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "text");
            Intrinsics.checkNotNullParameter(str2, "icon");
            this.text = str;
            this.icon = str2;
        }

        public static /* synthetic */ ExpandedCollapsedStateCopy copy$default(ExpandedCollapsedStateCopy expandedCollapsedStateCopy, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = expandedCollapsedStateCopy.text;
            }
            if ((i & 2) != 0) {
                str2 = expandedCollapsedStateCopy.icon;
            }
            return expandedCollapsedStateCopy.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        @NotNull
        public final ExpandedCollapsedStateCopy copy(@NotNull String text, @NotNull String icon) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(icon, "icon");
            return new ExpandedCollapsedStateCopy(text, icon);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExpandedCollapsedStateCopy)) {
                return false;
            }
            ExpandedCollapsedStateCopy expandedCollapsedStateCopy = (ExpandedCollapsedStateCopy) other;
            return Intrinsics.areEqual(this.text, expandedCollapsedStateCopy.text) && Intrinsics.areEqual(this.icon, expandedCollapsedStateCopy.icon);
        }

        @NotNull
        public final String getIcon() {
            return this.icon;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExpandedCollapsedStateCopy(text=" + this.text + ", icon=" + this.icon + ")";
        }
    }

    public ExpandedCollapsedCopyModel(@NotNull ExpandedCollapsedStateCopy expandedCollapsedStateCopy, @NotNull ExpandedCollapsedStateCopy expandedCollapsedStateCopy2) {
        Intrinsics.checkNotNullParameter(expandedCollapsedStateCopy, "expanded");
        Intrinsics.checkNotNullParameter(expandedCollapsedStateCopy2, "collapsed");
        this.expanded = expandedCollapsedStateCopy;
        this.collapsed = expandedCollapsedStateCopy2;
    }

    public static /* synthetic */ ExpandedCollapsedCopyModel copy$default(ExpandedCollapsedCopyModel expandedCollapsedCopyModel, ExpandedCollapsedStateCopy expandedCollapsedStateCopy, ExpandedCollapsedStateCopy expandedCollapsedStateCopy2, int i, Object obj) {
        if ((i & 1) != 0) {
            expandedCollapsedStateCopy = expandedCollapsedCopyModel.expanded;
        }
        if ((i & 2) != 0) {
            expandedCollapsedStateCopy2 = expandedCollapsedCopyModel.collapsed;
        }
        return expandedCollapsedCopyModel.copy(expandedCollapsedStateCopy, expandedCollapsedStateCopy2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ExpandedCollapsedStateCopy getExpanded() {
        return this.expanded;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ExpandedCollapsedStateCopy getCollapsed() {
        return this.collapsed;
    }

    @NotNull
    public final ExpandedCollapsedCopyModel copy(@NotNull ExpandedCollapsedStateCopy expanded, @NotNull ExpandedCollapsedStateCopy collapsed) {
        Intrinsics.checkNotNullParameter(expanded, "expanded");
        Intrinsics.checkNotNullParameter(collapsed, "collapsed");
        return new ExpandedCollapsedCopyModel(expanded, collapsed);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpandedCollapsedCopyModel)) {
            return false;
        }
        ExpandedCollapsedCopyModel expandedCollapsedCopyModel = (ExpandedCollapsedCopyModel) other;
        return Intrinsics.areEqual(this.expanded, expandedCollapsedCopyModel.expanded) && Intrinsics.areEqual(this.collapsed, expandedCollapsedCopyModel.collapsed);
    }

    @NotNull
    public final ExpandedCollapsedStateCopy getCollapsed() {
        return this.collapsed;
    }

    @NotNull
    public final ExpandedCollapsedStateCopy getExpanded() {
        return this.expanded;
    }

    public int hashCode() {
        return (this.expanded.hashCode() * 31) + this.collapsed.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExpandedCollapsedCopyModel(expanded=" + this.expanded + ", collapsed=" + this.collapsed + ")";
    }
}
