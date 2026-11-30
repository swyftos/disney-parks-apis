package com.assaabloy.mobilekeys.api.filelogger;

/* JADX INFO: loaded from: classes13.dex */
public interface MobileKeysLogging {
    void startLogging() throws IllegalStateException;

    Log4keysReport stopLogging() throws IllegalStateException;
}
