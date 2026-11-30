package com.disney.wdpro.dinecheckin.services.checkin.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/AccessibilityOption;", "Ljava/io/Serializable;", "accessibilityOptionText", "", "accessibilityOptionValue", "accessibilityOptionSingularText", "accessibilityOptionPluralText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessibilityOptionText", "()Ljava/lang/String;", "getAccessibilityOptionValue", "getAccessibilityOptionSingularText", "getAccessibilityOptionPluralText", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AccessibilityOption implements Serializable {
    public static final int $stable = 0;

    @NotNull
    private final String accessibilityOptionPluralText;

    @NotNull
    private final String accessibilityOptionSingularText;

    @NotNull
    private final String accessibilityOptionText;

    @NotNull
    private final String accessibilityOptionValue;

    public AccessibilityOption(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "accessibilityOptionText");
        Intrinsics.checkNotNullParameter(str2, "accessibilityOptionValue");
        Intrinsics.checkNotNullParameter(str3, "accessibilityOptionSingularText");
        Intrinsics.checkNotNullParameter(str4, "accessibilityOptionPluralText");
        this.accessibilityOptionText = str;
        this.accessibilityOptionValue = str2;
        this.accessibilityOptionSingularText = str3;
        this.accessibilityOptionPluralText = str4;
    }

    @NotNull
    public final String getAccessibilityOptionPluralText() {
        return this.accessibilityOptionPluralText;
    }

    @NotNull
    public final String getAccessibilityOptionSingularText() {
        return this.accessibilityOptionSingularText;
    }

    @NotNull
    public final String getAccessibilityOptionText() {
        return this.accessibilityOptionText;
    }

    @NotNull
    public final String getAccessibilityOptionValue() {
        return this.accessibilityOptionValue;
    }
}
