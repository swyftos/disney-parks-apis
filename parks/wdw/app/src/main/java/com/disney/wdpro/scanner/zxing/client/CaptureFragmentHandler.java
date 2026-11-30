package com.disney.wdpro.scanner.zxing.client;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.disney.wdpro.scanner.zxing.client.camera.CameraManager;
import com.disney.wdpro.scanner.zxing.client.interfaces.Controller;
import com.disney.wdpro.scanner.zxing.client.interfaces.ErrorHandler;
import com.disney.wdpro.scanner.zxing.client.utils.Constants;
import com.google.zxing.e;
import com.google.zxing.r;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Map;
import ne0.c;

/* JADX INFO: loaded from: classes27.dex */
@Instrumented
public final class CaptureFragmentHandler extends Handler {
    private static final String TAG = "CaptureFragmentHandler";
    private final CameraManager cameraManager;
    private final Controller captureFragment;
    private final DecodeThread decodeThread;
    private final ErrorHandler errorHandler;
    private State state = State.NOT_STARTED;

    private enum State {
        NOT_STARTED,
        PREVIEW,
        PAUSED,
        SUCCESS,
        DONE
    }

    CaptureFragmentHandler(Controller controller, ErrorHandler errorHandler, Map<e, ?> map, CameraManager cameraManager) {
        this.captureFragment = controller;
        this.errorHandler = errorHandler;
        this.decodeThread = new DecodeThread(controller, map);
        this.cameraManager = cameraManager;
    }

    private synchronized void pauseDecoding() {
        try {
            State state = this.state;
            if (state == State.PREVIEW || state == State.SUCCESS) {
                this.state = State.PAUSED;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void restartPreviewAndDecode() {
        try {
            State state = this.state;
            if (state == State.SUCCESS || state == State.PAUSED) {
                this.state = State.PREVIEW;
                this.cameraManager.requestPreviewFrame(this.decodeThread.getHandler(), c.decode);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void resumePreviewAndDecoding() {
        if (this.state == State.NOT_STARTED) {
            this.decodeThread.start();
            try {
                this.cameraManager.startPreview();
            } catch (Exception e) {
                this.errorHandler.reportCameraHardwareError(e);
                return;
            }
        }
        this.state = State.SUCCESS;
        restartPreviewAndDecode();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.os.Handler
    public void handleMessage(Message message) {
        float f;
        int i = message.what;
        if (i == c.resume_preview) {
            resumePreviewAndDecoding();
            return;
        }
        if (i == c.pause_preview) {
            pauseDecoding();
            return;
        }
        if (i == c.restart_preview) {
            restartPreviewAndDecode();
            return;
        }
        Bitmap bitmapCopy = null;
        if (i == c.decode_succeeded) {
            this.state = State.SUCCESS;
            Bundle data = message.getData();
            if (data != null) {
                byte[] byteArray = data.getByteArray("barcode_bitmap");
                bitmapCopy = byteArray != null ? BitmapFactoryInstrumentation.decodeByteArray(byteArray, 0, byteArray.length, (BitmapFactory.Options) null).copy(Bitmap.Config.ARGB_8888, true) : null;
                f = data.getFloat(DecodeThread.BARCODE_SCALED_FACTOR);
            } else {
                f = 1.0f;
            }
            this.captureFragment.handleDecode((r) message.obj, bitmapCopy, f);
            return;
        }
        if (i == c.decode_failed && this.state != State.PAUSED) {
            this.state = State.PREVIEW;
            this.cameraManager.requestPreviewFrame(this.decodeThread.getHandler(), c.decode);
        } else if (i == c.bug) {
            Bundle data2 = message.getData();
            Throwable th = data2 != null ? (Throwable) data2.getSerializable(Constants.EXCEPTION) : null;
            if (th == null) {
                th = new Throwable("Unknown Error!");
            }
            this.errorHandler.reportUnknownError(th);
        }
    }

    public void quitSynchronously() {
        Handler handlerForQuiting;
        this.state = State.DONE;
        try {
            this.cameraManager.stopPreview();
            handlerForQuiting = this.decodeThread.getHandlerForQuiting();
            if (handlerForQuiting != null) {
                Message messageObtain = Message.obtain(handlerForQuiting, c.quit);
            }
        } catch (Exception e) {
            this.errorHandler.reportCameraHardwareError(e);
            handlerForQuiting = this.decodeThread.getHandlerForQuiting();
            if (handlerForQuiting != null) {
            }
        } finally {
            Handler handlerForQuiting2 = this.decodeThread.getHandlerForQuiting();
            if (handlerForQuiting2 != null) {
                Message.obtain(handlerForQuiting2, c.quit).sendToTarget();
            }
            removeMessages(c.decode_succeeded);
            removeMessages(c.decode_failed);
            removeMessages(c.decode);
            removeMessages(c.resume_preview);
            removeMessages(c.pause_preview);
            removeMessages(c.restart_preview);
        }
    }
}
