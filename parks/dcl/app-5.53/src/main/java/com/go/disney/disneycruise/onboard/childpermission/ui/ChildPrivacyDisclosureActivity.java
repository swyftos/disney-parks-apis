package com.go.disney.disneycruise.onboard.childpermission.ui;

import android.os.Bundle;
import androidx.activity.OnBackPressedCallback;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.app.DclActivity;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPrivacyDisclosureFragment;
import com.go.disney.disneycruise.onboard.childpermission.ui.model.ChildPermissionsFlowType;
import kotlin.Metadata;

/* JADX INFO: compiled from: ChildPrivacyDisclosureActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\n\u001a\u00020\u0007H\u0014¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/ChildPrivacyDisclosureActivity;", "Lcom/go/disney/disneycruise/app/DclActivity;", "<init>", "()V", "shouldOverrideTheme", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ChildPrivacyDisclosureActivity extends DclActivity {
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // com.go.disney.disneycruise.app.DclActivity
    protected boolean shouldOverrideTheme() {
        return false;
    }

    @Override // com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applyWhiteStatusBar();
        addFragment(ChildPrivacyDisclosureFragment.INSTANCE.newInstance(ChildPermissionsFlowType.AUTHENTICATION_FLOW));
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.go.disney.disneycruise.onboard.childpermission.ui.ChildPrivacyDisclosureActivity.onCreate.1
            {
                super(true);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public void handleOnBackPressed() {
                setEnabled(false);
                ChildPrivacyDisclosureActivity.this.getOnBackPressedDispatcher().onBackPressed();
                setEnabled(true);
                ChildPrivacyDisclosureActivity.this.overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
            }
        });
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onResume() {
        super.onResume();
        applyWhiteStatusBar();
    }
}
