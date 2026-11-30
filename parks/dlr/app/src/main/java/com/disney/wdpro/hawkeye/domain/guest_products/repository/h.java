package com.disney.wdpro.hawkeye.domain.guest_products.repository;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import cu.GetMagicBandPlusProductDetailsPayload;
import cu.m;
import fu.GuestProductDetails;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001BE\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0013\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J0\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0017j\b\u0012\u0004\u0012\u00020\b`\u00182\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\"\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/h;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/g;", "Lcu/m;", "productsResource", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lfu/o;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails;", "getMagicBandPlusDetailsMapper", "Lcs/a;", "detailsCache", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcu/m;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcs/a;Lcom/disney/wdpro/analytics/o;)V", StringUtils.EMPTY, "cacheKey", "externalNumber", "e", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", StringUtils.EMPTY, "forceUpdate", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcu/m;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcs/a;", "Lcom/disney/wdpro/analytics/o;", "Lgn0/a;", "mutex", "Lgn0/a;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeGuestProductRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeGuestProductRepositoryImpl.kt\ncom/disney/wdpro/hawkeye/domain/guest_products/repository/HawkeyeGuestProductRepositoryImpl\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n116#2,8:83\n125#2,2:96\n27#3,5:91\n1#4:98\n*S KotlinDebug\n*F\n+ 1 HawkeyeGuestProductRepositoryImpl.kt\ncom/disney/wdpro/hawkeye/domain/guest_products/repository/HawkeyeGuestProductRepositoryImpl\n*L\n35#1:83,8\n35#1:96,2\n36#1:91,5\n*E\n"})
public final class h implements g {

    @NotNull
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final cs.a<HawkeyeMagicBandPlusDetails> detailsCache;

    @NotNull
    private final ModelMapper<GuestProductDetails, HawkeyeMagicBandPlusDetails> getMagicBandPlusDetailsMapper;

    @NotNull
    private final gn0.a mutex;

    @NotNull
    private final m productsResource;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.guest_products.repository.HawkeyeGuestProductRepositoryImpl", f = "HawkeyeGuestProductRepositoryImpl.kt", i = {0, 0, 0, 0, 0}, l = {74}, m = "callServiceAndRefreshCache", n = {"cacheKey", "externalNumber", "getDetailsCall", "it", "$i$a$-also-HawkeyeGuestProductRepositoryImpl$callServiceAndRefreshCache$3"}, s = {"L$0", "L$1", "L$2", "L$4", "I$0"}, v = 1)
    static final class a extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return h.this.e(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.guest_products.repository.HawkeyeGuestProductRepositoryImpl", f = "HawkeyeGuestProductRepositoryImpl.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {88, 37}, m = "getMediaProductDetails", n = {"externalNumber", "$this$withLock_u24default$iv", "forceUpdate", "$i$f$withLock", "externalNumber", "$this$withLock_u24default$iv", "crashHelper$iv", "forceUpdate", "$i$f$withLock", "$i$a$-withLock$default-HawkeyeGuestProductRepositoryImpl$getMediaProductDetails$2", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-HawkeyeGuestProductRepositoryImpl$getMediaProductDetails$2$1"}, s = {"L$0", "L$1", "Z$0", "I$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "I$1", "I$2", "I$3"}, v = 1)
    static final class b extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return h.this.a(null, false, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.guest_products.repository.HawkeyeGuestProductRepositoryImpl$getMediaProductDetails$2$1$1", f = "HawkeyeGuestProductRepositoryImpl.kt", i = {0, 0, 1, 1, 2, 2}, l = {41, 41, 46}, m = "invokeSuspend", n = {"userSwid", "cacheKey", "userSwid", "cacheKey", "userSwid", "cacheKey"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super HawkeyeMagicBandPlusDetails>, Object> {
        final /* synthetic */ String $externalNumber;
        final /* synthetic */ boolean $forceUpdate;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, boolean z, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$externalNumber = str;
            this.$forceUpdate = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h.this.new c(this.$externalNumber, this.$forceUpdate, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0080  */
        /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0096, code lost:
        
            if (r8 == r0) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x00b2, code lost:
        
            if (r8 == r0) goto L29;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws IOException {
            String str;
            String str2;
            HawkeyeMagicBandPlusDetails hawkeyeMagicBandPlusDetails;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    str = (String) this.L$1;
                    str2 = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    hawkeyeMagicBandPlusDetails = (HawkeyeMagicBandPlusDetails) obj;
                    if (hawkeyeMagicBandPlusDetails == null) {
                        return hawkeyeMagicBandPlusDetails;
                    }
                    h hVar = h.this;
                    String str3 = this.$externalNumber;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(str);
                    this.label = 2;
                    obj = hVar.e(str, str3, this);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return (HawkeyeMagicBandPlusDetails) obj;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (HawkeyeMagicBandPlusDetails) obj;
            }
            ResultKt.throwOnFailure(obj);
            String userSwid = h.this.authenticationManager.getUserSwid();
            if (userSwid == null) {
                throw new IllegalStateException("User is not logged-in");
            }
            str = userSwid + this.$externalNumber;
            if (this.$forceUpdate) {
                h hVar2 = h.this;
                String str4 = this.$externalNumber;
                this.L$0 = SpillingKt.nullOutSpilledVariable(userSwid);
                this.L$1 = SpillingKt.nullOutSpilledVariable(str);
                this.label = 3;
                obj = hVar2.e(str, str4, this);
            } else {
                cs.a aVar = h.this.detailsCache;
                this.L$0 = SpillingKt.nullOutSpilledVariable(userSwid);
                this.L$1 = str;
                this.label = 1;
                Object obj2 = aVar.get(str, this);
                if (obj2 != coroutine_suspended) {
                    str2 = userSwid;
                    obj = obj2;
                    hawkeyeMagicBandPlusDetails = (HawkeyeMagicBandPlusDetails) obj;
                    if (hawkeyeMagicBandPlusDetails == null) {
                        return hawkeyeMagicBandPlusDetails;
                    }
                    h hVar3 = h.this;
                    String str5 = this.$externalNumber;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(str);
                    this.label = 2;
                    obj = hVar3.e(str, str5, this);
                }
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super HawkeyeMagicBandPlusDetails> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public h(@NotNull m mVar, @NotNull com.disney.wdpro.httpclient.authentication.f fVar, @NotNull ModelMapper<GuestProductDetails, HawkeyeMagicBandPlusDetails> modelMapper, @NotNull cs.a<HawkeyeMagicBandPlusDetails> aVar, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(mVar, "productsResource");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(modelMapper, "getMagicBandPlusDetailsMapper");
        Intrinsics.checkNotNullParameter(aVar, "detailsCache");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.productsResource = mVar;
        this.authenticationManager = fVar;
        this.getMagicBandPlusDetailsMapper = modelMapper;
        this.detailsCache = aVar;
        this.crashHelper = oVar;
        this.mutex = gn0.g.b(false, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, String str2, Continuation<? super HawkeyeMagicBandPlusDetails> continuation) throws IOException {
        a aVar;
        HawkeyeMagicBandPlusDetails hawkeyeMagicBandPlusDetails;
        HawkeyeMagicBandPlusDetails hawkeyeMagicBandPlusDetails2;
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
            f0<GuestProductDetails> f0VarB = this.productsResource.b(new GetMagicBandPlusProductDetailsPayload(new GetMagicBandPlusProductDetailsPayload.PathParameters(str2), new GetMagicBandPlusProductDetailsPayload.QueryParameters(Boxing.boxBoolean(false))));
            if (!com.disney.wdpro.ma.support.core.result.ResultKt.isSuccess2XX(f0VarB.d())) {
                throw new IOException("Service call was not successful with a status code: " + f0VarB.d());
            }
            GuestProductDetails guestProductDetails = (GuestProductDetails) f0VarB.c();
            if (guestProductDetails != null && (hawkeyeMagicBandPlusDetails = (HawkeyeMagicBandPlusDetails) this.getMagicBandPlusDetailsMapper.map(guestProductDetails)) != null) {
                cs.a<HawkeyeMagicBandPlusDetails> aVar2 = this.detailsCache;
                aVar.L$0 = SpillingKt.nullOutSpilledVariable(str);
                aVar.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                aVar.L$2 = SpillingKt.nullOutSpilledVariable(f0VarB);
                aVar.L$3 = hawkeyeMagicBandPlusDetails;
                aVar.L$4 = SpillingKt.nullOutSpilledVariable(hawkeyeMagicBandPlusDetails);
                aVar.I$0 = 0;
                aVar.label = 1;
                if (aVar2.store(str, hawkeyeMagicBandPlusDetails, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                hawkeyeMagicBandPlusDetails2 = hawkeyeMagicBandPlusDetails;
            }
            throw new IllegalArgumentException("Couldn't map the details response");
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        hawkeyeMagicBandPlusDetails2 = (HawkeyeMagicBandPlusDetails) aVar.L$3;
        ResultKt.throwOnFailure(obj);
        if (hawkeyeMagicBandPlusDetails2 != null) {
            return hawkeyeMagicBandPlusDetails2;
        }
        throw new IllegalArgumentException("Couldn't map the details response");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.hawkeye.domain.guest_products.repository.g
    @Nullable
    public Object a(@NotNull String str, boolean z, @NotNull Continuation<? super Result<HawkeyeMagicBandPlusDetails>> continuation) throws Throwable {
        b bVar;
        gn0.a aVar;
        boolean z2;
        int i;
        gn0.a aVar2;
        o oVar;
        o oVar2;
        Result.Success failure;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i2 = bVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.label = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = bVar.label;
        try {
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    aVar = this.mutex;
                    bVar.L$0 = str;
                    bVar.L$1 = aVar;
                    bVar.Z$0 = z;
                    bVar.I$0 = 0;
                    bVar.label = 1;
                    if (aVar.q((Object) null, bVar) != coroutine_suspended) {
                        z2 = z;
                        i = 0;
                    }
                    return coroutine_suspended;
                }
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    oVar2 = (o) bVar.L$2;
                    aVar2 = (gn0.a) bVar.L$1;
                    try {
                        try {
                            ResultKt.throwOnFailure(obj);
                            failure = new Result.Success((HawkeyeMagicBandPlusDetails) obj);
                        } catch (Exception e) {
                            e = e;
                            oVar2.recordHandledException(e);
                            failure = new Result.Failure(e);
                        }
                        aVar2.u((Object) null);
                        return failure;
                    } catch (Throwable th) {
                        th = th;
                        aVar2.u((Object) null);
                        throw th;
                    }
                }
                int i4 = bVar.I$0;
                boolean z3 = bVar.Z$0;
                gn0.a aVar3 = (gn0.a) bVar.L$1;
                String str2 = (String) bVar.L$0;
                ResultKt.throwOnFailure(obj);
                aVar = aVar3;
                z2 = z3;
                i = i4;
                str = str2;
                l0 l0VarB = g1.b();
                c cVar = new c(str, z2, null);
                bVar.L$0 = SpillingKt.nullOutSpilledVariable(str);
                bVar.L$1 = aVar;
                bVar.L$2 = oVar;
                bVar.Z$0 = z2;
                bVar.I$0 = i;
                bVar.I$1 = 0;
                bVar.I$2 = 0;
                bVar.I$3 = 0;
                bVar.label = 2;
                Object objG = kotlinx.coroutines.i.g(l0VarB, cVar, bVar);
                if (objG != coroutine_suspended) {
                    aVar2 = aVar;
                    obj = objG;
                    oVar2 = oVar;
                    failure = new Result.Success((HawkeyeMagicBandPlusDetails) obj);
                    aVar2.u((Object) null);
                    return failure;
                }
                return coroutine_suspended;
            } catch (Exception e2) {
                e = e2;
                aVar2 = aVar;
                oVar2 = oVar;
                oVar2.recordHandledException(e);
                failure = new Result.Failure(e);
            }
            oVar = this.crashHelper;
        } catch (Throwable th2) {
            th = th2;
            aVar2 = aVar;
            aVar2.u((Object) null);
            throw th;
        }
    }
}
