package com.adobe.marketing.mobile.services;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface HitProcessing {
    void processHit(DataEntity dataEntity, HitProcessingResult hitProcessingResult);

    int retryInterval(DataEntity dataEntity);
}
