package jw;

import android.content.Context;
import au.x;
import b30.q;
import com.disney.wdpro.facilityui.fragments.PinBubbleCTAFacilityConfig;
import com.disney.wdpro.facilityui.fragments.r3;
import com.disney.wdpro.facilityui.fragments.y0;
import pv.j0;
import q80.p;
import q80.r;
import qt.g0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class i implements y0 {
    private c config;
    private Context context;
    private q parkLibLocalizationUtils;
    private r3 reserveDiningPinBubbleCtaProvider;

    public i(Context context, r3 r3Var, c cVar, q qVar) {
        this.context = context;
        this.reserveDiningPinBubbleCtaProvider = r3Var;
        this.config = cVar;
        this.parkLibLocalizationUtils = qVar;
    }

    @Override // com.disney.wdpro.facilityui.fragments.y0
    public PinBubbleCTAFacilityConfig f(x xVar, boolean z, ws.i iVar) {
        if (z) {
            return this.reserveDiningPinBubbleCtaProvider.a(this.context, xVar);
        }
        return null;
    }

    @Override // com.disney.wdpro.facilityui.fragments.y0
    public g0 g() {
        return this.config.g();
    }

    @Override // com.disney.wdpro.facilityui.fragments.y0
    public r i(Context context) {
        r rVar = new r();
        wo.f fVar = wo.f.LOCATION;
        rVar.b(fVar, new p(context.getString(j0.permission_location_title), context.getString(j0.permission_location_message)));
        rVar.a(fVar, new p((String) null, this.parkLibLocalizationUtils.c(j0.cb_permissions_locationMessageDeniedPermanently)));
        return rVar;
    }
}
