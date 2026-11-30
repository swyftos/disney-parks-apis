package com.disney.wdpro.async_messaging.salesforce;

import android.os.Bundle;
import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.couchbase.lite.internal.BaseTLSIdentity;
import com.couchbase.lite.internal.core.C4Constants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import n1.b3;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 72\u00020\u0001:\u00018B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0017\u0010\u0012J\u001d\u0010\u001a\u001a\u00020\u00102\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u001c\u0010\u0014J\u000f\u0010\u001d\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u001d\u0010\u0014J\u0015\u0010 \u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\"H\u0000¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u001e¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0010¢\u0006\u0004\b(\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010+R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010,R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010-R\u001f\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0018\u00103\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u00069"}, d2 = {"Lcom/disney/wdpro/async_messaging/salesforce/s;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/async_messaging/salesforce/repository/n;", "salesForceRepository", "Lcom/disney/wdpro/async_messaging/analytics/d;", "liveChatAnalytics", "Lcom/disney/wdpro/async_messaging/salesforce/android/smi/messaging/features/core/a;", "hiddenPreChat", "Lcom/disney/wdpro/async_messaging/salesforce/p;", "salesForceSdeSender", "Lll/d;", "preferenceStorage", "<init>", "(Lcom/disney/wdpro/async_messaging/salesforce/repository/n;Lcom/disney/wdpro/async_messaging/analytics/d;Lcom/disney/wdpro/async_messaging/salesforce/android/smi/messaging/features/core/a;Lcom/disney/wdpro/async_messaging/salesforce/p;Lll/d;)V", "Landroid/os/Bundle;", "bundle", "", "w", "(Landroid/os/Bundle;)V", "x", "()V", BaseTLSIdentity.CERT_ATTRIBUTE_COUNTRY, "z", "B", "Lkotlin/Function0;", "onExit", "s", "(Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "E", "D", "", "value", "G", "(Z)V", "", "sde", "F", "(Ljava/lang/String;)V", "A", "()Z", "H", "Lcom/disney/wdpro/async_messaging/salesforce/repository/n;", "Lcom/disney/wdpro/async_messaging/analytics/d;", "Lcom/disney/wdpro/async_messaging/salesforce/android/smi/messaging/features/core/a;", "Lcom/disney/wdpro/async_messaging/salesforce/p;", "Lll/d;", "Landroidx/lifecycle/m0;", "surveyIntercept", "Landroidx/lifecycle/m0;", "y", "()Landroidx/lifecycle/m0;", "intentBundle", "Landroid/os/Bundle;", "configuredChatView", "Z", "Companion", "a", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nSalesForceViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SalesForceViewModel.kt\ncom/disney/wdpro/async_messaging/salesforce/SalesForceViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,139:1\n1#2:140\n*E\n"})
public final class s extends r1 {

    @NotNull
    public static final String EXTRA_LIVE_CHAT_EXTENSION = "LiveChatTileExtension";

    @NotNull
    public static final String EXTRA_PAGE_NAME = "pageName";

    @NotNull
    public static final String EXTRA_SDE = "SDE";

    @NotNull
    public static final String PREF_TIMESTAMP = "PREF_LIVE_CHAT_TIMESTAMP";
    private boolean configuredChatView;

    @NotNull
    private final com.disney.wdpro.async_messaging.salesforce.android.smi.messaging.features.core.a hiddenPreChat;

    @Nullable
    private Bundle intentBundle;

    @NotNull
    private final com.disney.wdpro.async_messaging.analytics.d liveChatAnalytics;

    @NotNull
    private final ll.d preferenceStorage;

    @NotNull
    private final com.disney.wdpro.async_messaging.salesforce.repository.n salesForceRepository;

    @NotNull
    private final p salesForceSdeSender;

    @NotNull
    private final m0<String> surveyIntercept;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.SalesForceViewModel$sendSde$1", f = "SalesForceViewModel.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $sde;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$sde = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return s.this.new b(this.$sde, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                p pVar = s.this.salesForceSdeSender;
                String str = this.$sde;
                String strU = s.this.salesForceRepository.u();
                this.label = 1;
                if (pVar.g(str, strU, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public s(@NotNull com.disney.wdpro.async_messaging.salesforce.repository.n nVar, @NotNull com.disney.wdpro.async_messaging.analytics.d dVar, @NotNull com.disney.wdpro.async_messaging.salesforce.android.smi.messaging.features.core.a aVar, @NotNull p pVar, @NotNull ll.d dVar2) {
        Intrinsics.checkNotNullParameter(nVar, "salesForceRepository");
        Intrinsics.checkNotNullParameter(dVar, "liveChatAnalytics");
        Intrinsics.checkNotNullParameter(aVar, "hiddenPreChat");
        Intrinsics.checkNotNullParameter(pVar, "salesForceSdeSender");
        Intrinsics.checkNotNullParameter(dVar2, "preferenceStorage");
        this.salesForceRepository = nVar;
        this.liveChatAnalytics = dVar;
        this.hiddenPreChat = aVar;
        this.salesForceSdeSender = pVar;
        this.preferenceStorage = dVar2;
        this.surveyIntercept = androidx.lifecycle.q.c(nVar.w(), (CoroutineContext) null, 0L, 3, (Object) null);
    }

    private final void C() {
        this.salesForceRepository.A(this.hiddenPreChat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(s sVar, Function0 function0, int i, n1.m mVar, int i2) {
        sVar.s(function0, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private final void w(Bundle bundle) {
        this.intentBundle = bundle;
        if (bundle != null) {
            String string = null;
            if (bundle.containsKey(EXTRA_LIVE_CHAT_EXTENSION) && bundle.getBoolean(EXTRA_LIVE_CHAT_EXTENSION, false)) {
                this.preferenceStorage.putLong(PREF_TIMESTAMP, System.currentTimeMillis());
                string = bundle.getString(EXTRA_SDE, null);
            }
            String string2 = bundle.getString(EXTRA_PAGE_NAME);
            if (string2 != null) {
                this.liveChatAnalytics.d(string2);
                this.hiddenPreChat.getHidden().i(string2);
            }
            this.hiddenPreChat.getHidden().j(string);
            if (string != null) {
                F(string);
            }
        }
    }

    private final void x() {
        if (this.configuredChatView) {
            return;
        }
        this.configuredChatView = true;
        z();
    }

    private final void z() {
        this.salesForceRepository.x();
    }

    public final boolean A() {
        return this.salesForceRepository.y();
    }

    public final void B(@Nullable Bundle bundle) {
        w(bundle);
        C();
        x();
    }

    public final void D() {
        this.liveChatAnalytics.a();
    }

    public final void E() {
        this.liveChatAnalytics.c();
    }

    public final void F(@NotNull String sde) {
        Intrinsics.checkNotNullParameter(sde, "sde");
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new b(sde, null), 3, (Object) null);
    }

    public final void G(boolean value) {
        this.salesForceRepository.B(value);
    }

    public final void H() {
        this.liveChatAnalytics.b();
        this.salesForceRepository.t();
    }

    public final void s(@NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(function0, "onExit");
        n1.m mVarA = mVar.A(-197219928);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(this) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(-197219928, i2, -1, "com.disney.wdpro.async_messaging.salesforce.SalesForceViewModel.SalesForceUi (SalesForceViewModel.kt:100)");
            }
            this.salesForceRepository.d(function0, mVarA, i2 & 14);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.async_messaging.salesforce.r
                public final Object invoke(Object obj, Object obj2) {
                    return s.t(this.a, function0, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final m0<String> y() {
        return this.surveyIntercept;
    }
}
