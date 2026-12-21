package com.disney.messaging.mobile.android.lib.manager;

import com.disney.messaging.mobile.android.lib.model.inbox.InboxMessage;
import com.disney.messaging.mobile.android.lib.model.inbox.InboxPage;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface UmInboxManager {
    void deleteMessage(String str, Callback<Void> callback);

    void deleteMessage(String str, String str2, Callback<Void> callback);

    void deleteMessages(Iterable<String> iterable, Callback<Void> callback);

    void deleteMessages(String str, Iterable<String> iterable, Callback<Void> callback);

    void fetchInboxList(int i, Callback<InboxPage> callback);

    void fetchInboxList(String str, int i, Callback<InboxPage> callback);

    void fetchItemDetails(String str, Callback<InboxMessage> callback);

    void fetchItemDetails(String str, String str2, Callback<InboxMessage> callback);

    void markMessage(String str, String str2, boolean z, Callback<Void> callback);

    void markMessage(String str, boolean z, Callback<Void> callback);

    void markMessages(Iterable<String> iterable, boolean z, Callback<Void> callback);

    void markMessages(String str, Iterable<String> iterable, boolean z, Callback<Void> callback);
}
