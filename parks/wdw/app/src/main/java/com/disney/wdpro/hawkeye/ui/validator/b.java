package com.disney.wdpro.hawkeye.ui.validator;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.hawkeye.ui.link.assignGuest.HawkeyeAssignGuestActivity;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.coroutines.AppCoroutineScope;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.Map;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y80.e;
import y80.f;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001-B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJG\u0010!\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\r2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001d2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010)R\u0016\u0010*\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/validator/b;", "Ly80/a;", "Lcom/disney/wdpro/hawkeye/domain/link/repository/a;", "lookupRepository", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lhr/b;", "Lcom/disney/wdpro/hawkeye/cms/validator/a;", "scanTabContentRepo", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/link/repository/a;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/analytics/o;Lhr/b;)V", "", "id", "name", "Ly80/c;", "tabType", "Lts/a;", "claimableProduct", "", "f", "(Ljava/lang/String;Ljava/lang/String;Ly80/c;Lts/a;)V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigateTo", "(Landroid/content/Context;)Lcom/disney/wdpro/aligator/NavigationEntry;", "navigateToConfirmation", "", "extraData", "Ly80/e;", "reservationLinkingCallBack", "validateLink", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ly80/c;Ly80/e;)V", "Lcom/disney/wdpro/hawkeye/domain/link/repository/a;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/analytics/o;", "Lkotlinx/coroutines/f2;", "job", "Lkotlinx/coroutines/f2;", "Lts/a;", "validatorContent", "Lcom/disney/wdpro/hawkeye/cms/validator/a;", "Companion", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements y80.a {

    @NotNull
    private static final String NOT_CLAIMABLE_MEDIA = "MBPlus_Validator_Not_Claimable";

    @NotNull
    private static final String VALIDATOR_BREADCRUMBS = "MBPlus_Validator";

    @NotNull
    private final AuthenticationManager authenticationManager;

    @Nullable
    private ts.a claimableProduct;

    @NotNull
    private final o crashHelper;

    @Nullable
    private f2 job;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.link.repository.a lookupRepository;

    @Nullable
    private final com.disney.wdpro.hawkeye.cms.validator.a validatorContent;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.validator.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.validator.MagicBandValidator$validateLink$1", f = "MagicBandValidator.kt", i = {0}, l = {92}, m = "invokeSuspend", n = {"response"}, s = {"L$0"}, v = 1)
    static final class C0104b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ String $name;
        final /* synthetic */ e $reservationLinkingCallBack;
        final /* synthetic */ y80.c $tabType;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.validator.b$b$a */
        @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/disney/wdpro/hawkeye/ui/validator/b$b$a", "Lcom/disney/wdpro/commons/t;", "Ly80/f;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a extends t<f> {
            a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0104b(String str, e eVar, String str2, y80.c cVar, Continuation<? super C0104b> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$reservationLinkingCallBack = eVar;
            this.$name = str2;
            this.$tabType = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new C0104b(this.$id, this.$reservationLinkingCallBack, this.$name, this.$tabType, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            a aVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar2 = new a();
                com.disney.wdpro.hawkeye.domain.link.repository.a aVar3 = b.this.lookupRepository;
                ts.b bVar = ts.b.VISUAL_ID;
                String str = this.$id;
                this.L$0 = aVar2;
                this.label = 1;
                Object objA = aVar3.a(bVar, str, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aVar = aVar2;
                obj = objA;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar = (a) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                Result.Success success2 = success;
                b.this.claimableProduct = (ts.a) success2.getData();
                if (((ts.a) success2.getData()).f()) {
                    aVar.setResult(new f(true, (String) null, 2, (DefaultConstructorMarker) null));
                    this.$reservationLinkingCallBack.a(aVar);
                } else {
                    b.this.f(this.$id, this.$name, this.$tabType, (ts.a) success2.getData());
                    com.disney.wdpro.hawkeye.cms.validator.a aVar4 = b.this.validatorContent;
                    aVar.setResult(new f(false, aVar4 != null ? aVar4.a() : null));
                    this.$reservationLinkingCallBack.a(aVar);
                }
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                b.this.crashHelper.recordBreadcrumb(b.VALIDATOR_BREADCRUMBS, MapsKt.mapOf(new Pair[]{TuplesKt.to("id", this.$id), TuplesKt.to("name", this.$name), TuplesKt.to("tabType", this.$tabType)}));
                b.this.crashHelper.recordHandledException(((Result.Failure) success).getException());
                com.disney.wdpro.hawkeye.cms.validator.a aVar5 = b.this.validatorContent;
                aVar.setResult(new f(false, aVar5 != null ? aVar5.b() : null));
                this.$reservationLinkingCallBack.a(aVar);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Inject
    public b(@NotNull com.disney.wdpro.hawkeye.domain.link.repository.a aVar, @NotNull AuthenticationManager authenticationManager, @NotNull o oVar, @NotNull hr.b<com.disney.wdpro.hawkeye.cms.validator.a> bVar) throws NoWhenBranchMatchedException {
        com.disney.wdpro.hawkeye.cms.validator.a aVar2;
        Intrinsics.checkNotNullParameter(aVar, "lookupRepository");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(bVar, "scanTabContentRepo");
        this.lookupRepository = aVar;
        this.authenticationManager = authenticationManager;
        this.crashHelper = oVar;
        Result.Success content = bVar.getContent();
        if (content instanceof Result.Success) {
            aVar2 = (com.disney.wdpro.hawkeye.cms.validator.a) content.getData();
        } else {
            if (!(content instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            oVar.recordHandledException(((Result.Failure) content).getException());
            aVar2 = null;
        }
        this.validatorContent = aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(String id, String name, y80.c tabType, ts.a claimableProduct) {
        this.crashHelper.recordBreadcrumb(VALIDATOR_BREADCRUMBS, MapsKt.mapOf(new Pair[]{TuplesKt.to("id", id), TuplesKt.to("name", name), TuplesKt.to("tabType", tabType)}));
        this.crashHelper.recordCustomEvent("Tracking", NOT_CLAIMABLE_MEDIA, MapsKt.mapOf(new Pair[]{TuplesKt.to(uy.c.MEDIA_TYPE, claimableProduct.c()), TuplesKt.to("swid", claimableProduct.e())}));
    }

    @NotNull
    public NavigationEntry<?> navigateTo(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ts.a aVar = this.claimableProduct;
        String strB = aVar != null ? aVar.b() : null;
        if (strB == null || strB.length() == 0) {
            this.crashHelper.recordHandledException(new IllegalStateException(strB + " is not valid"));
        }
        ts.a aVar2 = this.claimableProduct;
        String strD = aVar2 != null ? aVar2.d() : null;
        if (strD == null || strD.length() == 0) {
            this.crashHelper.recordHandledException(new IllegalStateException(strD + " is not valid"));
        }
        ts.a aVar3 = this.claimableProduct;
        String strA = aVar3 != null ? aVar3.a() : null;
        if (strA == null || strA.length() == 0) {
            this.crashHelper.recordHandledException(new IllegalStateException(strA + " is not valid"));
        }
        HawkeyeAssignGuestActivity.Companion companion = HawkeyeAssignGuestActivity.INSTANCE;
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null) {
            userSwid = "";
        }
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(companion.a(context, new HawkeyeAssignGuestActivity.AssignGuestParams(userSwid, strB == null ? "" : strB, strA == null ? "" : strA, strD == null ? "" : strD, null, 16, null))).w(d.STACK).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    @NotNull
    public NavigationEntry<?> navigateToConfirmation(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return navigateTo(context);
    }

    public void validateLink(@NotNull String id, @Nullable Map<String, String> extraData, @Nullable String name, @NotNull y80.c tabType, @NotNull e reservationLinkingCallBack) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(reservationLinkingCallBack, "reservationLinkingCallBack");
        f2 f2Var = this.job;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.job = i.d(AppCoroutineScope.INSTANCE, (CoroutineContext) null, (r0) null, new C0104b(id, reservationLinkingCallBack, name, tabType, null), 3, (Object) null);
    }
}
