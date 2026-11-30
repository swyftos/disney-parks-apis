package com.disney.wdpro.payments.models;

import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class e implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("address")
    private final f30.a addressData;

    @SerializedName(MmdpCMSDynamicDataKt.COPY_FIELD_NAME)
    private final f30.b copyData;

    @SerializedName("globals")
    private final Map<String, ?> globals;

    @SerializedName("rules")
    private final f30.e rules;

    public f30.a a() {
        return this.addressData;
    }
}
