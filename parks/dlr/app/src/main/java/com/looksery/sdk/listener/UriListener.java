package com.looksery.sdk.listener;

import com.looksery.sdk.domain.UriRequest;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface UriListener {
    void cancelRequest(String str);

    void requestUriData(UriRequest uriRequest);
}
