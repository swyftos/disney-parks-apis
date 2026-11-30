package com.disney.wdpro.ma.das.domain.repositories.party_selection;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.domain.model.DasEligibilityRule;
import com.disney.wdpro.ma.das.domain.model.DasGuestEligibilityResponse;
import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import com.disney.wdpro.ma.das.services.client.eligibility.GetGuestsEligibilityPayload;
import com.disney.wdpro.ma.das.services.models.response.EligibilityRule;
import com.disney.wdpro.ma.das.services.models.response.GuestEligibilityResponse;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JF\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u00102\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/party_selection/DasGuestEligibilityRepositoryImpl;", "Lcom/disney/wdpro/ma/das/domain/repositories/party_selection/DasGuestEligibilityRepository;", "Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;", "dasVasApiClient", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;Lcom/disney/wdpro/analytics/o;)V", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "guestIds", "primaryGuestId", "experienceId", "parkId", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/das/domain/model/DasGuestEligibilityResponse;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getGuestEligibility", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;", "Lcom/disney/wdpro/analytics/o;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasGuestEligibilityRepositoryImpl implements DasGuestEligibilityRepository {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final DasVasApiClient dasVasApiClient;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.domain.repositories.party_selection.DasGuestEligibilityRepositoryImpl$getGuestEligibility$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/das/domain/model/DasGuestEligibilityResponse;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.das.domain.repositories.party_selection.DasGuestEligibilityRepositoryImpl$getGuestEligibility$2", f = "DasGuestEligibilityRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nDasGuestEligibilityRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasGuestEligibilityRepository.kt\ncom/disney/wdpro/ma/das/domain/repositories/party_selection/DasGuestEligibilityRepositoryImpl$getGuestEligibility$2\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,94:1\n27#2,2:95\n29#2,3:110\n1617#3,9:97\n1869#3:106\n1870#3:108\n1626#3:109\n1#4:107\n*S KotlinDebug\n*F\n+ 1 DasGuestEligibilityRepository.kt\ncom/disney/wdpro/ma/das/domain/repositories/party_selection/DasGuestEligibilityRepositoryImpl$getGuestEligibility$2\n*L\n48#1:95,2\n48#1:110,3\n66#1:97,9\n66#1:106\n66#1:108\n66#1:109\n66#1:107\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends DasGuestEligibilityResponse>>, Object> {
        final /* synthetic */ String $experienceId;
        final /* synthetic */ List<String> $guestIds;
        final /* synthetic */ String $parkId;
        final /* synthetic */ String $primaryGuestId;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.das.domain.repositories.party_selection.DasGuestEligibilityRepositoryImpl$getGuestEligibility$2$WhenMappings */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[EligibilityRule.Type.values().length];
                try {
                    iArr[EligibilityRule.Type.INVALID_PARK_ADMISSION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EligibilityRule.Type.NOT_IN_PARK.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EligibilityRule.Type.EXPERIENCE_LIMIT_REACHED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EligibilityRule.Type.PRODUCT_TYPE_LIMIT_REACHED.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EligibilityRule.Type.PRIMARY_GUEST_NOT_ELIGIBLE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[EligibilityRule.Type.TOO_EARLY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[EligibilityRule.Type.RESORT_RESERVATION_NEEDED.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[EligibilityRule.Type.ELIGIBLE.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<String> list, String str, String str2, String str3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$guestIds = list;
            this.$primaryGuestId = str;
            this.$experienceId = str2;
            this.$parkId = str3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DasGuestEligibilityRepositoryImpl.this.new AnonymousClass2(this.$guestIds, this.$primaryGuestId, this.$experienceId, this.$parkId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            List guestIds;
            DasEligibilityRule.Type type;
            DasEligibilityRule dasEligibilityRule;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            o oVar = DasGuestEligibilityRepositoryImpl.this.crashHelper;
            try {
                Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(DasGuestEligibilityRepositoryImpl.this.dasVasApiClient.eligibilityResource().getGuestsEligibility(new GetGuestsEligibilityPayload(new GetGuestsEligibilityPayload.QueryParameters(this.$guestIds, this.$primaryGuestId, StringsKt.substringBefore$default(this.$experienceId, ";", (String) null, 2, (Object) null), StringsKt.substringBefore$default(this.$parkId, ";", (String) null, 2, (Object) null)))));
                if (!(result instanceof Result.Success)) {
                    if (result instanceof Result.Failure) {
                        throw ((Result.Failure) result).getException();
                    }
                    throw new NoWhenBranchMatchedException();
                }
                List<EligibilityRule> eligibility = ((GuestEligibilityResponse) result.getData()).getEligibility();
                if (eligibility == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (eligibility.isEmpty()) {
                    throw new IllegalStateException("Eligible rules cannot be empty");
                }
                ArrayList arrayList = new ArrayList();
                for (EligibilityRule eligibilityRule : eligibility) {
                    EligibilityRule.Type type2 = eligibilityRule.getType();
                    if (type2 == null || (guestIds = eligibilityRule.getGuestIds()) == null) {
                        dasEligibilityRule = null;
                    } else {
                        switch (WhenMappings.$EnumSwitchMapping$0[type2.ordinal()]) {
                            case 1:
                                type = DasEligibilityRule.Type.INVALID_PARK_ADMISSION;
                                break;
                            case 2:
                                type = DasEligibilityRule.Type.NOT_IN_PARK;
                                break;
                            case 3:
                            case 4:
                                type = DasEligibilityRule.Type.LIMIT_REACHED;
                                break;
                            case 5:
                                type = DasEligibilityRule.Type.PRIMARY_GUEST_NOT_ELIGIBLE;
                                break;
                            case 6:
                                type = DasEligibilityRule.Type.WAIT;
                                break;
                            case 7:
                                type = DasEligibilityRule.Type.RESORT_RESERVATION_NEEDED;
                                break;
                            case 8:
                                type = DasEligibilityRule.Type.ELIGIBLE;
                                break;
                            default:
                                throw new IllegalStateException("Unknown conflict: " + type2.name());
                        }
                        dasEligibilityRule = new DasEligibilityRule(type, guestIds);
                    }
                    if (dasEligibilityRule != null) {
                        arrayList.add(dasEligibilityRule);
                    }
                }
                return new Result.Success(new DasGuestEligibilityResponse(arrayList));
            } catch (Exception e) {
                oVar.recordHandledException(e);
                return new Result.Failure(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<DasGuestEligibilityResponse>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public DasGuestEligibilityRepositoryImpl(@NotNull DasVasApiClient dasVasApiClient, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(dasVasApiClient, "dasVasApiClient");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.dasVasApiClient = dasVasApiClient;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.ma.das.domain.repositories.party_selection.DasGuestEligibilityRepository
    @Nullable
    public Object getGuestEligibility(@NotNull List<String> list, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super Result<DasGuestEligibilityResponse>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(list, str, str2, str3, null), continuation);
    }
}
