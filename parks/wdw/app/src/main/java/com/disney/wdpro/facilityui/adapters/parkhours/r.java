package com.disney.wdpro.facilityui.adapters.parkhours;

import android.content.Context;
import com.disney.wdpro.facilityui.o2;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class r extends a<com.disney.wdpro.facilityui.model.parkhours.p> {
    @Inject
    public r(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a.C0007a c0007a, com.disney.wdpro.facilityui.model.parkhours.p pVar) {
        int iB = pVar.b();
        int iA = pVar.a();
        c0007a.messageTitle.setText(iB);
        if (iA == o2.cb_empty_string) {
            c0007a.messageSubtitle.setVisibility(8);
        } else {
            c0007a.messageSubtitle.setText(iA);
            c0007a.messageSubtitle.setVisibility(0);
        }
    }
}
