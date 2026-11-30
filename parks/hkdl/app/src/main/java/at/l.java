package at;

import android.content.Context;
import java.text.SimpleDateFormat;
import javax.inject.Inject;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class l extends h0 {
    private final bp.l glueTextUtil;
    private final com.disney.wdpro.commons.x time;

    @Inject
    public l(Context context, com.disney.wdpro.commons.x xVar, bp.l lVar) {
        super(context, null);
        this.time = xVar;
        this.glueTextUtil = lVar;
    }

    @Override // at.h0, com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: c */
    public void onBindViewHolder(h0.a aVar, ft.t tVar) {
        String strC;
        au.v vVar = (au.v) tVar.getFinderDetailViewModel().n();
        aVar.header.setText(this.glueTextUtil.c(this.context.getResources().getString(n2.cb_finder_detail_events_dates_header)));
        SimpleDateFormat simpleDateFormatQ = this.time.q();
        if (com.google.common.base.v.b(vVar.i()) || com.google.common.base.v.b(vVar.d())) {
            strC = this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_events_dates_not_available));
        } else {
            SimpleDateFormat simpleDateFormatB = this.time.b(this.context.getString(n2.events_date_format));
            strC = String.format(this.glueTextUtil.c(this.context.getString(n2.cb_events_dates_subtext_display_format)), com.disney.wdpro.commons.x.f(vVar.i(), simpleDateFormatQ, simpleDateFormatB), com.disney.wdpro.commons.x.f(vVar.d(), simpleDateFormatQ, simpleDateFormatB));
        }
        aVar.value.setText(strC);
    }
}
