package co.ujet.android.smartaction.ui.host;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FragmentTransaction;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import co.ujet.android.R;
import co.ujet.android.app.ActivityHelper;
import co.ujet.android.clean.presentation.UjetBaseActivity;
import co.ujet.android.common.util.WebViewUtil;
import co.ujet.android.data.constant.CommunicationType;
import co.ujet.android.extensions.UjetBaseActivityExtensionsKt$registerOnBackPressedCallback$onBackPressedCallback$1;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.smartaction.SmartAction;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lco/ujet/android/smartaction/ui/host/SmartActionActivity;", "Lco/ujet/android/clean/presentation/UjetBaseActivity;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class SmartActionActivity extends UjetBaseActivity {
    public static final /* synthetic */ int i = 0;
    public CommunicationType g;
    public SmartAction h;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/smartaction/ui/host/SmartActionActivity$Companion;", "", "", "EXTRA_COMM_TYPE", "Ljava/lang/String;", "EXTRA_SMART_ACTION", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
        public static void a(Context context, CommunicationType communicationType, SmartAction smartAction) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(communicationType, "communicationType");
            Intrinsics.checkNotNullParameter(smartAction, "smartAction");
            Intent intent = new Intent(context, (Class<?>) SmartActionActivity.class);
            intent.putExtra("comm_type", communicationType);
            intent.putExtra("smart_action", smartAction);
            intent.addFlags(268435456);
            intent.addFlags(131072);
            context.startActivity(intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void g2() {
        if (WebViewUtil.b(getApplicationContext())) {
            Logger.f("Web view is disabled", new Object[0]);
            WebViewUtil.a(getApplicationContext());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.ujet_activity_smart_action);
        getWindow().setStatusBarColor(i2().getColorPrimary());
        ActivityHelper.b(this);
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("comm_type")) {
            Serializable serializableExtra = intent.getSerializableExtra("comm_type");
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type co.ujet.android.data.constant.CommunicationType");
            this.g = (CommunicationType) serializableExtra;
        }
        if (intent != null && intent.hasExtra("smart_action")) {
            Serializable serializableExtra2 = intent.getSerializableExtra("smart_action");
            Intrinsics.checkNotNull(serializableExtra2, "null cannot be cast to non-null type co.ujet.android.smartaction.SmartAction");
            this.h = (SmartAction) serializableExtra2;
        }
        if (getSupportFragmentManager().findFragmentByTag("SmartActionFragment") == null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            int i2 = R.id.fragment_container;
            int i3 = SmartActionFragment.g;
            CommunicationType communicationType = this.g;
            SmartAction smartAction = this.h;
            SmartActionFragment smartActionFragment = new SmartActionFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putSerializable("comm_type", communicationType);
            bundle2.putSerializable("smart_action", smartAction);
            smartActionFragment.setArguments(bundle2);
            fragmentTransactionBeginTransaction.add(i2, smartActionFragment, "SmartActionFragment").commit();
        }
        Function0<Unit> function0 = new Function0<Unit>() { // from class: co.ujet.android.smartaction.ui.host.SmartActionActivity.onCreate.1
            public final Object invoke() {
                TraceFieldInterface traceFieldInterface = SmartActionActivity.this;
                int i4 = SmartActionActivity.i;
                if (traceFieldInterface.getSupportFragmentManager().getBackStackEntryCount() > 1) {
                    traceFieldInterface.getSupportFragmentManager().popBackStack();
                } else {
                    traceFieldInterface.finish();
                }
                return Unit.INSTANCE;
            }
        };
        Intrinsics.checkNotNullParameter(this, "<this>");
        Intrinsics.checkNotNullParameter(function0, "callback");
        getOnBackPressedDispatcher().addCallback(new UjetBaseActivityExtensionsKt$registerOnBackPressedCallback$onBackPressedCallback$1(function0));
        Logger.b("SmartActionActivity is created", new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(keyEvent, TextModalViewModel.CODE_POINT_EVENT);
        if (i2 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i2, keyEvent);
        }
        if (getSupportFragmentManager().getBackStackEntryCount() > 1) {
            getSupportFragmentManager().popBackStack();
        } else {
            finish();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean onSupportNavigateUp() {
        if (getSupportFragmentManager().getBackStackEntryCount() > 1) {
            getSupportFragmentManager().popBackStack();
        } else {
            finish();
        }
        return true;
    }
}
