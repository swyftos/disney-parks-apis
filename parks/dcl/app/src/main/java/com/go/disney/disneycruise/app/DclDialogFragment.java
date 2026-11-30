package com.go.disney.disneycruise.app;

import android.content.Intent;
import androidx.fragment.app.DialogFragment;
import com.disney.wdpro.R$anim;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class DclDialogFragment extends DialogFragment implements TraceFieldInterface {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public void startActivity(Intent intent) {
        startActivityForResult(intent, -1);
    }

    @Override // androidx.fragment.app.Fragment
    public void startActivityForResult(Intent intent, int i) {
        super.startActivityForResult(intent, i);
        if (intent.getBooleanExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, false)) {
            getActivity().overridePendingTransition(R$anim.pull_up_from_bottom, R$anim.do_nothing);
        } else {
            getActivity().overridePendingTransition(R$anim.slide_in_from_right, R$anim.slide_out_to_left);
        }
    }
}
