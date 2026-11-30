package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.commons.deeplink.g;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \u00052\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/di/DeepLinkFamilyAndFriends;", "Lcom/disney/wdpro/commons/deeplink/c;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "QR_CONNECT", "FAMILY_AND_FRIENDS_LIST", "ADD_GUEST", "GUEST_CONNECTION_METHODS", "GUEST_CONNECTION_METHODS_INVITE", "MY_PARTY", "PARTY_INVITE", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum DeepLinkFamilyAndFriends implements com.disney.wdpro.commons.deeplink.c {
    QR_CONNECT { // from class: com.disney.wdpro.family_and_friends_ui.di.DeepLinkFamilyAndFriends.QR_CONNECT

        @NotNull
        private final String link = g.a("fnf", "qr-connect");

        @Override // com.disney.wdpro.family_and_friends_ui.di.DeepLinkFamilyAndFriends
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    FAMILY_AND_FRIENDS_LIST { // from class: com.disney.wdpro.family_and_friends_ui.di.DeepLinkFamilyAndFriends.FAMILY_AND_FRIENDS_LIST

        @NotNull
        private final String link = g.a("fnf", AnalyticsConstants.FINDER_VIEW_TYPE_LIST);

        @Override // com.disney.wdpro.family_and_friends_ui.di.DeepLinkFamilyAndFriends
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    ADD_GUEST { // from class: com.disney.wdpro.family_and_friends_ui.di.DeepLinkFamilyAndFriends.ADD_GUEST
        @Override // com.disney.wdpro.family_and_friends_ui.di.DeepLinkFamilyAndFriends
        @NotNull
        public String getLink() {
            return g.a("fnf", "addguest");
        }
    },
    GUEST_CONNECTION_METHODS { // from class: com.disney.wdpro.family_and_friends_ui.di.DeepLinkFamilyAndFriends.GUEST_CONNECTION_METHODS

        @NotNull
        private final String link = g.a("fnf", "guest-connection-methods");

        @Override // com.disney.wdpro.family_and_friends_ui.di.DeepLinkFamilyAndFriends
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    GUEST_CONNECTION_METHODS_INVITE { // from class: com.disney.wdpro.family_and_friends_ui.di.DeepLinkFamilyAndFriends.GUEST_CONNECTION_METHODS_INVITE

        @NotNull
        private final String link = g.a("fnf", "guest-connection-methods-invite");

        @Override // com.disney.wdpro.family_and_friends_ui.di.DeepLinkFamilyAndFriends
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    MY_PARTY { // from class: com.disney.wdpro.family_and_friends_ui.di.DeepLinkFamilyAndFriends.MY_PARTY

        @NotNull
        private final String link = g.a("fnf", "my-party");

        @Override // com.disney.wdpro.family_and_friends_ui.di.DeepLinkFamilyAndFriends
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    PARTY_INVITE { // from class: com.disney.wdpro.family_and_friends_ui.di.DeepLinkFamilyAndFriends.PARTY_INVITE

        @NotNull
        private final String link = g.a("fnf", "party-invite");

        @Override // com.disney.wdpro.family_and_friends_ui.di.DeepLinkFamilyAndFriends
        @NotNull
        public String getLink() {
            return this.link;
        }
    };


    @NotNull
    public static final String GUEST_ID_TYPE = "guestIdType";

    @NotNull
    public static final String GUEST_ID_VALUE = "guestIdValue";

    @NotNull
    public static final String GUID = "guid";

    @NotNull
    public static final String LINK_ID = "linkId";

    @NotNull
    public static final String LINK_ID_ALT = "linkID";

    @NotNull
    public static final String LINK_ID_LOWER = "linkid";

    @NotNull
    public static final String LINK_ID_SNAKE = "link_id";

    @NotNull
    public static final String QR_CODE = "id";

    @NotNull
    public static final String TRIP_ID = "tripId";

    @NotNull
    public static final String TRIP_ID_SNAKE = "trip_id";
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ DeepLinkFamilyAndFriends(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static EnumEntries<DeepLinkFamilyAndFriends> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public abstract /* synthetic */ String getLink();
}
