package com.go.disney.disneycruise.onboard.model.minorpermission;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MinorPermissionContentInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/minorpermission/MinorPermissionContentInfo;", "", "privacyInterstitialScreen", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/PrivacyInterstitialScreen;", "privacyDisclosure", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/PrivacyDisclosure;", "childPermissionsScreen", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen;", "privacyDisclosureDetailsScreen", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/PrivacyDisclosureDetailsScreen;", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/minorpermission/PrivacyInterstitialScreen;Lcom/go/disney/disneycruise/onboard/model/minorpermission/PrivacyDisclosure;Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen;Lcom/go/disney/disneycruise/onboard/model/minorpermission/PrivacyDisclosureDetailsScreen;)V", "getPrivacyInterstitialScreen", "()Lcom/go/disney/disneycruise/onboard/model/minorpermission/PrivacyInterstitialScreen;", "getPrivacyDisclosure", "()Lcom/go/disney/disneycruise/onboard/model/minorpermission/PrivacyDisclosure;", "getChildPermissionsScreen", "()Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen;", "getPrivacyDisclosureDetailsScreen", "()Lcom/go/disney/disneycruise/onboard/model/minorpermission/PrivacyDisclosureDetailsScreen;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class MinorPermissionContentInfo {
    private final ChildPermissionsScreen childPermissionsScreen;
    private final PrivacyDisclosure privacyDisclosure;
    private final PrivacyDisclosureDetailsScreen privacyDisclosureDetailsScreen;
    private final PrivacyInterstitialScreen privacyInterstitialScreen;

    public static /* synthetic */ MinorPermissionContentInfo copy$default(MinorPermissionContentInfo minorPermissionContentInfo, PrivacyInterstitialScreen privacyInterstitialScreen, PrivacyDisclosure privacyDisclosure, ChildPermissionsScreen childPermissionsScreen, PrivacyDisclosureDetailsScreen privacyDisclosureDetailsScreen, int i, Object obj) {
        if ((i & 1) != 0) {
            privacyInterstitialScreen = minorPermissionContentInfo.privacyInterstitialScreen;
        }
        if ((i & 2) != 0) {
            privacyDisclosure = minorPermissionContentInfo.privacyDisclosure;
        }
        if ((i & 4) != 0) {
            childPermissionsScreen = minorPermissionContentInfo.childPermissionsScreen;
        }
        if ((i & 8) != 0) {
            privacyDisclosureDetailsScreen = minorPermissionContentInfo.privacyDisclosureDetailsScreen;
        }
        return minorPermissionContentInfo.copy(privacyInterstitialScreen, privacyDisclosure, childPermissionsScreen, privacyDisclosureDetailsScreen);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PrivacyInterstitialScreen getPrivacyInterstitialScreen() {
        return this.privacyInterstitialScreen;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PrivacyDisclosure getPrivacyDisclosure() {
        return this.privacyDisclosure;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ChildPermissionsScreen getChildPermissionsScreen() {
        return this.childPermissionsScreen;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PrivacyDisclosureDetailsScreen getPrivacyDisclosureDetailsScreen() {
        return this.privacyDisclosureDetailsScreen;
    }

    public final MinorPermissionContentInfo copy(PrivacyInterstitialScreen privacyInterstitialScreen, PrivacyDisclosure privacyDisclosure, ChildPermissionsScreen childPermissionsScreen, PrivacyDisclosureDetailsScreen privacyDisclosureDetailsScreen) {
        Intrinsics.checkNotNullParameter(privacyInterstitialScreen, "privacyInterstitialScreen");
        Intrinsics.checkNotNullParameter(privacyDisclosure, "privacyDisclosure");
        Intrinsics.checkNotNullParameter(childPermissionsScreen, "childPermissionsScreen");
        Intrinsics.checkNotNullParameter(privacyDisclosureDetailsScreen, "privacyDisclosureDetailsScreen");
        return new MinorPermissionContentInfo(privacyInterstitialScreen, privacyDisclosure, childPermissionsScreen, privacyDisclosureDetailsScreen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MinorPermissionContentInfo)) {
            return false;
        }
        MinorPermissionContentInfo minorPermissionContentInfo = (MinorPermissionContentInfo) other;
        return Intrinsics.areEqual(this.privacyInterstitialScreen, minorPermissionContentInfo.privacyInterstitialScreen) && Intrinsics.areEqual(this.privacyDisclosure, minorPermissionContentInfo.privacyDisclosure) && Intrinsics.areEqual(this.childPermissionsScreen, minorPermissionContentInfo.childPermissionsScreen) && Intrinsics.areEqual(this.privacyDisclosureDetailsScreen, minorPermissionContentInfo.privacyDisclosureDetailsScreen);
    }

    public int hashCode() {
        return (((((this.privacyInterstitialScreen.hashCode() * 31) + this.privacyDisclosure.hashCode()) * 31) + this.childPermissionsScreen.hashCode()) * 31) + this.privacyDisclosureDetailsScreen.hashCode();
    }

    public String toString() {
        return "MinorPermissionContentInfo(privacyInterstitialScreen=" + this.privacyInterstitialScreen + ", privacyDisclosure=" + this.privacyDisclosure + ", childPermissionsScreen=" + this.childPermissionsScreen + ", privacyDisclosureDetailsScreen=" + this.privacyDisclosureDetailsScreen + ")";
    }

    public MinorPermissionContentInfo(PrivacyInterstitialScreen privacyInterstitialScreen, PrivacyDisclosure privacyDisclosure, ChildPermissionsScreen childPermissionsScreen, PrivacyDisclosureDetailsScreen privacyDisclosureDetailsScreen) {
        Intrinsics.checkNotNullParameter(privacyInterstitialScreen, "privacyInterstitialScreen");
        Intrinsics.checkNotNullParameter(privacyDisclosure, "privacyDisclosure");
        Intrinsics.checkNotNullParameter(childPermissionsScreen, "childPermissionsScreen");
        Intrinsics.checkNotNullParameter(privacyDisclosureDetailsScreen, "privacyDisclosureDetailsScreen");
        this.privacyInterstitialScreen = privacyInterstitialScreen;
        this.privacyDisclosure = privacyDisclosure;
        this.childPermissionsScreen = childPermissionsScreen;
        this.privacyDisclosureDetailsScreen = privacyDisclosureDetailsScreen;
    }

    public final PrivacyInterstitialScreen getPrivacyInterstitialScreen() {
        return this.privacyInterstitialScreen;
    }

    public final PrivacyDisclosure getPrivacyDisclosure() {
        return this.privacyDisclosure;
    }

    public final ChildPermissionsScreen getChildPermissionsScreen() {
        return this.childPermissionsScreen;
    }

    public final PrivacyDisclosureDetailsScreen getPrivacyDisclosureDetailsScreen() {
        return this.privacyDisclosureDetailsScreen;
    }
}
