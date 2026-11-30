package com.disney.wdpro.ma.orion.ui.intro;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.intro.OrionIntroScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.intro.adapters.OrionIntroLandingImageDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.intro.adapters.OrionIntroLegalDisclaimerDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.intro.adapters.OrionLandingBulletPointDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.intro.analytics.OrionIntroAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.intro.config.OrionSelectionIntroNavData;
import com.disney.wdpro.ma.orion.ui.intro.navigation.OrionSelectionIntroNavOutputs;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.facility.FacilityExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalTime;
import java.util.ArrayList;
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
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001,BG\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001dR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001fR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010 R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010!R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\"R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010#R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00130$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010'R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00130(8F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/intro/OrionSelectionIntroViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent;", "contentRepository", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "navigationHelper", "Lcom/disney/wdpro/ma/orion/ui/intro/analytics/OrionIntroAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "orionGenieOnboarding", "Lyn/l;", "facilityRepository", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/ui/intro/navigation/OrionSelectionIntroNavOutputs;", "orionSelectionIntroNavOutputs", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;Lcom/disney/wdpro/ma/orion/ui/intro/analytics/OrionIntroAnalyticsHelper;Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;Lyn/l;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/ui/intro/navigation/OrionSelectionIntroNavOutputs;)V", "Lcom/disney/wdpro/ma/orion/ui/intro/OrionSelectionIntroViewModel$UiState;", "getDisplayItems", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/ui/intro/config/OrionSelectionIntroNavData;", "introNavData", "", "initFlow", "(Lcom/disney/wdpro/ma/orion/ui/intro/config/OrionSelectionIntroNavData;)V", "onContinuePressed", "()V", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "Lcom/disney/wdpro/ma/orion/ui/intro/analytics/OrionIntroAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "Lyn/l;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/ui/intro/navigation/OrionSelectionIntroNavOutputs;", "Landroidx/lifecycle/r0;", "_state", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/orion/ui/intro/config/OrionSelectionIntroNavData;", "Landroidx/lifecycle/m0;", "getState", "()Landroidx/lifecycle/m0;", "state", "UiState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionSelectionIntroViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<UiState> _state;

    @NotNull
    private final OrionIntroAnalyticsHelper analyticsHelper;

    @NotNull
    private final OrionScreenContentRepository<OrionIntroScreenContent> contentRepository;

    @NotNull
    private final l facilityRepository;
    private OrionSelectionIntroNavData introNavData;

    @NotNull
    private final ScreenNavigationHelper navigationHelper;

    @NotNull
    private final OrionGenieOnboarding orionGenieOnboarding;

    @NotNull
    private final OrionSelectionIntroNavOutputs orionSelectionIntroNavOutputs;

    @NotNull
    private final x time;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/intro/OrionSelectionIntroViewModel$UiState;", "", "<init>", "()V", "ScreenContentRetrieved", "Failure", "Lcom/disney/wdpro/ma/orion/ui/intro/OrionSelectionIntroViewModel$UiState$Failure;", "Lcom/disney/wdpro/ma/orion/ui/intro/OrionSelectionIntroViewModel$UiState$ScreenContentRetrieved;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UiState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/intro/OrionSelectionIntroViewModel$UiState$Failure;", "Lcom/disney/wdpro/ma/orion/ui/intro/OrionSelectionIntroViewModel$UiState;", "msg", "", "<init>", "(Ljava/lang/String;)V", "getMsg", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Failure extends UiState {
            public static final int $stable = 0;

            @NotNull
            private final String msg;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failure(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "msg");
                this.msg = str;
            }

            public static /* synthetic */ Failure copy$default(Failure failure, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = failure.msg;
                }
                return failure.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMsg() {
                return this.msg;
            }

            @NotNull
            public final Failure copy(@NotNull String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                return new Failure(msg);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failure) && Intrinsics.areEqual(this.msg, ((Failure) other).msg);
            }

            @NotNull
            public final String getMsg() {
                return this.msg;
            }

            public int hashCode() {
                return this.msg.hashCode();
            }

            @NotNull
            public String toString() {
                return "Failure(msg=" + this.msg + ")";
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/intro/OrionSelectionIntroViewModel$UiState$ScreenContentRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/intro/OrionSelectionIntroViewModel$UiState;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "disclaimer", "ctaButton", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getItems", "()Ljava/util/List;", "getDisclaimer", "getCtaButton", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ScreenContentRetrieved extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility ctaButton;

            @NotNull
            private final TextWithAccessibility disclaimer;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            @NotNull
            private final TextWithAccessibility screenTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScreenContentRetrieved(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                Intrinsics.checkNotNullParameter(list, ServicesConstants.PRODUCTS);
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "disclaimer");
                Intrinsics.checkNotNullParameter(textWithAccessibility3, "ctaButton");
                this.screenTitle = textWithAccessibility;
                this.items = list;
                this.disclaimer = textWithAccessibility2;
                this.ctaButton = textWithAccessibility3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ScreenContentRetrieved copy$default(ScreenContentRetrieved screenContentRetrieved, TextWithAccessibility textWithAccessibility, List list, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = screenContentRetrieved.screenTitle;
                }
                if ((i & 2) != 0) {
                    list = screenContentRetrieved.items;
                }
                if ((i & 4) != 0) {
                    textWithAccessibility2 = screenContentRetrieved.disclaimer;
                }
                if ((i & 8) != 0) {
                    textWithAccessibility3 = screenContentRetrieved.ctaButton;
                }
                return screenContentRetrieved.copy(textWithAccessibility, list, textWithAccessibility2, textWithAccessibility3);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component2() {
                return this.items;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final TextWithAccessibility getDisclaimer() {
                return this.disclaimer;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final TextWithAccessibility getCtaButton() {
                return this.ctaButton;
            }

            @NotNull
            public final ScreenContentRetrieved copy(@NotNull TextWithAccessibility screenTitle, @NotNull List<? extends MADiffUtilAdapterItem> items, @NotNull TextWithAccessibility disclaimer, @NotNull TextWithAccessibility ctaButton) {
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                Intrinsics.checkNotNullParameter(items, ServicesConstants.PRODUCTS);
                Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
                Intrinsics.checkNotNullParameter(ctaButton, "ctaButton");
                return new ScreenContentRetrieved(screenTitle, items, disclaimer, ctaButton);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ScreenContentRetrieved)) {
                    return false;
                }
                ScreenContentRetrieved screenContentRetrieved = (ScreenContentRetrieved) other;
                return Intrinsics.areEqual(this.screenTitle, screenContentRetrieved.screenTitle) && Intrinsics.areEqual(this.items, screenContentRetrieved.items) && Intrinsics.areEqual(this.disclaimer, screenContentRetrieved.disclaimer) && Intrinsics.areEqual(this.ctaButton, screenContentRetrieved.ctaButton);
            }

            @NotNull
            public final TextWithAccessibility getCtaButton() {
                return this.ctaButton;
            }

            @NotNull
            public final TextWithAccessibility getDisclaimer() {
                return this.disclaimer;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getItems() {
                return this.items;
            }

            @NotNull
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            public int hashCode() {
                return (((((this.screenTitle.hashCode() * 31) + this.items.hashCode()) * 31) + this.disclaimer.hashCode()) * 31) + this.ctaButton.hashCode();
            }

            @NotNull
            public String toString() {
                return "ScreenContentRetrieved(screenTitle=" + this.screenTitle + ", items=" + this.items + ", disclaimer=" + this.disclaimer + ", ctaButton=" + this.ctaButton + ")";
            }
        }

        public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UiState() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.intro.OrionSelectionIntroViewModel$getDisplayItems$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/orion/ui/intro/OrionSelectionIntroViewModel$UiState;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/orion/ui/intro/OrionSelectionIntroViewModel$UiState;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.intro.OrionSelectionIntroViewModel$getDisplayItems$2", f = "OrionSelectionIntroViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionSelectionIntroViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionSelectionIntroViewModel.kt\ncom/disney/wdpro/ma/orion/ui/intro/OrionSelectionIntroViewModel$getDisplayItems$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,129:1\n1563#2:130\n1634#2,3:131\n*S KotlinDebug\n*F\n+ 1 OrionSelectionIntroViewModel.kt\ncom/disney/wdpro/ma/orion/ui/intro/OrionSelectionIntroViewModel$getDisplayItems$2\n*L\n85#1:130\n85#1:131,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super UiState>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(OrionSelectionIntroViewModel orionSelectionIntroViewModel, String str) {
            orionSelectionIntroViewModel.navigationHelper.openUrlLink(str);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionSelectionIntroViewModel.this.new AnonymousClass2(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Result.Success screenContent = OrionSelectionIntroViewModel.this.contentRepository.getScreenContent();
            if (!(screenContent instanceof Result.Success)) {
                if (screenContent instanceof Result.Failure) {
                    return new UiState.Failure("Error while fetching screen content");
                }
                throw new NoWhenBranchMatchedException();
            }
            ArrayList arrayList = new ArrayList();
            OrionIntroScreenContent orionIntroScreenContent = (OrionIntroScreenContent) screenContent.getData();
            List<OrionTextWithIcon> bulletList = orionIntroScreenContent.getBulletList();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(bulletList, 10));
            for (OrionTextWithIcon orionTextWithIcon : bulletList) {
                arrayList2.add(new OrionLandingBulletPointDelegateAdapter.Model(orionTextWithIcon.getAssetType(), orionTextWithIcon.getText()));
            }
            arrayList.add(new OrionIntroLandingImageDelegateAdapter.Model(orionIntroScreenContent.getHeroAsset().getAsset()));
            arrayList.addAll(arrayList2);
            TextWithAccessibility disclaimer = orionIntroScreenContent.getDisclaimer();
            TextWithAccessibility text = orionIntroScreenContent.getHelpLink().getText();
            String uri = orionIntroScreenContent.getHelpLink().getUri();
            final OrionSelectionIntroViewModel orionSelectionIntroViewModel = OrionSelectionIntroViewModel.this;
            arrayList.add(new OrionIntroLegalDisclaimerDelegateAdapter.Model(disclaimer, text, uri, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.intro.d
                public final Object invoke(Object obj2) {
                    return OrionSelectionIntroViewModel.AnonymousClass2.invokeSuspend$lambda$1(orionSelectionIntroViewModel, (String) obj2);
                }
            }));
            return new UiState.ScreenContentRetrieved(orionIntroScreenContent.getScreenTitle(), arrayList, orionIntroScreenContent.getDisclaimer(), orionIntroScreenContent.getCtaContinue());
        }

        public final Object invoke(p0 p0Var, Continuation<? super UiState> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.intro.OrionSelectionIntroViewModel$initFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.intro.OrionSelectionIntroViewModel$initFlow$1", f = "OrionSelectionIntroViewModel.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionSelectionIntroViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            r0 r0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r0 r0Var2 = OrionSelectionIntroViewModel.this._state;
                OrionSelectionIntroViewModel orionSelectionIntroViewModel = OrionSelectionIntroViewModel.this;
                this.L$0 = r0Var2;
                this.label = 1;
                Object displayItems = orionSelectionIntroViewModel.getDisplayItems(this);
                if (displayItems == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = displayItems;
                r0Var = r0Var2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0Var = (r0) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            r0Var.setValue(obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionSelectionIntroViewModel(@NotNull OrionScreenContentRepository<OrionIntroScreenContent> orionScreenContentRepository, @NotNull ScreenNavigationHelper screenNavigationHelper, @NotNull OrionIntroAnalyticsHelper orionIntroAnalyticsHelper, @NotNull OrionGenieOnboarding orionGenieOnboarding, @NotNull l lVar, @NotNull x xVar, @NotNull OrionSelectionIntroNavOutputs orionSelectionIntroNavOutputs) {
        Intrinsics.checkNotNullParameter(orionScreenContentRepository, "contentRepository");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "navigationHelper");
        Intrinsics.checkNotNullParameter(orionIntroAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(orionGenieOnboarding, "orionGenieOnboarding");
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(orionSelectionIntroNavOutputs, "orionSelectionIntroNavOutputs");
        this.contentRepository = orionScreenContentRepository;
        this.navigationHelper = screenNavigationHelper;
        this.analyticsHelper = orionIntroAnalyticsHelper;
        this.orionGenieOnboarding = orionGenieOnboarding;
        this.facilityRepository = lVar;
        this.time = xVar;
        this.orionSelectionIntroNavOutputs = orionSelectionIntroNavOutputs;
        this._state = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getDisplayItems(Continuation<? super UiState> continuation) {
        return i.g(g1.b(), new AnonymousClass2(null), continuation);
    }

    @NotNull
    public final m0<UiState> getState() {
        return this._state;
    }

    public final void initFlow(@NotNull OrionSelectionIntroNavData introNavData) {
        Intrinsics.checkNotNullParameter(introNavData, "introNavData");
        this.introNavData = introNavData;
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
        Facility facilityFindWithId = this.facilityRepository.findWithId(introNavData.getFacilityInfo().getDbId());
        if (facilityFindWithId != null) {
            OrionIntroAnalyticsHelper orionIntroAnalyticsHelper = this.analyticsHelper;
            String name = facilityFindWithId.getName();
            if (name == null) {
                name = "";
            }
            String ancestorThemePark = facilityFindWithId.getAncestorThemePark();
            if (ancestorThemePark == null) {
                ancestorThemePark = "";
            }
            OrionGenieOnboarding orionGenieOnboarding = this.orionGenieOnboarding;
            String oneSourceParkId = FacilityExtensionsKt.getOneSourceParkId(facilityFindWithId);
            orionIntroAnalyticsHelper.trackStateIntroScreenLoad(name, ancestorThemePark, orionGenieOnboarding.isParkOnboarded(oneSourceParkId != null ? oneSourceParkId : ""), introNavData.getProductId(), TimeExtensionsKt.toLocalDate(this.time), introNavData.getFacilityInfo());
        }
    }

    public final void onContinuePressed() {
        this.analyticsHelper.trackStateContinuePressed();
        OrionSelectionIntroNavOutputs orionSelectionIntroNavOutputs = this.orionSelectionIntroNavOutputs;
        OrionSelectionIntroNavData orionSelectionIntroNavData = this.introNavData;
        OrionSelectionIntroNavData orionSelectionIntroNavData2 = null;
        if (orionSelectionIntroNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("introNavData");
            orionSelectionIntroNavData = null;
        }
        OrionFacilityInfo facilityInfo = orionSelectionIntroNavData.getFacilityInfo();
        OrionSelectionIntroNavData orionSelectionIntroNavData3 = this.introNavData;
        if (orionSelectionIntroNavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("introNavData");
            orionSelectionIntroNavData3 = null;
        }
        String attractionName = orionSelectionIntroNavData3.getAttractionName();
        OrionSelectionIntroNavData orionSelectionIntroNavData4 = this.introNavData;
        if (orionSelectionIntroNavData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("introNavData");
            orionSelectionIntroNavData4 = null;
        }
        LocalTime initialTimeToSelect = orionSelectionIntroNavData4.getInitialTimeToSelect();
        OrionSelectionIntroNavData orionSelectionIntroNavData5 = this.introNavData;
        if (orionSelectionIntroNavData5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("introNavData");
            orionSelectionIntroNavData5 = null;
        }
        String parkName = orionSelectionIntroNavData5.getParkName();
        OrionSelectionIntroNavData orionSelectionIntroNavData6 = this.introNavData;
        if (orionSelectionIntroNavData6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("introNavData");
            orionSelectionIntroNavData6 = null;
        }
        String parkId = orionSelectionIntroNavData6.getParkId();
        OrionSelectionIntroNavData orionSelectionIntroNavData7 = this.introNavData;
        if (orionSelectionIntroNavData7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("introNavData");
            orionSelectionIntroNavData7 = null;
        }
        OrionProductType productType = orionSelectionIntroNavData7.getProductType();
        OrionSelectionIntroNavData orionSelectionIntroNavData8 = this.introNavData;
        if (orionSelectionIntroNavData8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("introNavData");
            orionSelectionIntroNavData8 = null;
        }
        List<String> onboardedIds = orionSelectionIntroNavData8.getOnboardedIds();
        OrionSelectionIntroNavData orionSelectionIntroNavData9 = this.introNavData;
        if (orionSelectionIntroNavData9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("introNavData");
            orionSelectionIntroNavData9 = null;
        }
        String productId = orionSelectionIntroNavData9.getProductId();
        OrionSelectionIntroNavData orionSelectionIntroNavData10 = this.introNavData;
        if (orionSelectionIntroNavData10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("introNavData");
            orionSelectionIntroNavData10 = null;
        }
        LocalTime availTime = orionSelectionIntroNavData10.getAvailTime();
        OrionSelectionIntroNavData orionSelectionIntroNavData11 = this.introNavData;
        if (orionSelectionIntroNavData11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("introNavData");
            orionSelectionIntroNavData11 = null;
        }
        String completionDeepLink = orionSelectionIntroNavData11.getCompletionDeepLink();
        OrionSelectionIntroNavData orionSelectionIntroNavData12 = this.introNavData;
        if (orionSelectionIntroNavData12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("introNavData");
        } else {
            orionSelectionIntroNavData2 = orionSelectionIntroNavData12;
        }
        orionSelectionIntroNavOutputs.introScreenSeen(facilityInfo, attractionName, initialTimeToSelect, parkName, parkId, productType, onboardedIds, productId, availTime, completionDeepLink, orionSelectionIntroNavData2.getBookingWindow());
    }
}
