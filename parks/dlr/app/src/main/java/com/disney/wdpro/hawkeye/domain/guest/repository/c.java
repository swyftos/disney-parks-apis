package com.disney.wdpro.hawkeye.domain.guest.repository;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.avatar.MAAvatarDTO;
import com.disney.wdpro.ma.support.avatar.MAAvatarRepository;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import fu.AbbreviatedGuest;
import fu.AssignableGuestResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yt.GetAssignableGuestsPayload;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u00010BK\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J4\u0010\u0019\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ,\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u001bH\u0082@¢\u0006\u0004\b\u001f\u0010 J<\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\t0#j\b\u0012\u0004\u0012\u00020\t`$2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\"\u001a\u00020!H\u0096@¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010'R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010(R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010)R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010*R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010+R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest/repository/c;", "Lcom/disney/wdpro/hawkeye/domain/guest/repository/b;", "Lcom/disney/wdpro/hawkeye/domain/avatar/c;", "Lxt/a;", "apiClient", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/hawkeye/domain/guest/repository/c$a;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;", "mapper", "Lcom/disney/wdpro/ma/support/avatar/MAAvatarRepository;", "avatarRepository", "Lcs/a;", "assignableGuestsCache", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lxt/a;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/avatar/MAAvatarRepository;Lcs/a;Lcom/disney/wdpro/analytics/o;)V", StringUtils.EMPTY, "productId", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$b;", "productMediaCategory", "cacheKey", "userSwid", "o", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$b;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", StringUtils.EMPTY, "characterIdList", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "p", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", StringUtils.EMPTY, "forceUpdate", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "j", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$b;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lxt/a;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/support/avatar/MAAvatarRepository;", "Lcs/a;", "Lcom/disney/wdpro/analytics/o;", "Lgn0/a;", "mutex", "Lgn0/a;", "a", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeGetAssignableGuestsRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeGetAssignableGuestsRepositoryImpl.kt\ncom/disney/wdpro/hawkeye/domain/guest/repository/HawkeyeGetAssignableGuestsRepositoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 5 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,111:1\n1617#2,9:112\n1869#2:121\n1870#2:123\n1626#2:124\n1193#2,2:140\n1267#2,4:142\n1#3:122\n116#4,8:125\n125#4,2:138\n27#5,5:133\n*S KotlinDebug\n*F\n+ 1 HawkeyeGetAssignableGuestsRepositoryImpl.kt\ncom/disney/wdpro/hawkeye/domain/guest/repository/HawkeyeGetAssignableGuestsRepositoryImpl\n*L\n64#1:112,9\n64#1:121\n64#1:123\n64#1:124\n102#1:140,2\n102#1:142,4\n64#1:122\n84#1:125,8\n84#1:138,2\n85#1:133,5\n*E\n"})
public final class c implements com.disney.wdpro.hawkeye.domain.guest.repository.b, com.disney.wdpro.hawkeye.domain.avatar.c {

    @NotNull
    private final xt.a apiClient;

    @NotNull
    private final cs.a<HawkeyeAssignableGuestsInfo> assignableGuestsCache;

    @NotNull
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;

    @NotNull
    private final MAAvatarRepository avatarRepository;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final ModelMapper<AssignableGuestResponseConfig, HawkeyeAssignableGuestsInfo> mapper;

    @NotNull
    private final gn0.a mutex;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.domain.guest.repository.c$a, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest/repository/c$a;", StringUtils.EMPTY, "Lfu/c;", "assignableResponse", StringUtils.EMPTY, StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "avatars", "<init>", "(Lfu/c;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lfu/c;", "a", "()Lfu/c;", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AssignableGuestResponseConfig {

        @NotNull
        private final AssignableGuestResponse assignableResponse;

        @NotNull
        private final Map<String, MAAssetType> avatars;

        public AssignableGuestResponseConfig(@NotNull AssignableGuestResponse assignableGuestResponse, @NotNull Map<String, ? extends MAAssetType> map) {
            Intrinsics.checkNotNullParameter(assignableGuestResponse, "assignableResponse");
            Intrinsics.checkNotNullParameter(map, "avatars");
            this.assignableResponse = assignableGuestResponse;
            this.avatars = map;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final AssignableGuestResponse getAssignableResponse() {
            return this.assignableResponse;
        }

        @NotNull
        public final Map<String, MAAssetType> b() {
            return this.avatars;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AssignableGuestResponseConfig)) {
                return false;
            }
            AssignableGuestResponseConfig assignableGuestResponseConfig = (AssignableGuestResponseConfig) other;
            return Intrinsics.areEqual(this.assignableResponse, assignableGuestResponseConfig.assignableResponse) && Intrinsics.areEqual(this.avatars, assignableGuestResponseConfig.avatars);
        }

        public int hashCode() {
            return (this.assignableResponse.hashCode() * 31) + this.avatars.hashCode();
        }

        @NotNull
        public String toString() {
            return "AssignableGuestResponseConfig(assignableResponse=" + this.assignableResponse + ", avatars=" + this.avatars + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.guest.repository.HawkeyeGetAssignableGuestsRepositoryImpl", f = "HawkeyeGetAssignableGuestsRepositoryImpl.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {65, 72}, m = "callServiceAndRefreshCache", n = {"productId", "productMediaCategory", "cacheKey", "userSwid", "response", "characterIdList", "productId", "productMediaCategory", "cacheKey", "userSwid", "response", "characterIdList", "list", "it", "$i$a$-also-HawkeyeGetAssignableGuestsRepositoryImpl$callServiceAndRefreshCache$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "I$0"}, v = 1)
    static final class b extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.o(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.domain.guest.repository.c$c, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.guest.repository.HawkeyeGetAssignableGuestsRepositoryImpl", f = "HawkeyeGetAssignableGuestsRepositoryImpl.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {117, 86}, m = "getAssignableGuests", n = {"productId", "productMediaCategory", "$this$withLock_u24default$iv", "forceUpdate", "$i$f$withLock", "productId", "productMediaCategory", "$this$withLock_u24default$iv", "crashHelper$iv", "forceUpdate", "$i$f$withLock", "$i$a$-withLock$default-HawkeyeGetAssignableGuestsRepositoryImpl$getAssignableGuests$2", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-HawkeyeGetAssignableGuestsRepositoryImpl$getAssignableGuests$2$1"}, s = {"L$0", "L$1", "L$2", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "I$1", "I$2", "I$3"}, v = 1)
    static final class C0016c extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C0016c(Continuation<? super C0016c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.j(null, null, false, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.guest.repository.HawkeyeGetAssignableGuestsRepositoryImpl$getAssignableGuests$2$1$1", f = "HawkeyeGetAssignableGuestsRepositoryImpl.kt", i = {0, 0, 1, 1, 2, 2}, l = {90, 90, 92}, m = "invokeSuspend", n = {"userSwid", "cacheKey", "userSwid", "cacheKey", "userSwid", "cacheKey"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super HawkeyeAssignableGuestsInfo>, Object> {
        final /* synthetic */ boolean $forceUpdate;
        final /* synthetic */ String $productId;
        final /* synthetic */ HawkeyeAssignableGuestsInfo.b $productMediaCategory;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, boolean z, HawkeyeAssignableGuestsInfo.b bVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$productId = str;
            this.$forceUpdate = z;
            this.$productMediaCategory = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new d(this.$productId, this.$forceUpdate, this.$productMediaCategory, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0081  */
        /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x009a, code lost:
        
            if (r12 == r0) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00b9, code lost:
        
            if (r12 == r0) goto L30;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            String str;
            String str2;
            HawkeyeAssignableGuestsInfo hawkeyeAssignableGuestsInfo;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    String str3 = (String) this.L$1;
                    String str4 = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    str = str3;
                    str2 = str4;
                    hawkeyeAssignableGuestsInfo = (HawkeyeAssignableGuestsInfo) obj;
                    if (hawkeyeAssignableGuestsInfo == null) {
                        return hawkeyeAssignableGuestsInfo;
                    }
                    c cVar = c.this;
                    String str5 = this.$productId;
                    HawkeyeAssignableGuestsInfo.b bVar = this.$productMediaCategory;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(str);
                    this.label = 2;
                    obj = cVar.o(str5, bVar, str, str2, this);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return (HawkeyeAssignableGuestsInfo) obj;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (HawkeyeAssignableGuestsInfo) obj;
            }
            ResultKt.throwOnFailure(obj);
            String userSwid = c.this.authenticationManager.getUserSwid();
            if (userSwid == null) {
                userSwid = StringUtils.EMPTY;
            }
            String str6 = userSwid;
            String str7 = str6 + this.$productId;
            if (this.$forceUpdate) {
                c cVar2 = c.this;
                String str8 = this.$productId;
                HawkeyeAssignableGuestsInfo.b bVar2 = this.$productMediaCategory;
                this.L$0 = SpillingKt.nullOutSpilledVariable(str6);
                this.L$1 = SpillingKt.nullOutSpilledVariable(str7);
                this.label = 3;
                obj = cVar2.o(str8, bVar2, str7, str6, this);
            } else {
                cs.a aVar = c.this.assignableGuestsCache;
                this.L$0 = str6;
                this.L$1 = str7;
                this.label = 1;
                obj = aVar.get(str7, this);
                if (obj != coroutine_suspended) {
                    str = str7;
                    str2 = str6;
                    hawkeyeAssignableGuestsInfo = (HawkeyeAssignableGuestsInfo) obj;
                    if (hawkeyeAssignableGuestsInfo == null) {
                        return hawkeyeAssignableGuestsInfo;
                    }
                    c cVar3 = c.this;
                    String str9 = this.$productId;
                    HawkeyeAssignableGuestsInfo.b bVar3 = this.$productMediaCategory;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(str);
                    this.label = 2;
                    obj = cVar3.o(str9, bVar3, str, str2, this);
                }
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super HawkeyeAssignableGuestsInfo> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.guest.repository.HawkeyeGetAssignableGuestsRepositoryImpl", f = "HawkeyeGetAssignableGuestsRepositoryImpl.kt", i = {0}, l = {100}, m = "getAvatarImageList", n = {"characterIdList"}, s = {"L$0"}, v = 1)
    static final class e extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.p(null, this);
        }
    }

    @Inject
    public c(@NotNull xt.a aVar, @NotNull com.disney.wdpro.httpclient.authentication.f fVar, @NotNull ModelMapper<AssignableGuestResponseConfig, HawkeyeAssignableGuestsInfo> modelMapper, @NotNull MAAvatarRepository mAAvatarRepository, @NotNull cs.a<HawkeyeAssignableGuestsInfo> aVar2, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(aVar, "apiClient");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        Intrinsics.checkNotNullParameter(mAAvatarRepository, "avatarRepository");
        Intrinsics.checkNotNullParameter(aVar2, "assignableGuestsCache");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.apiClient = aVar;
        this.authenticationManager = fVar;
        this.mapper = modelMapper;
        this.avatarRepository = mAAvatarRepository;
        this.assignableGuestsCache = aVar2;
        this.crashHelper = oVar;
        this.mutex = gn0.g.b(false, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(String str, HawkeyeAssignableGuestsInfo.b bVar, String str2, String str3, Continuation<? super HawkeyeAssignableGuestsInfo> continuation) throws Exception {
        b bVar2;
        List<String> listEmptyList;
        Object objP;
        HawkeyeAssignableGuestsInfo.b bVar3;
        Result result;
        String str4;
        String str5;
        Object obj;
        if (continuation instanceof b) {
            bVar2 = (b) continuation;
            int i = bVar2.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar2.label = i - Integer.MIN_VALUE;
            } else {
                bVar2 = new b(continuation);
            }
        } else {
            bVar2 = new b(continuation);
        }
        Object obj2 = bVar2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar2.label;
        if (i2 != 0) {
            if (i2 == 1) {
                List<String> list = (List) bVar2.L$5;
                result = (Result) bVar2.L$4;
                String str6 = (String) bVar2.L$3;
                String str7 = (String) bVar2.L$2;
                HawkeyeAssignableGuestsInfo.b bVar4 = (HawkeyeAssignableGuestsInfo.b) bVar2.L$1;
                String str8 = (String) bVar2.L$0;
                ResultKt.throwOnFailure(obj2);
                listEmptyList = list;
                str = str8;
                objP = obj2;
                str4 = str6;
                str5 = str7;
                bVar3 = bVar4;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = bVar2.L$7;
                ResultKt.throwOnFailure(obj2);
            }
            return (HawkeyeAssignableGuestsInfo) obj;
        }
        ResultKt.throwOnFailure(obj2);
        Result result2 = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(this.apiClient.guestResource().a(new GetAssignableGuestsPayload(new GetAssignableGuestsPayload.PathParameters(str3), new GetAssignableGuestsPayload.QueryParameters(str, bVar != null ? bVar.name() : null))));
        if (!(result2 instanceof Result.Success)) {
            if (result2 instanceof Result.Failure) {
                throw ((Result.Failure) result2).getException();
            }
            throw new NoWhenBranchMatchedException();
        }
        List<AbbreviatedGuest> listA = ((AssignableGuestResponse) ((Result.Success) result2).getData()).a();
        if (listA != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listA.iterator();
            while (it.hasNext()) {
                String characterId = ((AbbreviatedGuest) it.next()).getCharacterId();
                if (characterId != null) {
                    arrayList.add(characterId);
                }
            }
            listEmptyList = arrayList;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        bVar2.L$0 = SpillingKt.nullOutSpilledVariable(str);
        bVar2.L$1 = SpillingKt.nullOutSpilledVariable(bVar);
        bVar2.L$2 = str2;
        bVar2.L$3 = SpillingKt.nullOutSpilledVariable(str3);
        bVar2.L$4 = result2;
        bVar2.L$5 = SpillingKt.nullOutSpilledVariable(listEmptyList);
        bVar2.label = 1;
        objP = p(listEmptyList, bVar2);
        if (objP != coroutine_suspended) {
            bVar3 = bVar;
            result = result2;
            str4 = str3;
            str5 = str2;
        }
        return coroutine_suspended;
        Map map = (Map) objP;
        Object map2 = this.mapper.map(new AssignableGuestResponseConfig((AssignableGuestResponse) ((Result.Success) result).getData(), map));
        HawkeyeAssignableGuestsInfo hawkeyeAssignableGuestsInfo = (HawkeyeAssignableGuestsInfo) map2;
        cs.a<HawkeyeAssignableGuestsInfo> aVar = this.assignableGuestsCache;
        bVar2.L$0 = SpillingKt.nullOutSpilledVariable(str);
        bVar2.L$1 = SpillingKt.nullOutSpilledVariable(bVar3);
        bVar2.L$2 = SpillingKt.nullOutSpilledVariable(str5);
        bVar2.L$3 = SpillingKt.nullOutSpilledVariable(str4);
        bVar2.L$4 = SpillingKt.nullOutSpilledVariable(result);
        bVar2.L$5 = SpillingKt.nullOutSpilledVariable(listEmptyList);
        bVar2.L$6 = SpillingKt.nullOutSpilledVariable(map);
        bVar2.L$7 = map2;
        bVar2.L$8 = SpillingKt.nullOutSpilledVariable(hawkeyeAssignableGuestsInfo);
        bVar2.I$0 = 0;
        bVar2.label = 2;
        if (aVar.store(str5, hawkeyeAssignableGuestsInfo, bVar2) != coroutine_suspended) {
            obj = map2;
            return (HawkeyeAssignableGuestsInfo) obj;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(List<String> list, Continuation<? super Map<String, ? extends MAAssetType>> continuation) {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i = eVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.label = i - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objI = eVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = eVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objI);
            MAAvatarRepository mAAvatarRepository = this.avatarRepository;
            eVar.L$0 = SpillingKt.nullOutSpilledVariable(list);
            eVar.label = 1;
            objI = i(mAAvatarRepository, list, eVar);
            if (objI == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objI);
        }
        Result.Success success = (Result) objI;
        if (!(success instanceof Result.Success)) {
            return MapsKt.emptyMap();
        }
        Set<Map.Entry> setEntrySet = ((Map) success.getData()).entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
        for (Map.Entry entry : setEntrySet) {
            Pair pair = TuplesKt.to(entry.getKey(), ((MAAvatarDTO) entry.getValue()).getAsset());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.hawkeye.domain.guest.repository.b
    @Nullable
    public Object j(@Nullable String str, @Nullable HawkeyeAssignableGuestsInfo.b bVar, boolean z, @NotNull Continuation<? super Result<HawkeyeAssignableGuestsInfo>> continuation) throws Throwable {
        C0016c c0016c;
        Throwable th;
        gn0.a aVar;
        String str2;
        HawkeyeAssignableGuestsInfo.b bVar2;
        boolean z2;
        gn0.a aVar2;
        int i;
        o oVar;
        gn0.a aVar3;
        o oVar2;
        Result.Success failure;
        if (continuation instanceof C0016c) {
            c0016c = (C0016c) continuation;
            int i2 = c0016c.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0016c.label = i2 - Integer.MIN_VALUE;
            } else {
                c0016c = new C0016c(continuation);
            }
        } else {
            c0016c = new C0016c(continuation);
        }
        Object objG = c0016c.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c0016c.label;
        try {
            try {
                try {
                    if (i3 == 0) {
                        ResultKt.throwOnFailure(objG);
                        gn0.a aVar4 = this.mutex;
                        c0016c.L$0 = str;
                        c0016c.L$1 = bVar;
                        c0016c.L$2 = aVar4;
                        c0016c.Z$0 = z;
                        c0016c.I$0 = 0;
                        c0016c.label = 1;
                        if (aVar4.q((Object) null, c0016c) != coroutine_suspended) {
                            str2 = str;
                            bVar2 = bVar;
                            z2 = z;
                            aVar2 = aVar4;
                            i = 0;
                        }
                        return coroutine_suspended;
                    }
                    if (i3 != 1) {
                        if (i3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        oVar2 = (o) c0016c.L$3;
                        aVar3 = (gn0.a) c0016c.L$2;
                        try {
                            ResultKt.throwOnFailure(objG);
                            failure = new Result.Success((HawkeyeAssignableGuestsInfo) objG);
                        } catch (Exception e2) {
                            e = e2;
                            oVar2.recordHandledException(e);
                            failure = new Result.Failure(e);
                        }
                        aVar3.u((Object) null);
                        return failure;
                    }
                    int i4 = c0016c.I$0;
                    boolean z3 = c0016c.Z$0;
                    gn0.a aVar5 = (gn0.a) c0016c.L$2;
                    HawkeyeAssignableGuestsInfo.b bVar3 = (HawkeyeAssignableGuestsInfo.b) c0016c.L$1;
                    str2 = (String) c0016c.L$0;
                    ResultKt.throwOnFailure(objG);
                    i = i4;
                    z2 = z3;
                    aVar2 = aVar5;
                    bVar2 = bVar3;
                    l0 l0VarB = g1.b();
                    d dVar = new d(str2, z2, bVar2, null);
                    c0016c.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                    c0016c.L$1 = SpillingKt.nullOutSpilledVariable(bVar2);
                    c0016c.L$2 = aVar2;
                    c0016c.L$3 = oVar;
                    c0016c.Z$0 = z2;
                    c0016c.I$0 = i;
                    c0016c.I$1 = 0;
                    c0016c.I$2 = 0;
                    c0016c.I$3 = 0;
                    c0016c.label = 2;
                    objG = kotlinx.coroutines.i.g(l0VarB, dVar, c0016c);
                    if (objG != coroutine_suspended) {
                        aVar3 = aVar2;
                        oVar2 = oVar;
                        failure = new Result.Success((HawkeyeAssignableGuestsInfo) objG);
                        aVar3.u((Object) null);
                        return failure;
                    }
                    return coroutine_suspended;
                } catch (Exception e3) {
                    e = e3;
                    aVar3 = aVar2;
                    oVar2 = oVar;
                    oVar2.recordHandledException(e);
                    failure = new Result.Failure(e);
                }
                oVar = this.crashHelper;
            } catch (Throwable th2) {
                th = th2;
                aVar = aVar2;
                aVar.u((Object) null);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            aVar = coroutine_suspended;
        }
    }
}
