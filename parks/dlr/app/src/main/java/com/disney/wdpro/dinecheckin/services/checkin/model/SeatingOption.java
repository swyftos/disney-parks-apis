package com.disney.wdpro.dinecheckin.services.checkin.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/SeatingOption;", "Ljava/io/Serializable;", "seatingOptionText", "", "seatingOptionValue", "seatingOptionSingularText", "seatingOptionPluralText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSeatingOptionText", "()Ljava/lang/String;", "getSeatingOptionValue", "getSeatingOptionSingularText", "getSeatingOptionPluralText", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SeatingOption implements Serializable {
    public static final int $stable = 0;

    @NotNull
    private final String seatingOptionPluralText;

    @NotNull
    private final String seatingOptionSingularText;

    @NotNull
    private final String seatingOptionText;

    @NotNull
    private final String seatingOptionValue;

    public SeatingOption(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "seatingOptionText");
        Intrinsics.checkNotNullParameter(str2, "seatingOptionValue");
        Intrinsics.checkNotNullParameter(str3, "seatingOptionSingularText");
        Intrinsics.checkNotNullParameter(str4, "seatingOptionPluralText");
        this.seatingOptionText = str;
        this.seatingOptionValue = str2;
        this.seatingOptionSingularText = str3;
        this.seatingOptionPluralText = str4;
    }

    @NotNull
    public final String getSeatingOptionPluralText() {
        return this.seatingOptionPluralText;
    }

    @NotNull
    public final String getSeatingOptionSingularText() {
        return this.seatingOptionSingularText;
    }

    @NotNull
    public final String getSeatingOptionText() {
        return this.seatingOptionText;
    }

    @NotNull
    public final String getSeatingOptionValue() {
        return this.seatingOptionValue;
    }
}
