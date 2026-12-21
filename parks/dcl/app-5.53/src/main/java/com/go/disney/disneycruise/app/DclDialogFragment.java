package com.go.disney.disneycruise.app;

import android.content.Intent;
import androidx.fragment.app.DialogFragment;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class DclDialogFragment extends DialogFragment implements TraceFieldInterface {
    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public void startActivity(Intent intent) {
        startActivityForResult(intent, -1);
    }

    public void startActivityForResult(Intent intent, int i) {
        super/*androidx.fragment.app.Fragment*/.startActivityForResult(intent, i);
        if (intent.getBooleanExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, false)) {
            getActivity().overridePendingTransition(R.anim.pull_up_from_bottom, R.anim.do_nothing);
        } else {
            getActivity().overridePendingTransition(R.anim.slide_in_from_right, R.anim.slide_out_to_left);
        }
    }
}
