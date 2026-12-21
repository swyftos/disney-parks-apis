package com.go.disney.disneycruise.onboard.model.minorpermission;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.Analytics;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrivacyDisclosureDetailsScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\tHÆ\u0003JG\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/minorpermission/PrivacyDisclosureDetailsScreen;", "", "title", "", "titleAccessibility", "stateAnalytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "dismissAnalytics", "functionalAnalytics", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/Analytics;Lcom/go/disney/disneycruise/common/model/Analytics;Ljava/util/Map;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getStateAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "getDismissAnalytics", "getFunctionalAnalytics", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class PrivacyDisclosureDetailsScreen {
    private final Analytics dismissAnalytics;
    private final Map<String, Analytics> functionalAnalytics;
    private final Analytics stateAnalytics;
    private final String title;
    private final String titleAccessibility;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PrivacyDisclosureDetailsScreen copy$default(PrivacyDisclosureDetailsScreen privacyDisclosureDetailsScreen, String str, String str2, Analytics analytics, Analytics analytics2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = privacyDisclosureDetailsScreen.title;
        }
        if ((i & 2) != 0) {
            str2 = privacyDisclosureDetailsScreen.titleAccessibility;
        }
        if ((i & 4) != 0) {
            analytics = privacyDisclosureDetailsScreen.stateAnalytics;
        }
        if ((i & 8) != 0) {
            analytics2 = privacyDisclosureDetailsScreen.dismissAnalytics;
        }
        if ((i & 16) != 0) {
            map = privacyDisclosureDetailsScreen.functionalAnalytics;
        }
        Map map2 = map;
        Analytics analytics3 = analytics;
        return privacyDisclosureDetailsScreen.copy(str, str2, analytics3, analytics2, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Analytics getStateAnalytics() {
        return this.stateAnalytics;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Analytics getDismissAnalytics() {
        return this.dismissAnalytics;
    }

    public final Map<String, Analytics> component5() {
        return this.functionalAnalytics;
    }

    public final PrivacyDisclosureDetailsScreen copy(String title, String titleAccessibility, Analytics stateAnalytics, Analytics dismissAnalytics, Map<String, Analytics> functionalAnalytics) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(titleAccessibility, "titleAccessibility");
        Intrinsics.checkNotNullParameter(stateAnalytics, "stateAnalytics");
        Intrinsics.checkNotNullParameter(dismissAnalytics, "dismissAnalytics");
        Intrinsics.checkNotNullParameter(functionalAnalytics, "functionalAnalytics");
        return new PrivacyDisclosureDetailsScreen(title, titleAccessibility, stateAnalytics, dismissAnalytics, functionalAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrivacyDisclosureDetailsScreen)) {
            return false;
        }
        PrivacyDisclosureDetailsScreen privacyDisclosureDetailsScreen = (PrivacyDisclosureDetailsScreen) other;
        return Intrinsics.areEqual(this.title, privacyDisclosureDetailsScreen.title) && Intrinsics.areEqual(this.titleAccessibility, privacyDisclosureDetailsScreen.titleAccessibility) && Intrinsics.areEqual(this.stateAnalytics, privacyDisclosureDetailsScreen.stateAnalytics) && Intrinsics.areEqual(this.dismissAnalytics, privacyDisclosureDetailsScreen.dismissAnalytics) && Intrinsics.areEqual(this.functionalAnalytics, privacyDisclosureDetailsScreen.functionalAnalytics);
    }

    public int hashCode() {
        return (((((((this.title.hashCode() * 31) + this.titleAccessibility.hashCode()) * 31) + this.stateAnalytics.hashCode()) * 31) + this.dismissAnalytics.hashCode()) * 31) + this.functionalAnalytics.hashCode();
    }

    public String toString() {
        return "PrivacyDisclosureDetailsScreen(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", stateAnalytics=" + this.stateAnalytics + ", dismissAnalytics=" + this.dismissAnalytics + ", functionalAnalytics=" + this.functionalAnalytics + ")";
    }

    public PrivacyDisclosureDetailsScreen(String str, String str2, Analytics analytics, Analytics analytics2, Map<String, Analytics> map) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "titleAccessibility");
        Intrinsics.checkNotNullParameter(analytics, "stateAnalytics");
        Intrinsics.checkNotNullParameter(analytics2, "dismissAnalytics");
        Intrinsics.checkNotNullParameter(map, "functionalAnalytics");
        this.title = str;
        this.titleAccessibility = str2;
        this.stateAnalytics = analytics;
        this.dismissAnalytics = analytics2;
        this.functionalAnalytics = map;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    public final Analytics getStateAnalytics() {
        return this.stateAnalytics;
    }

    public final Analytics getDismissAnalytics() {
        return this.dismissAnalytics;
    }

    public final Map<String, Analytics> getFunctionalAnalytics() {
        return this.functionalAnalytics;
    }
}
