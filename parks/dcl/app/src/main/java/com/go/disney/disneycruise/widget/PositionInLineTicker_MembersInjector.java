package com.go.disney.disneycruise.widget;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes5.dex */
public final class PositionInLineTicker_MembersInjector implements MembersInjector<PositionInLineTicker> {
    public static void injectAppMetricsHelper(PositionInLineTicker positionInLineTicker, AppMetricsHelper appMetricsHelper) {
        positionInLineTicker.appMetricsHelper = appMetricsHelper;
    }
}
