package com.disney.wdpro.opp.dine.mvvm.inventory_check.presentation.components;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/UnavailableCtaCopy;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "mainCta", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "secondaryCta", "accessibilityMainCta", "accessibilitySecondaryCta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMainCta", "()Ljava/lang/String;", "getSecondaryCta", "getAccessibilityMainCta", "getAccessibilitySecondaryCta", "component1", "component2", "component3", "component4", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UnavailableCtaCopy {
    public static final int $stable = 0;

    @Nullable
    private final String accessibilityMainCta;

    @Nullable
    private final String accessibilitySecondaryCta;

    @NotNull
    private final String mainCta;

    @NotNull
    private final String secondaryCta;

    public UnavailableCtaCopy(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, "mainCta");
        Intrinsics.checkNotNullParameter(str2, "secondaryCta");
        this.mainCta = str;
        this.secondaryCta = str2;
        this.accessibilityMainCta = str3;
        this.accessibilitySecondaryCta = str4;
    }

    public static /* synthetic */ UnavailableCtaCopy copy$default(UnavailableCtaCopy unavailableCtaCopy, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = unavailableCtaCopy.mainCta;
        }
        if ((i & 2) != 0) {
            str2 = unavailableCtaCopy.secondaryCta;
        }
        if ((i & 4) != 0) {
            str3 = unavailableCtaCopy.accessibilityMainCta;
        }
        if ((i & 8) != 0) {
            str4 = unavailableCtaCopy.accessibilitySecondaryCta;
        }
        return unavailableCtaCopy.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMainCta() {
        return this.mainCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSecondaryCta() {
        return this.secondaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccessibilityMainCta() {
        return this.accessibilityMainCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccessibilitySecondaryCta() {
        return this.accessibilitySecondaryCta;
    }

    @NotNull
    public final UnavailableCtaCopy copy(@NotNull String mainCta, @NotNull String secondaryCta, @Nullable String accessibilityMainCta, @Nullable String accessibilitySecondaryCta) {
        Intrinsics.checkNotNullParameter(mainCta, "mainCta");
        Intrinsics.checkNotNullParameter(secondaryCta, "secondaryCta");
        return new UnavailableCtaCopy(mainCta, secondaryCta, accessibilityMainCta, accessibilitySecondaryCta);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnavailableCtaCopy)) {
            return false;
        }
        UnavailableCtaCopy unavailableCtaCopy = (UnavailableCtaCopy) other;
        return Intrinsics.areEqual(this.mainCta, unavailableCtaCopy.mainCta) && Intrinsics.areEqual(this.secondaryCta, unavailableCtaCopy.secondaryCta) && Intrinsics.areEqual(this.accessibilityMainCta, unavailableCtaCopy.accessibilityMainCta) && Intrinsics.areEqual(this.accessibilitySecondaryCta, unavailableCtaCopy.accessibilitySecondaryCta);
    }

    @Nullable
    public final String getAccessibilityMainCta() {
        return this.accessibilityMainCta;
    }

    @Nullable
    public final String getAccessibilitySecondaryCta() {
        return this.accessibilitySecondaryCta;
    }

    @NotNull
    public final String getMainCta() {
        return this.mainCta;
    }

    @NotNull
    public final String getSecondaryCta() {
        return this.secondaryCta;
    }

    public int hashCode() {
        int iHashCode = ((this.mainCta.hashCode() * 31) + this.secondaryCta.hashCode()) * 31;
        String str = this.accessibilityMainCta;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.accessibilitySecondaryCta;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UnavailableCtaCopy(mainCta=" + this.mainCta + ", secondaryCta=" + this.secondaryCta + ", accessibilityMainCta=" + this.accessibilityMainCta + ", accessibilitySecondaryCta=" + this.accessibilitySecondaryCta + ")";
    }
}
