package com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl;

import a80.b;
import com.disney.wdpro.eservices_ui.commons.utils.CommonPreferencesUtils;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.resort.self_encode.data.local.SelfEncodeConfiguration;
import com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.models.SelfEncodeConfigurationModel;
import com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.models.SelfEncodeModel;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.EncodingDetails;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.EncodingStatusRequest;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.GuestIdentifier;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.MediaIdentifier;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.ReservationReferences;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.SelfEncode;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.SelfEncodeEligibleResponse;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.SelfEncodeParams;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.TrackRequest;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.TrackResponse;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodeApiClient;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodingApiClient;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodingConfigurationRepository;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodingRepository;
import com.disney.wdpro.eservices_ui.resort.utils.Result;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u0001BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0012¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0012¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0012¢\u0006\u0004\b!\u0010\"J)\u0010'\u001a\u00020&2\u0006\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u001c2\b\u0010%\u001a\u0004\u0018\u00010\u001eH\u0012¢\u0006\u0004\b'\u0010(J/\u0010-\u001a\u00020,2\u0006\u0010$\u001a\u00020)2\u0006\u0010#\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020\u001cH\u0012¢\u0006\u0004\b-\u0010.J'\u00103\u001a\u0002022\u0006\u0010*\u001a\u00020\u001c2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u001cH\u0012¢\u0006\u0004\b3\u00104J\u0016\u00105\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0096@¢\u0006\u0004\b5\u00106J.\u00108\u001a\b\u0012\u0004\u0012\u0002070\u00162\u0006\u0010$\u001a\u00020)2\u0006\u0010#\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b8\u00109J.\u0010:\u001a\b\u0012\u0004\u0012\u00020)0\u00162\u0006\u0010*\u001a\u00020\u001c2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b:\u0010;J0\u0010=\u001a\b\u0012\u0004\u0012\u00020<0\u00162\u0006\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u001c2\b\u0010%\u001a\u0004\u0018\u00010\u001eH\u0096@¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010?R\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010@R\u0014\u0010\u0007\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010AR\u0014\u0010\t\u001a\u00020\b8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\t\u0010BR\u0014\u0010\u000b\u001a\u00020\n8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010CR\u0014\u0010\r\u001a\u00020\f8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\r\u0010DR\u0014\u0010\u000f\u001a\u00020\u000e8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010ER\u0014\u0010\u0011\u001a\u00020\u00108\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010F¨\u0006G"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/data/remote/impl/SelfEncodingRepositoryImpl;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/SelfEncodingRepository;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "executor", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/data/local/SelfEncodeConfiguration;", "selfEncodeConfiguration", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/SelfEncodingConfigurationRepository;", "selfEncodingConfigurationRepository", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/SelfEncodeApiClient;", "selfEncodeApiClient", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;", "preferencesUtils", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/SelfEncodingApiClient;", "selfEncodingApiClient", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;Lcom/disney/wdpro/eservices_ui/resort/self_encode/data/local/SelfEncodeConfiguration;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/SelfEncodingConfigurationRepository;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/SelfEncodeApiClient;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/SelfEncodingApiClient;)V", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/data/remote/models/SelfEncodeConfigurationModel;", "configuration", "Lcom/disney/wdpro/eservices_ui/resort/utils/Result;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;", "fillSelfEncodeModel", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/data/remote/models/SelfEncodeConfigurationModel;)Lcom/disney/wdpro/eservices_ui/resort/utils/Result;", "getDefaultSelfEncodeModel", "()Lcom/disney/wdpro/eservices_ui/resort/utils/Result;", "", "reservationNumber", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "reservation", "", "isValidSelfEncodeReservation", "(Ljava/lang/String;Lcom/disney/wdpro/service/model/resort/ResortItem;)Z", "reservationId", "facilityId", "resortItem", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeParams;", "createInput", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/service/model/resort/ResortItem;)Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeParams;", "", "mediaIdentifier", "userSwid", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/TrackRequest;", "generateTrackRequest", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/TrackRequest;", "La80/b;", "encodingStatus", "encodingMessage", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodingStatusRequest;", "generateEncodeStatusRequest", "(Ljava/lang/String;La80/b;Ljava/lang/String;)Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodingStatusRequest;", "getSelfEncodeModel", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/TrackResponse;", "trackAsync", "(ILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "encodeStatusAsync", "(Ljava/lang/String;La80/b;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeEligibleResponse;", "encodeEligibilityAsync", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/service/model/resort/ResortItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/data/local/SelfEncodeConfiguration;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/SelfEncodingConfigurationRepository;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/SelfEncodeApiClient;", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/SelfEncodingApiClient;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelfEncodingRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelfEncodingRepositoryImpl.kt\ncom/disney/wdpro/eservices_ui/resort/self_encode/data/remote/impl/SelfEncodingRepositoryImpl\n+ 2 TransformationUtils.kt\ncom/disney/wdpro/eservices_ui/resort/utils/TransformationUtilsKt\n*L\n1#1,193:1\n8#2,3:194\n*S KotlinDebug\n*F\n+ 1 SelfEncodingRepositoryImpl.kt\ncom/disney/wdpro/eservices_ui/resort/self_encode/data/remote/impl/SelfEncodingRepositoryImpl\n*L\n67#1:194,3\n*E\n"})
public class SelfEncodingRepositoryImpl implements SelfEncodingRepository {

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final Executor executor;

    @NotNull
    private final CommonPreferencesUtils preferencesUtils;

    @NotNull
    private final SelfEncodeApiClient selfEncodeApiClient;

    @NotNull
    private final SelfEncodeConfiguration selfEncodeConfiguration;

    @NotNull
    private final SelfEncodingApiClient selfEncodingApiClient;

    @NotNull
    private final SelfEncodingConfigurationRepository selfEncodingConfigurationRepository;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl.SelfEncodingRepositoryImpl$encodeEligibilityAsync$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/eservices_ui/resort/utils/Result;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeEligibleResponse;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl.SelfEncodingRepositoryImpl$encodeEligibilityAsync$2", f = "SelfEncodingRepositoryImpl.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Result<? extends SelfEncodeEligibleResponse>>, Object> {
        final /* synthetic */ String $facilityId;
        final /* synthetic */ String $reservationId;
        final /* synthetic */ ResortItem $resortItem;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, ResortItem resortItem, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$reservationId = str;
            this.$facilityId = str2;
            this.$resortItem = resortItem;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SelfEncodingRepositoryImpl.this.new AnonymousClass2(this.$reservationId, this.$facilityId, this.$resortItem, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    w0<SelfEncodeEligibleResponse> w0VarSelfEncodingEligibleAsync = SelfEncodingRepositoryImpl.this.selfEncodingApiClient.selfEncodingEligibleAsync(SelfEncodingRepositoryImpl.this.createInput(this.$reservationId, this.$facilityId, this.$resortItem));
                    this.label = 1;
                    obj = w0VarSelfEncodingEligibleAsync.await(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return new Result.Success((SelfEncodeEligibleResponse) obj);
            } catch (IOException e) {
                return new Result.Failure(e);
            }
        }

        public final Object invoke(Continuation<? super Result<? extends SelfEncodeEligibleResponse>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl.SelfEncodingRepositoryImpl$encodeStatusAsync$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/eservices_ui/resort/utils/Result;", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl.SelfEncodingRepositoryImpl$encodeStatusAsync$2", f = "SelfEncodingRepositoryImpl.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02512 extends SuspendLambda implements Function1<Continuation<? super Result<? extends Integer>>, Object> {
        final /* synthetic */ String $encodingMessage;
        final /* synthetic */ b $encodingStatus;
        final /* synthetic */ String $mediaIdentifier;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02512(String str, b bVar, String str2, Continuation<? super C02512> continuation) {
            super(1, continuation);
            this.$mediaIdentifier = str;
            this.$encodingStatus = bVar;
            this.$encodingMessage = str2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SelfEncodingRepositoryImpl.this.new C02512(this.$mediaIdentifier, this.$encodingStatus, this.$encodingMessage, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    w0<Integer> w0VarEncodeStatusAsync = SelfEncodingRepositoryImpl.this.selfEncodeApiClient.encodeStatusAsync(SelfEncodingRepositoryImpl.this.generateEncodeStatusRequest(this.$mediaIdentifier, this.$encodingStatus, this.$encodingMessage));
                    this.label = 1;
                    obj = w0VarEncodeStatusAsync.await(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return new Result.Success(obj);
            } catch (IOException e) {
                e.getLocalizedMessage();
                return new Result.Failure(e);
            }
        }

        public final Object invoke(Continuation<? super Result<Integer>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl.SelfEncodingRepositoryImpl$getSelfEncodeModel$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/eservices_ui/resort/utils/Result;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl.SelfEncodingRepositoryImpl$getSelfEncodeModel$2", f = "SelfEncodingRepositoryImpl.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02522 extends SuspendLambda implements Function1<Continuation<? super Result<? extends SelfEncode>>, Object> {
        int label;

        C02522(Continuation<? super C02522> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SelfEncodingRepositoryImpl.this.new C02522(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Result resultFillSelfEncodeModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SelfEncodingConfigurationRepository selfEncodingConfigurationRepository = SelfEncodingRepositoryImpl.this.selfEncodingConfigurationRepository;
                this.label = 1;
                obj = selfEncodingConfigurationRepository.getConfiguration(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            SelfEncodeConfigurationModel selfEncodeConfigurationModel = (SelfEncodeConfigurationModel) obj;
            return (selfEncodeConfigurationModel == null || (resultFillSelfEncodeModel = SelfEncodingRepositoryImpl.this.fillSelfEncodeModel(selfEncodeConfigurationModel)) == null) ? SelfEncodingRepositoryImpl.this.getDefaultSelfEncodeModel() : resultFillSelfEncodeModel;
        }

        public final Object invoke(Continuation<? super Result<SelfEncode>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl.SelfEncodingRepositoryImpl$trackAsync$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/eservices_ui/resort/utils/Result;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/TrackResponse;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl.SelfEncodingRepositoryImpl$trackAsync$2", f = "SelfEncodingRepositoryImpl.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02532 extends SuspendLambda implements Function1<Continuation<? super Result<? extends TrackResponse>>, Object> {
        final /* synthetic */ int $facilityId;
        final /* synthetic */ String $mediaIdentifier;
        final /* synthetic */ String $reservationId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02532(int i, String str, String str2, Continuation<? super C02532> continuation) {
            super(1, continuation);
            this.$facilityId = i;
            this.$reservationId = str;
            this.$mediaIdentifier = str2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SelfEncodingRepositoryImpl.this.new C02532(this.$facilityId, this.$reservationId, this.$mediaIdentifier, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SelfEncodeApiClient selfEncodeApiClient = SelfEncodingRepositoryImpl.this.selfEncodeApiClient;
                    SelfEncodingRepositoryImpl selfEncodingRepositoryImpl = SelfEncodingRepositoryImpl.this;
                    int i2 = this.$facilityId;
                    String str = this.$reservationId;
                    String str2 = this.$mediaIdentifier;
                    String userSwid = selfEncodingRepositoryImpl.authenticationManager.getUserSwid();
                    if (userSwid == null) {
                        userSwid = "";
                    }
                    w0<TrackResponse> w0VarTrackAsync = selfEncodeApiClient.trackAsync(selfEncodingRepositoryImpl.generateTrackRequest(i2, str, str2, userSwid));
                    this.label = 1;
                    obj = w0VarTrackAsync.await(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return new Result.Success(obj);
            } catch (IOException e) {
                e.getLocalizedMessage();
                return new Result.Failure(e);
            }
        }

        public final Object invoke(Continuation<? super Result<? extends TrackResponse>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public SelfEncodingRepositoryImpl(@NotNull AuthenticationManager authenticationManager, @NotNull Executor executor, @NotNull SelfEncodeConfiguration selfEncodeConfiguration, @NotNull SelfEncodingConfigurationRepository selfEncodingConfigurationRepository, @NotNull SelfEncodeApiClient selfEncodeApiClient, @NotNull DateTimeUtils dateTimeUtils, @NotNull CommonPreferencesUtils commonPreferencesUtils, @NotNull SelfEncodingApiClient selfEncodingApiClient) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(selfEncodeConfiguration, "selfEncodeConfiguration");
        Intrinsics.checkNotNullParameter(selfEncodingConfigurationRepository, "selfEncodingConfigurationRepository");
        Intrinsics.checkNotNullParameter(selfEncodeApiClient, "selfEncodeApiClient");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(commonPreferencesUtils, "preferencesUtils");
        Intrinsics.checkNotNullParameter(selfEncodingApiClient, "selfEncodingApiClient");
        this.authenticationManager = authenticationManager;
        this.executor = executor;
        this.selfEncodeConfiguration = selfEncodeConfiguration;
        this.selfEncodingConfigurationRepository = selfEncodingConfigurationRepository;
        this.selfEncodeApiClient = selfEncodeApiClient;
        this.dateTimeUtils = dateTimeUtils;
        this.preferencesUtils = commonPreferencesUtils;
        this.selfEncodingApiClient = selfEncodingApiClient;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SelfEncodeParams createInput(String reservationId, String facilityId, ResortItem resortItem) {
        return new SelfEncodeParams(reservationId, facilityId, isValidSelfEncodeReservation(reservationId, resortItem));
    }

    static /* synthetic */ Object encodeEligibilityAsync$suspendImpl(SelfEncodingRepositoryImpl selfEncodingRepositoryImpl, String str, String str2, ResortItem resortItem, Continuation<? super Result<? extends SelfEncodeEligibleResponse>> continuation) {
        return selfEncodingRepositoryImpl.executor.launchInNetWorkThread(selfEncodingRepositoryImpl.new AnonymousClass2(str, str2, resortItem, null), continuation);
    }

    static /* synthetic */ Object encodeStatusAsync$suspendImpl(SelfEncodingRepositoryImpl selfEncodingRepositoryImpl, String str, b bVar, String str2, Continuation<? super Result<Integer>> continuation) {
        return selfEncodingRepositoryImpl.executor.launchInNetWorkThread(selfEncodingRepositoryImpl.new C02512(str, bVar, str2, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Result<SelfEncode> fillSelfEncodeModel(SelfEncodeConfigurationModel configuration) {
        try {
            return new Result.Success(new SelfEncodeModel(configuration.getStrings(), configuration.getPhoneNumbers()).toModel());
        } catch (IllegalStateException unused) {
            return getDefaultSelfEncodeModel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EncodingStatusRequest generateEncodeStatusRequest(String mediaIdentifier, b encodingStatus, String encodingMessage) {
        return new EncodingStatusRequest(CollectionsKt.listOf(new MediaIdentifier(mediaIdentifier, null, 2, null)), new EncodingDetails(encodingMessage, encodingStatus.name()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TrackRequest generateTrackRequest(int facilityId, String reservationId, String mediaIdentifier, String userSwid) {
        return new TrackRequest(CollectionsKt.listOf(new ReservationReferences(reservationId, null, 2, null)), CollectionsKt.listOf(new MediaIdentifier(mediaIdentifier, null, 2, null)), CollectionsKt.listOf(new GuestIdentifier(userSwid, null, 2, null)), facilityId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Result<SelfEncode> getDefaultSelfEncodeModel() {
        try {
            String defaultDataFile = this.selfEncodeConfiguration.getDefaultDataFile();
            h.a aVar = new h.a();
            ClassLoader classLoader = getClass().getClassLoader();
            Object objDecode = aVar.decode(classLoader != null ? classLoader.getResourceAsStream(defaultDataFile) : null, SelfEncodeModel.class);
            if (objDecode == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.models.SelfEncodeModel");
            }
            SelfEncodeModel selfEncodeModel = (SelfEncodeModel) objDecode;
            Intrinsics.checkNotNull(selfEncodeModel, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.models.SelfEncodeModel");
            return new Result.Success(selfEncodeModel.toModel());
        } catch (Exception e) {
            return new Result.Failure(new NullPointerException("Error loading Default Model : " + e.getMessage()));
        }
    }

    static /* synthetic */ Object getSelfEncodeModel$suspendImpl(SelfEncodingRepositoryImpl selfEncodingRepositoryImpl, Continuation<? super Result<SelfEncode>> continuation) {
        return selfEncodingRepositoryImpl.executor.launchInNetWorkThread(selfEncodingRepositoryImpl.new C02522(null), continuation);
    }

    private boolean isValidSelfEncodeReservation(String reservationNumber, ResortItem reservation) {
        return reservation != null && this.dateTimeUtils.isTodayOrOnGoingReservation(reservation.getStartDateTime(), reservation.getEndDateTime()) && this.preferencesUtils.isBannerSetByReservation(reservationNumber);
    }

    static /* synthetic */ Object trackAsync$suspendImpl(SelfEncodingRepositoryImpl selfEncodingRepositoryImpl, int i, String str, String str2, Continuation<? super Result<? extends TrackResponse>> continuation) {
        return selfEncodingRepositoryImpl.executor.launchInNetWorkThread(selfEncodingRepositoryImpl.new C02532(i, str, str2, null), continuation);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodingRepository
    @Nullable
    public Object encodeEligibilityAsync(@NotNull String str, @NotNull String str2, @Nullable ResortItem resortItem, @NotNull Continuation<? super Result<? extends SelfEncodeEligibleResponse>> continuation) {
        return encodeEligibilityAsync$suspendImpl(this, str, str2, resortItem, continuation);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodingRepository
    @Nullable
    public Object encodeStatusAsync(@NotNull String str, @NotNull b bVar, @NotNull String str2, @NotNull Continuation<? super Result<Integer>> continuation) {
        return encodeStatusAsync$suspendImpl(this, str, bVar, str2, continuation);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodingRepository
    @Nullable
    public Object getSelfEncodeModel(@NotNull Continuation<? super Result<SelfEncode>> continuation) {
        return getSelfEncodeModel$suspendImpl(this, continuation);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodingRepository
    @Nullable
    public Object trackAsync(int i, @NotNull String str, @NotNull String str2, @NotNull Continuation<? super Result<? extends TrackResponse>> continuation) {
        return trackAsync$suspendImpl(this, i, str, str2, continuation);
    }
}
