package com.disney.wdpro.ma.orion.compose.models.party;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/party/MAGuestType;", "", "<init>", "(Ljava/lang/String;I)V", "ACCOUNT_HOLDER_AND_CAST_ISSUED_PASS", "ACCOUNT_HOLDER", "CAST_ISSUED_PASS", "MANAGED_GUEST", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum MAGuestType {
    ACCOUNT_HOLDER_AND_CAST_ISSUED_PASS,
    ACCOUNT_HOLDER,
    CAST_ISSUED_PASS,
    MANAGED_GUEST;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<MAGuestType> getEntries() {
        return $ENTRIES;
    }
}
