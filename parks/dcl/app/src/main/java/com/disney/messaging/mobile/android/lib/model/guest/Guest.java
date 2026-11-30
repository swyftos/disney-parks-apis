package com.disney.messaging.mobile.android.lib.model.guest;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface Guest {
    DeliveryProfileImpl findProfileBy(String str);

    DeliveryProfile getCurrentGcmProfile();

    List<DeliveryProfile> getDeliveryProfiles();

    String getExternalId();
}
