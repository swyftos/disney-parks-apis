package com.disney.wdpro.dinecheckin.services.checkin.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/PartyMix;", "Ljava/io/Serializable;", "ageType", "", CheckInServiceConstantsKt.PROPERTY_COUNT, "", "<init>", "(Ljava/lang/String;I)V", "getAgeType", "()Ljava/lang/String;", "getCount", "()I", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PartyMix implements Serializable {
    public static final int $stable = 0;

    @NotNull
    private final String ageType;
    private final int count;

    public PartyMix(@NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(str, "ageType");
        this.ageType = str;
        this.count = i;
    }

    @NotNull
    public final String getAgeType() {
        return this.ageType;
    }

    public final int getCount() {
        return this.count;
    }
}
