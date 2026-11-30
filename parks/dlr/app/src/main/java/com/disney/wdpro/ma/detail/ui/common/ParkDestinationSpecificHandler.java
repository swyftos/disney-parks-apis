package com.disney.wdpro.ma.detail.ui.common;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.party.MADetailsPartyMemberAdapter;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.MAReplacementOptionsFragment;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.service.business.DestinationCode;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/common/ParkDestinationSpecificHandler;", "", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "<init>", "(Lcom/disney/wdpro/commons/n;)V", "", "", "getParkSortOrder", "()Ljava/util/List;", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyMemberAdapter$DetailPartyAvatarConfig;", "getDetailPartyAvatarConfig", "()Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyMemberAdapter$DetailPartyAvatarConfig;", "Ljava/util/Comparator;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsFragment$MAReplacementParkInfo;", "Lkotlin/Comparator;", "getParkComparator", "()Ljava/util/Comparator;", "", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsFragment$MAReplacementExperienceParkTab;", "getParkMap", "()Ljava/util/Map;", "", "isWdwDestination", "Z", "()Z", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class ParkDestinationSpecificHandler {
    private final boolean isWdwDestination;

    @Inject
    public ParkDestinationSpecificHandler(@NotNull n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        this.isWdwDestination = Intrinsics.areEqual(nVar.h(), DestinationCode.WDW.getDestinationCode());
    }

    private final List<String> getParkSortOrder() {
        return this.isWdwDestination ? CollectionsKt.listOf(new String[]{"80007944", "80007838", "80007998", "80007823"}) : CollectionsKt.listOf(new String[]{"330339", "336894"});
    }

    @NotNull
    public final MADetailsPartyMemberAdapter.DetailPartyAvatarConfig getDetailPartyAvatarConfig() {
        if (!this.isWdwDestination) {
            return new MADetailsPartyMemberAdapter.DetailPartyAvatarConfig(R.dimen.dlr_card_avatar_height, R.dimen.dlr_card_avatar_width, R.dimen.dlr_party_member_text_width, R.dimen.margin_medium, MAImageCropStrategy.NONE);
        }
        int i = R.dimen.party_member_avatar_size;
        return new MADetailsPartyMemberAdapter.DetailPartyAvatarConfig(i, i, R.dimen.party_member_text_width, R.dimen.margin_xxlarge, MAImageCropStrategy.CIRCULAR);
    }

    @NotNull
    public final Comparator<MAReplacementOptionsFragment.MAReplacementParkInfo> getParkComparator() {
        final List<String> parkSortOrder = getParkSortOrder();
        return new Comparator() { // from class: com.disney.wdpro.ma.detail.ui.common.ParkDestinationSpecificHandler$getParkComparator$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(parkSortOrder.indexOf(((MAReplacementOptionsFragment.MAReplacementParkInfo) t).getParkId())), Integer.valueOf(parkSortOrder.indexOf(((MAReplacementOptionsFragment.MAReplacementParkInfo) t2).getParkId())));
            }
        };
    }

    @NotNull
    public final Map<String, MAReplacementOptionsFragment.MAReplacementExperienceParkTab> getParkMap() {
        return this.isWdwDestination ? MapsKt.mapOf(new Pair[]{TuplesKt.to("80007944", new MAReplacementOptionsFragment.MAReplacementExperienceParkTab(R.drawable.magickingdom_color, R.drawable.magickingdom_outline, R.color.magickingdom_tab_indicator_color)), TuplesKt.to("80007838", new MAReplacementOptionsFragment.MAReplacementExperienceParkTab(R.drawable.epcot_color, R.drawable.epcot_outline, R.color.epcot_tab_indicator_color)), TuplesKt.to("80007998", new MAReplacementOptionsFragment.MAReplacementExperienceParkTab(R.drawable.hollywood_color, R.drawable.hollywood_outline, R.color.hollywood_tab_indicator_color)), TuplesKt.to("80007823", new MAReplacementOptionsFragment.MAReplacementExperienceParkTab(R.drawable.animalkingdom_color, R.drawable.animalkingdom_outline, R.color.animalkingdom_tab_indicator_color))}) : MapsKt.mapOf(new Pair[]{TuplesKt.to("330339", new MAReplacementOptionsFragment.MAReplacementExperienceParkTab(R.drawable.disneyland_color, R.drawable.disneyland_outline, R.color.disneyland_tab_indicator_color)), TuplesKt.to("336894", new MAReplacementOptionsFragment.MAReplacementExperienceParkTab(R.drawable.californiaadventure_color, R.drawable.californiaadventure_outline, R.color.californiaadventure_tab_indicator_color))});
    }

    /* JADX INFO: renamed from: isWdwDestination, reason: from getter */
    public final boolean getIsWdwDestination() {
        return this.isWdwDestination;
    }
}
