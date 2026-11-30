package com.go.disney.disneycruise.athome.hybrid.plugin;

/* JADX INFO: loaded from: classes5.dex */
public interface DCLEventHandler {
    void handleErrorFlow(String correlationId, String description, Integer errorCode, String url);

    void handleTimeout(String description, String url);

    boolean isOnBoardModule();

    void safeFinish();

    void setUrl(String url);

    void showConfirmation(Object data);

    void showExternalBrowserLink(String url);

    void showProgressDialog(boolean show);
}
