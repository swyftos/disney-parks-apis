package com.assaabloy.mobilekeys.api.network;

import android.app.Activity;
import android.content.Context;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.os.Process;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.R;
import com.assaabloy.mobilekeys.api.ReaderConnectionController;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.mobilekeys.api.internal.o;
import com.assaabloy.mobilekeys.common.c.e.g;
import com.assaabloy.mobilekeys.common.c.e.h;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Random;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public final class NfcTagNetworkReaderActivity extends Activity implements TraceFieldInterface {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static boolean enabled;

    @NotNull
    private final Log4KeysLogger LOGGER;
    public Trace _nr_trace;

    public static final class Companion {
        private Companion() {
        }

        public final boolean getEnabled() {
            return NfcTagNetworkReaderActivity.enabled;
        }

        public final void setEnabled(boolean z) {
            NfcTagNetworkReaderActivity.enabled = z;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public NfcTagNetworkReaderActivity() throws Throwable {
        try {
            Object[] objArr = {NfcTagNetworkReaderActivity.class};
            Object objE = e.e(1650727570);
            this.LOGGER = (Log4KeysLogger) ((Method) (objE == null ? e.a(704 - (ViewConfiguration.getTapTimeout() >> 16), 42 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) (4770 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    protected final void onCreate(@Nullable Bundle bundle) {
        TraceMachine.startTracing("NfcTagNetworkReaderActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "NfcTagNetworkReaderActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "NfcTagNetworkReaderActivity#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        openReader$mobilekeys_android_sdk_release();
        TraceMachine.exitMethod();
    }

    @Override // android.app.Activity
    protected final void onPause() {
        super.onPause();
    }

    @Override // android.app.Activity
    protected final void onResume() {
        super.onResume();
    }

    @Override // android.app.Activity
    public final void onStart() {
        ApplicationStateMonitor.getInstance().activityStarted();
        super.onStart();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }

    public final void openReader$mobilekeys_android_sdk_release() {
        try {
            ReaderConnectionController readerConnectionController = MobileKeysApi.getInstance().getReaderConnectionController();
            Intrinsics.checkNotNull(readerConnectionController, ResidentOffersDataFactory.EMPTY_STRING);
            int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
            int iNextInt = new Random().nextInt();
            openReader$mobilekeys_android_sdk_release((NetworkReaderController) o.a(startElapsedRealtime, -400159443, 400159444, iNextInt, new Random().nextInt(1613000465), new Object[]{(o) readerConnectionController}, new Random().nextInt(1126941835)));
        } catch (IllegalStateException e) {
            this.LOGGER.error("Couldn't open network reader", (Throwable) e);
        } finally {
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onCreate(@Nullable Bundle bundle, @Nullable PersistableBundle persistableBundle) {
        super.onCreate(bundle, persistableBundle);
        openReader$mobilekeys_android_sdk_release();
    }

    public final void openReader$mobilekeys_android_sdk_release(@NotNull NetworkReaderController networkReaderController) {
        Intrinsics.checkNotNullParameter(networkReaderController, ResidentOffersDataFactory.EMPTY_STRING);
        if (enabled && g.b(this)) {
            if (getIntent() == null) {
                Log4KeysLogger log4KeysLogger = this.LOGGER;
                StringBuilder sb = new StringBuilder();
                sb.append(h.e(this));
                sb.append(" created with no intent. Ignoring.");
                log4KeysLogger.warn(sb.toString());
                return;
            }
            if (!Intrinsics.areEqual("android.nfc.action.NDEF_DISCOVERED", getIntent().getAction())) {
                this.LOGGER.warn("Intent not from NDEF tag. Ignoring.");
                return;
            }
            Uri data = getIntent().getData();
            if (!Intrinsics.areEqual(data != null ? data.getScheme() : null, getString(R.string.networkreaderscheme))) {
                this.LOGGER.warn("URI on NDEF tag not using the correct scheme (seosnetworkreader). Ignoring.");
                return;
            }
            Uri data2 = getIntent().getData();
            if (data2 == null || data2.getPort() != -1) {
                networkReaderController.openNetworkReader(getIntent().getData());
            } else {
                this.LOGGER.warn("Port not specified in URI on NDEF tag. Ignoring.");
            }
        }
    }
}
