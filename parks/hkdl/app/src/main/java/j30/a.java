package j30;

import android.hardware.Camera;
import android.os.Handler;
import android.os.Message;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Instrumented
public final class a {
    private static final Collection<String> FOCUS_MODES_CALLING_AF;
    private static final String TAG = "a";
    private int MESSAGE_FOCUS = 1;
    private final Camera.AutoFocusCallback autoFocusCallback;
    private final Camera camera;
    private final Handler.Callback focusHandlerCallback;
    private boolean focusing;
    private Handler handler;
    private boolean stopped;
    private final boolean useAutoFocus;

    /* JADX INFO: renamed from: j30.a$a, reason: collision with other inner class name */
    class C0049a implements Handler.Callback {
        C0049a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != a.this.MESSAGE_FOCUS) {
                return false;
            }
            a.this.h();
            return true;
        }
    }

    class b implements Camera.AutoFocusCallback {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            a.this.focusing = false;
            a.this.f();
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean z, Camera camera) {
            a.this.handler.post(new Runnable() { // from class: j30.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b();
                }
            });
        }
    }

    static {
        ArrayList arrayList = new ArrayList(2);
        FOCUS_MODES_CALLING_AF = arrayList;
        arrayList.add("auto");
        arrayList.add("macro");
    }

    public a(Camera camera, i iVar) {
        C0049a c0049a = new C0049a();
        this.focusHandlerCallback = c0049a;
        this.autoFocusCallback = new b();
        this.handler = new Handler(c0049a);
        this.camera = camera;
        String focusMode = camera.getParameters().getFocusMode();
        boolean z = iVar.c() && FOCUS_MODES_CALLING_AF.contains(focusMode);
        this.useAutoFocus = z;
        LogInstrumentation.i(TAG, "Current focus mode '" + focusMode + "'; use auto focus? " + z);
        i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void f() {
        if (!this.stopped && !this.handler.hasMessages(this.MESSAGE_FOCUS)) {
            Handler handler = this.handler;
            handler.sendMessageDelayed(handler.obtainMessage(this.MESSAGE_FOCUS), 2000L);
        }
    }

    private void g() {
        this.handler.removeMessages(this.MESSAGE_FOCUS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (!this.useAutoFocus || this.stopped || this.focusing) {
            return;
        }
        try {
            this.camera.autoFocus(this.autoFocusCallback);
            this.focusing = true;
        } catch (RuntimeException e) {
            LogInstrumentation.w(TAG, "Unexpected exception while focusing", e);
            f();
        }
    }

    public void i() {
        this.stopped = false;
        h();
    }

    public void j() {
        this.stopped = true;
        this.focusing = false;
        g();
        if (this.useAutoFocus) {
            try {
                this.camera.cancelAutoFocus();
            } catch (RuntimeException e) {
                LogInstrumentation.w(TAG, "Unexpected exception while cancelling focusing", e);
            }
        }
    }
}
