package com.disney.messaging.mobile.android.lib.model;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface Paginable<T> {
    List<T> getMessagesHeaders();

    boolean hasMore();
}
