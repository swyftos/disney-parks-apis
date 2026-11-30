package com.disney.wdpro.ma.orion.domain.repositories.entitlement;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.ma.orion.domain.repositories.entitlement.mapper.OrionEntitlementBookingMapper;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.client.flexv2.CreateFlexBookingV2Payload;
import com.disney.wdpro.ma.orion.services.ea.client.flexv2.FlexV2Resource;
import com.disney.wdpro.ma.orion.services.ea.models.CreateFlexBookingRequestBodyV2;
import com.disney.wdpro.ma.orion.services.ea.models.response.BookingResponse;
import com.disney.wdpro.ma.support.core.result.Result;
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
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ@\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/entitlement/OrionEntitlementRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/entitlement/OrionEntitlementRepository;", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "apiClient", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/entitlement/mapper/OrionEntitlementBookingMapper;", "mapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/entitlement/OrionEncryptionHelper;", "encryptionHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/domain/repositories/entitlement/mapper/OrionEntitlementBookingMapper;Lcom/disney/wdpro/ma/orion/domain/repositories/entitlement/OrionEncryptionHelper;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "productType", "", "offerId", "publicKey", "publicKeyVersion", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/entitlement/OrionCreateBookingModel;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "createBooking", "(Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/domain/repositories/entitlement/mapper/OrionEntitlementBookingMapper;", "Lcom/disney/wdpro/ma/orion/domain/repositories/entitlement/OrionEncryptionHelper;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionEntitlementRepositoryImpl implements OrionEntitlementRepository {

    @NotNull
    private final OrionVASEaApiClient apiClient;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionEncryptionHelper encryptionHelper;

    @NotNull
    private final OrionEntitlementBookingMapper mapper;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.entitlement.OrionEntitlementRepositoryImpl$createBooking$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/entitlement/OrionCreateBookingModel;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.entitlement.OrionEntitlementRepositoryImpl$createBooking$2", f = "OrionEntitlementRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionEntitlementRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionEntitlementRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/entitlement/OrionEntitlementRepositoryImpl$createBooking$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,89:1\n1#2:90\n92#3,3:91\n*S KotlinDebug\n*F\n+ 1 OrionEntitlementRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/entitlement/OrionEntitlementRepositoryImpl$createBooking$2\n*L\n66#1:91,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionCreateBookingModel>>, Object> {
        final /* synthetic */ String $offerId;
        final /* synthetic */ String $publicKey;
        final /* synthetic */ String $publicKeyVersion;
        int label;
        final /* synthetic */ OrionEntitlementRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, OrionEntitlementRepositoryImpl orionEntitlementRepositoryImpl, String str2, String str3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$publicKey = str;
            this.this$0 = orionEntitlementRepositoryImpl;
            this.$offerId = str2;
            this.$publicKeyVersion = str3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$publicKey, this.this$0, this.$offerId, this.$publicKeyVersion, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            String cipherText;
            String aesKey;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                OrionEncryptionHelper.OrionHybridEncryptionPair orionHybridEncryptionPairHybridEncrypt = this.$publicKey.length() > 0 ? this.this$0.encryptionHelper.hybridEncrypt(this.$publicKey, this.$offerId) : null;
                FlexV2Resource flexV2Resource = this.this$0.apiClient.flexV2Resource();
                String str = "";
                if (orionHybridEncryptionPairHybridEncrypt == null || (cipherText = orionHybridEncryptionPairHybridEncrypt.getCipherText()) == null) {
                    cipherText = "";
                }
                String str2 = this.$publicKeyVersion;
                if (str2.length() == 0) {
                    str2 = "";
                }
                if (orionHybridEncryptionPairHybridEncrypt != null && (aesKey = orionHybridEncryptionPairHybridEncrypt.getAesKey()) != null) {
                    str = aesKey;
                }
                Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(flexV2Resource.createFlexBooking(new CreateFlexBookingV2Payload(new CreateFlexBookingRequestBodyV2(cipherText, str2, str, this.$offerId))));
                OrionEntitlementRepositoryImpl orionEntitlementRepositoryImpl = this.this$0;
                if (result instanceof Result.Success) {
                    return new Result.Success(orionEntitlementRepositoryImpl.mapper.invoke((BookingResponse) result.getData()));
                }
                if (result instanceof Result.Failure) {
                    return new Result.Failure(((Result.Failure) result).getException());
                }
                throw new NoWhenBranchMatchedException();
            } catch (j0 e) {
                this.this$0.crashHelper.recordHandledException(e);
                int statusCode = e.getStatusCode();
                if (statusCode != 410) {
                    return statusCode != 500 ? new Result.Failure(e) : new Result.Failure(new InternalServerErrorException("Internal Server Error"));
                }
                return new Result.Failure(new OfferExpiredException("Offer expired"));
            } catch (Exception e2) {
                this.this$0.crashHelper.recordHandledException(e2);
                return new Result.Failure(e2);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionCreateBookingModel>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionEntitlementRepositoryImpl(@NotNull OrionVASEaApiClient orionVASEaApiClient, @NotNull o oVar, @NotNull OrionEntitlementBookingMapper orionEntitlementBookingMapper, @NotNull OrionEncryptionHelper orionEncryptionHelper) {
        Intrinsics.checkNotNullParameter(orionVASEaApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(orionEntitlementBookingMapper, "mapper");
        Intrinsics.checkNotNullParameter(orionEncryptionHelper, "encryptionHelper");
        this.apiClient = orionVASEaApiClient;
        this.crashHelper = oVar;
        this.mapper = orionEntitlementBookingMapper;
        this.encryptionHelper = orionEncryptionHelper;
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.entitlement.OrionEntitlementRepository
    @Nullable
    public Object createBooking(@NotNull OrionProductType orionProductType, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super Result<OrionCreateBookingModel>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(str2, this, str, str3, null), continuation);
    }
}
