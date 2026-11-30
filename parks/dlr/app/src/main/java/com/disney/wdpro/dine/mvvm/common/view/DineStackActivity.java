package com.disney.wdpro.dine.mvvm.common.view;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.TextSwitcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import com.disney.wdpro.dine.mvvm.common.view.ext.ActivityExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.common.viewmodel.CommonActivityViewModel;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.activities.k;
import com.disney.wdpro.support.widget.SnowballHeader;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 92\u00020\u00012\u00020\u0002:\u00019B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0019\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u001b\u0010\u001a\u001a\u00020\u00072\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R(\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001b\u00102\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R(\u00104\u001a\b\u0012\u0004\u0012\u0002030&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u0010)\u001a\u0004\b5\u0010+\"\u0004\b6\u0010-R\u0016\u00107\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006:"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/view/DineStackActivity;", "Lcom/disney/wdpro/support/activities/k;", "Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "<init>", "()V", "", "enabled", "", "updateConfirmPanelState", "(Ljava/lang/Boolean;)V", "checkAndUpdateConfirmPanelStatus", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginEvent", "onLoginDataEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "onBackPressed", "enableConfirmPanel", "disableConfirmPanel", "Lkotlin/Function0;", "positiveButtonAction", "displayCustomConfirmPanel", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "getRemoteConfiguration", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "setRemoteConfiguration", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/common/viewmodel/CommonActivityViewModel;", "commonActivityViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getCommonActivityViewModelFactory$dine_ui_release", "()Lcom/disney/wdpro/fnb/commons/k;", "setCommonActivityViewModelFactory$dine_ui_release", "(Lcom/disney/wdpro/fnb/commons/k;)V", "commonActivityViewModel$delegate", "Lkotlin/Lazy;", "getCommonActivityViewModel", "()Lcom/disney/wdpro/dine/mvvm/common/viewmodel/CommonActivityViewModel;", "commonActivityViewModel", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderViewModel;", "headerViewModelFactory", "getHeaderViewModelFactory", "setHeaderViewModelFactory", "isWarnExitActivityEnabled", "Z", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDineStackActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DineStackActivity.kt\ncom/disney/wdpro/dine/mvvm/common/view/DineStackActivity\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,131:1\n29#2:132\n19#2,3:133\n22#2:137\n19#3:136\n*S KotlinDebug\n*F\n+ 1 DineStackActivity.kt\ncom/disney/wdpro/dine/mvvm/common/view/DineStackActivity\n*L\n62#1:132\n35#1:133,3\n35#1:137\n35#1:136\n*E\n"})
public abstract class DineStackActivity extends k implements NavigatorProvider {

    @NotNull
    private static final String KEY_IS_CONFIRM_PANEL_ENABLED = "KEY_IS_CONFIRM_PANEL_ENABLED";

    /* JADX INFO: renamed from: commonActivityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy commonActivityViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.common.view.e
        public final Object invoke() {
            return DineStackActivity.commonActivityViewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> commonActivityViewModelFactory;

    @Inject
    public com.disney.wdpro.fnb.commons.k<HeaderViewModel> headerViewModelFactory;
    private boolean isWarnExitActivityEnabled;

    @Inject
    public RemoteConfiguration remoteConfiguration;

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkAndUpdateConfirmPanelStatus() {
        if (getSupportFragmentManager().x0() > 0 || !this.isWarnExitActivityEnabled) {
            super.disableConfirmPanel();
        } else {
            super.enableConfirmPanel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CommonActivityViewModel commonActivityViewModel_delegate$lambda$0(DineStackActivity dineStackActivity) {
        return (CommonActivityViewModel) v1.f(dineStackActivity, dineStackActivity.getCommonActivityViewModelFactory$dine_ui_release()).a(CommonActivityViewModel.class);
    }

    private final CommonActivityViewModel getCommonActivityViewModel() {
        return (CommonActivityViewModel) this.commonActivityViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateConfirmPanelState(Boolean enabled) {
        if (Intrinsics.areEqual(enabled, Boolean.TRUE)) {
            enableConfirmPanel();
        } else {
            disableConfirmPanel();
        }
    }

    public void disableConfirmPanel() {
        this.isWarnExitActivityEnabled = false;
        checkAndUpdateConfirmPanelStatus();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void displayCustomConfirmPanel(@NotNull final Function0<Unit> positiveButtonAction) {
        Intrinsics.checkNotNullParameter(positiveButtonAction, "positiveButtonAction");
        new AlertDialog.Builder(this).setMessage(R.string.dine_conflict_dismiss_confirmation).setPositiveButton(R.string.dine_confirm_dismiss_yes_keep, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.common.view.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                positiveButtonAction.invoke();
            }
        }).setNegativeButton(R.string.dine_no_go_back, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.common.view.d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).show();
    }

    public void enableConfirmPanel() {
        this.isWarnExitActivityEnabled = true;
        checkAndUpdateConfirmPanelStatus();
    }

    @Override // com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider
    @Nullable
    public /* bridge */ Unit finishNavigatorActivity() {
        return super.finishNavigatorActivity();
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> getCommonActivityViewModelFactory$dine_ui_release() {
        com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> kVar = this.commonActivityViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commonActivityViewModelFactory");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<HeaderViewModel> getHeaderViewModelFactory() {
        com.disney.wdpro.fnb.commons.k<HeaderViewModel> kVar = this.headerViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerViewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider
    @Nullable
    public com.disney.wdpro.aligator.c getNavigator() {
        return this.navigator;
    }

    @NotNull
    public final RemoteConfiguration getRemoteConfiguration() {
        RemoteConfiguration remoteConfiguration = this.remoteConfiguration;
        if (remoteConfiguration != null) {
            return remoteConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("remoteConfiguration");
        return null;
    }

    public void onBackPressed() {
        if (ActivityExtensionsKt.isBackPressHandled(this)) {
            return;
        }
        getCommonActivityViewModel().onBackPressed();
        super.onBackPressed();
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeCancelled() {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeCancelled();
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeCommitted(Fragment fragment, boolean z) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeCommitted(fragment, z);
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeProgressed(androidx.activity.e eVar) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeProgressed(eVar);
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeStarted(Fragment fragment, boolean z) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeStarted(fragment, z);
    }

    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SnowballHeader snowballHeader = getSnowballHeader();
        if (snowballHeader != null) {
            ActivityExtensionsKt.linkHeaderViewModel(this, getHeaderViewModelFactory(), snowballHeader);
            TextSwitcher headerViewTitle = snowballHeader.getHeaderViewTitle();
            if (headerViewTitle != null) {
                headerViewTitle.setMeasureAllChildren(false);
            }
        }
        findViewById(R.id.fragment_container).setBackgroundColor(getResources().getColor(R.color.white));
        getSupportFragmentManager().m(new FragmentManager.o() { // from class: com.disney.wdpro.dine.mvvm.common.view.f
            public final void onBackStackChanged() {
                this.a.checkAndUpdateConfirmPanelStatus();
            }
        });
        if (savedInstanceState != null) {
            this.isWarnExitActivityEnabled = savedInstanceState.getBoolean(KEY_IS_CONFIRM_PANEL_ENABLED, false);
        }
        getCommonActivityViewModel().getUpdateConfirmPanelLiveData$dine_ui_release().observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.common.view.DineStackActivity$onCreate$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.updateConfirmPanelState((Boolean) t);
            }
        });
    }

    protected final void onLoginDataEvent(@NotNull ProfileManager.LoginDataEvent loginEvent) {
        Intrinsics.checkNotNullParameter(loginEvent, "loginEvent");
        getCommonActivityViewModel().onLoginEvent(loginEvent);
    }

    protected void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean(KEY_IS_CONFIRM_PANEL_ENABLED, this.isWarnExitActivityEnabled);
    }

    public final void setCommonActivityViewModelFactory$dine_ui_release(@NotNull com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.commonActivityViewModelFactory = kVar;
    }

    public final void setHeaderViewModelFactory(@NotNull com.disney.wdpro.fnb.commons.k<HeaderViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.headerViewModelFactory = kVar;
    }

    public final void setRemoteConfiguration(@NotNull RemoteConfiguration remoteConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<set-?>");
        this.remoteConfiguration = remoteConfiguration;
    }
}
