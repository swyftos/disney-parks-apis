package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.domain.model.CleanCacheEvent;
import com.disney.wdpro.midichlorian.annotations.UIEvent;

/* JADX INFO: loaded from: classes5.dex */
public interface CleanCacheInteractor {
    @UIEvent
    CleanCacheEvent execute();
}
