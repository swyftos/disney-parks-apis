package com.disney.wdpro.recommender.ui.park_time;

import android.widget.TextView;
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
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/park_time/ParkHopHeaderAdapter;", "Lcom/disney/wdpro/recommender/ui/common/SectionHeaderAdapter;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "actions", "Lcom/disney/wdpro/recommender/ui/park_time/ParkHopHeaderAdapter$ParkHopHeaderActions;", "<init>", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/recommender/ui/park_time/ParkHopHeaderAdapter$ParkHopHeaderActions;)V", "onBindViewHolder", "", "holder", "Lcom/disney/wdpro/recommender/ui/common/SectionHeaderAdapter$SectionHeaderViewHolder;", ScanAndGoApiPathConstants.PATH_ITEM, "Lcom/disney/wdpro/recommender/ui/common/SectionHeaderAdapter$SectionHeaderViewItem;", "ParkHopHeaderActions", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ParkHopHeaderAdapter extends SectionHeaderAdapter {
    public static final int $stable = 8;

    @NotNull
    private final ParkHopHeaderActions actions;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/park_time/ParkHopHeaderAdapter$ParkHopHeaderActions;", "", "getParkName", "", "isCustomizingParkHours", "", "showCurrentParkItem", "hasOnboarded", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface ParkHopHeaderActions {
        @NotNull
        String getParkName();

        boolean hasOnboarded();

        boolean isCustomizingParkHours();

        boolean showCurrentParkItem();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParkHopHeaderAdapter(@NotNull RecommenderThemer recommenderThemer, @NotNull ParkHopHeaderActions parkHopHeaderActions) {
        super(recommenderThemer);
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(parkHopHeaderActions, "actions");
        this.recommenderThemer = recommenderThemer;
        this.actions = parkHopHeaderActions;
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
        String parkName = this.actions.getParkName();
        boolean z = this.actions.showCurrentParkItem() && !this.actions.hasOnboarded();
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("park", parkName));
        TextView textView = binding.titleText;
        RecommenderThemer recommenderThemer = this.recommenderThemer;
        MerlinStringType merlinStringType = MerlinStringType.ParkTimeParkFirstPassHeaderTitle;
        textView.setText(recommenderThemer.getString(merlinStringType, mapMapOf));
        if (z) {
            binding.titleText.setText(this.recommenderThemer.getString(merlinStringType));
            binding.subtitleText.setText(this.recommenderThemer.getString(MerlinStringType.ParkTimeParkHeaderFirstPassDescription));
        } else {
            binding.titleText.setText(this.recommenderThemer.getString(MerlinStringType.ParkTimeParkAdditionalPassHeaderTitle));
            binding.subtitleText.setText(this.recommenderThemer.getString(MerlinStringType.ParkTimeParkHeaderAdditionalPassDescription));
        }
        binding.titleText.setContentDescription(this.recommenderThemer.getString(MerlinStringType.CommonAccessibilityHeading, MapsKt.mapOf(TuplesKt.to("text", holder.getBinding().titleText.getText()))));
        binding.subtitleText.setVisibility(0);
    }
}
