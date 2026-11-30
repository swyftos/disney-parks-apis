package com.disney.wdpro.recommender.ui.create_party;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.common.SectionHeaderAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/create_party/YourPartySectionHeaderAdapter;", "Lcom/disney/wdpro/recommender/ui/common/SectionHeaderAdapter;", "actions", "Lcom/disney/wdpro/recommender/ui/create_party/YourPartySectionHeaderAdapter$YourPartyActions;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "<init>", "(Lcom/disney/wdpro/recommender/ui/create_party/YourPartySectionHeaderAdapter$YourPartyActions;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "onBindViewHolder", "", "holder", "Lcom/disney/wdpro/recommender/ui/common/SectionHeaderAdapter$SectionHeaderViewHolder;", ScanAndGoApiPathConstants.PATH_ITEM, "Lcom/disney/wdpro/recommender/ui/common/SectionHeaderAdapter$SectionHeaderViewItem;", "YourPartyActions", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class YourPartySectionHeaderAdapter extends SectionHeaderAdapter {
    public static final int $stable = 8;

    @NotNull
    private final YourPartyActions actions;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/create_party/YourPartySectionHeaderAdapter$YourPartyActions;", "", "getYourPartySize", "", "getPartySizeLimit", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface YourPartyActions {
        int getPartySizeLimit();

        int getYourPartySize();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YourPartySectionHeaderAdapter(@NotNull YourPartyActions yourPartyActions, @NotNull RecommenderThemer recommenderThemer) {
        super(recommenderThemer);
        Intrinsics.checkNotNullParameter(yourPartyActions, "actions");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        this.actions = yourPartyActions;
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
        super.onBindViewHolder(holder, item);
        int yourPartySize = this.actions.getYourPartySize();
        Map<String, ? extends Object> mapMapOf = MapsKt.mapOf(TuplesKt.to("partySize", Integer.valueOf(yourPartySize)));
        MerlinStringType headerStringType = item.getHeaderStringType();
        if (headerStringType != null) {
            setTitleText(holder, this.recommenderThemer.getString(headerStringType, mapMapOf), MerlinStringType.CreatePartyYourPartySingularHeaderAccessibility, mapMapOf);
        }
        int partySizeLimit = this.actions.getPartySizeLimit();
        if (partySizeLimit > 0) {
            Map mapMapOf2 = MapsKt.mapOf(TuplesKt.to("partySize", Integer.valueOf(partySizeLimit)));
            holder.getBinding().subtitleText.setVisibility(0);
            holder.getBinding().subtitleText.setText(this.recommenderThemer.getString(MerlinStringType.CreatePartyYourPartySizeSubtitle, mapMapOf2));
        } else {
            holder.getBinding().subtitleText.setVisibility(8);
        }
        if (item.getAccessibilityStringType() != null) {
            MerlinStringType accessibilityStringType = item.getAccessibilityStringType();
            if (accessibilityStringType != null) {
                holder.getBinding().titleText.setContentDescription(this.recommenderThemer.getString(accessibilityStringType, MapsKt.mapOf(new Pair[]{TuplesKt.to("text", holder.getBinding().titleText.getText()), TuplesKt.to("count", Integer.valueOf(yourPartySize))})));
                return;
            }
            return;
        }
        handleAccessibilityUpdate(this.recommenderThemer.getString(MerlinStringType.CreatePartyYourPartyHeaderAccessibility, mapMapOf), holder, item);
    }
}
