package com.disney.wdpro.ma.ui.views.party;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.ui.R;
import com.disney.wdpro.ma.ui.databinding.MaPartyMembersHorizontalListViewBinding;
import com.disney.wdpro.ma.view_commons.decorators.MARecyclerViewOffsetDecoration;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/party/MAPartyMembersHorizontalListView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/ma/ui/databinding/MaPartyMembersHorizontalListViewBinding;", "rvOffsetDecoration", "Lcom/disney/wdpro/ma/view_commons/decorators/MARecyclerViewOffsetDecoration;", "setupView", "", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "usesAdmissionTypeIcons", "", "guests", "", "Lcom/disney/wdpro/ma/ui/views/party/MAPartyMemberAdapter$MAPartyGuestModel;", "ma-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAPartyMembersHorizontalListView extends ConstraintLayout {

    @NotNull
    private MaPartyMembersHorizontalListViewBinding binding;

    @Nullable
    private MARecyclerViewOffsetDecoration rvOffsetDecoration;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAPartyMembersHorizontalListView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setupView(@NotNull MAAssetTypeRendererFactory rendererFactory, boolean usesAdmissionTypeIcons, @NotNull Set<MAPartyMemberAdapter.MAPartyGuestModel> guests) {
        Intrinsics.checkNotNullParameter(rendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(guests, "guests");
        MAPartyMemberAdapter mAPartyMemberAdapter = new MAPartyMemberAdapter(CollectionsKt.toList(guests), rendererFactory, usesAdmissionTypeIcons);
        RecyclerView recyclerView = this.binding.partyMembersListRecyclerView;
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(mAPartyMemberAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        if (this.rvOffsetDecoration == null) {
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            MARecyclerViewOffsetDecoration mARecyclerViewOffsetDecoration = new MARecyclerViewOffsetDecoration(new MARecyclerViewOffsetDecoration.MADefaultOffsetMeasuringStrategy(context, new ViewMargins(0, 0, R.dimen.ma_your_party_member_margin, 0), new MARecyclerViewOffsetDecoration.MADefaultOffsetMeasuringStrategy.ListPositionMarginOverride.FrontOfList(new ViewMargins(R.dimen.margin_normal, 0, R.dimen.ma_your_party_member_margin, 0))));
            recyclerView.addItemDecoration(mARecyclerViewOffsetDecoration);
            this.rvOffsetDecoration = mARecyclerViewOffsetDecoration;
        }
        mAPartyMemberAdapter.notifyDataSetChanged();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAPartyMembersHorizontalListView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MAPartyMembersHorizontalListView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        MaPartyMembersHorizontalListViewBinding maPartyMembersHorizontalListViewBindingInflate = MaPartyMembersHorizontalListViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(maPartyMembersHorizontalListViewBindingInflate, "inflate(...)");
        this.binding = maPartyMembersHorizontalListViewBindingInflate;
    }

    public /* synthetic */ MAPartyMembersHorizontalListView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
