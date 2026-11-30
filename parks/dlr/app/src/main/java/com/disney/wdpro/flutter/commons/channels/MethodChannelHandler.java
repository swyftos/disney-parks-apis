package com.disney.wdpro.flutter.commons.channels;

import io.flutter.plugin.common.MethodChannel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/flutter/commons/channels/MethodChannelHandler;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "channelName", "", "getChannelName", "()Ljava/lang/String;", "dispose", "", "flutter-ref-commons-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MethodChannelHandler extends MethodChannel.MethodCallHandler {
    void dispose();

    @NotNull
    String getChannelName();
}
