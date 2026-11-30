package at;

import android.content.Context;
import java.util.Locale;
import javax.inject.Inject;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class j extends h0 {
    private final bp.l glueTextUtil;

    @Inject
    public j(Context context, bp.l lVar) {
        super(context, null);
        this.glueTextUtil = lVar;
    }

    @Override // at.h0, com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: c */
    public void onBindViewHolder(h0.a aVar, ft.t tVar) {
        au.v vVar = (au.v) tVar.getFinderDetailViewModel().n();
        String strC = vVar.c();
        String[] strArrSplit = com.google.common.base.v.b(strC) ? null : strC.split(":");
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
            sb.append(String.format(this.glueTextUtil.c(this.context.getResources().getString(numR2.intValue() > 1 ? n2.cb_minutes : n2.cb_minute)), numR2));
        } else if (numR2.intValue() != 0) {
            String str = String.format(Locale.getDefault(), "%.1f", Float.valueOf(numR2.intValue() / 60.0f));
            sb.append(numR);
            sb.append(str.substring(str.indexOf(46)));
            sb.append(" ");
            sb.append(this.glueTextUtil.c(this.context.getResources().getString(n2.cb_hours)));
        } else {
            sb.append(String.format(this.glueTextUtil.c(this.context.getResources().getString(numR.intValue() > 1 ? n2.cb_hours : n2.cb_hour)), numR));
        }
        aVar.header.setText(this.glueTextUtil.c(this.context.getResources().getString(n2.cb_duration)));
        aVar.value.setText(sb.toString());
    }
}
