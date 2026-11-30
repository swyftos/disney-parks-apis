package com.disney.wdpro.park;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.park.activities.FinderActivity;
import java.util.ArrayList;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: classes22.dex */
public class w implements v, com.disney.wdpro.facilityui.fragments.finder.d {
    protected final Context context;
    protected final com.disney.wdpro.facilityui.fragments.finder.d facilityDetailsNavigationProvider;

    @Inject
    public w(Context context, @Named("defaultFacilityDetailsNavigationProvider") com.disney.wdpro.facilityui.fragments.finder.d dVar) {
        this.context = context;
        this.facilityDetailsNavigationProvider = dVar;
    }

    @Override // com.disney.wdpro.park.v
    public IntentNavigationEntry a(Intent intent) {
        Intent intent2 = new Intent(this.context, (Class<?>) FinderActivity.class);
        if (intent != null && intent.getExtras() != null) {
            intent2.putExtras(intent.getExtras());
        }
        return new IntentNavigationEntry.b(intent2).m();
    }

    public IntentNavigationEntry b(Context context, gp.x xVar, boolean z, gp.q qVar, int i, String str, boolean z2, String str2, String str3, ArrayList<String> arrayList) {
        return this.facilityDetailsNavigationProvider.b(context, xVar, z, qVar, i, str, z2, str2, str3, arrayList);
    }
}
