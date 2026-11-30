package com.disney.wdpro.mmdp.data.endpoints;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.model.passes.MmdpDigitalPassInformation;
import com.disney.wdpro.mmdp.data.model.passes.MmdpGuestPassesDetail;
import com.disney.wdpro.mmdp.data.model.passes.MmdpPassError;
import com.disney.wdpro.mmdp.services.MmdpApiClient;
import com.disney.wdpro.mmdp.services.models.Identifier;
import com.disney.wdpro.mmdp.services.models.PassBody;
import com.disney.wdpro.mmdp.services.models.PassUriResponse;
import com.disney.wdpro.mmdp.services.models.get_passes.GuestInfo;
import com.disney.wdpro.mmdp.services.models.get_passes.MmdpPlatform;
import com.disney.wdpro.mmdp.services.models.get_passes.PassCredentialsResponse;
import com.disney.wdpro.mmdp.services.models.get_passes.PassInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001BE\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J$\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u00192\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u000eH\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ$\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u000eH\u0096@¢\u0006\u0004\b\u001e\u0010\u001bJ$\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\u00192\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u000eH\u0096@¢\u0006\u0004\b \u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\"\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010#R\"\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/mmdp/data/endpoints/MmdpUppGuestDigitalPassInformationService;", "Lcom/disney/wdpro/mmdp/data/endpoints/MmdpGuestDigitalPassInformationService;", "Lcom/disney/wdpro/mmdp/services/MmdpApiClient;", "mmdpApiClient", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/mmdp/services/models/get_passes/PassInfo;", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation;", "passInfoToMmdpDigitalPassInformationMapper", "Lcom/disney/wdpro/mmdp/services/models/PassBody;", "passInfoToPassBodyMapper", "<init>", "(Lcom/disney/wdpro/mmdp/services/MmdpApiClient;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "", "passInfoList", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpGuestPassesDetail;", "createPassesDetail", "(Ljava/util/List;)Lcom/disney/wdpro/mmdp/data/model/passes/MmdpGuestPassesDetail;", "passInfo", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpPassError;", "createPassError", "(Lcom/disney/wdpro/mmdp/services/models/get_passes/PassInfo;)Lcom/disney/wdpro/mmdp/data/model/passes/MmdpPassError;", "", "listOfGuestIds", "Lcom/disney/wdpro/ma/support/core/result/Result;", "getGuestPassesDetails", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "payload", "", "updatePassTheme", "guests", "savePasses", "Lcom/disney/wdpro/mmdp/services/MmdpApiClient;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpUppGuestDigitalPassInformationService implements MmdpGuestDigitalPassInformationService {

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final MmdpApiClient mmdpApiClient;

    @NotNull
    private final ModelMapper<PassInfo, MmdpDigitalPassInformation> passInfoToMmdpDigitalPassInformationMapper;

    @NotNull
    private final ModelMapper<MmdpDigitalPassInformation, PassBody> passInfoToPassBodyMapper;

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.data.endpoints.MmdpUppGuestDigitalPassInformationService$getGuestPassesDetails$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpGuestPassesDetail;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.mmdp.data.endpoints.MmdpUppGuestDigitalPassInformationService$getGuestPassesDetails$2", f = "GuestDigitalPassInformationServices.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    @SourceDebugExtension({"SMAP\nGuestDigitalPassInformationServices.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuestDigitalPassInformationServices.kt\ncom/disney/wdpro/mmdp/data/endpoints/MmdpUppGuestDigitalPassInformationService$getGuestPassesDetails$2\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,113:1\n92#2,3:114\n*S KotlinDebug\n*F\n+ 1 GuestDigitalPassInformationServices.kt\ncom/disney/wdpro/mmdp/data/endpoints/MmdpUppGuestDigitalPassInformationService$getGuestPassesDetails$2\n*L\n42#1:114,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends MmdpGuestPassesDetail>>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MmdpUppGuestDigitalPassInformationService.this.new AnonymousClass2(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                String userSwid = MmdpUppGuestDigitalPassInformationService.this.authenticationManager.getUserSwid();
                if (userSwid == null) {
                    userSwid = "";
                }
                Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(MmdpUppGuestDigitalPassInformationService.this.mmdpApiClient.getPassCredentialsForGuest(CollectionsKt.listOf(new Identifier(userSwid, "swid")), MmdpPlatform.ANDROID));
                MmdpUppGuestDigitalPassInformationService mmdpUppGuestDigitalPassInformationService = MmdpUppGuestDigitalPassInformationService.this;
                if (result instanceof Result.Success) {
                    return new Result.Success(mmdpUppGuestDigitalPassInformationService.createPassesDetail(((PassCredentialsResponse) result.getData()).getPasses()));
                }
                if (result instanceof Result.Failure) {
                    return new Result.Failure(((Result.Failure) result).getException());
                }
                throw new NoWhenBranchMatchedException();
            } catch (j0 e) {
                return new Result.Failure(e);
            } catch (Exception e2) {
                e2.getMessage();
                return new Result.Failure(e2);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<MmdpGuestPassesDetail>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.data.endpoints.MmdpUppGuestDigitalPassInformationService$savePasses$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.mmdp.data.endpoints.MmdpUppGuestDigitalPassInformationService$savePasses$2", f = "GuestDigitalPassInformationServices.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    @SourceDebugExtension({"SMAP\nGuestDigitalPassInformationServices.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuestDigitalPassInformationServices.kt\ncom/disney/wdpro/mmdp/data/endpoints/MmdpUppGuestDigitalPassInformationService$savePasses$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,113:1\n1617#2,9:114\n1869#2:123\n1870#2:125\n1626#2:126\n1#3:124\n92#4,3:127\n*S KotlinDebug\n*F\n+ 1 GuestDigitalPassInformationServices.kt\ncom/disney/wdpro/mmdp/data/endpoints/MmdpUppGuestDigitalPassInformationService$savePasses$2\n*L\n96#1:114,9\n96#1:123\n96#1:125\n96#1:126\n96#1:124\n101#1:127,3\n*E\n"})
    static final class C00032 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends String>>, Object> {
        final /* synthetic */ List<MmdpDigitalPassInformation> $guests;
        int label;
        final /* synthetic */ MmdpUppGuestDigitalPassInformationService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00032(List<MmdpDigitalPassInformation> list, MmdpUppGuestDigitalPassInformationService mmdpUppGuestDigitalPassInformationService, Continuation<? super C00032> continuation) {
            super(2, continuation);
            this.$guests = list;
            this.this$0 = mmdpUppGuestDigitalPassInformationService;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00032(this.$guests, this.this$0, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                List<MmdpDigitalPassInformation> list = this.$guests;
                ArrayList arrayList = new ArrayList();
                for (MmdpDigitalPassInformation mmdpDigitalPassInformation : list) {
                    String themeId = mmdpDigitalPassInformation.getThemeId();
                    PassBody passBody = themeId != null ? new PassBody(mmdpDigitalPassInformation.getPassId(), themeId) : null;
                    if (passBody != null) {
                        arrayList.add(passBody);
                    }
                }
                Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(this.this$0.mmdpApiClient.savePasses(arrayList, MmdpPlatform.ANDROID));
                if (result instanceof Result.Success) {
                    return new Result.Success(((PassUriResponse) result.getData()).getPassUri());
                }
                if (result instanceof Result.Failure) {
                    return new Result.Failure(((Result.Failure) result).getException());
                }
                throw new NoWhenBranchMatchedException();
            } catch (j0 e) {
                return new Result.Failure(e);
            } catch (Exception e2) {
                return new Result.Failure(e2);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<String>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.data.endpoints.MmdpUppGuestDigitalPassInformationService$updatePassTheme$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.mmdp.data.endpoints.MmdpUppGuestDigitalPassInformationService$updatePassTheme$2", f = "GuestDigitalPassInformationServices.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    @SourceDebugExtension({"SMAP\nGuestDigitalPassInformationServices.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuestDigitalPassInformationServices.kt\ncom/disney/wdpro/mmdp/data/endpoints/MmdpUppGuestDigitalPassInformationService$updatePassTheme$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1617#2,9:114\n1869#2:123\n1870#2:125\n1626#2:126\n1#3:124\n*S KotlinDebug\n*F\n+ 1 GuestDigitalPassInformationServices.kt\ncom/disney/wdpro/mmdp/data/endpoints/MmdpUppGuestDigitalPassInformationService$updatePassTheme$2\n*L\n80#1:114,9\n80#1:123\n80#1:125\n80#1:126\n80#1:124\n*E\n"})
    static final class C00042 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends Unit>>, Object> {
        final /* synthetic */ List<MmdpDigitalPassInformation> $payload;
        int label;
        final /* synthetic */ MmdpUppGuestDigitalPassInformationService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00042(List<MmdpDigitalPassInformation> list, MmdpUppGuestDigitalPassInformationService mmdpUppGuestDigitalPassInformationService, Continuation<? super C00042> continuation) {
            super(2, continuation);
            this.$payload = list;
            this.this$0 = mmdpUppGuestDigitalPassInformationService;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00042(this.$payload, this.this$0, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.httpclient.j0 */
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                List<MmdpDigitalPassInformation> list = this.$payload;
                ModelMapper modelMapper = this.this$0.passInfoToPassBodyMapper;
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    PassBody passBody = (PassBody) modelMapper.map((MmdpDigitalPassInformation) it.next());
                    if (passBody != null) {
                        arrayList.add(passBody);
                    }
                }
                f0<Void> passThemesAndAffiliations = this.this$0.mmdpApiClient.setPassThemesAndAffiliations(arrayList);
                return com.disney.wdpro.ma.support.core.result.ResultKt.isSuccess2XX(passThemesAndAffiliations.d()) ? new Result.Success(Unit.INSTANCE) : new Result.Failure(new j0(passThemesAndAffiliations.d(), "Error Updating The Passes for User", this.$payload));
            } catch (j0 e) {
                return new Result.Failure(e);
            } catch (Exception e2) {
                return new Result.Failure(e2);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<Unit>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MmdpUppGuestDigitalPassInformationService(@NotNull MmdpApiClient mmdpApiClient, @NotNull f fVar, @NotNull ModelMapper<PassInfo, MmdpDigitalPassInformation> modelMapper, @NotNull ModelMapper<MmdpDigitalPassInformation, PassBody> modelMapper2) {
        Intrinsics.checkNotNullParameter(mmdpApiClient, "mmdpApiClient");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(modelMapper, "passInfoToMmdpDigitalPassInformationMapper");
        Intrinsics.checkNotNullParameter(modelMapper2, "passInfoToPassBodyMapper");
        this.mmdpApiClient = mmdpApiClient;
        this.authenticationManager = fVar;
        this.passInfoToMmdpDigitalPassInformationMapper = modelMapper;
        this.passInfoToPassBodyMapper = modelMapper2;
    }

    private final MmdpPassError createPassError(PassInfo passInfo) {
        String passId = passInfo.getPassId();
        GuestInfo guest = passInfo.getGuest();
        String firstName = guest != null ? guest.getFirstName() : null;
        GuestInfo guest2 = passInfo.getGuest();
        return new MmdpPassError(passId, firstName + " " + (guest2 != null ? guest2.getLastName() : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MmdpGuestPassesDetail createPassesDetail(List<PassInfo> passInfoList) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (PassInfo passInfo : passInfoList) {
            if (com.disney.wdpro.ma.support.core.result.ResultKt.isSuccess2XX(Integer.parseInt(passInfo.getStatusCode()))) {
                MmdpDigitalPassInformation mmdpDigitalPassInformation = (MmdpDigitalPassInformation) this.passInfoToMmdpDigitalPassInformationMapper.map(passInfo);
                if (mmdpDigitalPassInformation == null) {
                    arrayList2.add(createPassError(passInfo));
                } else {
                    arrayList.add(mmdpDigitalPassInformation);
                }
            } else {
                arrayList2.add(createPassError(passInfo));
            }
        }
        return new MmdpGuestPassesDetail(CollectionsKt.toList(arrayList), CollectionsKt.toList(arrayList2));
    }

    @Override // com.disney.wdpro.mmdp.data.endpoints.MmdpGuestDigitalPassInformationService
    @Nullable
    public Object getGuestPassesDetails(@NotNull List<String> list, @NotNull Continuation<? super Result<MmdpGuestPassesDetail>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(null), continuation);
    }

    @Override // com.disney.wdpro.mmdp.data.endpoints.MmdpGuestDigitalPassInformationService
    @Nullable
    public Object savePasses(@NotNull List<MmdpDigitalPassInformation> list, @NotNull Continuation<? super Result<String>> continuation) {
        return i.g(g1.b(), new C00032(list, this, null), continuation);
    }

    @Override // com.disney.wdpro.mmdp.data.endpoints.MmdpGuestDigitalPassInformationService
    @Nullable
    public Object updatePassTheme(@NotNull List<MmdpDigitalPassInformation> list, @NotNull Continuation<? super Result<Unit>> continuation) {
        return i.g(g1.b(), new C00042(list, this, null), continuation);
    }
}
