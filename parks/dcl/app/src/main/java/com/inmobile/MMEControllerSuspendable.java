package com.inmobile;

import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.FragmentActivity;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jivesoftware.smack.sasl.packet.SaslNonza;
import org.jivesoftware.smackx.iot.discovery.element.IoTUnregister;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J)\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH§@ø\u0001\u0000¢\u0006\u0002\u0010\nJ\u0011\u0010\u000b\u001a\u00020\fH¦@ø\u0001\u0000¢\u0006\u0002\u0010\rJ+\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0014J\u001b\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0018H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0019Jo\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u00122\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\u0016\b\u0002\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001b2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00122\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0012H¦@ø\u0001\u0000¢\u0006\u0002\u0010$J?\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u001b2\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0012H¦@ø\u0001\u0000¢\u0006\u0002\u0010(J\u0019\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u0012H¦@ø\u0001\u0000¢\u0006\u0002\u0010+Ji\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u001b2\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u001b2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00122\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001b2\n\b\u0002\u00101\u001a\u0004\u0018\u000102H¦@ø\u0001\u0000¢\u0006\u0002\u00103JM\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u001b2\u0006\u00105\u001a\u00020\u00122\u0006\u00106\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0012H¦@ø\u0001\u0000¢\u0006\u0002\u00109J\u007f\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u001b2\u0006\u0010\u0011\u001a\u00020\u00122\u0010\b\u0002\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f2\u0016\b\u0002\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001b2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00122\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001b2\n\b\u0002\u00101\u001a\u0004\u0018\u000102H¦@ø\u0001\u0000¢\u0006\u0002\u0010<J\u0019\u0010=\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H¦@ø\u0001\u0000¢\u0006\u0002\u0010+J#\u0010>\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0012H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0014J5\u0010?\u001a\u00020\u00032\u0006\u0010@\u001a\u00020\u00122\u0006\u0010A\u001a\u00020\"2\u0012\u0010B\u001a\n\u0012\u0006\b\u0001\u0012\u00020D0C\"\u00020DH¦@ø\u0001\u0000¢\u0006\u0002\u0010EJ-\u0010F\u001a\u00020\u00032\u0006\u0010@\u001a\u00020\u00122\u0012\u0010B\u001a\n\u0012\u0006\b\u0001\u0012\u00020D0C\"\u00020DH¦@ø\u0001\u0000¢\u0006\u0002\u0010GJ-\u0010H\u001a\u00020\"2\u0006\u0010@\u001a\u00020\u00122\u0012\u0010B\u001a\n\u0012\u0006\b\u0001\u0012\u00020D0C\"\u00020DH¦@ø\u0001\u0000¢\u0006\u0002\u0010GJ5\u0010I\u001a\u00020\u00032\u0006\u0010@\u001a\u00020\u00122\u0006\u0010A\u001a\u00020\"2\u0012\u0010B\u001a\n\u0012\u0006\b\u0001\u0012\u00020D0C\"\u00020DH¦@ø\u0001\u0000¢\u0006\u0002\u0010E\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006J"}, d2 = {"Lcom/inmobile/MMEControllerSuspendable;", "", "authenticate", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "promptInfo", "Landroidx/biometric/BiometricPrompt$PromptInfo;", "callback", "Landroidx/biometric/BiometricPrompt$AuthenticationCallback;", "(Landroidx/fragment/app/FragmentActivity;Landroidx/biometric/BiometricPrompt$PromptInfo;Landroidx/biometric/BiometricPrompt$AuthenticationCallback;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMalwareDetectionState", "Lcom/inmobile/MalwareLog;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPendingMessagesFromServer", "", "Lcom/inmobile/InAuthenticateMessage;", "serverURL", "", "uID", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRootDetectionState", "Lcom/inmobile/RootLog;", "findHiddenBinaries", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initiate", "", "accountGUID", "advertisingID", "applicationID", "customMap", "deviceToken", "serverKeysMessage", "", "serverUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;[BLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestListUpdate", "requestSelectionList", "deltaVersion", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestListVersion", "signatureFile", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendCustomLog", "customLogMap", "transactionId", "disclosureMap", "Lcom/inmobile/MMEConstants$DISCLOSURES;", AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, "Lcom/inmobile/MMEConstants$MLEventType;", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendCustomerResponse", SaslNonza.Response.ELEMENT, "inAuthenticateMessage", "eventId", "priority", "(Ljava/lang/String;Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendLogs", "logSelectionList", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", IoTUnregister.ELEMENT, "updateDeviceToken", "whiteBoxCreateItem", "filename", "data", "policies", "", "Lcom/inmobile/WhiteboxPolicy;", "(Ljava/lang/String;[B[Lcom/inmobile/WhiteboxPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "whiteBoxDestroyItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "whiteBoxReadItem", "whiteBoxUpdateItem", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface MMEControllerSuspendable {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {

        /* JADX INFO: renamed from: Н041D041DН041DН041D, reason: contains not printable characters */
        public static int f288041D041D041D041D = 2;

        /* JADX INFO: renamed from: Н041DНН041DН041D, reason: contains not printable characters */
        public static int f289041D041D041D = 0;

        /* JADX INFO: renamed from: НН041DН041DН041D, reason: contains not printable characters */
        public static int f290041D041D041D = 1;

        /* JADX INFO: renamed from: ННН041D041DН041D, reason: contains not printable characters */
        public static int f291041D041D041D = 18;

        public static /* synthetic */ Object getPendingMessagesFromServer$default(MMEControllerSuspendable mMEControllerSuspendable, String str, String str2, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPendingMessagesFromServer");
            }
            int iM5198041D041D041D041D041D = f291041D041D041D + m5198041D041D041D041D041D();
            int i2 = f291041D041D041D;
            if (((f290041D041D041D + i2) * i2) % f288041D041D041D041D != f289041D041D041D) {
                f291041D041D041D = 7;
                f289041D041D041D = m5201041D041D();
            }
            if ((iM5198041D041D041D041D041D * f291041D041D041D) % f288041D041D041D041D != f289041D041D041D) {
                f291041D041D041D = m5201041D041D();
                f289041D041D041D = 94;
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            return mMEControllerSuspendable.getPendingMessagesFromServer(str, str2, continuation);
        }

        public static /* synthetic */ Object getRootDetectionState$default(MMEControllerSuspendable mMEControllerSuspendable, boolean z, Continuation continuation, int i, Object obj) {
            int i2 = f291041D041D041D;
            if ((i2 * (f290041D041D041D + i2)) % f288041D041D041D041D != 0) {
                f291041D041D041D = 89;
                f289041D041D041D = m5201041D041D();
            }
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRootDetectionState");
            }
            if ((i & 1) != 0) {
                if (((f291041D041D041D + m5198041D041D041D041D041D()) * f291041D041D041D) % f288041D041D041D041D != f289041D041D041D) {
                    f291041D041D041D = m5201041D041D();
                    f289041D041D041D = 12;
                }
                z = false;
            }
            return mMEControllerSuspendable.getRootDetectionState(z, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object initiate$default(MMEControllerSuspendable mMEControllerSuspendable, String str, String str2, String str3, Map map, String str4, byte[] bArr, String str5, Continuation continuation, int i, Object obj) {
            String str6;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initiate");
            }
            int i2 = i & 2;
            int i3 = f291041D041D041D;
            if (((f290041D041D041D + i3) * i3) % m5200041D041D041D041D() != m5199041D041D041D041D()) {
                f291041D041D041D = 81;
                f289041D041D041D = 38;
            }
            if (i2 != 0) {
                if (((m5201041D041D() + f290041D041D041D) * m5201041D041D()) % f288041D041D041D041D != f289041D041D041D) {
                    f289041D041D041D = m5201041D041D();
                }
                str6 = null;
            } else {
                str6 = str2;
            }
            return mMEControllerSuspendable.initiate(str, str6, str3, (i & 8) != 0 ? null : map, (i & 16) != 0 ? null : str4, bArr, str5, continuation);
        }

        public static /* synthetic */ Object requestListUpdate$default(MMEControllerSuspendable mMEControllerSuspendable, String str, List list, String str2, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestListUpdate");
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            return mMEControllerSuspendable.requestListUpdate(str, list, str2, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object sendCustomLog$default(MMEControllerSuspendable mMEControllerSuspendable, String str, Map map, String str2, Map map2, MMEConstants.MLEventType mLEventType, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendCustomLog");
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            if ((i & 8) != 0) {
                int i2 = f291041D041D041D;
                if ((i2 * (f290041D041D041D + i2)) % f288041D041D041D041D != 0) {
                    f291041D041D041D = m5201041D041D();
                    int iM5201041D041D = m5201041D041D();
                    f289041D041D041D = iM5201041D041D;
                    int i3 = f291041D041D041D;
                    if (((f290041D041D041D + i3) * i3) % f288041D041D041D041D != iM5201041D041D) {
                        f291041D041D041D = m5201041D041D();
                        f289041D041D041D = 84;
                    }
                }
                map2 = null;
            }
            if ((i & 16) != 0) {
                mLEventType = null;
            }
            return mMEControllerSuspendable.sendCustomLog(str, map, str2, map2, mLEventType, continuation);
        }

        public static /* synthetic */ Object sendCustomerResponse$default(MMEControllerSuspendable mMEControllerSuspendable, String str, InAuthenticateMessage inAuthenticateMessage, String str2, String str3, String str4, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendCustomerResponse");
            }
            int i2 = f291041D041D041D;
            if (((f290041D041D041D + i2) * i2) % f288041D041D041D041D != f289041D041D041D) {
                f291041D041D041D = m5201041D041D();
                f289041D041D041D = 40;
            }
            if ((i & 8) != 0) {
                int i3 = f291041D041D041D;
                if (((f290041D041D041D + i3) * i3) % f288041D041D041D041D != f289041D041D041D) {
                    f291041D041D041D = m5201041D041D();
                    f289041D041D041D = m5201041D041D();
                }
                str3 = null;
            }
            String str5 = str3;
            if ((i & 16) != 0) {
                str4 = inAuthenticateMessage.getPriority();
            }
            return mMEControllerSuspendable.sendCustomerResponse(str, inAuthenticateMessage, str2, str5, str4, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object sendLogs$default(MMEControllerSuspendable mMEControllerSuspendable, String str, List list, Map map, String str2, Map map2, MMEConstants.MLEventType mLEventType, Continuation continuation, int i, Object obj) {
            List list2;
            MMEConstants.MLEventType mLEventType2;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendLogs");
            }
            if ((i & 2) != 0) {
                int i2 = f291041D041D041D;
                if (((f290041D041D041D + i2) * i2) % f288041D041D041D041D != f289041D041D041D) {
                    f291041D041D041D = 23;
                    f289041D041D041D = 74;
                }
                list2 = null;
            } else {
                list2 = list;
            }
            Map map3 = (i & 4) != 0 ? null : map;
            String str3 = (i & 8) != 0 ? null : str2;
            Map map4 = (i & 16) != 0 ? null : map2;
            if ((i & 32) != 0) {
                int i3 = f291041D041D041D;
                if (((f290041D041D041D + i3) * i3) % f288041D041D041D041D != f289041D041D041D) {
                    f291041D041D041D = 15;
                    f289041D041D041D = 99;
                }
                mLEventType2 = null;
            } else {
                mLEventType2 = mLEventType;
            }
            return mMEControllerSuspendable.sendLogs(str, list2, map3, str3, map4, mLEventType2, continuation);
        }

        /* JADX INFO: renamed from: Н041D041D041D041DН041D, reason: contains not printable characters */
        public static int m5198041D041D041D041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: Н041DН041D041DН041D, reason: contains not printable characters */
        public static int m5199041D041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: НН041D041D041DН041D, reason: contains not printable characters */
        public static int m5200041D041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: НННН041DН041D, reason: contains not printable characters */
        public static int m5201041D041D() {
            return 14;
        }
    }

    Object authenticate(FragmentActivity fragmentActivity, BiometricPrompt.PromptInfo promptInfo, BiometricPrompt.AuthenticationCallback authenticationCallback, Continuation<? super Unit> continuation);

    Object getMalwareDetectionState(Continuation<? super MalwareLog> continuation);

    Object getPendingMessagesFromServer(String str, String str2, Continuation<? super List<InAuthenticateMessage>> continuation);

    Object getRootDetectionState(boolean z, Continuation<? super RootLog> continuation);

    Object initiate(String str, String str2, String str3, Map<String, String> map, String str4, byte[] bArr, String str5, Continuation<? super Map<String, ?>> continuation);

    Object requestListUpdate(String str, List<String> list, String str2, Continuation<? super Map<String, ?>> continuation);

    Object requestListVersion(String str, Continuation<? super String> continuation);

    Object sendCustomLog(String str, Map<String, String> map, String str2, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super Map<String, ?>> continuation);

    Object sendCustomerResponse(String str, InAuthenticateMessage inAuthenticateMessage, String str2, String str3, String str4, Continuation<? super Map<String, ?>> continuation);

    Object sendLogs(String str, List<String> list, Map<String, String> map, String str2, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super Map<String, ?>> continuation);

    Object unregister(String str, Continuation<? super Unit> continuation);

    Object updateDeviceToken(String str, String str2, Continuation<? super Unit> continuation);

    Object whiteBoxCreateItem(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super Unit> continuation);

    Object whiteBoxDestroyItem(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super Unit> continuation);

    Object whiteBoxReadItem(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super byte[]> continuation);

    Object whiteBoxUpdateItem(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super Unit> continuation);
}
