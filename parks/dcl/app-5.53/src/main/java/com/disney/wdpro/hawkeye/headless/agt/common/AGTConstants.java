package com.disney.wdpro.hawkeye.headless.agt.common;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AGTConstants.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\"\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\"\u0010\u000f\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\"\u0010\u0011\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u000eR\"\u0010\u0013\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0016\u001a\u00020\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u001a\u0010\u001c\u001a\u00020\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/common/AGTConstants;", "", "<init>", "()V", "", "shortUUID", "J", "getShortUUID$hawkeye_headless_agt_release", "()J", "Ljava/util/UUID;", "kotlin.jvm.PlatformType", "serviceUUID", "Ljava/util/UUID;", "getServiceUUID$hawkeye_headless_agt_release", "()Ljava/util/UUID;", "characteristicTXUUID", "getCharacteristicTXUUID$hawkeye_headless_agt_release", "characteristicRXUUID", "getCharacteristicRXUUID$hawkeye_headless_agt_release", "amazonCharacteristicsDescriptorUUID", "getAmazonCharacteristicsDescriptorUUID$hawkeye_headless_agt_release", "", "messageId", "Ljava/lang/String;", "getMessageId$hawkeye_headless_agt_release", "()Ljava/lang/String;", "correlationToken", "getCorrelationToken$hawkeye_headless_agt_release", "token", "getToken$hawkeye_headless_agt_release", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AGTConstants {
    private static final String correlationToken;
    private static final String messageId;
    private static final String token;
    public static final AGTConstants INSTANCE = new AGTConstants();
    private static final long shortUUID = 65027;
    private static final UUID serviceUUID = UUID.fromString("0000FE03-0000-1000-8000-00805F9B34FB");
    private static final UUID characteristicTXUUID = UUID.fromString("F04EB177-3005-43A7-AC61-A390DDF83076");
    private static final UUID characteristicRXUUID = UUID.fromString("2BEEA05B-1879-4BB4-8A2F-72641F82420B");
    private static final UUID amazonCharacteristicsDescriptorUUID = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");

    private AGTConstants() {
    }

    static {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        messageId = StringsKt.replace$default(string, "-", "", false, 4, (Object) null);
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "randomUUID().toString()");
        correlationToken = StringsKt.replace$default(string2, "-", "", false, 4, (Object) null);
        String string3 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string3, "randomUUID().toString()");
        token = StringsKt.replace$default(string3, "-", "", false, 4, (Object) null);
    }

    public final UUID getServiceUUID$hawkeye_headless_agt_release() {
        return serviceUUID;
    }

    public final UUID getCharacteristicTXUUID$hawkeye_headless_agt_release() {
        return characteristicTXUUID;
    }

    public final UUID getCharacteristicRXUUID$hawkeye_headless_agt_release() {
        return characteristicRXUUID;
    }

    public final UUID getAmazonCharacteristicsDescriptorUUID$hawkeye_headless_agt_release() {
        return amazonCharacteristicsDescriptorUUID;
    }

    public final String getMessageId$hawkeye_headless_agt_release() {
        return messageId;
    }

    public final String getCorrelationToken$hawkeye_headless_agt_release() {
        return correlationToken;
    }

    public final String getToken$hawkeye_headless_agt_release() {
        return token;
    }
}
