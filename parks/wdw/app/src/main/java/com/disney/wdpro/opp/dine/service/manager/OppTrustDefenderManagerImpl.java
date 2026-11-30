package com.disney.wdpro.opp.dine.service.manager;

import android.content.Context;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.threatmetrix.TrustDefenderMobile.ProfileNotifyV2;
import com.threatmetrix.TrustDefenderMobile.TrustDefenderMobile;
import java.util.Objects;
import java.util.UUID;
import javax.inject.Inject;
import javax.inject.Named;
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
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/service/manager/OppTrustDefenderManagerImpl;", "Lcom/disney/wdpro/opp/dine/service/manager/OppTrustDefenderManager;", "context", "Landroid/content/Context;", "trustDefenderMobile", "Lcom/threatmetrix/TrustDefenderMobile/TrustDefenderMobile;", "<init>", "(Landroid/content/Context;Lcom/threatmetrix/TrustDefenderMobile/TrustDefenderMobile;)V", "startProfiling", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getSessionID", "tidyUp", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OppTrustDefenderManagerImpl implements OppTrustDefenderManager {

    @NotNull
    private static final String TAG = "OppTrustDefenderManagerImpl";

    @NotNull
    private final Context context;

    @NotNull
    private final TrustDefenderMobile trustDefenderMobile;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.service.manager.OppTrustDefenderManagerImpl$startProfiling$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.service.manager.OppTrustDefenderManagerImpl$startProfiling$1", f = "OppTrustDefenderManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OppTrustDefenderManagerImpl.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OppTrustDefenderManagerImpl.this.trustDefenderMobile.doProfileRequest(OppTrustDefenderManagerImpl.this.context, OppTrustDefenderManagerImpl.this.context.getString(R.string.threat_metrix_org_id));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OppTrustDefenderManagerImpl(@NotNull Context context, @Named("OppDineTrustDefender") @NotNull TrustDefenderMobile trustDefenderMobile) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(trustDefenderMobile, "trustDefenderMobile");
        this.context = context;
        this.trustDefenderMobile = trustDefenderMobile;
        try {
            trustDefenderMobile.setCompletionNotifier(new ProfileNotifyV2() { // from class: com.disney.wdpro.opp.dine.service.manager.b
                public final void complete(TrustDefenderMobile.THMStatusCode tHMStatusCode) {
                    OppTrustDefenderManagerImpl._init_$lambda$0(tHMStatusCode);
                }
            });
        } catch (InterruptedException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(TrustDefenderMobile.THMStatusCode tHMStatusCode) {
        Intrinsics.checkNotNullParameter(tHMStatusCode, "status");
        Objects.toString(tHMStatusCode);
        TrustDefenderMobile.THMStatusCode tHMStatusCode2 = TrustDefenderMobile.THMStatusCode.THM_NotYet;
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.OppTrustDefenderManager
    @Nullable
    public String getSessionID() {
        return this.trustDefenderMobile.getSessionID();
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.OppTrustDefenderManager
    @NotNull
    public String startProfiling() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.trustDefenderMobile.setSessionID(string);
        i.d(q0.a(g1.b()), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
        return string;
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.OppTrustDefenderManager
    public void tidyUp() {
        this.trustDefenderMobile.tidyUp();
    }
}
