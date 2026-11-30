package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.model.LoginResponse;
import com.disney.wdpro.ma.orion.domain.repositories.basket.OrionBasketRepository;
import com.disney.wdpro.ma.orion.domain.repositories.basket.OrionBasketRepositoryImpl;
import com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.v2.OrionGeniePlusV2BookingRepository;
import com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.v2.OrionGeniePlusV2BookingRepositoryImpl;
import com.disney.wdpro.ma.orion.domain.repositories.booking.individual.OrionIndividualBookingRepository;
import com.disney.wdpro.ma.orion.domain.repositories.booking.individual.OrionIndividualBookingRepositoryImpl;
import com.disney.wdpro.ma.orion.domain.usecases.OrionCommerceRefreshJwt;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGetGuestEmailUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGetGuestPhoneNumberUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionPaymentGetGuestAuthTokenUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionPaymentGetGuestLightboxAuthTokenUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionProfileManagerGetGuestEmailUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionProfileManagerGetGuestPhoneNumberUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionRefreshJwtTokenCommerceUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionRefreshJwtTokenUseCase;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickCheckoutContentRepository;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickPaymentScreenContent;
import com.disney.wdpro.ma.orion.pam.payments.domain.OrionPamPaymentIsOntarioAddressLocalCheckUseCase;
import com.disney.wdpro.ma.orion.pam.payments.domain.OrionPamPaymentIsOntarioAddressUseCase;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.utils.PhoneUtils;
import com.disney.wdpro.support.international_phone_numbers.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010!\u001a\u00020\u001eH\u0001¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010%\u001a\u00020\"2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b#\u0010$J\u0019\u0010+\u001a\u0004\u0018\u00010(2\u0006\u0010'\u001a\u00020&H\u0001¢\u0006\u0004\b)\u0010*J\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020/0.2\u0006\u0010-\u001a\u00020,H\u0001¢\u0006\u0004\b0\u00101J%\u0010:\u001a\u0002072\u0006\u00104\u001a\u0002032\f\u00106\u001a\b\u0012\u0004\u0012\u00020/05H\u0001¢\u0006\u0004\b8\u00109J\u0017\u0010@\u001a\u00020=2\u0006\u0010<\u001a\u00020;H\u0001¢\u0006\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/di/OrionPamOneClickPaymentDomainModule;", "", "<init>", "()V", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionProfileManagerGetGuestEmailUseCase;", "profileManagerGetGuestEmail", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetGuestEmailUseCase;", "provideGetGuestEmailUseCase$orion_pam_payments_release", "(Lcom/disney/wdpro/ma/orion/domain/usecases/OrionProfileManagerGetGuestEmailUseCase;)Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetGuestEmailUseCase;", "provideGetGuestEmailUseCase", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "universalCheckoutDataManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionRefreshJwtTokenUseCase;", "provideGetJwtTokenUseCase$orion_pam_payments_release", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)Lcom/disney/wdpro/ma/orion/domain/usecases/OrionRefreshJwtTokenUseCase;", "provideGetJwtTokenUseCase", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/v2/OrionGeniePlusV2BookingRepositoryImpl;", "geniePlusBookingRepositoryImpl", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/v2/OrionGeniePlusV2BookingRepository;", "provideGeniePlusV2CreateBookingRepository$orion_pam_payments_release", "(Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/v2/OrionGeniePlusV2BookingRepositoryImpl;)Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/v2/OrionGeniePlusV2BookingRepository;", "provideGeniePlusV2CreateBookingRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingRepositoryImpl;", "individualBookingRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingRepository;", "provideIndividualBookingRepository$orion_pam_payments_release", "(Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingRepositoryImpl;)Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingRepository;", "provideIndividualBookingRepository", "Lcom/disney/wdpro/ma/orion/pam/payments/domain/OrionPamPaymentIsOntarioAddressUseCase;", "provideIsOntarioAddressUseCase$orion_pam_payments_release", "()Lcom/disney/wdpro/ma/orion/pam/payments/domain/OrionPamPaymentIsOntarioAddressUseCase;", "provideIsOntarioAddressUseCase", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionPaymentGetGuestAuthTokenUseCase;", "provideGetGuestAuthTokenUseCase$orion_pam_payments_release", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)Lcom/disney/wdpro/ma/orion/domain/usecases/OrionPaymentGetGuestAuthTokenUseCase;", "provideGetGuestAuthTokenUseCase", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickCheckoutContentRepository;", "contentRepository", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent;", "provideOneClickScreenContent$orion_pam_payments_release", "(Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickCheckoutContentRepository;)Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent;", "provideOneClickScreenContent", "Landroid/content/Context;", "context", "", "Lcom/disney/wdpro/support/international_phone_numbers/e;", "provideCountryList$orion_pam_payments_release", "(Landroid/content/Context;)Ljava/util/List;", "provideCountryList", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "", "countryList", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetGuestPhoneNumberUseCase;", "provideGetGuestPhoneUseCase$orion_pam_payments_release", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetGuestPhoneNumberUseCase;", "provideGetGuestPhoneUseCase", "Lcom/disney/wdpro/ma/orion/domain/repositories/basket/OrionBasketRepositoryImpl;", "orionBasketRepositoryImpl", "Lcom/disney/wdpro/ma/orion/domain/repositories/basket/OrionBasketRepository;", "provideBasketRepository$orion_pam_payments_release", "(Lcom/disney/wdpro/ma/orion/domain/repositories/basket/OrionBasketRepositoryImpl;)Lcom/disney/wdpro/ma/orion/domain/repositories/basket/OrionBasketRepository;", "provideBasketRepository", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamOneClickPaymentDomainModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamOneClickPaymentDomainModule.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/di/OrionPamOneClickPaymentDomainModule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,132:1\n1#2:133\n*E\n"})
public final class OrionPamOneClickPaymentDomainModule {
    public static final int $stable = 0;

    @NotNull
    public final OrionBasketRepository provideBasketRepository$orion_pam_payments_release(@NotNull OrionBasketRepositoryImpl orionBasketRepositoryImpl) {
        Intrinsics.checkNotNullParameter(orionBasketRepositoryImpl, "orionBasketRepositoryImpl");
        return orionBasketRepositoryImpl;
    }

    @NotNull
    public final List<e> provideCountryList$orion_pam_payments_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        List<e> countriesWithDialCodes = PhoneUtils.getCountriesWithDialCodes(resources);
        if (countriesWithDialCodes.isEmpty()) {
            countriesWithDialCodes = null;
        }
        return countriesWithDialCodes == null ? CollectionsKt.emptyList() : countriesWithDialCodes;
    }

    @NotNull
    public final OrionGeniePlusV2BookingRepository provideGeniePlusV2CreateBookingRepository$orion_pam_payments_release(@NotNull OrionGeniePlusV2BookingRepositoryImpl geniePlusBookingRepositoryImpl) {
        Intrinsics.checkNotNullParameter(geniePlusBookingRepositoryImpl, "geniePlusBookingRepositoryImpl");
        return geniePlusBookingRepositoryImpl;
    }

    @NotNull
    public final OrionPaymentGetGuestAuthTokenUseCase provideGetGuestAuthTokenUseCase$orion_pam_payments_release(@NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        return new OrionPaymentGetGuestLightboxAuthTokenUseCase(authenticationManager);
    }

    @NotNull
    public final OrionGetGuestEmailUseCase provideGetGuestEmailUseCase$orion_pam_payments_release(@NotNull OrionProfileManagerGetGuestEmailUseCase profileManagerGetGuestEmail) {
        Intrinsics.checkNotNullParameter(profileManagerGetGuestEmail, "profileManagerGetGuestEmail");
        return profileManagerGetGuestEmail;
    }

    @NotNull
    public final OrionGetGuestPhoneNumberUseCase provideGetGuestPhoneUseCase$orion_pam_payments_release(@NotNull ProfileManager profileManager, @NotNull List<e> countryList) {
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(countryList, "countryList");
        return new OrionProfileManagerGetGuestPhoneNumberUseCase(profileManager, countryList);
    }

    @NotNull
    public final OrionRefreshJwtTokenUseCase provideGetJwtTokenUseCase$orion_pam_payments_release(@NotNull final UniversalCheckoutDataManager universalCheckoutDataManager, @NotNull final AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(universalCheckoutDataManager, "universalCheckoutDataManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        return new OrionRefreshJwtTokenCommerceUseCase(new OrionCommerceRefreshJwt() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di.OrionPamOneClickPaymentDomainModule$provideGetJwtTokenUseCase$1
            @Override // com.disney.wdpro.ma.orion.domain.usecases.OrionCommerceRefreshJwt
            public Object refreshJwt(Continuation<? super Result<String>> continuation) {
                LoginResponse loginResponseLoginWithRefreshTokenPepcomJwt;
                String jwt = null;
                if (authenticationManager.isUserAuthenticated() && (loginResponseLoginWithRefreshTokenPepcomJwt = authenticationManager.loginWithRefreshTokenPepcomJwt()) != null) {
                    jwt = loginResponseLoginWithRefreshTokenPepcomJwt.getJwt();
                }
                universalCheckoutDataManager.setJwt(jwt);
                return jwt != null ? new Result.Success(jwt) : new Result.Failure(new IllegalStateException("Could not retrieve JWT"));
            }
        });
    }

    @NotNull
    public final OrionIndividualBookingRepository provideIndividualBookingRepository$orion_pam_payments_release(@NotNull OrionIndividualBookingRepositoryImpl individualBookingRepository) {
        Intrinsics.checkNotNullParameter(individualBookingRepository, "individualBookingRepository");
        return individualBookingRepository;
    }

    @NotNull
    public final OrionPamPaymentIsOntarioAddressUseCase provideIsOntarioAddressUseCase$orion_pam_payments_release() {
        return new OrionPamPaymentIsOntarioAddressLocalCheckUseCase();
    }

    @Nullable
    public final OrionPamOneClickPaymentScreenContent provideOneClickScreenContent$orion_pam_payments_release(@NotNull OrionPamOneClickCheckoutContentRepository contentRepository) {
        Intrinsics.checkNotNullParameter(contentRepository, "contentRepository");
        return (OrionPamOneClickPaymentScreenContent) ResultKt.getData(contentRepository.getContent());
    }
}
