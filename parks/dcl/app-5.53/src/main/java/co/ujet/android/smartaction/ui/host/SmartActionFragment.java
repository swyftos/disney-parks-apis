package co.ujet.android.smartaction.ui.host;

import android.os.Bundle;
import android.view.MenuItem;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import co.ujet.android.app.common.BaseFragment;
import co.ujet.android.data.constant.CommunicationType;
import co.ujet.android.smartaction.SmartAction;
import co.ujet.android.smartaction.data.SmartActionType;
import co.ujet.android.smartaction.routers.SmartActionRouter;
import co.ujet.android.smartaction.ui.verification.BiometricsVerification;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/smartaction/ui/host/SmartActionFragment;", "Lco/ujet/android/app/common/BaseFragment;", "Lco/ujet/android/smartaction/ui/host/SmartActionContract$View;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class SmartActionFragment extends BaseFragment implements SmartActionContract.View {
    public static final /* synthetic */ int g = 0;
    public CommunicationType e;
    public SmartAction f;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Lco/ujet/android/smartaction/ui/host/SmartActionFragment$Companion;", "", "", "EXTRA_COMM_TYPE", "Ljava/lang/String;", "EXTRA_SMART_ACTION", "TAG", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Keep
    public SmartActionFragment() {
    }

    @Override // co.ujet.android.smartaction.ui.host.SmartActionContract.View
    public final void b(SmartActionType smartActionType, boolean z) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(smartActionType, "type");
        if (isAdded() && (activity = getActivity()) != null) {
            Intrinsics.checkNotNullParameter(activity, "context");
            Intrinsics.checkNotNullParameter(this, "fragment");
            BiometricsVerification biometricsVerification = new BiometricsVerification(activity, this);
            FragmentManager parentFragmentManager = getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parentFragmentManager");
            SmartActionRouter.a(biometricsVerification, parentFragmentManager, smartActionType, z);
        }
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("comm_type");
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type co.ujet.android.data.constant.CommunicationType");
            this.e = (CommunicationType) serializable;
            Serializable serializable2 = arguments.getSerializable("smart_action");
            Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type co.ujet.android.smartaction.SmartAction");
            this.f = (SmartAction) serializable2;
        }
        CommunicationType communicationType = this.e;
        SmartAction smartAction = this.f;
        new SmartActionPresenter(this, communicationType, smartAction);
        boolean z = communicationType == CommunicationType.Chat;
        if (smartAction != null) {
            b(smartAction.a(), z);
        }
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "item");
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return true;
        }
        activity.finish();
        return true;
    }
}
