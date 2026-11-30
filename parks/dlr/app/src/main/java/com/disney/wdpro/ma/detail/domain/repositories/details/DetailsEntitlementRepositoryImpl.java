package com.disney.wdpro.ma.detail.domain.repositories.details;

import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementDetails;
import com.disney.wdpro.ma.detail.domain.repositories.details.mappers.SingleEntitlementGuestsResponseToEntitlementDetailsMapper;
import com.disney.wdpro.ma.detail.services.client.MADetailVASApiClient;
import com.disney.wdpro.ma.detail.services.models.Entitlement;
import com.disney.wdpro.ma.detail.services.models.EntitlementGuest;
import com.disney.wdpro.ma.detail.services.models.Guest;
import com.disney.wdpro.ma.detail.services.models.GuestResponse;
import com.disney.wdpro.ma.detail.services.models.SingleEntitlementResponse;
import com.disney.wdpro.ma.support.core.result.Result;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/details/DetailsEntitlementRepositoryImpl;", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/DetailsEntitlementRepository;", "Lcom/disney/wdpro/ma/detail/services/client/MADetailVASApiClient;", "apiClient", "Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;", "avatarApiClient", "Lcom/disney/wdpro/httpclient/authentication/f;", "authManager", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/SingleEntitlementGuestsResponseToEntitlementDetailsMapper;", "responseMapper", "<init>", "(Lcom/disney/wdpro/ma/detail/services/client/MADetailVASApiClient;Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/SingleEntitlementGuestsResponseToEntitlementDetailsMapper;)V", "Lcom/disney/wdpro/ma/detail/services/models/SingleEntitlementResponse;", "entitlementDetails", "Lcom/disney/wdpro/ma/detail/services/models/GuestResponse;", "guestResult", "", "Lcom/disney/wdpro/facility/model/Avatar;", "getFilteredAvatarEntries", "(Lcom/disney/wdpro/ma/detail/services/models/SingleEntitlementResponse;Lcom/disney/wdpro/ma/detail/services/models/GuestResponse;)Ljava/util/List;", "", "entitlementId", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementDetails;", "getEntitlementDetails", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/detail/services/client/MADetailVASApiClient;", "Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/SingleEntitlementGuestsResponseToEntitlementDetailsMapper;", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nDetailsEntitlementRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailsEntitlementRepository.kt\ncom/disney/wdpro/ma/detail/domain/repositories/details/DetailsEntitlementRepositoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,115:1\n1563#2:116\n1634#2,3:117\n774#2:120\n865#2,2:121\n1563#2:123\n1634#2,3:124\n774#2:127\n865#2,2:128\n*S KotlinDebug\n*F\n+ 1 DetailsEntitlementRepository.kt\ncom/disney/wdpro/ma/detail/domain/repositories/details/DetailsEntitlementRepositoryImpl\n*L\n104#1:116\n104#1:117,3\n107#1:120\n107#1:121,2\n107#1:123\n107#1:124,3\n109#1:127\n109#1:128,2\n*E\n"})
public final class DetailsEntitlementRepositoryImpl implements DetailsEntitlementRepository {

    @NotNull
    private final MADetailVASApiClient apiClient;

    @NotNull
    private final f authManager;

    @NotNull
    private final AvatarApiClient avatarApiClient;

    @NotNull
    private final SingleEntitlementGuestsResponseToEntitlementDetailsMapper responseMapper;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.detail.domain.repositories.details.DetailsEntitlementRepositoryImpl$getEntitlementDetails$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.detail.domain.repositories.details.DetailsEntitlementRepositoryImpl", f = "DetailsEntitlementRepository.kt", i = {o0.UNKNOWN_PREFIX_VALUE}, l = {68}, m = "getEntitlementDetails", n = {"entitlementId"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DetailsEntitlementRepositoryImpl.this.getEntitlementDetails(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.detail.domain.repositories.details.DetailsEntitlementRepositoryImpl$getEntitlementDetails$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementDetails;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE})
    @DebugMetadata(c = "com.disney.wdpro.ma.detail.domain.repositories.details.DetailsEntitlementRepositoryImpl$getEntitlementDetails$2", f = "DetailsEntitlementRepository.kt", i = {o0.UNKNOWN_PREFIX_VALUE, o0.UNKNOWN_PREFIX_VALUE, o0.UNKNOWN_PREFIX_VALUE, o0.UNKNOWN_PREFIX_VALUE, 1, 1, 1, 1, 1}, l = {86, 87}, m = "invokeSuspend", n = {"$this$withContext", "userSwid", "singleEntitlementJob", "getGuestsJob", "$this$withContext", "userSwid", "singleEntitlementJob", "getGuestsJob", "singleEntitlementsResult"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
    @SourceDebugExtension({"SMAP\nDetailsEntitlementRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailsEntitlementRepository.kt\ncom/disney/wdpro/ma/detail/domain/repositories/details/DetailsEntitlementRepositoryImpl$getEntitlementDetails$2\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,115:1\n105#2,6:116\n*S KotlinDebug\n*F\n+ 1 DetailsEntitlementRepository.kt\ncom/disney/wdpro/ma/detail/domain/repositories/details/DetailsEntitlementRepositoryImpl$getEntitlementDetails$2\n*L\n89#1:116,6\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends EntitlementDetails>>, Object> {
        final /* synthetic */ String $entitlementId;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$entitlementId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = DetailsEntitlementRepositoryImpl.this.new AnonymousClass2(this.$entitlementId, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:22:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:24:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:26:0x00db  */
        /* JADX WARN: Code duplicated, block: B:28:0x00df  */
        /* JADX WARN: Code duplicated, block: B:30:0x00eb  */
        /* JADX WARN: Code duplicated, block: B:32:0x00ef  */
        /* JADX WARN: Code duplicated, block: B:34:0x0111  */
        /* JADX WARN: Code duplicated, block: B:36:0x0117  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            w0 w0VarB;
            String str;
            w0 w0Var;
            Result result;
            Result.Failure result2;
            DetailsEntitlementRepositoryImpl detailsEntitlementRepositoryImpl;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String userSwid = DetailsEntitlementRepositoryImpl.this.authManager.getUserSwid();
                if (userSwid == null) {
                    throw new IllegalStateException("User is not logged-in");
                }
                w0 w0VarB2 = i.b(p0Var, g1.b(), (r0) null, new DetailsEntitlementRepositoryImpl$getEntitlementDetails$2$singleEntitlementJob$1(DetailsEntitlementRepositoryImpl.this, userSwid, this.$entitlementId, null), 2, (Object) null);
                w0VarB = i.b(p0Var, g1.b(), (r0) null, new DetailsEntitlementRepositoryImpl$getEntitlementDetails$2$getGuestsJob$1(DetailsEntitlementRepositoryImpl.this, userSwid, null), 2, (Object) null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$1 = SpillingKt.nullOutSpilledVariable(userSwid);
                this.L$2 = SpillingKt.nullOutSpilledVariable(w0VarB2);
                this.L$3 = w0VarB;
                this.label = 1;
                Object objAwait = w0VarB2.await(this);
                if (objAwait != coroutine_suspended) {
                    str = userSwid;
                    obj = objAwait;
                    w0Var = w0VarB2;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                w0VarB = (w0) this.L$3;
                w0Var = (w0) this.L$2;
                str = (String) this.L$1;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                result = (Result) this.L$4;
                ResultKt.throwOnFailure(obj);
            }
            result2 = com.disney.wdpro.ma.support.core.result.ResultKt.toResult((f0) obj);
            detailsEntitlementRepositoryImpl = DetailsEntitlementRepositoryImpl.this;
            if (result instanceof Result.Failure) {
                return new Result.Failure(((Result.Failure) result).getException());
            }
            if (result instanceof Result.Success) {
                throw new NoWhenBranchMatchedException();
            }
            if (result2 instanceof Result.Failure) {
                return new Result.Failure(result2.getException());
            }
            if (result2 instanceof Result.Success) {
                throw new NoWhenBranchMatchedException();
            }
            Object data = ((Result.Success) result).getData();
            GuestResponse guestResponse = (GuestResponse) ((Result.Success) result2).getData();
            SingleEntitlementResponse singleEntitlementResponse = (SingleEntitlementResponse) data;
            return new Result.Success(detailsEntitlementRepositoryImpl.responseMapper.invoke(singleEntitlementResponse, guestResponse, detailsEntitlementRepositoryImpl.getFilteredAvatarEntries(singleEntitlementResponse, guestResponse)));
            Result result3 = com.disney.wdpro.ma.support.core.result.ResultKt.toResult((f0) obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
            this.L$1 = SpillingKt.nullOutSpilledVariable(str);
            this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
            this.L$3 = SpillingKt.nullOutSpilledVariable(w0VarB);
            this.L$4 = result3;
            this.label = 2;
            Object objAwait2 = w0VarB.await(this);
            if (objAwait2 != coroutine_suspended) {
                result = result3;
                obj = objAwait2;
                result2 = com.disney.wdpro.ma.support.core.result.ResultKt.toResult((f0) obj);
                detailsEntitlementRepositoryImpl = DetailsEntitlementRepositoryImpl.this;
                if (result instanceof Result.Failure) {
                    return new Result.Failure(((Result.Failure) result).getException());
                }
                if (result instanceof Result.Success) {
                    throw new NoWhenBranchMatchedException();
                }
                if (result2 instanceof Result.Failure) {
                    return new Result.Failure(result2.getException());
                }
                if (result2 instanceof Result.Success) {
                    throw new NoWhenBranchMatchedException();
                }
                Object data2 = ((Result.Success) result).getData();
                GuestResponse guestResponse2 = (GuestResponse) ((Result.Success) result2).getData();
                SingleEntitlementResponse singleEntitlementResponse2 = (SingleEntitlementResponse) data2;
                return new Result.Success(detailsEntitlementRepositoryImpl.responseMapper.invoke(singleEntitlementResponse2, guestResponse2, detailsEntitlementRepositoryImpl.getFilteredAvatarEntries(singleEntitlementResponse2, guestResponse2)));
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<EntitlementDetails>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public DetailsEntitlementRepositoryImpl(@NotNull MADetailVASApiClient mADetailVASApiClient, @NotNull AvatarApiClient avatarApiClient, @NotNull f fVar, @NotNull SingleEntitlementGuestsResponseToEntitlementDetailsMapper singleEntitlementGuestsResponseToEntitlementDetailsMapper) {
        Intrinsics.checkNotNullParameter(mADetailVASApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(avatarApiClient, "avatarApiClient");
        Intrinsics.checkNotNullParameter(fVar, "authManager");
        Intrinsics.checkNotNullParameter(singleEntitlementGuestsResponseToEntitlementDetailsMapper, "responseMapper");
        this.apiClient = mADetailVASApiClient;
        this.avatarApiClient = avatarApiClient;
        this.authManager = fVar;
        this.responseMapper = singleEntitlementGuestsResponseToEntitlementDetailsMapper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Avatar> getFilteredAvatarEntries(SingleEntitlementResponse entitlementDetails, GuestResponse guestResult) {
        List listEmptyList;
        List<Guest> list;
        List listEmptyList2;
        List<EntitlementGuest> guests;
        Entitlement entitlement = entitlementDetails.getEntitlement();
        if (entitlement == null || (guests = entitlement.getGuests()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            List<EntitlementGuest> list2 = guests;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                listEmptyList.add(((EntitlementGuest) it.next()).getXid());
            }
        }
        List<Guest> guests2 = guestResult.getGuests();
        if (listEmptyList.isEmpty() || (list = guests2) == null || list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        if (guests2 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : guests2) {
                if (listEmptyList.contains(((Guest) obj).getXid())) {
                    arrayList.add(obj);
                }
            }
            listEmptyList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                listEmptyList2.add(((Guest) it2.next()).getAvatarId() + ";entityType=Avatar");
            }
        } else {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        List entries = this.avatarApiClient.retrieveAvatarsByMediaSync(Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE).getEntries();
        Intrinsics.checkNotNullExpressionValue(entries, "getEntries(...)");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : entries) {
            if (listEmptyList2.contains(((Avatar) obj2).getId())) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.detail.domain.repositories.details.DetailsEntitlementRepository
    @Nullable
    public Object getEntitlementDetails(@NotNull String str, @NotNull Continuation<? super Result<EntitlementDetails>> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objG = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objG);
                l0 l0VarB = g1.b();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(str, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.label = 1;
                objG = i.g(l0VarB, anonymousClass2, anonymousClass1);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objG);
            }
            return (Result) objG;
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
