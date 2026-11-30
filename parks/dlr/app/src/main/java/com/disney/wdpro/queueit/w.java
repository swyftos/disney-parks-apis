package com.disney.wdpro.queueit;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public class w implements c {
    private final Context _context;

    public w(Context context) {
        this._context = context;
    }

    @Override // com.disney.wdpro.queueit.c
    public void a(String str) {
        Intent intent = new Intent("on-queue-passed");
        intent.putExtra("queue-it-token", str);
        d6.a.b(this._context).d(intent);
    }

    @Override // com.disney.wdpro.queueit.c
    public void b(BroadcastReceiver broadcastReceiver, BroadcastReceiver broadcastReceiver2, BroadcastReceiver broadcastReceiver3, BroadcastReceiver broadcastReceiver4, BroadcastReceiver broadcastReceiver5, BroadcastReceiver broadcastReceiver6, BroadcastReceiver broadcastReceiver7) {
        d6.a aVarB = d6.a.b(this._context);
        aVarB.c(broadcastReceiver, new IntentFilter("on-queue-passed"));
        aVarB.c(broadcastReceiver2, new IntentFilter("on-changed-queue-url"));
        aVarB.c(broadcastReceiver3, new IntentFilter("queue-activity-closed"));
        aVarB.c(broadcastReceiver4, new IntentFilter("queue-user-exited"));
        aVarB.c(broadcastReceiver5, new IntentFilter("on-queue-error"));
        aVarB.c(broadcastReceiver6, new IntentFilter("on-webview-close"));
        aVarB.c(broadcastReceiver7, new IntentFilter("on-session-restart"));
    }

    @Override // com.disney.wdpro.queueit.c
    public void c(String str) {
        Intent intent = new Intent("on-changed-queue-url");
        intent.putExtra("url", str);
        d6.a.b(this._context).d(intent);
    }

    @Override // com.disney.wdpro.queueit.c
    public void d() {
        d6.a.b(this._context).d(new Intent("on-webview-close"));
    }

    @Override // com.disney.wdpro.queueit.c
    public void e() {
        d6.a.b(this._context).d(new Intent("queue-activity-closed"));
    }

    @Override // com.disney.wdpro.queueit.c
    public void f() {
        d6.a.b(this._context).d(new Intent("on-session-restart"));
    }

    @Override // com.disney.wdpro.queueit.c
    public void g(String str) {
        Intent intent = new Intent("on-queue-error");
        intent.putExtra("error-message", str);
        d6.a.b(this._context).d(intent);
    }

    @Override // com.disney.wdpro.queueit.c
    public void h(BroadcastReceiver broadcastReceiver, BroadcastReceiver broadcastReceiver2, BroadcastReceiver broadcastReceiver3, BroadcastReceiver broadcastReceiver4, BroadcastReceiver broadcastReceiver5, BroadcastReceiver broadcastReceiver6, BroadcastReceiver broadcastReceiver7) {
        d6.a aVarB = d6.a.b(this._context);
        aVarB.e(broadcastReceiver);
        aVarB.e(broadcastReceiver2);
        aVarB.e(broadcastReceiver3);
        aVarB.e(broadcastReceiver4);
        aVarB.e(broadcastReceiver5);
        aVarB.e(broadcastReceiver6);
        aVarB.e(broadcastReceiver7);
    }
}
