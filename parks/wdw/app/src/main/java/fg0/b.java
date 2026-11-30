package fg0;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import gg0.h;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public final class b extends Fragment implements TraceFieldInterface {
    private RecognizerRunnerView a;
    private RecognizerBundle b;
    private h c;
    private nh0.a d;
    private FrameLayout e;
    private com.microblink.blinkcard.view.a g;
    private fg0.a h;
    public Trace m;
    private View f = null;
    private int i = ih0.a.e;
    private final qh0.d j = new a();
    private final com.microblink.blinkcard.view.b k = new C0172b();
    private final qh0.b l = new c();

    public class a implements qh0.d {
        a() {
        }

        @Override // qh0.d
        public void d(Throwable th) {
            b.this.c.d(th);
        }

        @Override // qh0.d
        public void e(hh0.b bVar) {
            b.this.c.e(bVar);
        }
    }

    /* JADX INFO: renamed from: fg0.b$b, reason: collision with other inner class name */
    public class C0172b implements com.microblink.blinkcard.view.b {

        /* JADX INFO: renamed from: fg0.b$b$a */
        public class a implements Animation.AnimationListener {
            a() {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                b.this.f.setVisibility(8);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        }

        C0172b() {
        }

        @Override // tg0.b
        public void a() {
            if (b.this.g != null) {
                b.this.g.a();
            }
        }

        @Override // tg0.b
        public void b(Rect[] rectArr) {
            if (b.this.g != null) {
                b.this.g.b(rectArr);
            }
        }

        @Override // com.microblink.blinkcard.view.a
        public void c() {
            if (b.this.g != null) {
                b.this.g.c();
            }
        }

        @Override // tg0.b
        public void g(Rect[] rectArr) {
            if (b.this.g != null) {
                b.this.g.g(rectArr);
            }
        }

        @Override // com.microblink.blinkcard.view.b
        public void h() {
            b.this.d.c();
        }

        @Override // com.microblink.blinkcard.view.a
        public void i() {
            if (b.this.f != null && b.this.f.getVisibility() == 0) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(500L);
                alphaAnimation.setAnimationListener(new a());
                b.this.f.startAnimation(alphaAnimation);
            }
            if (b.this.g != null) {
                b.this.g.i();
            }
        }

        @Override // com.microblink.blinkcard.view.a
        public void onError(Throwable th) {
            if (b.this.g != null) {
                b.this.g.onError(th);
            }
        }
    }

    public class c implements qh0.b {
        c() {
        }

        @Override // qh0.b
        public void a(hh0.b bVar) {
            b.this.c.a(bVar);
        }
    }

    public interface d {
        h s0();
    }

    private void o0(Context context) {
        try {
            this.a = new RecognizerRunnerView(context);
        } catch (NullPointerException e) {
            e.printStackTrace();
            this.a = null;
        } catch (ph0.b unused) {
            getActivity().setRequestedOrientation(0);
            getActivity().recreate();
            this.a = null;
        }
        if (this.a != null) {
            this.e.removeAllViews();
            this.e.addView(this.a);
            this.c.b(this);
            this.a.setScanResultListener(this.j);
            this.a.setFrameRecognitionCallback(this.l);
            this.a.setCameraEventsListener(this.k);
        }
    }

    public RecognizerRunnerView k0() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Activity activity) {
        d dVar;
        String str;
        super.onAttach(activity);
        if (activity instanceof d) {
            dVar = (d) activity;
        } else {
            dVar = getParentFragment() instanceof d ? (d) getParentFragment() : null;
        }
        if (dVar != null) {
            h hVarS0 = dVar.s0();
            this.c = hVarS0;
            hVarS0.c(this, activity);
            return;
        }
        if (getParentFragment() != null) {
            str = " or " + getParentFragment().toString();
        } else {
            str = "";
        }
        throw new ClassCastException(activity.toString() + str + " must implement ScanningOverlayBinder interface!");
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        RecognizerRunnerView recognizerRunnerView = this.a;
        if (recognizerRunnerView != null) {
            recognizerRunnerView.j(configuration);
        }
        fg0.a aVar = this.h;
        if (aVar != null) {
            aVar.onConfigurationChanged(configuration);
        }
    }

    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("RecognizerRunnerFragment");
        try {
            TraceMachine.enterMethod(this.m, "RecognizerRunnerFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "RecognizerRunnerFragment#onCreate", (ArrayList) null);
        }
        xg0.a.a(getResources());
        super.onCreate(bundle);
        com.microblink.blinkcard.util.b.g(this, "onCreate: {}", this);
        com.microblink.blinkcard.util.b.a(this, "My instance is: {}", b.class.getName());
        fg0.a aVar = this.h;
        if (aVar != null) {
            aVar.onCreate(bundle);
        }
        TraceMachine.exitMethod();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this.m, "RecognizerRunnerFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "RecognizerRunnerFragment#onCreateView", (ArrayList) null);
        }
        FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        this.e = frameLayout;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.e.setVisibility(0);
        this.d = new nh0.a(this);
        o0(layoutInflater.getContext());
        RecognizerRunnerView recognizerRunnerView = this.a;
        if (recognizerRunnerView == null) {
            TraceMachine.exitMethod();
            return null;
        }
        RecognizerBundle recognizerBundle = recognizerRunnerView.getRecognizerBundle();
        this.b = recognizerBundle;
        if (recognizerBundle == null) {
            NullPointerException nullPointerException = new NullPointerException("You must set RecognizerBundle in your onRecognizerRunnerViewCreated callback");
            TraceMachine.exitMethod();
            throw nullPointerException;
        }
        if (recognizerBundle.l().length == 0) {
            IllegalStateException illegalStateException = new IllegalStateException("You must set at least one Recognizer object into RecognizerBundle which is set to RecognizerRunnerView in onRecognizerRunnerViewCreated callback");
            TraceMachine.exitMethod();
            throw illegalStateException;
        }
        for (Recognizer<Recognizer.Result> recognizer : this.b.l()) {
            if (recognizer == null) {
                NullPointerException nullPointerException2 = new NullPointerException("It is not allowed to set null Recognizer in RecognizerBundle!");
                TraceMachine.exitMethod();
                throw nullPointerException2;
            }
        }
        int i = this.i;
        if (i != 0) {
            this.f = layoutInflater.inflate(i, (ViewGroup) null);
        }
        View view = this.f;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.f;
        if (view2 != null) {
            this.e.addView(view2);
        }
        View viewD = this.d.d();
        if (viewD != null) {
            this.e.addView(viewD);
        }
        this.a.create();
        FrameLayout frameLayout2 = this.e;
        TraceMachine.exitMethod();
        return frameLayout2;
    }

    public void onDestroy() {
        super.onDestroy();
        fg0.a aVar = this.h;
        if (aVar != null) {
            aVar.onDestroy();
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
        RecognizerRunnerView recognizerRunnerView = this.a;
        if (recognizerRunnerView != null) {
            recognizerRunnerView.destroy();
            this.a = null;
        }
    }

    public void onPause() {
        super.onPause();
        RecognizerRunnerView recognizerRunnerView = this.a;
        if (recognizerRunnerView != null) {
            recognizerRunnerView.pause();
        }
        fg0.a aVar = this.h;
        if (aVar != null) {
            aVar.onPause();
        }
    }

    @TargetApi(23)
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.d.i(i, strArr, iArr);
    }

    public void onResume() {
        xg0.a.a(getResources());
        super.onResume();
        RecognizerRunnerView recognizerRunnerView = this.a;
        if (recognizerRunnerView != null) {
            recognizerRunnerView.resume();
            View view = this.f;
            if (view != null) {
                view.setVisibility(0);
            }
        }
        fg0.a aVar = this.h;
        if (aVar != null) {
            aVar.onResume();
        }
        nh0.a aVar2 = this.d;
        if (aVar2 != null) {
            aVar2.j();
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        fg0.a aVar = this.h;
        if (aVar != null) {
            aVar.onSaveInstanceState(bundle);
        }
    }

    public void onStart() {
        super.onStart();
        RecognizerRunnerView recognizerRunnerView = this.a;
        if (recognizerRunnerView != null) {
            recognizerRunnerView.start();
        }
        fg0.a aVar = this.h;
        if (aVar != null) {
            aVar.onStart();
        }
    }

    public void onStop() {
        super.onStop();
        RecognizerRunnerView recognizerRunnerView = this.a;
        if (recognizerRunnerView != null) {
            recognizerRunnerView.stop();
        }
        fg0.a aVar = this.h;
        if (aVar != null) {
            aVar.onStop();
        }
    }

    public void p0(fg0.a aVar) {
        this.h = aVar;
    }

    public void q0(com.microblink.blinkcard.view.a aVar) {
        this.g = aVar;
    }

    public void r0(int i) {
        this.i = i;
    }
}
