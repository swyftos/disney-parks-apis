package com.disney.messaging.mobile.android.lib.manager;

import com.disney.messaging.mobile.android.lib.config.BeansContainer;

/* JADX INFO: loaded from: classes3.dex */
public class UmManagerProvider {
    public static UmGuestManager getUmGuestManager() {
        return BeansContainer.getInstance().getUmGuestManager();
    }

    public static UmListManager getUmListManager() {
        return BeansContainer.getInstance().getUmListManager();
    }

    public static UmInboxManager getUmInboxManager() {
        return BeansContainer.getInstance().getUmInboxManager();
    }
}
