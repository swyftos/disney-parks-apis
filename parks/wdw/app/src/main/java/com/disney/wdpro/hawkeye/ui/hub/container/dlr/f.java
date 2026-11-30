package com.disney.wdpro.hawkeye.ui.hub.container.dlr;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.domain.HawkeyeVid;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.hawkeye.ui.HawkeyeContainerActivity;
import com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.authentication.LoginExtensionsKt;
import com.disney.wdpro.ma.support.banner.MABannerAction;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.looksery.sdk.touch.Gestures;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.c0;
import po0.h0;
import po0.j0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001.B/\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ:\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010 R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010!R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010&\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010(\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020#0*8F¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/container/dlr/f;", "Landroidx/lifecycle/r1;", "Lhr/b;", "Lvr/a;", "contentScreenRepository", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator;", "screenNavigator", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/hawkeye/domain/products/usecase/a;", "hawkeyeGetProductsUseCase", "<init>", "(Lhr/b;Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/hawkeye/domain/products/usecase/a;)V", "Lkr/e;", "textWithIcon", "", "bannerMessage", "bannerTitle", "Lkotlin/Function0;", "", "retryHandler", "G", "(Lkr/e;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "E", "()V", "C", "Lcom/disney/wdpro/hawkeye/ui/HawkeyeContainerActivity$a$a;", "navigateToManageScreen", "F", "(Lcom/disney/wdpro/hawkeye/ui/HawkeyeContainerActivity$a$a;)V", "Lhr/b;", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/hawkeye/domain/products/usecase/a;", "Lpo0/c0;", "Lcom/disney/wdpro/hawkeye/ui/hub/container/dlr/f$a;", "_screenStateFlow", "Lpo0/c0;", "screenContent", "Lvr/a;", "navigateToListScreen", "Lcom/disney/wdpro/hawkeye/ui/HawkeyeContainerActivity$a$a;", "Lpo0/h0;", "D", "()Lpo0/h0;", "screenStateFlow", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final c0<a> _screenStateFlow;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final hr.b<vr.a> contentScreenRepository;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.products.usecase.a hawkeyeGetProductsUseCase;

    @Nullable
    private HawkeyeContainerActivity.a.a navigateToListScreen;
    private vr.a screenContent;

    @NotNull
    private final HawkeyeScreenNavigator screenNavigator;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/container/dlr/f$a;", "", "<init>", "()V", "c", "b", "a", "Lcom/disney/wdpro/hawkeye/ui/hub/container/dlr/f$a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/container/dlr/f$a$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/container/dlr/f$a$c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.container.dlr.f$a$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/container/dlr/f$a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/container/dlr/f$a;", "Lkr/e;", "textWithIcon", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "bannerConfig", "<init>", "(Lkr/e;Lcom/disney/wdpro/ma/support/banner/MABannerConfig;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkr/e;", "b", "()Lkr/e;", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "a", "()Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ErrorWithRetry extends a {
            public static final int $stable = 8;

            @NotNull
            private final MABannerConfig bannerConfig;

            @NotNull
            private final kr.e textWithIcon;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ErrorWithRetry(@NotNull kr.e eVar, @NotNull MABannerConfig mABannerConfig) {
                super(null);
                Intrinsics.checkNotNullParameter(eVar, "textWithIcon");
                Intrinsics.checkNotNullParameter(mABannerConfig, "bannerConfig");
                this.textWithIcon = eVar;
                this.bannerConfig = mABannerConfig;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final MABannerConfig getBannerConfig() {
                return this.bannerConfig;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final kr.e getTextWithIcon() {
                return this.textWithIcon;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ErrorWithRetry)) {
                    return false;
                }
                ErrorWithRetry errorWithRetry = (ErrorWithRetry) other;
                return Intrinsics.areEqual(this.textWithIcon, errorWithRetry.textWithIcon) && Intrinsics.areEqual(this.bannerConfig, errorWithRetry.bannerConfig);
            }

            public int hashCode() {
                return (this.textWithIcon.hashCode() * 31) + this.bannerConfig.hashCode();
            }

            @NotNull
            public String toString() {
                return "ErrorWithRetry(textWithIcon=" + this.textWithIcon + ", bannerConfig=" + this.bannerConfig + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/container/dlr/f$a$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/container/dlr/f$a;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class b extends a {
            public static final int $stable = 0;

            @NotNull
            public static final b INSTANCE = new b();

            private b() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/container/dlr/f$a$c;", "Lcom/disney/wdpro/hawkeye/ui/hub/container/dlr/f$a;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class c extends a {
            public static final int $stable = 0;

            @NotNull
            public static final c INSTANCE = new c();

            private c() {
                super(null);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HawkeyeContainerActivity.a.a.values().length];
            try {
                iArr[HawkeyeContainerActivity.a.a.NAVIGATE_TO_MANAGE_DETAILS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HawkeyeContainerActivity.a.a.NAVIGATE_TO_MAGIC_BAND_AND_MORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.container.dlr.HawkeyeDLRContainerViewModel$getProducts$1", f = "HawkeyeDLRContainerViewModel.kt", i = {1}, l = {106, 119}, m = "invokeSuspend", n = {"result"}, s = {"L$0"}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.container.dlr.HawkeyeDLRContainerViewModel$getProducts$1$1$1", f = "HawkeyeDLRContainerViewModel.kt", i = {}, l = {Gestures.TYPE_LONG_PRESS}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ f this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(f fVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = fVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    c0 c0Var = this.this$0._screenStateFlow;
                    a.c cVar = a.c.INSTANCE;
                    this.label = 1;
                    if (c0Var.emit(cVar, this) == coroutine_suspended) {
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

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(f fVar) {
            i.d(s1.a(fVar), (CoroutineContext) null, (r0) null, new a(fVar, null), 3, (Object) null);
            fVar.C();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f.this.new c(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x010f, code lost:
        
            if (r3.G(r4, r1, r6, r7, r9) == r0) goto L44;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            String strB;
            HawkeyeVid hawkeyeVidD;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            com.disney.wdpro.hawkeye.domain.products.usecase.a aVar = f.this.hawkeyeGetProductsUseCase;
            HawkeyeHubGuest.d dVar = HawkeyeHubGuest.d.MAGIC_BAND_PLUS;
            this.label = 1;
            obj = aVar.a(dVar, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                List list = (List) success.getData();
                String loggedInUserSwid = LoginExtensionsKt.getLoggedInUserSwid(f.this.authenticationManager);
                if (loggedInUserSwid == null) {
                    return Unit.INSTANCE;
                }
                HawkeyeScreenNavigator hawkeyeScreenNavigator = f.this.screenNavigator;
                HawkeyeProduct hawkeyeProduct = (HawkeyeProduct) CollectionsKt.firstOrNull(list);
                if (hawkeyeProduct == null || (hawkeyeVidD = hawkeyeProduct.d()) == null || (strB = hawkeyeVidD.b()) == null) {
                    strB = "";
                }
                hawkeyeScreenNavigator.a(new HawkeyeScreenNavigator.a.DLRMbpDetailsScreenDestination(loggedInUserSwid, strB, list));
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                f fVar = f.this;
                vr.a aVar2 = f.this.screenContent;
                vr.a aVar3 = null;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    aVar2 = null;
                }
                TextWithAccessibility textWithAccessibilityC = aVar2.e().a().c();
                vr.a aVar4 = f.this.screenContent;
                if (aVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    aVar4 = null;
                }
                kr.e eVar = new kr.e(textWithAccessibilityC, aVar4.e().a().a());
                vr.a aVar5 = f.this.screenContent;
                if (aVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    aVar5 = null;
                }
                String text = aVar5.e().a().b().a().getText();
                vr.a aVar6 = f.this.screenContent;
                if (aVar6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                } else {
                    aVar3 = aVar6;
                }
                String text2 = aVar3.e().a().b().b().getText();
                final f fVar2 = f.this;
                Function0 function0 = new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.container.dlr.g
                    public final Object invoke() {
                        return f.c.b(fVar2);
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                this.label = 2;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.container.dlr.HawkeyeDLRContainerViewModel$initialize$1", f = "HawkeyeDLRContainerViewModel.kt", i = {1}, l = {60, 67}, m = "invokeSuspend", n = {"screenContentResult"}, s = {"L$0"}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f.this.new d(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x006b, code lost:
        
            if (r1.emit(r3, r4) == r0) goto L18;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0Var = f.this._screenStateFlow;
                a.c cVar = a.c.INSTANCE;
                this.label = 1;
                if (c0Var.emit(cVar, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            Result.Success content = f.this.contentScreenRepository.getContent();
            if (content instanceof Result.Success) {
                f.this.screenContent = (vr.a) content.getData();
                f.this.E();
            } else {
                c0 c0Var2 = f.this._screenStateFlow;
                a.b bVar = a.b.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(content);
                this.label = 2;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public f(@NotNull hr.b<vr.a> bVar, @NotNull HawkeyeScreenNavigator hawkeyeScreenNavigator, @NotNull AuthenticationManager authenticationManager, @NotNull com.disney.wdpro.hawkeye.domain.products.usecase.a aVar) {
        Intrinsics.checkNotNullParameter(bVar, "contentScreenRepository");
        Intrinsics.checkNotNullParameter(hawkeyeScreenNavigator, "screenNavigator");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(aVar, "hawkeyeGetProductsUseCase");
        this.contentScreenRepository = bVar;
        this.screenNavigator = hawkeyeScreenNavigator;
        this.authenticationManager = authenticationManager;
        this.hawkeyeGetProductsUseCase = aVar;
        this._screenStateFlow = j0.b(0, 0, (oo0.a) null, 6, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C() {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new c(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void E() throws NoWhenBranchMatchedException {
        HawkeyeContainerActivity.a.a aVar = this.navigateToListScreen;
        if (aVar != null) {
            int i = b.$EnumSwitchMapping$0[aVar.ordinal()];
            if (i == 1) {
                C();
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                this.screenNavigator.a(HawkeyeScreenNavigator.a.c.INSTANCE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object G(kr.e eVar, String str, String str2, final Function0<Unit> function0, Continuation<? super Unit> continuation) {
        Object objEmit = this._screenStateFlow.emit(new a.ErrorWithRetry(eVar, new MABannerConfig(str, str2, new MABannerConfig.CtaConfig(true, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.container.dlr.e
            public final Object invoke(Object obj) {
                return f.H(function0, (MABannerAction) obj);
            }
        }), (Throwable) null, 8, (DefaultConstructorMarker) null)), continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(Function0 function0, MABannerAction mABannerAction) {
        Intrinsics.checkNotNullParameter(mABannerAction, "it");
        if (mABannerAction instanceof MABannerAction.Retry) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final h0<a> D() {
        return this._screenStateFlow;
    }

    public final void F(@Nullable HawkeyeContainerActivity.a.a navigateToManageScreen) {
        this.navigateToListScreen = navigateToManageScreen;
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new d(null), 3, (Object) null);
    }
}
