package com.disney.wdpro.commons.deeplink;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/j;", "Lcom/disney/wdpro/commons/deeplink/c;", "", "<init>", "(Ljava/lang/String;I)V", "DEVICE_SETTINGS", "APP_SETTINGS", "LOCATION_SETTINGS", "NOTIFICATION_SETTINGS", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum j implements com.disney.wdpro.commons.deeplink.c {
    DEVICE_SETTINGS { // from class: com.disney.wdpro.commons.deeplink.j.b

        @NotNull
        private final String link = g.a("system", "devicesettings");

        @Override // com.disney.wdpro.commons.deeplink.j, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    APP_SETTINGS { // from class: com.disney.wdpro.commons.deeplink.j.a

        @NotNull
        private final String link = g.a("system", "appsettings");

        @Override // com.disney.wdpro.commons.deeplink.j, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    LOCATION_SETTINGS { // from class: com.disney.wdpro.commons.deeplink.j.c

        @NotNull
        private final String link = g.a("system", "locationsettings");

        @Override // com.disney.wdpro.commons.deeplink.j, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    NOTIFICATION_SETTINGS { // from class: com.disney.wdpro.commons.deeplink.j.d

        @NotNull
        private final String link = g.a("system", "notificationsettings");

        @Override // com.disney.wdpro.commons.deeplink.j, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ j(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static EnumEntries<j> getEntries() {
        return $ENTRIES;
    }

    @Override // com.disney.wdpro.commons.deeplink.c
    @NotNull
    public abstract /* synthetic */ String getLink();
}
