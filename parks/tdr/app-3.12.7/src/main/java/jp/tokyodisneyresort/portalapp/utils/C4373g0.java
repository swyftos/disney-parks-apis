package jp.tokyodisneyresort.portalapp.utils;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NotificationUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/g0;", "", "<init>", "()V", "Landroid/app/NotificationManager;", "notificationManager", "Lza/G;", "a", "(Landroid/app/NotificationManager;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C4373g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4373g0 f46907a = new C4373g0();

    private C4373g0() {
    }

    public final void a(NotificationManager notificationManager) {
        C4448t.f(notificationManager, "notificationManager");
        NotificationChannel notificationChannel = new NotificationChannel("default", "Primary Channel", 3);
        notificationChannel.setLightColor(-16711936);
        notificationChannel.setLockscreenVisibility(1);
        notificationManager.createNotificationChannel(notificationChannel);
    }
}
