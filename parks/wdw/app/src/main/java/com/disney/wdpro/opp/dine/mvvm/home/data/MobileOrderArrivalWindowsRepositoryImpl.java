package com.disney.wdpro.opp.dine.mvvm.home.data;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.data.services.arrival.ArrivalWindowServiceApiClient;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.data.services.arrival.model.FreezeArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ModifyArrivalWindowRequestModel;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ModifyArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ThawArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.mvvm.core.di.MobileOrderLocationsRepositoryModule;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderArrivalWindowsRepository;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import java.io.IOException;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import oq.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Singleton
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B#\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ(\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J8\u0010\u0018\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!¨\u0006#"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/data/MobileOrderArrivalWindowsRepositoryImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderArrivalWindowsRepository;", "Loq/b;", "dispatcherProvider", "Lcom/disney/wdpro/opp/dine/data/services/arrival/ArrivalWindowServiceApiClient;", "apiClient", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "<init>", "(Loq/b;Lcom/disney/wdpro/opp/dine/data/services/arrival/ArrivalWindowServiceApiClient;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "offerId", "swid", "facilityId", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/FreezeArrivalWindowResponseModel;", "freeze", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestId", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ThawArrivalWindowResponseModel;", "thawArrivalWindow", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startTime", "endTime", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowResponseModel;", "getArrivalWindowsByFacility", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowRequestModel;", "modifyArrivalWindowRequestModel", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowResponseModel;", "updateArrivalWindows", "(Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowRequestModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Loq/b;", "Lcom/disney/wdpro/opp/dine/data/services/arrival/ArrivalWindowServiceApiClient;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderArrivalWindowsRepositoryImpl implements MobileOrderArrivalWindowsRepository {

    @NotNull
    private static final String EMPTY_REQUEST_ID_ERROR_MESSAGE = "Request id must not be null or empty";

    @NotNull
    private final ArrivalWindowServiceApiClient apiClient;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final b dispatcherProvider;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/data/MobileOrderArrivalWindowsRepositoryImpl$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "EMPTY_REQUEST_ID_ERROR_MESSAGE", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.data.MobileOrderArrivalWindowsRepositoryImpl$freeze$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/FreezeArrivalWindowResponseModel;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/opp/dine/data/services/arrival/model/FreezeArrivalWindowResponseModel;"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.data.MobileOrderArrivalWindowsRepositoryImpl$freeze$2", f = "MobileOrderArrivalWindowsRepositoryImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super FreezeArrivalWindowResponseModel>, Object> {
        final /* synthetic */ String $facilityId;
        final /* synthetic */ String $offerId;
        final /* synthetic */ String $swid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, String str3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$offerId = str;
            this.$swid = str2;
            this.$facilityId = str3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderArrivalWindowsRepositoryImpl.this.new AnonymousClass2(this.$offerId, this.$swid, this.$facilityId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return MobileOrderArrivalWindowsRepositoryImpl.this.apiClient.freezeArrivalWindow(this.$offerId, this.$swid, this.$facilityId);
        }

        public final Object invoke(p0 p0Var, Continuation<? super FreezeArrivalWindowResponseModel> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.data.MobileOrderArrivalWindowsRepositoryImpl$getArrivalWindowsByFacility$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowResponseModel;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowResponseModel;"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.data.MobileOrderArrivalWindowsRepositoryImpl$getArrivalWindowsByFacility$2", f = "MobileOrderArrivalWindowsRepositoryImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00272 extends SuspendLambda implements Function2<p0, Continuation<? super ArrivalWindowResponseModel>, Object> {
        final /* synthetic */ String $endTime;
        final /* synthetic */ String $facilityId;
        final /* synthetic */ String $startTime;
        final /* synthetic */ String $swid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00272(String str, String str2, String str3, String str4, Continuation<? super C00272> continuation) {
            super(2, continuation);
            this.$facilityId = str;
            this.$swid = str2;
            this.$startTime = str3;
            this.$endTime = str4;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderArrivalWindowsRepositoryImpl.this.new C00272(this.$facilityId, this.$swid, this.$startTime, this.$endTime, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return MobileOrderArrivalWindowsRepositoryImpl.this.apiClient.getArrivalWindowsByFacility(this.$facilityId, this.$swid, this.$startTime, this.$endTime, true);
        }

        public final Object invoke(p0 p0Var, Continuation<? super ArrivalWindowResponseModel> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.data.MobileOrderArrivalWindowsRepositoryImpl$updateArrivalWindows$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowResponseModel;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowResponseModel;"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.data.MobileOrderArrivalWindowsRepositoryImpl$updateArrivalWindows$2", f = "MobileOrderArrivalWindowsRepositoryImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00282 extends SuspendLambda implements Function2<p0, Continuation<? super ModifyArrivalWindowResponseModel>, Object> {
        final /* synthetic */ ModifyArrivalWindowRequestModel $modifyArrivalWindowRequestModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00282(ModifyArrivalWindowRequestModel modifyArrivalWindowRequestModel, Continuation<? super C00282> continuation) {
            super(2, continuation);
            this.$modifyArrivalWindowRequestModel = modifyArrivalWindowRequestModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderArrivalWindowsRepositoryImpl.this.new C00282(this.$modifyArrivalWindowRequestModel, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return MobileOrderArrivalWindowsRepositoryImpl.this.apiClient.modifyGuestArrivalWindow(a.a(MobileOrderArrivalWindowsRepositoryImpl.this.authenticationManager), this.$modifyArrivalWindowRequestModel);
        }

        public final Object invoke(p0 p0Var, Continuation<? super ModifyArrivalWindowResponseModel> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MobileOrderArrivalWindowsRepositoryImpl(@Named(MobileOrderLocationsRepositoryModule.MO_DISPATCHER_PROVIDER) @NotNull b bVar, @NotNull ArrivalWindowServiceApiClient arrivalWindowServiceApiClient, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(arrivalWindowServiceApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.dispatcherProvider = bVar;
        this.apiClient = arrivalWindowServiceApiClient;
        this.authenticationManager = authenticationManager;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderArrivalWindowsRepository
    @Nullable
    public Object freeze(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super FreezeArrivalWindowResponseModel> continuation) {
        return i.g(this.dispatcherProvider.io(), new AnonymousClass2(str, str2, str3, null), continuation);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderArrivalWindowsRepository
    @Nullable
    public Object getArrivalWindowsByFacility(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull Continuation<? super ArrivalWindowResponseModel> continuation) {
        return i.g(this.dispatcherProvider.io(), new C00272(str, str2, str3, str4, null), continuation);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderArrivalWindowsRepository
    @Nullable
    public Object thawArrivalWindow(@Nullable String str, @NotNull Continuation<? super ThawArrivalWindowResponseModel> continuation) throws IOException {
        if (str == null || StringsKt.isBlank(str)) {
            throw new IOException(EMPTY_REQUEST_ID_ERROR_MESSAGE);
        }
        return this.apiClient.thawArrivalWindows(str, (String) null);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderArrivalWindowsRepository
    @Nullable
    public Object updateArrivalWindows(@NotNull ModifyArrivalWindowRequestModel modifyArrivalWindowRequestModel, @NotNull Continuation<? super ModifyArrivalWindowResponseModel> continuation) {
        return i.g(this.dispatcherProvider.io(), new C00282(modifyArrivalWindowRequestModel, null), continuation);
    }
}
