package com.looksery.sdk.listener;

import com.looksery.sdk.domain.UriRequest;

/* JADX INFO: loaded from: classes3.dex */
public interface UriListener {
    void cancelRequest(String str);

    void requestUriData(UriRequest uriRequest);
}
