package com.baidu.xclient.gdid.i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.baidu.xclient.gdid.d;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b extends BroadcastReceiver {
    public static String a = "action_tir_mshield";
    public boolean b = true;

    public class a implements Runnable {
        public final /* synthetic */ Intent a;
        public final /* synthetic */ Context b;

        public a(Intent intent, Context context) {
            this.a = intent;
            this.b = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Intent intent = this.a;
                if (intent == null) {
                    return;
                }
                String action = intent.getAction();
                if (b.a.equals(action)) {
                    d.a().a(false, true);
                    return;
                }
                if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                    if (b.this.b) {
                        b.this.b = false;
                    } else if (com.baidu.xclient.gdid.k.d.a(this.b)) {
                        d.a().a(false, false);
                    }
                }
            } catch (Throwable th2) {
                com.baidu.xclient.gdid.k.d.a(th2);
            }
        }
    }

    public final void a(Context context, Intent intent) {
        com.baidu.xclient.gdid.k.b.a().a(new a(intent, context));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            a(context, intent);
        } catch (Throwable th2) {
            com.baidu.xclient.gdid.k.d.a(th2);
        }
    }
}
