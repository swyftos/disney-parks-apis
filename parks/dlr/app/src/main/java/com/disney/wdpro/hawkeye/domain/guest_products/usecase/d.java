package com.disney.wdpro.hawkeye.domain.guest_products.usecase;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J0\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\b0\u000bj\b\u0012\u0004\u0012\u00020\b`\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0096B¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest_products/usecase/d;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/usecase/c;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/d;", "guestProductAssociationRepository", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "dispatchers", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/d;Lcom/disney/wdpro/ma/coroutines/MADispatchers;)V", StringUtils.EMPTY, "guestId", "vid", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "invoke", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/d;", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements c {

    @NotNull
    private final MADispatchers dispatchers;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.guest_products.repository.d guestProductAssociationRepository;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.guest_products.usecase.HawkeyeGuestProductUpdateAssociationUseCaseImpl$invoke$2", f = "HawkeyeGuestProductUpdateAssociationUseCaseImpl.kt", i = {}, l = {18}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends String>>, Object> {
        final /* synthetic */ String $guestId;
        final /* synthetic */ String $vid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, String str2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$guestId = str;
            this.$vid = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new a(this.$guestId, this.$vid, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            com.disney.wdpro.hawkeye.domain.guest_products.repository.d dVar = d.this.guestProductAssociationRepository;
            String str = this.$guestId;
            String str2 = this.$vid;
            this.label = 1;
            Object objA = dVar.a(str, str2, this);
            return objA == coroutine_suspended ? coroutine_suspended : objA;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<String>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public d(@NotNull com.disney.wdpro.hawkeye.domain.guest_products.repository.d dVar, @NotNull MADispatchers mADispatchers) {
        Intrinsics.checkNotNullParameter(dVar, "guestProductAssociationRepository");
        Intrinsics.checkNotNullParameter(mADispatchers, "dispatchers");
        this.guestProductAssociationRepository = dVar;
        this.dispatchers = mADispatchers;
    }

    @Override // com.disney.wdpro.hawkeye.domain.guest_products.usecase.c
    @Nullable
    public Object invoke(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Result<String>> continuation) {
        return i.g(this.dispatchers.getIoDispatcher(), new a(str, str2, null), continuation);
    }
}
