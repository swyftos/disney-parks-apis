package com.coroutines;

import androidx.fragment.app.r;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s.f;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J;\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ;\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\nJ\u0013\u0010\r\u001a\u00020\fH¦@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJm\u0010\u0018\u001a\u00020\u00042\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f2\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\f\u0018\u00010\u00112\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016H¦@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001c\u001a\u00020\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010\u001f\u001a\u00020\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u001dJ\u001d\u0010!\u001a\u0004\u0018\u00010\u00022\u0006\u0010 \u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J'\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00112\u0006\u0010#\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u0004\u0018\u00010\u0004H¦@ø\u0001\u0000¢\u0006\u0004\b&\u0010\u000eJ\u001d\u0010)\u001a\u00020(2\b\b\u0002\u0010'\u001a\u00020\fH¦@ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\u001b\u0010,\u001a\u00020+2\u0006\u0010\u0017\u001a\u00020\u0016H¦@ø\u0001\u0000¢\u0006\u0004\b,\u0010-J\u0013\u0010/\u001a\u00020.H¦@ø\u0001\u0000¢\u0006\u0004\b/\u0010\u000eJ7\u00105\u001a\u00020\b2\u0006\u00100\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u00042\u0012\u00104\u001a\n\u0012\u0006\b\u0001\u0012\u00020302\"\u000203H¦@ø\u0001\u0000¢\u0006\u0004\b5\u00106J7\u00107\u001a\u00020\b2\u0006\u00100\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u00042\u0012\u00104\u001a\n\u0012\u0006\b\u0001\u0012\u00020302\"\u000203H¦@ø\u0001\u0000¢\u0006\u0004\b7\u00106J1\u00108\u001a\u0004\u0018\u00010\u00042\u0006\u00100\u001a\u00020\u00022\u0012\u00104\u001a\n\u0012\u0006\b\u0001\u0012\u00020302\"\u000203H¦@ø\u0001\u0000¢\u0006\u0004\b8\u00109J/\u0010:\u001a\u00020\b2\u0006\u00100\u001a\u00020\u00022\u0012\u00104\u001a\n\u0012\u0006\b\u0001\u0012\u00020302\"\u000203H¦@ø\u0001\u0000¢\u0006\u0004\b:\u00109J+\u0010A\u001a\u00020\b2\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=2\u0006\u0010@\u001a\u00020?H¦@ø\u0001\u0000¢\u0006\u0004\bA\u0010BJ#\u0010D\u001a\u00020C2\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=H¦@ø\u0001\u0000¢\u0006\u0004\bD\u0010EJ\u0013\u0010F\u001a\u00020\fH¦@ø\u0001\u0000¢\u0006\u0004\bF\u0010\u000eJ7\u0010H\u001a\u00020\u00042\n\b\u0002\u0010G\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011H¦@ø\u0001\u0000¢\u0006\u0004\bH\u0010IJ9\u0010O\u001a\u00020\u00042\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020\u00022\b\u0010M\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\u0002H¦@ø\u0001\u0000¢\u0006\u0004\bO\u0010PJ\u001f\u0010R\u001a\u00020\u00042\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u0002H¦@ø\u0001\u0000¢\u0006\u0004\bR\u0010\"J\u001b\u0010S\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\bS\u0010\"J\u001b\u0010T\u001a\u00020\f2\u0006\u0010G\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\bT\u0010\"R\u0014\u0010X\u001a\u00020U8&X¦\u0004¢\u0006\u0006\u001a\u0004\bV\u0010W\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006Y"}, d2 = {"Lcom/inmobile/MMESuspendable;", "", "", "accountGUID", "", "serverKeysMessage", "applicationID", "advertisingID", "", "init", "(Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upgrade", "", "isRegistered", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "logSelectionList", "", "customLog", "transactionID", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "disclosureMap", "Lcom/inmobile/MMEConstants$MLEventType;", AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, "generateLogPayload", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestSelectionList", "version", "generateListRequestPayload", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toVersion", "generateDeltaRequestPayload", "listType", "getListVersion", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opaqueObject", "handlePayload", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unRegister", "detectHiddenBinaries", "Lcom/inmobile/RootLog;", "getRootDetectionState", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/MLScoringLog;", "getLocalModelState", "(Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/MalwareLog;", "getMalwareDetectionState", "name", "data", "", "Lcom/inmobile/WhiteboxPolicy;", "policies", "whiteBoxCreateItem", "(Ljava/lang/String;[B[Lcom/inmobile/WhiteboxPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "whiteBoxUpdateItem", "whiteBoxReadItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "whiteBoxDestroyItem", "Landroidx/fragment/app/r;", "activity", "Ls/f$d;", "promptInfo", "Ls/f$a;", "callback", "authenticate", "(Landroidx/fragment/app/r;Ls/f$d;Ls/f$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ls/f$b;", "requireAuthentication", "(Landroidx/fragment/app/r;Ls/f$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isBiometricsEnrolled", "deviceToken", "generateRegistrationPayload", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/InAuthenticateMessage;", "inAuthenticateMessage", "response", "eventId", "priority", "generateCustomerResponsePayload", "(Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uID", "generatePendingMessagesRequest", "generateUpdateDeviceTokenPayload", "isDeviceTokenUpdated", "Lcom/inmobile/MMENetworkingSuspendable;", "getNetworking", "()Lcom/inmobile/MMENetworkingSuspendable;", "networking", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface MMESuspendable {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {

        /* JADX INFO: renamed from: Н041D041DНН041D041D, reason: contains not printable characters */
        public static int f261041D041D041D041D = 2;

        /* JADX INFO: renamed from: Н041DННН041D041D, reason: contains not printable characters */
        public static int f262041D041D041D = 0;

        /* JADX INFO: renamed from: НН041DНН041D041D, reason: contains not printable characters */
        public static int f263041D041D041D = 1;

        /* JADX INFO: renamed from: ННННН041D041D, reason: contains not printable characters */
        public static int f264041D041D = 87;

        public static /* synthetic */ Object generateCustomerResponsePayload$default(MMESuspendable mMESuspendable, InAuthenticateMessage inAuthenticateMessage, String str, String str2, String str3, Continuation continuation, int i, Object obj) throws InMobileException {
            int iM675041D041D041D = (m675041D041D041D() + f263041D041D041D) * m675041D041D041D();
            int i2 = f261041D041D041D041D;
            if (iM675041D041D041D % i2 != f262041D041D041D) {
                f264041D041D = 23;
                f262041D041D041D = 52;
            }
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generateCustomerResponsePayload");
            }
            if ((i & 8) != 0) {
                str3 = null;
            }
            String str4 = str3;
            int i3 = f264041D041D;
            if ((i3 * (f263041D041D041D + i3)) % i2 != 0) {
                f264041D041D = m675041D041D041D();
                f262041D041D041D = 82;
            }
            return mMESuspendable.generateCustomerResponsePayload(inAuthenticateMessage, str, str2, str4, continuation);
        }

        public static /* synthetic */ Object generateDeltaRequestPayload$default(MMESuspendable mMESuspendable, List list, String str, Continuation continuation, int i, Object obj) throws InMobileException {
            int i2 = f264041D041D;
            if ((i2 * (f263041D041D041D + i2)) % f261041D041D041D041D != 0) {
                f264041D041D = m675041D041D041D();
                f262041D041D041D = m675041D041D041D();
                int iM675041D041D041D = m675041D041D041D();
                if ((iM675041D041D041D * (m674041D041D041D041D() + iM675041D041D041D)) % f261041D041D041D041D != 0) {
                    f264041D041D = m675041D041D041D();
                    f262041D041D041D = m675041D041D041D();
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
            int i2 = f264041D041D;
            if (((f263041D041D041D + i2) * i2) % f261041D041D041D041D != m673041D041D041D041D()) {
                int iM675041D041D041D = m675041D041D041D();
                if ((iM675041D041D041D * (f263041D041D041D + iM675041D041D041D)) % f261041D041D041D041D != 0) {
                    f264041D041D = 41;
                    f262041D041D041D = m675041D041D041D();
                }
                f264041D041D = m675041D041D041D();
                f262041D041D041D = 62;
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
            int i2 = f264041D041D;
            if (((f263041D041D041D + i2) * i2) % f261041D041D041D041D != f262041D041D041D) {
                f264041D041D = m675041D041D041D();
                f262041D041D041D = m675041D041D041D();
            }
            if ((i & 2) != 0) {
                map = null;
            }
            int i3 = f264041D041D;
            if (((f263041D041D041D + i3) * i3) % f261041D041D041D041D != m673041D041D041D041D()) {
                f264041D041D = 17;
                f262041D041D041D = m675041D041D041D();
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
            int i2 = f264041D041D;
            if ((i2 * (m674041D041D041D041D() + i2)) % f261041D041D041D041D != 0) {
                f264041D041D = 68;
                f262041D041D041D = m675041D041D041D();
            }
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generatePendingMessagesRequest");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            int i3 = f264041D041D;
            if ((i3 * (f263041D041D041D + i3)) % f261041D041D041D041D != 0) {
                f264041D041D = 2;
                f262041D041D041D = 30;
            }
            return mMESuspendable.generatePendingMessagesRequest(str, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object generateRegistrationPayload$default(MMESuspendable mMESuspendable, String str, Map map, Continuation continuation, int i, Object obj) throws InMobileException {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generateRegistrationPayload");
            }
            int i2 = f264041D041D;
            int i3 = f263041D041D041D;
            int i4 = (i2 + i3) * i2;
            int i5 = f261041D041D041D041D;
            if (i4 % i5 != f262041D041D041D) {
                f264041D041D = 26;
                f262041D041D041D = 71;
            }
            if ((i & 1) != 0) {
                str = null;
            }
            int i6 = f264041D041D;
            if ((i6 * (i3 + i6)) % i5 != 0) {
                f264041D041D = m675041D041D041D();
                f262041D041D041D = 74;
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
            int i2 = f264041D041D;
            if ((i2 * (f263041D041D041D + i2)) % f261041D041D041D041D != 0) {
                f264041D041D = m675041D041D041D();
                f262041D041D041D = m675041D041D041D();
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
            int i2 = f264041D041D;
            int i3 = f263041D041D041D;
            int i4 = f261041D041D041D041D;
            if (((i2 + i3) * i2) % i4 != f262041D041D041D) {
                if ((i2 * (i3 + i2)) % i4 != 0) {
                    f264041D041D = 34;
                    f262041D041D041D = 75;
                }
                f264041D041D = 64;
                f262041D041D041D = 8;
            }
            return mMESuspendable.init(str, bArr, str2, str3, continuation);
        }

        public static /* synthetic */ Object upgrade$default(MMESuspendable mMESuspendable, String str, byte[] bArr, String str2, String str3, Continuation continuation, int i, Object obj) throws InMobileException {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: upgrade");
            }
            int i2 = f264041D041D;
            int i3 = f263041D041D041D;
            int i4 = (i2 + i3) * i2;
            int i5 = f261041D041D041D041D;
            if (i4 % i5 != f262041D041D041D) {
                f264041D041D = 66;
                f262041D041D041D = 27;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            if ((i & 8) != 0) {
                str3 = null;
            }
            int i6 = f264041D041D;
            if ((i6 * (i3 + i6)) % i5 != 0) {
                f264041D041D = 27;
                f262041D041D041D = m675041D041D041D();
            }
            return mMESuspendable.upgrade(str, bArr, str2, str3, continuation);
        }

        /* JADX INFO: renamed from: Н041D041D041DН041D041D, reason: contains not printable characters */
        public static int m672041D041D041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: Н041DН041DН041D041D, reason: contains not printable characters */
        public static int m673041D041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: НН041D041DН041D041D, reason: contains not printable characters */
        public static int m674041D041D041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: ННН041DН041D041D, reason: contains not printable characters */
        public static int m675041D041D041D() {
            return 57;
        }
    }

    @Nullable
    Object authenticate(@NotNull r rVar, @NotNull f.d dVar, @NotNull f.a aVar, @NotNull Continuation<? super Unit> continuation) throws InMobileException;

    @Nullable
    Object generateCustomerResponsePayload(@NotNull InAuthenticateMessage inAuthenticateMessage, @NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull Continuation<? super byte[]> continuation) throws InMobileException;

    @Nullable
    Object generateDeltaRequestPayload(@NotNull List<String> list, @Nullable String str, @NotNull Continuation<? super byte[]> continuation) throws InMobileException;

    @Nullable
    Object generateListRequestPayload(@NotNull List<String> list, @Nullable String str, @NotNull Continuation<? super byte[]> continuation) throws InMobileException;

    @Nullable
    Object generateLogPayload(@Nullable List<String> list, @Nullable Map<String, String> map, @Nullable String str, @Nullable Map<MMEConstants.DISCLOSURES, Boolean> map2, @Nullable MMEConstants.MLEventType mLEventType, @NotNull Continuation<? super byte[]> continuation) throws InMobileException;

    @Nullable
    Object generatePendingMessagesRequest(@Nullable String str, @NotNull Continuation<? super byte[]> continuation) throws InMobileException;

    @Nullable
    Object generateRegistrationPayload(@Nullable String str, @Nullable Map<String, String> map, @NotNull Continuation<? super byte[]> continuation) throws InMobileException;

    @Nullable
    Object generateUpdateDeviceTokenPayload(@NotNull String str, @NotNull Continuation<? super byte[]> continuation) throws InMobileException;

    @Nullable
    Object getListVersion(@NotNull String str, @NotNull Continuation<? super String> continuation) throws InMobileException;

    @Nullable
    Object getLocalModelState(@NotNull MMEConstants.MLEventType mLEventType, @NotNull Continuation<? super MLScoringLog> continuation) throws InMobileException;

    @Nullable
    Object getMalwareDetectionState(@NotNull Continuation<? super MalwareLog> continuation) throws InMobileException;

    @NotNull
    MMENetworkingSuspendable getNetworking();

    @Nullable
    Object getRootDetectionState(boolean z, @NotNull Continuation<? super RootLog> continuation) throws InMobileException;

    @Nullable
    Object handlePayload(@NotNull byte[] bArr, @NotNull Continuation<? super Map<String, ?>> continuation) throws InMobileException;

    @Nullable
    Object init(@NotNull String str, @NotNull byte[] bArr, @Nullable String str2, @Nullable String str3, @NotNull Continuation<? super Unit> continuation) throws InMobileException;

    @Nullable
    Object isBiometricsEnrolled(@NotNull Continuation<? super Boolean> continuation) throws InMobileException;

    @Nullable
    Object isDeviceTokenUpdated(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) throws InMobileException;

    @Nullable
    Object isRegistered(@NotNull Continuation<? super Boolean> continuation) throws InMobileException;

    @Nullable
    Object requireAuthentication(@NotNull r rVar, @NotNull f.d dVar, @NotNull Continuation<? super f.b> continuation) throws InMobileException;

    @Nullable
    Object unRegister(@NotNull Continuation<? super byte[]> continuation) throws InMobileException;

    @Deprecated(message = "This function is no longer necessary for SDK updates")
    @Nullable
    Object upgrade(@NotNull String str, @NotNull byte[] bArr, @Nullable String str2, @Nullable String str3, @NotNull Continuation<? super byte[]> continuation) throws InMobileException;

    @Nullable
    Object whiteBoxCreateItem(@NotNull String str, @NotNull byte[] bArr, @NotNull WhiteboxPolicy[] whiteboxPolicyArr, @NotNull Continuation<? super Unit> continuation) throws InMobileException;

    @Nullable
    Object whiteBoxDestroyItem(@NotNull String str, @NotNull WhiteboxPolicy[] whiteboxPolicyArr, @NotNull Continuation<? super Unit> continuation) throws InMobileException;

    @Nullable
    Object whiteBoxReadItem(@NotNull String str, @NotNull WhiteboxPolicy[] whiteboxPolicyArr, @NotNull Continuation<? super byte[]> continuation) throws InMobileException;

    @Nullable
    Object whiteBoxUpdateItem(@NotNull String str, @NotNull byte[] bArr, @NotNull WhiteboxPolicy[] whiteboxPolicyArr, @NotNull Continuation<? super Unit> continuation) throws InMobileException;
}
