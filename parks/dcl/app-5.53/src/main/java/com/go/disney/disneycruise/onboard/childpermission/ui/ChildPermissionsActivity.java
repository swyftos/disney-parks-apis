package com.go.disney.disneycruise.onboard.childpermission.ui;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.OnBackPressedCallback;
import androidx.fragment.app.Fragment;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.app.DclActivity;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPermissionToggleFragment;
import com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPrivacyDisclosureFragment;
import com.go.disney.disneycruise.onboard.childpermission.ui.listener.OnLinkStateroomListener;
import com.go.disney.disneycruise.onboard.childpermission.ui.model.ChildPermissionsFlowType;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.model.AcceptanceResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChildPermissionsActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00182\u00020\u00012\u00020\u0002:\u0001\u0018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u000eH\u0014J\b\u0010\u0012\u001a\u00020\u000eH\u0016J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\b\u0010\u0014\u001a\u00020\u000eH\u0016J\b\u0010\u0015\u001a\u00020\u000eH\u0016J\b\u0010\u0016\u001a\u00020\u000eH\u0016J\b\u0010\u0017\u001a\u00020\u000eH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\u0004\u0018\u00010\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/ChildPermissionsActivity;", "Lcom/go/disney/disneycruise/app/DclActivity;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/listener/OnLinkStateroomListener;", "<init>", "()V", "shouldOverrideTheme", "", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "currentFragment", "Landroidx/fragment/app/Fragment;", "getCurrentFragment", "()Landroidx/fragment/app/Fragment;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onAuthenticated", "onPinFlowStarted", "onMinorPermissionFlowStarted", "onChildPermissionToggleStarted", "onChildPrivacyDisclosure", "finishAuthenticationProcess", "Companion", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ChildPermissionsActivity extends DclActivity implements OnLinkStateroomListener {
    public static final String ACCEPTED_STATE = "ACCEPTED_STATE";
    public static final String LOAD_CHAT_FLAG = "loadChatFlag";
    private GuestData guestData;

    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // com.go.disney.disneycruise.onboard.childpermission.ui.listener.OnLinkStateroomListener
    public void onAuthenticated() {
    }

    @Override // com.go.disney.disneycruise.onboard.childpermission.ui.listener.OnLinkStateroomListener
    public void onMinorPermissionFlowStarted() {
    }

    @Override // com.go.disney.disneycruise.onboard.childpermission.ui.listener.OnLinkStateroomListener
    public void onPinFlowStarted() {
    }

    @Override // com.go.disney.disneycruise.app.DclActivity
    protected boolean shouldOverrideTheme() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Fragment getCurrentFragment() {
        return getSupportFragmentManager().findFragmentById(R$id.fragment_container);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applyWhiteStatusBar();
        String stringExtra = getIntent().getStringExtra(ACCEPTED_STATE);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider");
        this.guestData = ((DclOnBoardCommonsComponentProvider) application).getDclOnBoardCommonsComponent().provideGuestData();
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.go.disney.disneycruise.onboard.childpermission.ui.ChildPermissionsActivity.onCreate.1
            {
                super(true);
            }

            public void handleOnBackPressed() {
                if (!(ChildPermissionsActivity.this.getCurrentFragment() instanceof ChildPrivacyDisclosureFragment)) {
                    ChildPermissionsActivity.this.finishAuthenticationProcess();
                }
                setEnabled(false);
                ChildPermissionsActivity.this.getOnBackPressedDispatcher().onBackPressed();
                setEnabled(true);
            }
        });
        if (!Intrinsics.areEqual(AcceptanceResponse.ACCEPTED, stringExtra)) {
            addFragment(ChildPermissionPDFragment.INSTANCE.newInstance(ChildPermissionsFlowType.ACCOUNT_FLOW));
        } else {
            addFragment(ChildPermissionToggleFragment.INSTANCE.newInstance(ChildPermissionsFlowType.ACCOUNT_FLOW));
        }
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onResume() {
        super.onResume();
        applyWhiteStatusBar();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.onboard.childpermission.ui.listener.OnLinkStateroomListener
    public void onChildPermissionToggleStarted() {
        Intent intentAddFlags = new Intent((Context) this, (Class<?>) ChildPermissionsActivity.class).putExtra(ACCEPTED_STATE, AcceptanceResponse.ACCEPTED).addFlags(67108864);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        startSecondLevelActivity(intentAddFlags);
    }

    @Override // com.go.disney.disneycruise.onboard.childpermission.ui.listener.OnLinkStateroomListener
    public void onChildPrivacyDisclosure() {
        replaceFragment(ChildPrivacyDisclosureFragment.INSTANCE.newInstance(ChildPermissionsFlowType.ACCOUNT_FLOW));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void finishAuthenticationProcess() {
        GuestData guestData = this.guestData;
        if (guestData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guestData");
            guestData = null;
        }
        if (guestData.isAuthenticated()) {
            Intent intent = getIntent();
            if (intent.getBooleanExtra(LOAD_CHAT_FLAG, false)) {
                intent.putExtra(LOAD_CHAT_FLAG, true);
            }
            setResult(-1, intent);
            finish();
        }
    }
}
