package com.disney.wdpro.dinecheckin.services.checkin.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/AllergyOption;", "Ljava/io/Serializable;", "allergyNameText", "", "allergyValue", "allergySingularText", "allergyPluralText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAllergyNameText", "()Ljava/lang/String;", "getAllergyValue", "getAllergySingularText", "getAllergyPluralText", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AllergyOption implements Serializable {
    public static final int $stable = 0;

    @NotNull
    private final String allergyNameText;

    @NotNull
    private final String allergyPluralText;

    @NotNull
    private final String allergySingularText;

    @NotNull
    private final String allergyValue;

    public AllergyOption(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "allergyNameText");
        Intrinsics.checkNotNullParameter(str2, "allergyValue");
        Intrinsics.checkNotNullParameter(str3, "allergySingularText");
        Intrinsics.checkNotNullParameter(str4, "allergyPluralText");
        this.allergyNameText = str;
        this.allergyValue = str2;
        this.allergySingularText = str3;
        this.allergyPluralText = str4;
    }

    @NotNull
    public final String getAllergyNameText() {
        return this.allergyNameText;
    }

    @NotNull
    public final String getAllergyPluralText() {
        return this.allergyPluralText;
    }

    @NotNull
    public final String getAllergySingularText() {
        return this.allergySingularText;
    }

    @NotNull
    public final String getAllergyValue() {
        return this.allergyValue;
    }
}
