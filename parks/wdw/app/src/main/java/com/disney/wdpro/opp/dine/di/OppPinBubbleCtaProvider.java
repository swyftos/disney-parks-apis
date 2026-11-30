package com.disney.wdpro.opp.dine.di;

import android.content.Context;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.fragments.r3;
import com.disney.wdpro.facilityui.fragments.t3;
import com.disney.wdpro.opp.dine.activity.OppDineActivity;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import gp.w;
import gp.x;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
@Singleton
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/di/OppPinBubbleCtaProvider;", "Lcom/disney/wdpro/facilityui/fragments/t3;", "Lim0/a;", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "oppAnalyticsHelper", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "<init>", "(Lim0/a;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", "Landroid/content/Context;", "context", "Lgp/x;", "finderItem", "Lcom/disney/wdpro/facilityui/fragments/r3;", "getPinBubbleCTAConfig", "(Landroid/content/Context;Lgp/x;)Lcom/disney/wdpro/facilityui/fragments/r3;", "Lim0/a;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OppPinBubbleCtaProvider implements t3 {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final im0.a<OppAnalyticsHelper> oppAnalyticsHelper;

    public OppPinBubbleCtaProvider(@NotNull im0.a<OppAnalyticsHelper> aVar, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(aVar, "oppAnalyticsHelper");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.oppAnalyticsHelper = aVar;
        this.copyProvider = mobileOrderCopyProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPinBubbleCTAConfig$lambda$0(OppPinBubbleCtaProvider oppPinBubbleCtaProvider, x xVar) {
        ((OppAnalyticsHelper) oppPinBubbleCtaProvider.oppAnalyticsHelper.get()).trackActionOrderFoodFromMapView(xVar);
        return Unit.INSTANCE;
    }

    @Nullable
    public r3 getPinBubbleCTAConfig(@NotNull Context context, @NotNull final x finderItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        if (finderItem.getFacilityType().getType() == w.a.DINING) {
            return new r3.a().e(this.copyProvider.getMapBubblePrimaryCta()).f(OppDineActivity.createIntentNavigationToMenuList(context, finderItem, new com.disney.wdpro.support.anim.c(), FinderDetailsActivity.class, true)).c(new Function0() { // from class: com.disney.wdpro.opp.dine.di.l
                public final Object invoke() {
                    return OppPinBubbleCtaProvider.getPinBubbleCTAConfig$lambda$0(this.a, finderItem);
                }
            }).a();
        }
        return null;
    }
}
