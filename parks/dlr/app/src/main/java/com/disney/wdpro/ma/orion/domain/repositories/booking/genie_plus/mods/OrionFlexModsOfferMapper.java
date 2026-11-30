package com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods;

import com.disney.wdpro.ma.orion.domain.repositories.guest.mapper.OrionGuestServiceModelToOrionGuestMapper;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.domain.repositories.offer.model.OfferChangeStatusDTO;
import com.disney.wdpro.ma.orion.domain.repositories.offer.model.OfferStatusDTO;
import com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionModificationOffer;
import com.disney.wdpro.ma.orion.services.ea.models.response.Guest;
import com.disney.wdpro.ma.orion.services.ea.models.response.ModificationOfferResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.Offer;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086B¢\u0006\u0002\u0010\fJ \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e*\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0082@¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsOfferMapper;", "", "guestServiceModelToOrionGuestMapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/mapper/OrionGuestServiceModelToOrionGuestMapper;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/guest/mapper/OrionGuestServiceModelToOrionGuestMapper;)V", "invoke", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionModificationOffer;", "offerSet", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/ModificationOfferResponse;", "productType", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/ModificationOfferResponse;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toSetOfOrionGuestModel", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Guest;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexModsOfferMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsOfferMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsOfferMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,63:1\n1617#2,9:64\n1869#2:73\n1870#2:75\n1626#2:76\n1#3:74\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsOfferMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsOfferMapper\n*L\n60#1:64,9\n60#1:73\n60#1:75\n60#1:76\n60#1:74\n*E\n"})
public final class OrionFlexModsOfferMapper {

    @NotNull
    private final OrionGuestServiceModelToOrionGuestMapper guestServiceModelToOrionGuestMapper;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[Offer.ChangeStatus.values().length];
            try {
                iArr[Offer.ChangeStatus.CHANGED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Offer.ChangeStatus.PARK_HOPPING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Offer.ChangeStatus.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Offer.Status.values().length];
            try {
                iArr2[Offer.Status.ACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Offer.Status.DELETED.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[OrionProductType.values().length];
            try {
                iArr3[OrionProductType.FLEX.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionFlexModsOfferMapper$invoke$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionFlexModsOfferMapper", f = "OrionFlexModsOfferMapper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {51, 52}, m = "invoke", n = {"offerSet", "productType", "offerFromService", "offerId", "offerChangeStatusDTO", "offerStatusDTO", "date", "startTime", "endTime", "offerSet", "productType", "offerFromService", "offerId", "offerChangeStatusDTO", "offerStatusDTO", "date", "startTime", "endTime"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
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
            return OrionFlexModsOfferMapper.this.invoke(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionFlexModsOfferMapper$toSetOfOrionGuestModel$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionFlexModsOfferMapper", f = "OrionFlexModsOfferMapper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {60}, m = "toSetOfOrionGuestModel", n = {"$this$toSetOfOrionGuestModel", "$this$mapNotNull$iv", "$this$mapNotNullTo$iv$iv", "destination$iv$iv", "$this$forEach$iv$iv$iv", "element$iv$iv$iv", "element$iv$iv", "it", "$i$f$mapNotNull", "$i$f$mapNotNullTo", "$i$f$forEach", "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv", "$i$a$-mapNotNull-OrionFlexModsOfferMapper$toSetOfOrionGuestModel$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2", "I$3", "I$4"}, v = 1)
    static final class C00751 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        C00751(Continuation<? super C00751> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionFlexModsOfferMapper.this.toSetOfOrionGuestModel(null, this);
        }
    }

    @Inject
    public OrionFlexModsOfferMapper(@NotNull OrionGuestServiceModelToOrionGuestMapper orionGuestServiceModelToOrionGuestMapper) {
        Intrinsics.checkNotNullParameter(orionGuestServiceModelToOrionGuestMapper, "guestServiceModelToOrionGuestMapper");
        this.guestServiceModelToOrionGuestMapper = orionGuestServiceModelToOrionGuestMapper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x0080  */
    /* JADX WARN: Code duplicated, block: B:21:0x00cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00cc -> B:23:0x00d3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object toSetOfOrionGuestModel(java.util.List<com.disney.wdpro.ma.orion.services.ea.models.response.Guest> r18, kotlin.coroutines.Continuation<? super java.util.Set<com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel>> r19) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionFlexModsOfferMapper.toSetOfOrionGuestModel(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Nullable
    public final Object invoke(@NotNull ModificationOfferResponse modificationOfferResponse, @NotNull OrionProductType orionProductType, @NotNull Continuation<? super OrionModificationOffer> continuation) throws IllegalArgumentException {
        AnonymousClass1 anonymousClass1;
        OfferChangeStatusDTO offerChangeStatusDTO;
        OfferChangeStatusDTO offerChangeStatusDTO2;
        OfferStatusDTO offerStatusDTO;
        LocalDate date;
        LocalTime startTime;
        LocalTime endTime;
        Object obj;
        String str;
        String str2;
        ModificationOfferResponse modificationOfferResponse2;
        LocalTime localTime;
        LocalTime localTime2;
        LocalDate localDate;
        OfferStatusDTO offerStatusDTO2;
        OfferChangeStatusDTO offerChangeStatusDTO3;
        Offer offer;
        Set set;
        LocalTime localTime3;
        LocalTime localTime4;
        LocalDate localDate2;
        OfferStatusDTO offerStatusDTO3;
        OfferChangeStatusDTO offerChangeStatusDTO4;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj2 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                OfferStatusDTO offerStatusDTO4 = (OfferStatusDTO) anonymousClass1.L$14;
                OfferChangeStatusDTO offerChangeStatusDTO5 = (OfferChangeStatusDTO) anonymousClass1.L$13;
                localTime = (LocalTime) anonymousClass1.L$12;
                LocalTime localTime5 = (LocalTime) anonymousClass1.L$11;
                LocalDate localDate3 = (LocalDate) anonymousClass1.L$10;
                String str3 = (String) anonymousClass1.L$9;
                endTime = (LocalTime) anonymousClass1.L$8;
                LocalTime localTime6 = (LocalTime) anonymousClass1.L$7;
                LocalDate localDate4 = (LocalDate) anonymousClass1.L$6;
                OfferStatusDTO offerStatusDTO5 = (OfferStatusDTO) anonymousClass1.L$5;
                OfferChangeStatusDTO offerChangeStatusDTO6 = (OfferChangeStatusDTO) anonymousClass1.L$4;
                String str4 = (String) anonymousClass1.L$3;
                obj = obj2;
                Offer offer2 = (Offer) anonymousClass1.L$2;
                orionProductType = (OrionProductType) anonymousClass1.L$1;
                ModificationOfferResponse modificationOfferResponse3 = (ModificationOfferResponse) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                startTime = localTime5;
                str2 = str3;
                localDate = localDate4;
                date = localDate3;
                localTime2 = localTime6;
                offerStatusDTO2 = offerStatusDTO5;
                offerChangeStatusDTO3 = offerChangeStatusDTO6;
                offerStatusDTO = offerStatusDTO4;
                offerChangeStatusDTO2 = offerChangeStatusDTO5;
                str = str4;
                offer = offer2;
                modificationOfferResponse2 = modificationOfferResponse3;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Set set2 = (Set) anonymousClass1.L$15;
                OfferStatusDTO offerStatusDTO6 = (OfferStatusDTO) anonymousClass1.L$14;
                OfferChangeStatusDTO offerChangeStatusDTO7 = (OfferChangeStatusDTO) anonymousClass1.L$13;
                LocalTime localTime7 = (LocalTime) anonymousClass1.L$12;
                LocalTime localTime8 = (LocalTime) anonymousClass1.L$11;
                LocalDate localDate5 = (LocalDate) anonymousClass1.L$10;
                str2 = (String) anonymousClass1.L$9;
                ResultKt.throwOnFailure(obj2);
                set = set2;
                offerStatusDTO3 = offerStatusDTO6;
                offerChangeStatusDTO4 = offerChangeStatusDTO7;
                localTime3 = localTime7;
                localTime4 = localTime8;
                localDate2 = localDate5;
            }
            return new OrionModificationOffer.OrionFlexModificationOffer(str2, localDate2, localTime4, localTime3, offerChangeStatusDTO4, offerStatusDTO3, set, (Set) obj2);
        }
        ResultKt.throwOnFailure(obj2);
        Offer offer3 = modificationOfferResponse.getOffer();
        if (offer3 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String id = offer3.getId();
        if (id == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Offer.ChangeStatus changeStatus = offer3.getChangeStatus();
        int i3 = changeStatus == null ? -1 : WhenMappings.$EnumSwitchMapping$0[changeStatus.ordinal()];
        if (i3 == 1) {
            offerChangeStatusDTO = OfferChangeStatusDTO.CHANGED;
        } else if (i3 != 2) {
            offerChangeStatusDTO = i3 != 3 ? OfferChangeStatusDTO.NONE : OfferChangeStatusDTO.NONE;
        } else {
            offerChangeStatusDTO = OfferChangeStatusDTO.PARK_HOPPING;
        }
        offerChangeStatusDTO2 = offerChangeStatusDTO;
        Offer.Status status = offer3.getStatus();
        int i4 = status != null ? WhenMappings.$EnumSwitchMapping$1[status.ordinal()] : -1;
        OfferStatusDTO offerStatusDTO7 = (i4 == 1 || i4 != 2) ? OfferStatusDTO.ACTIVE : OfferStatusDTO.DELETED;
        offerStatusDTO = offerStatusDTO7;
        date = offer3.getDate();
        if (date == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        startTime = offer3.getStartTime();
        if (startTime == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        endTime = offer3.getEndTime();
        if (endTime == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        if (WhenMappings.$EnumSwitchMapping$2[orionProductType.ordinal()] != 1) {
            throw new IllegalStateException("Create Offer not supported for type " + orionProductType);
        }
        List<Guest> eligibleGuests = modificationOfferResponse.getEligibleGuests();
        anonymousClass1.L$0 = modificationOfferResponse;
        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(orionProductType);
        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(offer3);
        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(id);
        anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(offerChangeStatusDTO2);
        anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(offerStatusDTO);
        anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(date);
        anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(startTime);
        anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(endTime);
        anonymousClass1.L$9 = id;
        anonymousClass1.L$10 = date;
        anonymousClass1.L$11 = startTime;
        anonymousClass1.L$12 = endTime;
        anonymousClass1.L$13 = offerChangeStatusDTO2;
        anonymousClass1.L$14 = offerStatusDTO;
        anonymousClass1.label = 1;
        Object setOfOrionGuestModel = toSetOfOrionGuestModel(eligibleGuests, anonymousClass1);
        if (setOfOrionGuestModel != coroutine_suspended) {
            obj = setOfOrionGuestModel;
            str = id;
            str2 = str;
            modificationOfferResponse2 = modificationOfferResponse;
            localTime = endTime;
            localTime2 = startTime;
            localDate = date;
            offerStatusDTO2 = offerStatusDTO;
            offerChangeStatusDTO3 = offerChangeStatusDTO2;
            offer = offer3;
        }
        return coroutine_suspended;
        OrionProductType orionProductType2 = orionProductType;
        Set set3 = (Set) obj;
        List<Guest> ineligibleGuests = modificationOfferResponse2.getIneligibleGuests();
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(modificationOfferResponse2);
        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(orionProductType2);
        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(offer);
        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(str);
        anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(offerChangeStatusDTO3);
        anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(offerStatusDTO2);
        anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(localDate);
        anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(localTime2);
        anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(endTime);
        anonymousClass1.L$9 = str2;
        anonymousClass1.L$10 = date;
        anonymousClass1.L$11 = startTime;
        anonymousClass1.L$12 = localTime;
        anonymousClass1.L$13 = offerChangeStatusDTO2;
        anonymousClass1.L$14 = offerStatusDTO;
        anonymousClass1.L$15 = set3;
        anonymousClass1.label = 2;
        Object setOfOrionGuestModel2 = toSetOfOrionGuestModel(ineligibleGuests, anonymousClass1);
        if (setOfOrionGuestModel2 != coroutine_suspended) {
            set = set3;
            localTime3 = localTime;
            localTime4 = startTime;
            localDate2 = date;
            offerStatusDTO3 = offerStatusDTO;
            offerChangeStatusDTO4 = offerChangeStatusDTO2;
            obj2 = setOfOrionGuestModel2;
            return new OrionModificationOffer.OrionFlexModificationOffer(str2, localDate2, localTime4, localTime3, offerChangeStatusDTO4, offerStatusDTO3, set, (Set) obj2);
        }
        return coroutine_suspended;
    }
}
