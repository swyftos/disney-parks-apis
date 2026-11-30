package com.disney.wdpro.service.model.cag;

import com.disney.wdpro.service.utils.Constants;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u0004\u001a\u000e\u0012\b\u0012\u00060\u0006R\u00020\u0000\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/service/model/cag/GuestIdsResponse;", "", "<init>", "()V", "guestIdentifiers", "", "Lcom/disney/wdpro/service/model/cag/GuestIdsResponse$GuestIdentifier;", "getGuestIdentifiers", "()[Lcom/disney/wdpro/service/model/cag/GuestIdsResponse$GuestIdentifier;", "setGuestIdentifiers", "([Lcom/disney/wdpro/service/model/cag/GuestIdsResponse$GuestIdentifier;)V", "[Lcom/disney/wdpro/service/model/cag/GuestIdsResponse$GuestIdentifier;", "GuestIdentifier", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GuestIdsResponse {

    @Nullable
    private GuestIdentifier[] guestIdentifiers;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/service/model/cag/GuestIdsResponse$GuestIdentifier;", "", "<init>", "(Lcom/disney/wdpro/service/model/cag/GuestIdsResponse;)V", Constants.VALUE, "", "getValue", "()Ljava/lang/String;", "setValue", "(Ljava/lang/String;)V", "type", "getType", "setType", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class GuestIdentifier {

        @Nullable
        private String type;

        @Nullable
        private String value;

        public GuestIdentifier() {
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        @Nullable
        public final String getValue() {
            return this.value;
        }

        public final void setType(@Nullable String str) {
            this.type = str;
        }

        public final void setValue(@Nullable String str) {
            this.value = str;
        }
    }

    @Nullable
    public final GuestIdentifier[] getGuestIdentifiers() {
        return this.guestIdentifiers;
    }

    public final void setGuestIdentifiers(@Nullable GuestIdentifier[] guestIdentifierArr) {
        this.guestIdentifiers = guestIdentifierArr;
    }
}
