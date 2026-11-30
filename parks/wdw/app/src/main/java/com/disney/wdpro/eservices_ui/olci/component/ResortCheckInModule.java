package com.disney.wdpro.eservices_ui.olci.component;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.r1;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.deeplink.c0;
import com.disney.wdpro.commons.deeplink.k0;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.component.ResortConfiguration;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.manager.ResortManager;
import com.disney.wdpro.eservices_ui.commons.manager.impl.ResortManagerImpl;
import com.disney.wdpro.eservices_ui.commons.utils.CommonPreferencesUtils;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.olci.data.CleanManager;
import com.disney.wdpro.eservices_ui.olci.data.PaymentManager;
import com.disney.wdpro.eservices_ui.olci.data.PaymentManagerImpl;
import com.disney.wdpro.eservices_ui.olci.data.datasource.couchbase.repository.OlciCopiesConfigurationRepository;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSourceImpl;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSourceImpl;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.StaticContentLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.StaticContentLocalDataSourceImpl;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.payment.PaymentSessionLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.payment.PaymentSessionLocalDataSourceImpl;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.profile.ProfileLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.profile.ProfileLocalDataSourceImpl;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.checkin.RoomCheckInRemoteDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.checkin.RoomCheckInRemoteDataSourceImpl;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.content.StaticContentRemoteDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.content.StaticContentRemoteDataSourceImpl;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.guest.AvatarRemoteDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.guest.AvatarRemoteDataSourceImpl;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.payment.PaymentSessionRemoteDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.payment.PaymentSessionRemoteDataSourceImpl;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.profile.ProfileRemoteDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.profile.ProfileRemoteDataSourceImpl;
import com.disney.wdpro.eservices_ui.olci.data.dto.post.GuestCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.repository.AddressCountryListRepositoryImpl;
import com.disney.wdpro.eservices_ui.olci.data.repository.AddressRegexValidationRepositoryImpl;
import com.disney.wdpro.eservices_ui.olci.data.repository.AddressRepositoryImpl;
import com.disney.wdpro.eservices_ui.olci.data.repository.ArrivalTimeRepositoryImpl;
import com.disney.wdpro.eservices_ui.olci.data.repository.CheckInRepositoryImpl;
import com.disney.wdpro.eservices_ui.olci.data.repository.CheckInStaticCopiesRepositoryImpl;
import com.disney.wdpro.eservices_ui.olci.data.repository.CreditCardRepositoryImpl;
import com.disney.wdpro.eservices_ui.olci.data.repository.OlciSimplPetPolicyRepositoryImpl;
import com.disney.wdpro.eservices_ui.olci.data.repository.OlciTermsAndConditionsRepositoryImpl;
import com.disney.wdpro.eservices_ui.olci.data.repository.PinsRepositoryImpl;
import com.disney.wdpro.eservices_ui.olci.data.repository.ResortCheckInRepositoryImpl;
import com.disney.wdpro.eservices_ui.olci.data.repository.ResortMessagingRepositoryImpl;
import com.disney.wdpro.eservices_ui.olci.data.repository.RoomRequestRepositoryImpl;
import com.disney.wdpro.eservices_ui.olci.data.service.CheckInStaticContentApiClient;
import com.disney.wdpro.eservices_ui.olci.data.service.CheckInStaticContentApiClientImpl;
import com.disney.wdpro.eservices_ui.olci.data.service.PaymentSessionApiClient;
import com.disney.wdpro.eservices_ui.olci.data.service.PaymentSessionApiClientImpl;
import com.disney.wdpro.eservices_ui.olci.data.service.RoomCheckInApiClient;
import com.disney.wdpro.eservices_ui.olci.data.service.RoomCheckInApiClientImpl;
import com.disney.wdpro.eservices_ui.olci.detail.PetPolicyViewModel;
import com.disney.wdpro.eservices_ui.olci.domain.repository.AddressCountryListRepository;
import com.disney.wdpro.eservices_ui.olci.domain.repository.AddressRegexValidationRepository;
import com.disney.wdpro.eservices_ui.olci.domain.repository.AddressRepository;
import com.disney.wdpro.eservices_ui.olci.domain.repository.ArrivalTimeRepository;
import com.disney.wdpro.eservices_ui.olci.domain.repository.CheckInRepository;
import com.disney.wdpro.eservices_ui.olci.domain.repository.CheckInStaticCopiesRepository;
import com.disney.wdpro.eservices_ui.olci.domain.repository.CreditCardRepository;
import com.disney.wdpro.eservices_ui.olci.domain.repository.OlciSimplPetPolicyRepository;
import com.disney.wdpro.eservices_ui.olci.domain.repository.OlciTermsAndConditionsRepository;
import com.disney.wdpro.eservices_ui.olci.domain.repository.PinsRepository;
import com.disney.wdpro.eservices_ui.olci.domain.repository.ResortCheckInRepository;
import com.disney.wdpro.eservices_ui.olci.domain.repository.ResortMessagingRepository;
import com.disney.wdpro.eservices_ui.olci.domain.repository.RoomRequestRepository;
import com.disney.wdpro.eservices_ui.olci.domain.usecase.CommitCheckInDataUseCase;
import com.disney.wdpro.eservices_ui.olci.domain.usecase.GetOlciCopiesUseCase;
import com.disney.wdpro.eservices_ui.olci.domain.usecase.IsAddressCompleteUseCase;
import com.disney.wdpro.eservices_ui.olci.domain.usecase.ValidateLobbyCheckInUseCase;
import com.disney.wdpro.eservices_ui.olci.manager.AvatarManager;
import com.disney.wdpro.eservices_ui.olci.manager.AvatarManagerImpl;
import com.disney.wdpro.eservices_ui.olci.manager.CheckInManager;
import com.disney.wdpro.eservices_ui.olci.manager.CheckInManagerImpl;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import com.disney.wdpro.eservices_ui.olci.utils.RealTimeHelper;
import com.disney.wdpro.eservices_ui.olci.viewmodels.AddressViewModel;
import com.disney.wdpro.eservices_ui.olci.viewmodels.ArrivalTimeViewModel;
import com.disney.wdpro.eservices_ui.olci.viewmodels.CheckInConfirmationViewModel;
import com.disney.wdpro.eservices_ui.olci.viewmodels.CheckInErrorViewModel;
import com.disney.wdpro.eservices_ui.olci.viewmodels.CheckInViewModel;
import com.disney.wdpro.eservices_ui.olci.viewmodels.CreditCardViewModel;
import com.disney.wdpro.eservices_ui.olci.viewmodels.OlciSimplPetPolicyViewModel;
import com.disney.wdpro.eservices_ui.olci.viewmodels.OlciTermsAndConditionsViewModel;
import com.disney.wdpro.eservices_ui.olci.viewmodels.PinsViewModel;
import com.disney.wdpro.eservices_ui.olci.viewmodels.ResortCheckInViewmodel;
import com.disney.wdpro.eservices_ui.olci.viewmodels.ResortMessagingViewModel;
import com.disney.wdpro.eservices_ui.olci.viewmodels.RoomRequestViewModel;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.UserApiClient;
import java.util.Set;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Î\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\"\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b%\u0010&J\u001f\u0010,\u001a\u00020+2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0007¢\u0006\u0004\b,\u0010-J'\u00103\u001a\u0002022\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0007¢\u0006\u0004\b3\u00104J\u001f\u00107\u001a\u0002062\u0006\u00105\u001a\u00020\u00172\u0006\u00101\u001a\u000200H\u0007¢\u0006\u0004\b7\u00108J'\u0010>\u001a\u00020=2\u0006\u0010:\u001a\u0002092\u0006\u0010<\u001a\u00020;2\u0006\u00101\u001a\u000200H\u0007¢\u0006\u0004\b>\u0010?J'\u0010A\u001a\u00020@2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0007¢\u0006\u0004\bA\u0010BJ/\u0010J\u001a\u00020I2\u0006\u0010(\u001a\u00020'2\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020E2\u0006\u0010H\u001a\u00020GH\u0007¢\u0006\u0004\bJ\u0010KJ\u000f\u0010M\u001a\u00020LH\u0007¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020EH\u0007¢\u0006\u0004\bO\u0010PJ\u000f\u0010R\u001a\u00020QH\u0007¢\u0006\u0004\bR\u0010SJ\u000f\u0010U\u001a\u00020TH\u0007¢\u0006\u0004\bU\u0010VJ/\u0010[\u001a\u00020Z2\u0006\u0010W\u001a\u00020I2\u0006\u0010X\u001a\u00020L2\u0006\u0010F\u001a\u00020E2\u0006\u0010Y\u001a\u00020QH\u0007¢\u0006\u0004\b[\u0010\\Jw\u0010j\u001a\u00020i2\u0006\u0010^\u001a\u00020]2\u0006\u0010_\u001a\u00020!2\u0006\u0010`\u001a\u0002022\u0006\u0010a\u001a\u0002062\u0006\u0010b\u001a\u00020=2\u0006\u0010W\u001a\u00020I2\u0006\u0010X\u001a\u00020L2\u0006\u0010F\u001a\u00020E2\u0006\u0010d\u001a\u00020c2\u0006\u0010f\u001a\u00020e2\u0006\u0010h\u001a\u00020g2\u0006\u0010<\u001a\u00020;2\u0006\u00101\u001a\u000200H\u0007¢\u0006\u0004\bj\u0010kJ\u001f\u0010m\u001a\u00020l2\u0006\u0010d\u001a\u00020c2\u0006\u0010W\u001a\u00020IH\u0007¢\u0006\u0004\bm\u0010nJO\u0010t\u001a\u00020s2\u0006\u0010Y\u001a\u00020Q2\u0006\u0010o\u001a\u00020@2\u0006\u0010W\u001a\u00020I2\u0006\u0010F\u001a\u00020E2\u0006\u0010p\u001a\u00020c2\u0006\u0010D\u001a\u00020C2\u0006\u0010/\u001a\u00020.2\u0006\u0010r\u001a\u00020qH\u0007¢\u0006\u0004\bt\u0010uJ7\u0010z\u001a\u00020y2\u0006\u0010h\u001a\u00020g2\u0006\u0010_\u001a\u00020!2\u0006\u0010W\u001a\u00020I2\u0006\u0010w\u001a\u00020v2\u0006\u0010x\u001a\u000200H\u0007¢\u0006\u0004\bz\u0010{J\u0018\u0010\u007f\u001a\u00020~2\u0006\u0010}\u001a\u00020|H\u0007¢\u0006\u0005\b\u007f\u0010\u0080\u0001J4\u0010\u0083\u0001\u001a\u00030\u0082\u00012\u0006\u0010d\u001a\u00020c2\u0006\u0010W\u001a\u00020I2\u0007\u0010\u0081\u0001\u001a\u00020~2\u0006\u0010/\u001a\u00020.H\u0007¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J#\u0010\u0086\u0001\u001a\u00030\u0085\u00012\u0006\u0010d\u001a\u00020c2\u0006\u0010W\u001a\u00020IH\u0007¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J#\u0010\u0089\u0001\u001a\u00030\u0088\u00012\u0006\u0010W\u001a\u00020I2\u0006\u0010d\u001a\u00020cH\u0007¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J&\u0010\u008f\u0001\u001a\u00030\u008e\u00012\b\u0010\u008c\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u008d\u0001\u001a\u00020qH\u0007¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J3\u0010\u0092\u0001\u001a\u00030\u0091\u00012\u0006\u0010W\u001a\u00020I2\u0006\u0010d\u001a\u00020c2\u0006\u0010X\u001a\u00020L2\u0006\u0010D\u001a\u00020CH\u0007¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u001d\u0010\u0096\u0001\u001a\u00030\u0095\u00012\b\u0010\u0094\u0001\u001a\u00030\u0091\u0001H\u0007¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J+\u0010\u0099\u0001\u001a\u00030\u0098\u00012\u0006\u0010W\u001a\u00020I2\u0006\u0010F\u001a\u00020E2\u0006\u0010d\u001a\u00020cH\u0007¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J#\u0010\u009c\u0001\u001a\u00030\u009b\u00012\u0006\u0010d\u001a\u00020c2\u0006\u0010W\u001a\u00020IH\u0007¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001b\u0010\u009f\u0001\u001a\u00030\u009e\u00012\u0006\u0010(\u001a\u00020'H\u0007¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u001b\u0010¢\u0001\u001a\u00030¡\u00012\u0006\u0010(\u001a\u00020'H\u0007¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u001b\u0010¤\u0001\u001a\u00030\u0095\u00012\u0006\u0010h\u001a\u00020gH\u0007¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u001d\u0010§\u0001\u001a\u00030\u0095\u00012\b\u0010¦\u0001\u001a\u00030\u0088\u0001H\u0007¢\u0006\u0006\b§\u0001\u0010¨\u0001JJ\u0010°\u0001\u001a\u00030\u0095\u00012\u0007\u0010©\u0001\u001a\u00020i2\u0006\u0010r\u001a\u00020q2\u0006\u0010/\u001a\u00020.2\b\u0010«\u0001\u001a\u00030ª\u00012\b\u0010\u00ad\u0001\u001a\u00030¬\u00012\b\u0010¯\u0001\u001a\u00030®\u0001H\u0007¢\u0006\u0006\b°\u0001\u0010±\u0001J8\u0010·\u0001\u001a\u00030\u0095\u00012\b\u0010³\u0001\u001a\u00030²\u00012\u0007\u0010´\u0001\u001a\u00020y2\u0007\u0010µ\u0001\u001a\u00020Z2\u0007\u0010¶\u0001\u001a\u00020TH\u0007¢\u0006\u0006\b·\u0001\u0010¸\u0001J%\u0010º\u0001\u001a\u00030\u0095\u00012\u0007\u0010¹\u0001\u001a\u00020s2\u0007\u0010¶\u0001\u001a\u00020TH\u0007¢\u0006\u0006\bº\u0001\u0010»\u0001J\u001d\u0010½\u0001\u001a\u00030\u0095\u00012\b\u0010¼\u0001\u001a\u00030\u0085\u0001H\u0007¢\u0006\u0006\b½\u0001\u0010¾\u0001J#\u0010Â\u0001\u001a\u0013\u0012\u000e\u0012\f\u0012\u0007\b\u0001\u0012\u00030Á\u00010À\u00010¿\u0001H\u0007¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J\u001d\u0010Å\u0001\u001a\u00030\u0095\u00012\b\u0010Ä\u0001\u001a\u00030\u009b\u0001H\u0007¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J\u001a\u0010Ç\u0001\u001a\u00020c2\u0006\u0010(\u001a\u00020'H\u0007¢\u0006\u0006\bÇ\u0001\u0010È\u0001J1\u0010Ì\u0001\u001a\u00030\u0095\u00012\b\u0010É\u0001\u001a\u00030\u0098\u00012\b\u0010Ê\u0001\u001a\u00030\u009e\u00012\b\u0010Ë\u0001\u001a\u00030¡\u0001H\u0007¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J\u001d\u0010Ï\u0001\u001a\u00030\u0095\u00012\b\u0010Î\u0001\u001a\u00030\u0082\u0001H\u0007¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J\u001b\u0010Ñ\u0001\u001a\u00030\u0095\u00012\u0006\u0010d\u001a\u00020cH\u0007¢\u0006\u0006\bÑ\u0001\u0010Ò\u0001J\u001b\u0010Ó\u0001\u001a\u00030\u0095\u00012\u0006\u0010d\u001a\u00020cH\u0007¢\u0006\u0006\bÓ\u0001\u0010Ò\u0001J\u001c\u0010Õ\u0001\u001a\u00030\u0095\u00012\u0007\u0010Ô\u0001\u001a\u00020lH\u0007¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001¨\u0006×\u0001"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/component/ResortCheckInModule;", "", "<init>", "()V", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "proxyFactory", "Lcom/disney/wdpro/eservices_ui/olci/data/service/RoomCheckInApiClientImpl;", "roomCheckInApiClient", "Lcom/disney/wdpro/eservices_ui/olci/data/service/RoomCheckInApiClient;", "provideRoomCheckInApiClient", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/eservices_ui/olci/data/service/RoomCheckInApiClientImpl;)Lcom/disney/wdpro/eservices_ui/olci/data/service/RoomCheckInApiClient;", "Lcom/disney/wdpro/eservices_ui/olci/data/service/PaymentSessionApiClientImpl;", "paymentSessionApiClient", "Lcom/disney/wdpro/eservices_ui/olci/data/service/PaymentSessionApiClient;", "providePaymentSessionApiClient", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/eservices_ui/olci/data/service/PaymentSessionApiClientImpl;)Lcom/disney/wdpro/eservices_ui/olci/data/service/PaymentSessionApiClient;", "Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManagerImpl;", "checkInManagerImpl", "Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager;", "provideCheckInManager", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManagerImpl;)Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager;", "Lcom/disney/wdpro/eservices_ui/olci/data/service/CheckInStaticContentApiClientImpl;", "checkInStaticContentApiClientImpl", "Lcom/disney/wdpro/eservices_ui/olci/data/service/CheckInStaticContentApiClient;", "provideCheckInStaticContentApiClient", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/eservices_ui/olci/data/service/CheckInStaticContentApiClientImpl;)Lcom/disney/wdpro/eservices_ui/olci/data/service/CheckInStaticContentApiClient;", "Lcom/disney/wdpro/eservices_ui/olci/manager/AvatarManagerImpl;", "avatarManagerImpl", "Lcom/disney/wdpro/eservices_ui/olci/manager/AvatarManager;", "provideAvatarManager", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/eservices_ui/olci/manager/AvatarManagerImpl;)Lcom/disney/wdpro/eservices_ui/olci/manager/AvatarManager;", "Lcom/disney/wdpro/eservices_ui/commons/manager/impl/ResortManagerImpl;", "resortManagerImpl", "Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager;", "provideResortManager", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/eservices_ui/commons/manager/impl/ResortManagerImpl;)Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails$Builder;", "provideGuestCheckInDetailsBuilder", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails$Builder;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/eservices_ui/commons/component/ResortConfiguration;", "resortConfiguration", "Lcom/disney/wdpro/commons/deeplink/c0;", "provideCheckInLinks", "(Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/commons/component/ResortConfiguration;)Lcom/disney/wdpro/commons/deeplink/c0;", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "profileUserInfoManager", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "executors", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/checkin/RoomCheckInRemoteDataSource;", "provideRoomCheckInRemoteDataSource", "(Lcom/disney/wdpro/eservices_ui/olci/data/service/RoomCheckInApiClient;Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;)Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/checkin/RoomCheckInRemoteDataSource;", "checkInStaticContentApiClient", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/content/StaticContentRemoteDataSource;", "provideStaticContentRemoteDataSource", "(Lcom/disney/wdpro/eservices_ui/olci/data/service/CheckInStaticContentApiClient;Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;)Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/content/StaticContentRemoteDataSource;", "Lcom/disney/wdpro/service/business/UserApiClient;", "userApiClient", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/profile/ProfileRemoteDataSource;", "provideProfileRemoteDataSource", "(Lcom/disney/wdpro/service/business/UserApiClient;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;)Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/profile/ProfileRemoteDataSource;", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/payment/PaymentSessionRemoteDataSource;", "providePaymentSessionRemoteDataSource", "(Lcom/disney/wdpro/eservices_ui/olci/data/service/PaymentSessionApiClient;Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;)Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/payment/PaymentSessionRemoteDataSource;", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/profile/ProfileLocalDataSource;", "profileLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/domain/usecase/IsAddressCompleteUseCase;", "isAddressCompleteUseCase", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;", "provideCheckInLocalDataSource", "(Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/profile/ProfileLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/domain/usecase/IsAddressCompleteUseCase;)Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/StaticContentLocalDataSource;", "provideStaticContentLocalDataSource", "()Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/StaticContentLocalDataSource;", "provideProfileLocalDataSource", "()Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/profile/ProfileLocalDataSource;", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/payment/PaymentSessionLocalDataSource;", "providePaymentSessionLocalDataSource", "()Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/payment/PaymentSessionLocalDataSource;", "Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManager;", "providePaymentManager", "()Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManager;", "checkInLocalDataSource", "staticContentLocalDataSource", "paymentSessionLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/CleanManager;", "provideCleanManager", "(Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/StaticContentLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/profile/ProfileLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/payment/PaymentSessionLocalDataSource;)Lcom/disney/wdpro/eservices_ui/olci/data/CleanManager;", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "accessManager", "resortManager", "roomCheckInRemoteDataSource", "staticContentRemoteDataSource", "profileRemoteDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;", "checkInStaticCopiesLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/domain/usecase/ValidateLobbyCheckInUseCase;", "validateLobbyCheckInUseCase", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/CheckInRepository;", "provideCheckInRepository", "(Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/checkin/RoomCheckInRemoteDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/content/StaticContentRemoteDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/profile/ProfileRemoteDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/StaticContentLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/profile/ProfileLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/domain/usecase/ValidateLobbyCheckInUseCase;Lcom/disney/wdpro/commons/monitor/v;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;)Lcom/disney/wdpro/eservices_ui/olci/domain/repository/CheckInRepository;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/OlciTermsAndConditionsRepository;", "provideOlciTermsAndConditionsRepository", "(Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;)Lcom/disney/wdpro/eservices_ui/olci/domain/repository/OlciTermsAndConditionsRepository;", "paymentSessionRemoteDataSource", "staticCopiesLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciNewRelicUtils;", "olciNewRelicUtils", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/CreditCardRepository;", "provideCreditCardRepository", "(Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/payment/PaymentSessionLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/payment/PaymentSessionRemoteDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/profile/ProfileLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/eservices_ui/olci/utils/OlciNewRelicUtils;)Lcom/disney/wdpro/eservices_ui/olci/domain/repository/CreditCardRepository;", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;", "preferenceUtils", "executor", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/ResortCheckInRepository;", "provideResortCheckInRepository", "(Lcom/disney/wdpro/commons/monitor/v;Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;)Lcom/disney/wdpro/eservices_ui/olci/domain/repository/ResortCheckInRepository;", "Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;", "avatarApiClient", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/guest/AvatarRemoteDataSource;", "providesAvatarRemoteDataSource", "(Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;)Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/guest/AvatarRemoteDataSource;", "avatarRemoteDataSource", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/PinsRepository;", "providesPinsRepository", "(Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/guest/AvatarRemoteDataSource;Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;)Lcom/disney/wdpro/eservices_ui/olci/domain/repository/PinsRepository;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/RoomRequestRepository;", "providesRoomRequestRepository", "(Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;)Lcom/disney/wdpro/eservices_ui/olci/domain/repository/RoomRequestRepository;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/ResortMessagingRepository;", "providesResortMessagingRepository", "(Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;)Lcom/disney/wdpro/eservices_ui/olci/domain/repository/ResortMessagingRepository;", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/couchbase/repository/OlciCopiesConfigurationRepository;", "olciCopiesConfigurationRepository", "newRelicUtils", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/CheckInStaticCopiesRepository;", "providesCheckInStaticCopiesRepository", "(Lcom/disney/wdpro/eservices_ui/olci/data/datasource/couchbase/repository/OlciCopiesConfigurationRepository;Lcom/disney/wdpro/eservices_ui/olci/utils/OlciNewRelicUtils;)Lcom/disney/wdpro/eservices_ui/olci/domain/repository/CheckInStaticCopiesRepository;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/ArrivalTimeRepository;", "providesArrivalTimeRepository", "(Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/StaticContentLocalDataSource;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;)Lcom/disney/wdpro/eservices_ui/olci/domain/repository/ArrivalTimeRepository;", "arrivalTimeRepository", "Landroidx/lifecycle/r1;", "provideArrivalTimeViewModel", "(Lcom/disney/wdpro/eservices_ui/olci/domain/repository/ArrivalTimeRepository;)Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/AddressRepository;", "providesAddressRepository", "(Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/profile/ProfileLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;)Lcom/disney/wdpro/eservices_ui/olci/domain/repository/AddressRepository;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/OlciSimplPetPolicyRepository;", "providesOlciSimplPetPolicyRepository", "(Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;)Lcom/disney/wdpro/eservices_ui/olci/domain/repository/OlciSimplPetPolicyRepository;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/AddressCountryListRepository;", "providesAddressCountryListRepository", "(Landroid/content/Context;)Lcom/disney/wdpro/eservices_ui/olci/domain/repository/AddressCountryListRepository;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/AddressRegexValidationRepository;", "providesAddressRegexValidationRepository", "(Landroid/content/Context;)Lcom/disney/wdpro/eservices_ui/olci/domain/repository/AddressRegexValidationRepository;", "providePetPolicyViewModel", "(Lcom/disney/wdpro/commons/monitor/v;)Landroidx/lifecycle/r1;", "resortMessagingRepository", "provideResortMessagingViewModel", "(Lcom/disney/wdpro/eservices_ui/olci/domain/repository/ResortMessagingRepository;)Landroidx/lifecycle/r1;", "checkInRepository", "Lcom/disney/wdpro/eservices_ui/olci/domain/usecase/CommitCheckInDataUseCase;", "commitCheckInDataUseCase", "Lcom/disney/wdpro/eservices_ui/olci/domain/usecase/GetOlciCopiesUseCase;", "getOlciCopiesUseCase", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils;", "analyticsUtils", "provideCheckInViewModel", "(Lcom/disney/wdpro/eservices_ui/olci/domain/repository/CheckInRepository;Lcom/disney/wdpro/eservices_ui/olci/utils/OlciNewRelicUtils;Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/eservices_ui/olci/domain/usecase/CommitCheckInDataUseCase;Lcom/disney/wdpro/eservices_ui/olci/domain/usecase/GetOlciCopiesUseCase;Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils;)Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/eservices_ui/olci/utils/RealTimeHelper;", "realTimeHelper", "resortCheckInRepository", "cleanManager", "paymentManager", "provideCResortCheckInViewmodel", "(Lcom/disney/wdpro/eservices_ui/olci/utils/RealTimeHelper;Lcom/disney/wdpro/eservices_ui/olci/domain/repository/ResortCheckInRepository;Lcom/disney/wdpro/eservices_ui/olci/data/CleanManager;Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManager;)Landroidx/lifecycle/r1;", "creditCardRepository", "provideCreditCardViewModel", "(Lcom/disney/wdpro/eservices_ui/olci/domain/repository/CreditCardRepository;Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManager;)Landroidx/lifecycle/r1;", "roomRequestRepository", "provideRoomRequestViewModel", "(Lcom/disney/wdpro/eservices_ui/olci/domain/repository/RoomRequestRepository;)Landroidx/lifecycle/r1;", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "provideResortActivities", "()Ljava/util/Set;", "petPolicyRepository", "provideOlciSimplPetPolicyViewModel", "(Lcom/disney/wdpro/eservices_ui/olci/domain/repository/OlciSimplPetPolicyRepository;)Landroidx/lifecycle/r1;", "provideCheckInStaticCopiesDataSource", "(Landroid/content/Context;)Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;", "addressRepository", "addressCountryListRepository", "addressRegexValidationRepository", "provideAddressViewModel", "(Lcom/disney/wdpro/eservices_ui/olci/domain/repository/AddressRepository;Lcom/disney/wdpro/eservices_ui/olci/domain/repository/AddressCountryListRepository;Lcom/disney/wdpro/eservices_ui/olci/domain/repository/AddressRegexValidationRepository;)Landroidx/lifecycle/r1;", "pinsRepository", "providePinsViewModel", "(Lcom/disney/wdpro/eservices_ui/olci/domain/repository/PinsRepository;)Landroidx/lifecycle/r1;", "providesCheckInConfirmationViewModel", "(Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;)Landroidx/lifecycle/r1;", "providesCheckInErrorViewModel", "olciTermsAndConditionsRepository", "provideOlciTermsAndConditionsViewModel", "(Lcom/disney/wdpro/eservices_ui/olci/domain/repository/OlciTermsAndConditionsRepository;)Landroidx/lifecycle/r1;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResortCheckInModule {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideCheckInLinks$lambda$0(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new IntentNavigationEntry.b(ResortCheckInActivity.INSTANCE.createIntentForCheckIn(context, uri, ResortCheckInActivity.WEB_LINK)).withLoginCheck().m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideCheckInLinks$lambda$1(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new IntentNavigationEntry.b(ResortCheckInActivity.INSTANCE.createIntentToUpdateCheckIn(context, uri, ResortCheckInActivity.WEB_LINK)).withLoginCheck().m();
    }

    @Named("view_models")
    @NotNull
    public final r1 provideAddressViewModel(@NotNull AddressRepository addressRepository, @NotNull AddressCountryListRepository addressCountryListRepository, @NotNull AddressRegexValidationRepository addressRegexValidationRepository) {
        Intrinsics.checkNotNullParameter(addressRepository, "addressRepository");
        Intrinsics.checkNotNullParameter(addressCountryListRepository, "addressCountryListRepository");
        Intrinsics.checkNotNullParameter(addressRegexValidationRepository, "addressRegexValidationRepository");
        return new AddressViewModel(addressRepository, addressCountryListRepository, addressRegexValidationRepository);
    }

    @Named("view_models")
    @NotNull
    public final r1 provideArrivalTimeViewModel(@NotNull ArrivalTimeRepository arrivalTimeRepository) {
        Intrinsics.checkNotNullParameter(arrivalTimeRepository, "arrivalTimeRepository");
        return new ArrivalTimeViewModel(arrivalTimeRepository);
    }

    @NotNull
    public final AvatarManager provideAvatarManager(@NotNull ProxyFactory proxyFactory, @NotNull AvatarManagerImpl avatarManagerImpl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(avatarManagerImpl, "avatarManagerImpl");
        Object objCreateProxy = proxyFactory.createProxy(avatarManagerImpl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (AvatarManager) objCreateProxy;
    }

    @Named("view_models")
    @NotNull
    public final r1 provideCResortCheckInViewmodel(@NotNull RealTimeHelper realTimeHelper, @NotNull ResortCheckInRepository resortCheckInRepository, @NotNull CleanManager cleanManager, @NotNull PaymentManager paymentManager) {
        Intrinsics.checkNotNullParameter(realTimeHelper, "realTimeHelper");
        Intrinsics.checkNotNullParameter(resortCheckInRepository, "resortCheckInRepository");
        Intrinsics.checkNotNullParameter(cleanManager, "cleanManager");
        Intrinsics.checkNotNullParameter(paymentManager, "paymentManager");
        return new ResortCheckInViewmodel(realTimeHelper, resortCheckInRepository, cleanManager, paymentManager);
    }

    @Singleton
    @NotNull
    public final c0 provideCheckInLinks(@NotNull final Context context, @NotNull ResortConfiguration resortConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resortConfiguration, "resortConfiguration");
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        DestinationCode destinationCode = resortConfiguration.getDestinationCode();
        if (StringsKt.equals(destinationCode != null ? destinationCode.getDestinationCode() : null, DestinationCode.WDW.getDestinationCode(), true)) {
            bVar.register(k0.CHECK_IN.getLink(), new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.component.a
                public final Object invoke(Object obj) {
                    return ResortCheckInModule.provideCheckInLinks$lambda$0(context, (Uri) obj);
                }
            });
            bVar.register(k0.UPDATE_CHECK_IN.getLink(), new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.component.b
                public final Object invoke(Object obj) {
                    return ResortCheckInModule.provideCheckInLinks$lambda$1(context, (Uri) obj);
                }
            });
        }
        return bVar;
    }

    @Singleton
    @NotNull
    public final CheckInLocalDataSource provideCheckInLocalDataSource(@NotNull Context context, @NotNull DateTimeUtils dateTimeUtils, @NotNull ProfileLocalDataSource profileLocalDataSource, @NotNull IsAddressCompleteUseCase isAddressCompleteUseCase) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(profileLocalDataSource, "profileLocalDataSource");
        Intrinsics.checkNotNullParameter(isAddressCompleteUseCase, "isAddressCompleteUseCase");
        return new CheckInLocalDataSourceImpl(context, dateTimeUtils, profileLocalDataSource, isAddressCompleteUseCase);
    }

    @NotNull
    public final CheckInManager provideCheckInManager(@NotNull ProxyFactory proxyFactory, @NotNull CheckInManagerImpl checkInManagerImpl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(checkInManagerImpl, "checkInManagerImpl");
        Object objCreateProxy = proxyFactory.createProxy(checkInManagerImpl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (CheckInManager) objCreateProxy;
    }

    @NotNull
    public final CheckInRepository provideCheckInRepository(@NotNull AccessManager accessManager, @NotNull ResortManager resortManager, @NotNull RoomCheckInRemoteDataSource roomCheckInRemoteDataSource, @NotNull StaticContentRemoteDataSource staticContentRemoteDataSource, @NotNull ProfileRemoteDataSource profileRemoteDataSource, @NotNull CheckInLocalDataSource checkInLocalDataSource, @NotNull StaticContentLocalDataSource staticContentLocalDataSource, @NotNull ProfileLocalDataSource profileLocalDataSource, @NotNull CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, @NotNull ValidateLobbyCheckInUseCase validateLobbyCheckInUseCase, @NotNull v reachabilityMonitor, @NotNull AuthenticationManager authenticationManager, @NotNull Executor executors) {
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        Intrinsics.checkNotNullParameter(resortManager, "resortManager");
        Intrinsics.checkNotNullParameter(roomCheckInRemoteDataSource, "roomCheckInRemoteDataSource");
        Intrinsics.checkNotNullParameter(staticContentRemoteDataSource, "staticContentRemoteDataSource");
        Intrinsics.checkNotNullParameter(profileRemoteDataSource, "profileRemoteDataSource");
        Intrinsics.checkNotNullParameter(checkInLocalDataSource, "checkInLocalDataSource");
        Intrinsics.checkNotNullParameter(staticContentLocalDataSource, "staticContentLocalDataSource");
        Intrinsics.checkNotNullParameter(profileLocalDataSource, "profileLocalDataSource");
        Intrinsics.checkNotNullParameter(checkInStaticCopiesLocalDataSource, "checkInStaticCopiesLocalDataSource");
        Intrinsics.checkNotNullParameter(validateLobbyCheckInUseCase, "validateLobbyCheckInUseCase");
        Intrinsics.checkNotNullParameter(reachabilityMonitor, "reachabilityMonitor");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(executors, "executors");
        return new CheckInRepositoryImpl(accessManager, resortManager, roomCheckInRemoteDataSource, staticContentRemoteDataSource, profileRemoteDataSource, checkInLocalDataSource, staticContentLocalDataSource, profileLocalDataSource, checkInStaticCopiesLocalDataSource, validateLobbyCheckInUseCase, reachabilityMonitor, authenticationManager, executors);
    }

    @NotNull
    public final CheckInStaticContentApiClient provideCheckInStaticContentApiClient(@NotNull ProxyFactory proxyFactory, @NotNull CheckInStaticContentApiClientImpl checkInStaticContentApiClientImpl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(checkInStaticContentApiClientImpl, "checkInStaticContentApiClientImpl");
        Object objCreateProxy = proxyFactory.createProxy(checkInStaticContentApiClientImpl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (CheckInStaticContentApiClient) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final CheckInStaticCopiesLocalDataSource provideCheckInStaticCopiesDataSource(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new CheckInStaticCopiesLocalDataSourceImpl(context);
    }

    @Named("view_models")
    @NotNull
    public final r1 provideCheckInViewModel(@NotNull CheckInRepository checkInRepository, @NotNull OlciNewRelicUtils olciNewRelicUtils, @NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull CommitCheckInDataUseCase commitCheckInDataUseCase, @NotNull GetOlciCopiesUseCase getOlciCopiesUseCase, @NotNull OlciAnalyticsUtils analyticsUtils) {
        Intrinsics.checkNotNullParameter(checkInRepository, "checkInRepository");
        Intrinsics.checkNotNullParameter(olciNewRelicUtils, "olciNewRelicUtils");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(commitCheckInDataUseCase, "commitCheckInDataUseCase");
        Intrinsics.checkNotNullParameter(getOlciCopiesUseCase, "getOlciCopiesUseCase");
        Intrinsics.checkNotNullParameter(analyticsUtils, "analyticsUtils");
        return new CheckInViewModel(checkInRepository, olciNewRelicUtils, profileUserInfoManager, commitCheckInDataUseCase, getOlciCopiesUseCase, analyticsUtils);
    }

    @NotNull
    public final CleanManager provideCleanManager(@NotNull CheckInLocalDataSource checkInLocalDataSource, @NotNull StaticContentLocalDataSource staticContentLocalDataSource, @NotNull ProfileLocalDataSource profileLocalDataSource, @NotNull PaymentSessionLocalDataSource paymentSessionLocalDataSource) {
        Intrinsics.checkNotNullParameter(checkInLocalDataSource, "checkInLocalDataSource");
        Intrinsics.checkNotNullParameter(staticContentLocalDataSource, "staticContentLocalDataSource");
        Intrinsics.checkNotNullParameter(profileLocalDataSource, "profileLocalDataSource");
        Intrinsics.checkNotNullParameter(paymentSessionLocalDataSource, "paymentSessionLocalDataSource");
        return new CleanManager(checkInLocalDataSource, staticContentLocalDataSource, profileLocalDataSource, paymentSessionLocalDataSource);
    }

    @NotNull
    public final CreditCardRepository provideCreditCardRepository(@NotNull PaymentSessionLocalDataSource paymentSessionLocalDataSource, @NotNull PaymentSessionRemoteDataSource paymentSessionRemoteDataSource, @NotNull CheckInLocalDataSource checkInLocalDataSource, @NotNull ProfileLocalDataSource profileLocalDataSource, @NotNull CheckInStaticCopiesLocalDataSource staticCopiesLocalDataSource, @NotNull DateTimeUtils dateTimeUtils, @NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull OlciNewRelicUtils olciNewRelicUtils) {
        Intrinsics.checkNotNullParameter(paymentSessionLocalDataSource, "paymentSessionLocalDataSource");
        Intrinsics.checkNotNullParameter(paymentSessionRemoteDataSource, "paymentSessionRemoteDataSource");
        Intrinsics.checkNotNullParameter(checkInLocalDataSource, "checkInLocalDataSource");
        Intrinsics.checkNotNullParameter(profileLocalDataSource, "profileLocalDataSource");
        Intrinsics.checkNotNullParameter(staticCopiesLocalDataSource, "staticCopiesLocalDataSource");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(olciNewRelicUtils, "olciNewRelicUtils");
        return new CreditCardRepositoryImpl(paymentSessionRemoteDataSource, paymentSessionLocalDataSource, checkInLocalDataSource, staticCopiesLocalDataSource, profileLocalDataSource, dateTimeUtils, profileUserInfoManager, olciNewRelicUtils);
    }

    @Named("view_models")
    @NotNull
    public final r1 provideCreditCardViewModel(@NotNull CreditCardRepository creditCardRepository, @NotNull PaymentManager paymentManager) {
        Intrinsics.checkNotNullParameter(creditCardRepository, "creditCardRepository");
        Intrinsics.checkNotNullParameter(paymentManager, "paymentManager");
        return new CreditCardViewModel(creditCardRepository, paymentManager);
    }

    @NotNull
    public final GuestCheckInDetails.Builder provideGuestCheckInDetailsBuilder() {
        return new GuestCheckInDetails.Builder();
    }

    @Named("view_models")
    @NotNull
    public final r1 provideOlciSimplPetPolicyViewModel(@NotNull OlciSimplPetPolicyRepository petPolicyRepository) {
        Intrinsics.checkNotNullParameter(petPolicyRepository, "petPolicyRepository");
        return new OlciSimplPetPolicyViewModel(petPolicyRepository);
    }

    @NotNull
    public final OlciTermsAndConditionsRepository provideOlciTermsAndConditionsRepository(@NotNull CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, @NotNull CheckInLocalDataSource checkInLocalDataSource) {
        Intrinsics.checkNotNullParameter(checkInStaticCopiesLocalDataSource, "checkInStaticCopiesLocalDataSource");
        Intrinsics.checkNotNullParameter(checkInLocalDataSource, "checkInLocalDataSource");
        return new OlciTermsAndConditionsRepositoryImpl(checkInStaticCopiesLocalDataSource, checkInLocalDataSource);
    }

    @Named("view_models")
    @NotNull
    public final r1 provideOlciTermsAndConditionsViewModel(@NotNull OlciTermsAndConditionsRepository olciTermsAndConditionsRepository) {
        Intrinsics.checkNotNullParameter(olciTermsAndConditionsRepository, "olciTermsAndConditionsRepository");
        return new OlciTermsAndConditionsViewModel(olciTermsAndConditionsRepository);
    }

    @Singleton
    @NotNull
    public final PaymentManager providePaymentManager() {
        return new PaymentManagerImpl();
    }

    @NotNull
    public final PaymentSessionApiClient providePaymentSessionApiClient(@NotNull ProxyFactory proxyFactory, @NotNull PaymentSessionApiClientImpl paymentSessionApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(paymentSessionApiClient, "paymentSessionApiClient");
        Object objCreateProxy = proxyFactory.createProxy(paymentSessionApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (PaymentSessionApiClient) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final PaymentSessionLocalDataSource providePaymentSessionLocalDataSource() {
        return new PaymentSessionLocalDataSourceImpl();
    }

    @NotNull
    public final PaymentSessionRemoteDataSource providePaymentSessionRemoteDataSource(@NotNull PaymentSessionApiClient paymentSessionApiClient, @NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull Executor executors) {
        Intrinsics.checkNotNullParameter(paymentSessionApiClient, "paymentSessionApiClient");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(executors, "executors");
        return new PaymentSessionRemoteDataSourceImpl(paymentSessionApiClient, profileUserInfoManager, executors);
    }

    @Named("view_models")
    @NotNull
    public final r1 providePetPolicyViewModel(@NotNull v reachabilityMonitor) {
        Intrinsics.checkNotNullParameter(reachabilityMonitor, "reachabilityMonitor");
        return new PetPolicyViewModel(reachabilityMonitor);
    }

    @Named("view_models")
    @NotNull
    public final r1 providePinsViewModel(@NotNull PinsRepository pinsRepository) {
        Intrinsics.checkNotNullParameter(pinsRepository, "pinsRepository");
        return new PinsViewModel(pinsRepository);
    }

    @Singleton
    @NotNull
    public final ProfileLocalDataSource provideProfileLocalDataSource() {
        return new ProfileLocalDataSourceImpl();
    }

    @NotNull
    public final ProfileRemoteDataSource provideProfileRemoteDataSource(@NotNull UserApiClient userApiClient, @NotNull AuthenticationManager authenticationManager, @NotNull Executor executors) {
        Intrinsics.checkNotNullParameter(userApiClient, "userApiClient");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(executors, "executors");
        return new ProfileRemoteDataSourceImpl(userApiClient, authenticationManager, executors);
    }

    @Named("ExcludedActivities")
    @NotNull
    public final Set<Class<? extends Activity>> provideResortActivities() {
        return SetsKt.setOf(ResortCheckInActivity.class);
    }

    @NotNull
    public final ResortCheckInRepository provideResortCheckInRepository(@NotNull v reachabilityMonitor, @NotNull ResortManager resortManager, @NotNull CheckInLocalDataSource checkInLocalDataSource, @NotNull CommonPreferencesUtils preferenceUtils, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(reachabilityMonitor, "reachabilityMonitor");
        Intrinsics.checkNotNullParameter(resortManager, "resortManager");
        Intrinsics.checkNotNullParameter(checkInLocalDataSource, "checkInLocalDataSource");
        Intrinsics.checkNotNullParameter(preferenceUtils, "preferenceUtils");
        Intrinsics.checkNotNullParameter(executor, "executor");
        return new ResortCheckInRepositoryImpl(reachabilityMonitor, resortManager, checkInLocalDataSource, preferenceUtils, executor);
    }

    @NotNull
    public final ResortManager provideResortManager(@NotNull ProxyFactory proxyFactory, @NotNull ResortManagerImpl resortManagerImpl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(resortManagerImpl, "resortManagerImpl");
        Object objCreateProxy = proxyFactory.createProxy(resortManagerImpl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (ResortManager) objCreateProxy;
    }

    @Named("view_models")
    @NotNull
    public final r1 provideResortMessagingViewModel(@NotNull ResortMessagingRepository resortMessagingRepository) {
        Intrinsics.checkNotNullParameter(resortMessagingRepository, "resortMessagingRepository");
        return new ResortMessagingViewModel(resortMessagingRepository);
    }

    @NotNull
    public final RoomCheckInApiClient provideRoomCheckInApiClient(@NotNull ProxyFactory proxyFactory, @NotNull RoomCheckInApiClientImpl roomCheckInApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(roomCheckInApiClient, "roomCheckInApiClient");
        Object objCreateProxy = proxyFactory.createProxy(roomCheckInApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (RoomCheckInApiClient) objCreateProxy;
    }

    @NotNull
    public final RoomCheckInRemoteDataSource provideRoomCheckInRemoteDataSource(@NotNull RoomCheckInApiClient roomCheckInApiClient, @NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull Executor executors) {
        Intrinsics.checkNotNullParameter(roomCheckInApiClient, "roomCheckInApiClient");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(executors, "executors");
        return new RoomCheckInRemoteDataSourceImpl(roomCheckInApiClient, profileUserInfoManager, executors);
    }

    @Named("view_models")
    @NotNull
    public final r1 provideRoomRequestViewModel(@NotNull RoomRequestRepository roomRequestRepository) {
        Intrinsics.checkNotNullParameter(roomRequestRepository, "roomRequestRepository");
        return new RoomRequestViewModel(roomRequestRepository);
    }

    @Singleton
    @NotNull
    public final StaticContentLocalDataSource provideStaticContentLocalDataSource() {
        return new StaticContentLocalDataSourceImpl();
    }

    @NotNull
    public final StaticContentRemoteDataSource provideStaticContentRemoteDataSource(@NotNull CheckInStaticContentApiClient checkInStaticContentApiClient, @NotNull Executor executors) {
        Intrinsics.checkNotNullParameter(checkInStaticContentApiClient, "checkInStaticContentApiClient");
        Intrinsics.checkNotNullParameter(executors, "executors");
        return new StaticContentRemoteDataSourceImpl(checkInStaticContentApiClient, executors);
    }

    @NotNull
    public final AddressCountryListRepository providesAddressCountryListRepository(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AddressCountryListRepositoryImpl(context);
    }

    @NotNull
    public final AddressRegexValidationRepository providesAddressRegexValidationRepository(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AddressRegexValidationRepositoryImpl(context);
    }

    @NotNull
    public final AddressRepository providesAddressRepository(@NotNull CheckInLocalDataSource checkInLocalDataSource, @NotNull ProfileLocalDataSource profileLocalDataSource, @NotNull CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource) {
        Intrinsics.checkNotNullParameter(checkInLocalDataSource, "checkInLocalDataSource");
        Intrinsics.checkNotNullParameter(profileLocalDataSource, "profileLocalDataSource");
        Intrinsics.checkNotNullParameter(checkInStaticCopiesLocalDataSource, "checkInStaticCopiesLocalDataSource");
        return new AddressRepositoryImpl(checkInLocalDataSource, profileLocalDataSource, checkInStaticCopiesLocalDataSource);
    }

    @NotNull
    public final ArrivalTimeRepository providesArrivalTimeRepository(@NotNull CheckInLocalDataSource checkInLocalDataSource, @NotNull CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, @NotNull StaticContentLocalDataSource staticContentLocalDataSource, @NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(checkInLocalDataSource, "checkInLocalDataSource");
        Intrinsics.checkNotNullParameter(checkInStaticCopiesLocalDataSource, "checkInStaticCopiesLocalDataSource");
        Intrinsics.checkNotNullParameter(staticContentLocalDataSource, "staticContentLocalDataSource");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        return new ArrivalTimeRepositoryImpl(checkInLocalDataSource, checkInStaticCopiesLocalDataSource, staticContentLocalDataSource, dateTimeUtils);
    }

    @NotNull
    public final AvatarRemoteDataSource providesAvatarRemoteDataSource(@NotNull AvatarApiClient avatarApiClient) {
        Intrinsics.checkNotNullParameter(avatarApiClient, "avatarApiClient");
        return new AvatarRemoteDataSourceImpl(avatarApiClient);
    }

    @Named("view_models")
    @NotNull
    public final r1 providesCheckInConfirmationViewModel(@NotNull CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource) {
        Intrinsics.checkNotNullParameter(checkInStaticCopiesLocalDataSource, "checkInStaticCopiesLocalDataSource");
        return new CheckInConfirmationViewModel(checkInStaticCopiesLocalDataSource);
    }

    @Named("view_models")
    @NotNull
    public final r1 providesCheckInErrorViewModel(@NotNull CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource) {
        Intrinsics.checkNotNullParameter(checkInStaticCopiesLocalDataSource, "checkInStaticCopiesLocalDataSource");
        return new CheckInErrorViewModel(checkInStaticCopiesLocalDataSource);
    }

    @NotNull
    public final CheckInStaticCopiesRepository providesCheckInStaticCopiesRepository(@NotNull OlciCopiesConfigurationRepository olciCopiesConfigurationRepository, @NotNull OlciNewRelicUtils newRelicUtils) {
        Intrinsics.checkNotNullParameter(olciCopiesConfigurationRepository, "olciCopiesConfigurationRepository");
        Intrinsics.checkNotNullParameter(newRelicUtils, "newRelicUtils");
        return new CheckInStaticCopiesRepositoryImpl(olciCopiesConfigurationRepository, newRelicUtils);
    }

    @NotNull
    public final OlciSimplPetPolicyRepository providesOlciSimplPetPolicyRepository(@NotNull CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, @NotNull CheckInLocalDataSource checkInLocalDataSource) {
        Intrinsics.checkNotNullParameter(checkInStaticCopiesLocalDataSource, "checkInStaticCopiesLocalDataSource");
        Intrinsics.checkNotNullParameter(checkInLocalDataSource, "checkInLocalDataSource");
        return new OlciSimplPetPolicyRepositoryImpl(checkInStaticCopiesLocalDataSource, checkInLocalDataSource);
    }

    @NotNull
    public final PinsRepository providesPinsRepository(@NotNull CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, @NotNull CheckInLocalDataSource checkInLocalDataSource, @NotNull AvatarRemoteDataSource avatarRemoteDataSource, @NotNull ProfileUserInfoManager profileUserInfoManager) {
        Intrinsics.checkNotNullParameter(checkInStaticCopiesLocalDataSource, "checkInStaticCopiesLocalDataSource");
        Intrinsics.checkNotNullParameter(checkInLocalDataSource, "checkInLocalDataSource");
        Intrinsics.checkNotNullParameter(avatarRemoteDataSource, "avatarRemoteDataSource");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        return new PinsRepositoryImpl(checkInLocalDataSource, checkInStaticCopiesLocalDataSource, avatarRemoteDataSource, profileUserInfoManager);
    }

    @NotNull
    public final ResortMessagingRepository providesResortMessagingRepository(@NotNull CheckInLocalDataSource checkInLocalDataSource, @NotNull CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource) {
        Intrinsics.checkNotNullParameter(checkInLocalDataSource, "checkInLocalDataSource");
        Intrinsics.checkNotNullParameter(checkInStaticCopiesLocalDataSource, "checkInStaticCopiesLocalDataSource");
        return new ResortMessagingRepositoryImpl(checkInLocalDataSource, checkInStaticCopiesLocalDataSource);
    }

    @NotNull
    public final RoomRequestRepository providesRoomRequestRepository(@NotNull CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, @NotNull CheckInLocalDataSource checkInLocalDataSource) {
        Intrinsics.checkNotNullParameter(checkInStaticCopiesLocalDataSource, "checkInStaticCopiesLocalDataSource");
        Intrinsics.checkNotNullParameter(checkInLocalDataSource, "checkInLocalDataSource");
        return new RoomRequestRepositoryImpl(checkInLocalDataSource, checkInStaticCopiesLocalDataSource);
    }
}
