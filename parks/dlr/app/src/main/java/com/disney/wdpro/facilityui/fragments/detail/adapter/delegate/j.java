package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.family_and_friends_ui.util.Constants;
import java.util.Locale;
import javax.inject.Inject;
import org.apache.tika.metadata.TikaCoreProperties;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class j extends j0 {
    private final com.disney.wdpro.commons.utils.l glueTextUtil;

    @Inject
    public j(Context context, com.disney.wdpro.commons.utils.l lVar) {
        super(context, null);
        this.glueTextUtil = lVar;
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0
    /* JADX INFO: renamed from: a */
    public void onBindViewHolder(j0.a aVar, jo.t tVar) {
        ro.v vVar = (ro.v) tVar.getFinderDetailViewModel().n();
        String strC = vVar.c();
        String[] strArrSplit = com.google.common.base.y.b(strC) ? null : strC.split(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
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
            sb.append(Constants.WHITE_SPACE_STRING);
            sb.append(this.glueTextUtil.c(this.context.getResources().getString(n2.cb_hours)));
        } else {
            sb.append(String.format(this.glueTextUtil.c(this.context.getResources().getString(numR.intValue() > 1 ? n2.cb_hours : n2.cb_hour)), numR));
        }
        aVar.header.setText(this.glueTextUtil.c(this.context.getResources().getString(n2.cb_duration)));
        aVar.value.setText(sb.toString());
    }
}
