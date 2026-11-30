package co.ujet.android.libs.materialcamera.internal;

import android.app.Activity;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.media.MediaRecorder;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.libs.materialcamera.util.CameraUtil;
import co.ujet.android.libs.materialcamera.util.Degrees;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
@Instrumented
abstract class BaseCameraFragment extends Fragment implements CameraUriInterface, View.OnClickListener, TraceFieldInterface {
    public Trace _nr_trace;
    public ImageButton a;
    public ImageButton b;
    public ImageButton c;
    public ImageButton d;
    public TextView e;
    public TextView f;
    public boolean g;
    public Uri h;
    public BaseCaptureInterface i;
    public Handler j;
    public MediaRecorder k;
    public int l;
    public Handler o;
    public final Runnable m = new Runnable() { // from class: co.ujet.android.libs.materialcamera.internal.BaseCameraFragment.1
        @Override // java.lang.Runnable
        public final void run() {
            BaseCameraFragment baseCameraFragment = BaseCameraFragment.this;
            BaseCaptureInterface baseCaptureInterface = baseCameraFragment.i;
            if (baseCaptureInterface == null || baseCameraFragment.e == null) {
                return;
            }
            long jV1 = baseCaptureInterface.V1();
            long jT1 = BaseCameraFragment.this.i.T1();
            if (jV1 == -1 && jT1 == -1) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jT1 == -1) {
                BaseCameraFragment.this.e.setText(CameraUtil.a(jCurrentTimeMillis - jV1));
            } else if (jCurrentTimeMillis >= jT1) {
                BaseCameraFragment.this.a(true);
            } else {
                BaseCameraFragment.this.e.setText("-".concat(CameraUtil.a(jT1 - jCurrentTimeMillis)));
            }
            Handler handler = BaseCameraFragment.this.j;
            if (handler != null) {
                handler.postDelayed(this, 1000L);
            }
        }
    };
    public boolean n = false;
    public int p = -1;

    @Override // com.newrelic.agent.android.api.v2.TraceFieldInterface
    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    @Override // co.ujet.android.libs.materialcamera.internal.CameraUriInterface
    public final Uri a() {
        return this.h;
    }

    public void b() {
        c();
        i();
        m();
    }

    public abstract void c();

    public final int d() {
        BaseCaptureInterface baseCaptureInterface = this.i;
        if (baseCaptureInterface == null) {
            return 0;
        }
        return baseCaptureInterface.d2();
    }

    public abstract boolean e();

    public final void f() {
        BaseCaptureInterface baseCaptureInterface;
        if (this.n || (baseCaptureInterface = this.i) == null || baseCaptureInterface.l0() || this.i.p0() < 0 || getActivity() == null) {
            this.f.setVisibility(8);
            this.o = null;
            return;
        }
        this.n = true;
        this.c.setVisibility(8);
        if (this.i.p0() == 0) {
            this.f.setVisibility(8);
            this.g = l();
            this.o = null;
            return;
        }
        this.o = new Handler();
        this.a.setEnabled(false);
        if (this.i.p0() < 1000) {
            this.f.setVisibility(8);
            this.o.postDelayed(new Runnable() { // from class: co.ujet.android.libs.materialcamera.internal.BaseCameraFragment.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (!BaseCameraFragment.this.isAdded() || BaseCameraFragment.this.getActivity() == null) {
                        return;
                    }
                    BaseCameraFragment baseCameraFragment = BaseCameraFragment.this;
                    if (baseCameraFragment.g) {
                        return;
                    }
                    baseCameraFragment.a.setEnabled(true);
                    BaseCameraFragment baseCameraFragment2 = BaseCameraFragment.this;
                    baseCameraFragment2.g = baseCameraFragment2.l();
                    BaseCameraFragment.this.o = null;
                }
            }, this.i.p0());
        } else {
            this.f.setVisibility(0);
            this.p = ((int) this.i.p0()) / 1000;
            this.o.postDelayed(new Runnable() { // from class: co.ujet.android.libs.materialcamera.internal.BaseCameraFragment.3
                @Override // java.lang.Runnable
                public final void run() {
                    if (!BaseCameraFragment.this.isAdded() || BaseCameraFragment.this.getActivity() == null) {
                        return;
                    }
                    BaseCameraFragment baseCameraFragment = BaseCameraFragment.this;
                    if (baseCameraFragment.g) {
                        return;
                    }
                    int i = baseCameraFragment.p - 1;
                    baseCameraFragment.p = i;
                    baseCameraFragment.f.setText(Integer.toString(i));
                    BaseCameraFragment baseCameraFragment2 = BaseCameraFragment.this;
                    if (baseCameraFragment2.p != 0) {
                        baseCameraFragment2.o.postDelayed(this, 1000L);
                        return;
                    }
                    baseCameraFragment2.f.setVisibility(8);
                    BaseCameraFragment.this.a.setEnabled(true);
                    BaseCameraFragment baseCameraFragment3 = BaseCameraFragment.this;
                    baseCameraFragment3.g = baseCameraFragment3.l();
                    BaseCameraFragment.this.o = null;
                }
            }, 1000L);
        }
    }

    public abstract void g();

    public abstract void h();

    public final void i() {
        MediaRecorder mediaRecorder = this.k;
        if (mediaRecorder != null) {
            if (this.g) {
                try {
                    mediaRecorder.stop();
                } catch (Throwable th) {
                    new File(this.h.getPath()).delete();
                    th.printStackTrace();
                }
                this.g = false;
            }
            this.k.reset();
            this.k.release();
            this.k = null;
        }
    }

    public final void j() {
        int iE0;
        if (this.i.O()) {
            this.d.setVisibility(8);
            return;
        }
        this.d.setVisibility(0);
        int iY0 = this.i.y0();
        if (iY0 != 1) {
            iE0 = iY0 != 2 ? this.i.q0() : this.i.G1();
        } else {
            iE0 = this.i.E0();
        }
        a(this.d, iE0);
    }

    public final void k() {
        Handler handler = this.j;
        if (handler == null) {
            this.j = new Handler();
        } else {
            handler.removeCallbacks(this.m);
        }
        this.j.post(this.m);
    }

    public boolean l() {
        int i;
        BaseCaptureInterface baseCaptureInterface = this.i;
        if (baseCaptureInterface != null && baseCaptureInterface.q1() && !this.i.F0()) {
            if (this.i.V1() == -1) {
                this.i.a(System.currentTimeMillis());
            }
            k();
        }
        int iA = Degrees.a(getActivity());
        if (iA == 0) {
            i = 1;
        } else if (iA == 90) {
            i = 0;
        } else if (iA == 180) {
            i = 9;
        } else if (iA != 270) {
            if (iA != 360) {
                LogInstrumentation.e("Degrees", "Unknown screen orientation. Defaulting to portrait.");
            }
            i = 1;
        } else {
            i = 8;
        }
        getActivity().setRequestedOrientation(i);
        this.i.u(true);
        return true;
    }

    public final void m() {
        Handler handler = this.j;
        if (handler != null) {
            handler.removeCallbacks(this.m);
            this.j = null;
        }
    }

    public abstract void n();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        this.i = (BaseCaptureInterface) activity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.facing) {
            if (e()) {
                if (this.i.l0() || !this.g) {
                    this.i.C1();
                    a(this.c, this.i.d2() == 2 ? this.i.d1() : this.i.m0());
                    c();
                    h();
                    j();
                    return;
                }
                return;
            }
            return;
        }
        if (id == R.id.video) {
            if (!this.g) {
                this.g = l();
                return;
            } else {
                a(false);
                this.g = false;
                return;
            }
        }
        if (id == R.id.stillshot) {
            if (e()) {
                n();
            }
        } else if (id == R.id.flash) {
            this.i.S0();
            j();
            g();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "BaseCameraFragment#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "BaseCameraFragment#onCreateView", null);
        }
        View viewInflate = layoutInflater.inflate(R.layout.ujet_mcam_fragment_videocapture, viewGroup, false);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.i = null;
        if (this.g) {
            a(false);
            this.g = false;
        }
        b();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        this.i = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (this.g) {
            a(false);
            this.g = false;
        }
        b();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        BaseCaptureInterface baseCaptureInterface = this.i;
        if (baseCaptureInterface == null || !baseCaptureInterface.q1()) {
            return;
        }
        if (!this.i.F0() && this.i.V1() <= -1) {
            this.e.setText("-".concat(CameraUtil.a(this.i.P0())));
            return;
        }
        if (this.i.V1() == -1) {
            this.i.a(System.currentTimeMillis());
        }
        k();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("output_uri", this.h);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f = (TextView) view.findViewById(R.id.delayStartCountdown);
        this.a = (ImageButton) view.findViewById(R.id.video);
        this.b = (ImageButton) view.findViewById(R.id.stillshot);
        this.e = (TextView) view.findViewById(R.id.recordDuration);
        this.c = (ImageButton) view.findViewById(R.id.facing);
        if (this.i.M0() || CameraUtil.a()) {
            this.c.setVisibility(8);
        } else {
            a(this.c, this.i.d2() == 2 ? this.i.d1() : this.i.m0());
        }
        this.d = (ImageButton) view.findViewById(R.id.flash);
        j();
        this.a.setOnClickListener(this);
        this.b.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.d.setOnClickListener(this);
        int iHSVToColor = getArguments().getInt("primary_color");
        if (CameraUtil.a(iHSVToColor)) {
            this.l = ContextCompat.getColor(getActivity(), R.color.ujet_mcam_color_light);
            float[] fArr = new float[3];
            Color.colorToHSV(iHSVToColor, fArr);
            fArr[2] = fArr[2] * 0.8f;
            iHSVToColor = Color.HSVToColor(fArr);
        } else {
            this.l = ContextCompat.getColor(getActivity(), R.color.ujet_mcam_color_dark);
        }
        view.findViewById(R.id.controlsFrame).setBackgroundColor(iHSVToColor);
        this.e.setTextColor(this.l);
        if (this.k == null || !this.g) {
            a(this.a, this.i.h0());
            this.i.u(false);
        } else {
            a(this.a, this.i.D0());
        }
        if (bundle != null) {
            this.h = (Uri) bundle.getParcelable("output_uri");
        }
        if (this.i.l0()) {
            this.a.setVisibility(8);
            this.e.setVisibility(8);
            this.b.setVisibility(0);
            a(this.b, this.i.f0());
            this.d.setVisibility(0);
        }
        if (this.i.p0() < 1000) {
            this.f.setVisibility(8);
        } else {
            this.f.setText(Long.toString(this.i.p0() / 1000));
        }
    }

    public final void a(ImageView imageView, int i) {
        if (imageView.getBackground() instanceof RippleDrawable) {
            RippleDrawable rippleDrawable = (RippleDrawable) imageView.getBackground();
            int i2 = this.l;
            rippleDrawable.setColor(ColorStateList.valueOf(Color.argb(Math.round(Color.alpha(i2) * 0.3f), Color.red(i2), Color.green(i2), Color.blue(i2))));
        }
        Drawable drawableWrap = DrawableCompat.wrap(AppCompatResources.getDrawable(imageView.getContext(), i).mutate());
        DrawableCompat.setTint(drawableWrap, this.l);
        imageView.setImageDrawable(drawableWrap);
    }

    public void a(boolean z) {
        getActivity().setRequestedOrientation(-1);
    }

    public final void a(Exception exc) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(0, new Intent().putExtra("mcam_error", exc));
            activity.finish();
        }
    }
}
