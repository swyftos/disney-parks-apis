package com.disney.wdpro.opp.dine.mvvm.inventory_check.presentation.components;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/AllUnavailableCtaCopy;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "mainCta", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "accessibilityMainCta", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMainCta", "()Ljava/lang/String;", "getAccessibilityMainCta", "component1", "component2", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AllUnavailableCtaCopy {
    public static final int $stable = 0;

    @Nullable
    private final String accessibilityMainCta;

    @NotNull
    private final String mainCta;

    public AllUnavailableCtaCopy(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "mainCta");
        this.mainCta = str;
        this.accessibilityMainCta = str2;
    }

    public static /* synthetic */ AllUnavailableCtaCopy copy$default(AllUnavailableCtaCopy allUnavailableCtaCopy, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = allUnavailableCtaCopy.mainCta;
        }
        if ((i & 2) != 0) {
            str2 = allUnavailableCtaCopy.accessibilityMainCta;
        }
        return allUnavailableCtaCopy.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMainCta() {
        return this.mainCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccessibilityMainCta() {
        return this.accessibilityMainCta;
    }

    @NotNull
    public final AllUnavailableCtaCopy copy(@NotNull String mainCta, @Nullable String accessibilityMainCta) {
        Intrinsics.checkNotNullParameter(mainCta, "mainCta");
        return new AllUnavailableCtaCopy(mainCta, accessibilityMainCta);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AllUnavailableCtaCopy)) {
            return false;
        }
        AllUnavailableCtaCopy allUnavailableCtaCopy = (AllUnavailableCtaCopy) other;
        return Intrinsics.areEqual(this.mainCta, allUnavailableCtaCopy.mainCta) && Intrinsics.areEqual(this.accessibilityMainCta, allUnavailableCtaCopy.accessibilityMainCta);
    }

    @Nullable
    public final String getAccessibilityMainCta() {
        return this.accessibilityMainCta;
    }

    @NotNull
    public final String getMainCta() {
        return this.mainCta;
    }

    public int hashCode() {
        int iHashCode = this.mainCta.hashCode() * 31;
        String str = this.accessibilityMainCta;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "AllUnavailableCtaCopy(mainCta=" + this.mainCta + ", accessibilityMainCta=" + this.accessibilityMainCta + ")";
    }

    public /* synthetic */ AllUnavailableCtaCopy(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2);
    }
}
