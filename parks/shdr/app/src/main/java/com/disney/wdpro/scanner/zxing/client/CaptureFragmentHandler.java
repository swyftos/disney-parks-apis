package com.disney.wdpro.scanner.zxing.client;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.disney.wdpro.scanner.zxing.client.camera.CameraManager;
import com.disney.wdpro.scanner.zxing.client.interfaces.Controller;
import com.disney.wdpro.scanner.zxing.client.interfaces.ErrorHandler;
import com.disney.wdpro.smed_ui.utils.HarmonyConstantsKt;
import com.google.zxing.DecodeHintType;
import com.google.zxing.Result;
import com.google.zxing.client.android.R$id;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CaptureFragmentHandler extends Handler {
    private static final String TAG = "CaptureFragmentHandler";
    private final CameraManager cameraManager;
    private final Controller captureFragment;
    private final DecodeThread decodeThread;
    private final ErrorHandler errorHandler;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private State state = State.NOT_STARTED;

    private enum State {
        NOT_STARTED,
        PREVIEW,
        PAUSED,
        SUCCESS,
        DONE
    }

    CaptureFragmentHandler(Controller controller, ErrorHandler errorHandler, Map<DecodeHintType, ?> map, CameraManager cameraManager) {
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
                this.cameraManager.requestPreviewFrame(this.decodeThread.getHandler(), R$id.decode);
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
        NBSRunnableInstrumentation.preRunMethod(this);
        int i = message.what;
        if (i == R$id.resume_preview) {
            resumePreviewAndDecoding();
        } else if (i == R$id.pause_preview) {
            pauseDecoding();
        } else if (i == R$id.restart_preview) {
            restartPreviewAndDecode();
        } else {
            Bitmap bitmapCopy = null;
            if (i == R$id.decode_succeeded) {
                this.state = State.SUCCESS;
                Bundle data = message.getData();
                if (data != null) {
                    byte[] byteArray = data.getByteArray(DecodeThread.BARCODE_BITMAP);
                    bitmapCopy = byteArray != null ? NBSBitmapFactoryInstrumentation.decodeByteArray(byteArray, 0, byteArray.length, null).copy(Bitmap.Config.ARGB_8888, true) : null;
                    f = data.getFloat(DecodeThread.BARCODE_SCALED_FACTOR);
                } else {
                    f = 1.0f;
                }
                this.captureFragment.handleDecode((Result) message.obj, bitmapCopy, f);
            } else if (i == R$id.decode_failed && this.state != State.PAUSED) {
                this.state = State.PREVIEW;
                this.cameraManager.requestPreviewFrame(this.decodeThread.getHandler(), R$id.decode);
            } else if (i == R$id.bug) {
                Bundle data2 = message.getData();
                Throwable th = data2 != null ? (Throwable) data2.getSerializable(HarmonyConstantsKt.LUCKY_DRAW_STATUS_EXCEPTION) : null;
                if (th == null) {
                    th = new Throwable("Unknown Error!");
                }
                this.errorHandler.reportUnknownError(th);
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    public void quitSynchronously() {
        Handler handlerForQuiting;
        this.state = State.DONE;
        try {
            this.cameraManager.stopPreview();
            handlerForQuiting = this.decodeThread.getHandlerForQuiting();
            if (handlerForQuiting != null) {
                Message messageObtain = Message.obtain(handlerForQuiting, R$id.quit);
            }
        } catch (Exception e) {
            this.errorHandler.reportCameraHardwareError(e);
            handlerForQuiting = this.decodeThread.getHandlerForQuiting();
            if (handlerForQuiting != null) {
            }
        } finally {
            Handler handlerForQuiting2 = this.decodeThread.getHandlerForQuiting();
            if (handlerForQuiting2 != null) {
                Message.obtain(handlerForQuiting2, R$id.quit).sendToTarget();
            }
            removeMessages(R$id.decode_succeeded);
            removeMessages(R$id.decode_failed);
            removeMessages(R$id.decode);
            removeMessages(R$id.resume_preview);
            removeMessages(R$id.pause_preview);
            removeMessages(R$id.restart_preview);
        }
    }
}
