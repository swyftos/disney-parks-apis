package com.disney.wdpro.opp.dine.mvvm.wasabi.domain.backoff;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/backoff/PickupMaterialBackoffPolicy;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;I)V", "NONE", "LINEAR", "EXPONENTIAL", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum PickupMaterialBackoffPolicy {
    NONE,
    LINEAR,
    EXPONENTIAL;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<PickupMaterialBackoffPolicy> getEntries() {
        return $ENTRIES;
    }
}
