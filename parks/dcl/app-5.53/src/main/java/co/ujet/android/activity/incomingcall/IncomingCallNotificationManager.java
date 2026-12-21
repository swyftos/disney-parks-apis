package co.ujet.android.activity.incomingcall;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import apptentive.com.android.feedback.enjoyment.EnjoymentDialogViewModel;
import co.ujet.android.R;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.request.CallUpdateRequest;
import co.ujet.android.app.common.UjetNotificationManager;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.common.util.LocaleUtil;
import co.ujet.android.common.util.ServiceUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.constant.CallFailReason;
import co.ujet.android.data.constant.CallStatus;
import co.ujet.android.data.constant.IncomingCallState;
import co.ujet.android.data.constant.KVSType;
import co.ujet.android.data.model.Call;
import co.ujet.android.internal.Injection;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.service.UjetCallService;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.util.DesignUtil;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class IncomingCallNotificationManager extends UjetNotificationManager {
    public final Context d;
    public final ApiManager e;
    public final LocalRepository f;
    public final UseCaseHandler g;
    public final ChooseLanguage h;
    public Handler i;
    public int j;

    public IncomingCallNotificationManager(Context context, ApiManager apiManager, LocalRepository localRepository, UseCaseHandler useCaseHandler, ChooseLanguage chooseLanguage) {
        super(context);
        this.d = context.getApplicationContext();
        this.e = apiManager;
        this.f = localRepository;
        this.g = useCaseHandler;
        this.h = chooseLanguage;
        a("ujet_incoming_call_notification", R.string.ujet_incoming_call_title, 4);
    }

    public final void a(String str, final int i) {
        Context context;
        int i2;
        Context context2;
        int i3;
        Context context3;
        int i4;
        Context context4;
        int i5;
        this.j = i;
        this.g.b(this.h, new ChooseLanguage.RequestValues(), new UseCase.UseCaseCallback<ChooseLanguage.ResponseValue>() { // from class: co.ujet.android.activity.incomingcall.IncomingCallNotificationManager.3
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                LocaleUtil.a(IncomingCallNotificationManager.this.d, ((ChooseLanguage.ResponseValue) obj).a);
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
            }
        });
        PendingIntent activity = PendingIntent.getActivity(this.d, 100014, a((IncomingCallState) null), 201326592);
        PendingIntent activity2 = PendingIntent.getActivity(this.d, 100015, a(IncomingCallState.CallAccepted), 201326592);
        PendingIntent activity3 = PendingIntent.getActivity(this.d, 100016, a(IncomingCallState.CallDeclined), 201326592);
        RemoteViews remoteViews = new RemoteViews(this.d.getPackageName(), R.layout.ujet_notification_incoming_call);
        RemoteViews remoteViews2 = new RemoteViews(this.d.getPackageName(), R.layout.ujet_notification_incoming_call);
        UjetStyle ujetStyleO = Injection.o(this.d);
        if (ujetStyleO.getDefaultAvatar() != null) {
            remoteViews.setImageViewBitmap(R.id.icon, DesignUtil.getBitmapFromDrawable(ujetStyleO.getDefaultAvatar()));
            remoteViews2.setImageViewBitmap(R.id.icon, DesignUtil.getBitmapFromDrawable(ujetStyleO.getDefaultAvatar()));
        }
        String string = this.d.getString(R.string.ujet_incoming_call_title);
        remoteViews.setTextViewText(R.id.title, string);
        int i6 = R.id.title;
        if ((this.d.getResources().getConfiguration().uiMode & 48) == 32) {
            context = this.d;
            i2 = co.ujet.android.ui.R.color.ujet_white;
        } else {
            context = this.d;
            i2 = co.ujet.android.ui.R.color.ujet_incoming_call_title;
        }
        remoteViews.setTextColor(i6, DesignUtil.getColor(context, i2));
        remoteViews.setTextViewText(R.id.agent_name, str);
        int i7 = R.id.agent_name;
        if ((this.d.getResources().getConfiguration().uiMode & 48) == 32) {
            context2 = this.d;
            i3 = co.ujet.android.ui.R.color.ujet_incoming_call_name_dark;
        } else {
            context2 = this.d;
            i3 = co.ujet.android.ui.R.color.ujet_incoming_call_name;
        }
        remoteViews.setTextColor(i7, DesignUtil.getColor(context2, i3));
        remoteViews.setInt(R.id.accept_call, "setBackgroundResource", android.R.color.transparent);
        remoteViews.setInt(R.id.decline_call, "setBackgroundResource", android.R.color.transparent);
        remoteViews2.setTextViewText(R.id.title, string);
        int i8 = R.id.title;
        if ((this.d.getResources().getConfiguration().uiMode & 48) == 32) {
            context3 = this.d;
            i4 = co.ujet.android.ui.R.color.ujet_white;
        } else {
            context3 = this.d;
            i4 = co.ujet.android.ui.R.color.ujet_incoming_call_title;
        }
        remoteViews2.setTextColor(i8, DesignUtil.getColor(context3, i4));
        remoteViews2.setTextViewText(R.id.agent_name, str);
        int i9 = R.id.agent_name;
        if ((this.d.getResources().getConfiguration().uiMode & 48) == 32) {
            context4 = this.d;
            i5 = co.ujet.android.ui.R.color.ujet_incoming_call_name_dark;
        } else {
            context4 = this.d;
            i5 = co.ujet.android.ui.R.color.ujet_incoming_call_name;
        }
        remoteViews2.setTextColor(i9, DesignUtil.getColor(context4, i5));
        remoteViews2.setOnClickPendingIntent(R.id.accept_call, activity2);
        remoteViews2.setOnClickPendingIntent(R.id.decline_call, activity3);
        NotificationCompat.Builder fullScreenIntent = a("ujet_incoming_call_notification").setSmallIcon(R.drawable.ujet_ic_call_white_img).setContentTitle(this.d.getString(R.string.ujet_incoming_call_title)).setContentText(str).setPriority(1).setCategory("call").setVisibility(1).setAutoCancel(true).setStyle(new NotificationCompat.DecoratedCustomViewStyle()).setContentIntent(activity).setCustomContentView(remoteViews).setCustomHeadsUpContentView(remoteViews2).setCustomBigContentView(remoteViews2).setFullScreenIntent(activity, true);
        NotificationManager notificationManager = (NotificationManager) this.d.getSystemService("notification");
        if (notificationManager != null) {
            notificationManager.notify(100013, fullScreenIntent.build());
        }
        Handler handler = this.i;
        if (handler == null) {
            this.i = new Handler();
        } else {
            handler.removeCallbacksAndMessages(null);
        }
        this.i.postDelayed(new Runnable() { // from class: co.ujet.android.activity.incomingcall.IncomingCallNotificationManager.1
            @Override // java.lang.Runnable
            public final void run() {
                IncomingCallNotificationManager incomingCallNotificationManager = IncomingCallNotificationManager.this;
                incomingCallNotificationManager.b(100013);
                incomingCallNotificationManager.i.removeCallbacksAndMessages(null);
                incomingCallNotificationManager.i = null;
                if (ServiceUtil.a(IncomingCallNotificationManager.this.d, UjetCallService.class)) {
                    return;
                }
                final IncomingCallNotificationManager incomingCallNotificationManager2 = IncomingCallNotificationManager.this;
                final int i10 = i;
                incomingCallNotificationManager2.getClass();
                incomingCallNotificationManager2.e.a(i10, new CallUpdateRequest(CallStatus.Failed, CallFailReason.EndUserRejected, "The incoming scheduled call is canceled by end user"), new ApiCallback<Call>() { // from class: co.ujet.android.activity.incomingcall.IncomingCallNotificationManager.2
                    @Override // co.ujet.android.api.lib.ApiCallback
                    public final void a(HttpRequest httpRequest, Throwable th) {
                        IncomingCallNotificationManager incomingCallNotificationManager3 = IncomingCallNotificationManager.this;
                        incomingCallNotificationManager3.f.setCall(null);
                        incomingCallNotificationManager3.f.setKVS(KVSType.IncomingCallCanceled, EnjoymentDialogViewModel.CODE_POINT_YES);
                        Logger.b(th, "Failed to cancel the scheduled call: %d with http code: %d", Integer.valueOf(i10));
                    }

                    @Override // co.ujet.android.api.lib.ApiCallback
                    public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                        IncomingCallNotificationManager incomingCallNotificationManager3 = IncomingCallNotificationManager.this;
                        incomingCallNotificationManager3.f.setCall(null);
                        incomingCallNotificationManager3.f.setKVS(KVSType.IncomingCallCanceled, EnjoymentDialogViewModel.CODE_POINT_YES);
                        if (apiResponse.a == 200) {
                            Logger.d("Succeeded to cancel the scheduled call: %d", Integer.valueOf(i10));
                        } else {
                            Logger.d("Failed to cancel the scheduled call: %d with http code: %d", Integer.valueOf(i10), Integer.valueOf(apiResponse.a));
                        }
                    }
                });
                Logger.d("Canceled the incoming call %d by timeout", Integer.valueOf(i));
            }
        }, 60000L);
    }

    public final Intent a(IncomingCallState incomingCallState) {
        Intent intent = new Intent(this.d, (Class<?>) UjetIncomingCallActivity.class);
        intent.setFlags(335577088);
        intent.putExtra("call_id", this.j);
        IncomingCallState incomingCallState2 = IncomingCallState.CallAccepted;
        if (incomingCallState == incomingCallState2 || incomingCallState == (incomingCallState2 = IncomingCallState.CallDeclined)) {
            intent.putExtra("incoming_call_status", incomingCallState2);
        }
        return intent;
    }
}
