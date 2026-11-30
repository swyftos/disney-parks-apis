package com.disney.wdpro.park.tangram.support;

import android.view.View;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.TrackingData;
import com.disney.wdpro.tangram.support.TrackEventsSupport;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/park/tangram/support/TangramTrackEventsSupport;", "Lcom/disney/wdpro/tangram/support/TrackEventsSupport;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "<init>", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/AnalyticsHelper;", "onTrackHandle", "", "targetView", "Landroid/view/View;", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "eventType", "Lcom/disney/wdpro/tangram/support/TrackEventsSupport$TrackType;", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TangramTrackEventsSupport extends TrackEventsSupport {
    private final AnalyticsHelper analyticsHelper;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TrackEventsSupport.TrackType.values().length];
            try {
                iArr[TrackEventsSupport.TrackType.ACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TrackEventsSupport.TrackType.STATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public TangramTrackEventsSupport(AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.analyticsHelper = analyticsHelper;
    }

    public final AnalyticsHelper getAnalyticsHelper() {
        return this.analyticsHelper;
    }

    @Override // com.disney.wdpro.tangram.support.CellTrackHandle
    public boolean onTrackHandle(View targetView, BaseData baseData, TrackEventsSupport.TrackType eventType) {
        TrackingData andFillTrackData;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (baseData == null || (andFillTrackData = baseData.getAndFillTrackData()) == null) {
            return false;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[eventType.ordinal()];
        if (i == 1) {
            String actionKey = getActionKey(andFillTrackData);
            if (actionKey != null && (!StringsKt.isBlank(actionKey)) && !getActionData(baseData).isEmpty()) {
                this.analyticsHelper.trackEvent(getActionKey(andFillTrackData), getActionData(baseData));
                getActionKey(andFillTrackData);
                Objects.toString(getActionData(baseData));
            }
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            String stateKey = getStateKey(andFillTrackData);
            if (stateKey != null && (!StringsKt.isBlank(stateKey)) && !getStateData(baseData).isEmpty()) {
                this.analyticsHelper.trackEvent(getStateKey(andFillTrackData), getStateData(baseData));
                getStateKey(andFillTrackData);
                Objects.toString(getStateData(baseData));
            }
        }
        return true;
    }
}
