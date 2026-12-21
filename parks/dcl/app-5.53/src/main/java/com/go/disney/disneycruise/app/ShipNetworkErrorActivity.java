package com.go.disney.disneycruise.app;

import android.os.Bundle;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcherKt;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity;
import com.go.disney.disneycruise.app.navigation.DclStackActivityType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ShipNetworkErrorActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0017\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0001\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/app/ShipNetworkErrorActivity;", "Lcom/go/disney/disneycruise/app/navigation/DclFoundationBaseActivity;", "Lcom/go/disney/disneycruise/app/navigation/DclStackActivityType;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "closeWithAnimation", "", "title", "updateTitle", "(Ljava/lang/String;)V", "", "int", "showHeader", "(I)V", "visibility", "updateRightActionButtonVisibility", "contentDescription", "setTitleAccessibility", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nShipNetworkErrorActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShipNetworkErrorActivity.kt\ncom/go/disney/disneycruise/app/ShipNetworkErrorActivity\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,114:1\n28#2,12:115\n*S KotlinDebug\n*F\n+ 1 ShipNetworkErrorActivity.kt\ncom/go/disney/disneycruise/app/ShipNetworkErrorActivity\n*L\n27#1:115,12\n*E\n"})
public class ShipNetworkErrorActivity extends DclFoundationBaseActivity implements DclStackActivityType {
    @Override // com.go.disney.disneycruise.app.navigation.HeaderListener
    public void setTitleAccessibility(String contentDescription) {
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
    }

    @Override // com.go.disney.disneycruise.app.navigation.HeaderListener
    public void showHeader(int i) {
    }

    @Override // com.go.disney.disneycruise.app.navigation.HeaderListener
    public void updateRightActionButtonVisibility(int visibility) {
    }

    @Override // com.go.disney.disneycruise.app.navigation.HeaderListener
    public void updateTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.activity_ship_network_error);
        setStatusBarColor(R$color.primary);
        setLightStatusBarMode();
        applyTopSystemBarInset();
        if (savedInstanceState == null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.setReorderingAllowed(true);
            fragmentTransactionBeginTransaction.replace(R$id.ship_network_error_container, ShipNetworkErrorFragment.INSTANCE.newInstance(getIntent().getExtras()));
            fragmentTransactionBeginTransaction.commit();
        }
        overrideActivityTransition(0, R.anim.slide_in, 0);
        OnBackPressedDispatcherKt.addCallback$default(getOnBackPressedDispatcher(), this, false, new Function1() { // from class: com.go.disney.disneycruise.app.ShipNetworkErrorActivity$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return ShipNetworkErrorActivity.onCreate$lambda$1((OnBackPressedCallback) obj);
            }
        }, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1(OnBackPressedCallback onBackPressedCallback) {
        Intrinsics.checkNotNullParameter(onBackPressedCallback, "$this$addCallback");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void closeWithAnimation() {
        finish();
        overrideActivityTransition(1, 0, R.anim.slide_out);
    }
}
