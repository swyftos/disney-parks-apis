package com.disney.wdpro.mmdp.changetheme.custom;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.changetheme.custom.analytics.MmdpChangeThemeAnalyticsHelper;
import com.disney.wdpro.mmdp.changetheme.custom.selection.DesignChoiceChangeHandler;
import com.disney.wdpro.mmdp.changetheme.factory.MmdpChangeDesignCategoryModelsFactory;
import com.disney.wdpro.mmdp.changetheme.model.ChangeDesignScreenModel;
import com.disney.wdpro.mmdp.changetheme.model.ThemeCardModel;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import com.disney.wdpro.mmdp.data.model.guests.MmdpGuest;
import com.disney.wdpro.mmdp.data.model.themes.MmdpPassTheme;
import com.disney.wdpro.mmdp.data.model.themes.MmdpPassThemeCategory;
import com.disney.wdpro.mmdp.data.repositories.content.selectdesign.MmdpSelectYourDesignContentRespository;
import com.disney.wdpro.mmdp.data.repositories.content.selectdesign.MmdpSelectYourDesignScreenContent;
import com.disney.wdpro.mmdp.data.repositories.themes.MmdpThemesCache;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001;B1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ&\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010$\u001a\u00020#2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0019¢\u0006\u0004\b&\u0010\u001dJ\u0017\u0010(\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u0017H\u0016¢\u0006\u0004\b(\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010)R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010*R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010+R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010,R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00140.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00101\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00103\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u0010\"\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u00102R\u0018\u00105\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0014078F¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006<"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/mmdp/changetheme/custom/selection/DesignChoiceChangeHandler$NewSelectionObserver;", "Lcom/disney/wdpro/mmdp/data/repositories/content/selectdesign/MmdpSelectYourDesignContentRespository;", "changeDesignContentRepository", "Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemesCache;", "themesCache", "Lcom/disney/wdpro/mmdp/changetheme/factory/MmdpChangeDesignCategoryModelsFactory;", "designCategoryModelsFactory", "Lcom/disney/wdpro/mmdp/changetheme/custom/analytics/MmdpChangeThemeAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/mmdp/data/repositories/content/selectdesign/MmdpSelectYourDesignContentRespository;Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemesCache;Lcom/disney/wdpro/mmdp/changetheme/factory/MmdpChangeDesignCategoryModelsFactory;Lcom/disney/wdpro/mmdp/changetheme/custom/analytics/MmdpChangeThemeAnalyticsHelper;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/mmdp/data/repositories/content/selectdesign/MmdpSelectYourDesignScreenContent;", "dScribeScreenContent", "", "Lcom/disney/wdpro/mmdp/data/model/themes/MmdpPassThemeCategory;", "themeCategoryList", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeViewModel$ChangeDesignDataState;", "transformToDesignScreenModel", "(Lcom/disney/wdpro/mmdp/data/repositories/content/selectdesign/MmdpSelectYourDesignScreenContent;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/mmdp/changetheme/model/ThemeCardModel;", "themeCardModel", "", "selectionUpdateTask", "(Lcom/disney/wdpro/mmdp/changetheme/model/ThemeCardModel;)V", "trackAnalytics", "()V", "", "startingDesignId", "Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;", "guest", "passId", "Lkotlinx/coroutines/f2;", "initViewModel", "(Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;Ljava/lang/String;)Lkotlinx/coroutines/f2;", "submitClicked", "theme", "onNewSelection", "Lcom/disney/wdpro/mmdp/data/repositories/content/selectdesign/MmdpSelectYourDesignContentRespository;", "Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemesCache;", "Lcom/disney/wdpro/mmdp/changetheme/factory/MmdpChangeDesignCategoryModelsFactory;", "Lcom/disney/wdpro/mmdp/changetheme/custom/analytics/MmdpChangeThemeAnalyticsHelper;", "Lcom/disney/wdpro/analytics/o;", "Landroidx/lifecycle/r0;", "_changeDesignStateLiveData", "Landroidx/lifecycle/r0;", "initialThemeId", "Ljava/lang/String;", "initialGuest", "Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;", "selectedTheme", "Lcom/disney/wdpro/mmdp/changetheme/model/ThemeCardModel;", "Landroidx/lifecycle/m0;", "getChangeDesignStateLiveData", "()Landroidx/lifecycle/m0;", "changeDesignStateLiveData", "ChangeDesignDataState", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpChangeThemeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpChangeThemeViewModel.kt\ncom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,117:1\n1#2:118\n*E\n"})
public final class MmdpChangeThemeViewModel extends r1 implements DesignChoiceChangeHandler.NewSelectionObserver {

    @NotNull
    private final r0<ChangeDesignDataState> _changeDesignStateLiveData;

    @NotNull
    private final MmdpChangeThemeAnalyticsHelper analyticsHelper;

    @NotNull
    private final MmdpSelectYourDesignContentRespository changeDesignContentRepository;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MmdpChangeDesignCategoryModelsFactory designCategoryModelsFactory;
    private MmdpGuest initialGuest;

    @Nullable
    private String initialThemeId;

    @Nullable
    private String passId;

    @Nullable
    private ThemeCardModel selectedTheme;

    @NotNull
    private final MmdpThemesCache themesCache;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeViewModel$ChangeDesignDataState;", "", "<init>", "()V", "DataRetrieved", "SubmittedAndDesignChanged", "SubmittedAndNoDesignChanged", "ErrorRetrieving", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeViewModel$ChangeDesignDataState$DataRetrieved;", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeViewModel$ChangeDesignDataState$ErrorRetrieving;", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeViewModel$ChangeDesignDataState$SubmittedAndDesignChanged;", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeViewModel$ChangeDesignDataState$SubmittedAndNoDesignChanged;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static abstract class ChangeDesignDataState {

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeViewModel$ChangeDesignDataState$DataRetrieved;", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeViewModel$ChangeDesignDataState;", "designScreenModel", "Lcom/disney/wdpro/mmdp/changetheme/model/ChangeDesignScreenModel;", "<init>", "(Lcom/disney/wdpro/mmdp/changetheme/model/ChangeDesignScreenModel;)V", "getDesignScreenModel", "()Lcom/disney/wdpro/mmdp/changetheme/model/ChangeDesignScreenModel;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class DataRetrieved extends ChangeDesignDataState {

            @NotNull
            private final ChangeDesignScreenModel designScreenModel;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DataRetrieved(@NotNull ChangeDesignScreenModel changeDesignScreenModel) {
                super(null);
                Intrinsics.checkNotNullParameter(changeDesignScreenModel, "designScreenModel");
                this.designScreenModel = changeDesignScreenModel;
            }

            @NotNull
            public final ChangeDesignScreenModel getDesignScreenModel() {
                return this.designScreenModel;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeViewModel$ChangeDesignDataState$ErrorRetrieving;", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeViewModel$ChangeDesignDataState;", "errorType", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "<init>", "(Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;)V", "getErrorType", "()Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class ErrorRetrieving extends ChangeDesignDataState {

            @NotNull
            private final MmdpUiErrors errorType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ErrorRetrieving(@NotNull MmdpUiErrors mmdpUiErrors) {
                super(null);
                Intrinsics.checkNotNullParameter(mmdpUiErrors, "errorType");
                this.errorType = mmdpUiErrors;
            }

            @NotNull
            public final MmdpUiErrors getErrorType() {
                return this.errorType;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeViewModel$ChangeDesignDataState$SubmittedAndDesignChanged;", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeViewModel$ChangeDesignDataState;", "submittedDesignId", "", "<init>", "(Ljava/lang/String;)V", "getSubmittedDesignId", "()Ljava/lang/String;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class SubmittedAndDesignChanged extends ChangeDesignDataState {

            @NotNull
            private final String submittedDesignId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SubmittedAndDesignChanged(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "submittedDesignId");
                this.submittedDesignId = str;
            }

            @NotNull
            public final String getSubmittedDesignId() {
                return this.submittedDesignId;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeViewModel$ChangeDesignDataState$SubmittedAndNoDesignChanged;", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeViewModel$ChangeDesignDataState;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class SubmittedAndNoDesignChanged extends ChangeDesignDataState {

            @NotNull
            public static final SubmittedAndNoDesignChanged INSTANCE = new SubmittedAndNoDesignChanged();

            private SubmittedAndNoDesignChanged() {
                super(null);
            }
        }

        public /* synthetic */ ChangeDesignDataState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ChangeDesignDataState() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.changetheme.custom.MmdpChangeThemeViewModel$initViewModel$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.mmdp.changetheme.custom.MmdpChangeThemeViewModel$initViewModel$1", f = "MmdpChangeThemeViewModel.kt", i = {0, 0}, l = {60}, m = "invokeSuspend", n = {"result", "themeCategoryList"}, s = {"L$0", "L$1"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MmdpGuest $guest;
        final /* synthetic */ String $passId;
        final /* synthetic */ String $startingDesignId;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MmdpGuest mmdpGuest, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$guest = mmdpGuest;
            this.$startingDesignId = str;
            this.$passId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MmdpChangeThemeViewModel.this.new AnonymousClass1(this.$guest, this.$startingDesignId, this.$passId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            r0 r0Var;
            ChangeDesignDataState errorRetrieving;
            r0 r0Var2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MmdpChangeThemeViewModel.this.analyticsHelper.trackState();
                r0Var = MmdpChangeThemeViewModel.this._changeDesignStateLiveData;
                Result.Success screenContent = MmdpChangeThemeViewModel.this.changeDesignContentRepository.getScreenContent();
                if (screenContent instanceof Result.Success) {
                    MmdpChangeThemeViewModel.this.initialGuest = this.$guest;
                    MmdpChangeThemeViewModel.this.initialThemeId = this.$startingDesignId;
                    MmdpChangeThemeViewModel.this.passId = this.$passId;
                    List<MmdpPassThemeCategory> categoriesByAffiliations = MmdpChangeThemeViewModel.this.themesCache.getCategoriesByAffiliations(CollectionsKt.toSet(this.$guest.getAffiliations()));
                    List<MmdpPassThemeCategory> list = categoriesByAffiliations;
                    if (list == null || list.isEmpty()) {
                        MmdpChangeThemeViewModel.this.crashHelper.recordHandledException(new Exception("Theme Category list is empty for affiliations " + this.$guest.getAffiliations()));
                        errorRetrieving = new ChangeDesignDataState.ErrorRetrieving(new MmdpUiErrors.General(false, 1, null));
                    } else {
                        MmdpChangeThemeViewModel mmdpChangeThemeViewModel = MmdpChangeThemeViewModel.this;
                        MmdpSelectYourDesignScreenContent mmdpSelectYourDesignScreenContent = (MmdpSelectYourDesignScreenContent) screenContent.getData();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(screenContent);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(categoriesByAffiliations);
                        this.L$2 = r0Var;
                        this.label = 1;
                        Object objTransformToDesignScreenModel = mmdpChangeThemeViewModel.transformToDesignScreenModel(mmdpSelectYourDesignScreenContent, categoriesByAffiliations, this);
                        if (objTransformToDesignScreenModel == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r0Var2 = r0Var;
                        obj = objTransformToDesignScreenModel;
                    }
                } else {
                    if (!(screenContent instanceof Result.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    MmdpChangeThemeViewModel.this.crashHelper.recordHandledException(new Exception("Error while fetching Change Design repository screen content"));
                    errorRetrieving = new ChangeDesignDataState.ErrorRetrieving(new MmdpUiErrors.General(false, 1, null));
                }
                r0Var.setValue(errorRetrieving);
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r0Var2 = (r0) this.L$2;
            ResultKt.throwOnFailure(obj);
            errorRetrieving = (ChangeDesignDataState) obj;
            r0Var = r0Var2;
            r0Var.setValue(errorRetrieving);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.changetheme.custom.MmdpChangeThemeViewModel$transformToDesignScreenModel$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.mmdp.changetheme.custom.MmdpChangeThemeViewModel", f = "MmdpChangeThemeViewModel.kt", i = {0, 0}, l = {78}, m = "transformToDesignScreenModel", n = {"dScribeScreenContent", "themeCategoryList"}, s = {"L$0", "L$1"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class C00001 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00001(Continuation<? super C00001> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MmdpChangeThemeViewModel.this.transformToDesignScreenModel(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.changetheme.custom.MmdpChangeThemeViewModel$transformToDesignScreenModel$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<ThemeCardModel, Unit> {
        AnonymousClass2(Object obj) {
            super(1, obj, MmdpChangeThemeViewModel.class, "selectionUpdateTask", "selectionUpdateTask(Lcom/disney/wdpro/mmdp/changetheme/model/ThemeCardModel;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ThemeCardModel) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(ThemeCardModel themeCardModel) {
            Intrinsics.checkNotNullParameter(themeCardModel, "p0");
            ((MmdpChangeThemeViewModel) ((CallableReference) this).receiver).selectionUpdateTask(themeCardModel);
        }
    }

    @Inject
    public MmdpChangeThemeViewModel(@NotNull MmdpSelectYourDesignContentRespository mmdpSelectYourDesignContentRespository, @NotNull MmdpThemesCache mmdpThemesCache, @NotNull MmdpChangeDesignCategoryModelsFactory mmdpChangeDesignCategoryModelsFactory, @NotNull MmdpChangeThemeAnalyticsHelper mmdpChangeThemeAnalyticsHelper, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(mmdpSelectYourDesignContentRespository, "changeDesignContentRepository");
        Intrinsics.checkNotNullParameter(mmdpThemesCache, "themesCache");
        Intrinsics.checkNotNullParameter(mmdpChangeDesignCategoryModelsFactory, "designCategoryModelsFactory");
        Intrinsics.checkNotNullParameter(mmdpChangeThemeAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.changeDesignContentRepository = mmdpSelectYourDesignContentRespository;
        this.themesCache = mmdpThemesCache;
        this.designCategoryModelsFactory = mmdpChangeDesignCategoryModelsFactory;
        this.analyticsHelper = mmdpChangeThemeAnalyticsHelper;
        this.crashHelper = oVar;
        this._changeDesignStateLiveData = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void selectionUpdateTask(ThemeCardModel themeCardModel) {
        this.selectedTheme = themeCardModel;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    private final void trackAnalytics() {
        String assetId;
        String themeId;
        String str = this.initialThemeId;
        String str2 = "";
        if (str == null) {
            assetId = "";
        } else {
            if (str.length() <= 0) {
                str = null;
            }
            if (str == null) {
                assetId = "";
            } else {
                MmdpPassTheme themeById = this.themesCache.getThemeById(str);
                assetId = themeById != null ? themeById.getAssetId() : null;
                if (assetId == null) {
                    assetId = "";
                }
            }
        }
        ThemeCardModel themeCardModel = this.selectedTheme;
        if ((themeCardModel == null || (themeId = themeCardModel.getThemeId()) == null) && (themeId = this.initialThemeId) == null) {
            themeId = "";
        }
        if (themeId.length() <= 0) {
            themeId = null;
        }
        if (themeId != null) {
            MmdpPassTheme themeById2 = this.themesCache.getThemeById(themeId);
            String assetId2 = themeById2 != null ? themeById2.getAssetId() : null;
            if (assetId2 != null) {
                str2 = assetId2;
            }
        }
        this.analyticsHelper.trackThemeSelected(str2, assetId, this.passId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object transformToDesignScreenModel(MmdpSelectYourDesignScreenContent mmdpSelectYourDesignScreenContent, List<MmdpPassThemeCategory> list, Continuation<? super ChangeDesignDataState> continuation) {
        C00001 c00001;
        MmdpAccessibilityText mmdpAccessibilityText;
        MmdpAccessibilityText mmdpAccessibilityText2;
        if (continuation instanceof C00001) {
            c00001 = (C00001) continuation;
            int i = c00001.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00001.label = i - Integer.MIN_VALUE;
            } else {
                c00001 = new C00001(continuation);
            }
        } else {
            c00001 = new C00001(continuation);
        }
        Object obj = c00001.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00001.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            MmdpAccessibilityText title = mmdpSelectYourDesignScreenContent.getTitle();
            MmdpAccessibilityText ctaButton = mmdpSelectYourDesignScreenContent.getCtaButton();
            MmdpChangeDesignCategoryModelsFactory mmdpChangeDesignCategoryModelsFactory = this.designCategoryModelsFactory;
            String str = this.initialThemeId;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
            c00001.L$0 = SpillingKt.nullOutSpilledVariable(mmdpSelectYourDesignScreenContent);
            c00001.L$1 = SpillingKt.nullOutSpilledVariable(list);
            c00001.L$2 = title;
            c00001.L$3 = ctaButton;
            c00001.label = 1;
            Object objTransformPassDesignCategories$mmdp_lib_release = mmdpChangeDesignCategoryModelsFactory.transformPassDesignCategories$mmdp_lib_release(list, str, anonymousClass2, c00001);
            if (objTransformPassDesignCategories$mmdp_lib_release == coroutine_suspended) {
                return coroutine_suspended;
            }
            mmdpAccessibilityText = title;
            obj = objTransformPassDesignCategories$mmdp_lib_release;
            mmdpAccessibilityText2 = ctaButton;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mmdpAccessibilityText2 = (MmdpAccessibilityText) c00001.L$3;
            mmdpAccessibilityText = (MmdpAccessibilityText) c00001.L$2;
            ResultKt.throwOnFailure(obj);
        }
        return new ChangeDesignDataState.DataRetrieved(new ChangeDesignScreenModel(mmdpAccessibilityText, (List) obj, mmdpAccessibilityText2));
    }

    @NotNull
    public final m0<ChangeDesignDataState> getChangeDesignStateLiveData() {
        return this._changeDesignStateLiveData;
    }

    @NotNull
    public final f2 initViewModel(@Nullable String startingDesignId, @NotNull MmdpGuest guest, @Nullable String passId) {
        Intrinsics.checkNotNullParameter(guest, "guest");
        return i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(guest, startingDesignId, passId, null), 3, (Object) null);
    }

    @Override // com.disney.wdpro.mmdp.changetheme.custom.selection.DesignChoiceChangeHandler.NewSelectionObserver
    public void onNewSelection(@NotNull ThemeCardModel theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.selectedTheme = theme;
    }

    public final void submitClicked() {
        trackAnalytics();
        r0<ChangeDesignDataState> r0Var = this._changeDesignStateLiveData;
        ThemeCardModel themeCardModel = this.selectedTheme;
        r0Var.setValue(themeCardModel != null ? new ChangeDesignDataState.SubmittedAndDesignChanged(themeCardModel.getThemeId()) : ChangeDesignDataState.SubmittedAndNoDesignChanged.INSTANCE);
    }
}
