package com.disney.wdpro.hawkeye.domain.guest.repository;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.domain.avatar.HawkeyeGuestAvatarConfig;
import com.disney.wdpro.ma.support.avatar.MAAvatarRepository;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import fu.Guest;
import fu.GuestResponse;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mt.HawkeyeDevice;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yt.GetGuestsPayload;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002BK\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0019\u0010\u0017J,\u0010\u001c\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u001aj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t`\u001bH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001fR&\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010 R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010!R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\"R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest/repository/j;", "Lcom/disney/wdpro/hawkeye/domain/guest/repository/g;", "Lcom/disney/wdpro/hawkeye/domain/avatar/c;", "Lxt/a;", "apiClient", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/hawkeye/domain/avatar/d;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "mapper", "Lcom/disney/wdpro/ma/support/avatar/MAAvatarRepository;", "avatarRepository", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headlessApi", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lxt/a;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/avatar/MAAvatarRepository;Lcom/disney/wdpro/hawkeye/headless/api/c;Lcom/disney/wdpro/analytics/o;)V", "Lfu/q;", "guestResponse", "m", "(Lfu/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lmt/b;", "l", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lxt/a;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/support/avatar/MAAvatarRepository;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "Lcom/disney/wdpro/analytics/o;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeHubGuestRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeHubGuestRepository.kt\ncom/disney/wdpro/hawkeye/domain/guest/repository/HawkeyeVasHubGuestRepository\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n27#2,5:92\n1#3:97\n1761#4,3:98\n*S KotlinDebug\n*F\n+ 1 HawkeyeHubGuestRepository.kt\ncom/disney/wdpro/hawkeye/domain/guest/repository/HawkeyeVasHubGuestRepository\n*L\n42#1:92,5\n79#1:98,3\n*E\n"})
public final class j implements g, com.disney.wdpro.hawkeye.domain.avatar.c {

    @NotNull
    private final xt.a apiClient;

    @NotNull
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;

    @NotNull
    private final MAAvatarRepository avatarRepository;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.api.c headlessApi;

    @NotNull
    private final ModelMapper<HawkeyeGuestAvatarConfig, List<HawkeyeHubGuest>> mapper;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.guest.repository.HawkeyeVasHubGuestRepository", f = "HawkeyeHubGuestRepository.kt", i = {0, 0, 0, 0, 0}, l = {55}, m = "getAll", n = {"crashHelper$iv", "guestCallResult", "payload", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-HawkeyeVasHubGuestRepository$getAll$2"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1"}, v = 1)
    static final class a extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return j.this.getAll(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.guest.repository.HawkeyeVasHubGuestRepository", f = "HawkeyeHubGuestRepository.kt", i = {0, 0, 0}, l = {81}, m = "getBondedDevicesInfoIfGuestHasMBPLinked", n = {"guestResponse", "guests", "shouldFetchBondedDevicesInfo"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    static final class b extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return j.this.l(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.guest.repository.HawkeyeVasHubGuestRepository", f = "HawkeyeHubGuestRepository.kt", i = {0, 1, 1}, l = {62, 68}, m = "getHubGuestListFromResponse", n = {"guestResponse", "guestResponse", "avatarsResult"}, s = {"L$0", "L$0", "L$1"}, v = 1)
    static final class c extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return j.this.m(null, this);
        }
    }

    @Inject
    public j(@NotNull xt.a aVar, @NotNull com.disney.wdpro.httpclient.authentication.f fVar, @NotNull ModelMapper<HawkeyeGuestAvatarConfig, List<HawkeyeHubGuest>> modelMapper, @NotNull MAAvatarRepository mAAvatarRepository, @NotNull com.disney.wdpro.hawkeye.headless.api.c cVar, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(aVar, "apiClient");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        Intrinsics.checkNotNullParameter(mAAvatarRepository, "avatarRepository");
        Intrinsics.checkNotNullParameter(cVar, "headlessApi");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.apiClient = aVar;
        this.authenticationManager = fVar;
        this.mapper = modelMapper;
        this.avatarRepository = mAAvatarRepository;
        this.headlessApi = cVar;
        this.crashHelper = oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(GuestResponse guestResponse, Continuation<? super List<HawkeyeDevice>> continuation) throws NoWhenBranchMatchedException {
        b bVar;
        List listPlus;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.label = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objM = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM);
            List<Guest> listC = guestResponse.c();
            List listFilterNotNull = (listC == null || (listPlus = CollectionsKt.plus(listC, guestResponse.getActiveGuest())) == null) ? null : CollectionsKt.filterNotNull(listPlus);
            int i3 = 0;
            if (listFilterNotNull != null) {
                List list = listFilterNotNull;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((Guest) it.next()).getStatus() == Guest.b.VIEW_MAGICBAND_PLUS) {
                            i3 = 1;
                            break;
                        }
                    }
                }
            }
            if (i3 == 0) {
                return null;
            }
            com.disney.wdpro.hawkeye.headless.api.c cVar = this.headlessApi;
            bVar.L$0 = SpillingKt.nullOutSpilledVariable(guestResponse);
            bVar.L$1 = SpillingKt.nullOutSpilledVariable(listFilterNotNull);
            bVar.I$0 = i3;
            bVar.label = 1;
            objM = cVar.m(bVar);
            if (objM == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objM);
        }
        Result.Success successA = ps.a.a((wt.a) objM);
        if (successA instanceof Result.Success) {
            return (List) successA.getData();
        }
        if (successA instanceof Result.Failure) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(GuestResponse guestResponse, Continuation<? super List<HawkeyeHubGuest>> continuation) throws Exception {
        c cVar;
        ModelMapper<HawkeyeGuestAvatarConfig, List<HawkeyeHubGuest>> modelMapper;
        Map map;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.label = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objA = cVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            MAAvatarRepository mAAvatarRepository = this.avatarRepository;
            cVar.L$0 = guestResponse;
            cVar.label = 1;
            objA = a(mAAvatarRepository, guestResponse, cVar);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            guestResponse = (GuestResponse) cVar.L$0;
            ResultKt.throwOnFailure(objA);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            map = (Map) cVar.L$4;
            guestResponse = (GuestResponse) cVar.L$3;
            modelMapper = (ModelMapper) cVar.L$2;
            ResultKt.throwOnFailure(objA);
        }
        return (List) modelMapper.map(new HawkeyeGuestAvatarConfig(guestResponse, map, (List) objA));
        Result.Success success = (Result) objA;
        if (!(success instanceof Result.Success)) {
            if (success instanceof Result.Failure) {
                throw ((Result.Failure) success).getException();
            }
            throw new NoWhenBranchMatchedException();
        }
        ModelMapper<HawkeyeGuestAvatarConfig, List<HawkeyeHubGuest>> modelMapper2 = this.mapper;
        Map map2 = (Map) success.getData();
        cVar.L$0 = SpillingKt.nullOutSpilledVariable(guestResponse);
        cVar.L$1 = SpillingKt.nullOutSpilledVariable(success);
        cVar.L$2 = modelMapper2;
        cVar.L$3 = guestResponse;
        cVar.L$4 = map2;
        cVar.label = 2;
        objA = l(guestResponse, cVar);
        if (objA != coroutine_suspended) {
            modelMapper = modelMapper2;
            map = map2;
            return (List) modelMapper.map(new HawkeyeGuestAvatarConfig(guestResponse, map, (List) objA));
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.hawkeye.domain.guest.repository.g
    @Nullable
    public Object getAll(@NotNull Continuation<? super Result<? extends List<HawkeyeHubGuest>>> continuation) throws NoWhenBranchMatchedException {
        a aVar;
        Exception e;
        o oVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.label = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            o oVar2 = this.crashHelper;
            try {
                String userSwid = this.authenticationManager.getUserSwid();
                if (userSwid == null) {
                    throw new IllegalArgumentException("swid not found");
                }
                GetGuestsPayload getGuestsPayload = new GetGuestsPayload(new GetGuestsPayload.PathParameters(userSwid), new GetGuestsPayload.QueryParameters(Boxing.boxBoolean(false), Boxing.boxBoolean(true), null, null));
                Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(this.apiClient.guestResource().b(getGuestsPayload));
                if (!(result instanceof Result.Success)) {
                    if (result instanceof Result.Failure) {
                        throw ((Result.Failure) result).getException();
                    }
                    throw new NoWhenBranchMatchedException();
                }
                GuestResponse guestResponse = (GuestResponse) result.getData();
                aVar.L$0 = oVar2;
                aVar.L$1 = SpillingKt.nullOutSpilledVariable(result);
                aVar.L$2 = SpillingKt.nullOutSpilledVariable(getGuestsPayload);
                aVar.I$0 = 0;
                aVar.I$1 = 0;
                aVar.label = 1;
                Object objM = m(guestResponse, aVar);
                if (objM == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objM;
                oVar = oVar2;
            } catch (Exception e2) {
                e = e2;
                oVar = oVar2;
                oVar.recordHandledException(e);
                return new Result.Failure(e);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            oVar = (o) aVar.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception e3) {
                e = e3;
                oVar.recordHandledException(e);
                return new Result.Failure(e);
            }
        }
        return new Result.Success((List) obj);
    }
}
