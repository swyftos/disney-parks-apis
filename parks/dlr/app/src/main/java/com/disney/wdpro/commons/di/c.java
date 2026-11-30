package com.disney.wdpro.commons.di;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.EncryptedSharedPreferencesKt;
import androidx.security.crypto.MasterKey;
import androidx.security.crypto.MasterKeyKt;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.commons.utils.x;
import com.squareup.otto.Bus;
import com.squareup.otto.StickyEventBus;
import java.util.Map;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class c {
    public static final String IO_DISPATCHER = "ioDispatcher";
    public static final String MAIN_DISPATCHER = "mainDispatcher";
    public static final String SHARED_ENCRYPTED_NAME = "disney_shared_prefs";
    public static final String VIEW_MODELS = "view_models";

    @Singleton
    @Named("MainThreadHandler")
    static Handler a() {
        return new Handler(Looper.getMainLooper());
    }

    @Singleton
    static ca0.b b(Context context) {
        try {
            if (x.c(context, "age_gating_fake_enabled", false)) {
                ea0.a aVar = new ea0.a();
                com.disney.wdpro.commons.policy.b.h(aVar, context);
                return aVar;
            }
        } catch (Exception unused) {
        }
        return ca0.c.a(context);
    }

    @Singleton
    static Bus c() {
        return new StickyEventBus();
    }

    @Singleton
    static l0 d() {
        return g1.a();
    }

    @Singleton
    @Named(IO_DISPATCHER)
    static l0 e() {
        return g1.b();
    }

    static hm.a f() {
        return new hm.b();
    }

    @Singleton
    @Named(MAIN_DISPATCHER)
    static l0 g() {
        return g1.c();
    }

    @Singleton
    static v h(Context context, Bus bus, com.disney.wdpro.commons.j jVar, com.disney.wdpro.commons.monitor.x xVar) {
        return new v(context, bus, xVar);
    }

    @Singleton
    static StickyEventBus i(Bus bus) {
        return (StickyEventBus) bus;
    }

    @Singleton
    static u1.c j(@Named(VIEW_MODELS) Map<Class<? extends r1>, Provider<r1>> map) {
        return new com.disney.wdpro.commons.viewmodels.a(map);
    }

    @Singleton
    static org.chromium.net.e k(Context context) {
        org.chromium.net.e.a aVar = new org.chromium.net.e.a(context);
        aVar.h(true).f(true).e(true).g(1, 10485760L);
        return aVar.a();
    }

    @Singleton
    static SharedPreferences l(Context context) {
        return EncryptedSharedPreferencesKt.EncryptedSharedPreferences(context, SHARED_ENCRYPTED_NAME, MasterKeyKt.MasterKey(context, "_androidx_security_master_key_", MasterKey.KeyScheme.AES256_GCM, false, MasterKey.getDefaultAuthenticationValidityDurationSeconds(), false), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
    }
}
