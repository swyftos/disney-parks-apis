package com.looksery.sdk.domain;

import com.snap.camerakit.internal.ej1;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class ClientInterfaceModalData {
    private final String mDescriptionId;
    private final String mHeaderId;

    public ClientInterfaceModalData(String str, String str2) {
        this.mHeaderId = str;
        this.mDescriptionId = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ClientInterfaceModalData.class == obj.getClass()) {
            ClientInterfaceModalData clientInterfaceModalData = (ClientInterfaceModalData) obj;
            String str = this.mHeaderId;
            if (str == null ? clientInterfaceModalData.mHeaderId != null : !str.equals(clientInterfaceModalData.mHeaderId)) {
                return false;
            }
            String str2 = this.mDescriptionId;
            if (str2 != null) {
                return str2.equals(clientInterfaceModalData.mDescriptionId);
            }
            if (clientInterfaceModalData.mDescriptionId == null) {
                return true;
            }
        }
        return false;
    }

    public String getDescriptionId() {
        return this.mDescriptionId;
    }

    public String getHeaderId() {
        return this.mHeaderId;
    }

    public int hashCode() {
        String str = this.mHeaderId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.mDescriptionId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ClientInterfaceModalData{mHeaderId='");
        sb.append(this.mHeaderId);
        sb.append("', mDescriptionId='");
        return ej1.a(sb, this.mDescriptionId, "'}");
    }
}
