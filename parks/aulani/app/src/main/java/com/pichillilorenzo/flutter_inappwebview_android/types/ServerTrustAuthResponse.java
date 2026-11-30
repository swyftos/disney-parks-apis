package com.pichillilorenzo.flutter_inappwebview_android.types;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3be4532bace7c55c13e5318bfcf038bc87d143fe8a84a129e2905f9840de62f8 */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ServerTrustAuthResponse {
    private Integer action;

    public ServerTrustAuthResponse(Integer num) {
        this.action = num;
    }

    public static ServerTrustAuthResponse fromMap(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return new ServerTrustAuthResponse((Integer) map.get("action"));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ServerTrustAuthResponse serverTrustAuthResponse = (ServerTrustAuthResponse) obj;
            Integer num = this.action;
            if (num != null) {
                return num.equals(serverTrustAuthResponse.action);
            }
            if (serverTrustAuthResponse.action == null) {
                return true;
            }
        }
        return false;
    }

    public Integer getAction() {
        return this.action;
    }

    public int hashCode() {
        Integer num = this.action;
        if (num != null) {
            return num.hashCode();
        }
        return 0;
    }

    public void setAction(Integer num) {
        this.action = num;
    }

    public String toString() {
        return "ServerTrustAuthResponse{action=" + this.action + '}';
    }
}
