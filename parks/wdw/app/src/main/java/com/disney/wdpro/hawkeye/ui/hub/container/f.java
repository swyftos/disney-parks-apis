package com.disney.wdpro.hawkeye.ui.hub.container;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.domain.guest.usecase.i;
import com.disney.wdpro.hawkeye.ui.HawkeyeContainerActivity;
import com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator;
import com.disney.wdpro.ma.support.banner.MABannerAction;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.Collection;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002\"#B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/container/f;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/i;", "getGuests", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator;", "screenNavigator", "Lhr/b;", "Lqr/a;", "contentRepository", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/guest/usecase/i;Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator;Lhr/b;)V", "", "navigateToManageScreen", "", "x", "(Z)V", "Lcom/disney/wdpro/hawkeye/ui/HawkeyeContainerActivity$ManageParams;", "manageParam", "z", "(Lcom/disney/wdpro/hawkeye/ui/HawkeyeContainerActivity$ManageParams;)V", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/i;", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator;", "Lhr/b;", "content", "Lqr/a;", "Z", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/hawkeye/ui/hub/container/f$b;", "_viewContentLiveData", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "w", "()Landroidx/lifecycle/m0;", "viewContentLiveData", "b", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<ViewContent> _viewContentLiveData;
    private qr.a content;

    @NotNull
    private final hr.b<qr.a> contentRepository;

    @NotNull
    private final i getGuests;
    private boolean navigateToManageScreen;

    @NotNull
    private final HawkeyeScreenNavigator screenNavigator;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/container/f$a;", "", "<init>", "()V", "b", "a", "c", "Lcom/disney/wdpro/hawkeye/ui/hub/container/f$a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/container/f$a$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/container/f$a$c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.container.f$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/container/f$a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/container/f$a;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0031a extends a {
            public static final int $stable = 0;

            @NotNull
            public static final C0031a INSTANCE = new C0031a();

            private C0031a() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/container/f$a$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/container/f$a;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class b extends a {
            public static final int $stable = 0;

            @NotNull
            public static final b INSTANCE = new b();

            private b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.container.f$a$c, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/container/f$a$c;", "Lcom/disney/wdpro/hawkeye/ui/hub/container/f$a;", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "bannerConfig", "<init>", "(Lcom/disney/wdpro/ma/support/banner/MABannerConfig;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "a", "()Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ErrorRetry extends a {
            public static final int $stable = 8;

            @NotNull
            private final MABannerConfig bannerConfig;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ErrorRetry(@NotNull MABannerConfig mABannerConfig) {
                super(null);
                Intrinsics.checkNotNullParameter(mABannerConfig, "bannerConfig");
                this.bannerConfig = mABannerConfig;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final MABannerConfig getBannerConfig() {
                return this.bannerConfig;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ErrorRetry) && Intrinsics.areEqual(this.bannerConfig, ((ErrorRetry) other).bannerConfig);
            }

            public int hashCode() {
                return this.bannerConfig.hashCode();
            }

            @NotNull
            public String toString() {
                return "ErrorRetry(bannerConfig=" + this.bannerConfig + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.container.f$b, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/container/f$b;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "Lcom/disney/wdpro/hawkeye/ui/hub/container/f$a;", "contentState", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/hawkeye/ui/hub/container/f$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/hawkeye/ui/hub/container/f$a;", "a", "()Lcom/disney/wdpro/hawkeye/ui/hub/container/f$a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ViewContent {
        public static final int $stable = 8;

        @NotNull
        private final a contentState;

        @NotNull
        private final TextWithAccessibility screenTitle;

        public ViewContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull a aVar) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(aVar, "contentState");
            this.screenTitle = textWithAccessibility;
            this.contentState = aVar;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentState() {
            return this.contentState;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewContent)) {
                return false;
            }
            ViewContent viewContent = (ViewContent) other;
            return Intrinsics.areEqual(this.screenTitle, viewContent.screenTitle) && Intrinsics.areEqual(this.contentState, viewContent.contentState);
        }

        public int hashCode() {
            return (this.screenTitle.hashCode() * 31) + this.contentState.hashCode();
        }

        @NotNull
        public String toString() {
            return "ViewContent(screenTitle=" + this.screenTitle + ", contentState=" + this.contentState + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.container.HawkeyeContainerViewModel$loadGuests$1", f = "HawkeyeContainerViewModel.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeContainerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeContainerViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/container/HawkeyeContainerViewModel$loadGuests$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,124:1\n1#2:125\n*E\n"})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ HawkeyeContainerActivity.ManageParams $manageParam;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(HawkeyeContainerActivity.ManageParams manageParams, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$manageParam = manageParams;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(f fVar, HawkeyeContainerActivity.ManageParams manageParams, MABannerAction mABannerAction) {
            if (mABannerAction instanceof MABannerAction.Retry) {
                fVar.z(manageParams);
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f.this.new c(this.$manageParam, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            String strB;
            cv.b bVar;
            String strA;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                i iVar = f.this.getGuests;
                this.label = 1;
                obj = iVar.a(true, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                Result.Success success2 = success;
                Collection collection = (Collection) success2.getData();
                if (collection == null || collection.isEmpty()) {
                    f.this._viewContentLiveData.setValue(new ViewContent(TextWithAccessibility.Companion.empty(), a.C0031a.INSTANCE));
                } else {
                    HawkeyeHubGuest hawkeyeHubGuest = (HawkeyeHubGuest) CollectionsKt.firstOrNull((List) success2.getData());
                    if (hawkeyeHubGuest != null) {
                        f fVar = f.this;
                        HawkeyeContainerActivity.ManageParams manageParams = this.$manageParam;
                        if (fVar.navigateToManageScreen) {
                            fVar.screenNavigator.a(new HawkeyeScreenNavigator.a.PartyScreenDestination((List) success2.getData()));
                        } else {
                            HawkeyeScreenNavigator hawkeyeScreenNavigator = fVar.screenNavigator;
                            if (manageParams == null || (strB = manageParams.getGuestId()) == null) {
                                strB = hawkeyeHubGuest.d().b();
                            }
                            String str = strB;
                            List list = (List) success2.getData();
                            HawkeyeScreenNavigator.NavigationModifier navigationModifier = new HawkeyeScreenNavigator.NavigationModifier(null, null, true, 3, null);
                            cv.b[] bVarArrValues = cv.b.values();
                            int length = bVarArrValues.length;
                            int i2 = 0;
                            while (true) {
                                if (i2 >= length) {
                                    bVar = null;
                                    break;
                                }
                                bVar = bVarArrValues[i2];
                                String navigationId = bVar.getNavigationId();
                                if (manageParams == null || (strA = manageParams.a()) == null) {
                                    strA = "";
                                }
                                if (Intrinsics.areEqual(navigationId, strA)) {
                                    break;
                                }
                                i2++;
                            }
                            if (bVar == null) {
                                bVar = cv.b.MAGIC_BAND_PLUS;
                            }
                            hawkeyeScreenNavigator.a(new HawkeyeScreenNavigator.a.ManageScreenDestination(str, list, bVar, navigationModifier, manageParams != null ? manageParams.b() : null));
                        }
                    }
                }
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                final f fVar2 = f.this;
                final HawkeyeContainerActivity.ManageParams manageParams2 = this.$manageParam;
                f.this._viewContentLiveData.setValue(new ViewContent(TextWithAccessibility.Companion.empty(), new a.ErrorRetry(new MABannerConfig("", (String) null, new MABannerConfig.CtaConfig(true, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.container.g
                    public final Object invoke(Object obj2) {
                        return f.c.b(fVar2, manageParams2, (MABannerAction) obj2);
                    }
                }), (Throwable) null, 10, (DefaultConstructorMarker) null))));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public f(@NotNull i iVar, @NotNull HawkeyeScreenNavigator hawkeyeScreenNavigator, @NotNull hr.b<qr.a> bVar) {
        Intrinsics.checkNotNullParameter(iVar, "getGuests");
        Intrinsics.checkNotNullParameter(hawkeyeScreenNavigator, "screenNavigator");
        Intrinsics.checkNotNullParameter(bVar, "contentRepository");
        this.getGuests = iVar;
        this.screenNavigator = hawkeyeScreenNavigator;
        this.contentRepository = bVar;
        this._viewContentLiveData = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(f fVar, boolean z, MABannerAction mABannerAction) {
        Intrinsics.checkNotNullParameter(mABannerAction, "it");
        if (mABannerAction instanceof MABannerAction.Retry) {
            fVar.x(z);
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final m0<ViewContent> w() {
        return this._viewContentLiveData;
    }

    public final void x(final boolean navigateToManageScreen) {
        this.navigateToManageScreen = navigateToManageScreen;
        Result.Success content = this.contentRepository.getContent();
        if (!(content instanceof Result.Success)) {
            this._viewContentLiveData.setValue(new ViewContent(TextWithAccessibility.Companion.empty(), new a.ErrorRetry(new MABannerConfig("", (String) null, new MABannerConfig.CtaConfig(true, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.container.e
                public final Object invoke(Object obj) {
                    return f.y(this.a, navigateToManageScreen, (MABannerAction) obj);
                }
            }), (Throwable) null, 10, (DefaultConstructorMarker) null))));
            return;
        }
        this.content = (qr.a) content.getData();
        r0<ViewContent> r0Var = this._viewContentLiveData;
        qr.a aVar = this.content;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("content");
            aVar = null;
        }
        r0Var.setValue(new ViewContent(aVar.i(), a.b.INSTANCE));
    }

    public final void z(@Nullable HawkeyeContainerActivity.ManageParams manageParam) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new c(manageParam, null), 3, (Object) null);
    }
}
