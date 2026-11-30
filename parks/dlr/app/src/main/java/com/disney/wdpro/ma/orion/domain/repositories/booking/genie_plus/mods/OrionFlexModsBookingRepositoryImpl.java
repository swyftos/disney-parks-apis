package com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.ma.orion.domain.repositories.entitlement.InternalServerErrorException;
import com.disney.wdpro.ma.orion.domain.repositories.entitlement.OfferConflictException;
import com.disney.wdpro.ma.orion.domain.repositories.entitlement.OfferExpiredException;
import com.disney.wdpro.ma.orion.domain.repositories.entitlement.OrionEncryptionHelper;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.client.flexv2.CreateModificationFlexBookingPayload;
import com.disney.wdpro.ma.orion.services.ea.client.flexv2.FlexV2Resource;
import com.disney.wdpro.ma.orion.services.ea.models.CreateModificationFlexBookingRequestBodyV2;
import com.disney.wdpro.ma.orion.services.ea.models.EntitlementBody;
import com.disney.wdpro.ma.orion.services.ea.models.response.BookingResponse;
import com.disney.wdpro.ma.support.core.result.Result;
import java.time.LocalDate;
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
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJd\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001a2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsBookingRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsBookingRepository;", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "apiClient", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsBookingMapper;", "bookingResponseMapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/entitlement/OrionEncryptionHelper;", "encryptionHelper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsBookingMapper;Lcom/disney/wdpro/ma/orion/domain/repositories/entitlement/OrionEncryptionHelper;Lcom/disney/wdpro/analytics/o;)V", "", "offerId", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/EntitlementBody;", "existingEntitlements", "guestIdsToExclude", "Lcom/disney/wdpro/ma/orion/services/ea/models/CreateModificationFlexBookingRequestBodyV2$ModificationType;", "modificationType", "Ljava/time/LocalDate;", "date", "publicKeyString", "publicKeyVersion", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionModificationBooking;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "createModificationBooking", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/ea/models/CreateModificationFlexBookingRequestBodyV2$ModificationType;Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsBookingMapper;", "Lcom/disney/wdpro/ma/orion/domain/repositories/entitlement/OrionEncryptionHelper;", "Lcom/disney/wdpro/analytics/o;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexModsBookingRepositoryImpl implements OrionFlexModsBookingRepository {

    @NotNull
    private final OrionVASEaApiClient apiClient;

    @NotNull
    private final OrionFlexModsBookingMapper bookingResponseMapper;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionEncryptionHelper encryptionHelper;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionFlexModsBookingRepositoryImpl$createModificationBooking$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionModificationBooking;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionFlexModsBookingRepositoryImpl$createModificationBooking$2", f = "OrionFlexModsBookingRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionFlexModsBookingRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsBookingRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsBookingRepositoryImpl$createModificationBooking$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,99:1\n1#2:100\n92#3,3:101\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsBookingRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsBookingRepositoryImpl$createModificationBooking$2\n*L\n72#1:101,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionModificationBooking>>, Object> {
        final /* synthetic */ LocalDate $date;
        final /* synthetic */ List<EntitlementBody> $existingEntitlements;
        final /* synthetic */ List<String> $guestIdsToExclude;
        final /* synthetic */ CreateModificationFlexBookingRequestBodyV2.ModificationType $modificationType;
        final /* synthetic */ String $offerId;
        final /* synthetic */ String $publicKeyString;
        final /* synthetic */ String $publicKeyVersion;
        int label;
        final /* synthetic */ OrionFlexModsBookingRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, OrionFlexModsBookingRepositoryImpl orionFlexModsBookingRepositoryImpl, String str2, String str3, List<EntitlementBody> list, List<String> list2, CreateModificationFlexBookingRequestBodyV2.ModificationType modificationType, LocalDate localDate, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$publicKeyString = str;
            this.this$0 = orionFlexModsBookingRepositoryImpl;
            this.$offerId = str2;
            this.$publicKeyVersion = str3;
            this.$existingEntitlements = list;
            this.$guestIdsToExclude = list2;
            this.$modificationType = modificationType;
            this.$date = localDate;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$publicKeyString, this.this$0, this.$offerId, this.$publicKeyVersion, this.$existingEntitlements, this.$guestIdsToExclude, this.$modificationType, this.$date, continuation);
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
                OrionEncryptionHelper.OrionHybridEncryptionPair orionHybridEncryptionPairHybridEncrypt = this.$publicKeyString.length() > 0 ? this.this$0.encryptionHelper.hybridEncrypt(this.$publicKeyString, this.$offerId) : null;
                FlexV2Resource flexV2Resource = this.this$0.apiClient.flexV2Resource();
                if (orionHybridEncryptionPairHybridEncrypt == null || (cipherText = orionHybridEncryptionPairHybridEncrypt.getCipherText()) == null) {
                    cipherText = "";
                }
                String str = this.$publicKeyVersion;
                if (str.length() == 0) {
                    str = "";
                }
                Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(flexV2Resource.createModificationFlexBooking(new CreateModificationFlexBookingPayload(new CreateModificationFlexBookingRequestBodyV2(cipherText, str, (orionHybridEncryptionPairHybridEncrypt == null || (aesKey = orionHybridEncryptionPairHybridEncrypt.getAesKey()) == null) ? "" : aesKey, this.$offerId, this.$existingEntitlements, this.$guestIdsToExclude, this.$modificationType, this.$date))));
                OrionFlexModsBookingRepositoryImpl orionFlexModsBookingRepositoryImpl = this.this$0;
                if (result instanceof Result.Success) {
                    return new Result.Success(orionFlexModsBookingRepositoryImpl.bookingResponseMapper.invoke((BookingResponse) result.getData()));
                }
                if (result instanceof Result.Failure) {
                    return new Result.Failure(((Result.Failure) result).getException());
                }
                throw new NoWhenBranchMatchedException();
            } catch (j0 e) {
                this.this$0.crashHelper.recordHandledException(e);
                int statusCode = e.getStatusCode();
                if (statusCode == 409) {
                    return new Result.Failure(new OfferConflictException("Offer Conflict"));
                }
                if (statusCode != 410) {
                    return statusCode != 500 ? new Result.Failure(e) : new Result.Failure(new InternalServerErrorException("Internal Server Error"));
                }
                return new Result.Failure(new OfferExpiredException("Offer expired"));
            } catch (Exception e2) {
                this.this$0.crashHelper.recordHandledException(e2);
                return new Result.Failure(e2);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionModificationBooking>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionFlexModsBookingRepositoryImpl(@NotNull OrionVASEaApiClient orionVASEaApiClient, @NotNull OrionFlexModsBookingMapper orionFlexModsBookingMapper, @NotNull OrionEncryptionHelper orionEncryptionHelper, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(orionVASEaApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(orionFlexModsBookingMapper, "bookingResponseMapper");
        Intrinsics.checkNotNullParameter(orionEncryptionHelper, "encryptionHelper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.apiClient = orionVASEaApiClient;
        this.bookingResponseMapper = orionFlexModsBookingMapper;
        this.encryptionHelper = orionEncryptionHelper;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionFlexModsBookingRepository
    @Nullable
    public Object createModificationBooking(@NotNull String str, @NotNull List<EntitlementBody> list, @NotNull List<String> list2, @NotNull CreateModificationFlexBookingRequestBodyV2.ModificationType modificationType, @NotNull LocalDate localDate, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super Result<OrionModificationBooking>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(str2, this, str, str3, list, list2, modificationType, localDate, null), continuation);
    }
}
