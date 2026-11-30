package com.disney.wdpro.wayfindingui.ui.ctas;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facilityui.fragments.u3;
import com.disney.wdpro.support.anim.e;
import com.disney.wdpro.wayfindingui.ui.activities.LocationSelectionActivity;
import gp.q;
import java.io.Serializable;
import javax.inject.Inject;
import r90.f;
import r90.i;

/* JADX INFO: loaded from: classes30.dex */
public class b implements u3.b {
    @Inject
    public b() {
    }

    public NavigationEntry a(String str, Context context, q qVar, boolean z) {
        Intent intent = new Intent(context, (Class<?>) LocationSelectionActivity.class);
        intent.putExtra("destination_facility", str);
        intent.putExtra("facility_filter", (Serializable) qVar);
        intent.putExtra("isFoundationScreen", !z);
        IntentNavigationEntry.b bVar = new IntentNavigationEntry.b(intent);
        if (z) {
            bVar.withAnimations(new e());
        } else {
            bVar.x(f.tabContainer, context.getString(i.foundationTransitionName));
        }
        return bVar.m();
    }
}
