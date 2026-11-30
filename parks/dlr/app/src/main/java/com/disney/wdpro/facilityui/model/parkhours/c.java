package com.disney.wdpro.facilityui.model.parkhours;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facilityui.activities.EarlyAdmissionsOptionsActivity;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class c implements com.disney.wdpro.support.recyclerview.f {
    private final Context context;

    @Inject
    public c(Context context) {
        this.context = context;
    }

    public NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar) {
        return new IntentNavigationEntry.b(EarlyAdmissionsOptionsActivity.c0(this.context)).withAnimations(new com.disney.wdpro.support.anim.d()).m();
    }
}
