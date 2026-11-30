package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.photopass_plus.host_app.PhotoPassPlusHostContext;
import com.disney.wdpro.ticket_sales_base_lib.business.PhotoPassPlusEnvironment;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes32.dex */
public class aa {
    @Singleton
    PhotoPassPlusEnvironment b(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    public PhotoPassPlusHostContext c(final Context context) {
        return new PhotoPassPlusHostContext() { // from class: com.disney.wdpro.android.mdx.application.di.z9
            public final String getHelpDeskPhoneNumber() {
                return context.getString(vk.k.photopass_helpdesk_phone_number);
            }
        };
    }
}
