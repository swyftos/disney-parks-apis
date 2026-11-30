package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;
import com.disney.wdpro.facilityui.n2;
import java.text.SimpleDateFormat;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class l extends j0 {
    private final com.disney.wdpro.commons.utils.l glueTextUtil;
    private final com.disney.wdpro.commons.x time;

    @Inject
    public l(Context context, com.disney.wdpro.commons.x xVar, com.disney.wdpro.commons.utils.l lVar) {
        super(context, null);
        this.time = xVar;
        this.glueTextUtil = lVar;
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0
    /* JADX INFO: renamed from: a */
    public void onBindViewHolder(j0.a aVar, jo.t tVar) {
        String strC;
        ro.v vVar = (ro.v) tVar.getFinderDetailViewModel().n();
        aVar.header.setText(this.glueTextUtil.c(this.context.getResources().getString(n2.cb_finder_detail_events_dates_header)));
        SimpleDateFormat simpleDateFormatY = this.time.y();
        if (com.google.common.base.y.b(vVar.j()) || com.google.common.base.y.b(vVar.d())) {
            strC = this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_events_dates_not_available));
        } else {
            SimpleDateFormat simpleDateFormatB = this.time.b(this.context.getString(n2.events_date_format));
            strC = String.format(this.glueTextUtil.c(this.context.getString(n2.cb_events_dates_subtext_display_format)), com.disney.wdpro.commons.x.g(vVar.j(), simpleDateFormatY, simpleDateFormatB), com.disney.wdpro.commons.x.g(vVar.d(), simpleDateFormatY, simpleDateFormatB));
        }
        aVar.value.setText(strC);
    }
}
