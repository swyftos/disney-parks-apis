package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.google.android.gms.common.api.Api;
import com.inmobile.sse.models.NameValuePair;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰϕΰΰϕΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\bm\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010s\u001a\b\u0012\u0004\u0012\u00020u0t2\u0006\u0010v\u001a\u00020wJ\u0016\u0010x\u001a\u00020y2\u0006\u0010z\u001a\u00020{2\u0006\u0010v\u001a\u00020wJ\u0019\u0010|\u001a\u00020}2\u0006\u0010~\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u007fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00040rX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0080\u0001"}, d2 = {"Lcom/inmobile/sse/utilities/ApiStats;", "", "()V", "MMECONTROLLERSUSPENDABLE_AUTHENTICATE", "", "MMECONTROLLERSUSPENDABLE_GETMALWAREDETECTIONSTATE", "MMECONTROLLERSUSPENDABLE_GETPENDINGMESSAGESFROMSERVER", "MMECONTROLLERSUSPENDABLE_GETROOTDETECTIONSTATE", "MMECONTROLLERSUSPENDABLE_INITIATE", "MMECONTROLLERSUSPENDABLE_REQUESTLISTUPDATE", "MMECONTROLLERSUSPENDABLE_REQUESTLISTVERSION", "MMECONTROLLERSUSPENDABLE_SENDCUSTOMERRESPONSE", "MMECONTROLLERSUSPENDABLE_SENDCUSTOMLOG", "MMECONTROLLERSUSPENDABLE_SENDLOGS", "MMECONTROLLERSUSPENDABLE_UNREGISTER", "MMECONTROLLERSUSPENDABLE_UPDATEDEVICETOKEN", "MMECONTROLLERSUSPENDABLE_WHITEBOXCREATEITEM", "MMECONTROLLERSUSPENDABLE_WHITEBOXDESTROYITEM", "MMECONTROLLERSUSPENDABLE_WHITEBOXREADITEM", "MMECONTROLLERSUSPENDABLE_WHITEBOXUPDATEITEM", "MMENETWORKINGSUSPENDABLE_SENDPAYLOADMULTIPART", "MMENETWORKING_SENDPAYLOADMULTIPART_CALLBACK", "MMENETWORKING_SENDPAYLOADMULTIPART_FUTURE", "MMESUSPEND_AUTHENTICATE_CALLBACK", "MMESUSPEND_AUTHENTICATE_SEQUENTIAL", "MMESUSPEND_GENERATECUSTOMERRESPONSEPAYLOAD", "MMESUSPEND_GENERATEDELTAREQUESTPAYLOAD", "MMESUSPEND_GENERATELISTREQUESTPAYLOAD", "MMESUSPEND_GENERATELOGPAYLOAD", "MMESUSPEND_GENERATEPENDINGMESSAGESREQUEST", "MMESUSPEND_GENERATEREGISTRATIONPAYLOAD", "MMESUSPEND_GENERATEUPDATEDEVICETOKENPAYLOAD", "MMESUSPEND_GETLISTVERSION", "MMESUSPEND_GETLOCALMODELSTATE", "MMESUSPEND_GETMALWAREDETECTIONSTATE", "MMESUSPEND_GETROOTDETECTIONSTATE", "MMESUSPEND_HANDLEPAYLOAD", "MMESUSPEND_INIT", "MMESUSPEND_ISBIOMETRICSENROLLED", "MMESUSPEND_ISDEVICETOKENUPDATED", "MMESUSPEND_ISREGISTERED", "MMESUSPEND_UNREGISTER", "MMESUSPEND_UPGRADE", "MMESUSPEND_WHITEBOXCREATEITEM", "MMESUSPEND_WHITEBOXDESTROYITEM", "MMESUSPEND_WHITEBOXREADITEM", "MMESUSPEND_WHITEBOXUPDATEITEM", "MMEWRAPPERSUSPENDABLE_SENDDEVICEDATA", "MMEWRAPPERSUSPENDABLE_START", "MMEWRAPPER_SENDDEVICEDATA", "MMEWRAPPER_START", "MME_AUTHENTICATE_KEY", "MME_CONTROLLER_AUTHENTICATE_KEY", "MME_CONTROLLER_GET_PENDING_MESSAGES_FROM_SERVER_KEY", "MME_CONTROLLER_GET_UBA_INSTANCE_KEY", "MME_CONTROLLER_INITIATE_KEY", "MME_CONTROLLER_INITIATE_OVERLOADS_KEY", "MME_CONTROLLER_LOCAL_MODEL_SCORING_STATE_KEY", "MME_CONTROLLER_MALWARE_DETECTION_KEY", "MME_CONTROLLER_REQUEST_LIST_UPDATE_KEY", "MME_CONTROLLER_REQUEST_LIST_UPDATE_OVERLOADS_KEY", "MME_CONTROLLER_REQUEST_LIST_VERSION_KEY", "MME_CONTROLLER_ROOT_DETECTION_KEY", "MME_CONTROLLER_SEND_CUSTOMER_RESPONSE_KEY", "MME_CONTROLLER_SEND_CUSTOM_LOG_KEY", "MME_CONTROLLER_SEND_CUSTOM_LOG_OVERLOADS_KEY", "MME_CONTROLLER_SEND_LOGS_KEY", "MME_CONTROLLER_SEND_LOGS_OVERLOADS_KEY", "MME_CONTROLLER_UNREGISTER_KEY", "MME_CONTROLLER_UPDATE_DEVICE_TOKEN_KEY", "MME_CONTROLLER_WHITEBOX_CREATE_KEY", "MME_CONTROLLER_WHITEBOX_DESTROY_KEY", "MME_CONTROLLER_WHITEBOX_READ_KEY", "MME_CONTROLLER_WHITEBOX_UPDATE_KEY", "MME_CONTROL_DEBUG_KEY", "MME_GENERATE_CUSTOM_LOG_PAYLOAD_KEY", "MME_GENERATE_DELTA_REQUEST_PAYLOAD_KEY", "MME_GENERATE_LIST_REQUEST_PAYLOAD_KEY", "MME_GENERATE_LOG_PAYLOAD_KEY", "MME_GEN_CUSTOMER_RESPONSE_PAYLOAD_KEY", "MME_GEN_PENDING_MESSAGES_REQUEST_KEY", "MME_GEN_REG_PAYLOAD_KEY", "MME_GEN_REG_PAYLOAD_OVERLOADS_KEY", "MME_GEN_UPDATE_DEVICE_TOKEN_KEY", "MME_GET_LIST_VERSION_KEY", "MME_GET_LOCAL_MODEL_SCORING_STATE_KEY", "MME_GET_MALWARE_DETECTION_STATE_KEY", "MME_GET_ROOT_DETECTION_STATE_KEY", "MME_HANDLE_PAYLOAD_KEY", "MME_INIT_KEY", "MME_INIT_OVERLOADS_KEY", "MME_IS_BIOMETRICS_ENABLED_KEY", "MME_IS_DEVICE_TOKEN_UPDATED_KEY", "MME_IS_REGISTERED_KEY", "MME_PRINT_DEVICE_DESCRIPTION_KEY", "MME_UNREGISTER_KEY", "MME_UPGRADE_KEY", "MME_UPGRADE_OVERLOADS_KEY", "MME_WHITEBOX_CREATE_ITEM_KEY", "MME_WHITEBOX_DESTROY_ITEM_KEY", "MME_WHITEBOX_READ_ITEM_KEY", "MME_WHITEBOX_UPDATE_ITEM_KEY", "MULTIPARTREQUESTUTIL_SENDBYTES", "MULTIPARTREQUESTUTIL_SENDOBJECT", "MULTIPARTREQUESTUTIL_SENDUBABYTES", "UBA_DISPATCH_EVENTS_KEY", "UBA_GET_SESSION_ID_KEY", "UBA_GET_UBA_SESSION_ID_KEY", "UBA_RAND_LARGE_LONG_KEY", "UBA_SCREEN_END_KEY", "UBA_SCREEN_START_KEY", "UBA_SET_SESSION_ID_KEY", "UBA_UPLOAD_KEY", "apiUsageEvents", "Lkotlinx/coroutines/channels/Channel;", "getStoredApiStats", "", "Lcom/inmobile/sse/models/NameValuePair;", "storage", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "startEventProcessing", "Lkotlinx/coroutines/Job;", "scope", "Lkotlinx/coroutines/CoroutineScope;", AnalyticsConstants.STORE, "", "key", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nApiStats.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApiStats.kt\ncom/inmobile/sse/utilities/ApiStats\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,536:1\n1#2:537\n1855#3,2:538\n*S KotlinDebug\n*F\n+ 1 ApiStats.kt\ncom/inmobile/sse/utilities/ApiStats\n*L\n498#1:538,2\n*E\n"})
public final class C0442 {

    /* JADX INFO: renamed from: Ж041604160416Ж04160416, reason: contains not printable characters */
    public static int f181604160416041604160416 = 1;

    /* JADX INFO: renamed from: Ж0416Ж0416Ж04160416, reason: contains not printable characters */
    public static int f18170416041604160416 = 16;

    /* JADX INFO: renamed from: ЖЖ04160416Ж04160416, reason: contains not printable characters */
    public static int f18180416041604160416 = 0;

    /* JADX INFO: renamed from: ЖЖЖЖ041604160416, reason: contains not printable characters */
    public static int f1819041604160416 = 2;

    /* JADX INFO: renamed from: ОООООО041E, reason: contains not printable characters */
    public static final C0442 f1820041E;

    /* JADX INFO: renamed from: ѸѸ0478ѸѸ0478Ѹ, reason: contains not printable characters */
    private static final Channel<String> f182104780478;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰϕΰΰϕΰ$ϕϕΰΰΰϕΰ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiStats$startEventProcessing$1", f = "ApiStats.kt", i = {0, 0, 0}, l = {544}, m = "invokeSuspend", n = {"$this$launch", "eventsSeenThisSession", "$this$consume$iv$iv"}, s = {"L$0", "L$1", "L$3"})
    @SourceDebugExtension({"SMAP\nApiStats.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApiStats.kt\ncom/inmobile/sse/utilities/ApiStats$startEventProcessing$1\n+ 2 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n*L\n1#1,536:1\n103#2:537\n80#2,6:538\n104#2,2:544\n90#2:546\n86#2,4:547\n*S KotlinDebug\n*F\n+ 1 ApiStats.kt\ncom/inmobile/sse/utilities/ApiStats$startEventProcessing$1\n*L\n519#1:537\n519#1:538,6\n519#1:544,2\n519#1:546\n519#1:547,4\n*E\n"})
    public static final class C0443 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Ѹ047804780478Ѹ0478Ѹ, reason: contains not printable characters */
        public int f18220478047804780478;

        /* JADX INFO: renamed from: Ѹ04780478ѸѸ0478Ѹ, reason: contains not printable characters */
        public Object f1823047804780478;

        /* JADX INFO: renamed from: Ѹ0478Ѹ0478Ѹ0478Ѹ, reason: contains not printable characters */
        public Object f1824047804780478;

        /* JADX INFO: renamed from: Ѹ0478ѸѸ04780478Ѹ, reason: contains not printable characters */
        public final /* synthetic */ C0303 f1825047804780478;

        /* JADX INFO: renamed from: ѸѸ04780478Ѹ0478Ѹ, reason: contains not printable characters */
        public Object f1826047804780478;

        /* JADX INFO: renamed from: ѸѸѸ0478Ѹ0478Ѹ, reason: contains not printable characters */
        public Object f182704780478;

        /* JADX INFO: renamed from: ѸѸѸѸ04780478Ѹ, reason: contains not printable characters */
        private /* synthetic */ Object f182804780478;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0443(C0303 c0303, Continuation<? super C0443> continuation) {
            super(2, continuation);
            this.f1825047804780478 = c0303;
        }

        /* JADX INFO: renamed from: Ж0416Ж0416041604160416, reason: contains not printable characters */
        public static int m375704160416041604160416() {
            return 1;
        }

        /* JADX INFO: renamed from: ЖЖ04160416041604160416, reason: contains not printable characters */
        public static int m375804160416041604160416() {
            return 2;
        }

        /* JADX INFO: renamed from: ЖЖЖ0416041604160416, reason: contains not printable characters */
        public static int m37590416041604160416() {
            return 77;
        }

        /* JADX INFO: renamed from: ф0444ффффф, reason: contains not printable characters */
        public static int m37600444() {
            return 0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0443 c0443 = new C0443(this.f1825047804780478, continuation);
            int iM37590416041604160416 = m37590416041604160416();
            int iM375704160416041604160416 = (iM37590416041604160416 * (m375704160416041604160416() + iM37590416041604160416)) % m375804160416041604160416();
            int iM37590416041604160417 = m37590416041604160416();
            int iM375704160416041604160417 = (iM37590416041604160417 * (m375704160416041604160416() + iM37590416041604160417)) % m375804160416041604160416();
            c0443.f182804780478 = obj;
            return c0443;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            if (((m37590416041604160416() + m375704160416041604160416()) * m37590416041604160416()) % m375804160416041604160416() != m37600444()) {
                int iM37590416041604160416 = ((m37590416041604160416() + m375704160416041604160416()) * m37590416041604160416()) % m375804160416041604160416();
                m37600444();
            }
            return m37610403((CoroutineScope) obj, (Continuation) obj2);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x005a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:19:0x0063 A[Catch: all -> 0x0023, TRY_LEAVE, TryCatch #1 {all -> 0x0023, blocks: (B:6:0x001f, B:17:0x005b, B:19:0x0063, B:14:0x0048, B:25:0x008e, B:27:0x0094, B:24:0x0084, B:13:0x0040, B:21:0x006f), top: B:38:0x0007, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:27:0x0094 A[Catch: all -> 0x0023, TRY_LEAVE, TryCatch #1 {all -> 0x0023, blocks: (B:6:0x001f, B:17:0x005b, B:19:0x0063, B:14:0x0048, B:25:0x008e, B:27:0x0094, B:24:0x0084, B:13:0x0040, B:21:0x006f), top: B:38:0x0007, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:36:0x006f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0058 -> B:17:0x005b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 203
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.C0442.C0443.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: Ѓ0403ЃЃЃЃЃ, reason: contains not printable characters */
        public final Object m37610403(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int iM37590416041604160416 = m37590416041604160416();
            if ((iM37590416041604160416 * (m375704160416041604160416() + iM37590416041604160416)) % m375804160416041604160416() != 0) {
                int iM37590416041604160417 = m37590416041604160416();
                int iM375704160416041604160416 = (iM37590416041604160417 * (m375704160416041604160416() + iM37590416041604160417)) % m375804160416041604160416();
            }
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        C0442 c0442 = new C0442();
        int iM37520416041604160416 = m37520416041604160416();
        if ((iM37520416041604160416 * (f181604160416041604160416 + iM37520416041604160416)) % f1819041604160416 != 0) {
            f18170416041604160416 = m37520416041604160416();
            f18180416041604160416 = m37520416041604160416();
        }
        f1820041E = c0442;
        int i = f18170416041604160416;
        if (((f181604160416041604160416 + i) * i) % f1819041604160416 != f18180416041604160416) {
            f18170416041604160416 = 52;
            f18180416041604160416 = 6;
        }
        f182104780478 = ChannelKt.Channel$default(Api.BaseClientBuilder.API_PRIORITY_OTHER, (BufferOverflow) null, (Function1) null, 6, (Object) null);
    }

    private C0442() {
    }

    /* JADX INFO: renamed from: ЃЃ0403ЃЃЃЃ, reason: contains not printable characters */
    public static final /* synthetic */ Channel m37500403() {
        Channel<String> channel = f182104780478;
        int i = f18170416041604160416;
        if ((i * (f181604160416041604160416 + i)) % f1819041604160416 != 0) {
            f18170416041604160416 = 13;
            f18180416041604160416 = m37520416041604160416();
        }
        return channel;
    }

    /* JADX INFO: renamed from: Ж04160416Ж041604160416, reason: contains not printable characters */
    public static int m375104160416041604160416() {
        return 2;
    }

    /* JADX INFO: renamed from: Ж0416ЖЖ041604160416, reason: contains not printable characters */
    public static int m37520416041604160416() {
        return 2;
    }

    /* JADX INFO: renamed from: ЖЖ0416Ж041604160416, reason: contains not printable characters */
    public static int m37530416041604160416() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѓ04030403ЃЃЃЃ, reason: contains not printable characters */
    public final List<NameValuePair> m375404030403(C0303 c0303) {
        Intrinsics.checkNotNullParameter(c0303, "storage");
        ArrayList arrayList = new ArrayList();
        EnumC0279 enumC0279 = EnumC0279.f1080041C041C041C;
        C0303 c0304 = c0303;
        String strM30570467046704670467 = C0303.m30570467046704670467(c0304, enumC0279, "a_apiStatsMMEControllerGetUbaInstance", null, 4, null);
        if (strM30570467046704670467 != null) {
            arrayList.add(new NameValuePair(strM30570467046704670467, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM30570467046704670468 = C0303.m30570467046704670467(c0304, enumC0279, "a_apiStatsMMEControllerUnregister", null, 4, null);
        if (strM30570467046704670468 != null) {
            arrayList.add(new NameValuePair(strM30570467046704670468, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM30570467046704670469 = C0303.m30570467046704670467(c0304, enumC0279, "a_apiStatsMmeControllerSendLogs", null, 4, null);
        if (strM30570467046704670469 != null) {
            arrayList.add(new NameValuePair(strM30570467046704670469, (String) null, 2, (DefaultConstructorMarker) null));
        }
        int i = f18170416041604160416;
        if (((f181604160416041604160416 + i) * i) % f1819041604160416 != f18180416041604160416) {
            f18170416041604160416 = 60;
            f18180416041604160416 = 24;
        }
        String strM305704670467046704610 = C0303.m30570467046704670467(c0304, enumC0279, "a_apiStatsMmeControllerSendCustomLogs", null, 4, null);
        if (strM305704670467046704610 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704610, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704611 = C0303.m30570467046704670467(c0304, enumC0279, "a_apiStatsMmeControllerRequestListVersion", null, 4, null);
        if (strM305704670467046704611 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704611, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704612 = C0303.m30570467046704670467(c0304, enumC0279, "a_apiStatsMmeControllerRequestListUpdate", null, 4, null);
        if (strM305704670467046704612 != null) {
            int i2 = f18170416041604160416;
            if (((f181604160416041604160416 + i2) * i2) % f1819041604160416 != f18180416041604160416) {
                f18170416041604160416 = m37520416041604160416();
                f18180416041604160416 = m37520416041604160416();
            }
            arrayList.add(new NameValuePair(strM305704670467046704612, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704613 = C0303.m30570467046704670467(c0304, enumC0279, "a_apiStatsSendLogsOverloads", null, 4, null);
        if (strM305704670467046704613 != null) {
            int i3 = f18170416041604160416;
            if ((i3 * (f181604160416041604160416 + i3)) % f1819041604160416 != 0) {
                f18170416041604160416 = 17;
                f18180416041604160416 = 48;
            }
            int i4 = f18170416041604160416;
            if ((i4 * (m37530416041604160416() + i4)) % f1819041604160416 != 0) {
                f18170416041604160416 = m37520416041604160416();
                f18180416041604160416 = 85;
            }
            arrayList.add(new NameValuePair(strM305704670467046704613, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704614 = C0303.m30570467046704670467(c0304, enumC0279, "a_apiStatsSendLogsCustomOverloads", null, 4, null);
        if (strM305704670467046704614 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704614, (String) null, 2, (DefaultConstructorMarker) null));
        }
        int i5 = f18170416041604160416;
        if ((i5 * (f181604160416041604160416 + i5)) % m375104160416041604160416() != 0) {
            f18170416041604160416 = 8;
            f18180416041604160416 = 71;
        }
        String strM305704670467046704615 = C0303.m30570467046704670467(c0304, enumC0279, "a_apiStatsrequestListUpdateOverloads", null, 4, null);
        if (strM305704670467046704615 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704615, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704616 = C0303.m30570467046704670467(c0304, enumC0279, "a_apiStatsInitiateOverloads", null, 4, null);
        if (strM305704670467046704616 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704616, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704617 = C0303.m30570467046704670467(c0304, enumC0279, "a_apiStatsgetRootDetectionState", null, 4, null);
        if (strM305704670467046704617 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704617, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704618 = C0303.m30570467046704670467(c0304, enumC0279, "a_apiStatsMmeControllerGetMalwareDetection", null, 4, null);
        if (strM305704670467046704618 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704618, (String) null, 2, (DefaultConstructorMarker) null));
            int i6 = f18170416041604160416;
            if ((i6 * (f181604160416041604160416 + i6)) % f1819041604160416 != 0) {
                f18170416041604160416 = m37520416041604160416();
                f18180416041604160416 = 71;
            }
        }
        String strM305704670467046704619 = C0303.m30570467046704670467(c0304, enumC0279, "a_apiStatsMMEControllerwhiteBoxCreateItem", null, 4, null);
        if (strM305704670467046704619 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704619, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704620 = C0303.m30570467046704670467(c0304, enumC0279, "a_apiStatsMMEControllerwhiteBoxReadItem", null, 4, null);
        if (strM305704670467046704620 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704620, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704621 = C0303.m30570467046704670467(c0304, enumC0279, "a_apiStatsMMEControllerwhiteBoxUpdateItem", null, 4, null);
        if (strM305704670467046704621 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704621, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704622 = C0303.m30570467046704670467(c0304, enumC0279, "a_apiStatsMMEControllerwhiteBoxDestroyItem", null, 4, null);
        if (strM305704670467046704622 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704622, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704623 = C0303.m30570467046704670467(c0304, enumC0279, "a_apiStatsMMEControllerauthenticate", null, 4, null);
        if (strM305704670467046704623 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704623, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704624 = C0303.m30570467046704670467(c0304, enumC0279, "a_apiStatsInitiate", null, 4, null);
        if (strM305704670467046704624 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704624, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704625 = C0303.m30570467046704670467(c0304, enumC0279, "MME:printDeviceDescription:", null, 4, null);
        if (strM305704670467046704625 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704625, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704626 = C0303.m30570467046704670467(c0304, enumC0279, "MME:init:", null, 4, null);
        if (strM305704670467046704626 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704626, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704627 = C0303.m30570467046704670467(c0304, enumC0279, "MME:Overloads:init:", null, 4, null);
        if (strM305704670467046704627 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704627, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704628 = C0303.m30570467046704670467(c0304, enumC0279, "MME:upgrade:", null, 4, null);
        if (strM305704670467046704628 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704628, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704629 = C0303.m30570467046704670467(c0304, enumC0279, "MME:Overloads:upgrade:", null, 4, null);
        if (strM305704670467046704629 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704629, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704630 = C0303.m30570467046704670467(c0304, enumC0279, "MME:generateRegistrationPayload:", null, 4, null);
        if (strM305704670467046704630 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704630, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704631 = C0303.m30570467046704670467(c0304, enumC0279, "MME:Overloads:generateRegistrationPayload:", null, 4, null);
        if (strM305704670467046704631 != null) {
            int i7 = f18170416041604160416;
            if ((i7 * (f181604160416041604160416 + i7)) % f1819041604160416 != 0) {
                f18170416041604160416 = m37520416041604160416();
                f18180416041604160416 = m37520416041604160416();
            }
            arrayList.add(new NameValuePair(strM305704670467046704631, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704632 = C0303.m30570467046704670467(c0304, enumC0279, "MME:getRootDetectionState:", null, 4, null);
        if (strM305704670467046704632 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704632, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704633 = C0303.m30570467046704670467(c0304, enumC0279, "MME:getMalwareDetectionState:", null, 4, null);
        if (strM305704670467046704633 != null) {
            NameValuePair nameValuePair = new NameValuePair(strM305704670467046704633, (String) null, 2, (DefaultConstructorMarker) null);
            int i8 = f18170416041604160416;
            if ((i8 * (f181604160416041604160416 + i8)) % m375104160416041604160416() != 0) {
                f18170416041604160416 = m37520416041604160416();
                f18180416041604160416 = m37520416041604160416();
            }
            arrayList.add(nameValuePair);
        }
        String strM305704670467046704634 = C0303.m30570467046704670467(c0304, enumC0279, "MME:whiteBoxCreateItem:", null, 4, null);
        if (strM305704670467046704634 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704634, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704635 = C0303.m30570467046704670467(c0304, enumC0279, "MEManager:whiteBoxReadItem:", null, 4, null);
        if (strM305704670467046704635 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704635, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704636 = C0303.m30570467046704670467(c0304, enumC0279, "MME:whiteBoxUpdateItem:", null, 4, null);
        if (strM305704670467046704636 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704636, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704637 = C0303.m30570467046704670467(c0304, enumC0279, "MME:whiteBoxDestroyItem:", null, 4, null);
        if (strM305704670467046704637 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704637, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704638 = C0303.m30570467046704670467(c0304, enumC0279, "MME:authenticate:", null, 4, null);
        if (strM305704670467046704638 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704638, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704639 = C0303.m30570467046704670467(c0304, enumC0279, "MME:isBiometricsEnrolled:", null, 4, null);
        if (strM305704670467046704639 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704639, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704640 = C0303.m30570467046704670467(c0304, enumC0279, "MME:isRegistered:", null, 4, null);
        if (strM305704670467046704640 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704640, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704641 = C0303.m30570467046704670467(c0304, enumC0279, "MME:generateLogPayload:", null, 4, null);
        if (strM305704670467046704641 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704641, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704642 = C0303.m30570467046704670467(c0304, enumC0279, "MME:generateCustomLogPayload:", null, 4, null);
        if (strM305704670467046704642 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704642, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704643 = C0303.m30570467046704670467(c0304, enumC0279, "MME:generateListRequestPayload:", null, 4, null);
        if (strM305704670467046704643 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704643, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704644 = C0303.m30570467046704670467(c0304, enumC0279, "MME:generateDeltaRequestPayload:", null, 4, null);
        if (strM305704670467046704644 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704644, (String) null, 2, (DefaultConstructorMarker) null));
        }
        int iM37520416041604160416 = m37520416041604160416();
        if ((iM37520416041604160416 * (f181604160416041604160416 + iM37520416041604160416)) % f1819041604160416 != 0) {
            f18170416041604160416 = 54;
            f18180416041604160416 = m37520416041604160416();
        }
        String strM305704670467046704645 = C0303.m30570467046704670467(c0304, enumC0279, "MME:getListVersion:", null, 4, null);
        if (strM305704670467046704645 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704645, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704646 = C0303.m30570467046704670467(c0304, enumC0279, "MME:handlePayload:", null, 4, null);
        if (strM305704670467046704646 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704646, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704647 = C0303.m30570467046704670467(c0304, enumC0279, "MME:unRegister:", null, 4, null);
        if (strM305704670467046704647 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704647, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704648 = C0303.m30570467046704670467(c0304, enumC0279, "MME:controlDebug:", null, 4, null);
        if (strM305704670467046704648 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704648, (String) null, 2, (DefaultConstructorMarker) null));
            int iM37520416041604160417 = m37520416041604160416();
            if ((iM37520416041604160417 * (f181604160416041604160416 + iM37520416041604160417)) % f1819041604160416 != 0) {
                f18170416041604160416 = m37520416041604160416();
                f18180416041604160416 = 47;
            }
        }
        if (((m37520416041604160416() + f181604160416041604160416) * m37520416041604160416()) % f1819041604160416 != f18180416041604160416) {
            f18170416041604160416 = 81;
            f18180416041604160416 = 22;
        }
        String strM305704670467046704649 = C0303.m30570467046704670467(c0304, enumC0279, "MMEController:getPendingMessagesFromServer:", null, 4, null);
        if (strM305704670467046704649 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704649, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704650 = C0303.m30570467046704670467(c0304, enumC0279, "MME:generateCustomerResponsePayload:", null, 4, null);
        if (strM305704670467046704650 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704650, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704651 = C0303.m30570467046704670467(c0304, enumC0279, "MME:generateUpdateDeviceTokenPayload:", null, 4, null);
        if (strM305704670467046704651 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704651, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704652 = C0303.m30570467046704670467(c0304, enumC0279, "MME:isDeviceTokenUpdated:", null, 4, null);
        if (strM305704670467046704652 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704652, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704653 = C0303.m30570467046704670467(c0304, enumC0279, "MMEController:sendCustomerResponse:", null, 4, null);
        if (strM305704670467046704653 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704653, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704654 = C0303.m30570467046704670467(c0304, enumC0279, "MME:generatePendingMessagesRequest:", null, 4, null);
        if (strM305704670467046704654 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704654, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704655 = C0303.m30570467046704670467(c0304, enumC0279, "MMEController:updateDeviceToken:", null, 4, null);
        if (strM305704670467046704655 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704655, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704656 = C0303.m30570467046704670467(c0304, enumC0279, "screenStart:", null, 4, null);
        if (strM305704670467046704656 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704656, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704657 = C0303.m30570467046704670467(c0304, enumC0279, "screenEnd:", null, 4, null);
        if (strM305704670467046704657 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704657, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704658 = C0303.m30570467046704670467(c0304, enumC0279, "upload:", null, 4, null);
        if (strM305704670467046704658 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704658, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704659 = C0303.m30570467046704670467(c0304, enumC0279, "dispatchEvents:", null, 4, null);
        if (strM305704670467046704659 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704659, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704660 = C0303.m30570467046704670467(c0304, enumC0279, "randomLargeLong:", null, 4, null);
        if (strM305704670467046704660 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704660, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704661 = C0303.m30570467046704670467(c0304, enumC0279, "getSessionId:", null, 4, null);
        if (strM305704670467046704661 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704661, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704662 = C0303.m30570467046704670467(c0304, enumC0279, "setSessionId:", null, 4, null);
        if (strM305704670467046704662 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704662, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704663 = C0303.m30570467046704670467(c0304, enumC0279, "getUbaSessionId:", null, 4, null);
        if (strM305704670467046704663 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704663, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strM305704670467046704664 = C0303.m30570467046704670467(c0304, enumC0279, "MMEWrapper:start:", null, 4, null);
        if (strM305704670467046704664 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704664, (String) null, 2, (DefaultConstructorMarker) null));
            int i9 = f18170416041604160416;
            if ((i9 * (f181604160416041604160416 + i9)) % f1819041604160416 != 0) {
                f18170416041604160416 = 96;
                f18180416041604160416 = m37520416041604160416();
            }
            if (((m37520416041604160416() + m37530416041604160416()) * m37520416041604160416()) % f1819041604160416 != f18180416041604160416) {
                f18170416041604160416 = m37520416041604160416();
                f18180416041604160416 = m37520416041604160416();
            }
            int i10 = f18170416041604160416;
            if (((f181604160416041604160416 + i10) * i10) % f1819041604160416 != f18180416041604160416) {
                f18170416041604160416 = 53;
                f18180416041604160416 = m37520416041604160416();
            }
        }
        String strM305704670467046704665 = C0303.m30570467046704670467(c0304, enumC0279, "MMEWrapper:sendDeviceData:", null, 4, null);
        if (strM305704670467046704665 != null) {
            arrayList.add(new NameValuePair(strM305704670467046704665, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String[] strArr = new String[23];
        strArr[0] = "MMESuspendable:init:";
        strArr[1] = "MMESuspendable:upgrade:";
        strArr[2] = "MMESuspendable:isRegistered:";
        strArr[3] = "MMESuspendable:generateLogPayload:";
        strArr[4] = "MMESuspendable:generateListRequestPayload:";
        if (((m37520416041604160416() + f181604160416041604160416) * m37520416041604160416()) % f1819041604160416 != f18180416041604160416) {
            f18170416041604160416 = m37520416041604160416();
            f18180416041604160416 = m37520416041604160416();
        }
        strArr[5] = "MMESuspendable:generateDeltaRequestPayload:";
        strArr[6] = "MMESuspendable:getListVersion:";
        strArr[7] = "MMESuspendable:handlePayload:";
        strArr[8] = "MMESuspendable:unRegister:";
        strArr[9] = "MMESuspendable:getRootDetectionState:";
        strArr[10] = "MMESuspendable:getMalwareDetectionState:";
        strArr[11] = "MMESuspendable:whiteBoxCreateItem:";
        strArr[12] = "MMESuspendable:whiteBoxUpdateItem:";
        strArr[13] = "MMESuspendable:whiteBoxReadItem:";
        strArr[14] = "MMESuspendable:whiteBoxDestroyItem:";
        strArr[15] = "MMESuspendable:authenticate:callback";
        strArr[16] = "MMESuspendable:authenticate:sequential";
        strArr[17] = "MMESuspendable:isBiometricsEnrolled:";
        strArr[18] = "MMESuspendable:generateRegistrationPayload:";
        strArr[19] = "MMESuspendable:generateCustomerResponsePayload:";
        strArr[20] = "MMESuspendable:generatePendingMessagesRequest:";
        strArr[21] = "MMESuspendable:generateUpdateDeviceTokenPayload:";
        strArr[22] = "MMESuspendable:isDeviceTokenUpdated:";
        for (String str : CollectionsKt.listOf(strArr)) {
            C0303 c0305 = c0304;
            if (C0303.m30570467046704670467(c0305, EnumC0279.f1080041C041C041C, str, null, 4, null) != null) {
                arrayList.add(new NameValuePair(str, (String) null, 2, (DefaultConstructorMarker) null));
            }
            if (((m37520416041604160416() + f181604160416041604160416) * m37520416041604160416()) % f1819041604160416 != f18180416041604160416) {
                f18170416041604160416 = m37520416041604160416();
                f18180416041604160416 = m37520416041604160416();
            }
            c0304 = c0305;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Ѓ0403Ѓ0403ЃЃЃ, reason: contains not printable characters */
    public final Object m375504030403(String str, Continuation<? super Unit> continuation) {
        Object objSend = f182104780478.send(str, continuation);
        return objSend == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: ЃЃЃ0403ЃЃЃ, reason: contains not printable characters */
    public final Job m37560403(CoroutineScope coroutineScope, C0303 c0303) {
        Intrinsics.checkNotNullParameter(coroutineScope, "scope");
        int i = f18170416041604160416;
        if ((i * (f181604160416041604160416 + i)) % f1819041604160416 != 0) {
            f18170416041604160416 = 77;
            f18180416041604160416 = m37520416041604160416();
            int i2 = f18170416041604160416;
            if ((i2 * (f181604160416041604160416 + i2)) % f1819041604160416 != 0) {
                f18170416041604160416 = m37520416041604160416();
                f18180416041604160416 = 48;
            }
        }
        Intrinsics.checkNotNullParameter(c0303, "storage");
        return BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C0443(c0303, null), 3, (Object) null);
    }
}
