package com.disney.wdpro.facilityui.adapters.parkhours;

import android.content.Context;
import android.text.TextUtils;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class o extends a<com.disney.wdpro.facilityui.model.parkhours.i> {
    @Inject
    public o(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a.C0007a c0007a, com.disney.wdpro.facilityui.model.parkhours.i iVar) {
        String strA = com.disney.wdpro.commons.utils.m.a(this.context.getString(iVar.b()));
        String strA2 = com.disney.wdpro.commons.utils.m.a(this.context.getString(iVar.a()));
        c0007a.messageTitle.setText(strA);
        if (TextUtils.isEmpty(strA2)) {
            c0007a.messageSubtitle.setVisibility(8);
        } else {
            c0007a.messageSubtitle.setText(strA2);
            c0007a.messageSubtitle.setVisibility(0);
        }
    }
}
