package co.ujet.android.data.constant;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/data/constant/CommunicationType;", "", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public enum CommunicationType {
    Chat("Chat"),
    IncomingCall("IncomingCall"),
    /* JADX INFO: Fake field, exist only in values array */
    ScheduledCall("ScheduledCall"),
    /* JADX INFO: Fake field, exist only in values array */
    DirectCall("DirectCall"),
    /* JADX INFO: Fake field, exist only in values array */
    IVRCall("IvrCall"),
    /* JADX INFO: Fake field, exist only in values array */
    InAppIvrCall("InAppIvrCall"),
    /* JADX INFO: Fake field, exist only in values array */
    NumberedIncomingCall("NumberedIncomingCall"),
    /* JADX INFO: Fake field, exist only in values array */
    NumberedScheduledCall("NumberedScheduledCall"),
    /* JADX INFO: Fake field, exist only in values array */
    InternalCall("InternalCall");

    public final String a;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/data/constant/CommunicationType$Companion;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nCommunicationType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommunicationType.kt\nco/ujet/android/data/constant/CommunicationType$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,18:1\n1310#2,2:19\n*S KotlinDebug\n*F\n+ 1 CommunicationType.kt\nco/ujet/android/data/constant/CommunicationType$Companion\n*L\n16#1:19,2\n*E\n"})
    public static final class Companion {
        public static CommunicationType a(String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            for (CommunicationType communicationType : CommunicationType.values()) {
                if (Intrinsics.areEqual(communicationType.a, str)) {
                    return communicationType;
                }
            }
            return null;
        }
    }

    CommunicationType(String str) {
        this.a = str;
    }
}
