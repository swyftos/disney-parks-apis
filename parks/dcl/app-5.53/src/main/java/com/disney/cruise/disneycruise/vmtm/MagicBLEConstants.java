package com.disney.cruise.disneycruise.vmtm;

import com.braze.models.inappmessage.InAppMessageBase;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MagicBLEConstants.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/cruise/disneycruise/vmtm/MagicBLEConstants;", "", "<init>", "()V", "", InAppMessageBase.MESSAGE, "getModuleForMessage", "(Ljava/lang/String;)Ljava/lang/String;", "module", "getEventName", "", "MESSAGE_TO_MODULE", "Ljava/util/Map;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMagicBLEConstants.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MagicBLEConstants.kt\ncom/disney/cruise/disneycruise/vmtm/MagicBLEConstants\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n295#2,2:83\n*S KotlinDebug\n*F\n+ 1 MagicBLEConstants.kt\ncom/disney/cruise/disneycruise/vmtm/MagicBLEConstants\n*L\n73#1:83,2\n*E\n"})
public final class MagicBLEConstants {
    public static final MagicBLEConstants INSTANCE = new MagicBLEConstants();
    private static final Map<String, String> MESSAGE_TO_MODULE = MapsKt.mapOf(new Pair[]{TuplesKt.to("Advertising successfully started", "Broadcasting"), TuplesKt.to("Mble Advertising Scheduler", "Broadcasting"), TuplesKt.to("Advertisement data payload", "Broadcasting"), TuplesKt.to("Advertisement data fakePower", "Broadcasting"), TuplesKt.to("Advertisement data token", "Broadcasting"), TuplesKt.to("Advertisement data idString", "Broadcasting"), TuplesKt.to("Build Advertise Data", "Broadcasting"), TuplesKt.to("StartAdvertising", "Broadcasting"), TuplesKt.to("Stopping transmitter", "Broadcasting"), TuplesKt.to("Stop Advertising", "Broadcasting"), TuplesKt.to("Initializing Mble Core Module", "MBLE Framework"), TuplesKt.to("Valid Tokens Avail", "Token Management"), TuplesKt.to("Update Token Time Period", "Token Management"), TuplesKt.to("Tokens Fetched And Store Event", "Token Management"), TuplesKt.to("Tokens Fetched Event Error", "Token Management"), TuplesKt.to("Token List Saved", "Token Management"), TuplesKt.to("IsNetworkAvailable: Network NOT Available, No ActiveNetwork.", "Network Status"), TuplesKt.to("Token", "Token Management"), TuplesKt.to("Calling handle MagicBLE Flow", "HandleMagicBLEFlow"), TuplesKt.to("Bluetooth authorization", "HandleMagicBLEFlow"), TuplesKt.to("Permission request initiated", "HandleMagicBLEFlow"), TuplesKt.to("User accepted permissions", "HandleMagicBLEFlow"), TuplesKt.to("User rejected permissions", "HandleMagicBLEFlow"), TuplesKt.to("MagicBLE flow started", "HandleMagicBLEFlow"), TuplesKt.to("Broadcast stopped after reset", "Broadcasting"), TuplesKt.to("canUseMagicBLE false, user did not accept BLE flow", "HandleMagicBLEFlow"), TuplesKt.to("canUseBluetooth false, BLE capability disabled by service", "HandleMagicBLEFlow"), TuplesKt.to("Advertising started successfully", "Broadcasting"), TuplesKt.to("Advertising failed to start", "Broadcasting"), TuplesKt.to("Flow closed by user", "HandleMagicBLEFlow")});

    private MagicBLEConstants() {
    }

    public final String getModuleForMessage(String message) {
        Object next;
        String str;
        Intrinsics.checkNotNullParameter(message, InAppMessageBase.MESSAGE);
        Iterator<T> it = MESSAGE_TO_MODULE.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsKt.contains(message, (String) ((Map.Entry) next).getKey(), true));
        Map.Entry entry = (Map.Entry) next;
        return (entry == null || (str = (String) entry.getValue()) == null) ? "Unknown" : str;
    }

    public final String getEventName(String module) {
        Intrinsics.checkNotNullParameter(module, "module");
        return StringsKt.replace$default("Mobile_MagicBLE." + module, " ", "_", false, 4, (Object) null);
    }
}
