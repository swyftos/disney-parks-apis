package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.photopass_plus.host_app.PhotoPassPlusHostContext;
import com.disney.wdpro.ticket_sales_base_lib.business.PhotoPassPlusEnvironment;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class q9 {
    @Singleton
    PhotoPassPlusEnvironment b(DLREnvironment dLREnvironment) {
        return dLREnvironment;
    }

    @Singleton
    PhotoPassPlusHostContext c(final Context context) {
        return new PhotoPassPlusHostContext() { // from class: com.disney.wdpro.dlr.di.p9
            public final String getHelpDeskPhoneNumber() {
                return context.getString(com.disney.wdpro.dlr.t.photopass_helpdesk_phone_number);
            }
        };
    }
}
