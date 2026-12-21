package com.go.disney.disneycruise.onboard.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualGuestServicesInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/VirtualGuestServicesInfo;", "", "chatEntryInfo", "Lcom/go/disney/disneycruise/onboard/model/VirtualGuestServicesInfo$ChatEntryInfo;", "guestServicesContacts", "Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts;", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/VirtualGuestServicesInfo$ChatEntryInfo;Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts;)V", "getChatEntryInfo", "()Lcom/go/disney/disneycruise/onboard/model/VirtualGuestServicesInfo$ChatEntryInfo;", "getGuestServicesContacts", "()Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ChatEntryInfo", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class VirtualGuestServicesInfo {
    private final ChatEntryInfo chatEntryInfo;
    private final GuestServicesContacts guestServicesContacts;

    public static /* synthetic */ VirtualGuestServicesInfo copy$default(VirtualGuestServicesInfo virtualGuestServicesInfo, ChatEntryInfo chatEntryInfo, GuestServicesContacts guestServicesContacts, int i, Object obj) {
        if ((i & 1) != 0) {
            chatEntryInfo = virtualGuestServicesInfo.chatEntryInfo;
        }
        if ((i & 2) != 0) {
            guestServicesContacts = virtualGuestServicesInfo.guestServicesContacts;
        }
        return virtualGuestServicesInfo.copy(chatEntryInfo, guestServicesContacts);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ChatEntryInfo getChatEntryInfo() {
        return this.chatEntryInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GuestServicesContacts getGuestServicesContacts() {
        return this.guestServicesContacts;
    }

    public final VirtualGuestServicesInfo copy(ChatEntryInfo chatEntryInfo, GuestServicesContacts guestServicesContacts) {
        Intrinsics.checkNotNullParameter(chatEntryInfo, "chatEntryInfo");
        Intrinsics.checkNotNullParameter(guestServicesContacts, "guestServicesContacts");
        return new VirtualGuestServicesInfo(chatEntryInfo, guestServicesContacts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualGuestServicesInfo)) {
            return false;
        }
        VirtualGuestServicesInfo virtualGuestServicesInfo = (VirtualGuestServicesInfo) other;
        return Intrinsics.areEqual(this.chatEntryInfo, virtualGuestServicesInfo.chatEntryInfo) && Intrinsics.areEqual(this.guestServicesContacts, virtualGuestServicesInfo.guestServicesContacts);
    }

    public int hashCode() {
        return (this.chatEntryInfo.hashCode() * 31) + this.guestServicesContacts.hashCode();
    }

    public String toString() {
        return "VirtualGuestServicesInfo(chatEntryInfo=" + this.chatEntryInfo + ", guestServicesContacts=" + this.guestServicesContacts + ")";
    }

    public VirtualGuestServicesInfo(ChatEntryInfo chatEntryInfo, GuestServicesContacts guestServicesContacts) {
        Intrinsics.checkNotNullParameter(chatEntryInfo, "chatEntryInfo");
        Intrinsics.checkNotNullParameter(guestServicesContacts, "guestServicesContacts");
        this.chatEntryInfo = chatEntryInfo;
        this.guestServicesContacts = guestServicesContacts;
    }

    public final ChatEntryInfo getChatEntryInfo() {
        return this.chatEntryInfo;
    }

    public final GuestServicesContacts getGuestServicesContacts() {
        return this.guestServicesContacts;
    }

    /* JADX INFO: compiled from: VirtualGuestServicesInfo.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/VirtualGuestServicesInfo$ChatEntryInfo;", "", "code", "", OnBoardMetricsAnalyticsConstants.SECTIONS, "", "Lcom/go/disney/disneycruise/onboard/model/VirtualGuestServicesInfo$ChatEntryInfo$Section;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getCode", "()Ljava/lang/String;", "getSections", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Section", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class ChatEntryInfo {
        private final String code;
        private final List<Section> sections;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ChatEntryInfo copy$default(ChatEntryInfo chatEntryInfo, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = chatEntryInfo.code;
            }
            if ((i & 2) != 0) {
                list = chatEntryInfo.sections;
            }
            return chatEntryInfo.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        public final List<Section> component2() {
            return this.sections;
        }

        public final ChatEntryInfo copy(String code, List<Section> sections) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(sections, OnBoardMetricsAnalyticsConstants.SECTIONS);
            return new ChatEntryInfo(code, sections);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChatEntryInfo)) {
                return false;
            }
            ChatEntryInfo chatEntryInfo = (ChatEntryInfo) other;
            return Intrinsics.areEqual(this.code, chatEntryInfo.code) && Intrinsics.areEqual(this.sections, chatEntryInfo.sections);
        }

        public int hashCode() {
            return (this.code.hashCode() * 31) + this.sections.hashCode();
        }

        public String toString() {
            return "ChatEntryInfo(code=" + this.code + ", sections=" + this.sections + ")";
        }

        public ChatEntryInfo(String str, List<Section> list) {
            Intrinsics.checkNotNullParameter(str, "code");
            Intrinsics.checkNotNullParameter(list, OnBoardMetricsAnalyticsConstants.SECTIONS);
            this.code = str;
            this.sections = list;
        }

        public final String getCode() {
            return this.code;
        }

        public final List<Section> getSections() {
            return this.sections;
        }

        /* JADX INFO: compiled from: VirtualGuestServicesInfo.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/VirtualGuestServicesInfo$ChatEntryInfo$Section;", "", OnBoardMetricsAnalyticsConstants.ACTION, "", "code", "subtitle", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAction", "()Ljava/lang/String;", "getCode", "getSubtitle", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class Section {
            private final String action;
            private final String code;
            private final String subtitle;
            private final String title;

            public static /* synthetic */ Section copy$default(Section section, String str, String str2, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = section.action;
                }
                if ((i & 2) != 0) {
                    str2 = section.code;
                }
                if ((i & 4) != 0) {
                    str3 = section.subtitle;
                }
                if ((i & 8) != 0) {
                    str4 = section.title;
                }
                return section.copy(str, str2, str3, str4);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAction() {
                return this.action;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getCode() {
                return this.code;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getSubtitle() {
                return this.subtitle;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            public final Section copy(String action, String code, String subtitle, String title) {
                Intrinsics.checkNotNullParameter(action, OnBoardMetricsAnalyticsConstants.ACTION);
                Intrinsics.checkNotNullParameter(code, "code");
                Intrinsics.checkNotNullParameter(subtitle, "subtitle");
                Intrinsics.checkNotNullParameter(title, "title");
                return new Section(action, code, subtitle, title);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Section)) {
                    return false;
                }
                Section section = (Section) other;
                return Intrinsics.areEqual(this.action, section.action) && Intrinsics.areEqual(this.code, section.code) && Intrinsics.areEqual(this.subtitle, section.subtitle) && Intrinsics.areEqual(this.title, section.title);
            }

            public int hashCode() {
                return (((((this.action.hashCode() * 31) + this.code.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.title.hashCode();
            }

            public String toString() {
                return "Section(action=" + this.action + ", code=" + this.code + ", subtitle=" + this.subtitle + ", title=" + this.title + ")";
            }

            public Section(String str, String str2, String str3, String str4) {
                Intrinsics.checkNotNullParameter(str, OnBoardMetricsAnalyticsConstants.ACTION);
                Intrinsics.checkNotNullParameter(str2, "code");
                Intrinsics.checkNotNullParameter(str3, "subtitle");
                Intrinsics.checkNotNullParameter(str4, "title");
                this.action = str;
                this.code = str2;
                this.subtitle = str3;
                this.title = str4;
            }

            public final String getAction() {
                return this.action;
            }

            public final String getCode() {
                return this.code;
            }

            public final String getSubtitle() {
                return this.subtitle;
            }

            public final String getTitle() {
                return this.title;
            }
        }
    }
}
