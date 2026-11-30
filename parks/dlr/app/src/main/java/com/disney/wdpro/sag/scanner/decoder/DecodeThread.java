package com.disney.wdpro.sag.scanner.decoder;

import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.zxing.e;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR$\u0010\u0010\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u00158F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/sag/scanner/decoder/DecodeThread;", "Ljava/lang/Thread;", "Lcom/disney/wdpro/sag/scanner/decoder/DecoderActivity;", "activity", "", "Lcom/google/zxing/a;", "decodeFormats", "<init>", "(Lcom/disney/wdpro/sag/scanner/decoder/DecoderActivity;Ljava/util/Collection;)V", "", "run", "()V", "Lcom/disney/wdpro/sag/scanner/decoder/DecoderActivity;", "", "Lcom/google/zxing/e;", "", "hints", "Ljava/util/Map;", "Ljava/util/concurrent/CountDownLatch;", "handlerInitLatch", "Ljava/util/concurrent/CountDownLatch;", "Landroid/os/Handler;", "internalHandler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "handler", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class DecodeThread extends Thread {

    @NotNull
    public static final String BARCODE_BITMAP = "barcode_bitmap";

    @NotNull
    private final DecoderActivity activity;

    @NotNull
    private final CountDownLatch handlerInitLatch;

    @NotNull
    private final Map<e, Object> hints;

    @Nullable
    private Handler internalHandler;
    public static final int $stable = 8;

    public DecodeThread(@NotNull DecoderActivity decoderActivity, @Nullable Collection<? extends com.google.zxing.a> collection) {
        Object obj;
        Intrinsics.checkNotNullParameter(decoderActivity, "activity");
        this.activity = decoderActivity;
        this.handlerInitLatch = new CountDownLatch(1);
        EnumMap enumMap = new EnumMap(e.class);
        this.hints = enumMap;
        if (collection == null || collection.isEmpty()) {
            obj = collection;
            EnumSet enumSetNoneOf = EnumSet.noneOf(com.google.zxing.a.class);
            enumSetNoneOf.add(com.google.zxing.a.PDF_417);
            enumSetNoneOf.add(com.google.zxing.a.CODE_128);
            enumSetNoneOf.add(com.google.zxing.a.CODE_39);
            enumSetNoneOf.add(com.google.zxing.a.CODE_93);
            enumSetNoneOf.add(com.google.zxing.a.UPC_A);
            enumSetNoneOf.add(com.google.zxing.a.EAN_13);
            enumSetNoneOf.add(com.google.zxing.a.EAN_8);
            enumSetNoneOf.add(com.google.zxing.a.UPC_E);
            obj = enumSetNoneOf;
        }
        obj = collection;
        enumMap.put(e.POSSIBLE_FORMATS, obj);
        enumMap.put(e.TRY_HARDER, Boolean.TRUE);
    }

    @Nullable
    public final Handler getHandler() {
        try {
            this.handlerInitLatch.await();
        } catch (InterruptedException e) {
            e.getMessage();
        }
        return this.internalHandler;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Looper.prepare();
        this.internalHandler = new DecodeHandler(this.activity, this.hints);
        this.handlerInitLatch.countDown();
        Looper.loop();
    }
}
