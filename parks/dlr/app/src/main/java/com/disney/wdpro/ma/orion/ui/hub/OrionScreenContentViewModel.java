package com.disney.wdpro.ma.orion.ui.hub;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.hub.OrionHubScreenContent;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/hub/OrionScreenContentViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/hub/OrionHubScreenContent;", "hubContentRepository", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;)V", "", "getScreenContent", "()V", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/orion/ui/hub/OrionScreenContentViewModel$UiState;", "_state", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "getState", "()Landroidx/lifecycle/m0;", "state", "UiState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionScreenContentViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<UiState> _state;

    @NotNull
    private final OrionScreenContentRepository<OrionHubScreenContent> hubContentRepository;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/hub/OrionScreenContentViewModel$UiState;", "", "<init>", "()V", "ScreenContentRetrieved", "ErrorRetrievingScreenContent", "Lcom/disney/wdpro/ma/orion/ui/hub/OrionScreenContentViewModel$UiState$ErrorRetrievingScreenContent;", "Lcom/disney/wdpro/ma/orion/ui/hub/OrionScreenContentViewModel$UiState$ScreenContentRetrieved;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UiState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/hub/OrionScreenContentViewModel$UiState$ErrorRetrievingScreenContent;", "Lcom/disney/wdpro/ma/orion/ui/hub/OrionScreenContentViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ErrorRetrievingScreenContent extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final ErrorRetrievingScreenContent INSTANCE = new ErrorRetrievingScreenContent();

            private ErrorRetrievingScreenContent() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/hub/OrionScreenContentViewModel$UiState$ScreenContentRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/hub/OrionScreenContentViewModel$UiState;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "tipBoardTabTitle", "itineraryTabTitle", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getTipBoardTabTitle", "getItineraryTabTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ScreenContentRetrieved extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility itineraryTabTitle;

            @NotNull
            private final TextWithAccessibility screenTitle;

            @NotNull
            private final TextWithAccessibility tipBoardTabTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScreenContentRetrieved(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "tipBoardTabTitle");
                Intrinsics.checkNotNullParameter(textWithAccessibility3, "itineraryTabTitle");
                this.screenTitle = textWithAccessibility;
                this.tipBoardTabTitle = textWithAccessibility2;
                this.itineraryTabTitle = textWithAccessibility3;
            }

            public static /* synthetic */ ScreenContentRetrieved copy$default(ScreenContentRetrieved screenContentRetrieved, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = screenContentRetrieved.screenTitle;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility2 = screenContentRetrieved.tipBoardTabTitle;
                }
                if ((i & 4) != 0) {
                    textWithAccessibility3 = screenContentRetrieved.itineraryTabTitle;
                }
                return screenContentRetrieved.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility3);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getTipBoardTabTitle() {
                return this.tipBoardTabTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final TextWithAccessibility getItineraryTabTitle() {
                return this.itineraryTabTitle;
            }

            @NotNull
            public final ScreenContentRetrieved copy(@NotNull TextWithAccessibility screenTitle, @NotNull TextWithAccessibility tipBoardTabTitle, @NotNull TextWithAccessibility itineraryTabTitle) {
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                Intrinsics.checkNotNullParameter(tipBoardTabTitle, "tipBoardTabTitle");
                Intrinsics.checkNotNullParameter(itineraryTabTitle, "itineraryTabTitle");
                return new ScreenContentRetrieved(screenTitle, tipBoardTabTitle, itineraryTabTitle);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ScreenContentRetrieved)) {
                    return false;
                }
                ScreenContentRetrieved screenContentRetrieved = (ScreenContentRetrieved) other;
                return Intrinsics.areEqual(this.screenTitle, screenContentRetrieved.screenTitle) && Intrinsics.areEqual(this.tipBoardTabTitle, screenContentRetrieved.tipBoardTabTitle) && Intrinsics.areEqual(this.itineraryTabTitle, screenContentRetrieved.itineraryTabTitle);
            }

            @NotNull
            public final TextWithAccessibility getItineraryTabTitle() {
                return this.itineraryTabTitle;
            }

            @NotNull
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            public final TextWithAccessibility getTipBoardTabTitle() {
                return this.tipBoardTabTitle;
            }

            public int hashCode() {
                return (((this.screenTitle.hashCode() * 31) + this.tipBoardTabTitle.hashCode()) * 31) + this.itineraryTabTitle.hashCode();
            }

            @NotNull
            public String toString() {
                return "ScreenContentRetrieved(screenTitle=" + this.screenTitle + ", tipBoardTabTitle=" + this.tipBoardTabTitle + ", itineraryTabTitle=" + this.itineraryTabTitle + ")";
            }
        }

        public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UiState() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.hub.OrionScreenContentViewModel$getScreenContent$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.hub.OrionScreenContentViewModel$getScreenContent$1", f = "OrionScreenContentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionScreenContentViewModel.this.new AnonymousClass1(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object screenContentRetrieved;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            r0 r0Var = OrionScreenContentViewModel.this._state;
            Result.Success screenContent = OrionScreenContentViewModel.this.hubContentRepository.getScreenContent();
            if (screenContent instanceof Result.Success) {
                Result.Success success = screenContent;
                screenContentRetrieved = new UiState.ScreenContentRetrieved(((OrionHubScreenContent) success.getData()).getTitle(), ((OrionHubScreenContent) success.getData()).getTipBoardTabLabel(), ((OrionHubScreenContent) success.getData()).getMyScheduleTabLabel());
            } else {
                if (!(screenContent instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                screenContentRetrieved = UiState.ErrorRetrievingScreenContent.INSTANCE;
            }
            r0Var.setValue(screenContentRetrieved);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionScreenContentViewModel(@NotNull OrionScreenContentRepository<OrionHubScreenContent> orionScreenContentRepository) {
        Intrinsics.checkNotNullParameter(orionScreenContentRepository, "hubContentRepository");
        this.hubContentRepository = orionScreenContentRepository;
        this._state = new r0<>();
    }

    public final void getScreenContent() {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    @NotNull
    public final m0<UiState> getState() {
        return this._state;
    }
}
