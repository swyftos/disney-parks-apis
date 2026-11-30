package com.disney.wdpro.recommender.ui.park_time;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.databinding.CommonSectionHeaderBinding;
import com.disney.wdpro.recommender.ui.common.SectionHeaderAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/park_time/SelectTimeHeaderAdapter;", "Lcom/disney/wdpro/recommender/ui/common/SectionHeaderAdapter;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "<init>", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "onBindViewHolder", "", "holder", "Lcom/disney/wdpro/recommender/ui/common/SectionHeaderAdapter$SectionHeaderViewHolder;", ScanAndGoApiPathConstants.PATH_ITEM, "Lcom/disney/wdpro/recommender/ui/common/SectionHeaderAdapter$SectionHeaderViewItem;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class SelectTimeHeaderAdapter extends SectionHeaderAdapter {
    public static final int $stable = 8;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectTimeHeaderAdapter(@NotNull RecommenderThemer recommenderThemer) {
        super(recommenderThemer);
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        this.recommenderThemer = recommenderThemer;
    }

    @Override // com.disney.wdpro.recommender.ui.common.SectionHeaderAdapter, com.disney.wdpro.recommender.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.recommender.ui.common.SectionHeaderAdapter, com.disney.wdpro.recommender.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter
    public void onBindViewHolder(@NotNull SectionHeaderAdapter.SectionHeaderViewHolder holder, @NotNull SectionHeaderAdapter.SectionHeaderViewItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        CommonSectionHeaderBinding binding = holder.getBinding();
        super.onBindViewHolder(holder, item);
        binding.titleText.setText(this.recommenderThemer.getString(MerlinStringType.ParkTimeSelectTimeTitle));
        binding.subtitleText.setText(this.recommenderThemer.getString(MerlinStringType.ParkTimeSelectTimeDescription));
        binding.subtitleText.setVisibility(0);
    }
}
