package com.disney.wdpro.park.activities;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RadioButton;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.LanguageChangeManager;
import com.disney.wdpro.commons.utils.ActivityManager;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.park.ParkApplication;
import com.disney.wdpro.park.R;
import com.disney.wdpro.park.analytics.ParkLibAnalyticsConstants;
import com.disney.wdpro.park.databinding.ActivityLanguageSwitchBinding;
import com.disney.wdpro.support.AppConfiguration;
import com.disney.wdpro.support.databinding.IncludeTitlebarLeftImageCenterTextBinding;
import com.disney.wdpro.support.dialog.MulanLoadingDialog;
import com.disney.wdpro.support.util.annimations.LoadingAnimationUtil;
import com.fort.andjni.JniLib0;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J\b\u0010\u0016\u001a\u00020\u0013H\u0002J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u0013H\u0002J\b\u0010\u001b\u001a\u00020\u0013H\u0002J\b\u0010\u001c\u001a\u00020\u0013H\u0002J\b\u0010\u001d\u001a\u00020\u0013H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/park/activities/LanguageSwitchActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "appConfiguration", "Lcom/disney/wdpro/support/AppConfiguration;", "getAppConfiguration", "()Lcom/disney/wdpro/support/AppConfiguration;", "setAppConfiguration", "(Lcom/disney/wdpro/support/AppConfiguration;)V", "intentFilter", "Landroid/content/IntentFilter;", "dialog", "Lcom/disney/wdpro/support/dialog/MulanLoadingDialog;", "viewBinding", "Lcom/disney/wdpro/park/databinding/ActivityLanguageSwitchBinding;", "includeBinding", "Lcom/disney/wdpro/support/databinding/IncludeTitlebarLeftImageCenterTextBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initData", "isChineseSelected", "chinese", "", "navigateToHomePage", "requestSync", "showDialog", "dismissDialog", "Companion", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LanguageSwitchActivity extends BaseActivity {

    @Inject
    public AppConfiguration appConfiguration;
    private MulanLoadingDialog dialog;
    private IncludeTitlebarLeftImageCenterTextBinding includeBinding;
    private IntentFilter intentFilter;
    private ActivityLanguageSwitchBinding viewBinding;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String ACTION_SYNC_COMPLETE = "com.disney.wdpro.sync.complete";
    private static final String SP_IS_SELECT_ENGLISH = "is_select_english";

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/park/activities/LanguageSwitchActivity$Companion;", "", "<init>", "()V", "ACTION_SYNC_COMPLETE", "", "getACTION_SYNC_COMPLETE", "()Ljava/lang/String;", "SP_IS_SELECT_ENGLISH", "getSP_IS_SELECT_ENGLISH", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context) {
            return new Intent(context, (Class<?>) LanguageSwitchActivity.class);
        }

        public final String getACTION_SYNC_COMPLETE() {
            return LanguageSwitchActivity.ACTION_SYNC_COMPLETE;
        }

        public final String getSP_IS_SELECT_ENGLISH() {
            return LanguageSwitchActivity.SP_IS_SELECT_ENGLISH;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.activities.LanguageSwitchActivity$requestSync$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.activities.LanguageSwitchActivity$requestSync$1", f = "LanguageSwitchActivity.kt", l = {117}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return LanguageSwitchActivity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ParkApplication.INSTANCE.getInstance().forceLocale();
            LanguageSwitchActivity.this.navigateToHomePage();
            return Unit.INSTANCE;
        }
    }

    private final void dismissDialog() {
        MulanLoadingDialog mulanLoadingDialog = this.dialog;
        MulanLoadingDialog mulanLoadingDialog2 = null;
        if (mulanLoadingDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            mulanLoadingDialog = null;
        }
        if (mulanLoadingDialog.isShowing()) {
            MulanLoadingDialog mulanLoadingDialog3 = this.dialog;
            if (mulanLoadingDialog3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialog");
            } else {
                mulanLoadingDialog2 = mulanLoadingDialog3;
            }
            mulanLoadingDialog2.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initData() {
        RadioButton radioButton;
        final boolean zAreEqual = Intrinsics.areEqual(LanguageChangeManager.INSTANCE.getAppLanguage(this), "en");
        MulanLoadingDialog mulanLoadingDialog = null;
        ActivityLanguageSwitchBinding activityLanguageSwitchBinding = this.viewBinding;
        if (zAreEqual) {
            if (activityLanguageSwitchBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                activityLanguageSwitchBinding = null;
            }
            radioButton = activityLanguageSwitchBinding.englishSelectButton;
        } else {
            if (activityLanguageSwitchBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                activityLanguageSwitchBinding = null;
            }
            radioButton = activityLanguageSwitchBinding.chineseSelectButton;
        }
        radioButton.setChecked(true);
        ActivityLanguageSwitchBinding activityLanguageSwitchBinding2 = this.viewBinding;
        if (activityLanguageSwitchBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            activityLanguageSwitchBinding2 = null;
        }
        activityLanguageSwitchBinding2.languageChangeButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.activities.LanguageSwitchActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LanguageSwitchActivity.initData$lambda$0(this.f$0, zAreEqual, view);
            }
        });
        IncludeTitlebarLeftImageCenterTextBinding includeTitlebarLeftImageCenterTextBinding = this.includeBinding;
        if (includeTitlebarLeftImageCenterTextBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("includeBinding");
            includeTitlebarLeftImageCenterTextBinding = null;
        }
        includeTitlebarLeftImageCenterTextBinding.titleCenterTextView.setText(getString(R.string.my_center_language_switch_title));
        IncludeTitlebarLeftImageCenterTextBinding includeTitlebarLeftImageCenterTextBinding2 = this.includeBinding;
        if (includeTitlebarLeftImageCenterTextBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("includeBinding");
            includeTitlebarLeftImageCenterTextBinding2 = null;
        }
        includeTitlebarLeftImageCenterTextBinding2.titleBackImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.activities.LanguageSwitchActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LanguageSwitchActivity.initData$lambda$1(this.f$0, view);
            }
        });
        MulanLoadingDialog mulanLoadingDialog2 = new MulanLoadingDialog(this, com.disney.wdpro.support.R.style.MulanLoadingDialog);
        this.dialog = mulanLoadingDialog2;
        mulanLoadingDialog2.setCancelable(true);
        MulanLoadingDialog mulanLoadingDialog3 = this.dialog;
        if (mulanLoadingDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            mulanLoadingDialog3 = null;
        }
        mulanLoadingDialog3.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.disney.wdpro.park.activities.LanguageSwitchActivity$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.f$0.finish();
            }
        });
        LoadingAnimationUtil loadingAnimationUtil = LoadingAnimationUtil.INSTANCE;
        MulanLoadingDialog mulanLoadingDialog4 = this.dialog;
        if (mulanLoadingDialog4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
        } else {
            mulanLoadingDialog = mulanLoadingDialog4;
        }
        loadingAnimationUtil.showLoadingPage(mulanLoadingDialog);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void initData$lambda$0(LanguageSwitchActivity languageSwitchActivity, boolean z, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        ActivityLanguageSwitchBinding activityLanguageSwitchBinding = languageSwitchActivity.viewBinding;
        if (activityLanguageSwitchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            activityLanguageSwitchBinding = null;
        }
        boolean zIsChecked = activityLanguageSwitchBinding.chineseSelectButton.isChecked();
        SharedPreferenceUtility.putBoolean(languageSwitchActivity, SP_IS_SELECT_ENGLISH, zIsChecked);
        if ((!z || zIsChecked) && (z || !zIsChecked)) {
            languageSwitchActivity.isChineseSelected(zIsChecked);
        } else {
            languageSwitchActivity.finish();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void initData$lambda$1(LanguageSwitchActivity languageSwitchActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        languageSwitchActivity.finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void isChineseSelected(boolean chinese) {
        showDialog();
        if (chinese) {
            LanguageChangeManager.INSTANCE.changeLanguage("zh-cn", this, false);
        } else {
            LanguageChangeManager.INSTANCE.changeLanguage("en", this, false);
        }
        ParkApplication.Companion companion = ParkApplication.INSTANCE;
        companion.getInstance().setManualSwitching(true);
        companion.getInstance().initDatabase();
        companion.getInstance().reCreateDaggerComponent();
        requestSync();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void navigateToHomePage() {
        dismissDialog();
        ComponentActivity activity = ActivityManager.getInstance().getActivity(FinderActivity.class);
        ComponentActivity componentActivity = activity instanceof FinderActivity ? (FinderActivity) activity : null;
        if (componentActivity != null) {
            componentActivity.finish();
        }
        Intent intent = new Intent((Context) this, (Class<?>) FinderActivity.class);
        intent.putExtra(ParkLibAnalyticsConstants.IS_LANGUAGE_TYPE, true);
        startActivity(intent);
        overridePendingTransition(com.disney.wdpro.support.R.anim.slide_in_from_left, com.disney.wdpro.support.R.anim.do_nothing);
        finish();
    }

    private final void requestSync() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    private final void showDialog() {
        MulanLoadingDialog mulanLoadingDialog = this.dialog;
        MulanLoadingDialog mulanLoadingDialog2 = null;
        if (mulanLoadingDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            mulanLoadingDialog = null;
        }
        if (mulanLoadingDialog.isShowing()) {
            return;
        }
        MulanLoadingDialog mulanLoadingDialog3 = this.dialog;
        if (mulanLoadingDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
        } else {
            mulanLoadingDialog2 = mulanLoadingDialog3;
        }
        mulanLoadingDialog2.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super/*android.app.Activity*/.dispatchTouchEvent(motionEvent);
    }

    public final AppConfiguration getAppConfiguration() {
        AppConfiguration appConfiguration = this.appConfiguration;
        if (appConfiguration != null) {
            return appConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appConfiguration");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(LanguageSwitchActivity.class, this, savedInstanceState, 43);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i);
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super/*android.app.Activity*/.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    public final void setAppConfiguration(AppConfiguration appConfiguration) {
        Intrinsics.checkNotNullParameter(appConfiguration, "<set-?>");
        this.appConfiguration = appConfiguration;
    }
}
