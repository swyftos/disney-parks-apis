package pv;

import android.content.Context;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class k0 implements com.disney.wdpro.commons.h {
    private final Context context;
    private final Locale originalDeviceLocale;
    private final RemoteConfiguration remoteConfiguration;
    private final com.disney.wdpro.commons.i ticketSalesGeolocationConfiguration;

    public k0(Context context, com.disney.wdpro.commons.i iVar, Locale locale, RemoteConfiguration remoteConfiguration) {
        this.context = context;
        this.ticketSalesGeolocationConfiguration = iVar;
        this.originalDeviceLocale = locale;
        this.remoteConfiguration = remoteConfiguration;
    }

    @Override // com.disney.wdpro.commons.h
    public String getCountryCode() {
        String strI = com.disney.wdpro.commons.monitor.h.i(this.context);
        return com.google.common.base.v.b(strI) ? this.originalDeviceLocale.getCountry() : strI;
    }
}
