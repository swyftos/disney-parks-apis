package com.allegion.accesssdk.actions;

import com.allegion.accesssdk.interfaces.IAlRequestCacheable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public interface IAlImmutableRequestCacheable<P> extends IAlRequestCacheable {
    String getCacheKey();

    Class<P> getResponseType();
}
