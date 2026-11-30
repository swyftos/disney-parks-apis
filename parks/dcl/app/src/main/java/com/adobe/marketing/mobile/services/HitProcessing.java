package com.adobe.marketing.mobile.services;

/* JADX INFO: loaded from: classes2.dex */
public interface HitProcessing {
    void processHit(DataEntity dataEntity, HitProcessingResult hitProcessingResult);

    int retryInterval(DataEntity dataEntity);
}
