package com.disney.wdpro.commons.config.manager;

import com.disney.wdpro.commons.config.model.RemoteConfig;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.UIEvent;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Deprecated
public interface RemoteConfigManager extends CacheContextModifier<RemoteConfigManager> {

    public static class RemoteConfigEvent extends t<RemoteConfig> {
    }

    @UIEvent
    RemoteConfigEvent fetchConfiguration();
}
