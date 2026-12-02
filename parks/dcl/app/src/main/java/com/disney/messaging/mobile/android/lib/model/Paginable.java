package com.disney.messaging.mobile.android.lib.model;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public interface Paginable<T> {
    List<T> getMessagesHeaders();

    boolean hasMore();
}
