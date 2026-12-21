package com.go.disney.disneycruise.onboard.model.minorpermission;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChildPermissionsRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsRequest;", "", "apps", "", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsRequest$Apps;", "<init>", "(Ljava/util/List;)V", "getApps", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Apps", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class ChildPermissionsRequest {
    private final List<Apps> apps;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChildPermissionsRequest copy$default(ChildPermissionsRequest childPermissionsRequest, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = childPermissionsRequest.apps;
        }
        return childPermissionsRequest.copy(list);
    }

    public final List<Apps> component1() {
        return this.apps;
    }

    public final ChildPermissionsRequest copy(List<Apps> apps) {
        Intrinsics.checkNotNullParameter(apps, "apps");
        return new ChildPermissionsRequest(apps);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ChildPermissionsRequest) && Intrinsics.areEqual(this.apps, ((ChildPermissionsRequest) other).apps);
    }

    public int hashCode() {
        return this.apps.hashCode();
    }

    public String toString() {
        return "ChildPermissionsRequest(apps=" + this.apps + ")";
    }

    public ChildPermissionsRequest(List<Apps> list) {
        Intrinsics.checkNotNullParameter(list, "apps");
        this.apps = list;
    }

    public final List<Apps> getApps() {
        return this.apps;
    }

    /* JADX INFO: compiled from: ChildPermissionsRequest.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsRequest$Apps;", "", "appName", "", "guests", "", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsRequest$Apps$Guests;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getAppName", "()Ljava/lang/String;", "getGuests", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Guests", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class Apps {
        private final String appName;
        private final List<Guests> guests;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Apps copy$default(Apps apps, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = apps.appName;
            }
            if ((i & 2) != 0) {
                list = apps.guests;
            }
            return apps.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAppName() {
            return this.appName;
        }

        public final List<Guests> component2() {
            return this.guests;
        }

        public final Apps copy(String appName, List<Guests> guests) {
            Intrinsics.checkNotNullParameter(appName, "appName");
            Intrinsics.checkNotNullParameter(guests, "guests");
            return new Apps(appName, guests);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Apps)) {
                return false;
            }
            Apps apps = (Apps) other;
            return Intrinsics.areEqual(this.appName, apps.appName) && Intrinsics.areEqual(this.guests, apps.guests);
        }

        public int hashCode() {
            return (this.appName.hashCode() * 31) + this.guests.hashCode();
        }

        public String toString() {
            return "Apps(appName=" + this.appName + ", guests=" + this.guests + ")";
        }

        public Apps(String str, List<Guests> list) {
            Intrinsics.checkNotNullParameter(str, "appName");
            Intrinsics.checkNotNullParameter(list, "guests");
            this.appName = str;
            this.guests = list;
        }

        public final String getAppName() {
            return this.appName;
        }

        public final List<Guests> getGuests() {
            return this.guests;
        }

        /* JADX INFO: compiled from: ChildPermissionsRequest.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsRequest$Apps$Guests;", "", "guest", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsRequest$Apps$Guests$Guest;", "capabilities", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsRequest$Apps$Guests$Capabilities;", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsRequest$Apps$Guests$Guest;Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsRequest$Apps$Guests$Capabilities;)V", "getGuest", "()Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsRequest$Apps$Guests$Guest;", "getCapabilities", "()Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsRequest$Apps$Guests$Capabilities;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Guest", "Capabilities", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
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

            /* JADX INFO: compiled from: ChildPermissionsRequest.kt */
            @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsRequest$Apps$Guests$Guest;", "", "personId", "", "<init>", "(I)V", "getPersonId", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            public static final /* data */ class Guest {
                private final int personId;

                public static /* synthetic */ Guest copy$default(Guest guest, int i, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        i = guest.personId;
                    }
                    return guest.copy(i);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final int getPersonId() {
                    return this.personId;
                }

                public final Guest copy(int personId) {
                    return new Guest(personId);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Guest) && this.personId == ((Guest) other).personId;
                }

                public int hashCode() {
                    return Integer.hashCode(this.personId);
                }

                public String toString() {
                    return "Guest(personId=" + this.personId + ")";
                }

                public Guest(int i) {
                    this.personId = i;
                }

                public final int getPersonId() {
                    return this.personId;
                }
            }

            /* JADX INFO: compiled from: ChildPermissionsRequest.kt */
            @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsRequest$Apps$Guests$Capabilities;", "", "canAccessApp", "", "<init>", "(Z)V", "getCanAccessApp", "()Z", "setCanAccessApp", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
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
}
