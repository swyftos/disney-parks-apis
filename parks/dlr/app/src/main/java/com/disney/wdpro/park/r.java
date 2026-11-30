package com.disney.wdpro.park;

import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManager;
import com.disney.wdpro.service.business.DestinationCode;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0010B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/park/r;", "Lcom/disney/wdpro/facilityui/fragments/detail/n$c;", "Lcom/disney/wdpro/my_plans_ui/manager/EADetailsManager;", "eaDetailManager", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "<init>", "(Lcom/disney/wdpro/my_plans_ui/manager/EADetailsManager;Lcom/disney/wdpro/service/business/DestinationCode;)V", "", "entitlementId", "Lcom/disney/wdpro/facilityui/fragments/detail/n$b;", "callback", "", "b", "(Ljava/lang/String;Lcom/disney/wdpro/facilityui/fragments/detail/n$b;)V", "Lcom/disney/wdpro/facilityui/fragments/detail/b;", "a", "()Lcom/disney/wdpro/facilityui/fragments/detail/b;", "Lcom/disney/wdpro/my_plans_ui/manager/EADetailsManager;", "Lcom/disney/wdpro/service/business/DestinationCode;", "cachedData", "Lcom/disney/wdpro/facilityui/fragments/detail/b;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class r implements com.disney.wdpro.facilityui.fragments.detail.n.c {

    @NotNull
    public static final String DLR_ENTITY_TYPE_KEY = "type";

    @NotNull
    public static final String ENTITLEMENT_ENTITY_TYPE_KEY = "entitlementIdEntityType";

    @NotNull
    public static final String WDW_ENTITY_TYPE_KEY = "entityType";

    @Nullable
    private com.disney.wdpro.facilityui.fragments.detail.b cachedData;

    @NotNull
    private final DestinationCode destinationCode;

    @NotNull
    private final EADetailsManager eaDetailManager;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.ExpeditedAccessDataProviderImpl$getExpeditedAccessData$1", f = "ExpeditedAccessDataProviderImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ com.disney.wdpro.facilityui.fragments.detail.n.b $callback;
        final /* synthetic */ String $entitlementId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, com.disney.wdpro.facilityui.fragments.detail.n.b bVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$entitlementId = str;
            this.$callback = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(com.disney.wdpro.facilityui.fragments.detail.n.b bVar, r rVar) {
            if (bVar != null) {
                bVar.a(rVar.cachedData);
            }
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return r.this.new b(this.$entitlementId, this.$callback, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DestinationCode destinationCode = DestinationCode.DLR;
            String strReplace$default = null;
            if (destinationCode == r.this.destinationCode) {
                String str = this.$entitlementId;
                if (str != null) {
                    strReplace$default = StringsKt.replace$default(str, r.ENTITLEMENT_ENTITY_TYPE_KEY, r.DLR_ENTITY_TYPE_KEY, false, 4, (Object) null);
                }
            } else {
                String str2 = this.$entitlementId;
                if (str2 != null) {
                    strReplace$default = StringsKt.replace$default(str2, r.ENTITLEMENT_ENTITY_TYPE_KEY, r.WDW_ENTITY_TYPE_KEY, false, 4, (Object) null);
                }
            }
            r rVar = r.this;
            rVar.cachedData = rVar.eaDetailManager.retrieveExpeditedAccessDetails(strReplace$default, false, destinationCode == r.this.destinationCode);
            Handler handler = new Handler(Looper.getMainLooper());
            final com.disney.wdpro.facilityui.fragments.detail.n.b bVar = this.$callback;
            final r rVar2 = r.this;
            handler.post(new Runnable() { // from class: com.disney.wdpro.park.s
                @Override // java.lang.Runnable
                public final void run() {
                    r.b.c(bVar, rVar2);
                }
            });
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public r(@NotNull EADetailsManager eADetailsManager, @NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(eADetailsManager, "eaDetailManager");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        this.eaDetailManager = eADetailsManager;
        this.destinationCode = destinationCode;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public com.disney.wdpro.facilityui.fragments.detail.b getCachedData() {
        return this.cachedData;
    }

    public void b(@Nullable String entitlementId, @Nullable com.disney.wdpro.facilityui.fragments.detail.n.b callback) {
        kotlinx.coroutines.i.d(kotlinx.coroutines.q0.a(kotlinx.coroutines.g1.b()), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(entitlementId, callback, null), 3, (Object) null);
    }
}
