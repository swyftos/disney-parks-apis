package com.disney.wdpro.android.mdx.business;

import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.profile_ui.manager.ResponseEvent;

/* JADX INFO: loaded from: classes32.dex */
public interface j extends CacheContextModifier<j> {

    public static class a extends ResponseEvent<String> {
    }

    @UIEvent
    a j(String str);
}
