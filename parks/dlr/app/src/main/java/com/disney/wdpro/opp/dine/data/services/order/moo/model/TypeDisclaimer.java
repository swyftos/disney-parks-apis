package com.disney.wdpro.opp.dine.data.services.order.moo.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/TypeDisclaimer;", "Ljava/io/Serializable;", "", "<init>", "(Ljava/lang/String;I)V", "DISCLAIMER", "INLINE_DISCLAIMER", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum TypeDisclaimer implements Serializable {
    DISCLAIMER,
    INLINE_DISCLAIMER;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<TypeDisclaimer> getEntries() {
        return $ENTRIES;
    }
}
