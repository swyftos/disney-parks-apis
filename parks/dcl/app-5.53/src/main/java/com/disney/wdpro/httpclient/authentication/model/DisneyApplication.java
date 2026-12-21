package com.disney.wdpro.httpclient.authentication.model;

import com.google.common.base.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class DisneyApplication {
    private final String clientId;
    private final String id;
    private final boolean informationRequired;

    public DisneyApplication(String str, String str2, boolean z) {
        this.id = str;
        this.clientId = str2;
        this.informationRequired = z;
    }

    public String getId() {
        return this.id;
    }

    public String getClientId() {
        return this.clientId;
    }

    public boolean isInformationRequired() {
        return this.informationRequired;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equal(this.id, ((DisneyApplication) obj).id);
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.id});
    }
}
