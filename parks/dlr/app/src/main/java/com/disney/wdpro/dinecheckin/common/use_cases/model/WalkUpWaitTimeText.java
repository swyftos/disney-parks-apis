package com.disney.wdpro.dinecheckin.common.use_cases.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\n\u001a\u00020\u0003H\u0016J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/use_cases/model/WalkUpWaitTimeText;", "", "valueText", "", "unitText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getValueText", "()Ljava/lang/String;", "getUnitText", "toString", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalkUpWaitTimeText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalkUpWaitTimeText.kt\ncom/disney/wdpro/dinecheckin/common/use_cases/model/WalkUpWaitTimeText\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,27:1\n1#2:28\n*E\n"})
public final /* data */ class WalkUpWaitTimeText {
    public static final int $stable = 0;

    @Nullable
    private final String unitText;

    @NotNull
    private final String valueText;

    public WalkUpWaitTimeText(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "valueText");
        this.valueText = str;
        this.unitText = str2;
    }

    public static /* synthetic */ WalkUpWaitTimeText copy$default(WalkUpWaitTimeText walkUpWaitTimeText, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = walkUpWaitTimeText.valueText;
        }
        if ((i & 2) != 0) {
            str2 = walkUpWaitTimeText.unitText;
        }
        return walkUpWaitTimeText.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getValueText() {
        return this.valueText;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUnitText() {
        return this.unitText;
    }

    @NotNull
    public final WalkUpWaitTimeText copy(@NotNull String valueText, @Nullable String unitText) {
        Intrinsics.checkNotNullParameter(valueText, "valueText");
        return new WalkUpWaitTimeText(valueText, unitText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WalkUpWaitTimeText)) {
            return false;
        }
        WalkUpWaitTimeText walkUpWaitTimeText = (WalkUpWaitTimeText) other;
        return Intrinsics.areEqual(this.valueText, walkUpWaitTimeText.valueText) && Intrinsics.areEqual(this.unitText, walkUpWaitTimeText.unitText);
    }

    @Nullable
    public final String getUnitText() {
        return this.unitText;
    }

    @NotNull
    public final String getValueText() {
        return this.valueText;
    }

    public int hashCode() {
        int iHashCode = this.valueText.hashCode() * 31;
        String str = this.unitText;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    @NotNull
    public String toString() {
        String str;
        String str2 = this.valueText;
        String str3 = this.unitText;
        if (str3 != null) {
            str = " " + str3;
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        return str2 + str;
    }

    public /* synthetic */ WalkUpWaitTimeText(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2);
    }
}
