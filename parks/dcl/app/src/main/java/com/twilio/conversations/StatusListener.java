package com.twilio.conversations;

import com.twilio.util.ErrorInfo;

/* JADX INFO: loaded from: classes6.dex */
public interface StatusListener {
    default void onError(ErrorInfo errorInfo) {
    }

    void onSuccess();
}
