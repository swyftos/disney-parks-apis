package rf0;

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
import com.coroutines.MMEConstants;
import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import sf0.h;
import zg0.e;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Instrumented
public final class b extends Fragment implements TraceFieldInterface {
    private RecognizerRunnerView a;
    private RecognizerBundle b;
    private h c;
    private zg0.a d;
    private FrameLayout e;
    private com.microblink.blinkcard.view.a g;
    private rf0.a h;
    public Trace m;
    private View f = null;
    private int i = ug0.a.e;
    private final ch0.d j = new a();
    private final com.microblink.blinkcard.view.b k = new C0070b();
    private final ch0.b l = new c();

    public class a implements ch0.d {
        a() {
        }

        @Override // ch0.d
        public void c(tg0.b bVar) {
            b.this.c.c(bVar);
        }

        @Override // ch0.d
        public void d(Throwable th) {
            b.this.c.d(th);
        }
    }

    /* JADX INFO: renamed from: rf0.b$b, reason: collision with other inner class name */
    public class C0070b implements com.microblink.blinkcard.view.b {

        /* JADX INFO: renamed from: rf0.b$b$a */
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

        C0070b() {
        }

        @Override // fg0.b
        public void a() {
            if (b.this.g != null) {
                b.this.g.a();
            }
        }

        @Override // fg0.b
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

        @Override // fg0.b
        public void e(Rect[] rectArr) {
            if (b.this.g != null) {
                b.this.g.e(rectArr);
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

    public class c implements ch0.b {
        c() {
        }

        @Override // ch0.b
        public void a(tg0.b bVar) {
            b.this.c.a(bVar);
        }
    }

    public interface d {
        h U0();
    }

    private void u2(Context context) {
        try {
            this.a = new RecognizerRunnerView(context);
        } catch (bh0.b unused) {
            getActivity().setRequestedOrientation(0);
            getActivity().recreate();
            this.a = null;
        } catch (NullPointerException e) {
            e.printStackTrace();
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
            h hVarU0 = dVar.U0();
            this.c = hVarU0;
            hVarU0.e(this, activity);
            return;
        }
        if (getParentFragment() != null) {
            str = " or " + getParentFragment().toString();
        } else {
            str = MMEConstants.EMPTY;
        }
        throw new ClassCastException(activity.toString() + str + " must implement ScanningOverlayBinder interface!");
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        RecognizerRunnerView recognizerRunnerView = this.a;
        if (recognizerRunnerView != null) {
            recognizerRunnerView.j(configuration);
        }
        rf0.a aVar = this.h;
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
        jg0.a.a(getResources());
        super.onCreate(bundle);
        e.g(this, "onCreate: {}", this);
        e.a(this, "My instance is: {}", b.class.getName());
        rf0.a aVar = this.h;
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
        this.d = new zg0.a(this);
        u2(layoutInflater.getContext());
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
        if (recognizerBundle.m().length == 0) {
            IllegalStateException illegalStateException = new IllegalStateException("You must set at least one Recognizer object into RecognizerBundle which is set to RecognizerRunnerView in onRecognizerRunnerViewCreated callback");
            TraceMachine.exitMethod();
            throw illegalStateException;
        }
        for (Recognizer<Recognizer.Result> recognizer : this.b.m()) {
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
        rf0.a aVar = this.h;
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
        rf0.a aVar = this.h;
        if (aVar != null) {
            aVar.onPause();
        }
    }

    @TargetApi(23)
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.d.i(i, strArr, iArr);
    }

    public void onResume() {
        jg0.a.a(getResources());
        super.onResume();
        RecognizerRunnerView recognizerRunnerView = this.a;
        if (recognizerRunnerView != null) {
            recognizerRunnerView.resume();
            View view = this.f;
            if (view != null) {
                view.setVisibility(0);
            }
        }
        rf0.a aVar = this.h;
        if (aVar != null) {
            aVar.onResume();
        }
        zg0.a aVar2 = this.d;
        if (aVar2 != null) {
            aVar2.j();
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        rf0.a aVar = this.h;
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
        rf0.a aVar = this.h;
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
        rf0.a aVar = this.h;
        if (aVar != null) {
            aVar.onStop();
        }
    }

    public RecognizerRunnerView r2() {
        return this.a;
    }

    public void v2(rf0.a aVar) {
        this.h = aVar;
    }

    public void w2(com.microblink.blinkcard.view.a aVar) {
        this.g = aVar;
    }

    public void x2(int i) {
        this.i = i;
    }
}
