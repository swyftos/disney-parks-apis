package com.disney.wdpro.wayfindingui.ui.ctas;

import android.content.Context;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.facilityui.fragments.u3;
import com.google.common.collect.t1;
import gp.q;
import gp.x;
import java.util.Map;
import r90.i;

/* JADX INFO: loaded from: classes30.dex */
public class a extends com.disney.wdpro.facilityui.model.finderfilter.a {
    private final k analyticsHelper;
    private Context context;
    private final x finderItem;
    private boolean isSecondLevelFlow;
    private u3 wayfindingConfig;

    public a(Context context, u3 u3Var, boolean z, k kVar, x xVar) {
        this.context = context;
        this.wayfindingConfig = u3Var;
        this.isSecondLevelFlow = z;
        this.analyticsHelper = kVar;
        this.finderItem = xVar;
    }

    public NavigationEntry e(q qVar) {
        this.analyticsHelper.e("GetDirections", new Map.Entry[]{t1.m("link.category", "Finder"), t1.m("page.detailname", this.finderItem.getName())});
        return this.wayfindingConfig.a().a(this.finderItem.getId(), this.context, qVar, this.isSecondLevelFlow);
    }

    public String getIdentifier() {
        return com.disney.wdpro.facilityui.util.c.GET_DIRECTIONS.getFormattedIdentifier();
    }

    public NavigationEntry getNavigationEntry() {
        return e(null);
    }

    public int iconStringResource() {
        return i.icon_walking;
    }

    public int textResource() {
        return i.finder_detail_get_directions;
    }
}
