package com.disney.wdpro.support.ftue;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.SupportComponentProvider;
import com.disney.wdpro.support.SupportConstantsKt;
import com.disney.wdpro.support.ftue.full_stack.multi.FullStackMultiFragment;
import com.disney.wdpro.support.ftue.full_stack.single.FullStackSingleFragment;
import com.disney.wdpro.support.ftue.half_stack.HalfStackFragment;
import com.disney.wdpro.support.ftue.step_by_step.half.StepByStepHalfFragment;
import com.disney.wdpro.support.ftue.step_by_step.single.StepByStepSingleFragment;
import com.disney.wdpro.support.permissions.LocationSettingsHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: FtueActivity.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u0012\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0018H\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/support/ftue/FtueActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "()V", "locationSettings", "Lcom/disney/wdpro/support/permissions/LocationSettingsHelper;", "getLocationSettings", "()Lcom/disney/wdpro/support/permissions/LocationSettingsHelper;", "setLocationSettings", "(Lcom/disney/wdpro/support/permissions/LocationSettingsHelper;)V", "viewModel", "Lcom/disney/wdpro/support/ftue/FtueActivityViewModel;", "viewModelProviderFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelProviderFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelProviderFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "observeLiveData", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "showFragment", "fragment", "Landroidx/fragment/app/Fragment;", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FtueActivity extends BaseActivity {
    public static final String ACTION_START_LOB = "ftue_start_lob";
    public static final String ACTION_START_STEP_BY_STEP = "ftue_step_by_step";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String EXTRA_IGNORE_OPTIONAL_PERMISSIONS = "ignoreOptionals";
    public static final String EXTRA_LOB_ID = "feature";
    public static final String EXTRA_PERMISSION_ID = "ftue_permission_id";
    public static final String EXTRA_SUCCESS_URL = "success";
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    @Inject
    @Named(SupportConstantsKt.LOCATION_SETTINGS_DEFAULT)
    public LocationSettingsHelper locationSettings;
    private FtueActivityViewModel viewModel;

    @Inject
    public ViewModelProvider.Factory viewModelProviderFactory;

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final ViewModelProvider.Factory getViewModelProviderFactory() {
        ViewModelProvider.Factory factory = this.viewModelProviderFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelProviderFactory");
        return null;
    }

    public final void setViewModelProviderFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelProviderFactory = factory;
    }

    public final LocationSettingsHelper getLocationSettings() {
        LocationSettingsHelper locationSettingsHelper = this.locationSettings;
        if (locationSettingsHelper != null) {
            return locationSettingsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationSettings");
        return null;
    }

    public final void setLocationSettings(LocationSettingsHelper locationSettingsHelper) {
        Intrinsics.checkNotNullParameter(locationSettingsHelper, "<set-?>");
        this.locationSettings = locationSettingsHelper;
    }

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.support.SupportComponentProvider");
        ((SupportComponentProvider) application).getSupportComponent().inject(this);
        setContentView(R.layout.ftue_activity);
        this.viewModel = (FtueActivityViewModel) new ViewModelProvider((ViewModelStoreOwner) this, getViewModelProviderFactory()).get(FtueActivityViewModel.class);
        String action = getIntent().getAction();
        if (action == null) {
            action = ACTION_START_LOB;
        }
        String str = action;
        String stringExtra = getIntent().getStringExtra(EXTRA_LOB_ID);
        String stringExtra2 = getIntent().getStringExtra(EXTRA_PERMISSION_ID);
        String stringExtra3 = getIntent().getStringExtra(EXTRA_SUCCESS_URL);
        boolean booleanExtra = getIntent().getBooleanExtra(EXTRA_IGNORE_OPTIONAL_PERMISSIONS, true);
        try {
            if (stringExtra == null) {
                throw new IllegalStateException("no LOB, expecting feature parameter");
            }
            FtueActivityViewModel ftueActivityViewModel = this.viewModel;
            if (ftueActivityViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ftueActivityViewModel = null;
            }
            ftueActivityViewModel.onInit(str, stringExtra, stringExtra3, stringExtra2, booleanExtra);
            observeLiveData();
            overridePendingTransition(0, 0);
        } catch (Exception e) {
            DLog.e(e, "FTUE_DEBUG: unable to proceed, dropping the ball", new Object[0]);
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showFragment(Fragment fragment) {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "supportFragmentManager.beginTransaction()");
        fragmentTransactionBeginTransaction.replace(R.id.container, fragment, Reflection.getOrCreateKotlinClass(fragment.getClass()).getSimpleName());
        fragmentTransactionBeginTransaction.commit();
    }

    private final void observeLiveData() {
        FtueActivityViewModel ftueActivityViewModel = this.viewModel;
        if (ftueActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ftueActivityViewModel = null;
        }
        final Function1<DocArg, Unit> function1 = new Function1<DocArg, Unit>() { // from class: com.disney.wdpro.support.ftue.FtueActivity.observeLiveData.1

            /* JADX INFO: renamed from: com.disney.wdpro.support.ftue.FtueActivity$observeLiveData$1$WhenMappings */
            /* JADX INFO: compiled from: FtueActivity.kt */
            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[FtueType.values().length];
                    try {
                        iArr[FtueType.FULL_SINGLE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[FtueType.HALF_STACK.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[FtueType.FULL_MULTIPLE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[FtueType.STEP_BY_STEP_SINGLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[FtueType.STEP_BY_STEP_HALF.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
                invoke((DocArg) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void invoke(DocArg docArg) throws NoWhenBranchMatchedException {
                HalfStackFragment halfStackFragmentNewInstance;
                int i = WhenMappings.$EnumSwitchMapping$0[docArg.getType().ordinal()];
                if (i == 1) {
                    halfStackFragmentNewInstance = FullStackSingleFragment.INSTANCE.newInstance(docArg.getLob(), docArg.getSuccessUrl());
                } else if (i == 2) {
                    FtueActivity.this.getWindow().getDecorView().setSystemUiVisibility(4);
                    halfStackFragmentNewInstance = HalfStackFragment.INSTANCE.newInstance(docArg.getLob(), docArg.getSuccessUrl());
                } else if (i == 3) {
                    halfStackFragmentNewInstance = FullStackMultiFragment.INSTANCE.newInstance(docArg.getLob(), docArg.getSuccessUrl(), docArg.getIgnoreOptionals());
                } else if (i == 4) {
                    halfStackFragmentNewInstance = StepByStepSingleFragment.INSTANCE.newInstance(docArg.getLob(), docArg.getSuccessUrl(), docArg.getPermissionId());
                } else {
                    if (i != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    FtueActivity.this.getWindow().getDecorView().setSystemUiVisibility(4);
                    halfStackFragmentNewInstance = StepByStepHalfFragment.INSTANCE.newInstance(docArg.getLob(), docArg.getSuccessUrl());
                }
                FtueActivity.this.showFragment(halfStackFragmentNewInstance);
            }
        };
        ftueActivityViewModel.getLob().observe((LifecycleOwner) this, new Observer() { // from class: com.disney.wdpro.support.ftue.FtueActivity$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                FtueActivity.observeLiveData$lambda$0(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: compiled from: FtueActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/support/ftue/FtueActivity$Companion;", "", "()V", "ACTION_START_LOB", "", "ACTION_START_STEP_BY_STEP", "EXTRA_IGNORE_OPTIONAL_PERMISSIONS", "EXTRA_LOB_ID", "EXTRA_PERMISSION_ID", "EXTRA_SUCCESS_URL", "getFtueIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "lobId", "successUrl", FtueActivity.EXTRA_IGNORE_OPTIONAL_PERMISSIONS, "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ Intent getFtueIntent$default(Companion companion, Context context, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                str2 = null;
            }
            if ((i & 8) != 0) {
                z = true;
            }
            return companion.getFtueIntent(context, str, str2, z);
        }

        public final Intent getFtueIntent(Context context, String lobId, String successUrl, boolean ignoreOptionals) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(lobId, "lobId");
            Intent intent = new Intent(context, (Class<?>) FtueActivity.class);
            intent.setAction(FtueActivity.ACTION_START_LOB);
            intent.putExtra(FtueActivity.EXTRA_LOB_ID, lobId);
            if (successUrl != null) {
                intent.putExtra(FtueActivity.EXTRA_SUCCESS_URL, successUrl);
            }
            intent.putExtra(FtueActivity.EXTRA_IGNORE_OPTIONAL_PERMISSIONS, ignoreOptionals);
            return intent;
        }
    }
}
