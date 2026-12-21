package com.disney.wdpro.mblecore.api.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: VmmsTokenListResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fR\"\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/mblecore/api/model/VmmsTokenListResponse;", "Ljava/io/Serializable;", "", "", "bleIdList", "Ljava/util/List;", "getBleIdList", "()Ljava/util/List;", "", "expirationTTL", "J", "getExpirationTTL", "()J", "dropTTL", "getDropTTL", "Companion", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VmmsTokenListResponse implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("bleIdentifiers")
    private final List<String> bleIdList;

    @SerializedName("dropTTL")
    private final long dropTTL;

    @SerializedName("expirationTTL")
    private final long expirationTTL;

    public final List<String> getBleIdList() {
        return this.bleIdList;
    }

    public final long getExpirationTTL() {
        return this.expirationTTL;
    }

    public final long getDropTTL() {
        return this.dropTTL;
    }
}
