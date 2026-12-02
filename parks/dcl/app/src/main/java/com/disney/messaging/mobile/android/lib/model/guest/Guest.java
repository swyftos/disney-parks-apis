package com.disney.messaging.mobile.android.lib.model.guest;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public interface Guest {
    DeliveryProfileImpl findProfileBy(String str);

    DeliveryProfile getCurrentGcmProfile();

    List<DeliveryProfile> getDeliveryProfiles();

    String getExternalId();
}
