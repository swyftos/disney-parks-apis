package com.go.disney.disneycruise.athome.adapter;

import android.content.Context;
import androidx.recyclerview.widget.DiffUtil;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.CommonLottieViewDA;
import com.go.disney.disneycruise.more.adapter.DclBaseAdapter;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtHomePreferenceCenterAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u000fJ\u0006\u0010\u0016\u001a\u00020\u000fR%\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/AtHomePreferenceCenterAdapter;", "Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;", AnalyticsConstants.DISNEY_PORT_MAP_STATE_SUFFIX, "", "", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "context", "Landroid/content/Context;", "<init>", "(Ljava/util/Map;Landroid/content/Context;)V", "getMap", "()Ljava/util/Map;", "lottieViewDA", "Lcom/go/disney/disneycruise/common/adapter/CommonLottieViewDA;", "setData", "", "list", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", com.go.disney.disneycruise.athome.utils.AnalyticsConstants.WEB_FLOW_ERROR, "", "playAnimation", "pauseAnimation", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AtHomePreferenceCenterAdapter extends DclBaseAdapter {
    public static final int $stable = 8;
    private final CommonLottieViewDA lottieViewDA;
    private final Map<Integer, DelegateAdapter<?, ?>> map;

    public final Map<Integer, DelegateAdapter<?, ?>> getMap() {
        return this.map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AtHomePreferenceCenterAdapter(Map<Integer, ? extends DelegateAdapter<?, ?>> map, Context context) {
        super(map, context);
        Intrinsics.checkNotNullParameter(map, AnalyticsConstants.DISNEY_PORT_MAP_STATE_SUFFIX);
        Intrinsics.checkNotNullParameter(context, "context");
        this.map = map;
        DelegateAdapter<?, ?> delegateAdapter = map.get(106);
        Intrinsics.checkNotNull(delegateAdapter, "null cannot be cast to non-null type com.go.disney.disneycruise.common.adapter.CommonLottieViewDA");
        this.lottieViewDA = (CommonLottieViewDA) delegateAdapter;
    }

    public static /* synthetic */ void setData$default(AtHomePreferenceCenterAdapter atHomePreferenceCenterAdapter, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        atHomePreferenceCenterAdapter.setData(list, z);
    }

    public final void setData(List<? extends RecyclerViewType> list, boolean error) {
        Intrinsics.checkNotNullParameter(list, "list");
        List list2 = ((GenericBaseRecyclerViewAdapter) this).items;
        Intrinsics.checkNotNullExpressionValue(list2, OnBoardMetricsAnalyticsConstants.ITEMS);
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new PreferenceCenterDiffCallback(list2, list, error));
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        ((GenericBaseRecyclerViewAdapter) this).items.clear();
        ((GenericBaseRecyclerViewAdapter) this).items.addAll(list);
        diffResultCalculateDiff.dispatchUpdatesTo(this);
    }

    public final void playAnimation() {
        CommonLottieViewDA commonLottieViewDA = this.lottieViewDA;
        if (commonLottieViewDA != null) {
            commonLottieViewDA.playAnimation();
        }
    }

    public final void pauseAnimation() {
        CommonLottieViewDA commonLottieViewDA = this.lottieViewDA;
        if (commonLottieViewDA != null) {
            commonLottieViewDA.pauseAnimation();
        }
    }
}
