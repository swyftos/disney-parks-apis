package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/ConflictType;", "Ljava/io/Serializable;", "", ServicesConstants.VALUE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NO_PARK_PASS", "NO_TICKET", "LOAD_ERROR", "INVALID_PARK_ADMISSION", "INVALID_PARK_PASS_TIME", "INVALID_PARK_TICKET", "NO_VALID_ENTITLEMENT", "STACKED_ENTITLEMENT", "NON_MODIFIABLE_ENTITLEMENT", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public enum ConflictType implements Serializable {
    NO_PARK_PASS("NO_PARK_PASS"),
    NO_TICKET("NO_TICKET"),
    LOAD_ERROR("LOAD_ERROR"),
    INVALID_PARK_ADMISSION("INVALID_PARK_ADMISSION"),
    INVALID_PARK_PASS_TIME("INVALID_PARK_PASS_TIME"),
    INVALID_PARK_TICKET("INVALID_PARK_TICKET"),
    NO_VALID_ENTITLEMENT("NO_VALID_ENTITLEMENT"),
    STACKED_ENTITLEMENT("STACK_ENTITLEMENT"),
    NON_MODIFIABLE_ENTITLEMENT("NON_MODIFIABLE_ENTITLEMENT");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String value;

    ConflictType(String str) {
        this.value = str;
    }

    @NotNull
    public static EnumEntries<ConflictType> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
