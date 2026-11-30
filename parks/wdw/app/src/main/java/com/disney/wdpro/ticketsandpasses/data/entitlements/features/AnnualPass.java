package com.disney.wdpro.ticketsandpasses.data.entitlements.features;

/* JADX INFO: loaded from: classes28.dex */
public interface AnnualPass {
    String getAffiliationType();

    String getPassType();

    String getRenewedDate();

    boolean isRenewable();

    boolean isShared();

    boolean isSkipRenewal();
}
