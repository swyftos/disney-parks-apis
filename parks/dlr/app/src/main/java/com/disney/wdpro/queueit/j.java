package com.disney.wdpro.queueit;

import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.provider.Settings;
import android.text.TextUtils;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Instrumented
public class j {
    private static final int INITIAL_WAIT_RETRY_SEC = 1;
    private static final int MAX_RETRY_SEC = 10;
    private static final Pattern pattern = Pattern.compile("\\~rt_(.*?)\\~");
    private Handler _checkConnectionHandler;
    private Context _context;
    private final String _customerId;
    private int _deltaSec;
    private final String _eventOrAliasId;
    private final String _language;
    private final String _layoutName;
    private final k _queueITWaitingRoomProviderListener;
    private int _isOnlineRetry = 0;
    private c _checkConnectionRunner = new c(this);
    private final AtomicBoolean _requestInProgress = new AtomicBoolean(false);

    @Instrumented
    class a implements g {
        final /* synthetic */ String val$enqueueKey;
        final /* synthetic */ String val$enqueueToken;

        a(String str, String str2) {
            this.val$enqueueToken = str;
            this.val$enqueueKey = str2;
        }

        @Override // com.disney.wdpro.queueit.g
        public void a(String str, String str2, int i, String str3, String str4) {
            j.this.o(str, str2, i, str3, str4);
            j.this._requestInProgress.set(false);
        }

        @Override // com.disney.wdpro.queueit.g
        public void b(String str, int i) {
            LogInstrumentation.v("WaitingRoomProvider", String.format("Error: %s: %s", Integer.valueOf(i), str));
            if (i < 400 || i >= 500) {
                j.this.k(this.val$enqueueToken, this.val$enqueueKey);
            } else {
                j.this._queueITWaitingRoomProviderListener.a(String.format("Error %s (%s)", str, Integer.valueOf(i)), com.disney.wdpro.queueit.a.INVALID_RESPONSE);
                j.this._requestInProgress.set(false);
            }
        }
    }

    class b implements Runnable {
        final /* synthetic */ String val$enqueueKey;
        final /* synthetic */ String val$enqueueToken;

        b(String str, String str2) {
            this.val$enqueueToken = str;
            this.val$enqueueKey = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.r(this.val$enqueueToken, this.val$enqueueKey);
        }
    }

    public j(Activity activity, String str, String str2, String str3, String str4, k kVar) {
        v.b(activity);
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("customerId must have a value");
        }
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("eventOrAliasId must have a value");
        }
        this._context = activity;
        this._customerId = str;
        this._eventOrAliasId = str2;
        this._layoutName = str3;
        this._language = str4;
        this._queueITWaitingRoomProviderListener = kVar;
        this._deltaSec = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(String str, String str2) {
        if (this._deltaSec < 10) {
            new Handler().postDelayed(new b(str, str2), this._deltaSec * Constants.MILLIS_PER_SECOND);
            this._deltaSec *= 2;
        } else {
            this._deltaSec = 1;
            this._requestInProgress.set(false);
            this._queueITWaitingRoomProviderListener.a("Error! Queue is unavailable.", com.disney.wdpro.queueit.a.Queueit_NotAvailable);
        }
    }

    private static s l(String str) {
        if (str == null || str.isEmpty()) {
            return s.queue;
        }
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            String strGroup = matcher.group(0);
            return s.valueOf(strGroup.length() > 0 ? strGroup.replace("~rt_", "").replace("~", "") : "");
        }
        LogInstrumentation.e("QueueEngine", String.format("Waiting room status not found in the token: %s", str));
        return s.unknown;
    }

    private String n() {
        return Settings.Secure.getString(this._context.getContentResolver(), "android_id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(String str, String str2, int i, String str3, String str4) {
        this._queueITWaitingRoomProviderListener.b(new o(str4, str2, str3, i, (str4 == null || str4.isEmpty()) ? false : true, l(str4)));
        this._requestInProgress.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean p() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this._context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return true;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(String str, String str2) {
        r(str, str2);
        this._requestInProgress.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(String str, String str2) {
        new f(this._customerId, this._eventOrAliasId, n(), v.a(), m(), this._layoutName, this._language, str, str2, new a(str, str2)).h(this._context);
    }

    public String m() {
        return "Android-2.3.0";
    }

    public void s() throws i {
        if (this._requestInProgress.getAndSet(true)) {
            throw new i("Request is already in progress");
        }
        this._checkConnectionRunner = new c(this);
        this._checkConnectionHandler = new Handler();
        this._checkConnectionRunner.run();
    }

    private class c implements Runnable {
        private final String _enqueueKey;
        private final String _enqueueToken;

        public c(String str, String str2) {
            this._enqueueToken = str;
            this._enqueueKey = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (j.this.p()) {
                j.this.q(this._enqueueToken, this._enqueueKey);
                return;
            }
            j.this._isOnlineRetry++;
            if (j.this._isOnlineRetry <= 5) {
                j.this._checkConnectionHandler.postDelayed(this, 1000L);
            } else {
                j.this._queueITWaitingRoomProviderListener.a("No connection", com.disney.wdpro.queueit.a.NO_CONNECTION);
                j.this._requestInProgress.set(false);
            }
        }

        public c(j jVar) {
            this(null, null);
        }
    }
}
