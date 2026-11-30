package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;
import com.disney.wdpro.facilityui.o2;
import java.util.Locale;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class j extends j0 {
    private final com.disney.wdpro.commons.utils.l glueTextUtil;

    @Inject
    public j(Context context, com.disney.wdpro.commons.utils.l lVar) {
        super(context, null);
        this.glueTextUtil = lVar;
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0
    /* JADX INFO: renamed from: a */
    public void onBindViewHolder(j0.a aVar, yo.t tVar) {
        gp.v vVar = (gp.v) tVar.getFinderDetailViewModel().n();
        String strC = vVar.c();
        String[] strArrSplit = com.google.common.base.y.b(strC) ? null : strC.split(":");
        if (strArrSplit == null || strArrSplit.length < 2) {
            return;
        }
        Integer numR = com.google.common.primitives.g.r(strArrSplit[0]);
        Integer numR2 = com.google.common.primitives.g.r(strArrSplit[1]);
        if (numR == null || numR2 == null) {
            vVar.c();
            return;
        }
        StringBuilder sb = new StringBuilder();
        if (numR.intValue() == 0) {
            sb.append(String.format(this.glueTextUtil.c(this.context.getResources().getString(numR2.intValue() > 1 ? o2.cb_minutes : o2.cb_minute)), numR2));
        } else if (numR2.intValue() != 0) {
            String str = String.format(Locale.getDefault(), "%.1f", Float.valueOf(numR2.intValue() / 60.0f));
            sb.append(numR);
            sb.append(str.substring(str.indexOf(46)));
            sb.append(" ");
            sb.append(this.glueTextUtil.c(this.context.getResources().getString(o2.cb_hours)));
        } else {
            sb.append(String.format(this.glueTextUtil.c(this.context.getResources().getString(numR.intValue() > 1 ? o2.cb_hours : o2.cb_hour)), numR));
        }
        aVar.header.setText(this.glueTextUtil.c(this.context.getResources().getString(o2.cb_duration)));
        aVar.value.setText(sb.toString());
    }
}
