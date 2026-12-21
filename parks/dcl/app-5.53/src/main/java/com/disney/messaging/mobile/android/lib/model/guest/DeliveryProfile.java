package com.disney.messaging.mobile.android.lib.model.guest;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface DeliveryProfile {
    Address getAddress();

    String getDeviceId();

    String getId();

    Subscription getMembership(String str);

    List<Subscription> getMemberships();

    boolean hasInboxDomainId(String str);

    boolean isCurrent();

    boolean isEnabled();
}
