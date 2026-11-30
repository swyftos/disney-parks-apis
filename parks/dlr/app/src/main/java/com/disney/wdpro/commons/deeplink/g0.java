package com.disney.wdpro.commons.deeplink;

import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/g0;", "Lcom/disney/wdpro/commons/deeplink/c;", "", "<init>", "(Ljava/lang/String;I)V", "LOGIN", "ROOT_CREATE_ACCOUNT", "CREATE_ACCOUNT", "ROOT_REGISTRATION", "REGISTRATION", "ROOT_MY_ACCOUNT", "MY_ACCOUNT", "PASSWORD_RESET", "RESET_PASSWORD", "PERSONAL_INFO", "MEMBERSHIPS_AND_PASSES", "ACCOUNT_SETTINGS", "CONTACT_INFORMATION", "COMMUNICATION_PREFERENCES", "MOBILE_DEVICE_NOTIFICATIONS", "PAYMENT_METHOD", "MAGICBANDS_AND_CARDS", "AVATAR_SELECTION", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum g0 implements com.disney.wdpro.commons.deeplink.c {
    LOGIN { // from class: com.disney.wdpro.commons.deeplink.g0.f

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("profile", "signin");

        @Override // com.disney.wdpro.commons.deeplink.g0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    ROOT_CREATE_ACCOUNT { // from class: com.disney.wdpro.commons.deeplink.g0.p

        @NotNull
        private final String link = "createaccount";

        @Override // com.disney.wdpro.commons.deeplink.g0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    CREATE_ACCOUNT { // from class: com.disney.wdpro.commons.deeplink.g0.e

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("profile", "createaccount");

        @Override // com.disney.wdpro.commons.deeplink.g0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    ROOT_REGISTRATION { // from class: com.disney.wdpro.commons.deeplink.g0.r

        @NotNull
        private final String link = "registration";

        @Override // com.disney.wdpro.commons.deeplink.g0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    REGISTRATION { // from class: com.disney.wdpro.commons.deeplink.g0.n

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("profile", "registration");

        @Override // com.disney.wdpro.commons.deeplink.g0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    ROOT_MY_ACCOUNT { // from class: com.disney.wdpro.commons.deeplink.g0.q

        @NotNull
        private final String link = "myaccount";

        @Override // com.disney.wdpro.commons.deeplink.g0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    MY_ACCOUNT { // from class: com.disney.wdpro.commons.deeplink.g0.j

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("profile", "myaccount");

        @Override // com.disney.wdpro.commons.deeplink.g0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    PASSWORD_RESET { // from class: com.disney.wdpro.commons.deeplink.g0.k

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("profile", "passwordreset");

        @Override // com.disney.wdpro.commons.deeplink.g0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    RESET_PASSWORD { // from class: com.disney.wdpro.commons.deeplink.g0.o

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("profile", "resetpassword");

        @Override // com.disney.wdpro.commons.deeplink.g0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    PERSONAL_INFO { // from class: com.disney.wdpro.commons.deeplink.g0.m

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("profile", "personalinfo");

        @Override // com.disney.wdpro.commons.deeplink.g0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    MEMBERSHIPS_AND_PASSES { // from class: com.disney.wdpro.commons.deeplink.g0.h

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("profile", "membershipsandpasses");

        @Override // com.disney.wdpro.commons.deeplink.g0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    ACCOUNT_SETTINGS { // from class: com.disney.wdpro.commons.deeplink.g0.a

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("profile", "accountsettings");

        @Override // com.disney.wdpro.commons.deeplink.g0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    CONTACT_INFORMATION { // from class: com.disney.wdpro.commons.deeplink.g0.d

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("profile", "contactinformation");

        @Override // com.disney.wdpro.commons.deeplink.g0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    COMMUNICATION_PREFERENCES { // from class: com.disney.wdpro.commons.deeplink.g0.c

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("profile", "communicationpreferences");

        @Override // com.disney.wdpro.commons.deeplink.g0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    MOBILE_DEVICE_NOTIFICATIONS { // from class: com.disney.wdpro.commons.deeplink.g0.i

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("profile", "mobiledevicenotifications");

        @Override // com.disney.wdpro.commons.deeplink.g0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    PAYMENT_METHOD { // from class: com.disney.wdpro.commons.deeplink.g0.l

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("profile", AnalyticsContextData.PAYMENT_METHOD);

        @Override // com.disney.wdpro.commons.deeplink.g0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    MAGICBANDS_AND_CARDS { // from class: com.disney.wdpro.commons.deeplink.g0.g

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("profile", "magicbandsandcards");

        @Override // com.disney.wdpro.commons.deeplink.g0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    AVATAR_SELECTION { // from class: com.disney.wdpro.commons.deeplink.g0.b

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("profile", "avatarselection");

        @Override // com.disney.wdpro.commons.deeplink.g0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ g0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static EnumEntries<g0> getEntries() {
        return $ENTRIES;
    }

    @Override // com.disney.wdpro.commons.deeplink.c
    @NotNull
    public abstract /* synthetic */ String getLink();
}
