package com.go.disney.disneycruise.deeplink;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DeepLinkConstants.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u0000 \u00062\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/go/disney/disneycruise/deeplink/DeepLinkReservation;", "Lcom/go/disney/disneycruise/deeplink/DeepLink;", "", "<init>", "(Ljava/lang/String;I)V", "RESERVATION_LIST", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public enum DeepLinkReservation implements DeepLink {
    RESERVATION_LIST { // from class: com.go.disney.disneycruise.deeplink.DeepLinkReservation.RESERVATION_LIST
        private final String link = "reservation_list";

        @Override // com.go.disney.disneycruise.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ DeepLinkReservation(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
