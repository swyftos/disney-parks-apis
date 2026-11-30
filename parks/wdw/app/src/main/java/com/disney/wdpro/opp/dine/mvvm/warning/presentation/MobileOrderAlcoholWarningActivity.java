package com.disney.wdpro.opp.dine.mvvm.warning.presentation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.util.t;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.di.OppDineComponentProvider;
import com.disney.wdpro.opp.dine.mvvm.warning.di.MobileOrderAlcoholWarningActivitySubcomponent;
import com.disney.wdpro.opp.dine.mvvm.warning.presentation.components.AlcoholWarningScreenKt;
import com.disney.wdpro.opp.dine.mvvm.warning.presentation.components.AlcoholWarningScreenModel;
import com.disney.wdpro.opp.dine.util.IntentExtKt;
import com.disney.wdpro.support.anim.f;
import d.n;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.j4;
import n1.m;
import n1.v4;
import n1.w;
import n1.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0019\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001d²\u0006\f\u0010\u001c\u001a\u00020\u001b8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/warning/presentation/MobileOrderAlcoholWarningActivity;", "Lcom/disney/wdpro/commons/d;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onCreate", "(Landroid/os/Bundle;)V", "finish", "Lcom/disney/wdpro/opp/dine/mvvm/warning/di/MobileOrderAlcoholWarningActivitySubcomponent;", "activitySubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/warning/di/MobileOrderAlcoholWarningActivitySubcomponent;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/warning/presentation/MobileOrderAlcoholWarningViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/warning/presentation/MobileOrderAlcoholWarningViewModel;", "viewModel", "Companion", "Lcom/disney/wdpro/opp/dine/mvvm/warning/presentation/MobileOrderAlcoholWarningViewModel$MobileOrderAlcoholWarningState;", "state", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderAlcoholWarningActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderAlcoholWarningActivity.kt\ncom/disney/wdpro/opp/dine/mvvm/warning/presentation/MobileOrderAlcoholWarningActivity\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$2\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,92:1\n40#2,3:93\n43#2:97\n40#3:96\n1282#4,6:98\n85#5:104\n*S KotlinDebug\n*F\n+ 1 MobileOrderAlcoholWarningActivity.kt\ncom/disney/wdpro/opp/dine/mvvm/warning/presentation/MobileOrderAlcoholWarningActivity\n*L\n38#1:93,3\n38#1:97\n38#1:96\n60#1:98,6\n52#1:104\n*E\n"})
public final class MobileOrderAlcoholWarningActivity extends d {

    @NotNull
    private static final String EXTRA_ALCOHOL_MESSAGE = "EXTRA_ALCOHOL_WARNING_MESSAGE";

    @Nullable
    private MobileOrderAlcoholWarningActivitySubcomponent activitySubComponent;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = t.a(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.warning.presentation.a
        public final Object invoke() {
            return MobileOrderAlcoholWarningActivity.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<MobileOrderAlcoholWarningViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0014\u0010\f\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\r\u001a\u00020\tH\u0002R\u000e\u0010\u000e\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/warning/presentation/MobileOrderAlcoholWarningActivity$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "newNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "alcoholWarning", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "newIntent", "Landroid/content/Intent;", "putExtraAlcoholWarningMessage", "message", "EXTRA_ALCOHOL_MESSAGE", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Intent newIntent(Context context, String alcoholWarning) {
            return putExtraAlcoholWarningMessage(IntentExtKt.putExtraScreenTypeStack(new Intent(context, (Class<?>) MobileOrderAlcoholWarningActivity.class)), alcoholWarning);
        }

        private final Intent putExtraAlcoholWarningMessage(Intent intent, String str) {
            Intent intentPutExtra = intent.putExtra(MobileOrderAlcoholWarningActivity.EXTRA_ALCOHOL_MESSAGE, str);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return intentPutExtra;
        }

        @NotNull
        public final IntentNavigationEntry newNavigationEntry(@NotNull Context context, @NotNull String alcoholWarning) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(alcoholWarning, "alcoholWarning");
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(newIntent(context, alcoholWarning)).withAnimations(new f()).m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }

        private Companion() {
        }
    }

    private final MobileOrderAlcoholWarningViewModel getViewModel() {
        return (MobileOrderAlcoholWarningViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(final MobileOrderAlcoholWarningActivity mobileOrderAlcoholWarningActivity, String str, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1995471506, i, -1, "com.disney.wdpro.opp.dine.mvvm.warning.presentation.MobileOrderAlcoholWarningActivity.onCreate.<anonymous> (MobileOrderAlcoholWarningActivity.kt:51)");
            }
            v4 v4VarA = j4.a(mobileOrderAlcoholWarningActivity.getViewModel().getAlcoholWarningState(), (CoroutineContext) null, mVar, 0, 1);
            String topText = onCreate$lambda$0$0(v4VarA).getTopText();
            String str2 = topText == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : topText;
            String title = onCreate$lambda$0$0(v4VarA).getTitle();
            String str3 = title == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : title;
            String peptasiaIcon = onCreate$lambda$0$0(v4VarA).getPeptasiaIcon();
            String str4 = peptasiaIcon == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : peptasiaIcon;
            String str5 = str == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str;
            String cta = onCreate$lambda$0$0(v4VarA).getCta();
            String str6 = cta == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : cta;
            boolean zP = mVar.P(mobileOrderAlcoholWarningActivity);
            Object objN = mVar.N();
            if (zP || objN == m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.warning.presentation.c
                    public final Object invoke() {
                        return MobileOrderAlcoholWarningActivity.onCreate$lambda$0$1$0(this.a);
                    }
                };
                mVar.G(objN);
            }
            AlcoholWarningScreenKt.AlcoholWarningScreen(new AlcoholWarningScreenModel(str2, str3, str4, str5, str6, (Function0) objN), mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private static final MobileOrderAlcoholWarningViewModel.MobileOrderAlcoholWarningState onCreate$lambda$0$0(v4<MobileOrderAlcoholWarningViewModel.MobileOrderAlcoholWarningState> v4Var) {
        return (MobileOrderAlcoholWarningViewModel.MobileOrderAlcoholWarningState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit onCreate$lambda$0$1$0(MobileOrderAlcoholWarningActivity mobileOrderAlcoholWarningActivity) {
        mobileOrderAlcoholWarningActivity.finishAfterTransition();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobileOrderAlcoholWarningViewModel viewModel_delegate$lambda$0(MobileOrderAlcoholWarningActivity mobileOrderAlcoholWarningActivity) {
        return (MobileOrderAlcoholWarningViewModel) v1.f(mobileOrderAlcoholWarningActivity, mobileOrderAlcoholWarningActivity.getViewModelFactory()).a(MobileOrderAlcoholWarningViewModel.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
    }

    @NotNull
    public final k<MobileOrderAlcoholWarningViewModel> getViewModelFactory() {
        k<MobileOrderAlcoholWarningViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        OppDineComponentProvider application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.opp.dine.di.OppDineComponentProvider");
        MobileOrderAlcoholWarningActivitySubcomponent mobileOrderAlcoholWarningActivitySubcomponentBuild = application.getOppDineComponent().mobileOrderAlcoholWarningActivitySubComponent().build();
        this.activitySubComponent = mobileOrderAlcoholWarningActivitySubcomponentBuild;
        if (mobileOrderAlcoholWarningActivitySubcomponentBuild != null) {
            mobileOrderAlcoholWarningActivitySubcomponentBuild.inject(this);
        }
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        final String stringExtra = intent != null ? intent.getStringExtra(EXTRA_ALCOHOL_MESSAGE) : null;
        getViewModel().init(stringExtra);
        n.b(this, (y) null, v.c(-1995471506, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.warning.presentation.b
            public final Object invoke(Object obj, Object obj2) {
                return MobileOrderAlcoholWarningActivity.onCreate$lambda$0(this.a, stringExtra, (m) obj, ((Integer) obj2).intValue());
            }
        }), 1, (Object) null);
    }

    public final void setViewModelFactory(@NotNull k<MobileOrderAlcoholWarningViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
