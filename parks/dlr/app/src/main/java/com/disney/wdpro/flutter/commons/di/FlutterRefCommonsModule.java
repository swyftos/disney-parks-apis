package com.disney.wdpro.flutter.commons.di;

import android.app.Application;
import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.flutter.commons.channels.FlutterChannelRegistrar;
import com.disney.wdpro.flutter.commons.channels.GlobalChannelFactories;
import com.disney.wdpro.flutter.commons.channels.MethodChannelHandler;
import com.disney.wdpro.flutter.commons.channels.TabBarVisibilityMethodChannel;
import com.disney.wdpro.flutter.commons.di.FlutterRefCommonsModule;
import com.disney.wdpro.flutter.commons.services.TabBarVisibilityService;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/flutter/commons/di/FlutterRefCommonsModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/flutter/commons/channels/FlutterChannelRegistrar;", "channelRegistrar", "Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;", "provideFlutterParkEngineManager", "(Landroid/content/Context;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/flutter/commons/channels/FlutterChannelRegistrar;)Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;", "Lcom/disney/wdpro/flutter/commons/services/TabBarVisibilityService;", "provideTabBarVisibilityService", "(Landroid/content/Context;)Lcom/disney/wdpro/flutter/commons/services/TabBarVisibilityService;", "Ljavax/inject/Provider;", "Lcom/disney/wdpro/flutter/commons/channels/TabBarVisibilityMethodChannel;", "provider", "Lcom/disney/wdpro/flutter/commons/channels/MethodChannelHandler;", "provideTabBarVisibilityChannel", "(Ljavax/inject/Provider;)Ljavax/inject/Provider;", "flutter-ref-commons-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FlutterRefCommonsModule {

    @NotNull
    public static final FlutterRefCommonsModule INSTANCE = new FlutterRefCommonsModule();

    private FlutterRefCommonsModule() {
    }

    @Singleton
    @JvmStatic
    @NotNull
    public static final FlutterParkEngineManager provideFlutterParkEngineManager(@NotNull Context context, @NotNull o crashHelper, @NotNull FlutterChannelRegistrar channelRegistrar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(channelRegistrar, "channelRegistrar");
        return new FlutterParkEngineManager(context, crashHelper, channelRegistrar);
    }

    @GlobalChannelFactories
    @JvmStatic
    @NotNull
    public static final Provider<MethodChannelHandler> provideTabBarVisibilityChannel(@NotNull final Provider<TabBarVisibilityMethodChannel> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new Provider() { // from class: ap.a
            public final Object get() {
                return FlutterRefCommonsModule.provideTabBarVisibilityChannel$lambda$0(provider);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MethodChannelHandler provideTabBarVisibilityChannel$lambda$0(Provider provider) {
        return (MethodChannelHandler) provider.get();
    }

    @Singleton
    @JvmStatic
    @NotNull
    public static final TabBarVisibilityService provideTabBarVisibilityService(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        return new TabBarVisibilityService((Application) applicationContext);
    }
}
