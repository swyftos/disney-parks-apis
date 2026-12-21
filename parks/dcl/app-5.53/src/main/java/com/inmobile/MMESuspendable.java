package com.inmobile;

import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.FragmentActivity;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.twilio.voice.EventKeys;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J)\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ7\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0014H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J+\u0010\u0018\u001a\u00020\u00102\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0014H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u001cJ+\u0010\u001d\u001a\u00020\u00102\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u001a2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0014H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u001cJk\u0010\u001f\u001a\u00020\u00102\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001a2\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00142\u0016\b\u0002\u0010$\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&\u0018\u00010\"2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(H¦@ø\u0001\u0000¢\u0006\u0002\u0010)J\u001d\u0010*\u001a\u00020\u00102\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0014H¦@ø\u0001\u0000¢\u0006\u0002\u0010,J5\u0010-\u001a\u00020\u00102\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00142\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0018\u00010\"H¦@ø\u0001\u0000¢\u0006\u0002\u0010/J\u0019\u00100\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u0014H¦@ø\u0001\u0000¢\u0006\u0002\u0010,J\u001b\u00101\u001a\u0004\u0018\u00010\u00142\u0006\u00102\u001a\u00020\u0014H¦@ø\u0001\u0000¢\u0006\u0002\u0010,J\u0019\u00103\u001a\u0002042\u0006\u0010'\u001a\u00020(H¦@ø\u0001\u0000¢\u0006\u0002\u00105J\u0011\u00106\u001a\u000207H¦@ø\u0001\u0000¢\u0006\u0002\u00108J\u001b\u00109\u001a\u00020:2\b\b\u0002\u0010;\u001a\u00020&H¦@ø\u0001\u0000¢\u0006\u0002\u0010<J%\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\"2\u0006\u0010>\u001a\u00020\u0010H¦@ø\u0001\u0000¢\u0006\u0002\u0010?J9\u0010@\u001a\u00020\u00072\u0006\u0010A\u001a\u00020\u00142\u0006\u0010B\u001a\u00020\u00102\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u0014H¦@ø\u0001\u0000¢\u0006\u0002\u0010EJ\u0011\u0010F\u001a\u00020&H¦@ø\u0001\u0000¢\u0006\u0002\u00108J\u0019\u0010G\u001a\u00020&2\u0006\u0010.\u001a\u00020\u0014H¦@ø\u0001\u0000¢\u0006\u0002\u0010,J\u0011\u0010H\u001a\u00020&H¦@ø\u0001\u0000¢\u0006\u0002\u00108J!\u0010I\u001a\u00020J2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH¦@ø\u0001\u0000¢\u0006\u0002\u0010KJ\u0013\u0010L\u001a\u0004\u0018\u00010\u0010H¦@ø\u0001\u0000¢\u0006\u0002\u00108J9\u0010M\u001a\u00020\u00102\u0006\u0010A\u001a\u00020\u00142\u0006\u0010B\u001a\u00020\u00102\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u0014H§@ø\u0001\u0000¢\u0006\u0002\u0010EJ5\u0010N\u001a\u00020\u00072\u0006\u0010O\u001a\u00020\u00142\u0006\u0010P\u001a\u00020\u00102\u0012\u0010Q\u001a\n\u0012\u0006\b\u0001\u0012\u00020S0R\"\u00020SH¦@ø\u0001\u0000¢\u0006\u0002\u0010TJ-\u0010U\u001a\u00020\u00072\u0006\u0010O\u001a\u00020\u00142\u0012\u0010Q\u001a\n\u0012\u0006\b\u0001\u0012\u00020S0R\"\u00020SH¦@ø\u0001\u0000¢\u0006\u0002\u0010VJ/\u0010W\u001a\u0004\u0018\u00010\u00102\u0006\u0010O\u001a\u00020\u00142\u0012\u0010Q\u001a\n\u0012\u0006\b\u0001\u0012\u00020S0R\"\u00020SH¦@ø\u0001\u0000¢\u0006\u0002\u0010VJ5\u0010X\u001a\u00020\u00072\u0006\u0010O\u001a\u00020\u00142\u0006\u0010P\u001a\u00020\u00102\u0012\u0010Q\u001a\n\u0012\u0006\b\u0001\u0012\u00020S0R\"\u00020SH¦@ø\u0001\u0000¢\u0006\u0002\u0010TR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006Y"}, d2 = {"Lcom/inmobile/MMESuspendable;", "", "networking", "Lcom/inmobile/MMENetworkingSuspendable;", "getNetworking", "()Lcom/inmobile/MMENetworkingSuspendable;", "authenticate", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "promptInfo", "Landroidx/biometric/BiometricPrompt$PromptInfo;", "callback", "Landroidx/biometric/BiometricPrompt$AuthenticationCallback;", "(Landroidx/fragment/app/FragmentActivity;Landroidx/biometric/BiometricPrompt$PromptInfo;Landroidx/biometric/BiometricPrompt$AuthenticationCallback;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateCustomerResponsePayload", "", "inAuthenticateMessage", "Lcom/inmobile/InAuthenticateMessage;", "response", "", "eventId", "priority", "(Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateDeltaRequestPayload", "requestSelectionList", "", "toVersion", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateListRequestPayload", "version", "generateLogPayload", "logSelectionList", "customLog", "", "transactionID", "disclosureMap", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "", AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, "Lcom/inmobile/MMEConstants$MLEventType;", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generatePendingMessagesRequest", "uID", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateRegistrationPayload", "deviceToken", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateUpdateDeviceTokenPayload", "getListVersion", "listType", "getLocalModelState", "Lcom/inmobile/MLScoringLog;", "(Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMalwareDetectionState", "Lcom/inmobile/MalwareLog;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRootDetectionState", "Lcom/inmobile/RootLog;", "detectHiddenBinaries", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handlePayload", "opaqueObject", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "init", "accountGUID", "serverKeysMessage", "applicationID", "advertisingID", "(Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isBiometricsEnrolled", "isDeviceTokenUpdated", "isRegistered", "requireAuthentication", "Landroidx/biometric/BiometricPrompt$AuthenticationResult;", "(Landroidx/fragment/app/FragmentActivity;Landroidx/biometric/BiometricPrompt$PromptInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unRegister", "upgrade", "whiteBoxCreateItem", "name", EventKeys.DATA, "policies", "", "Lcom/inmobile/WhiteboxPolicy;", "(Ljava/lang/String;[B[Lcom/inmobile/WhiteboxPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "whiteBoxDestroyItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "whiteBoxReadItem", "whiteBoxUpdateItem", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface MMESuspendable {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {

        /* JADX INFO: renamed from: Н041D041DНН041D041D, reason: contains not printable characters */
        public static int f251041D041D041D041D = 2;

        /* JADX INFO: renamed from: Н041DННН041D041D, reason: contains not printable characters */
        public static int f252041D041D041D = 0;

        /* JADX INFO: renamed from: НН041DНН041D041D, reason: contains not printable characters */
        public static int f253041D041D041D = 1;

        /* JADX INFO: renamed from: ННННН041D041D, reason: contains not printable characters */
        public static int f254041D041D = 87;

        public static /* synthetic */ Object generateCustomerResponsePayload$default(MMESuspendable mMESuspendable, InAuthenticateMessage inAuthenticateMessage, String str, String str2, String str3, Continuation continuation, int i, Object obj) throws InMobileException {
            int iM366041D041D041D = (m366041D041D041D() + f253041D041D041D) * m366041D041D041D();
            int i2 = f251041D041D041D041D;
            if (iM366041D041D041D % i2 != f252041D041D041D) {
                f254041D041D = 23;
                f252041D041D041D = 52;
            }
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generateCustomerResponsePayload");
            }
            if ((i & 8) != 0) {
                str3 = null;
            }
            String str4 = str3;
            int i3 = f254041D041D;
            if ((i3 * (f253041D041D041D + i3)) % i2 != 0) {
                f254041D041D = m366041D041D041D();
                f252041D041D041D = 82;
            }
            return mMESuspendable.generateCustomerResponsePayload(inAuthenticateMessage, str, str2, str4, continuation);
        }

        public static /* synthetic */ Object generateDeltaRequestPayload$default(MMESuspendable mMESuspendable, List list, String str, Continuation continuation, int i, Object obj) throws InMobileException {
            int i2 = f254041D041D;
            if ((i2 * (f253041D041D041D + i2)) % f251041D041D041D041D != 0) {
                f254041D041D = m366041D041D041D();
                f252041D041D041D = m366041D041D041D();
                int iM366041D041D041D = m366041D041D041D();
                if ((iM366041D041D041D * (m365041D041D041D041D() + iM366041D041D041D)) % f251041D041D041D041D != 0) {
                    f254041D041D = m366041D041D041D();
                    f252041D041D041D = m366041D041D041D();
                }
            }
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generateDeltaRequestPayload");
            }
            if ((i & 2) != 0) {
                str = null;
            }
            return mMESuspendable.generateDeltaRequestPayload(list, str, continuation);
        }

        public static /* synthetic */ Object generateListRequestPayload$default(MMESuspendable mMESuspendable, List list, String str, Continuation continuation, int i, Object obj) throws InMobileException {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generateListRequestPayload");
            }
            if ((i & 2) != 0) {
                str = null;
            }
            int i2 = f254041D041D;
            if (((f253041D041D041D + i2) * i2) % f251041D041D041D041D != m364041D041D041D041D()) {
                int iM366041D041D041D = m366041D041D041D();
                if ((iM366041D041D041D * (f253041D041D041D + iM366041D041D041D)) % f251041D041D041D041D != 0) {
                    f254041D041D = 41;
                    f252041D041D041D = m366041D041D041D();
                }
                f254041D041D = m366041D041D041D();
                f252041D041D041D = 62;
            }
            return mMESuspendable.generateListRequestPayload(list, str, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object generateLogPayload$default(MMESuspendable mMESuspendable, List list, Map map, String str, Map map2, MMEConstants.MLEventType mLEventType, Continuation continuation, int i, Object obj) throws InMobileException {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generateLogPayload");
            }
            if ((i & 1) != 0) {
                list = null;
            }
            int i2 = f254041D041D;
            if (((f253041D041D041D + i2) * i2) % f251041D041D041D041D != f252041D041D041D) {
                f254041D041D = m366041D041D041D();
                f252041D041D041D = m366041D041D041D();
            }
            if ((i & 2) != 0) {
                map = null;
            }
            int i3 = f254041D041D;
            if (((f253041D041D041D + i3) * i3) % f251041D041D041D041D != m364041D041D041D041D()) {
                f254041D041D = 17;
                f252041D041D041D = m366041D041D041D();
            }
            if ((i & 4) != 0) {
                str = null;
            }
            if ((i & 8) != 0) {
                map2 = null;
            }
            if ((i & 16) != 0) {
                mLEventType = null;
            }
            return mMESuspendable.generateLogPayload(list, map, str, map2, mLEventType, continuation);
        }

        public static /* synthetic */ Object generatePendingMessagesRequest$default(MMESuspendable mMESuspendable, String str, Continuation continuation, int i, Object obj) throws InMobileException {
            int i2 = f254041D041D;
            if ((i2 * (m365041D041D041D041D() + i2)) % f251041D041D041D041D != 0) {
                f254041D041D = 68;
                f252041D041D041D = m366041D041D041D();
            }
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generatePendingMessagesRequest");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            int i3 = f254041D041D;
            if ((i3 * (f253041D041D041D + i3)) % f251041D041D041D041D != 0) {
                f254041D041D = 2;
                f252041D041D041D = 30;
            }
            return mMESuspendable.generatePendingMessagesRequest(str, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object generateRegistrationPayload$default(MMESuspendable mMESuspendable, String str, Map map, Continuation continuation, int i, Object obj) throws InMobileException {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generateRegistrationPayload");
            }
            int i2 = f254041D041D;
            int i3 = f253041D041D041D;
            int i4 = (i2 + i3) * i2;
            int i5 = f251041D041D041D041D;
            if (i4 % i5 != f252041D041D041D) {
                f254041D041D = 26;
                f252041D041D041D = 71;
            }
            if ((i & 1) != 0) {
                str = null;
            }
            int i6 = f254041D041D;
            if ((i6 * (i3 + i6)) % i5 != 0) {
                f254041D041D = m366041D041D041D();
                f252041D041D041D = 74;
            }
            if ((i & 2) != 0) {
                map = null;
            }
            return mMESuspendable.generateRegistrationPayload(str, map, continuation);
        }

        public static /* synthetic */ Object getRootDetectionState$default(MMESuspendable mMESuspendable, boolean z, Continuation continuation, int i, Object obj) throws InMobileException {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRootDetectionState");
            }
            if ((i & 1) != 0) {
                z = false;
            }
            int i2 = f254041D041D;
            if ((i2 * (f253041D041D041D + i2)) % f251041D041D041D041D != 0) {
                f254041D041D = m366041D041D041D();
                f252041D041D041D = m366041D041D041D();
            }
            return mMESuspendable.getRootDetectionState(z, continuation);
        }

        public static /* synthetic */ Object init$default(MMESuspendable mMESuspendable, String str, byte[] bArr, String str2, String str3, Continuation continuation, int i, Object obj) throws InMobileException {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: init");
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            if ((i & 8) != 0) {
                str3 = null;
            }
            int i2 = f254041D041D;
            int i3 = f253041D041D041D;
            int i4 = f251041D041D041D041D;
            if (((i2 + i3) * i2) % i4 != f252041D041D041D) {
                if ((i2 * (i3 + i2)) % i4 != 0) {
                    f254041D041D = 34;
                    f252041D041D041D = 75;
                }
                f254041D041D = 64;
                f252041D041D041D = 8;
            }
            return mMESuspendable.init(str, bArr, str2, str3, continuation);
        }

        public static /* synthetic */ Object upgrade$default(MMESuspendable mMESuspendable, String str, byte[] bArr, String str2, String str3, Continuation continuation, int i, Object obj) throws InMobileException {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: upgrade");
            }
            int i2 = f254041D041D;
            int i3 = f253041D041D041D;
            int i4 = (i2 + i3) * i2;
            int i5 = f251041D041D041D041D;
            if (i4 % i5 != f252041D041D041D) {
                f254041D041D = 66;
                f252041D041D041D = 27;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            if ((i & 8) != 0) {
                str3 = null;
            }
            int i6 = f254041D041D;
            if ((i6 * (i3 + i6)) % i5 != 0) {
                f254041D041D = 27;
                f252041D041D041D = m366041D041D041D();
            }
            return mMESuspendable.upgrade(str, bArr, str2, str3, continuation);
        }

        /* JADX INFO: renamed from: Н041D041D041DН041D041D, reason: contains not printable characters */
        public static int m363041D041D041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: Н041DН041DН041D041D, reason: contains not printable characters */
        public static int m364041D041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: НН041D041DН041D041D, reason: contains not printable characters */
        public static int m365041D041D041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: ННН041DН041D041D, reason: contains not printable characters */
        public static int m366041D041D041D() {
            return 57;
        }
    }

    Object authenticate(FragmentActivity fragmentActivity, BiometricPrompt.PromptInfo promptInfo, BiometricPrompt.AuthenticationCallback authenticationCallback, Continuation<? super Unit> continuation) throws InMobileException;

    Object generateCustomerResponsePayload(InAuthenticateMessage inAuthenticateMessage, String str, String str2, String str3, Continuation<? super byte[]> continuation) throws InMobileException;

    Object generateDeltaRequestPayload(List<String> list, String str, Continuation<? super byte[]> continuation) throws InMobileException;

    Object generateListRequestPayload(List<String> list, String str, Continuation<? super byte[]> continuation) throws InMobileException;

    Object generateLogPayload(List<String> list, Map<String, String> map, String str, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super byte[]> continuation) throws InMobileException;

    Object generatePendingMessagesRequest(String str, Continuation<? super byte[]> continuation) throws InMobileException;

    Object generateRegistrationPayload(String str, Map<String, String> map, Continuation<? super byte[]> continuation) throws InMobileException;

    Object generateUpdateDeviceTokenPayload(String str, Continuation<? super byte[]> continuation) throws InMobileException;

    Object getListVersion(String str, Continuation<? super String> continuation) throws InMobileException;

    Object getLocalModelState(MMEConstants.MLEventType mLEventType, Continuation<? super MLScoringLog> continuation) throws InMobileException;

    Object getMalwareDetectionState(Continuation<? super MalwareLog> continuation) throws InMobileException;

    MMENetworkingSuspendable getNetworking();

    Object getRootDetectionState(boolean z, Continuation<? super RootLog> continuation) throws InMobileException;

    Object handlePayload(byte[] bArr, Continuation<? super Map<String, ?>> continuation) throws InMobileException;

    Object init(String str, byte[] bArr, String str2, String str3, Continuation<? super Unit> continuation) throws InMobileException;

    Object isBiometricsEnrolled(Continuation<? super Boolean> continuation) throws InMobileException;

    Object isDeviceTokenUpdated(String str, Continuation<? super Boolean> continuation) throws InMobileException;

    Object isRegistered(Continuation<? super Boolean> continuation) throws InMobileException;

    Object requireAuthentication(FragmentActivity fragmentActivity, BiometricPrompt.PromptInfo promptInfo, Continuation<? super BiometricPrompt.AuthenticationResult> continuation) throws InMobileException;

    Object unRegister(Continuation<? super byte[]> continuation) throws InMobileException;

    @Deprecated(message = "This function is no longer necessary for SDK updates")
    Object upgrade(String str, byte[] bArr, String str2, String str3, Continuation<? super byte[]> continuation) throws InMobileException;

    Object whiteBoxCreateItem(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super Unit> continuation) throws InMobileException;

    Object whiteBoxDestroyItem(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super Unit> continuation) throws InMobileException;

    Object whiteBoxReadItem(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super byte[]> continuation) throws InMobileException;

    Object whiteBoxUpdateItem(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super Unit> continuation) throws InMobileException;
}
