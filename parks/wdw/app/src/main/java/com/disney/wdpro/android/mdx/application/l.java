package com.disney.wdpro.android.mdx.application;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.eservices_ui.resort.ui.activities.ResortReservationDetailsActivity;
import com.disney.wdpro.park.activities.FinderActivity;
import com.disney.wdpro.park.w;
import gp.q;
import gp.x;
import java.util.ArrayList;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: classes32.dex */
public class l extends w {
    @Inject
    public l(Context context, @Named("defaultFacilityDetailsNavigationProvider") com.disney.wdpro.facilityui.fragments.finder.d dVar) {
        super(context, dVar);
    }

    public IntentNavigationEntry b(Context context, x xVar, boolean z, q qVar, int i, String str, boolean z2, String str2, String str3, ArrayList<String> arrayList) {
        if (xVar.getFacilityType().getType() != gp.w.a.HOTELS) {
            return super.b(context, xVar, z, qVar, i, str, z2, str2, str3, arrayList);
        }
        IntentNavigationEntry.b bVar = new IntentNavigationEntry.b(ResortReservationDetailsActivity.createIntentForFacility(context, xVar, new IntentNavigationEntry.b(new Intent(context, (Class<?>) FinderActivity.class)).o().q().m()));
        if (z2) {
            bVar.x(vk.g.tabContainer, context.getString(vk.k.foundationTransitionName));
        }
        return bVar.m();
    }
}
