package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.flutter.commons.channels.GlobalChannelFactories;
import com.disney.wdpro.flutter.commons.channels.MethodChannelHandler;
import com.disney.wdpro.flutter.park.channels.DpepFdsMethodChannel;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/flutter/park/di/MethodChannelsModule;", "", "<init>", "()V", "provideDpepFdsChannel", "Ljavax/inject/Provider;", "Lcom/disney/wdpro/flutter/commons/channels/MethodChannelHandler;", "provider", "Lcom/disney/wdpro/flutter/park/channels/DpepFdsMethodChannel;", "flutter-park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MethodChannelsModule {

    @NotNull
    public static final MethodChannelsModule INSTANCE = new MethodChannelsModule();

    private MethodChannelsModule() {
    }

    @GlobalChannelFactories
    @JvmStatic
    @NotNull
    public static final Provider<MethodChannelHandler> provideDpepFdsChannel(@NotNull final Provider<DpepFdsMethodChannel> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new Provider() { // from class: com.disney.wdpro.flutter.park.di.a
            public final Object get() {
                return MethodChannelsModule.provideDpepFdsChannel$lambda$0(provider);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MethodChannelHandler provideDpepFdsChannel$lambda$0(Provider provider) {
        return (MethodChannelHandler) provider.get();
    }
}
