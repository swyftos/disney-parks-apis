package com.disney.wdpro.park.activities;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.disney.wdpro.park.tangram.CommonDynamicActivity;
import com.disney.wdpro.park.tangram.CommonDynamicFragment;
import com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment;
import com.fort.andjni.JniLib0;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\u000bH\u0014¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/park/activities/PrivacyAndLegalActivity;", "Lcom/disney/wdpro/park/tangram/CommonDynamicActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "getCategoryValue", "", "getFragmentInstance", "Lcom/disney/wdpro/tangram_ui/fragment/BaseDynamicFragment;", "Companion", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PrivacyAndLegalActivity extends CommonDynamicActivity {
    public static final String PAGE_CATEGORY_VALUE = "Privacy Legal Page";

    @Override // com.disney.wdpro.park.tangram.CommonDynamicActivity
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.disney.wdpro.park.tangram.CommonDynamicActivity
    protected String getCategoryValue() {
        return PAGE_CATEGORY_VALUE;
    }

    @Override // com.disney.wdpro.park.tangram.CommonDynamicActivity
    protected BaseDynamicFragment getFragmentInstance() {
        return CommonDynamicFragment.INSTANCE.newInstance(PAGE_CATEGORY_VALUE);
    }

    @Override // com.disney.wdpro.park.tangram.CommonDynamicActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(PrivacyAndLegalActivity.class, this, savedInstanceState, 46);
    }

    @Override // com.disney.wdpro.park.tangram.CommonDynamicActivity, androidx.appcompat.app.AppCompatActivity
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i);
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.disney.wdpro.park.tangram.CommonDynamicActivity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.disney.wdpro.park.tangram.CommonDynamicActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.disney.wdpro.park.tangram.CommonDynamicActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.disney.wdpro.park.tangram.CommonDynamicActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
