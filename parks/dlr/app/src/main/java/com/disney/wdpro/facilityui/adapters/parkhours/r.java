package com.disney.wdpro.facilityui.adapters.parkhours;

import android.content.Context;
import com.disney.wdpro.facilityui.n2;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class r extends a<com.disney.wdpro.facilityui.model.parkhours.p> {
    @Inject
    public r(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a.C0002a c0002a, com.disney.wdpro.facilityui.model.parkhours.p pVar) {
        int iB = pVar.b();
        int iA = pVar.a();
        c0002a.messageTitle.setText(iB);
        if (iA == n2.cb_empty_string) {
            c0002a.messageSubtitle.setVisibility(8);
        } else {
            c0002a.messageSubtitle.setText(iA);
            c0002a.messageSubtitle.setVisibility(0);
        }
    }
}
