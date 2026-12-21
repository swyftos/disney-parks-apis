package com.disney.messaging.mobile.android.lib.hook;

import android.content.Context;
import com.disney.messaging.mobile.android.lib.config.UmConfiguration;
import com.disney.messaging.mobile.android.lib.manager.Callback;
import com.disney.messaging.mobile.android.lib.model.guest.Guest;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class UMHostAppProvider {
    public Context applicationContext;
    public String autoGuestPreferenceKey;
    public Callback<Guest> guestCallback;
    public String guestExternalIdToSelect;
    public HashMap<String, Object> notificationActions;
    protected UmNotificationFactory notificationFactory;
    protected boolean shouldSelectSpecificGuest;
    public UmConfiguration umConfiguration;

    private UMHostAppProvider() {
        this.shouldSelectSpecificGuest = false;
    }

    public static class Builder {
        private UMHostAppProvider hostAppProvider;

        public Builder(Context context, UmConfiguration umConfiguration) {
            UMHostAppProvider uMHostAppProvider = new UMHostAppProvider();
            this.hostAppProvider = uMHostAppProvider;
            uMHostAppProvider.applicationContext = context;
            uMHostAppProvider.umConfiguration = umConfiguration;
            uMHostAppProvider.notificationActions = new HashMap<>();
        }

        public UMHostAppProvider build() {
            return this.hostAppProvider;
        }
    }
}
