package com.disney.wdpro.support.ftue;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;
import com.disney.wdpro.support.ftue.full_stack.multi.FullStackMultiFragment;
import com.disney.wdpro.support.ftue.full_stack.single.FullStackSingleFragment;
import com.disney.wdpro.support.ftue.half_stack.HalfStackFragment;
import com.disney.wdpro.support.ftue.step_by_step.half.StepByStepHalfFragment;
import com.disney.wdpro.support.ftue.step_by_step.single.StepByStepSingleFragment;
import com.disney.wdpro.support.permissions.LocationSettingsHelper;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: FtueActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/disney/wdpro/support/ftue/FtueActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "Landroidx/fragment/app/Fragment;", "fragment", "", "showFragment", "(Landroidx/fragment/app/Fragment;)V", "observeLiveData", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroidx/lifecycle/ViewModelProvider$Factory;", "viewModelProviderFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelProviderFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelProviderFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "Lcom/disney/wdpro/support/permissions/LocationSettingsHelper;", "locationSettings", "Lcom/disney/wdpro/support/permissions/LocationSettingsHelper;", "getLocationSettings", "()Lcom/disney/wdpro/support/permissions/LocationSettingsHelper;", "setLocationSettings", "(Lcom/disney/wdpro/support/permissions/LocationSettingsHelper;)V", "Lcom/disney/wdpro/support/ftue/FtueActivityViewModel;", "viewModel", "Lcom/disney/wdpro/support/ftue/FtueActivityViewModel;", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FtueActivity extends BaseActivity {

    @Inject
    @Named("locationSettingsDefault")
    public LocationSettingsHelper locationSettings;
    private FtueActivityViewModel viewModel;

    @Inject
    public ViewModelProvider.Factory viewModelProviderFactory;

    public final ViewModelProvider.Factory getViewModelProviderFactory() {
        ViewModelProvider.Factory factory = this.viewModelProviderFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelProviderFactory");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.ftue_activity);
        this.viewModel = (FtueActivityViewModel) new ViewModelProvider(this, getViewModelProviderFactory()).get(FtueActivityViewModel.class);
        String action = getIntent().getAction();
        if (action == null) {
            action = "ftue_start_lob";
        }
        String str = action;
        String stringExtra = getIntent().getStringExtra("feature");
        String stringExtra2 = getIntent().getStringExtra("ftue_permission_id");
        String stringExtra3 = getIntent().getStringExtra("success");
        boolean booleanExtra = getIntent().getBooleanExtra("ignoreOptionals", true);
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
        fragmentTransactionBeginTransaction.replace(R$id.container, fragment, Reflection.getOrCreateKotlinClass(fragment.getClass()).getSimpleName());
        fragmentTransactionBeginTransaction.commit();
    }

    private final void observeLiveData() {
        FtueActivityViewModel ftueActivityViewModel = this.viewModel;
        if (ftueActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ftueActivityViewModel = null;
        }
        ftueActivityViewModel.getLob().observe(this, new FtueActivity$sam$androidx_lifecycle_Observer$0(new Function1<DocArg, Unit>() { // from class: com.disney.wdpro.support.ftue.FtueActivity.observeLiveData.1

            /* JADX INFO: renamed from: com.disney.wdpro.support.ftue.FtueActivity$observeLiveData$1$WhenMappings */
            /* JADX INFO: compiled from: FtueActivity.kt */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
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

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DocArg docArg) {
                invoke2(docArg);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DocArg docArg) {
                Fragment fragmentNewInstance;
                int i = WhenMappings.$EnumSwitchMapping$0[docArg.getType().ordinal()];
                if (i == 1) {
                    fragmentNewInstance = FullStackSingleFragment.INSTANCE.newInstance(docArg.getLob(), docArg.getSuccessUrl());
                } else if (i == 2) {
                    FtueActivity.this.getWindow().getDecorView().setSystemUiVisibility(4);
                    fragmentNewInstance = HalfStackFragment.INSTANCE.newInstance(docArg.getLob(), docArg.getSuccessUrl());
                } else if (i == 3) {
                    fragmentNewInstance = FullStackMultiFragment.INSTANCE.newInstance(docArg.getLob(), docArg.getSuccessUrl(), docArg.getIgnoreOptionals());
                } else if (i == 4) {
                    fragmentNewInstance = StepByStepSingleFragment.INSTANCE.newInstance(docArg.getLob(), docArg.getSuccessUrl(), docArg.getPermissionId());
                } else {
                    if (i != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    FtueActivity.this.getWindow().getDecorView().setSystemUiVisibility(4);
                    fragmentNewInstance = StepByStepHalfFragment.INSTANCE.newInstance(docArg.getLob(), docArg.getSuccessUrl());
                }
                FtueActivity.this.showFragment(fragmentNewInstance);
            }
        }));
    }
}
