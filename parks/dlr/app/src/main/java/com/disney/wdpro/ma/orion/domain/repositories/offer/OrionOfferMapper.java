package com.disney.wdpro.ma.orion.domain.repositories.offer;

import com.disney.wdpro.ma.orion.domain.repositories.guest.mapper.OrionGuestServiceModelToOrionGuestMapper;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.domain.repositories.offer.model.OfferChangeStatusDTO;
import com.disney.wdpro.ma.orion.domain.repositories.offer.model.OfferStatusDTO;
import com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionOffer;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOneClickConfiguration;
import com.disney.wdpro.ma.orion.services.ea.models.response.AppVersions;
import com.disney.wdpro.ma.orion.services.ea.models.response.FeatureToggle;
import com.disney.wdpro.ma.orion.services.ea.models.response.Guest;
import com.disney.wdpro.ma.orion.services.ea.models.response.IndividualOfferResponseV2;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086B¢\u0006\u0002\u0010\fJ \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e*\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0082@¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionOfferMapper;", "", "guestServiceModelToOrionGuestMapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/mapper/OrionGuestServiceModelToOrionGuestMapper;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/guest/mapper/OrionGuestServiceModelToOrionGuestMapper;)V", "invoke", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionOffer;", "offerSet", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/IndividualOfferResponseV2;", "productType", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/IndividualOfferResponseV2;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toSetOfOrionGuestModel", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Guest;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionOfferMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionOfferMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/offer/OrionOfferMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,87:1\n1617#2,9:88\n1869#2:97\n1870#2:99\n1626#2:100\n1#3:98\n*S KotlinDebug\n*F\n+ 1 OrionOfferMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/offer/OrionOfferMapper\n*L\n84#1:88,9\n84#1:97\n84#1:99\n84#1:100\n84#1:98\n*E\n"})
public final class OrionOfferMapper {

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
                iArr3[OrionProductType.INDIVIDUAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[OrionProductType.FLEX.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.offer.OrionOfferMapper$invoke$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.offer.OrionOfferMapper", f = "OrionOfferMapper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {55, 56, 75, 76}, m = "invoke", n = {"offerSet", "productType", "offerFromService", "offerId", "offerChangeStatusDTO", "offerStatusDTO", "date", "startTime", "endTime", "offerSet", "productType", "offerFromService", "offerId", "offerChangeStatusDTO", "offerStatusDTO", "date", "startTime", "endTime", "offerSet", "productType", "offerFromService", "offerId", "offerChangeStatusDTO", "offerStatusDTO", "date", "startTime", "endTime", "offerSet", "productType", "offerFromService", "offerId", "offerChangeStatusDTO", "offerStatusDTO", "date", "startTime", "endTime"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"}, v = 1)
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
            return OrionOfferMapper.this.invoke(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.offer.OrionOfferMapper$toSetOfOrionGuestModel$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.offer.OrionOfferMapper", f = "OrionOfferMapper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {84}, m = "toSetOfOrionGuestModel", n = {"$this$toSetOfOrionGuestModel", "$this$mapNotNull$iv", "$this$mapNotNullTo$iv$iv", "destination$iv$iv", "$this$forEach$iv$iv$iv", "element$iv$iv$iv", "element$iv$iv", "it", "$i$f$mapNotNull", "$i$f$mapNotNullTo", "$i$f$forEach", "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv", "$i$a$-mapNotNull-OrionOfferMapper$toSetOfOrionGuestModel$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2", "I$3", "I$4"}, v = 1)
    static final class C00821 extends ContinuationImpl {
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

        C00821(Continuation<? super C00821> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionOfferMapper.this.toSetOfOrionGuestModel(null, this);
        }
    }

    @Inject
    public OrionOfferMapper(@NotNull OrionGuestServiceModelToOrionGuestMapper orionGuestServiceModelToOrionGuestMapper) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.domain.repositories.offer.OrionOfferMapper.toSetOfOrionGuestModel(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:104:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:106:0x0405  */
    /* JADX WARN: Code duplicated, block: B:108:0x040b  */
    /* JADX WARN: Code duplicated, block: B:67:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:79:0x0396  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:82:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:84:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:86:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:88:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:93:0x03db  */
    /* JADX WARN: Code duplicated, block: B:99:0x03ed  */
    @Nullable
    public final Object invoke(@NotNull IndividualOfferResponseV2 individualOfferResponseV2, @NotNull OrionProductType orionProductType, @NotNull Continuation<? super OrionOffer> continuation) throws IllegalArgumentException {
        AnonymousClass1 anonymousClass1;
        Offer offer;
        String id;
        OfferChangeStatusDTO offerChangeStatusDTO;
        OfferChangeStatusDTO offerChangeStatusDTO2;
        OfferStatusDTO offerStatusDTO;
        LocalDate date;
        LocalTime startTime;
        LocalTime endTime;
        OrionProductType orionProductType2;
        String str;
        LocalTime localTime;
        LocalTime localTime2;
        LocalDate localDate;
        OfferStatusDTO offerStatusDTO2;
        OfferChangeStatusDTO offerChangeStatusDTO3;
        Offer offer2;
        LocalTime localTime3;
        LocalDate localDate2;
        Object setOfOrionGuestModel;
        OrionProductType orionProductType3;
        String str2;
        String str3;
        LocalTime localTime4;
        LocalTime localTime5;
        LocalDate localDate3;
        OfferStatusDTO offerStatusDTO3;
        OfferChangeStatusDTO offerChangeStatusDTO4;
        Set set;
        IndividualOfferResponseV2 individualOfferResponseV3;
        Object setOfOrionGuestModel2;
        IndividualOfferResponseV2 individualOfferResponseV4;
        Set set2;
        Offer offer3;
        LocalTime localTime6;
        OfferStatusDTO offerStatusDTO4;
        OfferChangeStatusDTO offerChangeStatusDTO5;
        LocalTime localTime7;
        LocalDate localDate4;
        String str4;
        Set set3;
        Float pricePer;
        float fFloatValue;
        Float totalPrice;
        float fFloatValue2;
        String displayPricePer;
        String displayTotalPrice;
        FeatureToggle oneClickToggle;
        boolean zBooleanValue;
        FeatureToggle oneClickToggle2;
        String android;
        AppVersions minAppVersions;
        Boolean enabled;
        Set set4;
        Set set5;
        LocalTime localTime8;
        String str5;
        LocalDate localDate5;
        OfferStatusDTO offerStatusDTO5;
        OfferChangeStatusDTO offerChangeStatusDTO6;
        IndividualOfferResponseV2 individualOfferResponseV5 = individualOfferResponseV2;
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
        Object setOfOrionGuestModel3 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(setOfOrionGuestModel3);
            offer = individualOfferResponseV5.getOffer();
            if (offer == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            id = offer.getId();
            if (id == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Offer.ChangeStatus changeStatus = offer.getChangeStatus();
            int i3 = changeStatus == null ? -1 : WhenMappings.$EnumSwitchMapping$0[changeStatus.ordinal()];
            if (i3 == 1) {
                offerChangeStatusDTO = OfferChangeStatusDTO.CHANGED;
            } else if (i3 != 2) {
                offerChangeStatusDTO = i3 != 3 ? OfferChangeStatusDTO.NONE : OfferChangeStatusDTO.NONE;
            } else {
                offerChangeStatusDTO = OfferChangeStatusDTO.PARK_HOPPING;
            }
            offerChangeStatusDTO2 = offerChangeStatusDTO;
            Offer.Status status = offer.getStatus();
            int i4 = status != null ? WhenMappings.$EnumSwitchMapping$1[status.ordinal()] : -1;
            OfferStatusDTO offerStatusDTO6 = (i4 == 1 || i4 != 2) ? OfferStatusDTO.ACTIVE : OfferStatusDTO.DELETED;
            offerStatusDTO = offerStatusDTO6;
            date = offer.getDate();
            if (date == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            startTime = offer.getStartTime();
            if (startTime == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            endTime = offer.getEndTime();
            if (endTime == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            int i5 = WhenMappings.$EnumSwitchMapping$2[orionProductType.ordinal()];
            if (i5 == 1) {
                List<Guest> eligibleGuests = individualOfferResponseV5.getEligibleGuests();
                anonymousClass1.L$0 = individualOfferResponseV5;
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(orionProductType);
                anonymousClass1.L$2 = offer;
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
                Object setOfOrionGuestModel4 = toSetOfOrionGuestModel(eligibleGuests, anonymousClass1);
                if (setOfOrionGuestModel4 != coroutine_suspended) {
                    orionProductType2 = orionProductType;
                    str = id;
                    localTime = endTime;
                    localTime2 = startTime;
                    localDate = date;
                    offerStatusDTO2 = offerStatusDTO;
                    offerChangeStatusDTO3 = offerChangeStatusDTO2;
                    offer2 = offer;
                    setOfOrionGuestModel3 = setOfOrionGuestModel4;
                    localTime3 = localTime;
                    localDate2 = localDate;
                    set = (Set) setOfOrionGuestModel3;
                    String str6 = id;
                    List<Guest> ineligibleGuests = individualOfferResponseV5.getIneligibleGuests();
                    anonymousClass1.L$0 = individualOfferResponseV5;
                    individualOfferResponseV3 = individualOfferResponseV5;
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(orionProductType2);
                    anonymousClass1.L$2 = offer2;
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(str6);
                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(offerChangeStatusDTO3);
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(offerStatusDTO2);
                    anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(localDate);
                    anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(localTime2);
                    anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(localTime3);
                    anonymousClass1.L$9 = str;
                    anonymousClass1.L$10 = localDate2;
                    anonymousClass1.L$11 = startTime;
                    anonymousClass1.L$12 = localTime;
                    anonymousClass1.L$13 = offerChangeStatusDTO2;
                    anonymousClass1.L$14 = offerStatusDTO;
                    anonymousClass1.L$15 = set;
                    anonymousClass1.label = 2;
                    setOfOrionGuestModel2 = toSetOfOrionGuestModel(ineligibleGuests, anonymousClass1);
                    if (setOfOrionGuestModel2 != coroutine_suspended) {
                        individualOfferResponseV4 = individualOfferResponseV3;
                        set2 = set;
                        offer3 = offer2;
                        localTime6 = startTime;
                        offerStatusDTO4 = offerStatusDTO;
                        offerChangeStatusDTO5 = offerChangeStatusDTO2;
                        setOfOrionGuestModel3 = setOfOrionGuestModel2;
                        localTime7 = localTime;
                        localDate4 = localDate2;
                        str4 = str;
                        set3 = (Set) setOfOrionGuestModel3;
                        pricePer = offer3.getPricePer();
                        if (pricePer != null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        fFloatValue = pricePer.floatValue();
                        totalPrice = offer3.getTotalPrice();
                        if (totalPrice != null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        fFloatValue2 = totalPrice.floatValue();
                        displayPricePer = offer3.getDisplayPricePer();
                        if (displayPricePer != null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        displayTotalPrice = offer3.getDisplayTotalPrice();
                        if (displayTotalPrice != null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        oneClickToggle = individualOfferResponseV4.getOneClickToggle();
                        if (oneClickToggle != null) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = false;
                        }
                        oneClickToggle2 = individualOfferResponseV4.getOneClickToggle();
                        if (oneClickToggle2 != null) {
                            android = null;
                        } else {
                            android = null;
                        }
                        return new OrionOffer.OrionSinglePurchaseOffer(str4, localDate4, localTime6, localTime7, offerChangeStatusDTO5, offerStatusDTO4, set2, set3, fFloatValue, fFloatValue2, displayPricePer, displayTotalPrice, new OrionOneClickConfiguration(zBooleanValue, android));
                    }
                }
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("Create Offer not supported for type " + orionProductType);
                }
                List<Guest> eligibleGuests2 = individualOfferResponseV5.getEligibleGuests();
                anonymousClass1.L$0 = individualOfferResponseV5;
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(orionProductType);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(offer);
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
                anonymousClass1.label = 3;
                setOfOrionGuestModel = toSetOfOrionGuestModel(eligibleGuests2, anonymousClass1);
                if (setOfOrionGuestModel != coroutine_suspended) {
                    orionProductType3 = orionProductType;
                    str2 = id;
                    str3 = str2;
                    localTime4 = endTime;
                    localTime5 = startTime;
                    localDate3 = date;
                    offerStatusDTO3 = offerStatusDTO;
                    offerChangeStatusDTO4 = offerChangeStatusDTO2;
                    set4 = (Set) setOfOrionGuestModel;
                    IndividualOfferResponseV2 individualOfferResponseV6 = individualOfferResponseV5;
                    List<Guest> ineligibleGuests2 = individualOfferResponseV6.getIneligibleGuests();
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(individualOfferResponseV6);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(orionProductType3);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(offer);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(offerChangeStatusDTO4);
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(offerStatusDTO3);
                    anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(localDate3);
                    anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(startTime);
                    anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(endTime);
                    anonymousClass1.L$9 = str3;
                    anonymousClass1.L$10 = date;
                    anonymousClass1.L$11 = localTime5;
                    anonymousClass1.L$12 = localTime4;
                    anonymousClass1.L$13 = offerChangeStatusDTO2;
                    anonymousClass1.L$14 = offerStatusDTO;
                    anonymousClass1.L$15 = set4;
                    anonymousClass1.label = 4;
                    setOfOrionGuestModel3 = toSetOfOrionGuestModel(ineligibleGuests2, anonymousClass1);
                    if (setOfOrionGuestModel3 != coroutine_suspended) {
                        set5 = set4;
                        localTime8 = localTime4;
                        str5 = str3;
                        localDate5 = date;
                        offerStatusDTO5 = offerStatusDTO;
                        offerChangeStatusDTO6 = offerChangeStatusDTO2;
                        return new OrionOffer.OrionFlexBookingOffer(str5, localDate5, localTime5, localTime8, offerChangeStatusDTO6, offerStatusDTO5, set5, (Set) setOfOrionGuestModel3);
                    }
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            OfferStatusDTO offerStatusDTO7 = (OfferStatusDTO) anonymousClass1.L$14;
            OfferChangeStatusDTO offerChangeStatusDTO7 = (OfferChangeStatusDTO) anonymousClass1.L$13;
            LocalTime localTime9 = (LocalTime) anonymousClass1.L$12;
            LocalTime localTime10 = (LocalTime) anonymousClass1.L$11;
            LocalDate localDate6 = (LocalDate) anonymousClass1.L$10;
            String str7 = (String) anonymousClass1.L$9;
            LocalTime localTime11 = (LocalTime) anonymousClass1.L$8;
            LocalTime localTime12 = (LocalTime) anonymousClass1.L$7;
            LocalDate localDate7 = (LocalDate) anonymousClass1.L$6;
            OfferStatusDTO offerStatusDTO8 = (OfferStatusDTO) anonymousClass1.L$5;
            OfferChangeStatusDTO offerChangeStatusDTO8 = (OfferChangeStatusDTO) anonymousClass1.L$4;
            String str8 = (String) anonymousClass1.L$3;
            Offer offer4 = (Offer) anonymousClass1.L$2;
            orionProductType2 = (OrionProductType) anonymousClass1.L$1;
            individualOfferResponseV5 = (IndividualOfferResponseV2) anonymousClass1.L$0;
            ResultKt.throwOnFailure(setOfOrionGuestModel3);
            localTime2 = localTime12;
            localDate = localDate7;
            offerStatusDTO2 = offerStatusDTO8;
            offerStatusDTO = offerStatusDTO7;
            offerChangeStatusDTO2 = offerChangeStatusDTO7;
            localTime = localTime9;
            localTime3 = localTime11;
            id = str8;
            startTime = localTime10;
            localDate2 = localDate6;
            offerChangeStatusDTO3 = offerChangeStatusDTO8;
            str = str7;
            offer2 = offer4;
            set = (Set) setOfOrionGuestModel3;
            String str9 = id;
            List<Guest> ineligibleGuests3 = individualOfferResponseV5.getIneligibleGuests();
            anonymousClass1.L$0 = individualOfferResponseV5;
            individualOfferResponseV3 = individualOfferResponseV5;
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(orionProductType2);
            anonymousClass1.L$2 = offer2;
            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(str9);
            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(offerChangeStatusDTO3);
            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(offerStatusDTO2);
            anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(localDate);
            anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(localTime2);
            anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(localTime3);
            anonymousClass1.L$9 = str;
            anonymousClass1.L$10 = localDate2;
            anonymousClass1.L$11 = startTime;
            anonymousClass1.L$12 = localTime;
            anonymousClass1.L$13 = offerChangeStatusDTO2;
            anonymousClass1.L$14 = offerStatusDTO;
            anonymousClass1.L$15 = set;
            anonymousClass1.label = 2;
            setOfOrionGuestModel2 = toSetOfOrionGuestModel(ineligibleGuests3, anonymousClass1);
            if (setOfOrionGuestModel2 != coroutine_suspended) {
                individualOfferResponseV4 = individualOfferResponseV3;
                set2 = set;
                offer3 = offer2;
                localTime6 = startTime;
                offerStatusDTO4 = offerStatusDTO;
                offerChangeStatusDTO5 = offerChangeStatusDTO2;
                setOfOrionGuestModel3 = setOfOrionGuestModel2;
            }
            return coroutine_suspended;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                OfferStatusDTO offerStatusDTO9 = (OfferStatusDTO) anonymousClass1.L$14;
                OfferChangeStatusDTO offerChangeStatusDTO9 = (OfferChangeStatusDTO) anonymousClass1.L$13;
                localTime4 = (LocalTime) anonymousClass1.L$12;
                LocalTime localTime13 = (LocalTime) anonymousClass1.L$11;
                LocalDate localDate8 = (LocalDate) anonymousClass1.L$10;
                str3 = (String) anonymousClass1.L$9;
                endTime = (LocalTime) anonymousClass1.L$8;
                startTime = (LocalTime) anonymousClass1.L$7;
                LocalDate localDate9 = (LocalDate) anonymousClass1.L$6;
                OfferStatusDTO offerStatusDTO10 = (OfferStatusDTO) anonymousClass1.L$5;
                OfferChangeStatusDTO offerChangeStatusDTO10 = (OfferChangeStatusDTO) anonymousClass1.L$4;
                String str10 = (String) anonymousClass1.L$3;
                Offer offer5 = (Offer) anonymousClass1.L$2;
                orionProductType3 = (OrionProductType) anonymousClass1.L$1;
                individualOfferResponseV5 = (IndividualOfferResponseV2) anonymousClass1.L$0;
                ResultKt.throwOnFailure(setOfOrionGuestModel3);
                str2 = str10;
                localTime5 = localTime13;
                date = localDate8;
                localDate3 = localDate9;
                offerStatusDTO3 = offerStatusDTO10;
                offerChangeStatusDTO4 = offerChangeStatusDTO10;
                offerStatusDTO = offerStatusDTO9;
                offerChangeStatusDTO2 = offerChangeStatusDTO9;
                setOfOrionGuestModel = setOfOrionGuestModel3;
                offer = offer5;
                set4 = (Set) setOfOrionGuestModel;
                IndividualOfferResponseV2 individualOfferResponseV7 = individualOfferResponseV5;
                List<Guest> ineligibleGuests4 = individualOfferResponseV7.getIneligibleGuests();
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(individualOfferResponseV7);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(orionProductType3);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(offer);
                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(offerChangeStatusDTO4);
                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(offerStatusDTO3);
                anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(localDate3);
                anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(startTime);
                anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(endTime);
                anonymousClass1.L$9 = str3;
                anonymousClass1.L$10 = date;
                anonymousClass1.L$11 = localTime5;
                anonymousClass1.L$12 = localTime4;
                anonymousClass1.L$13 = offerChangeStatusDTO2;
                anonymousClass1.L$14 = offerStatusDTO;
                anonymousClass1.L$15 = set4;
                anonymousClass1.label = 4;
                setOfOrionGuestModel3 = toSetOfOrionGuestModel(ineligibleGuests4, anonymousClass1);
                if (setOfOrionGuestModel3 != coroutine_suspended) {
                    set5 = set4;
                    localTime8 = localTime4;
                    str5 = str3;
                    localDate5 = date;
                    offerStatusDTO5 = offerStatusDTO;
                    offerChangeStatusDTO6 = offerChangeStatusDTO2;
                }
                return coroutine_suspended;
            }
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Set set6 = (Set) anonymousClass1.L$15;
            OfferStatusDTO offerStatusDTO11 = (OfferStatusDTO) anonymousClass1.L$14;
            OfferChangeStatusDTO offerChangeStatusDTO11 = (OfferChangeStatusDTO) anonymousClass1.L$13;
            LocalTime localTime14 = (LocalTime) anonymousClass1.L$12;
            localTime5 = (LocalTime) anonymousClass1.L$11;
            LocalDate localDate10 = (LocalDate) anonymousClass1.L$10;
            String str11 = (String) anonymousClass1.L$9;
            ResultKt.throwOnFailure(setOfOrionGuestModel3);
            set5 = set6;
            offerStatusDTO5 = offerStatusDTO11;
            offerChangeStatusDTO6 = offerChangeStatusDTO11;
            localTime8 = localTime14;
            localDate5 = localDate10;
            str5 = str11;
            return new OrionOffer.OrionFlexBookingOffer(str5, localDate5, localTime5, localTime8, offerChangeStatusDTO6, offerStatusDTO5, set5, (Set) setOfOrionGuestModel3);
        }
        Set set7 = (Set) anonymousClass1.L$15;
        OfferStatusDTO offerStatusDTO12 = (OfferStatusDTO) anonymousClass1.L$14;
        OfferChangeStatusDTO offerChangeStatusDTO12 = (OfferChangeStatusDTO) anonymousClass1.L$13;
        localTime = (LocalTime) anonymousClass1.L$12;
        LocalTime localTime15 = (LocalTime) anonymousClass1.L$11;
        localDate2 = (LocalDate) anonymousClass1.L$10;
        str = (String) anonymousClass1.L$9;
        offer3 = (Offer) anonymousClass1.L$2;
        individualOfferResponseV4 = (IndividualOfferResponseV2) anonymousClass1.L$0;
        ResultKt.throwOnFailure(setOfOrionGuestModel3);
        set2 = set7;
        offerStatusDTO4 = offerStatusDTO12;
        offerChangeStatusDTO5 = offerChangeStatusDTO12;
        localTime6 = localTime15;
        localTime7 = localTime;
        localDate4 = localDate2;
        str4 = str;
        set3 = (Set) setOfOrionGuestModel3;
        pricePer = offer3.getPricePer();
        if (pricePer != null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        fFloatValue = pricePer.floatValue();
        totalPrice = offer3.getTotalPrice();
        if (totalPrice != null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        fFloatValue2 = totalPrice.floatValue();
        displayPricePer = offer3.getDisplayPricePer();
        if (displayPricePer != null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        displayTotalPrice = offer3.getDisplayTotalPrice();
        if (displayTotalPrice != null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        oneClickToggle = individualOfferResponseV4.getOneClickToggle();
        if (oneClickToggle != null || (enabled = oneClickToggle.getEnabled()) == null) {
            zBooleanValue = false;
        } else {
            zBooleanValue = enabled.booleanValue();
        }
        oneClickToggle2 = individualOfferResponseV4.getOneClickToggle();
        if (oneClickToggle2 != null || (minAppVersions = oneClickToggle2.getMinAppVersions()) == null) {
            android = null;
        } else {
            android = minAppVersions.getAndroid();
        }
        return new OrionOffer.OrionSinglePurchaseOffer(str4, localDate4, localTime6, localTime7, offerChangeStatusDTO5, offerStatusDTO4, set2, set3, fFloatValue, fFloatValue2, displayPricePer, displayTotalPrice, new OrionOneClickConfiguration(zBooleanValue, android));
    }
}
