package com.assaabloy.mobilekeys.api.ble;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.util.TwistAndGoListener;
import com.assaabloy.mobilekeys.api.util.TwistAndGoListenerCallback;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public class TwistAndGoOpeningTrigger extends ManualOpeningTrigger implements TwistAndGoListenerCallback {
    private static final Log4KeysLogger LOGGER;
    private final TwistAndGoListener twistAndGoListener;

    static {
        Intrinsics.checkNotNullParameter(TwistAndGoOpeningTrigger.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {TwistAndGoOpeningTrigger.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 705, 42 - View.combineMeasuredStates(0, 0), (char) (4771 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), -1006623861, false, "b", new Class[]{Class.class});
            }
            LOGGER = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public TwistAndGoOpeningTrigger(Context context) {
        this.twistAndGoListener = new TwistAndGoListener(this, context.getApplicationContext());
    }

    private void openClosestReader() {
        if (getBleScanner() != null && isCreated() && isStarted()) {
            Reader closestReader = getClosestReader();
            if (closestReader == null || !closestReader.isInMotionRange()) {
                connectionListener().onReaderConnectionFailed(closestReader, OpeningType.MOTION, OpeningStatus.OUT_OF_RANGE);
                return;
            }
            OpeningType openingType = OpeningType.MOTION;
            if (closestReader.supportsOpeningType(openingType)) {
                openReader(closestReader, openingType);
            } else {
                connectionListener().onReaderConnectionFailed(closestReader, openingType, OpeningStatus.MOTION_NOT_SUPPORTED);
            }
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public void onDestroy() {
        this.twistAndGoListener.unRegisterListener();
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public void onNoReadersInRange() {
        this.twistAndGoListener.unRegisterListener();
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public void onReadersInRange() {
        this.twistAndGoListener.registerListener();
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public OpeningTriggerAction onScanReceived(Reader reader) {
        this.twistAndGoListener.registerListener();
        return super.onScanReceived(reader);
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public void onStart() {
        if (listReaders().isEmpty()) {
            return;
        }
        this.twistAndGoListener.registerListener();
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public void onStop() {
        this.twistAndGoListener.unRegisterListener();
    }

    @Override // com.assaabloy.mobilekeys.api.util.TwistAndGoListenerCallback
    public void onTwistAndGoDetected() {
        LOGGER.debug("Twist and Go detected");
        openClosestReader();
    }
}
