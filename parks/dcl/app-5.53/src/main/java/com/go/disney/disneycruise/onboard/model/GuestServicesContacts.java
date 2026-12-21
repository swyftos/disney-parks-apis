package com.go.disney.disneycruise.onboard.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GuestServicesContacts.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts;", "", "code", "", OnBoardMetricsAnalyticsConstants.SECTIONS, "", "Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section;", "title", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getSections", "()Ljava/util/List;", "getTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Section", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class GuestServicesContacts {
    private final String code;
    private final List<Section> sections;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GuestServicesContacts copy$default(GuestServicesContacts guestServicesContacts, String str, List list, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = guestServicesContacts.code;
        }
        if ((i & 2) != 0) {
            list = guestServicesContacts.sections;
        }
        if ((i & 4) != 0) {
            str2 = guestServicesContacts.title;
        }
        return guestServicesContacts.copy(str, list, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    public final List<Section> component2() {
        return this.sections;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final GuestServicesContacts copy(String code, List<Section> sections, String title) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(sections, OnBoardMetricsAnalyticsConstants.SECTIONS);
        Intrinsics.checkNotNullParameter(title, "title");
        return new GuestServicesContacts(code, sections, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestServicesContacts)) {
            return false;
        }
        GuestServicesContacts guestServicesContacts = (GuestServicesContacts) other;
        return Intrinsics.areEqual(this.code, guestServicesContacts.code) && Intrinsics.areEqual(this.sections, guestServicesContacts.sections) && Intrinsics.areEqual(this.title, guestServicesContacts.title);
    }

    public int hashCode() {
        return (((this.code.hashCode() * 31) + this.sections.hashCode()) * 31) + this.title.hashCode();
    }

    public String toString() {
        return "GuestServicesContacts(code=" + this.code + ", sections=" + this.sections + ", title=" + this.title + ")";
    }

    public GuestServicesContacts(String str, List<Section> list, String str2) {
        Intrinsics.checkNotNullParameter(str, "code");
        Intrinsics.checkNotNullParameter(list, OnBoardMetricsAnalyticsConstants.SECTIONS);
        Intrinsics.checkNotNullParameter(str2, "title");
        this.code = str;
        this.sections = list;
        this.title = str2;
    }

    public final String getCode() {
        return this.code;
    }

    public final List<Section> getSections() {
        return this.sections;
    }

    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: compiled from: GuestServicesContacts.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0003567Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0081\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00068"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section;", "", OnBoardMetricsAnalyticsConstants.ACTION, "", "code", AnalyticsConstants.EVENT_ID, "assetId", OnBoardMetricsAnalyticsConstants.MEDIA, "Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$Media;", "operatingHours", "", "Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$OperatingHour;", "subtitle", "title", "workgroupId", "state", "closedAction", "Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$ClosedAction;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$Media;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$ClosedAction;)V", "getAction", "()Ljava/lang/String;", "getCode", "getId", "getAssetId", "getMedia", "()Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$Media;", "getOperatingHours", "()Ljava/util/List;", "getSubtitle", "getTitle", "getWorkgroupId", "getState", "getClosedAction", "()Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$ClosedAction;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "OperatingHour", "Media", "ClosedAction", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class Section {
        private final String action;
        private final String assetId;
        private final ClosedAction closedAction;
        private final String code;
        private final String id;
        private final Media media;
        private final List<OperatingHour> operatingHours;
        private final String state;
        private final String subtitle;
        private final String title;
        private final String workgroupId;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Section copy$default(Section section, String str, String str2, String str3, String str4, Media media, List list, String str5, String str6, String str7, String str8, ClosedAction closedAction, int i, Object obj) {
            if ((i & 1) != 0) {
                str = section.action;
            }
            if ((i & 2) != 0) {
                str2 = section.code;
            }
            if ((i & 4) != 0) {
                str3 = section.id;
            }
            if ((i & 8) != 0) {
                str4 = section.assetId;
            }
            if ((i & 16) != 0) {
                media = section.media;
            }
            if ((i & 32) != 0) {
                list = section.operatingHours;
            }
            if ((i & 64) != 0) {
                str5 = section.subtitle;
            }
            if ((i & 128) != 0) {
                str6 = section.title;
            }
            if ((i & 256) != 0) {
                str7 = section.workgroupId;
            }
            if ((i & 512) != 0) {
                str8 = section.state;
            }
            if ((i & 1024) != 0) {
                closedAction = section.closedAction;
            }
            String str9 = str8;
            ClosedAction closedAction2 = closedAction;
            String str10 = str6;
            String str11 = str7;
            List list2 = list;
            String str12 = str5;
            Media media2 = media;
            String str13 = str3;
            return section.copy(str, str2, str13, str4, media2, list2, str12, str10, str11, str9, closedAction2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAction() {
            return this.action;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getState() {
            return this.state;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final ClosedAction getClosedAction() {
            return this.closedAction;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Media getMedia() {
            return this.media;
        }

        public final List<OperatingHour> component6() {
            return this.operatingHours;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getWorkgroupId() {
            return this.workgroupId;
        }

        public final Section copy(String action, String code, String id, String assetId, Media media, List<OperatingHour> operatingHours, String subtitle, String title, String workgroupId, String state, ClosedAction closedAction) {
            Intrinsics.checkNotNullParameter(action, OnBoardMetricsAnalyticsConstants.ACTION);
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(id, AnalyticsConstants.EVENT_ID);
            Intrinsics.checkNotNullParameter(assetId, "assetId");
            Intrinsics.checkNotNullParameter(media, OnBoardMetricsAnalyticsConstants.MEDIA);
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(workgroupId, "workgroupId");
            Intrinsics.checkNotNullParameter(state, "state");
            return new Section(action, code, id, assetId, media, operatingHours, subtitle, title, workgroupId, state, closedAction);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Section)) {
                return false;
            }
            Section section = (Section) other;
            return Intrinsics.areEqual(this.action, section.action) && Intrinsics.areEqual(this.code, section.code) && Intrinsics.areEqual(this.id, section.id) && Intrinsics.areEqual(this.assetId, section.assetId) && Intrinsics.areEqual(this.media, section.media) && Intrinsics.areEqual(this.operatingHours, section.operatingHours) && Intrinsics.areEqual(this.subtitle, section.subtitle) && Intrinsics.areEqual(this.title, section.title) && Intrinsics.areEqual(this.workgroupId, section.workgroupId) && Intrinsics.areEqual(this.state, section.state) && Intrinsics.areEqual(this.closedAction, section.closedAction);
        }

        public int hashCode() {
            int iHashCode = ((((((((this.action.hashCode() * 31) + this.code.hashCode()) * 31) + this.id.hashCode()) * 31) + this.assetId.hashCode()) * 31) + this.media.hashCode()) * 31;
            List<OperatingHour> list = this.operatingHours;
            int iHashCode2 = (((((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.subtitle.hashCode()) * 31) + this.title.hashCode()) * 31) + this.workgroupId.hashCode()) * 31) + this.state.hashCode()) * 31;
            ClosedAction closedAction = this.closedAction;
            return iHashCode2 + (closedAction != null ? closedAction.hashCode() : 0);
        }

        public String toString() {
            return "Section(action=" + this.action + ", code=" + this.code + ", id=" + this.id + ", assetId=" + this.assetId + ", media=" + this.media + ", operatingHours=" + this.operatingHours + ", subtitle=" + this.subtitle + ", title=" + this.title + ", workgroupId=" + this.workgroupId + ", state=" + this.state + ", closedAction=" + this.closedAction + ")";
        }

        public Section(String str, String str2, String str3, String str4, Media media, List<OperatingHour> list, String str5, String str6, String str7, String str8, ClosedAction closedAction) {
            Intrinsics.checkNotNullParameter(str, OnBoardMetricsAnalyticsConstants.ACTION);
            Intrinsics.checkNotNullParameter(str2, "code");
            Intrinsics.checkNotNullParameter(str3, AnalyticsConstants.EVENT_ID);
            Intrinsics.checkNotNullParameter(str4, "assetId");
            Intrinsics.checkNotNullParameter(media, OnBoardMetricsAnalyticsConstants.MEDIA);
            Intrinsics.checkNotNullParameter(str5, "subtitle");
            Intrinsics.checkNotNullParameter(str6, "title");
            Intrinsics.checkNotNullParameter(str7, "workgroupId");
            Intrinsics.checkNotNullParameter(str8, "state");
            this.action = str;
            this.code = str2;
            this.id = str3;
            this.assetId = str4;
            this.media = media;
            this.operatingHours = list;
            this.subtitle = str5;
            this.title = str6;
            this.workgroupId = str7;
            this.state = str8;
            this.closedAction = closedAction;
        }

        public final String getAction() {
            return this.action;
        }

        public final String getCode() {
            return this.code;
        }

        public final String getId() {
            return this.id;
        }

        public final String getAssetId() {
            return this.assetId;
        }

        public final Media getMedia() {
            return this.media;
        }

        public final List<OperatingHour> getOperatingHours() {
            return this.operatingHours;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getWorkgroupId() {
            return this.workgroupId;
        }

        public final String getState() {
            return this.state;
        }

        public final ClosedAction getClosedAction() {
            return this.closedAction;
        }

        /* JADX INFO: compiled from: GuestServicesContacts.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$OperatingHour;", "", "code", "", WebConstants.DATE, "endTime", "startTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getDate", "getEndTime", "getStartTime", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class OperatingHour {
            private final String code;
            private final String date;
            private final String endTime;
            private final String startTime;

            public static /* synthetic */ OperatingHour copy$default(OperatingHour operatingHour, String str, String str2, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = operatingHour.code;
                }
                if ((i & 2) != 0) {
                    str2 = operatingHour.date;
                }
                if ((i & 4) != 0) {
                    str3 = operatingHour.endTime;
                }
                if ((i & 8) != 0) {
                    str4 = operatingHour.startTime;
                }
                return operatingHour.copy(str, str2, str3, str4);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getCode() {
                return this.code;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getDate() {
                return this.date;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getEndTime() {
                return this.endTime;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getStartTime() {
                return this.startTime;
            }

            public final OperatingHour copy(String code, String date, String endTime, String startTime) {
                Intrinsics.checkNotNullParameter(code, "code");
                Intrinsics.checkNotNullParameter(date, WebConstants.DATE);
                Intrinsics.checkNotNullParameter(endTime, "endTime");
                Intrinsics.checkNotNullParameter(startTime, "startTime");
                return new OperatingHour(code, date, endTime, startTime);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OperatingHour)) {
                    return false;
                }
                OperatingHour operatingHour = (OperatingHour) other;
                return Intrinsics.areEqual(this.code, operatingHour.code) && Intrinsics.areEqual(this.date, operatingHour.date) && Intrinsics.areEqual(this.endTime, operatingHour.endTime) && Intrinsics.areEqual(this.startTime, operatingHour.startTime);
            }

            public int hashCode() {
                return (((((this.code.hashCode() * 31) + this.date.hashCode()) * 31) + this.endTime.hashCode()) * 31) + this.startTime.hashCode();
            }

            public String toString() {
                return "OperatingHour(code=" + this.code + ", date=" + this.date + ", endTime=" + this.endTime + ", startTime=" + this.startTime + ")";
            }

            public OperatingHour(String str, String str2, String str3, String str4) {
                Intrinsics.checkNotNullParameter(str, "code");
                Intrinsics.checkNotNullParameter(str2, WebConstants.DATE);
                Intrinsics.checkNotNullParameter(str3, "endTime");
                Intrinsics.checkNotNullParameter(str4, "startTime");
                this.code = str;
                this.date = str2;
                this.endTime = str3;
                this.startTime = str4;
            }

            public final String getCode() {
                return this.code;
            }

            public final String getDate() {
                return this.date;
            }

            public final String getEndTime() {
                return this.endTime;
            }

            public final String getStartTime() {
                return this.startTime;
            }
        }

        /* JADX INFO: compiled from: GuestServicesContacts.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$Media;", "", OnBoardMetricsAnalyticsConstants.MEDIA_TYPE, "", OnBoardMetricsAnalyticsConstants.MEDIA_PATH, "accessibilityDescription", "code", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMediaType", "()Ljava/lang/String;", "getMediaPath", "getAccessibilityDescription", "getCode", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class Media {
            private final String accessibilityDescription;
            private final String code;
            private final String mediaPath;
            private final String mediaType;

            public static /* synthetic */ Media copy$default(Media media, String str, String str2, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = media.mediaType;
                }
                if ((i & 2) != 0) {
                    str2 = media.mediaPath;
                }
                if ((i & 4) != 0) {
                    str3 = media.accessibilityDescription;
                }
                if ((i & 8) != 0) {
                    str4 = media.code;
                }
                return media.copy(str, str2, str3, str4);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMediaType() {
                return this.mediaType;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getMediaPath() {
                return this.mediaPath;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getAccessibilityDescription() {
                return this.accessibilityDescription;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getCode() {
                return this.code;
            }

            public final Media copy(String mediaType, String mediaPath, String accessibilityDescription, String code) {
                Intrinsics.checkNotNullParameter(mediaType, OnBoardMetricsAnalyticsConstants.MEDIA_TYPE);
                Intrinsics.checkNotNullParameter(mediaPath, OnBoardMetricsAnalyticsConstants.MEDIA_PATH);
                Intrinsics.checkNotNullParameter(code, "code");
                return new Media(mediaType, mediaPath, accessibilityDescription, code);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Media)) {
                    return false;
                }
                Media media = (Media) other;
                return Intrinsics.areEqual(this.mediaType, media.mediaType) && Intrinsics.areEqual(this.mediaPath, media.mediaPath) && Intrinsics.areEqual(this.accessibilityDescription, media.accessibilityDescription) && Intrinsics.areEqual(this.code, media.code);
            }

            public int hashCode() {
                int iHashCode = ((this.mediaType.hashCode() * 31) + this.mediaPath.hashCode()) * 31;
                String str = this.accessibilityDescription;
                return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.code.hashCode();
            }

            public String toString() {
                return "Media(mediaType=" + this.mediaType + ", mediaPath=" + this.mediaPath + ", accessibilityDescription=" + this.accessibilityDescription + ", code=" + this.code + ")";
            }

            public Media(String str, String str2, String str3, String str4) {
                Intrinsics.checkNotNullParameter(str, OnBoardMetricsAnalyticsConstants.MEDIA_TYPE);
                Intrinsics.checkNotNullParameter(str2, OnBoardMetricsAnalyticsConstants.MEDIA_PATH);
                Intrinsics.checkNotNullParameter(str4, "code");
                this.mediaType = str;
                this.mediaPath = str2;
                this.accessibilityDescription = str3;
                this.code = str4;
            }

            public final String getMediaType() {
                return this.mediaType;
            }

            public final String getMediaPath() {
                return this.mediaPath;
            }

            public final String getAccessibilityDescription() {
                return this.accessibilityDescription;
            }

            public final String getCode() {
                return this.code;
            }
        }

        /* JADX INFO: compiled from: GuestServicesContacts.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts$Section$ClosedAction;", "", "title", "", OnBoardMetricsAnalyticsConstants.ACTION, "type", "code", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getAction", "getType", "getCode", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class ClosedAction {
            private final String action;
            private final String code;
            private final String title;
            private final String type;

            public static /* synthetic */ ClosedAction copy$default(ClosedAction closedAction, String str, String str2, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = closedAction.title;
                }
                if ((i & 2) != 0) {
                    str2 = closedAction.action;
                }
                if ((i & 4) != 0) {
                    str3 = closedAction.type;
                }
                if ((i & 8) != 0) {
                    str4 = closedAction.code;
                }
                return closedAction.copy(str, str2, str3, str4);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getAction() {
                return this.action;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getType() {
                return this.type;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getCode() {
                return this.code;
            }

            public final ClosedAction copy(String title, String action, String type, String code) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(action, OnBoardMetricsAnalyticsConstants.ACTION);
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(code, "code");
                return new ClosedAction(title, action, type, code);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ClosedAction)) {
                    return false;
                }
                ClosedAction closedAction = (ClosedAction) other;
                return Intrinsics.areEqual(this.title, closedAction.title) && Intrinsics.areEqual(this.action, closedAction.action) && Intrinsics.areEqual(this.type, closedAction.type) && Intrinsics.areEqual(this.code, closedAction.code);
            }

            public int hashCode() {
                return (((((this.title.hashCode() * 31) + this.action.hashCode()) * 31) + this.type.hashCode()) * 31) + this.code.hashCode();
            }

            public String toString() {
                return "ClosedAction(title=" + this.title + ", action=" + this.action + ", type=" + this.type + ", code=" + this.code + ")";
            }

            public ClosedAction(String str, String str2, String str3, String str4) {
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, OnBoardMetricsAnalyticsConstants.ACTION);
                Intrinsics.checkNotNullParameter(str3, "type");
                Intrinsics.checkNotNullParameter(str4, "code");
                this.title = str;
                this.action = str2;
                this.type = str3;
                this.code = str4;
            }

            public final String getTitle() {
                return this.title;
            }

            public final String getAction() {
                return this.action;
            }

            public final String getType() {
                return this.type;
            }

            public final String getCode() {
                return this.code;
            }
        }
    }
}
