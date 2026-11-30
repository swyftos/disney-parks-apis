package com.disney.commerce.hkdlcommercelib.domain;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.ProfileRoleBenefitsRepository;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.commerce.hkdlcommercelib.features.membership.data.response.DiscountResponse;
import com.disney.commerce.hkdlcommercelib.features.membership.data.response.ProfileRoleBenefitsResponse;
import com.disney.hkdlcore.domain.UiConfigUseCase;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/ProfileRoleBenefitsUseCase;", C4Constants.LogDomain.DEFAULT, "profileRoleBenefitsRepository", "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/ProfileRoleBenefitsRepository;", "uiConfigUseCase", "Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/features/membership/data/ProfileRoleBenefitsRepository;Lcom/disney/hkdlcore/domain/UiConfigUseCase;)V", "getProfileRoleBenefitsRepository", "()Lcom/disney/commerce/hkdlcommercelib/features/membership/data/ProfileRoleBenefitsRepository;", "getUiConfigUseCase", "()Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "invalidateUserDiscountCard", "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/ProfileRoleBenefitsResponse;", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserDiscountCardFromRolesBenefit", "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/DiscountResponse;", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ProfileRoleBenefitsUseCase {
    private static final String CARD_CATEGORY_CAST = "CAST";
    private static final String CARD_CATEGORY_MA = "MA";
    private final ProfileRoleBenefitsRepository profileRoleBenefitsRepository;
    private final UiConfigUseCase uiConfigUseCase;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.domain.ProfileRoleBenefitsUseCase$invalidateUserDiscountCard$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/ProfileRoleBenefitsResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/ProfileRoleBenefitsResponse;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.domain.ProfileRoleBenefitsUseCase$invalidateUserDiscountCard$2", f = "ProfileRoleBenefitsUseCase.kt", i = {}, l = {22}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super ProfileRoleBenefitsResponse>, Object> {
        final /* synthetic */ String $poiCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$poiCode = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProfileRoleBenefitsUseCase.this.new AnonymousClass2(this.$poiCode, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ProfileRoleBenefitsRepository profileRoleBenefitsRepository = ProfileRoleBenefitsUseCase.this.getProfileRoleBenefitsRepository();
            String str = this.$poiCode;
            this.label = 1;
            Object profileRoleBenefits = profileRoleBenefitsRepository.getProfileRoleBenefits(str, this);
            return profileRoleBenefits == coroutine_suspended ? coroutine_suspended : profileRoleBenefits;
        }

        public final Object invoke(p0 p0Var, Continuation<? super ProfileRoleBenefitsResponse> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public ProfileRoleBenefitsUseCase(ProfileRoleBenefitsRepository profileRoleBenefitsRepository, UiConfigUseCase uiConfigUseCase) {
        Intrinsics.checkNotNullParameter(profileRoleBenefitsRepository, "profileRoleBenefitsRepository");
        Intrinsics.checkNotNullParameter(uiConfigUseCase, "uiConfigUseCase");
        this.profileRoleBenefitsRepository = profileRoleBenefitsRepository;
        this.uiConfigUseCase = uiConfigUseCase;
    }

    public final ProfileRoleBenefitsRepository getProfileRoleBenefitsRepository() {
        return this.profileRoleBenefitsRepository;
    }

    public final UiConfigUseCase getUiConfigUseCase() {
        return this.uiConfigUseCase;
    }

    public final DiscountResponse getUserDiscountCardFromRolesBenefit() {
        ProfileRoleBenefitsResponse profileRoleBenefitsResponse = this.profileRoleBenefitsRepository.getProfileRoleBenefitsResponse();
        List<DiscountResponse> discounts = profileRoleBenefitsResponse != null ? profileRoleBenefitsResponse.getDiscounts() : null;
        if (discounts != null) {
            for (DiscountResponse discountResponse : discounts) {
                if ((!Intrinsics.areEqual(discountResponse.getCardCategory(), CARD_CATEGORY_MA) || !discountResponse.isPrimary() || !discountResponse.isAllowBenefit()) && (!Intrinsics.areEqual(discountResponse.getCardCategory(), CARD_CATEGORY_CAST) || !discountResponse.isAllowBenefit())) {
                    discountResponse = null;
                }
                if (discountResponse != null) {
                    return discountResponse;
                }
            }
        }
        return null;
    }

    public final Object invalidateUserDiscountCard(String str, Continuation<? super ProfileRoleBenefitsResponse> continuation) {
        return i.g(g1.b(), new AnonymousClass2(str, null), continuation);
    }
}
