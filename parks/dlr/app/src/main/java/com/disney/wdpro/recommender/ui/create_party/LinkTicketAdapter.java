package com.disney.wdpro.recommender.ui.create_party;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.recommender.core.themer.MerlinIconType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.databinding.CreatePartyLinkTicketBinding;
import com.disney.wdpro.recommender.ui.create_party.LinkTicketAdapter;
import com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00152\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0016\u0017\u0018\u0015B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/ui/create_party/LinkTicketAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/create_party/LinkTicketAdapter$LinkTicketViewHolder;", "Lcom/disney/wdpro/recommender/ui/create_party/LinkTicketAdapter$LinkTicketViewType;", "Lcom/disney/wdpro/recommender/ui/create_party/LinkTicketAdapter$LinkTicketActions;", "actions", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "themer", "<init>", "(Lcom/disney/wdpro/recommender/ui/create_party/LinkTicketAdapter$LinkTicketActions;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/create_party/LinkTicketAdapter$LinkTicketViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/create_party/LinkTicketAdapter$LinkTicketViewHolder;Lcom/disney/wdpro/recommender/ui/create_party/LinkTicketAdapter$LinkTicketViewType;)V", "Lcom/disney/wdpro/recommender/ui/create_party/LinkTicketAdapter$LinkTicketActions;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Companion", "LinkTicketActions", "LinkTicketViewType", "LinkTicketViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkTicketAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkTicketAdapter.kt\ncom/disney/wdpro/recommender/ui/create_party/LinkTicketAdapter\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,51:1\n257#2,2:52\n*S KotlinDebug\n*F\n+ 1 LinkTicketAdapter.kt\ncom/disney/wdpro/recommender/ui/create_party/LinkTicketAdapter\n*L\n41#1:52,2\n*E\n"})
public final class LinkTicketAdapter implements c<LinkTicketViewHolder, LinkTicketViewType> {
    public static final int VIEW_TYPE = 10035;

    @NotNull
    private final LinkTicketActions actions;

    @NotNull
    private final RecommenderThemer themer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/create_party/LinkTicketAdapter$LinkTicketActions;", "", "onLinkTicketClicked", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface LinkTicketActions {
        void onLinkTicketClicked();
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/create_party/LinkTicketAdapter$LinkTicketViewHolder;", "Lcom/disney/wdpro/recommender/ui/create_party/CreatePartyMainAdapter$CreatePartyViewHolder;", "binding", "Lcom/disney/wdpro/recommender/databinding/CreatePartyLinkTicketBinding;", "<init>", "(Lcom/disney/wdpro/recommender/databinding/CreatePartyLinkTicketBinding;)V", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/CreatePartyLinkTicketBinding;", "container", "Landroid/widget/LinearLayout;", "getContainer", "()Landroid/widget/LinearLayout;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class LinkTicketViewHolder extends CreatePartyMainAdapter.CreatePartyViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final CreatePartyLinkTicketBinding binding;

        @NotNull
        private final LinearLayout container;

        /* JADX WARN: Illegal instructions before constructor call */
        public LinkTicketViewHolder(@NotNull CreatePartyLinkTicketBinding createPartyLinkTicketBinding) {
            Intrinsics.checkNotNullParameter(createPartyLinkTicketBinding, "binding");
            ConstraintLayout root = createPartyLinkTicketBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = createPartyLinkTicketBinding;
            LinearLayout linearLayout = createPartyLinkTicketBinding.createPartyLinkTicketContainer;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "createPartyLinkTicketContainer");
            this.container = linearLayout;
        }

        @NotNull
        public final CreatePartyLinkTicketBinding getBinding() {
            return this.binding;
        }

        @NotNull
        public final LinearLayout getContainer() {
            return this.container;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/create_party/LinkTicketAdapter$LinkTicketViewType;", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleRecyclerViewItem;", "<init>", "()V", "showSeparator", "", "getShowSeparator", "()Z", "setShowSeparator", "(Z)V", "getViewType", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class LinkTicketViewType extends AccessibleRecyclerViewItem {
        public static final int $stable = 8;
        private boolean showSeparator;

        public final boolean getShowSeparator() {
            return this.showSeparator;
        }

        @Override // com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem
        public int getViewType() {
            return LinkTicketAdapter.VIEW_TYPE;
        }

        public final void setShowSeparator(boolean z) {
            this.showSeparator = z;
        }
    }

    public LinkTicketAdapter(@NotNull LinkTicketActions linkTicketActions, @NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(linkTicketActions, "actions");
        Intrinsics.checkNotNullParameter(recommenderThemer, "themer");
        this.actions = linkTicketActions;
        this.themer = recommenderThemer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$0(LinkTicketAdapter linkTicketAdapter, View view) {
        linkTicketAdapter.actions.onLinkTicketClicked();
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public LinkTicketViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        CreatePartyLinkTicketBinding createPartyLinkTicketBindingInflate = CreatePartyLinkTicketBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(createPartyLinkTicketBindingInflate, "inflate(...)");
        return new LinkTicketViewHolder(createPartyLinkTicketBindingInflate);
    }

    public void onBindViewHolder(@NotNull LinkTicketViewHolder holder, @NotNull LinkTicketViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        CreatePartyLinkTicketBinding binding = holder.getBinding();
        View view = binding.createPartyLinkTicketLine;
        Intrinsics.checkNotNullExpressionValue(view, "createPartyLinkTicketLine");
        view.setVisibility(item.getShowSeparator() ? 0 : 8);
        binding.btnCreatePartyLinkTicket.setText(this.themer.getPeptasiaIcon(MerlinIconType.CreatePartyLinkTicketsIcon).toString());
        binding.txtCreatePartyLinkTicket.setText(this.themer.getString(MerlinStringType.CreatePartyLinkTicketsCta));
        holder.getContainer().setOnClickListener(new View.OnClickListener() { // from class: q50.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LinkTicketAdapter.onBindViewHolder$lambda$0$0(this.a, view2);
            }
        });
    }
}
