package com.disney.wdpro.ma.orion.domain.repositories.guest;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.domain.repositories.guest.cache.OrionGuestsCache;
import com.disney.wdpro.ma.orion.domain.repositories.guest.mapper.MAEntitlementGuestDetailsToDomainGuestModelMapper;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuests;
import com.disney.wdpro.ma.orion.domain.repositories.guest.service.OrionGuestService;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionUserEligibility;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardItineraryCacheProvider;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardItineraryCacheProviderImpl;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementGuestDetails;
import com.disney.wdpro.ma.support.itinerary.cache.MAItinerary;
import com.disney.wdpro.my_plans_ui.NewRelicUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wo0.a;
import wo0.g;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ(\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0013\u0010\u0014JP\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJX\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u00122\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0082@¢\u0006\u0004\b \u0010!Jb\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001a2\b\u0010#\u001a\u0004\u0018\u00010\u000eH\u0096@¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010)R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/OrionGuestsRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/OrionGuestsRepository;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authManager", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/service/OrionGuestService;", "guestService", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/cache/OrionGuestsCache;", "guestsCache", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardItineraryCacheProviderImpl;", "itineraryCache", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/mapper/MAEntitlementGuestDetailsToDomainGuestModelMapper;", "itinGuestMapper", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/ma/orion/domain/repositories/guest/service/OrionGuestService;Lcom/disney/wdpro/ma/orion/domain/repositories/guest/cache/OrionGuestsCache;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardItineraryCacheProviderImpl;Lcom/disney/wdpro/ma/orion/domain/repositories/guest/mapper/MAEntitlementGuestDetailsToDomainGuestModelMapper;)V", "", "facilityId", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuests;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getGuestsFromItinCache", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "experienceId", "parkId", "productId", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "productType", "", "forceCacheUpdate", "getGuestsFromService", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cacheKey", NewRelicUtils.AttributeName.ATTRIBUTE_SWID, "callServiceAndRefreshCache", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "useItineraryCache", "originalFacilityId", "getGuests", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/lang/String;ZZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/service/OrionGuestService;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/cache/OrionGuestsCache;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardItineraryCacheProviderImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/mapper/MAEntitlementGuestDetailsToDomainGuestModelMapper;", "Lwo0/a;", "mutex", "Lwo0/a;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGuestsRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGuestsRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/guest/OrionGuestsRepositoryImpl\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,165:1\n116#2,11:166\n1563#3:177\n1634#3,3:178\n1#4:181\n*S KotlinDebug\n*F\n+ 1 OrionGuestsRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/guest/OrionGuestsRepositoryImpl\n*L\n54#1:166,11\n93#1:177\n93#1:178,3\n*E\n"})
public final class OrionGuestsRepositoryImpl implements OrionGuestsRepository {

    @NotNull
    private final AuthenticationManager authManager;

    @NotNull
    private final OrionGuestService guestService;

    @NotNull
    private final OrionGuestsCache guestsCache;

    @NotNull
    private final MAEntitlementGuestDetailsToDomainGuestModelMapper itinGuestMapper;

    @NotNull
    private final OrionTipBoardItineraryCacheProviderImpl itineraryCache;

    @NotNull
    private final a mutex;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepositoryImpl$callServiceAndRefreshCache$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepositoryImpl", f = "OrionGuestsRepository.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {160, 161}, m = "callServiceAndRefreshCache", n = {"cacheKey", NewRelicUtils.AttributeName.ATTRIBUTE_SWID, "parkId", "productId", "productType", "experienceId", "cacheKey", NewRelicUtils.AttributeName.ATTRIBUTE_SWID, "parkId", "productId", "productType", "experienceId", "guestsResult", "it", "$i$a$-also-OrionGuestsRepositoryImpl$callServiceAndRefreshCache$2", "$i$a$-let-OrionGuestsRepositoryImpl$callServiceAndRefreshCache$2$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$8", "I$0", "I$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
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

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionGuestsRepositoryImpl.this.callServiceAndRefreshCache(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepositoryImpl$getGuests$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepositoryImpl", f = "OrionGuestsRepository.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {171, 56}, m = "getGuests", n = {"parkId", "productId", "productType", "experienceId", "originalFacilityId", "$this$withLock_u24default$iv", "forceCacheUpdate", "useItineraryCache", "$i$f$withLock", "parkId", "productId", "productType", "experienceId", "originalFacilityId", "$this$withLock_u24default$iv", "forceCacheUpdate", "useItineraryCache", "$i$f$withLock", "$i$a$-withLock$default-OrionGuestsRepositoryImpl$getGuests$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "I$0", "I$1"}, v = 1)
    static final class C01211 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        C01211(Continuation<? super C01211> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionGuestsRepositoryImpl.this.getGuests(null, null, null, null, false, false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepositoryImpl$getGuestsFromItinCache$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepositoryImpl", f = "OrionGuestsRepository.kt", i = {0, 0, 0}, l = {83}, m = "getGuestsFromItinCache", n = {"facilityId", "userSwid", "$i$a$-let-OrionGuestsRepositoryImpl$getGuestsFromItinCache$2"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    static final class C01221 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01221(Continuation<? super C01221> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionGuestsRepositoryImpl.this.getGuestsFromItinCache(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepositoryImpl$getGuestsFromService$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepositoryImpl", f = "OrionGuestsRepository.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {141, 145, 148}, m = "getGuestsFromService", n = {"experienceId", "parkId", "productId", "productType", "userSwid", "sanitizedExperience", "sanitizedParkId", "cacheKey", "forceCacheUpdate", "experienceId", "parkId", "productId", "productType", "userSwid", "sanitizedExperience", "sanitizedParkId", "cacheKey", "cacheValue", "forceCacheUpdate", "experienceId", "parkId", "productId", "productType", "userSwid", "sanitizedExperience", "sanitizedParkId", "cacheKey", "forceCacheUpdate"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0"}, v = 1)
    static final class C01231 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C01231(Continuation<? super C01231> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionGuestsRepositoryImpl.this.getGuestsFromService(null, null, null, null, false, this);
        }
    }

    @Inject
    public OrionGuestsRepositoryImpl(@NotNull AuthenticationManager authenticationManager, @NotNull OrionGuestService orionGuestService, @NotNull OrionGuestsCache orionGuestsCache, @NotNull OrionTipBoardItineraryCacheProviderImpl orionTipBoardItineraryCacheProviderImpl, @NotNull MAEntitlementGuestDetailsToDomainGuestModelMapper mAEntitlementGuestDetailsToDomainGuestModelMapper) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authManager");
        Intrinsics.checkNotNullParameter(orionGuestService, "guestService");
        Intrinsics.checkNotNullParameter(orionGuestsCache, "guestsCache");
        Intrinsics.checkNotNullParameter(orionTipBoardItineraryCacheProviderImpl, "itineraryCache");
        Intrinsics.checkNotNullParameter(mAEntitlementGuestDetailsToDomainGuestModelMapper, "itinGuestMapper");
        this.authManager = authenticationManager;
        this.guestService = orionGuestService;
        this.guestsCache = orionGuestsCache;
        this.itineraryCache = orionTipBoardItineraryCacheProviderImpl;
        this.itinGuestMapper = mAEntitlementGuestDetailsToDomainGuestModelMapper;
        this.mutex = g.b(false, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object callServiceAndRefreshCache(String str, String str2, String str3, String str4, OrionProductType orionProductType, String str5, Continuation<? super Result<OrionGuests>> continuation) {
        AnonymousClass1 anonymousClass1;
        String str6;
        String str7;
        String str8;
        OrionProductType orionProductType2;
        Object obj;
        String str9;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj2 = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            OrionGuestService orionGuestService = this.guestService;
            anonymousClass2.L$0 = str;
            anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(str3);
            anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(str4);
            anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(orionProductType);
            anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(str5);
            anonymousClass2.label = 1;
            Object guests = orionGuestService.getGuests(str2, str3, str4, orionProductType, str5, anonymousClass2);
            if (guests != coroutine_suspended) {
                str6 = str2;
                str7 = str3;
                str8 = str4;
                orionProductType2 = orionProductType;
                obj = guests;
                str9 = str5;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = anonymousClass2.L$6;
            ResultKt.throwOnFailure(obj2);
            return obj3;
        }
        String str10 = (String) anonymousClass2.L$5;
        orionProductType2 = (OrionProductType) anonymousClass2.L$4;
        str8 = (String) anonymousClass2.L$3;
        str7 = (String) anonymousClass2.L$2;
        str6 = (String) anonymousClass2.L$1;
        String str11 = (String) anonymousClass2.L$0;
        ResultKt.throwOnFailure(obj2);
        str9 = str10;
        str = str11;
        obj = obj2;
        Result result = (Result) obj;
        OrionGuests orionGuests = (OrionGuests) com.disney.wdpro.ma.support.core.result.ResultKt.getData(result);
        if (orionGuests != null) {
            OrionGuestsCache orionGuestsCache = this.guestsCache;
            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str6);
            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(str7);
            anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(str8);
            anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(orionProductType2);
            anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(str9);
            anonymousClass2.L$6 = obj;
            anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(result);
            anonymousClass2.L$8 = SpillingKt.nullOutSpilledVariable(orionGuests);
            anonymousClass2.I$0 = 0;
            anonymousClass2.I$1 = 0;
            anonymousClass2.label = 2;
            if (orionGuestsCache.store(str, orionGuests, anonymousClass2) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object getGuestsFromItinCache(String str, Continuation<? super Result<OrionGuests>> continuation) throws NoWhenBranchMatchedException {
        C01221 c01221;
        String str2;
        if (continuation instanceof C01221) {
            c01221 = (C01221) continuation;
            int i = c01221.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01221.label = i - Integer.MIN_VALUE;
            } else {
                c01221 = new C01221(continuation);
            }
        } else {
            c01221 = new C01221(continuation);
        }
        C01221 c01222 = c01221;
        Object obj = c01222.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01222.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String userSwid = this.authManager.getUserSwid();
            if (userSwid == null) {
                return new Result.Failure(new IllegalStateException("No user swid"));
            }
            OrionTipBoardItineraryCacheProviderImpl orionTipBoardItineraryCacheProviderImpl = this.itineraryCache;
            c01222.L$0 = str;
            c01222.L$1 = userSwid;
            c01222.I$0 = 0;
            c01222.label = 1;
            Object itineraryCache$default = OrionTipBoardItineraryCacheProvider.getItineraryCache$default(orionTipBoardItineraryCacheProviderImpl, false, null, c01222, 2, null);
            if (itineraryCache$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = userSwid;
            obj = itineraryCache$default;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str3 = (String) c01222.L$1;
            String str4 = (String) c01222.L$0;
            ResultKt.throwOnFailure(obj);
            str2 = str3;
            str = str4;
        }
        Result.Success success = (Result) obj;
        if (!(success instanceof Result.Success)) {
            if (success instanceof Result.Failure) {
                return success;
            }
            throw new NoWhenBranchMatchedException();
        }
        MAItinerary.MAPlans mAPlans = (MAItinerary.MAPlans) ((MAItinerary.MAItineraryResponse) success.getData()).getFacilityIdToPlans().get(str);
        if (mAPlans == null) {
            return new Result.Failure(new IllegalStateException("Facility " + str + " not found in map of booked entitlements"));
        }
        MAItinerary.MAEntitlementPlan.MALineEntitlementPlan mALineEntitlementPlan = (MAItinerary.MAEntitlementPlan.MALineEntitlementPlan) CollectionsKt.firstOrNull(mAPlans.getFlexPlans());
        if (mALineEntitlementPlan == null) {
            return new Result.Failure(new IllegalStateException("No flex entitlement found at facility " + str));
        }
        List guests = mALineEntitlementPlan.getGuests();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(guests, 10));
        Iterator it = guests.iterator();
        while (it.hasNext()) {
            arrayList.add(this.itinGuestMapper.map((MAEntitlementGuestDetails) it.next()));
        }
        return new Result.Success(new OrionGuests(str2, arrayList, CollectionsKt.emptyList(), CollectionsKt.emptyList(), new OrionUserEligibility(OrionUserEligibility.Type.ELIGIBLE), null, CollectionsKt.emptyList()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public final Object getGuestsFromService(String str, String str2, String str3, OrionProductType orionProductType, boolean z, Continuation<? super Result<OrionGuests>> continuation) {
        C01231 c01231;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        List listSplit$default;
        List listSplit$default2;
        String str12 = str3;
        OrionProductType orionProductType2 = orionProductType;
        boolean z2 = z;
        if (continuation instanceof C01231) {
            c01231 = (C01231) continuation;
            int i = c01231.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01231.label = i - Integer.MIN_VALUE;
            } else {
                c01231 = new C01231(continuation);
            }
        } else {
            c01231 = new C01231(continuation);
        }
        C01231 c01232 = c01231;
        Object obj = c01232.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01232.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String userSwid = this.authManager.getUserSwid();
            if (userSwid == null) {
                throw new IllegalStateException("User is not logged-in");
            }
            if (str == null || (listSplit$default2 = StringsKt.split$default(str, new String[]{";"}, false, 0, 6, (Object) null)) == null || (str4 = (String) CollectionsKt.firstOrNull(listSplit$default2)) == null || str4.length() <= 0) {
                str4 = null;
            }
            if (str2 == null || (listSplit$default = StringsKt.split$default(str2, new String[]{";"}, false, 0, 6, (Object) null)) == null || (str5 = (String) CollectionsKt.firstOrNull(listSplit$default)) == null || str5.length() <= 0) {
                str5 = null;
            }
            String str13 = str5 + str12 + orionProductType2 + str4;
            if (z2) {
                c01232.L$0 = SpillingKt.nullOutSpilledVariable(str);
                c01232.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                c01232.L$2 = SpillingKt.nullOutSpilledVariable(str12);
                c01232.L$3 = SpillingKt.nullOutSpilledVariable(orionProductType2);
                c01232.L$4 = SpillingKt.nullOutSpilledVariable(userSwid);
                c01232.L$5 = SpillingKt.nullOutSpilledVariable(str4);
                c01232.L$6 = SpillingKt.nullOutSpilledVariable(str5);
                c01232.L$7 = SpillingKt.nullOutSpilledVariable(str13);
                c01232.Z$0 = z2;
                c01232.label = 3;
                Object objCallServiceAndRefreshCache = callServiceAndRefreshCache(str13, userSwid, str5, str12, orionProductType2, str4, c01232);
                if (objCallServiceAndRefreshCache != coroutine_suspended) {
                    return objCallServiceAndRefreshCache;
                }
            } else {
                OrionGuestsCache orionGuestsCache = this.guestsCache;
                c01232.L$0 = SpillingKt.nullOutSpilledVariable(str);
                c01232.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                c01232.L$2 = str12;
                c01232.L$3 = orionProductType2;
                c01232.L$4 = userSwid;
                c01232.L$5 = str4;
                c01232.L$6 = str5;
                c01232.L$7 = str13;
                c01232.Z$0 = z2;
                c01232.label = 1;
                Object obj2 = orionGuestsCache.get(str13, c01232);
                if (obj2 != coroutine_suspended) {
                    str6 = userSwid;
                    obj = obj2;
                    str7 = str5;
                    str8 = str13;
                    str9 = str;
                    str10 = str4;
                    str11 = str2;
                }
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
            } else if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        z2 = c01232.Z$0;
        str8 = (String) c01232.L$7;
        String str14 = (String) c01232.L$6;
        String str15 = (String) c01232.L$5;
        String str16 = (String) c01232.L$4;
        OrionProductType orionProductType3 = (OrionProductType) c01232.L$3;
        String str17 = (String) c01232.L$2;
        str11 = (String) c01232.L$1;
        str9 = (String) c01232.L$0;
        ResultKt.throwOnFailure(obj);
        str7 = str14;
        str12 = str17;
        str6 = str16;
        str10 = str15;
        orionProductType2 = orionProductType3;
        OrionGuests orionGuests = (OrionGuests) obj;
        if (orionGuests != null) {
            return new Result.Success(orionGuests);
        }
        c01232.L$0 = SpillingKt.nullOutSpilledVariable(str9);
        c01232.L$1 = SpillingKt.nullOutSpilledVariable(str11);
        c01232.L$2 = SpillingKt.nullOutSpilledVariable(str12);
        c01232.L$3 = SpillingKt.nullOutSpilledVariable(orionProductType2);
        c01232.L$4 = SpillingKt.nullOutSpilledVariable(str6);
        c01232.L$5 = SpillingKt.nullOutSpilledVariable(str10);
        c01232.L$6 = SpillingKt.nullOutSpilledVariable(str7);
        c01232.L$7 = SpillingKt.nullOutSpilledVariable(str8);
        c01232.L$8 = SpillingKt.nullOutSpilledVariable(orionGuests);
        c01232.Z$0 = z2;
        c01232.label = 2;
        Object objCallServiceAndRefreshCache2 = callServiceAndRefreshCache(str8, str6, str7, str12, orionProductType2, str10, c01232);
        return objCallServiceAndRefreshCache2 == coroutine_suspended ? coroutine_suspended : objCallServiceAndRefreshCache2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v16, types: [wo0.a] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [wo0.a] */
    @Override // com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepository
    @Nullable
    public Object getGuests(@Nullable String str, @Nullable String str2, @Nullable OrionProductType orionProductType, @Nullable String str3, boolean z, boolean z2, @Nullable String str4, @NotNull Continuation<? super Result<OrionGuests>> continuation) throws Throwable {
        C01211 c01211;
        Object obj;
        ?? r1;
        boolean z3;
        String str5;
        String str6;
        a aVar;
        String str7;
        int i;
        OrionProductType orionProductType2;
        String str8;
        boolean z4;
        a aVar2;
        Result failure;
        if (continuation instanceof C01211) {
            c01211 = (C01211) continuation;
            int i2 = c01211.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01211.label = i2 - Integer.MIN_VALUE;
            } else {
                c01211 = new C01211(continuation);
            }
        } else {
            c01211 = new C01211(continuation);
        }
        C01211 c01212 = c01211;
        Object objG = c01212.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = c01212.label;
        try {
            try {
                if (r2 == 0) {
                    ResultKt.throwOnFailure(objG);
                    a aVar3 = this.mutex;
                    c01212.L$0 = str;
                    c01212.L$1 = str2;
                    c01212.L$2 = orionProductType;
                    c01212.L$3 = str3;
                    c01212.L$4 = str4;
                    c01212.L$5 = aVar3;
                    z3 = z;
                    c01212.Z$0 = z3;
                    c01212.Z$1 = z2;
                    c01212.I$0 = 0;
                    c01212.label = 1;
                    if (aVar3.q((Object) null, c01212) != coroutine_suspended) {
                        str5 = str2;
                        str6 = str3;
                        aVar = aVar3;
                        str7 = str4;
                        i = 0;
                        orionProductType2 = orionProductType;
                        str8 = str;
                        z4 = z2;
                    }
                    return coroutine_suspended;
                }
                if (r2 != 1) {
                    if (r2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar2 = (a) c01212.L$5;
                    try {
                        try {
                            ResultKt.throwOnFailure(objG);
                            aVar2 = aVar2;
                            failure = (Result) objG;
                            r2 = aVar2;
                        } catch (Throwable th) {
                            th = th;
                            obj = null;
                            r1 = aVar2;
                            r1.E(obj);
                            throw th;
                        }
                    } catch (Exception e) {
                        e = e;
                        failure = new Result.Failure(e);
                        r2 = aVar2;
                    }
                    r2.E((Object) null);
                    return failure;
                }
                int i3 = c01212.I$0;
                boolean z5 = c01212.Z$1;
                boolean z6 = c01212.Z$0;
                a aVar4 = (a) c01212.L$5;
                String str9 = (String) c01212.L$4;
                String str10 = (String) c01212.L$3;
                OrionProductType orionProductType3 = (OrionProductType) c01212.L$2;
                String str11 = (String) c01212.L$1;
                String str12 = (String) c01212.L$0;
                ResultKt.throwOnFailure(objG);
                z3 = z6;
                str6 = str10;
                orionProductType2 = orionProductType3;
                aVar = aVar4;
                str8 = str12;
                i = i3;
                z4 = z5;
                str7 = str9;
                str5 = str11;
                l0 l0VarB = g1.b();
                int i4 = i;
                OrionGuestsRepositoryImpl$getGuests$2$1 orionGuestsRepositoryImpl$getGuests$2$1 = new OrionGuestsRepositoryImpl$getGuests$2$1(z4, str7, this, str6, str8, str5, orionProductType2, z3, null);
                c01212.L$0 = SpillingKt.nullOutSpilledVariable(str8);
                c01212.L$1 = SpillingKt.nullOutSpilledVariable(str5);
                c01212.L$2 = SpillingKt.nullOutSpilledVariable(orionProductType2);
                c01212.L$3 = SpillingKt.nullOutSpilledVariable(str6);
                c01212.L$4 = SpillingKt.nullOutSpilledVariable(str7);
                c01212.L$5 = aVar;
                c01212.Z$0 = z3;
                c01212.Z$1 = z4;
                c01212.I$0 = i4;
                c01212.I$1 = 0;
                c01212.label = 2;
                objG = i.g(l0VarB, orionGuestsRepositoryImpl$getGuests$2$1, c01212);
                if (objG != coroutine_suspended) {
                    aVar2 = aVar;
                    failure = (Result) objG;
                    r2 = aVar2;
                    r2.E((Object) null);
                    return failure;
                }
                return coroutine_suspended;
            } catch (Exception e2) {
                e = e2;
                aVar2 = aVar;
                failure = new Result.Failure(e);
                r2 = aVar2;
            } catch (Throwable th2) {
                th = th2;
                r2 = aVar;
                obj = null;
                r1 = r2;
                r1.E(obj);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
