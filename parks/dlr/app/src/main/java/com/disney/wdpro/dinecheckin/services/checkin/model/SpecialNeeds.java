package com.disney.wdpro.dinecheckin.services.checkin.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/SpecialNeeds;", "Ljava/io/Serializable;", "specialNeedCode", "", "specialNeedDescription", "specialNeedId", "specialNeedType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSpecialNeedCode", "()Ljava/lang/String;", "getSpecialNeedDescription", "getSpecialNeedId", "getSpecialNeedType", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SpecialNeeds implements Serializable {
    public static final int $stable = 0;

    @NotNull
    private final String specialNeedCode;

    @NotNull
    private final String specialNeedDescription;

    @NotNull
    private final String specialNeedId;

    @NotNull
    private final String specialNeedType;

    public SpecialNeeds(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "specialNeedCode");
        Intrinsics.checkNotNullParameter(str2, "specialNeedDescription");
        Intrinsics.checkNotNullParameter(str3, "specialNeedId");
        Intrinsics.checkNotNullParameter(str4, "specialNeedType");
        this.specialNeedCode = str;
        this.specialNeedDescription = str2;
        this.specialNeedId = str3;
        this.specialNeedType = str4;
    }

    @NotNull
    public final String getSpecialNeedCode() {
        return this.specialNeedCode;
    }

    @NotNull
    public final String getSpecialNeedDescription() {
        return this.specialNeedDescription;
    }

    @NotNull
    public final String getSpecialNeedId() {
        return this.specialNeedId;
    }

    @NotNull
    public final String getSpecialNeedType() {
        return this.specialNeedType;
    }
}
