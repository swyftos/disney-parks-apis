package com.disney.wdpro.commons.config.manager;

import com.disney.wdpro.commons.ResponseEvent;
import com.disney.wdpro.commons.config.model.RemoteConfig;
import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.UIEvent;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface RemoteConfigManager extends CacheContextModifier<RemoteConfigManager> {

    public static class RemoteConfigEvent extends ResponseEvent<RemoteConfig> {
    }

    @UIEvent
    RemoteConfigEvent fetchConfiguration();
}
