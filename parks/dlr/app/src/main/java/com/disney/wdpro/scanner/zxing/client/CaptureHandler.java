package com.disney.wdpro.scanner.zxing.client;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.scanner.zxing.client.camera.CameraManager;
import com.disney.wdpro.scanner.zxing.client.interfaces.Controller;
import com.disney.wdpro.scanner.zxing.client.interfaces.ErrorHandler;
import com.disney.wdpro.scanner.zxing.client.utils.Constants;
import com.google.zxing.e;
import com.google.zxing.r;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import fd0.c;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 '2\u00020\u0001:\u0002('B5\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0002\b\u0003\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u000fJ\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J\r\u0010\u0018\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR(\u0010\u001f\u001a\u00020\u001e8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u001f\u0010 \u0012\u0004\b%\u0010\u000f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010&¨\u0006)"}, d2 = {"Lcom/disney/wdpro/scanner/zxing/client/CaptureHandler;", "Landroid/os/Handler;", "Lcom/disney/wdpro/scanner/zxing/client/interfaces/Controller;", "controller", "Lcom/disney/wdpro/scanner/zxing/client/interfaces/ErrorHandler;", "errorHandler", "", "Lcom/google/zxing/e;", "baseHints", "Lcom/disney/wdpro/scanner/zxing/client/camera/CameraManager;", "cameraManager", "<init>", "(Lcom/disney/wdpro/scanner/zxing/client/interfaces/Controller;Lcom/disney/wdpro/scanner/zxing/client/interfaces/ErrorHandler;Ljava/util/Map;Lcom/disney/wdpro/scanner/zxing/client/camera/CameraManager;)V", "", "resumePreviewAndDecoding", "()V", "pauseDecoding", "Landroid/os/Message;", "message", "handleDecodeMessage", "(Landroid/os/Message;)V", "handleErrorMessage", "restartPreviewAndDecode", "handleMessage", "quitSynchronously", "Lcom/disney/wdpro/scanner/zxing/client/interfaces/Controller;", "Lcom/disney/wdpro/scanner/zxing/client/interfaces/ErrorHandler;", "Lcom/disney/wdpro/scanner/zxing/client/DecodeThread;", "decodeThread", "Lcom/disney/wdpro/scanner/zxing/client/DecodeThread;", "Lcom/disney/wdpro/scanner/zxing/client/CaptureHandler$State;", "state", "Lcom/disney/wdpro/scanner/zxing/client/CaptureHandler$State;", "getState$profile_qr_core_release", "()Lcom/disney/wdpro/scanner/zxing/client/CaptureHandler$State;", "setState$profile_qr_core_release", "(Lcom/disney/wdpro/scanner/zxing/client/CaptureHandler$State;)V", "getState$profile_qr_core_release$annotations", "Lcom/disney/wdpro/scanner/zxing/client/camera/CameraManager;", "Companion", "State", "profile-qr-core_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@Instrumented
public final class CaptureHandler extends Handler {
    private static final String TAG = CaptureFragmentHandler.class.getSimpleName();

    @NotNull
    private final CameraManager cameraManager;

    @NotNull
    private final Controller controller;

    @NotNull
    private final DecodeThread decodeThread;

    @NotNull
    private final ErrorHandler errorHandler;

    @NotNull
    private State state;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0081\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/scanner/zxing/client/CaptureHandler$State;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_STARTED", "PREVIEW", "PAUSED", "SUCCESS", "DONE", "profile-qr-core_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum State {
        NOT_STARTED,
        PREVIEW,
        PAUSED,
        SUCCESS,
        DONE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }
    }

    public CaptureHandler(@NotNull Controller controller, @NotNull ErrorHandler errorHandler, @Nullable Map<e, ?> map, @NotNull CameraManager cameraManager) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(errorHandler, "errorHandler");
        Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
        this.controller = controller;
        this.errorHandler = errorHandler;
        this.decodeThread = new DecodeThread(controller, map);
        this.state = State.NOT_STARTED;
        this.cameraManager = cameraManager;
    }

    public static /* synthetic */ void getState$profile_qr_core_release$annotations() {
    }

    private final void handleDecodeMessage(Message message) {
        float f;
        this.state = State.SUCCESS;
        Bundle data = message.getData();
        Bitmap bitmapCopy = null;
        if (data != null) {
            byte[] byteArray = data.getByteArray("barcode_bitmap");
            bitmapCopy = byteArray != null ? BitmapFactoryInstrumentation.decodeByteArray(byteArray, 0, byteArray.length, (BitmapFactory.Options) null).copy(Bitmap.Config.ARGB_8888, true) : null;
            f = data.getFloat(DecodeThread.BARCODE_SCALED_FACTOR);
        } else {
            f = 1.0f;
        }
        Controller controller = this.controller;
        Object obj = message.obj;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.google.zxing.Result");
        controller.handleDecode((r) obj, bitmapCopy, f);
    }

    private final void handleErrorMessage(Message message) {
        Bundle data = message.getData();
        Throwable th = data != null ? (Throwable) data.getSerializable(Constants.EXCEPTION) : null;
        if (th == null) {
            th = new Throwable("Unknown Error!");
        }
        this.errorHandler.reportUnknownError(th);
    }

    private final synchronized void pauseDecoding() {
        try {
            State state = this.state;
            if (state == State.PREVIEW || state == State.SUCCESS) {
                this.state = State.PAUSED;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized void restartPreviewAndDecode() {
        try {
            State state = this.state;
            if (state == State.SUCCESS || state == State.PAUSED) {
                this.state = State.PREVIEW;
                this.cameraManager.requestPreviewFrame(this.decodeThread.getHandler(), c.b);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized void resumePreviewAndDecoding() {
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

    @NotNull
    /* JADX INFO: renamed from: getState$profile_qr_core_release, reason: from getter */
    public final State getState() {
        return this.state;
    }

    @Override // android.os.Handler
    public void handleMessage(@NotNull Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        int i = message.what;
        if (i == c.i) {
            resumePreviewAndDecoding();
            return;
        }
        if (i == c.e) {
            pauseDecoding();
            return;
        }
        if (i == c.h) {
            restartPreviewAndDecode();
            return;
        }
        if (i == c.d) {
            handleDecodeMessage(message);
            return;
        }
        if (i == c.c && this.state != State.PAUSED) {
            this.state = State.PREVIEW;
            this.cameraManager.requestPreviewFrame(this.decodeThread.getHandler(), c.b);
        } else if (i == c.a) {
            handleErrorMessage(message);
        }
    }

    public final void quitSynchronously() {
        Handler handlerForQuiting;
        this.state = State.DONE;
        try {
            this.cameraManager.stopPreview();
            handlerForQuiting = this.decodeThread.getHandlerForQuiting();
            if (handlerForQuiting != null) {
                Message messageObtain = Message.obtain(handlerForQuiting, c.g);
            }
        } catch (Exception e) {
            this.errorHandler.reportCameraHardwareError(e);
            handlerForQuiting = this.decodeThread.getHandlerForQuiting();
            if (handlerForQuiting != null) {
            }
        } finally {
            Handler handlerForQuiting2 = this.decodeThread.getHandlerForQuiting();
            if (handlerForQuiting2 != null) {
                Message.obtain(handlerForQuiting2, c.g).sendToTarget();
            }
            removeMessages(c.d);
            removeMessages(c.c);
            removeMessages(c.b);
            removeMessages(c.i);
            removeMessages(c.e);
            removeMessages(c.h);
        }
    }

    public final void setState$profile_qr_core_release(@NotNull State state) {
        Intrinsics.checkNotNullParameter(state, "<set-?>");
        this.state = state;
    }
}
