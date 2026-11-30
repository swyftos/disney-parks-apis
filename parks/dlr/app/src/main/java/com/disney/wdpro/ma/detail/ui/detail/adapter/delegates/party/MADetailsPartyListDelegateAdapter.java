package com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.party;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.detail.models.MAPassDetailsPartyMemberUIModel;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00152\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0016\u0017\u0015B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyListDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyListDelegateAdapter$PassDetailsPartyListViewHolder;", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyListDelegateAdapter$PassDetailsPartyListViewType;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyMemberAdapter$DetailPartyAvatarConfig;", "avatarConfig", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyMemberAdapter$DetailPartyAvatarConfig;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyListDelegateAdapter$PassDetailsPartyListViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyListDelegateAdapter$PassDetailsPartyListViewHolder;Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyListDelegateAdapter$PassDetailsPartyListViewType;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyMemberAdapter$DetailPartyAvatarConfig;", "Companion", "PassDetailsPartyListViewHolder", "PassDetailsPartyListViewType", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MADetailsPartyListDelegateAdapter implements c<PassDetailsPartyListViewHolder, PassDetailsPartyListViewType> {
    public static final int VIEW_TYPE = 700;

    @NotNull
    private final MADetailsPartyMemberAdapter.DetailPartyAvatarConfig avatarConfig;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyListDelegateAdapter$PassDetailsPartyListViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyListView;", "partyListCustomView", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyListView;", "getPartyListCustomView", "()Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyListView;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class PassDetailsPartyListViewHolder extends RecyclerView.g0 {

        @NotNull
        private final MADetailsPartyListView partyListCustomView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PassDetailsPartyListViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            Object objFindViewById = view.findViewById(R.id.passDetailsPartyList);
            Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
            this.partyListCustomView = (MADetailsPartyListView) objFindViewById;
        }

        @NotNull
        public final MADetailsPartyListView getPartyListCustomView() {
            return this.partyListCustomView;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0001H\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0001H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J-\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyListDelegateAdapter$PassDetailsPartyListViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "party", "", "Lcom/disney/wdpro/ma/detail/ui/detail/models/MAPassDetailsPartyMemberUIModel;", "headerText", "", "isParty", "", "<init>", "(Ljava/util/List;Ljava/lang/String;Z)V", "getParty", "()Ljava/util/List;", "getHeaderText", "()Ljava/lang/String;", "()Z", "compareContentTo", MADetailCMSLabelInfo.OTHER, "isTheSameAs", "getViewType", "", "component1", "component2", "component3", "copy", "equals", "", "hashCode", "toString", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class PassDetailsPartyListViewType implements MADiffUtilAdapterItem {

        @NotNull
        private final String headerText;
        private final boolean isParty;

        @NotNull
        private final List<MAPassDetailsPartyMemberUIModel> party;

        public PassDetailsPartyListViewType(@NotNull List<MAPassDetailsPartyMemberUIModel> list, @NotNull String str, boolean z) {
            Intrinsics.checkNotNullParameter(list, "party");
            Intrinsics.checkNotNullParameter(str, "headerText");
            this.party = list;
            this.headerText = str;
            this.isParty = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PassDetailsPartyListViewType copy$default(PassDetailsPartyListViewType passDetailsPartyListViewType, List list, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                list = passDetailsPartyListViewType.party;
            }
            if ((i & 2) != 0) {
                str = passDetailsPartyListViewType.headerText;
            }
            if ((i & 4) != 0) {
                z = passDetailsPartyListViewType.isParty;
            }
            return passDetailsPartyListViewType.copy(list, str, z);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, MADetailCMSLabelInfo.OTHER);
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        public final List<MAPassDetailsPartyMemberUIModel> component1() {
            return this.party;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHeaderText() {
            return this.headerText;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsParty() {
            return this.isParty;
        }

        @NotNull
        public final PassDetailsPartyListViewType copy(@NotNull List<MAPassDetailsPartyMemberUIModel> party, @NotNull String headerText, boolean isParty) {
            Intrinsics.checkNotNullParameter(party, "party");
            Intrinsics.checkNotNullParameter(headerText, "headerText");
            return new PassDetailsPartyListViewType(party, headerText, isParty);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PassDetailsPartyListViewType)) {
                return false;
            }
            PassDetailsPartyListViewType passDetailsPartyListViewType = (PassDetailsPartyListViewType) other;
            return Intrinsics.areEqual(this.party, passDetailsPartyListViewType.party) && Intrinsics.areEqual(this.headerText, passDetailsPartyListViewType.headerText) && this.isParty == passDetailsPartyListViewType.isParty;
        }

        @NotNull
        public final String getHeaderText() {
            return this.headerText;
        }

        @NotNull
        public final List<MAPassDetailsPartyMemberUIModel> getParty() {
            return this.party;
        }

        public int getViewType() {
            return 700;
        }

        public int hashCode() {
            return (((this.party.hashCode() * 31) + this.headerText.hashCode()) * 31) + Boolean.hashCode(this.isParty);
        }

        public final boolean isParty() {
            return this.isParty;
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, MADetailCMSLabelInfo.OTHER);
            return (other instanceof PassDetailsPartyListViewType) && Intrinsics.areEqual(this.party, ((PassDetailsPartyListViewType) other).party);
        }

        @NotNull
        public String toString() {
            return "PassDetailsPartyListViewType(party=" + this.party + ", headerText=" + this.headerText + ", isParty=" + this.isParty + ")";
        }
    }

    public MADetailsPartyListDelegateAdapter(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull MADetailsPartyMemberAdapter.DetailPartyAvatarConfig detailPartyAvatarConfig) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(detailPartyAvatarConfig, "avatarConfig");
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.avatarConfig = detailPartyAvatarConfig;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public PassDetailsPartyListViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new PassDetailsPartyListViewHolder(ViewExtensionsKt.inflate$default(parent, R.layout.pass_details_party_list_custom_view, false, 2, (Object) null));
    }

    public void onBindViewHolder(@NotNull PassDetailsPartyListViewHolder holder, @NotNull PassDetailsPartyListViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getPartyListCustomView().setupView(this.rendererFactory, item.getHeaderText(), item.getParty(), item.isParty(), this.avatarConfig);
    }
}
