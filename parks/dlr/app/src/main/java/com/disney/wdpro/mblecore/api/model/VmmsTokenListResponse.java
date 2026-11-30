package com.disney.wdpro.mblecore.api.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/mblecore/api/model/VmmsTokenListResponse;", "Ljava/io/Serializable;", "bleIdList", "", "", "expirationTTL", "", "dropTTL", "<init>", "(Ljava/util/List;JJ)V", "getBleIdList", "()Ljava/util/List;", "getExpirationTTL", "()J", "getDropTTL", "Companion", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VmmsTokenListResponse implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("bleIdentifiers")
    @NotNull
    private final List<String> bleIdList;

    @SerializedName("dropTTL")
    private final long dropTTL;

    @SerializedName("expirationTTL")
    private final long expirationTTL;

    public VmmsTokenListResponse(@NotNull List<String> list, long j, long j2) {
        Intrinsics.checkNotNullParameter(list, "bleIdList");
        this.bleIdList = list;
        this.expirationTTL = j;
        this.dropTTL = j2;
    }

    @NotNull
    public final List<String> getBleIdList() {
        return this.bleIdList;
    }

    public final long getDropTTL() {
        return this.dropTTL;
    }

    public final long getExpirationTTL() {
        return this.expirationTTL;
    }
}
