package com.disney.wdpro.sag.data.service.metadata.manager;

import android.content.Context;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.di.ScanAndGoDataModule;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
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

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/data/service/metadata/manager/ScanAndGoTrustDefenderManagerImpl;", "Lcom/disney/wdpro/sag/data/service/metadata/manager/ScanAndGoTrustDefenderManager;", "context", "Landroid/content/Context;", "trustDefenderMobile", "Lcom/threatmetrix/TrustDefenderMobile/TrustDefenderMobile;", "<init>", "(Landroid/content/Context;Lcom/threatmetrix/TrustDefenderMobile/TrustDefenderMobile;)V", "startProfiling", "", "getSessionID", "tidyUp", "", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScanAndGoTrustDefenderManagerImpl implements ScanAndGoTrustDefenderManager {

    @NotNull
    private static final String TAG = "OppTrustDefenderManagerImpl";

    @NotNull
    private final Context context;

    @NotNull
    private final TrustDefenderMobile trustDefenderMobile;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.sag.data.service.metadata.manager.ScanAndGoTrustDefenderManagerImpl$startProfiling$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.data.service.metadata.manager.ScanAndGoTrustDefenderManagerImpl$startProfiling$1", f = "ScanAndGoTrustDefenderManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScanAndGoTrustDefenderManagerImpl.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ScanAndGoTrustDefenderManagerImpl.this.trustDefenderMobile.doProfileRequest(ScanAndGoTrustDefenderManagerImpl.this.context, ScanAndGoTrustDefenderManagerImpl.this.context.getString(R.string.threat_metrix_org_id));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public ScanAndGoTrustDefenderManagerImpl(@NotNull Context context, @Named(ScanAndGoDataModule.SCAN_AND_GO_TRUST_DEFENDER) @NotNull TrustDefenderMobile trustDefenderMobile) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(trustDefenderMobile, "trustDefenderMobile");
        this.context = context;
        this.trustDefenderMobile = trustDefenderMobile;
        try {
            trustDefenderMobile.setCompletionNotifier(new ProfileNotifyV2() { // from class: com.disney.wdpro.sag.data.service.metadata.manager.a
                public final void complete(TrustDefenderMobile.THMStatusCode tHMStatusCode) {
                    ScanAndGoTrustDefenderManagerImpl._init_$lambda$0(tHMStatusCode);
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

    @Override // com.disney.wdpro.sag.data.service.metadata.manager.ScanAndGoTrustDefenderManager
    @Nullable
    public String getSessionID() {
        return this.trustDefenderMobile.getSessionID();
    }

    @Override // com.disney.wdpro.sag.data.service.metadata.manager.ScanAndGoTrustDefenderManager
    @NotNull
    public String startProfiling() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.trustDefenderMobile.setSessionID(string);
        i.d(q0.a(g1.b()), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
        return string;
    }

    @Override // com.disney.wdpro.sag.data.service.metadata.manager.ScanAndGoTrustDefenderManager
    public void tidyUp() {
        this.trustDefenderMobile.tidyUp();
    }
}
