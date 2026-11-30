package z60;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Instrumented
final class d extends Thread {
    private final c70.a captureFragment;
    private Handler handler;
    private final CountDownLatch handlerInitLatch = new CountDownLatch(1);
    private final Map<vd0.e, Object> hints;

    d(c70.a aVar, Map<vd0.e, ?> map) {
        this.captureFragment = aVar;
        Bundle arguments = aVar.getArguments();
        EnumMap enumMap = new EnumMap(vd0.e.class);
        this.hints = enumMap;
        if (map != null) {
            enumMap.putAll(map);
        }
        EnumSet enumSetNoneOf = EnumSet.noneOf(vd0.a.class);
        if (arguments.getBoolean("preferences_decode_1D_product", false)) {
            enumSetNoneOf.addAll(d70.c.PRODUCT_FORMATS);
        }
        if (arguments.getBoolean("preferences_decode_1D_industrial", false)) {
            enumSetNoneOf.addAll(d70.c.INDUSTRIAL_FORMATS);
        }
        if (arguments.getBoolean("preferences_decode_QR", false)) {
            enumSetNoneOf.addAll(d70.c.QR_CODE_FORMATS);
        }
        if (arguments.getBoolean("preferences_decode_Data_Matrix", false)) {
            enumSetNoneOf.addAll(d70.c.DATA_MATRIX_FORMATS);
        }
        if (arguments.getBoolean("preferences_decode_Aztec", false)) {
            enumSetNoneOf.addAll(d70.c.AZTEC_FORMATS);
        }
        if (arguments.getBoolean("preferences_decode_PDF417", true)) {
            enumSetNoneOf.addAll(d70.c.PDF417_FORMATS);
        }
        enumMap.put(vd0.e.POSSIBLE_FORMATS, enumSetNoneOf);
        String string = arguments.getString("characterSet");
        if (string != null) {
            enumMap.put(vd0.e.CHARACTER_SET, string);
        }
        LogInstrumentation.i("DecodeThread", "Hints: " + enumMap);
    }

    Handler a() {
        try {
            this.handlerInitLatch.await();
        } catch (InterruptedException unused) {
        }
        return this.handler;
    }

    Handler b() {
        return this.handler;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Looper.prepare();
        this.handler = new c(this.captureFragment, this.hints);
        this.handlerInitLatch.countDown();
        Looper.loop();
    }
}
