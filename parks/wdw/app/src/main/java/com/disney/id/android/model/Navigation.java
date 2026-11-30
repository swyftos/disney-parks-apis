package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ2\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0004\u0010\tR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0005\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/model/Navigation;", C4Constants.LogDomain.DEFAULT, "canGoBack", C4Constants.LogDomain.DEFAULT, "isFinalState", "isPageStackExempt", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getCanGoBack", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/id/android/model/Navigation;", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class Navigation {
    public static final int $stable = 0;

    @SerializedName("canGoBack")
    @Nullable
    private final Boolean canGoBack;

    @SerializedName("isFinalState")
    @Nullable
    private final Boolean isFinalState;

    @SerializedName("isPageStackExempt")
    @Nullable
    private final Boolean isPageStackExempt;

    public Navigation() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ Navigation copy$default(Navigation navigation, Boolean bool, Boolean bool2, Boolean bool3, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = navigation.canGoBack;
        }
        if ((i & 2) != 0) {
            bool2 = navigation.isFinalState;
        }
        if ((i & 4) != 0) {
            bool3 = navigation.isPageStackExempt;
        }
        return navigation.copy(bool, bool2, bool3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getCanGoBack() {
        return this.canGoBack;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsFinalState() {
        return this.isFinalState;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsPageStackExempt() {
        return this.isPageStackExempt;
    }

    @NotNull
    public final Navigation copy(@Nullable Boolean canGoBack, @Nullable Boolean isFinalState, @Nullable Boolean isPageStackExempt) {
        return new Navigation(canGoBack, isFinalState, isPageStackExempt);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Navigation)) {
            return false;
        }
        Navigation navigation = (Navigation) other;
        return Intrinsics.areEqual(this.canGoBack, navigation.canGoBack) && Intrinsics.areEqual(this.isFinalState, navigation.isFinalState) && Intrinsics.areEqual(this.isPageStackExempt, navigation.isPageStackExempt);
    }

    @Nullable
    public final Boolean getCanGoBack() {
        return this.canGoBack;
    }

    public int hashCode() {
        Boolean bool = this.canGoBack;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.isFinalState;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isPageStackExempt;
        return iHashCode2 + (bool3 != null ? bool3.hashCode() : 0);
    }

    @Nullable
    public final Boolean isFinalState() {
        return this.isFinalState;
    }

    @Nullable
    public final Boolean isPageStackExempt() {
        return this.isPageStackExempt;
    }

    @NotNull
    public String toString() {
        return "Navigation(canGoBack=" + this.canGoBack + ", isFinalState=" + this.isFinalState + ", isPageStackExempt=" + this.isPageStackExempt + ")";
    }

    public Navigation(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3) {
        this.canGoBack = bool;
        this.isFinalState = bool2;
        this.isPageStackExempt = bool3;
    }

    public /* synthetic */ Navigation(Boolean bool, Boolean bool2, Boolean bool3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : bool2, (i & 4) != 0 ? null : bool3);
    }
}
