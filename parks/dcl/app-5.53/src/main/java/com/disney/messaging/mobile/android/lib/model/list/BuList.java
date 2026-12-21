package com.disney.messaging.mobile.android.lib.model.list;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class BuList {
    private Map<String, String> buProperties;
    private String description;
    private boolean enabled;
    private String externalId;
    private String name;
    private String type;

    public String getType() {
        return this.type;
    }

    public String getExternalId() {
        return this.externalId;
    }

    public String getName() {
        return this.name;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    public String getDescription() {
        return this.description;
    }

    public Map<String, String> getBuProperties() {
        return this.buProperties;
    }
}
