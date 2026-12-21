package com.go.disney.disneycruise.onboard.model.minorpermission;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.AlertMessageModel;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.model.ContentModel;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChildPermissionsScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u000234Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\u0015\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\u000eHÆ\u0003J\t\u0010*\u001a\u00020\u0010HÆ\u0003J\t\u0010+\u001a\u00020\u0010HÆ\u0003Ju\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0010HÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0011\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!¨\u00065"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen;", "", "title", "", "titleAccessibility", "apps", "", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Apps;", "footer", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Footer;", "stateAnalytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "dismissAnalytics", "functionalAnalytics", "", "skipAlertMessage", "Lcom/go/disney/disneycruise/common/model/AlertMessageModel;", "leaveAlertMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Footer;Lcom/go/disney/disneycruise/common/model/Analytics;Lcom/go/disney/disneycruise/common/model/Analytics;Ljava/util/Map;Lcom/go/disney/disneycruise/common/model/AlertMessageModel;Lcom/go/disney/disneycruise/common/model/AlertMessageModel;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getApps", "()Ljava/util/List;", "getFooter", "()Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Footer;", "getStateAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "getDismissAnalytics", "getFunctionalAnalytics", "()Ljava/util/Map;", "getSkipAlertMessage", "()Lcom/go/disney/disneycruise/common/model/AlertMessageModel;", "getLeaveAlertMessage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "Apps", "Footer", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class ChildPermissionsScreen {
    private final List<Apps> apps;
    private final Analytics dismissAnalytics;
    private final Footer footer;
    private final Map<String, Analytics> functionalAnalytics;
    private final AlertMessageModel leaveAlertMessage;
    private final AlertMessageModel skipAlertMessage;
    private final Analytics stateAnalytics;
    private final String title;
    private final String titleAccessibility;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChildPermissionsScreen copy$default(ChildPermissionsScreen childPermissionsScreen, String str, String str2, List list, Footer footer, Analytics analytics, Analytics analytics2, Map map, AlertMessageModel alertMessageModel, AlertMessageModel alertMessageModel2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = childPermissionsScreen.title;
        }
        if ((i & 2) != 0) {
            str2 = childPermissionsScreen.titleAccessibility;
        }
        if ((i & 4) != 0) {
            list = childPermissionsScreen.apps;
        }
        if ((i & 8) != 0) {
            footer = childPermissionsScreen.footer;
        }
        if ((i & 16) != 0) {
            analytics = childPermissionsScreen.stateAnalytics;
        }
        if ((i & 32) != 0) {
            analytics2 = childPermissionsScreen.dismissAnalytics;
        }
        if ((i & 64) != 0) {
            map = childPermissionsScreen.functionalAnalytics;
        }
        if ((i & 128) != 0) {
            alertMessageModel = childPermissionsScreen.skipAlertMessage;
        }
        if ((i & 256) != 0) {
            alertMessageModel2 = childPermissionsScreen.leaveAlertMessage;
        }
        AlertMessageModel alertMessageModel3 = alertMessageModel;
        AlertMessageModel alertMessageModel4 = alertMessageModel2;
        Analytics analytics3 = analytics2;
        Map map2 = map;
        Analytics analytics4 = analytics;
        List list2 = list;
        return childPermissionsScreen.copy(str, str2, list2, footer, analytics4, analytics3, map2, alertMessageModel3, alertMessageModel4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    public final List<Apps> component3() {
        return this.apps;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Footer getFooter() {
        return this.footer;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Analytics getStateAnalytics() {
        return this.stateAnalytics;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Analytics getDismissAnalytics() {
        return this.dismissAnalytics;
    }

    public final Map<String, Analytics> component7() {
        return this.functionalAnalytics;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final AlertMessageModel getSkipAlertMessage() {
        return this.skipAlertMessage;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final AlertMessageModel getLeaveAlertMessage() {
        return this.leaveAlertMessage;
    }

    public final ChildPermissionsScreen copy(String title, String titleAccessibility, List<Apps> apps, Footer footer, Analytics stateAnalytics, Analytics dismissAnalytics, Map<String, Analytics> functionalAnalytics, AlertMessageModel skipAlertMessage, AlertMessageModel leaveAlertMessage) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(titleAccessibility, "titleAccessibility");
        Intrinsics.checkNotNullParameter(apps, "apps");
        Intrinsics.checkNotNullParameter(footer, "footer");
        Intrinsics.checkNotNullParameter(stateAnalytics, "stateAnalytics");
        Intrinsics.checkNotNullParameter(dismissAnalytics, "dismissAnalytics");
        Intrinsics.checkNotNullParameter(functionalAnalytics, "functionalAnalytics");
        Intrinsics.checkNotNullParameter(skipAlertMessage, "skipAlertMessage");
        Intrinsics.checkNotNullParameter(leaveAlertMessage, "leaveAlertMessage");
        return new ChildPermissionsScreen(title, titleAccessibility, apps, footer, stateAnalytics, dismissAnalytics, functionalAnalytics, skipAlertMessage, leaveAlertMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChildPermissionsScreen)) {
            return false;
        }
        ChildPermissionsScreen childPermissionsScreen = (ChildPermissionsScreen) other;
        return Intrinsics.areEqual(this.title, childPermissionsScreen.title) && Intrinsics.areEqual(this.titleAccessibility, childPermissionsScreen.titleAccessibility) && Intrinsics.areEqual(this.apps, childPermissionsScreen.apps) && Intrinsics.areEqual(this.footer, childPermissionsScreen.footer) && Intrinsics.areEqual(this.stateAnalytics, childPermissionsScreen.stateAnalytics) && Intrinsics.areEqual(this.dismissAnalytics, childPermissionsScreen.dismissAnalytics) && Intrinsics.areEqual(this.functionalAnalytics, childPermissionsScreen.functionalAnalytics) && Intrinsics.areEqual(this.skipAlertMessage, childPermissionsScreen.skipAlertMessage) && Intrinsics.areEqual(this.leaveAlertMessage, childPermissionsScreen.leaveAlertMessage);
    }

    public int hashCode() {
        return (((((((((((((((this.title.hashCode() * 31) + this.titleAccessibility.hashCode()) * 31) + this.apps.hashCode()) * 31) + this.footer.hashCode()) * 31) + this.stateAnalytics.hashCode()) * 31) + this.dismissAnalytics.hashCode()) * 31) + this.functionalAnalytics.hashCode()) * 31) + this.skipAlertMessage.hashCode()) * 31) + this.leaveAlertMessage.hashCode();
    }

    public String toString() {
        return "ChildPermissionsScreen(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", apps=" + this.apps + ", footer=" + this.footer + ", stateAnalytics=" + this.stateAnalytics + ", dismissAnalytics=" + this.dismissAnalytics + ", functionalAnalytics=" + this.functionalAnalytics + ", skipAlertMessage=" + this.skipAlertMessage + ", leaveAlertMessage=" + this.leaveAlertMessage + ")";
    }

    public ChildPermissionsScreen(String str, String str2, List<Apps> list, Footer footer, Analytics analytics, Analytics analytics2, Map<String, Analytics> map, AlertMessageModel alertMessageModel, AlertMessageModel alertMessageModel2) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "titleAccessibility");
        Intrinsics.checkNotNullParameter(list, "apps");
        Intrinsics.checkNotNullParameter(footer, "footer");
        Intrinsics.checkNotNullParameter(analytics, "stateAnalytics");
        Intrinsics.checkNotNullParameter(analytics2, "dismissAnalytics");
        Intrinsics.checkNotNullParameter(map, "functionalAnalytics");
        Intrinsics.checkNotNullParameter(alertMessageModel, "skipAlertMessage");
        Intrinsics.checkNotNullParameter(alertMessageModel2, "leaveAlertMessage");
        this.title = str;
        this.titleAccessibility = str2;
        this.apps = list;
        this.footer = footer;
        this.stateAnalytics = analytics;
        this.dismissAnalytics = analytics2;
        this.functionalAnalytics = map;
        this.skipAlertMessage = alertMessageModel;
        this.leaveAlertMessage = alertMessageModel2;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    public final List<Apps> getApps() {
        return this.apps;
    }

    public final Footer getFooter() {
        return this.footer;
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

    public final AlertMessageModel getSkipAlertMessage() {
        return this.skipAlertMessage;
    }

    public final AlertMessageModel getLeaveAlertMessage() {
        return this.leaveAlertMessage;
    }

    /* JADX INFO: compiled from: ChildPermissionsScreen.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÆ\u0003JA\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Apps;", "", "appName", "", "guests", "", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Apps$Guests;", "content", "Lcom/go/disney/disneycruise/common/model/ContentModel;", "contentAccessibility", "privacyDisclosureLink", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/go/disney/disneycruise/common/model/ContentModel;Lcom/go/disney/disneycruise/common/model/ContentModel;Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;)V", "getAppName", "()Ljava/lang/String;", "getGuests", "()Ljava/util/List;", "getContent", "()Lcom/go/disney/disneycruise/common/model/ContentModel;", "getContentAccessibility", "getPrivacyDisclosureLink", "()Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Guests", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class Apps {
        private final String appName;
        private final ContentModel content;
        private final ContentModel contentAccessibility;
        private final List<Guests> guests;
        private final AssemblyButtonModel privacyDisclosureLink;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Apps copy$default(Apps apps, String str, List list, ContentModel contentModel, ContentModel contentModel2, AssemblyButtonModel assemblyButtonModel, int i, Object obj) {
            if ((i & 1) != 0) {
                str = apps.appName;
            }
            if ((i & 2) != 0) {
                list = apps.guests;
            }
            if ((i & 4) != 0) {
                contentModel = apps.content;
            }
            if ((i & 8) != 0) {
                contentModel2 = apps.contentAccessibility;
            }
            if ((i & 16) != 0) {
                assemblyButtonModel = apps.privacyDisclosureLink;
            }
            AssemblyButtonModel assemblyButtonModel2 = assemblyButtonModel;
            ContentModel contentModel3 = contentModel;
            return apps.copy(str, list, contentModel3, contentModel2, assemblyButtonModel2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAppName() {
            return this.appName;
        }

        public final List<Guests> component2() {
            return this.guests;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ContentModel getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final ContentModel getContentAccessibility() {
            return this.contentAccessibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AssemblyButtonModel getPrivacyDisclosureLink() {
            return this.privacyDisclosureLink;
        }

        public final Apps copy(String appName, List<Guests> guests, ContentModel content, ContentModel contentAccessibility, AssemblyButtonModel privacyDisclosureLink) {
            Intrinsics.checkNotNullParameter(appName, "appName");
            Intrinsics.checkNotNullParameter(guests, "guests");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(contentAccessibility, "contentAccessibility");
            Intrinsics.checkNotNullParameter(privacyDisclosureLink, "privacyDisclosureLink");
            return new Apps(appName, guests, content, contentAccessibility, privacyDisclosureLink);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Apps)) {
                return false;
            }
            Apps apps = (Apps) other;
            return Intrinsics.areEqual(this.appName, apps.appName) && Intrinsics.areEqual(this.guests, apps.guests) && Intrinsics.areEqual(this.content, apps.content) && Intrinsics.areEqual(this.contentAccessibility, apps.contentAccessibility) && Intrinsics.areEqual(this.privacyDisclosureLink, apps.privacyDisclosureLink);
        }

        public int hashCode() {
            return (((((((this.appName.hashCode() * 31) + this.guests.hashCode()) * 31) + this.content.hashCode()) * 31) + this.contentAccessibility.hashCode()) * 31) + this.privacyDisclosureLink.hashCode();
        }

        public String toString() {
            return "Apps(appName=" + this.appName + ", guests=" + this.guests + ", content=" + this.content + ", contentAccessibility=" + this.contentAccessibility + ", privacyDisclosureLink=" + this.privacyDisclosureLink + ")";
        }

        public Apps(String str, List<Guests> list, ContentModel contentModel, ContentModel contentModel2, AssemblyButtonModel assemblyButtonModel) {
            Intrinsics.checkNotNullParameter(str, "appName");
            Intrinsics.checkNotNullParameter(list, "guests");
            Intrinsics.checkNotNullParameter(contentModel, "content");
            Intrinsics.checkNotNullParameter(contentModel2, "contentAccessibility");
            Intrinsics.checkNotNullParameter(assemblyButtonModel, "privacyDisclosureLink");
            this.appName = str;
            this.guests = list;
            this.content = contentModel;
            this.contentAccessibility = contentModel2;
            this.privacyDisclosureLink = assemblyButtonModel;
        }

        public final String getAppName() {
            return this.appName;
        }

        public final List<Guests> getGuests() {
            return this.guests;
        }

        public final ContentModel getContent() {
            return this.content;
        }

        public final ContentModel getContentAccessibility() {
            return this.contentAccessibility;
        }

        public final AssemblyButtonModel getPrivacyDisclosureLink() {
            return this.privacyDisclosureLink;
        }

        /* JADX INFO: compiled from: ChildPermissionsScreen.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Apps$Guests;", "", "guest", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Apps$Guests$Guest;", "capabilities", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Apps$Guests$Capabilities;", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Apps$Guests$Guest;Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Apps$Guests$Capabilities;)V", "getGuest", "()Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Apps$Guests$Guest;", "getCapabilities", "()Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Apps$Guests$Capabilities;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Guest", "Capabilities", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class Guests {
            private final Capabilities capabilities;
            private final Guest guest;

            public static /* synthetic */ Guests copy$default(Guests guests, Guest guest, Capabilities capabilities, int i, Object obj) {
                if ((i & 1) != 0) {
                    guest = guests.guest;
                }
                if ((i & 2) != 0) {
                    capabilities = guests.capabilities;
                }
                return guests.copy(guest, capabilities);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Guest getGuest() {
                return this.guest;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Capabilities getCapabilities() {
                return this.capabilities;
            }

            public final Guests copy(Guest guest, Capabilities capabilities) {
                Intrinsics.checkNotNullParameter(guest, "guest");
                Intrinsics.checkNotNullParameter(capabilities, "capabilities");
                return new Guests(guest, capabilities);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Guests)) {
                    return false;
                }
                Guests guests = (Guests) other;
                return Intrinsics.areEqual(this.guest, guests.guest) && Intrinsics.areEqual(this.capabilities, guests.capabilities);
            }

            public int hashCode() {
                return (this.guest.hashCode() * 31) + this.capabilities.hashCode();
            }

            public String toString() {
                return "Guests(guest=" + this.guest + ", capabilities=" + this.capabilities + ")";
            }

            public Guests(Guest guest, Capabilities capabilities) {
                Intrinsics.checkNotNullParameter(guest, "guest");
                Intrinsics.checkNotNullParameter(capabilities, "capabilities");
                this.guest = guest;
                this.capabilities = capabilities;
            }

            public final Guest getGuest() {
                return this.guest;
            }

            public final Capabilities getCapabilities() {
                return this.capabilities;
            }

            /* JADX INFO: compiled from: ChildPermissionsScreen.kt */
            @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Apps$Guests$Guest;", "", "personId", "", "firstName", "", "lastName", "age", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPersonId", "()I", "getFirstName", "()Ljava/lang/String;", "getLastName", "getAge", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            public static final /* data */ class Guest {
                private final String age;
                private final String firstName;
                private final String lastName;
                private final int personId;

                public static /* synthetic */ Guest copy$default(Guest guest, int i, String str, String str2, String str3, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        i = guest.personId;
                    }
                    if ((i2 & 2) != 0) {
                        str = guest.firstName;
                    }
                    if ((i2 & 4) != 0) {
                        str2 = guest.lastName;
                    }
                    if ((i2 & 8) != 0) {
                        str3 = guest.age;
                    }
                    return guest.copy(i, str, str2, str3);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final int getPersonId() {
                    return this.personId;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getFirstName() {
                    return this.firstName;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getLastName() {
                    return this.lastName;
                }

                /* JADX INFO: renamed from: component4, reason: from getter */
                public final String getAge() {
                    return this.age;
                }

                public final Guest copy(int personId, String firstName, String lastName, String age) {
                    Intrinsics.checkNotNullParameter(firstName, "firstName");
                    Intrinsics.checkNotNullParameter(lastName, "lastName");
                    return new Guest(personId, firstName, lastName, age);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Guest)) {
                        return false;
                    }
                    Guest guest = (Guest) other;
                    return this.personId == guest.personId && Intrinsics.areEqual(this.firstName, guest.firstName) && Intrinsics.areEqual(this.lastName, guest.lastName) && Intrinsics.areEqual(this.age, guest.age);
                }

                public int hashCode() {
                    int iHashCode = ((((Integer.hashCode(this.personId) * 31) + this.firstName.hashCode()) * 31) + this.lastName.hashCode()) * 31;
                    String str = this.age;
                    return iHashCode + (str == null ? 0 : str.hashCode());
                }

                public String toString() {
                    return "Guest(personId=" + this.personId + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", age=" + this.age + ")";
                }

                public Guest(int i, String str, String str2, String str3) {
                    Intrinsics.checkNotNullParameter(str, "firstName");
                    Intrinsics.checkNotNullParameter(str2, "lastName");
                    this.personId = i;
                    this.firstName = str;
                    this.lastName = str2;
                    this.age = str3;
                }

                public /* synthetic */ Guest(int i, String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                    this(i, str, str2, (i2 & 8) != 0 ? null : str3);
                }

                public final int getPersonId() {
                    return this.personId;
                }

                public final String getFirstName() {
                    return this.firstName;
                }

                public final String getLastName() {
                    return this.lastName;
                }

                public final String getAge() {
                    return this.age;
                }
            }

            /* JADX INFO: compiled from: ChildPermissionsScreen.kt */
            @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Apps$Guests$Capabilities;", "", "canAccessApp", "", "<init>", "(Z)V", "getCanAccessApp", "()Z", "setCanAccessApp", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            public static final /* data */ class Capabilities {
                private boolean canAccessApp;

                public static /* synthetic */ Capabilities copy$default(Capabilities capabilities, boolean z, int i, Object obj) {
                    if ((i & 1) != 0) {
                        z = capabilities.canAccessApp;
                    }
                    return capabilities.copy(z);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final boolean getCanAccessApp() {
                    return this.canAccessApp;
                }

                public final Capabilities copy(boolean canAccessApp) {
                    return new Capabilities(canAccessApp);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Capabilities) && this.canAccessApp == ((Capabilities) other).canAccessApp;
                }

                public int hashCode() {
                    return Boolean.hashCode(this.canAccessApp);
                }

                public String toString() {
                    return "Capabilities(canAccessApp=" + this.canAccessApp + ")";
                }

                public Capabilities(boolean z) {
                    this.canAccessApp = z;
                }

                public final boolean getCanAccessApp() {
                    return this.canAccessApp;
                }

                public final void setCanAccessApp(boolean z) {
                    this.canAccessApp = z;
                }
            }
        }
    }

    /* JADX INFO: compiled from: ChildPermissionsScreen.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Footer;", "", "notes", "", "notesAccessibility", "ctas", "", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getNotes", "()Ljava/lang/String;", "getNotesAccessibility", "getCtas", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class Footer {
        private final Map<String, AssemblyButtonModel> ctas;
        private final String notes;
        private final String notesAccessibility;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Footer copy$default(Footer footer, String str, String str2, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = footer.notes;
            }
            if ((i & 2) != 0) {
                str2 = footer.notesAccessibility;
            }
            if ((i & 4) != 0) {
                map = footer.ctas;
            }
            return footer.copy(str, str2, map);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNotes() {
            return this.notes;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getNotesAccessibility() {
            return this.notesAccessibility;
        }

        public final Map<String, AssemblyButtonModel> component3() {
            return this.ctas;
        }

        public final Footer copy(String notes, String notesAccessibility, Map<String, AssemblyButtonModel> ctas) {
            Intrinsics.checkNotNullParameter(notes, "notes");
            Intrinsics.checkNotNullParameter(notesAccessibility, "notesAccessibility");
            Intrinsics.checkNotNullParameter(ctas, "ctas");
            return new Footer(notes, notesAccessibility, ctas);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Footer)) {
                return false;
            }
            Footer footer = (Footer) other;
            return Intrinsics.areEqual(this.notes, footer.notes) && Intrinsics.areEqual(this.notesAccessibility, footer.notesAccessibility) && Intrinsics.areEqual(this.ctas, footer.ctas);
        }

        public int hashCode() {
            return (((this.notes.hashCode() * 31) + this.notesAccessibility.hashCode()) * 31) + this.ctas.hashCode();
        }

        public String toString() {
            return "Footer(notes=" + this.notes + ", notesAccessibility=" + this.notesAccessibility + ", ctas=" + this.ctas + ")";
        }

        public Footer(String str, String str2, Map<String, AssemblyButtonModel> map) {
            Intrinsics.checkNotNullParameter(str, "notes");
            Intrinsics.checkNotNullParameter(str2, "notesAccessibility");
            Intrinsics.checkNotNullParameter(map, "ctas");
            this.notes = str;
            this.notesAccessibility = str2;
            this.ctas = map;
        }

        public final String getNotes() {
            return this.notes;
        }

        public final String getNotesAccessibility() {
            return this.notesAccessibility;
        }

        public final Map<String, AssemblyButtonModel> getCtas() {
            return this.ctas;
        }
    }
}
