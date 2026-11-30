package com.coroutines;

import androidx.fragment.app.r;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s.f;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001Jq\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0081\u0001\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00122\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00062\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H¦@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJk\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00062\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H¦@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010 \u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b \u0010\u0011JA\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u00022\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u001d\u0010'\u001a\u00020&2\b\b\u0002\u0010%\u001a\u00020\u0016H¦@ø\u0001\u0000¢\u0006\u0004\b'\u0010(J\u0013\u0010*\u001a\u00020)H¦@ø\u0001\u0000¢\u0006\u0004\b*\u0010+J7\u00101\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\t2\u0012\u00100\u001a\n\u0012\u0006\b\u0001\u0012\u00020/0.\"\u00020/H¦@ø\u0001\u0000¢\u0006\u0004\b1\u00102J/\u00103\u001a\u00020\t2\u0006\u0010,\u001a\u00020\u00022\u0012\u00100\u001a\n\u0012\u0006\b\u0001\u0012\u00020/0.\"\u00020/H¦@ø\u0001\u0000¢\u0006\u0004\b3\u00104J7\u00105\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\t2\u0012\u00100\u001a\n\u0012\u0006\b\u0001\u0012\u00020/0.\"\u00020/H¦@ø\u0001\u0000¢\u0006\u0004\b5\u00102J/\u00106\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u00022\u0012\u00100\u001a\n\u0012\u0006\b\u0001\u0012\u00020/0.\"\u00020/H¦@ø\u0001\u0000¢\u0006\u0004\b6\u00104J+\u0010=\u001a\u00020\u000f2\u0006\u00108\u001a\u0002072\u0006\u0010:\u001a\u0002092\u0006\u0010<\u001a\u00020;H§@ø\u0001\u0000¢\u0006\u0004\b=\u0010>J%\u0010?\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b?\u0010@J-\u0010C\u001a\b\u0012\u0004\u0012\u00020B0\u00122\u0006\u0010\u000e\u001a\u00020\u00022\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u0002H¦@ø\u0001\u0000¢\u0006\u0004\bC\u0010@JO\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00062\u0006\u0010D\u001a\u00020\u00022\u0006\u0010E\u001a\u00020B2\u0006\u0010\u000e\u001a\u00020\u00022\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010G\u001a\u0004\u0018\u00010\u0002H¦@ø\u0001\u0000¢\u0006\u0004\bH\u0010I\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006J"}, d2 = {"Lcom/inmobile/MMEControllerSuspendable;", "", "", "accountGUID", "advertisingID", "applicationID", "", "customMap", "deviceToken", "", "serverKeysMessage", "serverUrl", "initiate", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;[BLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "serverURL", "", "unregister", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "logSelectionList", "transactionId", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "", "disclosureMap", "Lcom/inmobile/MMEConstants$MLEventType;", AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, "sendLogs", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "customLogMap", "sendCustomLog", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signatureFile", "requestListVersion", "requestSelectionList", "deltaVersion", "requestListUpdate", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findHiddenBinaries", "Lcom/inmobile/RootLog;", "getRootDetectionState", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/MalwareLog;", "getMalwareDetectionState", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "filename", "data", "", "Lcom/inmobile/WhiteboxPolicy;", "policies", "whiteBoxCreateItem", "(Ljava/lang/String;[B[Lcom/inmobile/WhiteboxPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "whiteBoxReadItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "whiteBoxUpdateItem", "whiteBoxDestroyItem", "Landroidx/fragment/app/r;", "activity", "Ls/f$d;", "promptInfo", "Ls/f$a;", "callback", "authenticate", "(Landroidx/fragment/app/r;Ls/f$d;Ls/f$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDeviceToken", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uID", "Lcom/inmobile/InAuthenticateMessage;", "getPendingMessagesFromServer", "response", "inAuthenticateMessage", "eventId", "priority", "sendCustomerResponse", "(Ljava/lang/String;Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface MMEControllerSuspendable {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {

        /* JADX INFO: renamed from: Н041D041DН041DН041D, reason: contains not printable characters */
        public static int f257041D041D041D041D = 2;

        /* JADX INFO: renamed from: Н041DНН041DН041D, reason: contains not printable characters */
        public static int f258041D041D041D = 0;

        /* JADX INFO: renamed from: НН041DН041DН041D, reason: contains not printable characters */
        public static int f259041D041D041D = 1;

        /* JADX INFO: renamed from: ННН041D041DН041D, reason: contains not printable characters */
        public static int f260041D041D041D = 18;

        public static /* synthetic */ Object getPendingMessagesFromServer$default(MMEControllerSuspendable mMEControllerSuspendable, String str, String str2, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPendingMessagesFromServer");
            }
            int iM668041D041D041D041D041D = f260041D041D041D + m668041D041D041D041D041D();
            int i2 = f260041D041D041D;
            if (((f259041D041D041D + i2) * i2) % f257041D041D041D041D != f258041D041D041D) {
                f260041D041D041D = 7;
                f258041D041D041D = m671041D041D();
            }
            if ((iM668041D041D041D041D041D * f260041D041D041D) % f257041D041D041D041D != f258041D041D041D) {
                f260041D041D041D = m671041D041D();
                f258041D041D041D = 94;
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            return mMEControllerSuspendable.getPendingMessagesFromServer(str, str2, continuation);
        }

        public static /* synthetic */ Object getRootDetectionState$default(MMEControllerSuspendable mMEControllerSuspendable, boolean z, Continuation continuation, int i, Object obj) {
            int i2 = f260041D041D041D;
            if ((i2 * (f259041D041D041D + i2)) % f257041D041D041D041D != 0) {
                f260041D041D041D = 89;
                f258041D041D041D = m671041D041D();
            }
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRootDetectionState");
            }
            if ((i & 1) != 0) {
                if (((f260041D041D041D + m668041D041D041D041D041D()) * f260041D041D041D) % f257041D041D041D041D != f258041D041D041D) {
                    f260041D041D041D = m671041D041D();
                    f258041D041D041D = 12;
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
            int i3 = f260041D041D041D;
            if (((f259041D041D041D + i3) * i3) % m670041D041D041D041D() != m669041D041D041D041D()) {
                f260041D041D041D = 81;
                f258041D041D041D = 38;
            }
            if (i2 != 0) {
                if (((m671041D041D() + f259041D041D041D) * m671041D041D()) % f257041D041D041D041D != f258041D041D041D) {
                    f258041D041D041D = m671041D041D();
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
                int i2 = f260041D041D041D;
                if ((i2 * (f259041D041D041D + i2)) % f257041D041D041D041D != 0) {
                    f260041D041D041D = m671041D041D();
                    int iM671041D041D = m671041D041D();
                    f258041D041D041D = iM671041D041D;
                    int i3 = f260041D041D041D;
                    if (((f259041D041D041D + i3) * i3) % f257041D041D041D041D != iM671041D041D) {
                        f260041D041D041D = m671041D041D();
                        f258041D041D041D = 84;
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
            int i2 = f260041D041D041D;
            if (((f259041D041D041D + i2) * i2) % f257041D041D041D041D != f258041D041D041D) {
                f260041D041D041D = m671041D041D();
                f258041D041D041D = 40;
            }
            if ((i & 8) != 0) {
                int i3 = f260041D041D041D;
                if (((f259041D041D041D + i3) * i3) % f257041D041D041D041D != f258041D041D041D) {
                    f260041D041D041D = m671041D041D();
                    f258041D041D041D = m671041D041D();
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
                int i2 = f260041D041D041D;
                if (((f259041D041D041D + i2) * i2) % f257041D041D041D041D != f258041D041D041D) {
                    f260041D041D041D = 23;
                    f258041D041D041D = 74;
                }
                list2 = null;
            } else {
                list2 = list;
            }
            Map map3 = (i & 4) != 0 ? null : map;
            String str3 = (i & 8) != 0 ? null : str2;
            Map map4 = (i & 16) != 0 ? null : map2;
            if ((i & 32) != 0) {
                int i3 = f260041D041D041D;
                if (((f259041D041D041D + i3) * i3) % f257041D041D041D041D != f258041D041D041D) {
                    f260041D041D041D = 15;
                    f258041D041D041D = 99;
                }
                mLEventType2 = null;
            } else {
                mLEventType2 = mLEventType;
            }
            return mMEControllerSuspendable.sendLogs(str, list2, map3, str3, map4, mLEventType2, continuation);
        }

        /* JADX INFO: renamed from: Н041D041D041D041DН041D, reason: contains not printable characters */
        public static int m668041D041D041D041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: Н041DН041D041DН041D, reason: contains not printable characters */
        public static int m669041D041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: НН041D041D041DН041D, reason: contains not printable characters */
        public static int m670041D041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: НННН041DН041D, reason: contains not printable characters */
        public static int m671041D041D() {
            return 14;
        }
    }

    @Nullable
    Object authenticate(@NotNull r rVar, @NotNull f.d dVar, @NotNull f.a aVar, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object getMalwareDetectionState(@NotNull Continuation<? super MalwareLog> continuation);

    @Nullable
    Object getPendingMessagesFromServer(@NotNull String str, @Nullable String str2, @NotNull Continuation<? super List<InAuthenticateMessage>> continuation);

    @Nullable
    Object getRootDetectionState(boolean z, @NotNull Continuation<? super RootLog> continuation);

    @Nullable
    Object initiate(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable Map<String, String> map, @Nullable String str4, @NotNull byte[] bArr, @NotNull String str5, @NotNull Continuation<? super Map<String, ?>> continuation);

    @Nullable
    Object requestListUpdate(@NotNull String str, @NotNull List<String> list, @Nullable String str2, @NotNull Continuation<? super Map<String, ?>> continuation);

    @Nullable
    Object requestListVersion(@NotNull String str, @NotNull Continuation<? super String> continuation);

    @Nullable
    Object sendCustomLog(@NotNull String str, @NotNull Map<String, String> map, @Nullable String str2, @Nullable Map<MMEConstants.DISCLOSURES, Boolean> map2, @Nullable MMEConstants.MLEventType mLEventType, @NotNull Continuation<? super Map<String, ?>> continuation);

    @Nullable
    Object sendCustomerResponse(@NotNull String str, @NotNull InAuthenticateMessage inAuthenticateMessage, @NotNull String str2, @Nullable String str3, @Nullable String str4, @NotNull Continuation<? super Map<String, ?>> continuation);

    @Nullable
    Object sendLogs(@NotNull String str, @Nullable List<String> list, @Nullable Map<String, String> map, @Nullable String str2, @Nullable Map<MMEConstants.DISCLOSURES, Boolean> map2, @Nullable MMEConstants.MLEventType mLEventType, @NotNull Continuation<? super Map<String, ?>> continuation);

    @Nullable
    Object unregister(@NotNull String str, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object updateDeviceToken(@Nullable String str, @NotNull String str2, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object whiteBoxCreateItem(@NotNull String str, @NotNull byte[] bArr, @NotNull WhiteboxPolicy[] whiteboxPolicyArr, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object whiteBoxDestroyItem(@NotNull String str, @NotNull WhiteboxPolicy[] whiteboxPolicyArr, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object whiteBoxReadItem(@NotNull String str, @NotNull WhiteboxPolicy[] whiteboxPolicyArr, @NotNull Continuation<? super byte[]> continuation);

    @Nullable
    Object whiteBoxUpdateItem(@NotNull String str, @NotNull byte[] bArr, @NotNull WhiteboxPolicy[] whiteboxPolicyArr, @NotNull Continuation<? super Unit> continuation);
}
