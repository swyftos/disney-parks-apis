package com.assaabloy.mobilekeys.api.ble.util;

import com.assaabloy.mobilekeys.api.ble.b.c.d.d;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class ScanParametersKtKt {
    @NotNull
    public static final List<UUID> getAllServiceUuids(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, ResidentOffersDataFactory.EMPTY_STRING);
        return SequencesKt.toList(SequencesKt.map(CollectionsKt.asSequence(dVar.lockServiceCodeUuids().values()), new Function1<UuidPair, UUID>() { // from class: com.assaabloy.mobilekeys.api.ble.util.ScanParametersKtKt$allServiceUuids$1
            public final UUID invoke(UuidPair uuidPair) {
                return uuidPair.getServiceUuid();
            }
        }));
    }

    @NotNull
    public static final Map<UUID, UUID> getAllUuidPairs(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, ResidentOffersDataFactory.EMPTY_STRING);
        return MapsKt.toMap(SequencesKt.map(CollectionsKt.asSequence(dVar.lockServiceCodeUuids().values()), new Function1<UuidPair, Pair<? extends UUID, ? extends UUID>>() { // from class: com.assaabloy.mobilekeys.api.ble.util.ScanParametersKtKt$allUuidPairs$1
            @NotNull
            public final Pair<UUID, UUID> invoke(UuidPair uuidPair) {
                return TuplesKt.to(uuidPair.getServiceUuid(), uuidPair.getCharacteristicUuid());
            }
        }));
    }
}
