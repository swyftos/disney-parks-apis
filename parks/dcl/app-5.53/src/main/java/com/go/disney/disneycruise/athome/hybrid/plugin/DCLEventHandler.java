package com.go.disney.disneycruise.athome.hybrid.plugin;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public interface DCLEventHandler {
    void handleErrorFlow(String correlationId, String description, Integer errorCode, String url);

    void handleTimeout(String description, String url);

    boolean isOnBoardModule();

    default void onHybridReady() {
    }

    void safeFinish();

    void setUrl(String url);

    void showConfirmation(Object data);

    void showExternalBrowserLink(String url);

    void showProgressDialog(boolean show);
}
