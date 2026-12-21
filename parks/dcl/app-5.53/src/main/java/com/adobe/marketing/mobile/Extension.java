package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.Log;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public abstract class Extension {
    private final ExtensionApi extensionApi;

    protected String getFriendlyName() {
        return null;
    }

    protected Map<String, String> getMetadata() {
        return null;
    }

    protected abstract String getName();

    protected String getVersion() {
        return null;
    }

    public boolean readyForEvent(Event event) {
        return true;
    }

    protected Extension(ExtensionApi extensionApi) {
        this.extensionApi = extensionApi;
    }

    protected void onRegistered() {
        Log.trace(CoreConstants.LOG_TAG, getLogTag(), "Extension registered successfully.", new Object[0]);
    }

    protected void onUnregistered() {
        Log.trace(CoreConstants.LOG_TAG, getLogTag(), "Extension unregistered successfully.", new Object[0]);
    }

    public final ExtensionApi getApi() {
        return this.extensionApi;
    }

    private String getLogTag() {
        return "Extension[" + getName() + "(" + getVersion() + ")]";
    }
}
