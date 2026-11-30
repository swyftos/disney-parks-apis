package com.disney.wdpro.ma.orion.domain.repositories.guest.v2.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.guest.mapper.OrionGuestServiceModelToOrionGuestMapper;
import com.disney.wdpro.ma.orion.domain.repositories.guest.v2.model.OrionGeniePlusGuests;
import com.disney.wdpro.ma.orion.services.ea.models.response.Guest;
import com.disney.wdpro.ma.orion.services.ea.models.response.GuestResponse;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086B¢\u0006\u0002\u0010\nJJ\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0010\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000f2\u0010\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/v2/mapper/GuestsResponseToOrionGuestsV2Mapper;", "", "guestModelMapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/mapper/OrionGuestServiceModelToOrionGuestMapper;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/guest/mapper/OrionGuestServiceModelToOrionGuestMapper;)V", "invoke", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/v2/model/OrionGeniePlusGuests;", "response", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestResponse;", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mapGuestsToOrionGuests", "primaryGuestId", "", "guests", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Guest;", "notEligibleGuests", "selectionLimit", "", "maxCartLimit", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGuestsResponseToOrionGuestsV2Mapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuestsResponseToOrionGuestsV2Mapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/guest/v2/mapper/GuestsResponseToOrionGuestsV2Mapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n1617#2,9:49\n1869#2:58\n1870#2:60\n1626#2:61\n1617#2,9:62\n1869#2:71\n1870#2:73\n1626#2:74\n1#3:59\n1#3:72\n*S KotlinDebug\n*F\n+ 1 GuestsResponseToOrionGuestsV2Mapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/guest/v2/mapper/GuestsResponseToOrionGuestsV2Mapper\n*L\n33#1:49,9\n33#1:58\n33#1:60\n33#1:61\n36#1:62,9\n36#1:71\n36#1:73\n36#1:74\n33#1:59\n36#1:72\n*E\n"})
public final class GuestsResponseToOrionGuestsV2Mapper {

    @NotNull
    private final OrionGuestServiceModelToOrionGuestMapper guestModelMapper;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.guest.v2.mapper.GuestsResponseToOrionGuestsV2Mapper$mapGuestsToOrionGuests$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.guest.v2.mapper.GuestsResponseToOrionGuestsV2Mapper", f = "GuestsResponseToOrionGuestsV2Mapper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {33, 37}, m = "mapGuestsToOrionGuests", n = {"primaryGuestId", "guests", "notEligibleGuests", "$this$mapNotNull$iv", "$this$mapNotNullTo$iv$iv", "destination$iv$iv", "$this$forEach$iv$iv$iv", "element$iv$iv$iv", "element$iv$iv", "guest", "selectionLimit", "maxCartLimit", "$i$f$mapNotNull", "$i$f$mapNotNullTo", "$i$f$forEach", "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv", "$i$a$-mapNotNull-GuestsResponseToOrionGuestsV2Mapper$mapGuestsToOrionGuests$ineligibleGuests$1", "primaryGuestId", "guests", "notEligibleGuests", "ineligibleGuests", "$this$mapNotNull$iv", "$this$mapNotNullTo$iv$iv", "destination$iv$iv", "$this$forEach$iv$iv$iv", "element$iv$iv$iv", "element$iv$iv", "guest", "selectionLimit", "maxCartLimit", "$i$f$mapNotNull", "$i$f$mapNotNullTo", "$i$f$forEach", "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv", "$i$a$-mapNotNull-GuestsResponseToOrionGuestsV2Mapper$mapGuestsToOrionGuests$eligibleGuests$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GuestsResponseToOrionGuestsV2Mapper.this.mapGuestsToOrionGuests(null, null, null, 0, 0, this);
        }
    }

    @Inject
    public GuestsResponseToOrionGuestsV2Mapper(@NotNull OrionGuestServiceModelToOrionGuestMapper orionGuestServiceModelToOrionGuestMapper) {
        Intrinsics.checkNotNullParameter(orionGuestServiceModelToOrionGuestMapper, "guestModelMapper");
        this.guestModelMapper = orionGuestServiceModelToOrionGuestMapper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:25:0x0152  */
    /* JADX WARN: Code duplicated, block: B:28:0x016a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0152 -> B:26:0x0164). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0214 -> B:13:0x0075). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object mapGuestsToOrionGuests(java.lang.String r19, java.util.List<com.disney.wdpro.ma.orion.services.ea.models.response.Guest> r20, java.util.List<com.disney.wdpro.ma.orion.services.ea.models.response.Guest> r21, int r22, int r23, kotlin.coroutines.Continuation<? super com.disney.wdpro.ma.orion.domain.repositories.guest.v2.model.OrionGeniePlusGuests> r24) {
        /*
            Method dump skipped, instruction units count: 611
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.domain.repositories.guest.v2.mapper.GuestsResponseToOrionGuestsV2Mapper.mapGuestsToOrionGuests(java.lang.String, java.util.List, java.util.List, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull GuestResponse guestResponse, @NotNull Continuation<? super OrionGeniePlusGuests> continuation) {
        String primaryGuestId = guestResponse.getPrimaryGuestId();
        if (primaryGuestId == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        List<Guest> guests = guestResponse.getGuests();
        List<Guest> ineligibleGuests = guestResponse.getIneligibleGuests();
        Integer selectionLimit = guestResponse.getSelectionLimit();
        int iIntValue = selectionLimit != null ? selectionLimit.intValue() : 12;
        Integer maxCartLimit = guestResponse.getMaxCartLimit();
        return mapGuestsToOrionGuests(primaryGuestId, guests, ineligibleGuests, iIntValue, maxCartLimit != null ? maxCartLimit.intValue() : 12, continuation);
    }
}
