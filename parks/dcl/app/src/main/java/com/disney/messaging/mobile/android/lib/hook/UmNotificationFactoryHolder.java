package com.disney.messaging.mobile.android.lib.hook;

/* JADX INFO: loaded from: classes3.dex */
public class UmNotificationFactoryHolder {
    private static UmNotificationFactory defaultFactory = new UmNotificationFactory();
    private static UmNotificationFactory factory;

    public static void setFactory(UmNotificationFactory umNotificationFactory) {
        factory = umNotificationFactory;
    }
}
