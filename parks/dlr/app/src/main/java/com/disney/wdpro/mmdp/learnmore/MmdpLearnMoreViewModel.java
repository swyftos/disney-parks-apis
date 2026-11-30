package com.disney.wdpro.mmdp.learnmore;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.banner.BannerAction;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.navigation.MmdpNavigationEventListener;
import com.disney.wdpro.mmdp.common.navigation.ScreenNavigationHelper;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.mmdp.data.model.common.MmdpAnimationContent;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import com.disney.wdpro.mmdp.data.repositories.content.learnmore.MmdpLearnMoreContentRepository;
import com.disney.wdpro.mmdp.data.repositories.content.learnmore.MmdpLearnMoreScreenContent;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import com.disney.wdpro.mmdp.learnmore.adapter.MmdpLearnMoreViewTypeFactory;
import com.disney.wdpro.mmdp.learnmore.analytics.MmdpLearnMoreAnalyticsHelper;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001 B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/disney/wdpro/mmdp/learnmore/MmdpLearnMoreViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/mmdp/data/repositories/content/learnmore/MmdpLearnMoreContentRepository;", "learnMoreContentRepository", "Lcom/disney/wdpro/mmdp/learnmore/analytics/MmdpLearnMoreAnalyticsHelper;", "learnMoreAnalyticsHelper", "Lcom/disney/wdpro/mmdp/learnmore/adapter/MmdpLearnMoreViewTypeFactory;", "learnMoreViewTypeFactory", "Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;", "navigationHelper", "<init>", "(Lcom/disney/wdpro/mmdp/data/repositories/content/learnmore/MmdpLearnMoreContentRepository;Lcom/disney/wdpro/mmdp/learnmore/analytics/MmdpLearnMoreAnalyticsHelper;Lcom/disney/wdpro/mmdp/learnmore/adapter/MmdpLearnMoreViewTypeFactory;Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;)V", "", "trackAnalyticsScreenLoadState", "()V", "initScreen", "Lcom/disney/wdpro/mmdp/common/navigation/MmdpNavigationEventListener$NavigationEvent;", "event", "onBackPressed", "(Lcom/disney/wdpro/mmdp/common/navigation/MmdpNavigationEventListener$NavigationEvent;)V", "Lcom/disney/wdpro/mmdp/data/repositories/content/learnmore/MmdpLearnMoreContentRepository;", "Lcom/disney/wdpro/mmdp/learnmore/analytics/MmdpLearnMoreAnalyticsHelper;", "Lcom/disney/wdpro/mmdp/learnmore/adapter/MmdpLearnMoreViewTypeFactory;", "Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/mmdp/learnmore/MmdpLearnMoreViewModel$UiState;", "_uiState", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "getUiState", "()Landroidx/lifecycle/m0;", "uiState", "UiState", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpLearnMoreViewModel extends r1 {

    @NotNull
    private final r0<UiState> _uiState;

    @NotNull
    private final MmdpLearnMoreAnalyticsHelper learnMoreAnalyticsHelper;

    @NotNull
    private final MmdpLearnMoreContentRepository learnMoreContentRepository;

    @NotNull
    private final MmdpLearnMoreViewTypeFactory learnMoreViewTypeFactory;

    @NotNull
    private final ScreenNavigationHelper navigationHelper;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/learnmore/MmdpLearnMoreViewModel$UiState;", "", "<init>", "()V", "ScreenInfoRetrieved", "ErrorRetrievingCMS", "Lcom/disney/wdpro/mmdp/learnmore/MmdpLearnMoreViewModel$UiState$ErrorRetrievingCMS;", "Lcom/disney/wdpro/mmdp/learnmore/MmdpLearnMoreViewModel$UiState$ScreenInfoRetrieved;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static abstract class UiState {

        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/mmdp/learnmore/MmdpLearnMoreViewModel$UiState$ErrorRetrievingCMS;", "Lcom/disney/wdpro/mmdp/learnmore/MmdpLearnMoreViewModel$UiState;", "errorType", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "dismissListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", "", "<init>", "(Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;Lkotlin/jvm/functions/Function1;)V", "getErrorType", "()Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "getDismissListener", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ErrorRetrievingCMS extends UiState {

            @NotNull
            private final Function1<BannerAction, Unit> dismissListener;

            @NotNull
            private final MmdpUiErrors errorType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ErrorRetrievingCMS(@NotNull MmdpUiErrors mmdpUiErrors, @NotNull Function1<? super BannerAction, Unit> function1) {
                super(null);
                Intrinsics.checkNotNullParameter(mmdpUiErrors, "errorType");
                Intrinsics.checkNotNullParameter(function1, "dismissListener");
                this.errorType = mmdpUiErrors;
                this.dismissListener = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ErrorRetrievingCMS copy$default(ErrorRetrievingCMS errorRetrievingCMS, MmdpUiErrors mmdpUiErrors, Function1 function1, int i, Object obj) {
                if ((i & 1) != 0) {
                    mmdpUiErrors = errorRetrievingCMS.errorType;
                }
                if ((i & 2) != 0) {
                    function1 = errorRetrievingCMS.dismissListener;
                }
                return errorRetrievingCMS.copy(mmdpUiErrors, function1);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final MmdpUiErrors getErrorType() {
                return this.errorType;
            }

            @NotNull
            public final Function1<BannerAction, Unit> component2() {
                return this.dismissListener;
            }

            @NotNull
            public final ErrorRetrievingCMS copy(@NotNull MmdpUiErrors errorType, @NotNull Function1<? super BannerAction, Unit> dismissListener) {
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
                return new ErrorRetrievingCMS(errorType, dismissListener);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ErrorRetrievingCMS)) {
                    return false;
                }
                ErrorRetrievingCMS errorRetrievingCMS = (ErrorRetrievingCMS) other;
                return Intrinsics.areEqual(this.errorType, errorRetrievingCMS.errorType) && Intrinsics.areEqual(this.dismissListener, errorRetrievingCMS.dismissListener);
            }

            @NotNull
            public final Function1<BannerAction, Unit> getDismissListener() {
                return this.dismissListener;
            }

            @NotNull
            public final MmdpUiErrors getErrorType() {
                return this.errorType;
            }

            public int hashCode() {
                return (this.errorType.hashCode() * 31) + this.dismissListener.hashCode();
            }

            @NotNull
            public String toString() {
                return "ErrorRetrievingCMS(errorType=" + this.errorType + ", dismissListener=" + this.dismissListener + ")";
            }
        }

        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J6\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010\u0010¨\u0006$"}, d2 = {"Lcom/disney/wdpro/mmdp/learnmore/MmdpLearnMoreViewModel$UiState$ScreenInfoRetrieved;", "Lcom/disney/wdpro/mmdp/learnmore/MmdpLearnMoreViewModel$UiState;", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "title", "Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationContent;", "animationContent", "", "Lcom/disney/wdpro/commons/adapter/g;", "viewTypes", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationContent;Ljava/util/List;)V", "component1", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "component2", "()Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationContent;", "component3", "()Ljava/util/List;", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationContent;Ljava/util/List;)Lcom/disney/wdpro/mmdp/learnmore/MmdpLearnMoreViewModel$UiState$ScreenInfoRetrieved;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "getTitle", "Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationContent;", "getAnimationContent", "Ljava/util/List;", "getViewTypes", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ScreenInfoRetrieved extends UiState {

            @Nullable
            private final MmdpAnimationContent animationContent;

            @NotNull
            private final MmdpAccessibilityText title;

            @NotNull
            private final List<g> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScreenInfoRetrieved(@NotNull MmdpAccessibilityText mmdpAccessibilityText, @Nullable MmdpAnimationContent mmdpAnimationContent, @NotNull List<? extends g> list) {
                super(null);
                Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "title");
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                this.title = mmdpAccessibilityText;
                this.animationContent = mmdpAnimationContent;
                this.viewTypes = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ScreenInfoRetrieved copy$default(ScreenInfoRetrieved screenInfoRetrieved, MmdpAccessibilityText mmdpAccessibilityText, MmdpAnimationContent mmdpAnimationContent, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    mmdpAccessibilityText = screenInfoRetrieved.title;
                }
                if ((i & 2) != 0) {
                    mmdpAnimationContent = screenInfoRetrieved.animationContent;
                }
                if ((i & 4) != 0) {
                    list = screenInfoRetrieved.viewTypes;
                }
                return screenInfoRetrieved.copy(mmdpAccessibilityText, mmdpAnimationContent, list);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final MmdpAccessibilityText getTitle() {
                return this.title;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final MmdpAnimationContent getAnimationContent() {
                return this.animationContent;
            }

            @NotNull
            public final List<g> component3() {
                return this.viewTypes;
            }

            @NotNull
            public final ScreenInfoRetrieved copy(@NotNull MmdpAccessibilityText title, @Nullable MmdpAnimationContent animationContent, @NotNull List<? extends g> viewTypes) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                return new ScreenInfoRetrieved(title, animationContent, viewTypes);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ScreenInfoRetrieved)) {
                    return false;
                }
                ScreenInfoRetrieved screenInfoRetrieved = (ScreenInfoRetrieved) other;
                return Intrinsics.areEqual(this.title, screenInfoRetrieved.title) && Intrinsics.areEqual(this.animationContent, screenInfoRetrieved.animationContent) && Intrinsics.areEqual(this.viewTypes, screenInfoRetrieved.viewTypes);
            }

            @Nullable
            public final MmdpAnimationContent getAnimationContent() {
                return this.animationContent;
            }

            @NotNull
            public final MmdpAccessibilityText getTitle() {
                return this.title;
            }

            @NotNull
            public final List<g> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                int iHashCode = this.title.hashCode() * 31;
                MmdpAnimationContent mmdpAnimationContent = this.animationContent;
                return ((iHashCode + (mmdpAnimationContent == null ? 0 : mmdpAnimationContent.hashCode())) * 31) + this.viewTypes.hashCode();
            }

            @NotNull
            public String toString() {
                return "ScreenInfoRetrieved(title=" + this.title + ", animationContent=" + this.animationContent + ", viewTypes=" + this.viewTypes + ")";
            }
        }

        public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UiState() {
        }
    }

    @Inject
    public MmdpLearnMoreViewModel(@NotNull MmdpLearnMoreContentRepository mmdpLearnMoreContentRepository, @NotNull MmdpLearnMoreAnalyticsHelper mmdpLearnMoreAnalyticsHelper, @NotNull MmdpLearnMoreViewTypeFactory mmdpLearnMoreViewTypeFactory, @NotNull ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(mmdpLearnMoreContentRepository, "learnMoreContentRepository");
        Intrinsics.checkNotNullParameter(mmdpLearnMoreAnalyticsHelper, "learnMoreAnalyticsHelper");
        Intrinsics.checkNotNullParameter(mmdpLearnMoreViewTypeFactory, "learnMoreViewTypeFactory");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "navigationHelper");
        this.learnMoreContentRepository = mmdpLearnMoreContentRepository;
        this.learnMoreAnalyticsHelper = mmdpLearnMoreAnalyticsHelper;
        this.learnMoreViewTypeFactory = mmdpLearnMoreViewTypeFactory;
        this.navigationHelper = screenNavigationHelper;
        this._uiState = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initScreen$lambda$0(MmdpLearnMoreViewModel mmdpLearnMoreViewModel, BannerAction bannerAction) {
        Intrinsics.checkNotNullParameter(bannerAction, "it");
        if (bannerAction instanceof BannerAction.Dismiss) {
            mmdpLearnMoreViewModel.navigationHelper.navigateOneStepBack();
        }
        return Unit.INSTANCE;
    }

    private final void trackAnalyticsScreenLoadState() {
        this.learnMoreAnalyticsHelper.trackStateLearnMoreScreenLoad();
    }

    @NotNull
    public final m0<UiState> getUiState() {
        return this._uiState;
    }

    public final void initScreen() {
        Object errorRetrievingCMS;
        r0<UiState> r0Var = this._uiState;
        Result.Success screenContent = this.learnMoreContentRepository.getScreenContent();
        if (screenContent instanceof Result.Success) {
            trackAnalyticsScreenLoadState();
            Result.Success success = screenContent;
            errorRetrievingCMS = new UiState.ScreenInfoRetrieved(((MmdpLearnMoreScreenContent) success.getData()).getTitle(), ((MmdpLearnMoreScreenContent) success.getData()).getAnimationContent(), this.learnMoreViewTypeFactory.getViewTypes((MmdpLearnMoreScreenContent) success.getData()));
        } else {
            if (!(screenContent instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            errorRetrievingCMS = new UiState.ErrorRetrievingCMS(new MmdpUiErrors.General(false, 1, null), new Function1() { // from class: com.disney.wdpro.mmdp.learnmore.b
                public final Object invoke(Object obj) {
                    return MmdpLearnMoreViewModel.initScreen$lambda$0(this.a, (BannerAction) obj);
                }
            });
        }
        r0Var.setValue(errorRetrievingCMS);
    }

    public final void onBackPressed(@NotNull MmdpNavigationEventListener.NavigationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.learnMoreAnalyticsHelper.trackBackAction(event);
    }
}
