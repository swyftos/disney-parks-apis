package com.facebook.imagepipeline.listener;

import com.facebook.imagepipeline.producers.ProducerContext;
import com.facebook.imagepipeline.producers.ProducerListener2;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public interface RequestListener2 extends ProducerListener2 {
    void onRequestCancellation(ProducerContext producerContext);

    void onRequestFailure(ProducerContext producerContext, Throwable th);

    void onRequestStart(ProducerContext producerContext);

    void onRequestSuccess(ProducerContext producerContext);
}
