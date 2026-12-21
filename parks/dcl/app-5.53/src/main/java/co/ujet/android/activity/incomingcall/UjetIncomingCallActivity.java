package co.ujet.android.activity.incomingcall;

import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Keep;
import androidx.core.content.ContextCompat;
import co.ujet.android.R;
import co.ujet.android.activity.incomingcall.IncomingCallPresenter.AnonymousClass2;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.request.CallUpdateRequest;
import co.ujet.android.app.ActivityHelper;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.menu.usecase.SaveSelectedMenu;
import co.ujet.android.clean.presentation.UjetBaseActivity;
import co.ujet.android.common.ui.CircleImageView;
import co.ujet.android.common.util.RecordingPermissionUtils;
import co.ujet.android.common.util.WebViewUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.constant.CallFailReason;
import co.ujet.android.data.constant.CallStatus;
import co.ujet.android.data.constant.IncomingCallState;
import co.ujet.android.internal.Injection;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.service.UjetCallService;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.textview.AutoResizeTextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class UjetIncomingCallActivity extends UjetBaseActivity implements IncomingCallContract.View {
    public static final /* synthetic */ int p = 0;
    public IncomingCallPresenter g;
    public TextView h;
    public ImageButton i;
    public ImageButton j;
    public Ringtone k;
    public Vibrator l;
    public boolean m;
    public IncomingCallState n;
    public final BroadcastReceiver o = new BroadcastReceiver() { // from class: co.ujet.android.activity.incomingcall.UjetIncomingCallActivity.3
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            UjetIncomingCallActivity ujetIncomingCallActivity = UjetIncomingCallActivity.this;
            if (ujetIncomingCallActivity.m) {
                ujetIncomingCallActivity.k2();
                int intExtra = intent.getIntExtra("android.media.EXTRA_RINGER_MODE", -1);
                if (intExtra != -1) {
                    UjetIncomingCallActivity.this.r(intExtra);
                }
            }
        }
    };

    @Keep
    public UjetIncomingCallActivity() {
    }

    @Override // co.ujet.android.activity.incomingcall.IncomingCallContract.View
    public final void A(boolean z) {
        this.i.setEnabled(z);
        this.j.setEnabled(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.activity.incomingcall.IncomingCallContract.View
    public final void F() {
        this.i.setEnabled(false);
        this.j.setEnabled(false);
        k2();
        ActivityHelper.a(this);
        UjetScheduleTimePickerActivity.Companion.a(this, null);
    }

    @Override // co.ujet.android.activity.incomingcall.IncomingCallContract.View
    public final void I0() {
        this.h.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.activity.incomingcall.IncomingCallContract.View
    public final void J1() {
        Toast.makeText(getApplicationContext(), R.string.ujet_error_call_connect_fail_android, 1).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.activity.incomingcall.IncomingCallContract.View
    public final void a() {
        if (isFinishing()) {
            return;
        }
        k2();
        ActivityHelper.a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.activity.incomingcall.IncomingCallContract.View
    public final void b2() {
        AudioManager audioManager = (AudioManager) getSystemService("audio");
        if (audioManager == null) {
            return;
        }
        r(audioManager.getRingerMode());
    }

    @Override // co.ujet.android.activity.incomingcall.IncomingCallContract.View
    public final void e(String str) {
        this.h.setText(str);
        this.h.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.activity.incomingcall.IncomingCallContract.View
    public final void f2() {
        RecordingPermissionUtils.Companion.d(getApplicationContext());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void g2() {
        if (WebViewUtil.b(getApplicationContext())) {
            Logger.f("Web view is disabled", new Object[0]);
            WebViewUtil.a(getApplicationContext());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.clean.presentation.BaseView
    public final boolean isActive() {
        return (isFinishing() || isDestroyed()) ? false : true;
    }

    public final void k2() {
        Vibrator vibrator = this.l;
        if (vibrator != null) {
            vibrator.cancel();
            this.l = null;
        }
        Ringtone ringtone = this.k;
        if (ringtone != null) {
            ringtone.stop();
            this.k = null;
        }
        this.m = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.activity.incomingcall.IncomingCallContract.View
    public final void n(int i) {
        this.i.setEnabled(false);
        this.j.setEnabled(false);
        k2();
        ActivityHelper.a(this);
        int i2 = UjetCallService.K;
        Intrinsics.checkNotNullParameter(this, "context");
        Intent intent = new Intent((Context) this, (Class<?>) UjetCallService.class);
        intent.putExtra("call_id", i);
        ContextCompat.startForegroundService(this, intent);
    }

    public final void onBackPressed() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [android.view.View, co.ujet.android.common.ui.CircleImageView] */
    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.ujet_activity_incoming_call);
        findViewById(R.id.background).setBackgroundColor(i2().getPrimaryBackgroundColor());
        String str = getString(R.string.ujet_incoming_call_title) + AutoResizeTextView.ELLIPSIS;
        TextView textView = (TextView) findViewById(R.id.title);
        textView.setText(str);
        UjetViewStyler.overrideTypeface(i2(), textView);
        UjetViewStyler.stylePrimaryText(i2(), textView);
        ?? r11 = (CircleImageView) findViewById(R.id.agent_avatar);
        if (i2().getDefaultAvatar() != null) {
            r11.setBackground(null);
            r11.setImageResource(android.R.color.transparent);
            r11.setImageDrawable(i2().getDefaultAvatar());
        }
        this.h = (TextView) findViewById(R.id.agent_name);
        UjetViewStyler.overrideTypeface(i2(), this.h);
        UjetViewStyler.styleSecondaryText(i2(), this.h);
        ImageButton imageButton = (ImageButton) findViewById(R.id.accept_call);
        this.i = imageButton;
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.activity.incomingcall.UjetIncomingCallActivity.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IncomingCallPresenter incomingCallPresenter = UjetIncomingCallActivity.this.g;
                if (incomingCallPresenter.d.isActive()) {
                    incomingCallPresenter.d.f2();
                    incomingCallPresenter.d.n(incomingCallPresenter.g);
                }
            }
        });
        ImageButton imageButton2 = (ImageButton) findViewById(R.id.dismiss_call);
        this.j = imageButton2;
        imageButton2.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.activity.incomingcall.UjetIncomingCallActivity.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IncomingCallPresenter incomingCallPresenter = UjetIncomingCallActivity.this.g;
                if (incomingCallPresenter.d.isActive()) {
                    incomingCallPresenter.d.A(false);
                }
                incomingCallPresenter.c.a(incomingCallPresenter.g, new CallUpdateRequest(CallStatus.Failed, CallFailReason.EndUserRejected, "The incoming scheduled call is canceled by end user"), incomingCallPresenter.new AnonymousClass2());
            }
        });
        ActivityHelper.a(this, i2().getColorPrimary());
        ActivityHelper.b(this);
        getWindow().addFlags(128);
        registerReceiver(this.o, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("incoming_call_status")) {
            this.n = (IncomingCallState) intent.getSerializableExtra("incoming_call_status");
        }
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        if (notificationManager != null) {
            notificationManager.cancel(100013);
        }
        UjetContext ujetContextM = Injection.m(this);
        LocalRepository localRepositoryJ = Injection.j(getApplicationContext());
        ApiManager apiManagerA = Injection.a(getApplicationContext());
        UseCaseHandler useCaseHandlerD = Injection.d();
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        this.g = new IncomingCallPresenter(ujetContextM, localRepositoryJ, apiManagerA, this, useCaseHandlerD, new SaveSelectedMenu(Injection.k(applicationContext)), getIntent().getIntExtra("call_id", 0), this.n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void onDestroy() {
        this.h = null;
        this.i = null;
        this.j = null;
        getWindow().clearFlags(128);
        unregisterReceiver(this.o);
        k2();
        IncomingCallPresenter incomingCallPresenter = this.g;
        incomingCallPresenter.l = true;
        Handler handler = incomingCallPresenter.j;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        if (notificationManager != null) {
            notificationManager.cancel(100013);
        }
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent.hasExtra("incoming_call_status")) {
            this.n = (IncomingCallState) intent.getSerializableExtra("incoming_call_status");
        }
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        if (notificationManager != null) {
            notificationManager.cancel(100013);
        }
        IncomingCallState incomingCallState = this.n;
        if (incomingCallState == IncomingCallState.CallAccepted) {
            IncomingCallPresenter incomingCallPresenter = this.g;
            if (incomingCallPresenter.d.isActive()) {
                incomingCallPresenter.d.f2();
                incomingCallPresenter.d.n(incomingCallPresenter.g);
                return;
            }
            return;
        }
        if (incomingCallState == IncomingCallState.CallDeclined) {
            IncomingCallPresenter incomingCallPresenter2 = this.g;
            if (incomingCallPresenter2.d.isActive()) {
                incomingCallPresenter2.d.A(false);
            }
            incomingCallPresenter2.c.a(incomingCallPresenter2.g, new CallUpdateRequest(CallStatus.Failed, CallFailReason.EndUserRejected, "The incoming scheduled call is canceled by end user"), incomingCallPresenter2.new AnonymousClass2());
        }
    }

    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void onResume() {
        super.onResume();
        this.g.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(int i) {
        try {
            if (i == 1) {
                Vibrator vibrator = (Vibrator) getSystemService("vibrator");
                this.l = vibrator;
                if (vibrator != null) {
                    this.l.vibrate(VibrationEffect.createWaveform(new long[]{800, 800}, 0));
                }
            } else if (i == 2) {
                Ringtone ringtone = RingtoneManager.getRingtone(getApplicationContext(), RingtoneManager.getDefaultUri(1));
                this.k = ringtone;
                if (ringtone != null) {
                    ringtone.play();
                }
            }
        } catch (Exception unused) {
        }
        this.m = true;
    }
}
