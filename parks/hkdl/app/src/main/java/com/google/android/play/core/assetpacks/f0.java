package com.google.android.play.core.assetpacks;

import android.R;
import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class f0 extends xa0.b0 {
    private final xa0.h0 a = new xa0.h0("AssetPackExtractionService");
    private final Context b;
    private final n0 c;
    private final a4 d;
    private final k1 e;
    final NotificationManager f;

    f0(Context context, n0 n0Var, a4 a4Var, k1 k1Var) {
        this.b = context;
        this.c = n0Var;
        this.d = a4Var;
        this.e = k1Var;
        this.f = (NotificationManager) context.getSystemService("notification");
    }

    @TargetApi(26)
    private final synchronized void Z(String str) {
        if (str == null) {
            str = "File downloads by Play";
        }
        try {
            this.f.createNotificationChannel(new NotificationChannel("playcore-assetpacks-service-notification-channel", str, 2));
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized void a0(Bundle bundle, xa0.d0 d0Var) throws RemoteException {
        try {
            this.a.a("updateServiceState AIDL call", new Object[0]);
            if (xa0.j.b(this.b) && xa0.j.a(this.b)) {
                int i = bundle.getInt("action_type");
                this.e.c(d0Var);
                if (i != 1) {
                    if (i == 2) {
                        this.d.o(false);
                        this.e.b();
                        return;
                    } else {
                        this.a.b("Unknown action type received: %d", Integer.valueOf(i));
                        d0Var.d(new Bundle());
                        return;
                    }
                }
                Z(bundle.getString("notification_channel_name"));
                this.d.o(true);
                k1 k1Var = this.e;
                String string = bundle.getString("notification_title");
                String string2 = bundle.getString("notification_subtext");
                long j = bundle.getLong("notification_timeout", 600000L);
                Parcelable parcelable = bundle.getParcelable("notification_on_click_intent");
                Notification.Builder timeoutAfter = new Notification.Builder(this.b, "playcore-assetpacks-service-notification-channel").setTimeoutAfter(j);
                if (parcelable instanceof PendingIntent) {
                    timeoutAfter.setContentIntent((PendingIntent) parcelable);
                }
                Notification.Builder ongoing = timeoutAfter.setSmallIcon(R.drawable.stat_sys_download).setOngoing(false);
                if (string == null) {
                    string = "Downloading additional file";
                }
                Notification.Builder contentTitle = ongoing.setContentTitle(string);
                if (string2 == null) {
                    string2 = "Transferring";
                }
                contentTitle.setSubText(string2);
                int i2 = bundle.getInt("notification_color");
                if (i2 != 0) {
                    timeoutAfter.setColor(i2).setVisibility(-1);
                }
                k1Var.a(timeoutAfter.build());
                this.b.bindService(new Intent(this.b, (Class<?>) ExtractionForegroundService.class), this.e, 1);
                return;
            }
            d0Var.d(new Bundle());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // xa0.c0
    public final void A(Bundle bundle, xa0.d0 d0Var) throws RemoteException {
        a0(bundle, d0Var);
    }

    @Override // xa0.c0
    public final void z(Bundle bundle, xa0.d0 d0Var) throws RemoteException {
        this.a.a("clearAssetPackStorage AIDL call", new Object[0]);
        if (!xa0.j.b(this.b) || !xa0.j.a(this.b)) {
            d0Var.d(new Bundle());
        } else {
            this.c.M();
            d0Var.c(new Bundle());
        }
    }
}
