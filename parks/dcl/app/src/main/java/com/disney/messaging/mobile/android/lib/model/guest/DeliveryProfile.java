package com.disney.messaging.mobile.android.lib.model.guest;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
