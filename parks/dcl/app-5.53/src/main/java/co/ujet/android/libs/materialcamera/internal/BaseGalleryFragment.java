package co.ujet.android.libs.materialcamera.internal;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import co.ujet.android.R;
import co.ujet.android.libs.materialcamera.util.CameraUtil;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
public abstract class BaseGalleryFragment extends Fragment implements CameraUriInterface, View.OnClickListener, TraceFieldInterface {
    public Trace _nr_trace;
    public BaseCaptureInterface a;
    public int b;
    public Uri c;
    public View d;
    public Button e;
    public Button f;

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    @Override // co.ujet.android.libs.materialcamera.internal.CameraUriInterface
    public final Uri a() {
        return (Uri) getArguments().getParcelable("output_uri");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        this.a = (BaseCaptureInterface) activity;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public final void onResume() {
        super.onResume();
        if (getActivity() != null) {
            getActivity().setRequestedOrientation(-1);
        }
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public void onViewCreated(View view, Bundle bundle) {
        Context context;
        int i;
        super.onViewCreated(view, bundle);
        this.c = (Uri) getArguments().getParcelable("output_uri");
        this.d = view.findViewById(R.id.controlsFrame);
        this.e = (Button) view.findViewById(R.id.retry);
        this.f = (Button) view.findViewById(R.id.confirm);
        int i2 = getArguments().getInt("primary_color");
        this.b = i2;
        if (CameraUtil.a(i2)) {
            float[] fArr = new float[3];
            Color.colorToHSV(this.b, fArr);
            fArr[2] = fArr[2] * 0.8f;
            this.b = Color.HSVToColor(fArr);
            context = view.getContext();
            i = R.color.ujet_mcam_color_light;
        } else {
            context = view.getContext();
            i = R.color.ujet_mcam_color_dark;
        }
        int color = ContextCompat.getColor(context, i);
        this.e.setTextColor(color);
        this.f.setTextColor(color);
        this.d.setBackgroundColor(this.b);
        this.e.setVisibility(getArguments().getBoolean("allow_retry", true) ? 0 : 8);
    }
}
