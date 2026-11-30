package com.disney.wdpro.sag.scanner.decoder;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.scanner.camera.CameraManager;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.zxing.r;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u001bB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/sag/scanner/decoder/DecoderActivityHandler;", "Landroid/os/Handler;", "Lcom/disney/wdpro/sag/scanner/decoder/DecoderActivity;", "activity", "", "Lcom/google/zxing/a;", "decodeFormats", "Lcom/disney/wdpro/sag/scanner/camera/CameraManager;", "cameraManager", "<init>", "(Lcom/disney/wdpro/sag/scanner/decoder/DecoderActivity;Ljava/util/Collection;Lcom/disney/wdpro/sag/scanner/camera/CameraManager;)V", "", "restartPreviewAndDecode", "()V", "Landroid/os/Message;", "message", "handleMessage", "(Landroid/os/Message;)V", "quitSynchronously", "Lcom/disney/wdpro/sag/scanner/decoder/DecoderActivity;", "Lcom/disney/wdpro/sag/scanner/camera/CameraManager;", "Lcom/disney/wdpro/sag/scanner/decoder/DecodeThread;", "decodeThread", "Lcom/disney/wdpro/sag/scanner/decoder/DecodeThread;", "Lcom/disney/wdpro/sag/scanner/decoder/DecoderActivityHandler$State;", "state", "Lcom/disney/wdpro/sag/scanner/decoder/DecoderActivityHandler$State;", "Companion", "State", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class DecoderActivityHandler extends Handler {
    private static final long DELAY_TO_RESTART_PREVIEW_AND_DECODE = 3000;
    private static final long TIME_IN_MILLIS_TO_JOIN_THREAD = 500;

    @NotNull
    private final DecoderActivity activity;

    @NotNull
    private final CameraManager cameraManager;

    @NotNull
    private final DecodeThread decodeThread;

    @NotNull
    private State state;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/sag/scanner/decoder/DecoderActivityHandler$State;", "", "<init>", "(Ljava/lang/String;I)V", "PREVIEW", "SUCCESS", "DONE", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    private enum State {
        PREVIEW,
        SUCCESS,
        DONE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }
    }

    public DecoderActivityHandler(@NotNull DecoderActivity decoderActivity, @Nullable Collection<? extends com.google.zxing.a> collection, @NotNull CameraManager cameraManager) {
        Intrinsics.checkNotNullParameter(decoderActivity, "activity");
        Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
        this.activity = decoderActivity;
        this.cameraManager = cameraManager;
        DecodeThread decodeThread = new DecodeThread(decoderActivity, collection);
        this.decodeThread = decodeThread;
        decodeThread.start();
        this.state = State.SUCCESS;
        cameraManager.startPreview();
        restartPreviewAndDecode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void restartPreviewAndDecode() {
        if (this.state == State.SUCCESS) {
            this.state = State.PREVIEW;
            this.cameraManager.requestPreviewFrame(this.decodeThread.getHandler(), R.id.decode);
            this.cameraManager.requestAutoFocus(this, R.id.auto_focus);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Handler
    public void handleMessage(@NotNull Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        int i = message.what;
        if (i == R.id.auto_focus) {
            if (this.state == State.PREVIEW) {
                this.cameraManager.requestAutoFocus(this, R.id.auto_focus);
                return;
            }
            return;
        }
        if (i == R.id.restart_preview) {
            restartPreviewAndDecode();
            return;
        }
        if (i == R.id.decode_succeeded) {
            this.state = State.SUCCESS;
            Bundle data = message.getData();
            Parcelable parcelable = data != null ? data.getParcelable("barcode_bitmap") : null;
            DecoderActivity decoderActivity = this.activity;
            Object obj = message.obj;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.google.zxing.Result");
            decoderActivity.handleDecode((r) obj, (Bitmap) parcelable);
            new Handler().postDelayed(new Runnable() { // from class: com.disney.wdpro.sag.scanner.decoder.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.restartPreviewAndDecode();
                }
            }, 3000L);
            return;
        }
        if (i == R.id.decode_failed) {
            this.state = State.PREVIEW;
            this.cameraManager.requestPreviewFrame(this.decodeThread.getHandler(), R.id.decode);
        } else if (i == R.id.return_scan_result) {
            DecoderActivity decoderActivity2 = this.activity;
            Activity activity = decoderActivity2 instanceof Activity ? (Activity) decoderActivity2 : null;
            if (activity != null) {
                Object obj2 = message.obj;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.content.Intent");
                activity.setResult(-1, (Intent) obj2);
                activity.finish();
            }
        }
    }

    public final void quitSynchronously() {
        this.state = State.DONE;
        this.cameraManager.stopPreview();
        Message.obtain(this.decodeThread.getHandler(), R.id.quit).sendToTarget();
        try {
            this.decodeThread.join(500L);
        } catch (InterruptedException e) {
            e.getMessage();
        }
        removeMessages(R.id.decode_succeeded);
        removeMessages(R.id.decode_failed);
    }
}
