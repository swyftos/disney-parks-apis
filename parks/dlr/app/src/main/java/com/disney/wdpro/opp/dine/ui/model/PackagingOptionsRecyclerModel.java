package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u000eJ\u000f\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u000eJ\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u000fJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0016\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0016R\u0016\u0010\u000b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/PackagingOptionsRecyclerModel;", "Lcom/disney/wdpro/fnb/commons/adapter/b;", "Lcom/disney/wdpro/opp/dine/ui/model/ExpandableSelectorItem;", OppStringUtils.EMPTY_STRING, "title", "currentSelection", OppStringUtils.EMPTY_STRING, "isExpanded", OppStringUtils.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/SelectorItemModel;", "items", "shouldAnnounceSectionForAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Z)V", "()Ljava/lang/String;", "()Z", "()Ljava/util/List;", OppStringUtils.EMPTY_STRING, "getViewType", "()I", "Ljava/lang/String;", "Z", "Ljava/util/List;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PackagingOptionsRecyclerModel extends com.disney.wdpro.fnb.commons.adapter.b implements ExpandableSelectorItem {
    public static final int $stable = 8;

    @JvmField
    @NotNull
    public String currentSelection;

    @JvmField
    public boolean isExpanded;

    @JvmField
    @NotNull
    public List<SelectorItemModel> items;

    @JvmField
    public boolean shouldAnnounceSectionForAccessibility;

    @JvmField
    @NotNull
    public String title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackagingOptionsRecyclerModel(@NotNull String str, @NotNull String str2, boolean z, @NotNull List<SelectorItemModel> list, boolean z2) {
        super(false, 1, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "currentSelection");
        Intrinsics.checkNotNullParameter(list, "items");
        this.title = str;
        this.currentSelection = str2;
        this.isExpanded = z;
        this.items = list;
        this.shouldAnnounceSectionForAccessibility = z2;
    }

    @Override // com.disney.wdpro.opp.dine.ui.model.ExpandableSelectorItem
    @NotNull
    /* JADX INFO: renamed from: currentSelection, reason: from getter */
    public String getCurrentSelection() {
        return this.currentSelection;
    }

    public int getViewType() {
        return OPPAdapterConstants.PACKAGING_OPTIONS_VIEW_TYPE;
    }

    @Override // com.disney.wdpro.opp.dine.ui.model.ExpandableSelectorItem
    /* JADX INFO: renamed from: isExpanded, reason: from getter */
    public boolean getIsExpanded() {
        return this.isExpanded;
    }

    @Override // com.disney.wdpro.opp.dine.ui.model.ExpandableSelectorItem
    @NotNull
    public List<SelectorItemModel> items() {
        return this.items;
    }

    @Override // com.disney.wdpro.opp.dine.ui.model.ExpandableSelectorItem
    @NotNull
    /* JADX INFO: renamed from: title, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public /* synthetic */ PackagingOptionsRecyclerModel(String str, String str2, boolean z, List list, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? CollectionsKt.emptyList() : list, (i & 16) != 0 ? false : z2);
    }
}
