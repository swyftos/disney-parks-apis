package com.launchdarkly.sdk.android;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public interface ConnectionInformation {

    public enum ConnectionMode {
        STREAMING(true),
        POLLING(true),
        BACKGROUND_POLLING(true),
        BACKGROUND_DISABLED(false),
        OFFLINE(false),
        SET_OFFLINE(false),
        SHUTDOWN(false);

        private boolean connectionActive;

        ConnectionMode(boolean z) {
            this.connectionActive = z;
        }

        boolean isConnectionActive() {
            return this.connectionActive;
        }
    }

    Long a();

    Long b();

    LDFailure c();
}
