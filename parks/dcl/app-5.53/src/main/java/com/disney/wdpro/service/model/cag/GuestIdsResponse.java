package com.disney.wdpro.service.model.cag;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;

/* JADX INFO: compiled from: GuestIdsResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002R(\u0010\u0003\u001a\u000e\u0012\b\u0012\u00060\u0005R\u00020\u0000\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/service/model/cag/GuestIdsResponse;", "", "()V", "guestIdentifiers", "", "Lcom/disney/wdpro/service/model/cag/GuestIdsResponse$GuestIdentifier;", "getGuestIdentifiers", "()[Lcom/disney/wdpro/service/model/cag/GuestIdsResponse$GuestIdentifier;", "setGuestIdentifiers", "([Lcom/disney/wdpro/service/model/cag/GuestIdsResponse$GuestIdentifier;)V", "[Lcom/disney/wdpro/service/model/cag/GuestIdsResponse$GuestIdentifier;", "GuestIdentifier", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class GuestIdsResponse {
    private GuestIdentifier[] guestIdentifiers;

    public final GuestIdentifier[] getGuestIdentifiers() {
        return this.guestIdentifiers;
    }

    public final void setGuestIdentifiers(GuestIdentifier[] guestIdentifierArr) {
        this.guestIdentifiers = guestIdentifierArr;
    }

    /* JADX INFO: compiled from: GuestIdsResponse.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/service/model/cag/GuestIdsResponse$GuestIdentifier;", "", "(Lcom/disney/wdpro/service/model/cag/GuestIdsResponse;)V", "type", "", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "value", "getValue", "setValue", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public final class GuestIdentifier {
        private String type;
        private String value;

        public GuestIdentifier() {
        }

        public final String getValue() {
            return this.value;
        }

        public final void setValue(String str) {
            this.value = str;
        }

        public final String getType() {
            return this.type;
        }

        public final void setType(String str) {
            this.type = str;
        }
    }
}
