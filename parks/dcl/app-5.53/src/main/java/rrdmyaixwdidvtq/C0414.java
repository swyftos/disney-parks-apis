package rrdmyaixwdidvtq;

import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.FragmentActivity;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.inmobile.InAuthenticateMessage;
import com.inmobile.InMobileException;
import com.inmobile.InMobileFailedException;
import com.inmobile.InvalidParameterException;
import com.inmobile.InvalidResponseException;
import com.inmobile.MMEConstants;
import com.inmobile.MMEController;
import com.inmobile.MMEControllerSuspendable;
import com.inmobile.MalwareLog;
import com.inmobile.RootLog;
import com.inmobile.WhiteboxPolicy;
import com.inmobile.uba.Uba;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒϒϒϒϒυϒ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J)\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0097@ø\u0001\u0000¢\u0006\u0002\u0010\u000fJ\u0011\u0010\u0010\u001a\u00020\u0011H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0012J)\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001eJi\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020!0 2\u0006\u0010\"\u001a\u00020\u00172\b\u0010#\u001a\u0004\u0018\u00010\u00172\b\u0010$\u001a\u0004\u0018\u00010\u00172\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010 2\b\u0010&\u001a\u0004\u0018\u00010\u00172\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0017H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010*J=\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020!0 2\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00170\u00142\b\u0010-\u001a\u0004\u0018\u00010\u0017H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010.J\u0019\u0010/\u001a\u00020\u00172\u0006\u00100\u001a\u00020\u0017H\u0096@ø\u0001\u0000¢\u0006\u0002\u00101Jc\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020!0 2\u0006\u0010\u0016\u001a\u00020\u00172\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170 2\b\u00104\u001a\u0004\u0018\u00010\u00172\u0014\u00105\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u001d\u0018\u00010 2\b\u00107\u001a\u0004\u0018\u000108H\u0096@ø\u0001\u0000¢\u0006\u0002\u00109JI\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020!0 2\u0006\u0010;\u001a\u00020\u00172\u0006\u0010<\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010=\u001a\u0004\u0018\u00010\u00172\b\u0010>\u001a\u0004\u0018\u00010\u0017H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010?Ju\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020!0 2\u0006\u0010\u0016\u001a\u00020\u00172\u000e\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00142\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010 2\b\u00104\u001a\u0004\u0018\u00010\u00172\u0014\u00105\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u001d\u0018\u00010 2\b\u00107\u001a\u0004\u0018\u000108H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010BJ\u0019\u0010C\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0096@ø\u0001\u0000¢\u0006\u0002\u00101J#\u0010D\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u0017H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0019J5\u0010E\u001a\u00020\b2\u0006\u0010F\u001a\u00020\u00172\u0006\u0010G\u001a\u00020(2\u0012\u0010H\u001a\n\u0012\u0006\b\u0001\u0012\u00020J0I\"\u00020JH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010KJ-\u0010L\u001a\u00020\b2\u0006\u0010F\u001a\u00020\u00172\u0012\u0010H\u001a\n\u0012\u0006\b\u0001\u0012\u00020J0I\"\u00020JH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010MJ-\u0010N\u001a\u00020(2\u0006\u0010F\u001a\u00020\u00172\u0012\u0010H\u001a\n\u0012\u0006\b\u0001\u0012\u00020J0I\"\u00020JH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010MJ5\u0010O\u001a\u00020\b2\u0006\u0010F\u001a\u00020\u00172\u0006\u0010G\u001a\u00020(2\u0012\u0010H\u001a\n\u0012\u0006\b\u0001\u0012\u00020J0I\"\u00020JH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010KR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006P"}, d2 = {"Lcom/inmobile/sse/MMEControllerSuspendableImpl;", "Lcom/inmobile/MMEControllerSuspendable;", "apiCore", "Lcom/inmobile/sse/core/api/ApiCore;", "delegate", "Lcom/inmobile/sse/MMECommon;", "(Lcom/inmobile/sse/core/api/ApiCore;Lcom/inmobile/sse/MMECommon;)V", "authenticate", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "promptInfo", "Landroidx/biometric/BiometricPrompt$PromptInfo;", "callback", "Landroidx/biometric/BiometricPrompt$AuthenticationCallback;", "(Landroidx/fragment/app/FragmentActivity;Landroidx/biometric/BiometricPrompt$PromptInfo;Landroidx/biometric/BiometricPrompt$AuthenticationCallback;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMalwareDetectionState", "Lcom/inmobile/MalwareLog;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPendingMessagesFromServer", "", "Lcom/inmobile/InAuthenticateMessage;", "serverURL", "", "uID", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRootDetectionState", "Lcom/inmobile/RootLog;", "findHiddenBinaries", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initiate", "", "", "accountGUID", "advertisingID", "applicationID", "customMap", "deviceToken", "serverKeysMessage", "", "serverUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;[BLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestListUpdate", "requestSelectionList", "deltaVersion", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestListVersion", "signatureFile", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendCustomLog", "customLogMap", "transactionId", "disclosureMap", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "eventType", "Lcom/inmobile/MMEConstants$MLEventType;", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendCustomerResponse", "response", "inAuthenticateMessage", "eventId", "priority", "(Ljava/lang/String;Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendLogs", "logSelectionList", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unregister", "updateDeviceToken", "whiteBoxCreateItem", "filename", "data", "policies", "", "Lcom/inmobile/WhiteboxPolicy;", "(Ljava/lang/String;[B[Lcom/inmobile/WhiteboxPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "whiteBoxDestroyItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "whiteBoxReadItem", "whiteBoxUpdateItem", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class C0414 implements MMEControllerSuspendable {

    /* JADX INFO: renamed from: а0430аа0430а0430, reason: contains not printable characters */
    public static int f1681043004300430 = 8;

    /* JADX INFO: renamed from: аа04300430аа0430, reason: contains not printable characters */
    public static int f1682043004300430 = 0;

    /* JADX INFO: renamed from: аа0430а0430а0430, reason: contains not printable characters */
    public static int f1683043004300430 = 1;

    /* JADX INFO: renamed from: аааа0430а0430, reason: contains not printable characters */
    public static int f168404300430 = 2;

    /* JADX INFO: renamed from: і0456і04560456іі, reason: contains not printable characters */
    private final C0356 f1685045604560456;

    /* JADX INFO: renamed from: іі045604560456іі, reason: contains not printable characters */
    private final C0121 f1686045604560456;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒϒϒϒϒυϒ$ϒυυυυυϒ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$whiteBoxReadItem$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0415 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ь042C042C042CЬ042CЬ, reason: contains not printable characters */
        public final /* synthetic */ String f1687042C042C042C042C;

        /* JADX INFO: renamed from: Ь042CЬ042CЬ042CЬ, reason: contains not printable characters */
        public int f1688042C042C042C;

        /* JADX INFO: renamed from: ЬЬЬЬ042C042CЬ, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f1690042C042C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0415(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0415> continuation) {
            super(1, continuation);
            this.f1687042C042C042C042C = str;
            this.f1690042C042C = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: И041804180418ИИ0418, reason: contains not printable characters */
        public static int m36140418041804180418() {
            return 97;
        }

        /* JADX INFO: renamed from: И0418ИИ0418И0418, reason: contains not printable characters */
        public static int m3615041804180418() {
            return 2;
        }

        /* JADX INFO: renamed from: ИИ0418И0418И0418, reason: contains not printable characters */
        public static int m3616041804180418() {
            return 0;
        }

        /* JADX INFO: renamed from: ИИИИ0418И0418, reason: contains not printable characters */
        public static int m361704180418() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM36140418041804180418 = m36140418041804180418();
            int iM361704180418 = (iM36140418041804180418 * (m361704180418() + iM36140418041804180418)) % m3615041804180418();
            C0415 c0415 = C0414.this.new C0415(this.f1687042C042C042C042C, this.f1690042C042C, continuation);
            int iM36140418041804180419 = ((m36140418041804180418() + m361704180418()) * m36140418041804180418()) % m3615041804180418();
            m3616041804180418();
            return c0415;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM36140418041804180418 = ((m36140418041804180418() + m361704180418()) * m36140418041804180418()) % m3615041804180418();
            m3616041804180418();
            return m3618045C045C045C((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        public final Object invokeSuspend(Object obj) throws InvalidParameterException, InMobileException, InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1688042C042C042C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C0356 c0356M3612045C045C045C045C = C0414.m3612045C045C045C045C(C0414.this);
            String str = this.f1687042C042C042C042C;
            WhiteboxPolicy[] whiteboxPolicyArr = this.f1690042C042C;
            Object[] objArrCopyOf = Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            int iM36140418041804180418 = m36140418041804180418();
            if ((iM36140418041804180418 * (m361704180418() + iM36140418041804180418)) % m3615041804180418() != 0) {
                int iM36140418041804180419 = m36140418041804180418();
                int iM361704180418 = (iM36140418041804180419 * (m361704180418() + iM36140418041804180419)) % m3615041804180418();
            }
            this.f1688042C042C042C = 1;
            Object objM3361046B046B = c0356M3612045C045C045C045C.m3361046B046B(str, (WhiteboxPolicy[]) objArrCopyOf, this);
            return objM3361046B046B == coroutine_suspended ? coroutine_suspended : objM3361046B046B;
        }

        /* JADX INFO: renamed from: ќ045Cќќ045C045Cќ, reason: contains not printable characters */
        public final Object m3618045C045C045C(Continuation<? super byte[]> continuation) {
            C0415 c0415Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM36140418041804180418 = m36140418041804180418();
            int iM36140418041804180419 = m36140418041804180418();
            int iM361704180418 = (iM36140418041804180419 * (m361704180418() + iM36140418041804180419)) % m3615041804180418();
            int iM361704180419 = ((iM36140418041804180418 + m361704180418()) * m36140418041804180418()) % m3615041804180418();
            m3616041804180418();
            return c0415Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒϒϒϒϒυϒ$ϒυυυϒυϒ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$requestListVersion$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0416 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: і04560456і0456і0456, reason: contains not printable characters */
        public int f16910456045604560456;

        /* JADX INFO: renamed from: і0456і04560456і0456, reason: contains not printable characters */
        public final /* synthetic */ String f16920456045604560456;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0416(String str, Continuation<? super C0416> continuation) {
            super(1, continuation);
            this.f16920456045604560456 = str;
        }

        /* JADX INFO: renamed from: И041804180418ИИИ, reason: contains not printable characters */
        public static int m3619041804180418() {
            return 98;
        }

        /* JADX INFO: renamed from: И0418ИИ0418ИИ, reason: contains not printable characters */
        public static int m362004180418() {
            return 1;
        }

        /* JADX INFO: renamed from: ИИ0418И0418ИИ, reason: contains not printable characters */
        public static int m362104180418() {
            return 2;
        }

        /* JADX INFO: renamed from: ИИИИ0418ИИ, reason: contains not printable characters */
        public static int m36220418() {
            return 0;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0416 c0416 = C0414.this.new C0416(this.f16920456045604560456, continuation);
            int iM3619041804180418 = m3619041804180418();
            int iM3619041804180419 = ((m3619041804180418() + m362004180418()) * m3619041804180418()) % m362104180418();
            m36220418();
            int iM362004180418 = (iM3619041804180418 * (m362004180418() + iM3619041804180418)) % m362104180418();
            return c0416;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM3619041804180418 = ((m3619041804180418() + m362004180418()) * m3619041804180418()) % m362104180418();
            m36220418();
            return m3623045C045C((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        public final Object invokeSuspend(Object obj) throws InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f16910456045604560456;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0356 c0356M3612045C045C045C045C = C0414.m3612045C045C045C045C(C0414.this);
                String str = this.f16920456045604560456;
                this.f16910456045604560456 = 1;
                obj = c0356M3612045C045C045C045C.m33460429042904290429(str, this);
                if (obj == coroutine_suspended) {
                    int iM3619041804180418 = ((m3619041804180418() + m362004180418()) * m3619041804180418()) % m362104180418();
                    m36220418();
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String str2 = (String) obj;
            int iM3619041804180419 = m3619041804180418();
            int iM362004180418 = (iM3619041804180419 * (m362004180418() + iM3619041804180419)) % m362104180418();
            if (str2 != null) {
                return str2;
            }
            throw new InMobileFailedException("MISSING_SIGFILE", "Could not find a valid sigfile");
        }

        /* JADX INFO: renamed from: ќ045Cќќќ045Cќ, reason: contains not printable characters */
        public final Object m3623045C045C(Continuation<? super String> continuation) {
            int iM3619041804180418 = ((m3619041804180418() + m362004180418()) * m3619041804180418()) % m362104180418();
            m36220418();
            int iM3619041804180419 = m3619041804180418();
            int iM362004180418 = (iM3619041804180419 * (m362004180418() + iM3619041804180419)) % m362104180418();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒϒϒϒϒυϒ$ϒυυϒυυϒ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$unregister$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0417 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Ь042C042C042CЬЬЬ, reason: contains not printable characters */
        public final /* synthetic */ String f1694042C042C042C;

        /* JADX INFO: renamed from: Ь042CЬ042CЬЬЬ, reason: contains not printable characters */
        public int f1695042C042C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0417(String str, Continuation<? super C0417> continuation) {
            super(1, continuation);
            this.f1694042C042C042C = str;
        }

        /* JADX INFO: renamed from: И041804180418И0418И, reason: contains not printable characters */
        public static int m36240418041804180418() {
            return 64;
        }

        /* JADX INFO: renamed from: И0418ИИ04180418И, reason: contains not printable characters */
        public static int m3625041804180418() {
            return 2;
        }

        /* JADX INFO: renamed from: ИИ0418И04180418И, reason: contains not printable characters */
        public static int m3626041804180418() {
            return 0;
        }

        /* JADX INFO: renamed from: ИИИИ04180418И, reason: contains not printable characters */
        public static int m362704180418() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0417 c0417 = C0414.this.new C0417(this.f1694042C042C042C, continuation);
            if (((m36240418041804180418() + m362704180418()) * m36240418041804180418()) % m3625041804180418() != m3626041804180418()) {
                int iM36240418041804180418 = m36240418041804180418();
                int iM362704180418 = (iM36240418041804180418 * (m362704180418() + iM36240418041804180418)) % m3625041804180418();
            }
            return c0417;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM36240418041804180418 = ((m36240418041804180418() + m362704180418()) * m36240418041804180418()) % m3625041804180418();
            m3626041804180418();
            return m3628045C045C045C((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM36240418041804180418 = ((m36240418041804180418() + m362704180418()) * m36240418041804180418()) % m3625041804180418();
            m3626041804180418();
            int i = this.f1695042C042C;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0121 c0121M3613045C045C045C = C0414.m3613045C045C045C(C0414.this);
                String str = this.f1694042C042C042C;
                this.f1695042C042C = 1;
                if (c0121M3613045C045C045C.m2228045C045C(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                int iM36240418041804180419 = m36240418041804180418();
                int iM362704180418 = (iM36240418041804180419 * (m362704180418() + iM36240418041804180419)) % m3625041804180418();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ќ045Cќ045Cќ045Cќ, reason: contains not printable characters */
        public final Object m3628045C045C045C(Continuation<? super Unit> continuation) {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM36240418041804180418 = ((m36240418041804180418() + m362704180418()) * m36240418041804180418()) % m3625041804180418();
            m3626041804180418();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒϒϒϒϒυϒ$ϒυυϒϒυϒ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/inmobile/InAuthenticateMessage;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$getPendingMessagesFromServer$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {243}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0418 extends SuspendLambda implements Function1<Continuation<? super List<? extends InAuthenticateMessage>>, Object> {

        /* JADX INFO: renamed from: і0456іі04560456і, reason: contains not printable characters */
        public final /* synthetic */ String f1698045604560456;

        /* JADX INFO: renamed from: іі04560456і0456і, reason: contains not printable characters */
        public int f1699045604560456;

        /* JADX INFO: renamed from: іііі04560456і, reason: contains not printable characters */
        public final /* synthetic */ String f170004560456;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0418(String str, String str2, Continuation<? super C0418> continuation) {
            super(1, continuation);
            this.f170004560456 = str;
            this.f1698045604560456 = str2;
        }

        /* JADX INFO: renamed from: а043004300430а04300430, reason: contains not printable characters */
        public static int m362904300430043004300430() {
            return 1;
        }

        /* JADX INFO: renamed from: а0430а0430а04300430, reason: contains not printable characters */
        public static int m36300430043004300430() {
            return 91;
        }

        /* JADX INFO: renamed from: аа04300430а04300430, reason: contains not printable characters */
        public static int m36310430043004300430() {
            return 0;
        }

        /* JADX INFO: renamed from: аааа043004300430, reason: contains not printable characters */
        public static int m3632043004300430() {
            return 2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0418 c0418 = C0414.this.new C0418(this.f170004560456, this.f1698045604560456, continuation);
            int iM36300430043004300430 = m36300430043004300430();
            int iM362904300430043004300430 = (iM36300430043004300430 * (m362904300430043004300430() + iM36300430043004300430)) % m3632043004300430();
            return c0418;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Object objM3633045C045C045C = m3633045C045C045C((Continuation) obj);
            int iM36300430043004300430 = m36300430043004300430();
            if ((iM36300430043004300430 * (m362904300430043004300430() + iM36300430043004300430)) % m3632043004300430() != 0) {
                int iM36300430043004300431 = m36300430043004300430();
                int iM362904300430043004300430 = (iM36300430043004300431 * (m362904300430043004300430() + iM36300430043004300431)) % m3632043004300430();
            }
            return objM3633045C045C045C;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidResponseException */
        public final Object invokeSuspend(Object obj) throws InvalidParameterException, InvalidResponseException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1699045604560456;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0121 c0121M3613045C045C045C = C0414.m3613045C045C045C(C0414.this);
                String str = this.f170004560456;
                String str2 = this.f1698045604560456;
                this.f1699045604560456 = 1;
                Object objM2229045C = c0121M3613045C045C045C.m2229045C(str, str2, this);
                return objM2229045C == coroutine_suspended ? coroutine_suspended : objM2229045C;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                int iM36300430043004300430 = ((m36300430043004300430() + m362904300430043004300430()) * m36300430043004300430()) % m3632043004300430();
                m36310430043004300430();
                return obj;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            int iM36300430043004300431 = m36300430043004300430();
            int iM362904300430043004300430 = (iM36300430043004300431 * (m362904300430043004300430() + iM36300430043004300431)) % m3632043004300430();
            throw illegalStateException;
        }

        /* JADX INFO: renamed from: ќ045Cќ045C045Cќќ, reason: contains not printable characters */
        public final Object m3633045C045C045C(Continuation<? super List<InAuthenticateMessage>> continuation) {
            int iM36300430043004300430 = ((m36300430043004300430() + m362904300430043004300430()) * m36300430043004300430()) % m3632043004300430();
            m36310430043004300430();
            C0418 c0418Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM36300430043004300431 = ((m36300430043004300430() + m362904300430043004300430()) * m36300430043004300430()) % m3632043004300430();
            m36310430043004300430();
            return c0418Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒϒϒϒϒυϒ$ϒυϒυυυϒ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$whiteBoxCreateItem$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {174}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0419 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Ь042C042C042C042CЬЬ, reason: contains not printable characters */
        public final /* synthetic */ byte[] f1701042C042C042C042C;

        /* JADX INFO: renamed from: ЬЬ042C042C042CЬЬ, reason: contains not printable characters */
        public final /* synthetic */ String f1703042C042C042C;

        /* JADX INFO: renamed from: ЬЬЬ042C042CЬЬ, reason: contains not printable characters */
        public int f1704042C042C;

        /* JADX INFO: renamed from: ЬЬЬЬЬ042CЬ, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f1705042C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0419(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0419> continuation) {
            super(1, continuation);
            this.f1703042C042C042C = str;
            this.f1701042C042C042C042C = bArr;
            this.f1705042C = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: И04180418041804180418И, reason: contains not printable characters */
        public static int m363404180418041804180418() {
            return 12;
        }

        /* JADX INFO: renamed from: И0418ИИИИ0418, reason: contains not printable characters */
        public static int m363504180418() {
            return 1;
        }

        /* JADX INFO: renamed from: ИИ0418ИИИ0418, reason: contains not printable characters */
        public static int m363604180418() {
            return 2;
        }

        /* JADX INFO: renamed from: ИИИИИИ0418, reason: contains not printable characters */
        public static int m36370418() {
            return 0;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0419 c0419 = C0414.this.new C0419(this.f1703042C042C042C, this.f1701042C042C042C042C, this.f1705042C, continuation);
            if (((m363404180418041804180418() + m363504180418()) * m363404180418041804180418()) % m363604180418() != m36370418()) {
                int iM363404180418041804180418 = m363404180418041804180418();
                int iM363504180418 = (iM363404180418041804180418 * (m363504180418() + iM363404180418041804180418)) % m363604180418();
            }
            return c0419;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m363404180418041804180418() + m363504180418()) * m363404180418041804180418()) % m363604180418() != m36370418()) {
                int iM363404180418041804180418 = ((m363404180418041804180418() + m363504180418()) * m363404180418041804180418()) % m363604180418();
                m36370418();
            }
            return m3638045C045C045C045C((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            if (((m363404180418041804180418() + m363504180418()) * m363404180418041804180418()) % m363604180418() != m36370418()) {
                int iM363404180418041804180418 = ((m363404180418041804180418() + m363504180418()) * m363404180418041804180418()) % m363604180418();
                m36370418();
            }
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1704042C042C;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0356 c0356M3612045C045C045C045C = C0414.m3612045C045C045C045C(C0414.this);
                String str = this.f1703042C042C042C;
                byte[] bArr = this.f1701042C042C042C042C;
                WhiteboxPolicy[] whiteboxPolicyArr = this.f1705042C;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.f1704042C042C = 1;
                if (c0356M3612045C045C045C045C.m3360046B046B(str, bArr, whiteboxPolicyArr2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ќ045C045C045Cќ045Cќ, reason: contains not printable characters */
        public final Object m3638045C045C045C045C(Continuation<? super Unit> continuation) {
            if (((m363404180418041804180418() + m363504180418()) * m363404180418041804180418()) % m363604180418() != m36370418()) {
                int iM363404180418041804180418 = m363404180418041804180418();
                int iM363504180418 = (iM363404180418041804180418 * (m363504180418() + iM363404180418041804180418)) % m363604180418();
            }
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒϒϒϒϒυϒ$ϒυϒυϒυϒ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$initiate$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {DelegateType.RESERVATION_IMAGE_FOOTER}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0420 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: і04560456045604560456і, reason: contains not printable characters */
        public final /* synthetic */ String f170604560456045604560456;

        /* JADX INFO: renamed from: і04560456ііі0456, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f1707045604560456;

        /* JADX INFO: renamed from: і0456і045604560456і, reason: contains not printable characters */
        public int f17080456045604560456;

        /* JADX INFO: renamed from: і0456і0456іі0456, reason: contains not printable characters */
        public final /* synthetic */ String f1709045604560456;

        /* JADX INFO: renamed from: і0456іііі0456, reason: contains not printable characters */
        public final /* synthetic */ String f171004560456;

        /* JADX INFO: renamed from: іі0456ііі0456, reason: contains not printable characters */
        public final /* synthetic */ String f171204560456;

        /* JADX INFO: renamed from: ііі0456іі0456, reason: contains not printable characters */
        public final /* synthetic */ String f171304560456;

        /* JADX INFO: renamed from: іііііі0456, reason: contains not printable characters */
        public final /* synthetic */ byte[] f17140456;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0420(String str, byte[] bArr, String str2, String str3, Map<String, String> map, String str4, String str5, Continuation<? super C0420> continuation) {
            super(1, continuation);
            this.f170604560456045604560456 = str;
            this.f17140456 = bArr;
            this.f171004560456 = str2;
            this.f171204560456 = str3;
            this.f1707045604560456 = map;
            this.f171304560456 = str4;
            this.f1709045604560456 = str5;
        }

        /* JADX INFO: renamed from: И0418ИИИИИ, reason: contains not printable characters */
        public static int m36390418() {
            return 1;
        }

        /* JADX INFO: renamed from: ИИ0418ИИИИ, reason: contains not printable characters */
        public static int m36400418() {
            return 2;
        }

        /* JADX INFO: renamed from: а0430а0430043004300430, reason: contains not printable characters */
        public static int m364104300430043004300430() {
            return 31;
        }

        /* JADX INFO: renamed from: аа04300430043004300430, reason: contains not printable characters */
        public static int m364204300430043004300430() {
            return 0;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0420 c0420 = C0414.this.new C0420(this.f170604560456045604560456, this.f17140456, this.f171004560456, this.f171204560456, this.f1707045604560456, this.f171304560456, this.f1709045604560456, continuation);
            if (((m364104300430043004300430() + m36390418()) * m364104300430043004300430()) % m36400418() != m364204300430043004300430()) {
                int iM364104300430043004300430 = ((m364104300430043004300430() + m36390418()) * m364104300430043004300430()) % m36400418();
                m364204300430043004300430();
            }
            return c0420;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM364104300430043004300430 = ((m364104300430043004300430() + m36390418()) * m364104300430043004300430()) % m36400418();
            m364204300430043004300430();
            return m3643045C045C045C045C((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            int iM364104300430043004300430 = m364104300430043004300430();
            int iM36390418 = (iM364104300430043004300430 * (m36390418() + iM364104300430043004300430)) % m36400418();
            int iM364104300430043004300431 = ((m364104300430043004300430() + m36390418()) * m364104300430043004300430()) % m36400418();
            m364204300430043004300430();
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f17080456045604560456;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C0121 c0121M3613045C045C045C = C0414.m3613045C045C045C(C0414.this);
            String str = this.f170604560456045604560456;
            byte[] bArr = this.f17140456;
            String str2 = this.f171004560456;
            String str3 = this.f171204560456;
            Map<String, String> map = this.f1707045604560456;
            String str4 = this.f171304560456;
            String str5 = this.f1709045604560456;
            this.f17080456045604560456 = 1;
            Object objM2232045C = c0121M3613045C045C045C.m2232045C(str, bArr, str2, str3, map, str4, str5, this);
            return objM2232045C == coroutine_suspended ? coroutine_suspended : objM2232045C;
        }

        /* JADX INFO: renamed from: ќ045C045C045C045Cќќ, reason: contains not printable characters */
        public final Object m3643045C045C045C045C(Continuation<? super Map<String, ?>> continuation) {
            C0420 c0420Create = create(continuation);
            int iM364104300430043004300430 = m364104300430043004300430();
            int iM36390418 = m36390418();
            int iM364104300430043004300431 = m364104300430043004300430();
            int iM36390419 = (iM364104300430043004300431 * (m36390418() + iM364104300430043004300431)) % m36400418();
            int iM36400418 = (iM364104300430043004300430 * (iM36390418 + iM364104300430043004300430)) % m36400418();
            return c0420Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒϒϒϒϒυϒ$ϒυϒϒυυϒ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$sendCustomerResponse$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {258}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0421 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: і045604560456і04560456, reason: contains not printable characters */
        public final /* synthetic */ InAuthenticateMessage f171504560456045604560456;

        /* JADX INFO: renamed from: і0456іі045604560456, reason: contains not printable characters */
        public final /* synthetic */ String f17170456045604560456;

        /* JADX INFO: renamed from: іі04560456і04560456, reason: contains not printable characters */
        public final /* synthetic */ String f17180456045604560456;

        /* JADX INFO: renamed from: іі0456і045604560456, reason: contains not printable characters */
        public final /* synthetic */ String f17190456045604560456;

        /* JADX INFO: renamed from: ііі0456і04560456, reason: contains not printable characters */
        public int f1720045604560456;

        /* JADX INFO: renamed from: іііі045604560456, reason: contains not printable characters */
        public final /* synthetic */ String f1721045604560456;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0421(String str, InAuthenticateMessage inAuthenticateMessage, String str2, String str3, String str4, Continuation<? super C0421> continuation) {
            super(1, continuation);
            this.f17180456045604560456 = str;
            this.f171504560456045604560456 = inAuthenticateMessage;
            this.f1721045604560456 = str2;
            this.f17170456045604560456 = str3;
            this.f17190456045604560456 = str4;
        }

        /* JADX INFO: renamed from: И0418041804180418ИИ, reason: contains not printable characters */
        public static int m36440418041804180418() {
            return 18;
        }

        /* JADX INFO: renamed from: И0418ИИИ0418И, reason: contains not printable characters */
        public static int m364504180418() {
            return 2;
        }

        /* JADX INFO: renamed from: ИИ0418ИИ0418И, reason: contains not printable characters */
        public static int m364604180418() {
            return 0;
        }

        /* JADX INFO: renamed from: ИИИИИ0418И, reason: contains not printable characters */
        public static int m36470418() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0421 c0421 = C0414.this.new C0421(this.f17180456045604560456, this.f171504560456045604560456, this.f1721045604560456, this.f17170456045604560456, this.f17190456045604560456, continuation);
            int iM36440418041804180418 = ((m36440418041804180418() + m36470418()) * m36440418041804180418()) % m364504180418();
            m364604180418();
            return c0421;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m36440418041804180418() + m36470418()) * m36440418041804180418()) % m364504180418() != m364604180418()) {
                int iM36440418041804180418 = ((m36440418041804180418() + m36470418()) * m36440418041804180418()) % m364504180418();
                m364604180418();
            }
            return m3648045C045C045C((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidResponseException */
        public final Object invokeSuspend(Object obj) throws InvalidParameterException, InvalidResponseException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1720045604560456;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            int iM36440418041804180418 = m36440418041804180418();
            int iM36470418 = (iM36440418041804180418 * (m36470418() + iM36440418041804180418)) % m364504180418();
            ResultKt.throwOnFailure(obj);
            C0121 c0121M3613045C045C045C = C0414.m3613045C045C045C(C0414.this);
            String str = this.f17180456045604560456;
            InAuthenticateMessage inAuthenticateMessage = this.f171504560456045604560456;
            String str2 = this.f1721045604560456;
            String str3 = this.f17170456045604560456;
            String str4 = this.f17190456045604560456;
            this.f1720045604560456 = 1;
            Object objM2230045C045C = c0121M3613045C045C045C.m2230045C045C(str, inAuthenticateMessage, str2, str3, str4, this);
            int iM36440418041804180419 = m36440418041804180418();
            int iM36470419 = (iM36440418041804180419 * (m36470418() + iM36440418041804180419)) % m364504180418();
            return objM2230045C045C == coroutine_suspended ? coroutine_suspended : objM2230045C045C;
        }

        /* JADX INFO: renamed from: ќ045C045Cќќ045Cќ, reason: contains not printable characters */
        public final Object m3648045C045C045C(Continuation<? super Map<String, ?>> continuation) {
            C0421 c0421Create = create(continuation);
            int iM36440418041804180418 = ((m36440418041804180418() + m36470418()) * m36440418041804180418()) % m364504180418();
            m364604180418();
            Unit unit = Unit.INSTANCE;
            int iM36440418041804180419 = ((m36440418041804180418() + m36470418()) * m36440418041804180418()) % m364504180418();
            m364604180418();
            return c0421Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒϒϒϒϒυϒ$ϒυϒϒϒυϒ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$authenticate$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0422 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: і0456045604560456іі, reason: contains not printable characters */
        public int f17220456045604560456;

        /* JADX INFO: renamed from: і04560456іі0456і, reason: contains not printable characters */
        public final /* synthetic */ BiometricPrompt.AuthenticationCallback f1723045604560456;

        /* JADX INFO: renamed from: і0456ііі0456і, reason: contains not printable characters */
        public final /* synthetic */ FragmentActivity f172404560456;

        /* JADX INFO: renamed from: іі0456іі0456і, reason: contains not printable characters */
        public final /* synthetic */ BiometricPrompt.PromptInfo f172504560456;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0422(FragmentActivity fragmentActivity, BiometricPrompt.PromptInfo promptInfo, BiometricPrompt.AuthenticationCallback authenticationCallback, Continuation<? super C0422> continuation) {
            super(1, continuation);
            this.f172404560456 = fragmentActivity;
            this.f172504560456 = promptInfo;
            this.f1723045604560456 = authenticationCallback;
        }

        /* JADX INFO: renamed from: а0430043004300430а0430, reason: contains not printable characters */
        public static int m364904300430043004300430() {
            return 1;
        }

        /* JADX INFO: renamed from: а0430а04300430а0430, reason: contains not printable characters */
        public static int m36500430043004300430() {
            return 75;
        }

        /* JADX INFO: renamed from: аа043004300430а0430, reason: contains not printable characters */
        public static int m36510430043004300430() {
            return 0;
        }

        /* JADX INFO: renamed from: ааааа04300430, reason: contains not printable characters */
        public static int m365204300430() {
            return 2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            if (((m36500430043004300430() + m364904300430043004300430()) * m36500430043004300430()) % m365204300430() != m36510430043004300430()) {
                int iM36500430043004300430 = m36500430043004300430();
                int iM364904300430043004300430 = (iM36500430043004300430 * (m364904300430043004300430() + iM36500430043004300430)) % m365204300430();
            }
            return C0414.this.new C0422(this.f172404560456, this.f172504560456, this.f1723045604560456, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m36500430043004300430() + m364904300430043004300430()) * m36500430043004300430()) % m365204300430() != m36510430043004300430()) {
                int iM36500430043004300430 = m36500430043004300430();
                int iM364904300430043004300430 = (iM36500430043004300430 * (m364904300430043004300430() + iM36500430043004300430)) % m365204300430();
            }
            return m3653045C045C045C((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        public final Object invokeSuspend(Object obj) throws InMobileFailedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM36500430043004300430 = ((m36500430043004300430() + m364904300430043004300430()) * m36500430043004300430()) % m365204300430();
            m36510430043004300430();
            if (this.f17220456045604560456 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0414.m3612045C045C045C045C(C0414.this).m33520429042904290429(this.f172404560456, this.f172504560456, this.f1723045604560456);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ќ045C045Cќ045Cќќ, reason: contains not printable characters */
        public final Object m3653045C045C045C(Continuation<? super Unit> continuation) {
            C0422 c0422Create = create(continuation);
            int iM36500430043004300430 = ((m36500430043004300430() + m364904300430043004300430()) * m36500430043004300430()) % m365204300430();
            m36510430043004300430();
            int iM36500430043004300431 = ((m36500430043004300430() + m364904300430043004300430()) * m36500430043004300430()) % m365204300430();
            m36510430043004300430();
            return c0422Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒϒϒϒϒυϒ$ϒϒυυυυϒ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$whiteBoxDestroyItem$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {201}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0423 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Ь042C042CЬЬ042CЬ, reason: contains not printable characters */
        public final /* synthetic */ String f1727042C042C042C;

        /* JADX INFO: renamed from: Ь042CЬЬЬ042CЬ, reason: contains not printable characters */
        public int f1728042C042C;

        /* JADX INFO: renamed from: ЬЬЬ042CЬ042CЬ, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f1730042C042C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0423(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0423> continuation) {
            super(1, continuation);
            this.f1727042C042C042C = str;
            this.f1730042C042C = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: И04180418ИИИ0418, reason: contains not printable characters */
        public static int m3654041804180418() {
            return 30;
        }

        /* JADX INFO: renamed from: И0418И0418ИИ0418, reason: contains not printable characters */
        public static int m3655041804180418() {
            return 1;
        }

        /* JADX INFO: renamed from: ИИ04180418ИИ0418, reason: contains not printable characters */
        public static int m3656041804180418() {
            return 2;
        }

        /* JADX INFO: renamed from: ИИИ0418ИИ0418, reason: contains not printable characters */
        public static int m365704180418() {
            return 0;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0423 c0423 = C0414.this.new C0423(this.f1727042C042C042C, this.f1730042C042C, continuation);
            int iM3654041804180418 = ((m3654041804180418() + m3655041804180418()) * m3654041804180418()) % m3656041804180418();
            m365704180418();
            int iM3654041804180419 = ((m3654041804180418() + m3655041804180418()) * m3654041804180418()) % m3656041804180418();
            m365704180418();
            return c0423;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Continuation<? super Unit> continuation = (Continuation) obj;
            if (((m3654041804180418() + m3655041804180418()) * m3654041804180418()) % m3656041804180418() != m365704180418()) {
                int iM3654041804180418 = m3654041804180418();
                int iM3655041804180418 = (iM3654041804180418 * (m3655041804180418() + iM3654041804180418)) % m3656041804180418();
            }
            return m3658045C045C(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM3654041804180418 = ((m3654041804180418() + m3655041804180418()) * m3654041804180418()) % m3656041804180418();
            m365704180418();
            int i = this.f1728042C042C;
            if (i == 0) {
                int iM3654041804180419 = ((m3654041804180418() + m3655041804180418()) * m3654041804180418()) % m3656041804180418();
                m365704180418();
                ResultKt.throwOnFailure(obj);
                C0356 c0356M3612045C045C045C045C = C0414.m3612045C045C045C045C(C0414.this);
                String str = this.f1727042C042C042C;
                WhiteboxPolicy[] whiteboxPolicyArr = this.f1730042C042C;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.f1728042C042C = 1;
                if (c0356M3612045C045C045C045C.m3364046B(str, whiteboxPolicyArr2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ќќќќ045C045Cќ, reason: contains not printable characters */
        public final Object m3658045C045C(Continuation<? super Unit> continuation) {
            int iM3654041804180418 = ((m3654041804180418() + m3655041804180418()) * m3654041804180418()) % m3656041804180418();
            m365704180418();
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM3654041804180419 = m3654041804180418();
            int iM3655041804180418 = (iM3654041804180419 * (m3655041804180418() + iM3654041804180419)) % m3656041804180418();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒϒϒϒϒυϒ$ϒϒυυϒυϒ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$requestListUpdate$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {143}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0424 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: і0456іі0456і0456, reason: contains not printable characters */
        public final /* synthetic */ String f1732045604560456;

        /* JADX INFO: renamed from: іі04560456іі0456, reason: contains not printable characters */
        public int f1733045604560456;

        /* JADX INFO: renamed from: іі0456і0456і0456, reason: contains not printable characters */
        public final /* synthetic */ String f1734045604560456;

        /* JADX INFO: renamed from: іііі0456і0456, reason: contains not printable characters */
        public final /* synthetic */ List<String> f173504560456;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0424(List<String> list, String str, String str2, Continuation<? super C0424> continuation) {
            super(1, continuation);
            this.f173504560456 = list;
            this.f1732045604560456 = str;
            this.f1734045604560456 = str2;
        }

        /* JADX INFO: renamed from: И04180418ИИИИ, reason: contains not printable characters */
        public static int m365904180418() {
            return 73;
        }

        /* JADX INFO: renamed from: И0418И0418ИИИ, reason: contains not printable characters */
        public static int m366004180418() {
            return 1;
        }

        /* JADX INFO: renamed from: ИИ04180418ИИИ, reason: contains not printable characters */
        public static int m366104180418() {
            return 2;
        }

        /* JADX INFO: renamed from: ИИИ0418ИИИ, reason: contains not printable characters */
        public static int m36620418() {
            return 0;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0424 c0424 = C0414.this.new C0424(this.f173504560456, this.f1732045604560456, this.f1734045604560456, continuation);
            if (((m365904180418() + m366004180418()) * m365904180418()) % m366104180418() != m36620418()) {
                int iM365904180418 = m365904180418();
                int iM366004180418 = (iM365904180418 * (m366004180418() + iM365904180418)) % m366104180418();
            }
            return c0424;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM365904180418 = m365904180418();
            int iM366004180418 = (iM365904180418 * (m366004180418() + iM365904180418)) % m366104180418();
            int iM365904180419 = ((m365904180418() + m366004180418()) * m365904180418()) % m366104180418();
            m36620418();
            return m3663045C((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1733045604560456;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iM365904180418 = ((m365904180418() + m366004180418()) * m365904180418()) % m366104180418();
                m36620418();
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            C0121 c0121M3613045C045C045C = C0414.m3613045C045C045C(C0414.this);
            List<String> list = this.f173504560456;
            String str = this.f1732045604560456;
            int iM365904180419 = ((m365904180418() + m366004180418()) * m365904180418()) % m366104180418();
            m36620418();
            String str2 = this.f1734045604560456;
            this.f1733045604560456 = 1;
            Object objM2227045C045C = c0121M3613045C045C045C.m2227045C045C(list, str, str2, this);
            return objM2227045C045C == coroutine_suspended ? coroutine_suspended : objM2227045C045C;
        }

        /* JADX INFO: renamed from: ќќќќќ045Cќ, reason: contains not printable characters */
        public final Object m3663045C(Continuation<? super Map<String, ?>> continuation) {
            int iM365904180418 = m365904180418();
            int iM366004180418 = (iM365904180418 * (m366004180418() + iM365904180418)) % m366104180418();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒϒϒϒϒυϒ$ϒϒυϒυυϒ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$sendLogs$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0425 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: Ь042C042CЬЬЬЬ, reason: contains not printable characters */
        public final /* synthetic */ Map<MMEConstants.DISCLOSURES, Boolean> f1736042C042C;

        /* JADX INFO: renamed from: Ь042CЬЬЬЬЬ, reason: contains not printable characters */
        public final /* synthetic */ String f1737042C;

        /* JADX INFO: renamed from: ЬЬ042CЬЬЬЬ, reason: contains not printable characters */
        public final /* synthetic */ String f1738042C;

        /* JADX INFO: renamed from: ЬЬЬ042CЬЬЬ, reason: contains not printable characters */
        public final /* synthetic */ MMEConstants.MLEventType f1739042C;

        /* JADX INFO: renamed from: і04560456і045604560456, reason: contains not printable characters */
        public int f174004560456045604560456;

        /* JADX INFO: renamed from: і0456і0456045604560456, reason: contains not printable characters */
        public final /* synthetic */ List<String> f174104560456045604560456;

        /* JADX INFO: renamed from: іі04560456045604560456, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f174204560456045604560456;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0425(List<String> list, Map<String, String> map, String str, String str2, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super C0425> continuation) {
            super(1, continuation);
            this.f174104560456045604560456 = list;
            this.f174204560456045604560456 = map;
            this.f1737042C = str;
            this.f1738042C = str2;
            this.f1736042C042C = map2;
            this.f1739042C = mLEventType;
        }

        /* JADX INFO: renamed from: И04180418ИИ0418И, reason: contains not printable characters */
        public static int m3664041804180418() {
            return 20;
        }

        /* JADX INFO: renamed from: И0418И0418И0418И, reason: contains not printable characters */
        public static int m3665041804180418() {
            return 1;
        }

        /* JADX INFO: renamed from: ИИ04180418И0418И, reason: contains not printable characters */
        public static int m3666041804180418() {
            return 2;
        }

        /* JADX INFO: renamed from: ИИИ0418И0418И, reason: contains not printable characters */
        public static int m366704180418() {
            return 0;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM3664041804180418 = ((m3664041804180418() + m3665041804180418()) * m3664041804180418()) % m3666041804180418();
            m366704180418();
            return C0414.this.new C0425(this.f174104560456045604560456, this.f174204560456045604560456, this.f1737042C, this.f1738042C, this.f1736042C042C, this.f1739042C, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM3664041804180418 = m3664041804180418();
            int iM3664041804180419 = ((m3664041804180418() + m3665041804180418()) * m3664041804180418()) % m3666041804180418();
            m366704180418();
            int iM3665041804180418 = ((iM3664041804180418 + m3665041804180418()) * m3664041804180418()) % m3666041804180418();
            m366704180418();
            return m3668045C045C((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        public final Object invokeSuspend(Object obj) throws InvalidParameterException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f174004560456045604560456;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            if (C0323.m3156047204720472() != null) {
                synchronized (MMEController.Companion.getLockUba$sse_stNormalRelease()) {
                    try {
                        Uba ubaM3156047204720472 = C0323.m3156047204720472();
                        if (ubaM3156047204720472 != null) {
                            ubaM3156047204720472.upload();
                            Unit unit = Unit.INSTANCE;
                        }
                    } catch (Exception unused) {
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
            }
            C0121 c0121M3613045C045C045C = C0414.m3613045C045C045C(C0414.this);
            List<String> listEmptyList = this.f174104560456045604560456;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            Map<String, String> map = this.f174204560456045604560456;
            String str = this.f1737042C;
            String str2 = this.f1738042C;
            Map<MMEConstants.DISCLOSURES, Boolean> map2 = this.f1736042C042C;
            MMEConstants.MLEventType mLEventType = this.f1739042C;
            this.f174004560456045604560456 = 1;
            Object objM2233045C = c0121M3613045C045C045C.m2233045C(listEmptyList, map, str, str2, map2, mLEventType, this);
            return objM2233045C == coroutine_suspended ? coroutine_suspended : objM2233045C;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        /* JADX INFO: renamed from: ќќќ045Cќ045Cќ, reason: contains not printable characters */
        public final Object m3668045C045C(Continuation<? super Map<String, ?>> continuation) throws InvalidParameterException {
            int iM3664041804180418 = ((m3664041804180418() + m3665041804180418()) * m3664041804180418()) % m3666041804180418();
            m366704180418();
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM3664041804180419 = ((m3664041804180418() + m3665041804180418()) * m3664041804180418()) % m3666041804180418();
            m366704180418();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒϒϒϒϒυϒ$ϒϒυϒϒυϒ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/MalwareLog;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$getMalwareDetectionState$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0426 extends SuspendLambda implements Function1<Continuation<? super MalwareLog>, Object> {

        /* JADX INFO: renamed from: ііі0456і0456і, reason: contains not printable characters */
        public int f174504560456;

        public C0426(Continuation<? super C0426> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: а04300430аа04300430, reason: contains not printable characters */
        public static int m36690430043004300430() {
            return 1;
        }

        /* JADX INFO: renamed from: а0430ааа04300430, reason: contains not printable characters */
        public static int m3670043004300430() {
            return 24;
        }

        /* JADX INFO: renamed from: аа0430аа04300430, reason: contains not printable characters */
        public static int m3671043004300430() {
            return 0;
        }

        /* JADX INFO: renamed from: ааа0430а04300430, reason: contains not printable characters */
        public static int m3672043004300430() {
            return 2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0426 c0426 = C0414.this.new C0426(continuation);
            int iM3670043004300430 = m3670043004300430();
            int iM36690430043004300430 = (iM3670043004300430 * (m36690430043004300430() + iM3670043004300430)) % m3672043004300430();
            int iM3670043004300431 = m3670043004300430();
            int iM36690430043004300431 = (iM3670043004300431 * (m36690430043004300430() + iM3670043004300431)) % m3672043004300430();
            return c0426;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m3670043004300430() + m36690430043004300430()) * m3670043004300430()) % m3672043004300430() != m3671043004300430()) {
                int iM3670043004300430 = m3670043004300430();
                int iM36690430043004300430 = (iM3670043004300430 * (m36690430043004300430() + iM3670043004300430)) % m3672043004300430();
            }
            return m3673045C045C((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        public final Object invokeSuspend(Object obj) throws InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f174504560456;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C0356 c0356M3612045C045C045C045C = C0414.m3612045C045C045C045C(C0414.this);
            if (((m3670043004300430() + m36690430043004300430()) * m3670043004300430()) % m3672043004300430() != m3671043004300430()) {
                int iM3670043004300430 = m3670043004300430();
                int iM36690430043004300430 = (iM3670043004300430 * (m36690430043004300430() + iM3670043004300430)) % m3672043004300430();
            }
            this.f174504560456 = 1;
            Object objM334004290429042904290429 = c0356M3612045C045C045C045C.m334004290429042904290429(this);
            return objM334004290429042904290429 == coroutine_suspended ? coroutine_suspended : objM334004290429042904290429;
        }

        /* JADX INFO: renamed from: ќќќ045C045Cќќ, reason: contains not printable characters */
        public final Object m3673045C045C(Continuation<? super MalwareLog> continuation) {
            if (((m3670043004300430() + m36690430043004300430()) * m3670043004300430()) % m3672043004300430() != m3671043004300430()) {
                int iM3670043004300430 = ((m3670043004300430() + m36690430043004300430()) * m3670043004300430()) % m3672043004300430();
                m3671043004300430();
            }
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒϒϒϒϒυϒ$ϒϒϒυυυϒ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$updateDeviceToken$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {231}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0427 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Ь042C042CЬ042CЬЬ, reason: contains not printable characters */
        public final /* synthetic */ String f1746042C042C042C;

        /* JADX INFO: renamed from: ЬЬ042CЬ042CЬЬ, reason: contains not printable characters */
        public final /* synthetic */ String f1748042C042C;

        /* JADX INFO: renamed from: ЬЬЬЬ042CЬЬ, reason: contains not printable characters */
        public int f1749042C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0427(String str, String str2, Continuation<? super C0427> continuation) {
            super(1, continuation);
            this.f1748042C042C = str;
            this.f1746042C042C042C = str2;
        }

        /* JADX INFO: renamed from: И04180418И04180418И, reason: contains not printable characters */
        public static int m36740418041804180418() {
            return 62;
        }

        /* JADX INFO: renamed from: И0418И041804180418И, reason: contains not printable characters */
        public static int m36750418041804180418() {
            return 1;
        }

        /* JADX INFO: renamed from: ИИ0418041804180418И, reason: contains not printable characters */
        public static int m36760418041804180418() {
            return 2;
        }

        /* JADX INFO: renamed from: ИИИ041804180418И, reason: contains not printable characters */
        public static int m3677041804180418() {
            return 0;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM36740418041804180418 = m36740418041804180418();
            int iM36750418041804180418 = (iM36740418041804180418 * (m36750418041804180418() + iM36740418041804180418)) % m36760418041804180418();
            C0427 c0427 = C0414.this.new C0427(this.f1748042C042C, this.f1746042C042C042C, continuation);
            int iM36740418041804180419 = ((m36740418041804180418() + m36750418041804180418()) * m36740418041804180418()) % m36760418041804180418();
            m3677041804180418();
            return c0427;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1749042C;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int iM36740418041804180418 = ((m36740418041804180418() + m36750418041804180418()) * m36740418041804180418()) % m36760418041804180418();
                m3677041804180418();
                C0121 c0121M3613045C045C045C = C0414.m3613045C045C045C(C0414.this);
                String str = this.f1748042C042C;
                String str2 = this.f1746042C042C042C;
                int iM36740418041804180419 = ((m36740418041804180418() + m36750418041804180418()) * m36740418041804180418()) % m36760418041804180418();
                m3677041804180418();
                this.f1749042C = 1;
                if (c0121M3613045C045C045C.m2231045C045C(str, str2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ќќ045C045Cќ045Cќ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            int iM36740418041804180418 = m36740418041804180418() + m36750418041804180418();
            int iM36740418041804180419 = m36740418041804180418();
            int iM367404180418041804110 = m36740418041804180418();
            int iM36750418041804180418 = (iM367404180418041804110 * (m36750418041804180418() + iM367404180418041804110)) % m36760418041804180418();
            int iM36760418041804180418 = (iM36740418041804180418 * iM36740418041804180419) % m36760418041804180418();
            m3677041804180418();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒϒϒϒϒυϒ$ϒϒϒυϒυϒ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/RootLog;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$getRootDetectionState$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {156}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0428 extends SuspendLambda implements Function1<Continuation<? super RootLog>, Object> {

        /* JADX INFO: renamed from: іі0456і04560456і, reason: contains not printable characters */
        public int f1751045604560456;

        /* JADX INFO: renamed from: ііі045604560456і, reason: contains not printable characters */
        public final /* synthetic */ boolean f1752045604560456;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0428(boolean z, Continuation<? super C0428> continuation) {
            super(1, continuation);
            this.f1752045604560456 = z;
        }

        /* JADX INFO: renamed from: а04300430а043004300430, reason: contains not printable characters */
        public static int m367904300430043004300430() {
            return 1;
        }

        /* JADX INFO: renamed from: а0430аа043004300430, reason: contains not printable characters */
        public static int m36800430043004300430() {
            return 47;
        }

        /* JADX INFO: renamed from: аа0430а043004300430, reason: contains not printable characters */
        public static int m36810430043004300430() {
            return 0;
        }

        /* JADX INFO: renamed from: ааа0430043004300430, reason: contains not printable characters */
        public static int m36820430043004300430() {
            return 2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM36800430043004300430 = ((m36800430043004300430() + m367904300430043004300430()) * m36800430043004300430()) % m36820430043004300430();
            m36810430043004300430();
            C0428 c0428 = C0414.this.new C0428(this.f1752045604560456, continuation);
            int iM36800430043004300431 = ((m36800430043004300430() + m367904300430043004300430()) * m36800430043004300430()) % m36820430043004300430();
            m36810430043004300430();
            return c0428;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM36800430043004300430 = ((m36800430043004300430() + m367904300430043004300430()) * m36800430043004300430()) % m36820430043004300430();
            m36810430043004300430();
            return m3683045C045C045C((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        public final Object invokeSuspend(Object obj) throws InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM36800430043004300430 = ((m36800430043004300430() + m367904300430043004300430()) * m36800430043004300430()) % m36820430043004300430();
            m36810430043004300430();
            int i = this.f1751045604560456;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            int iM36800430043004300431 = ((m36800430043004300430() + m367904300430043004300430()) * m36800430043004300430()) % m36820430043004300430();
            m36810430043004300430();
            ResultKt.throwOnFailure(obj);
            C0356 c0356M3612045C045C045C045C = C0414.m3612045C045C045C045C(C0414.this);
            boolean z = this.f1752045604560456;
            this.f1751045604560456 = 1;
            Object objM335804290429 = c0356M3612045C045C045C045C.m335804290429(z, this);
            return objM335804290429 == coroutine_suspended ? coroutine_suspended : objM335804290429;
        }

        /* JADX INFO: renamed from: ќќ045C045C045Cќќ, reason: contains not printable characters */
        public final Object m3683045C045C045C(Continuation<? super RootLog> continuation) {
            int iM36800430043004300430 = m36800430043004300430();
            int iM367904300430043004300430 = (iM36800430043004300430 * (m367904300430043004300430() + iM36800430043004300430)) % m36820430043004300430();
            C0428 c0428Create = create(continuation);
            int iM36800430043004300431 = m36800430043004300430();
            int iM367904300430043004300431 = (iM36800430043004300431 * (m367904300430043004300430() + iM36800430043004300431)) % m36820430043004300430();
            return c0428Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒϒϒϒϒυϒ$ϒϒϒϒυυϒ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$sendCustomLog$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0429 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: і0456045604560456і0456, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f175304560456045604560456;

        /* JADX INFO: renamed from: і04560456іі04560456, reason: contains not printable characters */
        public final /* synthetic */ Map<MMEConstants.DISCLOSURES, Boolean> f17540456045604560456;

        /* JADX INFO: renamed from: і0456ііі04560456, reason: contains not printable characters */
        public final /* synthetic */ String f1755045604560456;

        /* JADX INFO: renamed from: іі045604560456і0456, reason: contains not printable characters */
        public int f17560456045604560456;

        /* JADX INFO: renamed from: іі0456іі04560456, reason: contains not printable characters */
        public final /* synthetic */ String f1757045604560456;

        /* JADX INFO: renamed from: ііііі04560456, reason: contains not printable characters */
        public final /* synthetic */ C0414 f175804560456;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0429(Map<String, String> map, C0414 c0414, String str, String str2, Map<MMEConstants.DISCLOSURES, Boolean> map2, Continuation<? super C0429> continuation) {
            super(1, continuation);
            this.f175304560456045604560456 = map;
            this.f175804560456 = c0414;
            this.f1755045604560456 = str;
            this.f1757045604560456 = str2;
            this.f17540456045604560456 = map2;
        }

        /* JADX INFO: renamed from: И04180418И0418ИИ, reason: contains not printable characters */
        public static int m3684041804180418() {
            return 31;
        }

        /* JADX INFO: renamed from: И0418И04180418ИИ, reason: contains not printable characters */
        public static int m3685041804180418() {
            return 2;
        }

        /* JADX INFO: renamed from: ИИ041804180418ИИ, reason: contains not printable characters */
        public static int m3686041804180418() {
            return 0;
        }

        /* JADX INFO: renamed from: ИИИ04180418ИИ, reason: contains not printable characters */
        public static int m368704180418() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0429 c0429 = new C0429(this.f175304560456045604560456, this.f175804560456, this.f1755045604560456, this.f1757045604560456, this.f17540456045604560456, continuation);
            if (((m3684041804180418() + m368704180418()) * m3684041804180418()) % m3685041804180418() != m3686041804180418()) {
                int iM3684041804180418 = m3684041804180418();
                int iM368704180418 = (iM3684041804180418 * (m368704180418() + iM3684041804180418)) % m3685041804180418();
            }
            return c0429;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Object objM3688045C045C = m3688045C045C((Continuation) obj);
            int iM3684041804180418 = ((m3684041804180418() + m368704180418()) * m3684041804180418()) % m3685041804180418();
            int iM3684041804180419 = m3684041804180418();
            int iM368704180418 = (iM3684041804180419 * (m368704180418() + iM3684041804180419)) % m3685041804180418();
            m3686041804180418();
            return objM3688045C045C;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        public final Object invokeSuspend(Object obj) throws InvalidParameterException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f17560456045604560456;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            if (this.f175304560456045604560456.isEmpty()) {
                throw new InvalidParameterException("MISSING_PARAMETER : CUSTOM_LOG", "CustomLog parameter is null or empty");
            }
            C0121 c0121M3613045C045C045C = C0414.m3613045C045C045C(this.f175804560456);
            List listEmptyList = CollectionsKt.emptyList();
            int iM3684041804180418 = ((m3684041804180418() + m368704180418()) * m3684041804180418()) % m3685041804180418();
            m3686041804180418();
            Map<String, String> map = this.f175304560456045604560456;
            String str = this.f1755045604560456;
            String str2 = this.f1757045604560456;
            Map<MMEConstants.DISCLOSURES, Boolean> map2 = this.f17540456045604560456;
            int iM3684041804180419 = m3684041804180418();
            int iM368704180418 = (iM3684041804180419 * (m368704180418() + iM3684041804180419)) % m3685041804180418();
            this.f17560456045604560456 = 1;
            Object objM2218045C045C045C = C0121.m2218045C045C045C(c0121M3613045C045C045C, listEmptyList, map, str, str2, map2, null, this, 32, null);
            return objM2218045C045C045C == coroutine_suspended ? coroutine_suspended : objM2218045C045C045C;
        }

        /* JADX INFO: renamed from: ќќ045Cќќ045Cќ, reason: contains not printable characters */
        public final Object m3688045C045C(Continuation<? super Map<String, ?>> continuation) {
            C0429 c0429Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM3684041804180418 = ((m3684041804180418() + m368704180418()) * m3684041804180418()) % m3685041804180418();
            m3686041804180418();
            return c0429Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒϒϒϒϒυϒ$ϒϒϒϒϒϒυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$whiteBoxUpdateItem$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {192}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0430 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Ь042C042CЬ042C042CЬ, reason: contains not printable characters */
        public final /* synthetic */ String f1759042C042C042C042C;

        /* JADX INFO: renamed from: Ь042CЬ042C042C042CЬ, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f1760042C042C042C042C;

        /* JADX INFO: renamed from: Ь042CЬЬ042C042CЬ, reason: contains not printable characters */
        public int f1761042C042C042C;

        /* JADX INFO: renamed from: ЬЬЬ042C042C042CЬ, reason: contains not printable characters */
        public final /* synthetic */ byte[] f1763042C042C042C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0430(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0430> continuation) {
            super(1, continuation);
            this.f1759042C042C042C042C = str;
            this.f1763042C042C042C = bArr;
            this.f1760042C042C042C042C = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: И04180418И0418И0418, reason: contains not printable characters */
        public static int m36890418041804180418() {
            return 21;
        }

        /* JADX INFO: renamed from: И0418И04180418И0418, reason: contains not printable characters */
        public static int m36900418041804180418() {
            return 1;
        }

        /* JADX INFO: renamed from: ИИ041804180418И0418, reason: contains not printable characters */
        public static int m36910418041804180418() {
            return 2;
        }

        /* JADX INFO: renamed from: ИИИ04180418И0418, reason: contains not printable characters */
        public static int m3692041804180418() {
            return 0;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM36890418041804180418 = m36890418041804180418();
            int iM36900418041804180418 = (iM36890418041804180418 * (m36900418041804180418() + iM36890418041804180418)) % m36910418041804180418();
            C0430 c0430 = C0414.this.new C0430(this.f1759042C042C042C042C, this.f1763042C042C042C, this.f1760042C042C042C042C, continuation);
            int iM36890418041804180419 = ((m36890418041804180418() + m36900418041804180418()) * m36890418041804180418()) % m36910418041804180418();
            m3692041804180418();
            return c0430;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m36890418041804180418() + m36900418041804180418()) * m36890418041804180418()) % m36910418041804180418() != m3692041804180418()) {
                int iM36890418041804180418 = ((m36890418041804180418() + m36900418041804180418()) * m36890418041804180418()) % m36910418041804180418();
                m3692041804180418();
            }
            return m3693045C045C045C((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1761042C042C042C;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int iM36890418041804180418 = m36890418041804180418();
                int iM36900418041804180418 = (iM36890418041804180418 * (m36900418041804180418() + iM36890418041804180418)) % m36910418041804180418();
                C0356 c0356M3612045C045C045C045C = C0414.m3612045C045C045C045C(C0414.this);
                String str = this.f1759042C042C042C042C;
                byte[] bArr = this.f1763042C042C042C;
                WhiteboxPolicy[] whiteboxPolicyArr = this.f1760042C042C042C042C;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.f1761042C042C042C = 1;
                if (c0356M3612045C045C045C045C.m3362046B046B(str, bArr, whiteboxPolicyArr2, this) == coroutine_suspended) {
                    int iM36890418041804180419 = ((m36890418041804180418() + m36900418041804180418()) * m36890418041804180418()) % m36910418041804180418();
                    m3692041804180418();
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ќќ045Cќ045C045Cќ, reason: contains not printable characters */
        public final Object m3693045C045C045C(Continuation<? super Unit> continuation) {
            C0430 c0430Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            if (((m36890418041804180418() + m36900418041804180418()) * m36890418041804180418()) % m36910418041804180418() != m3692041804180418()) {
                int iM36890418041804180418 = ((m36890418041804180418() + m36900418041804180418()) * m36890418041804180418()) % m36910418041804180418();
                m3692041804180418();
            }
            return c0430Create.invokeSuspend(unit);
        }
    }

    public C0414(C0356 c0356, C0121 c0121) {
        Intrinsics.checkNotNullParameter(c0356, "apiCore");
        Intrinsics.checkNotNullParameter(c0121, "delegate");
        this.f1685045604560456 = c0356;
        this.f1686045604560456 = c0121;
    }

    /* JADX INFO: renamed from: а043004300430аа0430, reason: contains not printable characters */
    public static int m36080430043004300430() {
        return 1;
    }

    /* JADX INFO: renamed from: а04300430а0430а0430, reason: contains not printable characters */
    public static int m36090430043004300430() {
        return 0;
    }

    /* JADX INFO: renamed from: а0430а0430аа0430, reason: contains not printable characters */
    public static int m3610043004300430() {
        return 21;
    }

    /* JADX INFO: renamed from: ааа04300430а0430, reason: contains not printable characters */
    public static int m3611043004300430() {
        return 2;
    }

    /* JADX INFO: renamed from: ќ045C045Cќ045C045Cќ, reason: contains not printable characters */
    public static final /* synthetic */ C0356 m3612045C045C045C045C(C0414 c0414) {
        int i = f1681043004300430;
        if (((f1683043004300430 + i) * i) % f168404300430 != f1682043004300430) {
            f1681043004300430 = 29;
            f1682043004300430 = 28;
        }
        return c0414.f1685045604560456;
    }

    /* JADX INFO: renamed from: ќќќ045C045C045Cќ, reason: contains not printable characters */
    public static final /* synthetic */ C0121 m3613045C045C045C(C0414 c0414) {
        C0121 c0121 = c0414.f1686045604560456;
        int iM3610043004300430 = m3610043004300430();
        if ((iM3610043004300430 * (f1683043004300430 + iM3610043004300430)) % m3611043004300430() != 0) {
            int i = f1681043004300430;
            if ((i * (f1683043004300430 + i)) % f168404300430 != 0) {
                f1681043004300430 = 1;
                f1682043004300430 = m3610043004300430();
            }
            f1681043004300430 = 6;
            f1682043004300430 = m3610043004300430();
        }
        return c0121;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object authenticate(FragmentActivity fragmentActivity, BiometricPrompt.PromptInfo promptInfo, BiometricPrompt.AuthenticationCallback authenticationCallback, Continuation<? super Unit> continuation) throws InMobileException {
        int i = f1681043004300430;
        int i2 = f1683043004300430;
        if (((i + i2) * i) % f168404300430 != f1682043004300430) {
            if ((i * (i2 + i)) % m3611043004300430() != 0) {
                f1681043004300430 = m3610043004300430();
                f1682043004300430 = m3610043004300430();
            }
            f1681043004300430 = 47;
            f1682043004300430 = m3610043004300430();
        }
        Object objM3715042404240424 = C0433.m3715042404240424("7018", "MMEControllerSuspendable:authenticate", new C0422(fragmentActivity, promptInfo, authenticationCallback, null), continuation);
        return objM3715042404240424 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM3715042404240424 : Unit.INSTANCE;
    }

    public Object getMalwareDetectionState(Continuation<? super MalwareLog> continuation) {
        C0426 c0426 = new C0426(null);
        int i = f1681043004300430;
        if (((f1683043004300430 + i) * i) % f168404300430 != f1682043004300430) {
            f1681043004300430 = m3610043004300430();
            f1682043004300430 = m3610043004300430();
            int i2 = f1681043004300430;
            if ((i2 * (m36080430043004300430() + i2)) % f168404300430 != 0) {
                f1681043004300430 = 44;
                f1682043004300430 = 67;
            }
        }
        return C0433.m3715042404240424("7008", "MMEControllerSuspendable:getMalwareDetectionState", c0426, continuation);
    }

    public Object getPendingMessagesFromServer(String str, String str2, Continuation<? super List<InAuthenticateMessage>> continuation) {
        C0418 c0418 = new C0418(str2, str, null);
        if (((m3610043004300430() + m36080430043004300430()) * m3610043004300430()) % f168404300430 != m36090430043004300430()) {
            f1681043004300430 = 75;
            f1682043004300430 = 2;
        }
        int i = f1681043004300430;
        if (((f1683043004300430 + i) * i) % f168404300430 != f1682043004300430) {
            f1681043004300430 = 53;
            f1682043004300430 = 50;
        }
        return C0433.m3715042404240424("3008", "MMEControllerSuspendable:getPendingMessagesFromServer", c0418, continuation);
    }

    public Object getRootDetectionState(boolean z, Continuation<? super RootLog> continuation) {
        if (((m3610043004300430() + f1683043004300430) * m3610043004300430()) % f168404300430 != f1682043004300430) {
            f1681043004300430 = 8;
            f1682043004300430 = m3610043004300430();
        }
        C0428 c0428 = new C0428(z, null);
        int iM3610043004300430 = m3610043004300430();
        if ((iM3610043004300430 * (f1683043004300430 + iM3610043004300430)) % f168404300430 != 0) {
            f1681043004300430 = m3610043004300430();
            f1682043004300430 = 18;
        }
        return C0433.m3715042404240424("7007", "MMEControllerSuspendable:getRootDetectionState", c0428, continuation);
    }

    public Object initiate(String str, String str2, String str3, Map<String, String> map, String str4, byte[] bArr, String str5, Continuation<? super Map<String, ?>> continuation) {
        if (((m3610043004300430() + m36080430043004300430()) * m3610043004300430()) % f168404300430 != f1682043004300430) {
            f1682043004300430 = m3610043004300430();
        }
        return C0433.m3715042404240424("7000", "MMEControllerSuspendable:initiate", new C0420(str, bArr, str3, str2, map, str5, str4, null), continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object requestListUpdate(String str, List<String> list, String str2, Continuation<? super Map<String, ?>> continuation) throws InMobileException {
        Object objM3715042404240424 = C0433.m3715042404240424("7005", "MMEControllerSuspendable:requestListUpdate", new C0424(list, str2, str, null), continuation);
        int i = f1681043004300430;
        if (((f1683043004300430 + i) * i) % f168404300430 != f1682043004300430) {
            f1681043004300430 = m3610043004300430();
            f1682043004300430 = 71;
            int iM3610043004300430 = m3610043004300430();
            if ((iM3610043004300430 * (f1683043004300430 + iM3610043004300430)) % m3611043004300430() != 0) {
                f1681043004300430 = m3610043004300430();
                f1682043004300430 = 47;
            }
        }
        return objM3715042404240424;
    }

    public Object requestListVersion(String str, Continuation<? super String> continuation) {
        C0416 c0416 = new C0416(str, null);
        int iM3610043004300430 = (m3610043004300430() + f1683043004300430) * m3610043004300430();
        int i = f168404300430;
        if (iM3610043004300430 % i != f1682043004300430) {
            f1681043004300430 = 13;
            f1682043004300430 = 99;
            if ((13 * (f1683043004300430 + 13)) % i != 0) {
                f1681043004300430 = m3610043004300430();
                f1682043004300430 = m3610043004300430();
            }
        }
        return C0433.m3715042404240424("7004", "MMEControllerSuspendable:requestListVersion", c0416, continuation);
    }

    public Object sendCustomLog(String str, Map<String, String> map, String str2, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super Map<String, ?>> continuation) {
        C0429 c0429 = new C0429(map, this, str2, str, map2, null);
        int i = f1681043004300430;
        int i2 = f1683043004300430;
        int i3 = i * (i + i2);
        int i4 = f168404300430;
        if (i3 % i4 != 0) {
            f1681043004300430 = 50;
            f1682043004300430 = 75;
            if (((i2 + 50) * 50) % i4 != 75) {
                f1681043004300430 = m3610043004300430();
                f1682043004300430 = m3610043004300430();
            }
        }
        return C0433.m3715042404240424("7003", "MMEControllerSuspendable:sendCustomLog", c0429, continuation);
    }

    public Object sendCustomerResponse(String str, InAuthenticateMessage inAuthenticateMessage, String str2, String str3, String str4, Continuation<? super Map<String, ?>> continuation) {
        int i = f1681043004300430;
        if (((f1683043004300430 + i) * i) % f168404300430 != f1682043004300430) {
            f1681043004300430 = m3610043004300430();
            f1682043004300430 = m3610043004300430();
        }
        C0421 c0421 = new C0421(str, inAuthenticateMessage, str2, str3, str4, null);
        int i2 = f1681043004300430;
        if ((i2 * (f1683043004300430 + i2)) % m3611043004300430() != 0) {
            f1681043004300430 = m3610043004300430();
            f1682043004300430 = 43;
        }
        return C0433.m3715042404240424("3001", "MMEControllerSuspendable:sendCustomerResponse", c0421, continuation);
    }

    public Object sendLogs(String str, List<String> list, Map<String, String> map, String str2, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super Map<String, ?>> continuation) {
        if (((f1681043004300430 + m36080430043004300430()) * f1681043004300430) % f168404300430 != m36090430043004300430()) {
            f1681043004300430 = m3610043004300430();
            f1682043004300430 = 97;
        }
        return C0433.m3715042404240424("7002", "MMEControllerSuspendable:sendLogs", new C0425(list, map, str2, str, map2, mLEventType, null), continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object unregister(String str, Continuation<? super Unit> continuation) throws InMobileException {
        int i = f1681043004300430;
        if ((i * (f1683043004300430 + i)) % f168404300430 != 0) {
            f1681043004300430 = m3610043004300430();
            f1682043004300430 = 7;
        }
        C0417 c0417 = new C0417(str, null);
        int i2 = f1681043004300430;
        if ((i2 * (f1683043004300430 + i2)) % f168404300430 != 0) {
            f1681043004300430 = m3610043004300430();
            f1682043004300430 = m3610043004300430();
        }
        Object objM3715042404240424 = C0433.m3715042404240424("7001", "MMEControllerSuspendable:unregister", c0417, continuation);
        return objM3715042404240424 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM3715042404240424 : Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object updateDeviceToken(String str, String str2, Continuation<? super Unit> continuation) throws InMobileException {
        C0427 c0427 = new C0427(str, str2, null);
        int i = f1681043004300430;
        int i2 = f1683043004300430;
        int i3 = i + i2;
        if ((i * (i2 + i)) % f168404300430 != 0) {
            f1681043004300430 = m3610043004300430();
            f1682043004300430 = 42;
        }
        if ((i3 * f1681043004300430) % f168404300430 != f1682043004300430) {
            f1681043004300430 = m3610043004300430();
            f1682043004300430 = m3610043004300430();
        }
        Object objM3715042404240424 = C0433.m3715042404240424("3008", "MMEControllerSuspendable:updateDeviceToken", c0427, continuation);
        return objM3715042404240424 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM3715042404240424 : Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object whiteBoxCreateItem(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super Unit> continuation) throws InMobileException {
        C0419 c0419 = new C0419(str, bArr, whiteboxPolicyArr, null);
        int i = f1681043004300430;
        int i2 = f1683043004300430;
        int i3 = f168404300430;
        if (((i + i2) * i) % i3 != 0) {
            if ((i * (i2 + i)) % i3 != 0) {
                f1681043004300430 = m3610043004300430();
                f1682043004300430 = 49;
            }
            f1681043004300430 = 19;
            f1682043004300430 = m3610043004300430();
        }
        Object objM3715042404240424 = C0433.m3715042404240424("7011", "MMEControllerSuspendable:whiteBoxCreateItem", c0419, continuation);
        return objM3715042404240424 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM3715042404240424 : Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object whiteBoxDestroyItem(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super Unit> continuation) throws InMobileException {
        int i = f1681043004300430;
        if (((f1683043004300430 + i) * i) % f168404300430 != f1682043004300430) {
            f1681043004300430 = 90;
            f1682043004300430 = 92;
        }
        if (((m3610043004300430() + f1683043004300430) * m3610043004300430()) % f168404300430 != f1682043004300430) {
            f1681043004300430 = m3610043004300430();
            f1682043004300430 = m3610043004300430();
        }
        Object objM3715042404240424 = C0433.m3715042404240424("7014", "MMEControllerSuspendable:whiteBoxDestroyItem", new C0423(str, whiteboxPolicyArr, null), continuation);
        return objM3715042404240424 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM3715042404240424 : Unit.INSTANCE;
    }

    public Object whiteBoxReadItem(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super byte[]> continuation) {
        C0415 c0415 = new C0415(str, whiteboxPolicyArr, null);
        int i = f1681043004300430;
        if (((f1683043004300430 + i) * i) % f168404300430 != f1682043004300430) {
            f1681043004300430 = m3610043004300430();
            f1682043004300430 = m3610043004300430();
        }
        if (((f1681043004300430 + m36080430043004300430()) * f1681043004300430) % m3611043004300430() != f1682043004300430) {
            f1681043004300430 = 92;
            f1682043004300430 = 41;
        }
        return C0433.m3715042404240424("7012", "MMEControllerSuspendable:whiteBoxReadItem", c0415, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object whiteBoxUpdateItem(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super Unit> continuation) throws InMobileException {
        Object objM3715042404240424 = C0433.m3715042404240424("7013", "MMEControllerSuspendable:whiteBoxUpdateItem", new C0430(str, bArr, whiteboxPolicyArr, null), continuation);
        if (objM3715042404240424 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objM3715042404240424;
        }
        int i = f1681043004300430;
        if (((f1683043004300430 + i) * i) % f168404300430 != f1682043004300430) {
            f1681043004300430 = m3610043004300430();
            f1682043004300430 = 75;
        }
        return Unit.INSTANCE;
    }
}
