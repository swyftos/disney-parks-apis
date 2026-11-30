package com.disney.wdpro.hybrid_framework.model.response;

import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;
import com.disney.wdpro.hybrid_framework.ui.analytics.EasyLoginConstants;
import com.disney.wdpro.support.util.NetworkStateUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class NetworkResponse extends HybridResponse {
    public String status;

    public enum NetworkType {
        WIFI(NetworkStateUtils.WIFI),
        FOUR_G("4G"),
        THREE_G("3G"),
        FIVE_G("5G"),
        NA(EasyLoginConstants.NA);

        private String name;

        NetworkType(String str) {
            this.name = str;
        }

        public String getName() {
            return this.name;
        }
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
