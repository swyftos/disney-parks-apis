package com.assaabloy.mobilekeys.api.network;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.PersistableBundle;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.R;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import νεββρλνλοϕγώγθθ.ήήςήήςς;
import νεββρλνλοϕγώγθθ.ήςήςήςς;
import νεββρλνλοϕγώγθθ.ααδααδδ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0014J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\r\u0010\u000b\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\fJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/assaabloy/mobilekeys/api/network/NfcTagNetworkReaderActivity;", "Landroid/app/Activity;", "()V", "LOGGER", "Lorg/slf4j/Logger;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "persistentState", "Landroid/os/PersistableBundle;", "openReader", "openReader$mobilekeys_android_sdk_release", "networkReaderController", "Lcom/assaabloy/mobilekeys/api/network/NetworkReaderController;", "Companion", "mobilekeys-android-sdk_release"}, k = 1, mv = {1, 1, OTResponseCode.MULTI_PROFILE_PROFILE_RENAMED_SUCCESSFULLY})
public final class NfcTagNetworkReaderActivity extends Activity implements TraceFieldInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static boolean enabled;
    private final Logger LOGGER;
    public Trace _nr_trace;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/assaabloy/mobilekeys/api/network/NfcTagNetworkReaderActivity$Companion;", "", "()V", "enabled", "", "getEnabled", "()Z", "setEnabled", "(Z)V", "mobilekeys-android-sdk_release"}, k = 1, mv = {1, 1, OTResponseCode.MULTI_PROFILE_PROFILE_RENAMED_SUCCESSFULLY})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean getEnabled() {
            return NfcTagNetworkReaderActivity.enabled;
        }

        public final void setEnabled(boolean z) {
            NfcTagNetworkReaderActivity.enabled = z;
        }
    }

    public NfcTagNetworkReaderActivity() {
        Logger logger = LoggerFactory.getLogger(NfcTagNetworkReaderActivity.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.LOGGER = logger;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("NfcTagNetworkReaderActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "NfcTagNetworkReaderActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "NfcTagNetworkReaderActivity#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        openReader$mobilekeys_android_sdk_release();
        TraceMachine.exitMethod();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState, PersistableBundle persistentState) {
        super.onCreate(savedInstanceState, persistentState);
        openReader$mobilekeys_android_sdk_release();
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }

    public final void openReader$mobilekeys_android_sdk_release() {
        try {
            MobileKeysApi mobileKeysApi = MobileKeysApi.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(mobileKeysApi, "mobileKeysApi");
            ααδααδδ readerConnectionController = mobileKeysApi.getReaderConnectionController();
            if (readerConnectionController == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.assaabloy.mobilekeys.api.internal.ReaderConnectionControllerImpl");
            }
            openReader$mobilekeys_android_sdk_release(readerConnectionController.її045704570457її());
            finish();
        } catch (IllegalStateException unused) {
            finish();
        } catch (Throwable th) {
            finish();
            throw th;
        }
    }

    public final void openReader$mobilekeys_android_sdk_release(NetworkReaderController networkReaderController) {
        Intrinsics.checkParameterIsNotNull(networkReaderController, "networkReaderController");
        if (enabled && ήήςήήςς.Ѽ047CѼ047C047CѼѼ(this)) {
            if (getIntent() == null) {
                String str = ήςήςήςς.Ѽ047CѼ047C047C047CѼ(this) + " created with no intent. Ignoring.";
                return;
            }
            Intent intent = getIntent();
            Intrinsics.checkExpressionValueIsNotNull(intent, "intent");
            if (Intrinsics.areEqual("android.nfc.action.NDEF_DISCOVERED", intent.getAction())) {
                Intent intent2 = getIntent();
                Intrinsics.checkExpressionValueIsNotNull(intent2, "intent");
                Uri data = intent2.getData();
                if (Intrinsics.areEqual(data != null ? data.getScheme() : null, getString(R.string.networkreaderscheme))) {
                    Intent intent3 = getIntent();
                    Intrinsics.checkExpressionValueIsNotNull(intent3, "intent");
                    Uri data2 = intent3.getData();
                    if (data2 == null || data2.getPort() != -1) {
                        Intent intent4 = getIntent();
                        Intrinsics.checkExpressionValueIsNotNull(intent4, "intent");
                        networkReaderController.openNetworkReader(intent4.getData());
                    }
                }
            }
        }
    }
}
