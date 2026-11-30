package com.disney.wdpro.dinecheckin.services.checkin.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/SpecialOccasion;", "Ljava/io/Serializable;", "specialOccasionText", "", "specialOccasionValue", "specialOccasionCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSpecialOccasionText", "()Ljava/lang/String;", "getSpecialOccasionValue", "getSpecialOccasionCode", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SpecialOccasion implements Serializable {
    public static final int $stable = 0;

    @NotNull
    private final String specialOccasionCode;

    @NotNull
    private final String specialOccasionText;

    @NotNull
    private final String specialOccasionValue;

    public SpecialOccasion(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "specialOccasionText");
        Intrinsics.checkNotNullParameter(str2, "specialOccasionValue");
        Intrinsics.checkNotNullParameter(str3, "specialOccasionCode");
        this.specialOccasionText = str;
        this.specialOccasionValue = str2;
        this.specialOccasionCode = str3;
    }

    @NotNull
    public final String getSpecialOccasionCode() {
        return this.specialOccasionCode;
    }

    @NotNull
    public final String getSpecialOccasionText() {
        return this.specialOccasionText;
    }

    @NotNull
    public final String getSpecialOccasionValue() {
        return this.specialOccasionValue;
    }
}
