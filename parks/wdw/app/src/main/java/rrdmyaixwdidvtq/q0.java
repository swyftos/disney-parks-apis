package rrdmyaixwdidvtq;

import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.analytics.OrionPamPaymentAnalyticsConstants;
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
import kotlinx.coroutines.f2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\bp\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0015R\u0014\u0010\u001b\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015R\u0014\u0010\u001c\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0015R\u0014\u0010\u001d\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0015R\u0014\u0010\u001e\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0015R\u0014\u0010\u001f\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0015R\u0014\u0010 \u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0015R\u0014\u0010!\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u0015R\u0014\u0010\"\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u0015R\u0014\u0010#\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u0015R\u0014\u0010$\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\u0015R\u0014\u0010%\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010\u0015R\u0014\u0010&\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\u0015R\u0014\u0010'\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010\u0015R\u0014\u0010(\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010\u0015R\u0014\u0010)\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010\u0015R\u0014\u0010*\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010\u0015R\u0014\u0010+\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010\u0015R\u0014\u0010,\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010\u0015R\u0014\u0010-\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010\u0015R\u0014\u0010.\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b.\u0010\u0015R\u0014\u0010/\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u0010\u0015R\u0014\u00100\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b0\u0010\u0015R\u0014\u00101\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b1\u0010\u0015R\u0014\u00102\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b2\u0010\u0015R\u0014\u00103\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b3\u0010\u0015R\u0014\u00104\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b4\u0010\u0015R\u0014\u00105\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b5\u0010\u0015R\u0014\u00106\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b6\u0010\u0015R\u0014\u00107\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b7\u0010\u0015R\u0014\u00108\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b8\u0010\u0015R\u0014\u00109\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b9\u0010\u0015R\u0014\u0010:\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b:\u0010\u0015R\u0014\u0010;\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b;\u0010\u0015R\u0014\u0010<\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b<\u0010\u0015R\u0014\u0010=\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b=\u0010\u0015R\u0014\u0010>\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b>\u0010\u0015R\u0014\u0010?\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b?\u0010\u0015R\u0014\u0010@\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b@\u0010\u0015R\u0014\u0010A\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bA\u0010\u0015R\u0014\u0010B\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bB\u0010\u0015R\u0014\u0010C\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bC\u0010\u0015R\u0014\u0010D\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bD\u0010\u0015R\u0014\u0010E\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bE\u0010\u0015R\u0014\u0010F\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bF\u0010\u0015R\u0014\u0010G\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bG\u0010\u0015R\u0014\u0010H\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bH\u0010\u0015R\u0014\u0010I\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bI\u0010\u0015R\u0014\u0010J\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bJ\u0010\u0015R\u0014\u0010K\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bK\u0010\u0015R\u0014\u0010L\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bL\u0010\u0015R\u0014\u0010M\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bM\u0010\u0015R\u0014\u0010N\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bN\u0010\u0015R\u0014\u0010O\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bO\u0010\u0015R\u0014\u0010P\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bP\u0010\u0015R\u0014\u0010Q\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bQ\u0010\u0015R\u0014\u0010R\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bR\u0010\u0015R\u0014\u0010S\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bS\u0010\u0015R\u0014\u0010T\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bT\u0010\u0015R\u0014\u0010U\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bU\u0010\u0015R\u0014\u0010V\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bV\u0010\u0015R\u0014\u0010W\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bW\u0010\u0015R\u0014\u0010X\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bX\u0010\u0015R\u0014\u0010Y\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bY\u0010\u0015R\u0014\u0010Z\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bZ\u0010\u0015R\u0014\u0010[\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b[\u0010\u0015R\u0014\u0010\\\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\\\u0010\u0015R\u0014\u0010]\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b]\u0010\u0015R\u0014\u0010^\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b^\u0010\u0015R\u0014\u0010_\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b_\u0010\u0015R\u0014\u0010`\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b`\u0010\u0015R\u0014\u0010a\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\ba\u0010\u0015R\u0014\u0010b\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bb\u0010\u0015R\u0014\u0010c\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bc\u0010\u0015R\u0014\u0010d\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bd\u0010\u0015R\u0014\u0010e\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\be\u0010\u0015R\u0014\u0010f\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bf\u0010\u0015R\u0014\u0010g\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bg\u0010\u0015R\u0014\u0010h\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bh\u0010\u0015R\u0014\u0010i\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bi\u0010\u0015R\u0014\u0010j\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bj\u0010\u0015R\u0014\u0010k\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bk\u0010\u0015R\u0014\u0010l\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bl\u0010\u0015R\u0014\u0010m\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bm\u0010\u0015R\u0014\u0010n\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bn\u0010\u0015R\u0014\u0010o\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bo\u0010\u0015R\u0014\u0010p\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bp\u0010\u0015R\u0014\u0010q\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bq\u0010\u0015R\u0014\u0010r\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\br\u0010\u0015R\u0014\u0010s\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bs\u0010\u0015R\u0014\u0010t\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bt\u0010\u0015R\u0014\u0010u\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bu\u0010\u0015R\u0014\u0010v\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bv\u0010\u0015R\u0014\u0010w\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bw\u0010\u0015R\u0014\u0010x\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bx\u0010\u0015R\u0014\u0010y\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\by\u0010\u0015R\u0014\u0010z\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bz\u0010\u0015R\u0014\u0010{\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b{\u0010\u0015R\u0014\u0010|\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b|\u0010\u0015R\u0014\u0010}\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b}\u0010\u0015R\u0014\u0010~\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b~\u0010\u0015R\u0014\u0010\u007f\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u007f\u0010\u0015R\u0016\u0010\u0080\u0001\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010\u0015R\u0016\u0010\u0081\u0001\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\u0015R\u001e\u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00020\u000f0\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0085\u0001"}, d2 = {"Lcom/inmobile/sse/utilities/ApiStats;", "", "<init>", "()V", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "storage", "", "Lcom/inmobile/sse/models/NameValuePair;", "getStoredApiStats", "(Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;)Ljava/util/List;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/f2;", "startEventProcessing", "(Lkotlinx/coroutines/p0;Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;)Lkotlinx/coroutines/f2;", "", "key", "", OrionPamPaymentAnalyticsConstants.STORE_KEY, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "MMECONTROLLERSUSPENDABLE_AUTHENTICATE", "Ljava/lang/String;", "MMECONTROLLERSUSPENDABLE_GETMALWAREDETECTIONSTATE", "MMECONTROLLERSUSPENDABLE_GETPENDINGMESSAGESFROMSERVER", "MMECONTROLLERSUSPENDABLE_GETROOTDETECTIONSTATE", "MMECONTROLLERSUSPENDABLE_INITIATE", "MMECONTROLLERSUSPENDABLE_REQUESTLISTUPDATE", "MMECONTROLLERSUSPENDABLE_REQUESTLISTVERSION", "MMECONTROLLERSUSPENDABLE_SENDCUSTOMERRESPONSE", "MMECONTROLLERSUSPENDABLE_SENDCUSTOMLOG", "MMECONTROLLERSUSPENDABLE_SENDLOGS", "MMECONTROLLERSUSPENDABLE_UNREGISTER", "MMECONTROLLERSUSPENDABLE_UPDATEDEVICETOKEN", "MMECONTROLLERSUSPENDABLE_WHITEBOXCREATEITEM", "MMECONTROLLERSUSPENDABLE_WHITEBOXDESTROYITEM", "MMECONTROLLERSUSPENDABLE_WHITEBOXREADITEM", "MMECONTROLLERSUSPENDABLE_WHITEBOXUPDATEITEM", "MMENETWORKINGSUSPENDABLE_SENDPAYLOADMULTIPART", "MMENETWORKING_SENDPAYLOADMULTIPART_CALLBACK", "MMENETWORKING_SENDPAYLOADMULTIPART_FUTURE", "MMESUSPEND_AUTHENTICATE_CALLBACK", "MMESUSPEND_AUTHENTICATE_SEQUENTIAL", "MMESUSPEND_GENERATECUSTOMERRESPONSEPAYLOAD", "MMESUSPEND_GENERATEDELTAREQUESTPAYLOAD", "MMESUSPEND_GENERATELISTREQUESTPAYLOAD", "MMESUSPEND_GENERATELOGPAYLOAD", "MMESUSPEND_GENERATEPENDINGMESSAGESREQUEST", "MMESUSPEND_GENERATEREGISTRATIONPAYLOAD", "MMESUSPEND_GENERATEUPDATEDEVICETOKENPAYLOAD", "MMESUSPEND_GETLISTVERSION", "MMESUSPEND_GETLOCALMODELSTATE", "MMESUSPEND_GETMALWAREDETECTIONSTATE", "MMESUSPEND_GETROOTDETECTIONSTATE", "MMESUSPEND_HANDLEPAYLOAD", "MMESUSPEND_INIT", "MMESUSPEND_ISBIOMETRICSENROLLED", "MMESUSPEND_ISDEVICETOKENUPDATED", "MMESUSPEND_ISREGISTERED", "MMESUSPEND_UNREGISTER", "MMESUSPEND_UPGRADE", "MMESUSPEND_WHITEBOXCREATEITEM", "MMESUSPEND_WHITEBOXDESTROYITEM", "MMESUSPEND_WHITEBOXREADITEM", "MMESUSPEND_WHITEBOXUPDATEITEM", "MMEWRAPPERSUSPENDABLE_SENDDEVICEDATA", "MMEWRAPPERSUSPENDABLE_START", "MMEWRAPPER_SENDDEVICEDATA", "MMEWRAPPER_START", "MME_AUTHENTICATE_KEY", "MME_CONTROLLER_AUTHENTICATE_KEY", "MME_CONTROLLER_GET_PENDING_MESSAGES_FROM_SERVER_KEY", "MME_CONTROLLER_GET_UBA_INSTANCE_KEY", "MME_CONTROLLER_INITIATE_KEY", "MME_CONTROLLER_INITIATE_OVERLOADS_KEY", "MME_CONTROLLER_LOCAL_MODEL_SCORING_STATE_KEY", "MME_CONTROLLER_MALWARE_DETECTION_KEY", "MME_CONTROLLER_REQUEST_LIST_UPDATE_KEY", "MME_CONTROLLER_REQUEST_LIST_UPDATE_OVERLOADS_KEY", "MME_CONTROLLER_REQUEST_LIST_VERSION_KEY", "MME_CONTROLLER_ROOT_DETECTION_KEY", "MME_CONTROLLER_SEND_CUSTOMER_RESPONSE_KEY", "MME_CONTROLLER_SEND_CUSTOM_LOG_KEY", "MME_CONTROLLER_SEND_CUSTOM_LOG_OVERLOADS_KEY", "MME_CONTROLLER_SEND_LOGS_KEY", "MME_CONTROLLER_SEND_LOGS_OVERLOADS_KEY", "MME_CONTROLLER_UNREGISTER_KEY", "MME_CONTROLLER_UPDATE_DEVICE_TOKEN_KEY", "MME_CONTROLLER_WHITEBOX_CREATE_KEY", "MME_CONTROLLER_WHITEBOX_DESTROY_KEY", "MME_CONTROLLER_WHITEBOX_READ_KEY", "MME_CONTROLLER_WHITEBOX_UPDATE_KEY", "MME_CONTROL_DEBUG_KEY", "MME_GENERATE_CUSTOM_LOG_PAYLOAD_KEY", "MME_GENERATE_DELTA_REQUEST_PAYLOAD_KEY", "MME_GENERATE_LIST_REQUEST_PAYLOAD_KEY", "MME_GENERATE_LOG_PAYLOAD_KEY", "MME_GEN_CUSTOMER_RESPONSE_PAYLOAD_KEY", "MME_GEN_PENDING_MESSAGES_REQUEST_KEY", "MME_GEN_REG_PAYLOAD_KEY", "MME_GEN_REG_PAYLOAD_OVERLOADS_KEY", "MME_GEN_UPDATE_DEVICE_TOKEN_KEY", "MME_GET_LIST_VERSION_KEY", "MME_GET_LOCAL_MODEL_SCORING_STATE_KEY", "MME_GET_MALWARE_DETECTION_STATE_KEY", "MME_GET_ROOT_DETECTION_STATE_KEY", "MME_HANDLE_PAYLOAD_KEY", "MME_INIT_KEY", "MME_INIT_OVERLOADS_KEY", "MME_IS_BIOMETRICS_ENABLED_KEY", "MME_IS_DEVICE_TOKEN_UPDATED_KEY", "MME_IS_REGISTERED_KEY", "MME_PRINT_DEVICE_DESCRIPTION_KEY", "MME_UNREGISTER_KEY", "MME_UPGRADE_KEY", "MME_UPGRADE_OVERLOADS_KEY", "MME_WHITEBOX_CREATE_ITEM_KEY", "MME_WHITEBOX_DESTROY_ITEM_KEY", "MME_WHITEBOX_READ_ITEM_KEY", "MME_WHITEBOX_UPDATE_ITEM_KEY", "MULTIPARTREQUESTUTIL_SENDBYTES", "MULTIPARTREQUESTUTIL_SENDOBJECT", "MULTIPARTREQUESTUTIL_SENDUBABYTES", "UBA_DISPATCH_EVENTS_KEY", "UBA_GET_SESSION_ID_KEY", "UBA_GET_UBA_SESSION_ID_KEY", "UBA_RAND_LARGE_LONG_KEY", "UBA_SCREEN_END_KEY", "UBA_SCREEN_START_KEY", "UBA_SET_SESSION_ID_KEY", "UBA_UPLOAD_KEY", "Loo0/g;", "apiUsageEvents", "Loo0/g;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nApiStats.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApiStats.kt\ncom/inmobile/sse/utilities/ApiStats\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,536:1\n1#2:537\n1855#3,2:538\n*S KotlinDebug\n*F\n+ 1 ApiStats.kt\ncom/inmobile/sse/utilities/ApiStats\n*L\n498#1:538,2\n*E\n"})
public final class q0 {

    @NotNull
    public static final q0 a;

    @NotNull
    private static final oo0.g<String> b;
    public static int c = 16;
    public static int d = 0;
    public static int e = 1;
    public static int f = 2;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.utilities.ApiStats$startEventProcessing$1", f = "ApiStats.kt", i = {0, 0, 0}, l = {544}, m = "invokeSuspend", n = {"$this$launch", "eventsSeenThisSession", "$this$consume$iv$iv"}, s = {"L$0", "L$1", "L$3"})
    @SourceDebugExtension({"SMAP\nApiStats.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApiStats.kt\ncom/inmobile/sse/utilities/ApiStats$startEventProcessing$1\n+ 2 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n*L\n1#1,536:1\n103#2:537\n80#2,6:538\n104#2,2:544\n90#2:546\n86#2,4:547\n*S KotlinDebug\n*F\n+ 1 ApiStats.kt\ncom/inmobile/sse/utilities/ApiStats$startEventProcessing$1\n*L\n519#1:537\n519#1:538,6\n519#1:544,2\n519#1:546\n519#1:547,4\n*E\n"})
    public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public Object o;
        public Object p;
        public Object q;
        public Object r;
        public int s;
        private /* synthetic */ Object t;
        public final /* synthetic */ wr0.h0 u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(wr0.h0 h0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.u = h0Var;
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 77;
        }

        public static int n() {
            return 0;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.u, continuation);
            int iM = m();
            int iK = (iM * (k() + iM)) % l();
            int iM2 = m();
            int iK2 = (iM2 * (k() + iM2)) % l();
            aVar.t = obj;
            return aVar;
        }

        @Nullable
        public final Object e(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            int iM = m();
            if ((iM * (k() + iM)) % l() != 0) {
                int iM2 = m();
                int iK = (iM2 * (k() + iM2)) % l();
            }
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            if (((m() + k()) * m()) % l() != n()) {
                int iM = ((m() + k()) * m()) % l();
                n();
            }
            return e((kotlinx.coroutines.p0) obj, (Continuation) obj2);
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
        @org.jetbrains.annotations.Nullable
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 203
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.q0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        q0 q0Var = new q0();
        int iF = f();
        if ((iF * (e + iF)) % f != 0) {
            c = f();
            d = f();
        }
        a = q0Var;
        int i = c;
        if (((e + i) * i) % f != d) {
            c = 52;
            d = 6;
        }
        b = oo0.j.b(Integer.MAX_VALUE, (oo0.a) null, (Function1) null, 6, (Object) null);
    }

    private q0() {
    }

    public static final /* synthetic */ oo0.g c() {
        oo0.g<String> gVar = b;
        int i = c;
        if ((i * (e + i)) % f != 0) {
            c = 13;
            d = f();
        }
        return gVar;
    }

    public static int e() {
        return 2;
    }

    public static int f() {
        return 2;
    }

    public static int g() {
        return 1;
    }

    @NotNull
    public final List<NameValuePair> a(@NotNull wr0.h0 h0Var) {
        Intrinsics.checkNotNullParameter(h0Var, "storage");
        ArrayList arrayList = new ArrayList();
        wr0.d0 d0Var = wr0.d0.f202041C041C041C;
        wr0.h0 h0Var2 = h0Var;
        String strH = wr0.h0.h(h0Var2, d0Var, "a_apiStatsMMEControllerGetUbaInstance", null, 4, null);
        if (strH != null) {
            arrayList.add(new NameValuePair(strH, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH2 = wr0.h0.h(h0Var2, d0Var, "a_apiStatsMMEControllerUnregister", null, 4, null);
        if (strH2 != null) {
            arrayList.add(new NameValuePair(strH2, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH3 = wr0.h0.h(h0Var2, d0Var, "a_apiStatsMmeControllerSendLogs", null, 4, null);
        if (strH3 != null) {
            arrayList.add(new NameValuePair(strH3, (String) null, 2, (DefaultConstructorMarker) null));
        }
        int i = c;
        if (((e + i) * i) % f != d) {
            c = 60;
            d = 24;
        }
        String strH4 = wr0.h0.h(h0Var2, d0Var, "a_apiStatsMmeControllerSendCustomLogs", null, 4, null);
        if (strH4 != null) {
            arrayList.add(new NameValuePair(strH4, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH5 = wr0.h0.h(h0Var2, d0Var, "a_apiStatsMmeControllerRequestListVersion", null, 4, null);
        if (strH5 != null) {
            arrayList.add(new NameValuePair(strH5, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH6 = wr0.h0.h(h0Var2, d0Var, "a_apiStatsMmeControllerRequestListUpdate", null, 4, null);
        if (strH6 != null) {
            int i2 = c;
            if (((e + i2) * i2) % f != d) {
                c = f();
                d = f();
            }
            arrayList.add(new NameValuePair(strH6, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH7 = wr0.h0.h(h0Var2, d0Var, "a_apiStatsSendLogsOverloads", null, 4, null);
        if (strH7 != null) {
            int i3 = c;
            if ((i3 * (e + i3)) % f != 0) {
                c = 17;
                d = 48;
            }
            int i4 = c;
            if ((i4 * (g() + i4)) % f != 0) {
                c = f();
                d = 85;
            }
            arrayList.add(new NameValuePair(strH7, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH8 = wr0.h0.h(h0Var2, d0Var, "a_apiStatsSendLogsCustomOverloads", null, 4, null);
        if (strH8 != null) {
            arrayList.add(new NameValuePair(strH8, (String) null, 2, (DefaultConstructorMarker) null));
        }
        int i5 = c;
        if ((i5 * (e + i5)) % e() != 0) {
            c = 8;
            d = 71;
        }
        String strH9 = wr0.h0.h(h0Var2, d0Var, "a_apiStatsrequestListUpdateOverloads", null, 4, null);
        if (strH9 != null) {
            arrayList.add(new NameValuePair(strH9, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH10 = wr0.h0.h(h0Var2, d0Var, "a_apiStatsInitiateOverloads", null, 4, null);
        if (strH10 != null) {
            arrayList.add(new NameValuePair(strH10, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH11 = wr0.h0.h(h0Var2, d0Var, "a_apiStatsgetRootDetectionState", null, 4, null);
        if (strH11 != null) {
            arrayList.add(new NameValuePair(strH11, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH12 = wr0.h0.h(h0Var2, d0Var, "a_apiStatsMmeControllerGetMalwareDetection", null, 4, null);
        if (strH12 != null) {
            arrayList.add(new NameValuePair(strH12, (String) null, 2, (DefaultConstructorMarker) null));
            int i6 = c;
            if ((i6 * (e + i6)) % f != 0) {
                c = f();
                d = 71;
            }
        }
        String strH13 = wr0.h0.h(h0Var2, d0Var, "a_apiStatsMMEControllerwhiteBoxCreateItem", null, 4, null);
        if (strH13 != null) {
            arrayList.add(new NameValuePair(strH13, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH14 = wr0.h0.h(h0Var2, d0Var, "a_apiStatsMMEControllerwhiteBoxReadItem", null, 4, null);
        if (strH14 != null) {
            arrayList.add(new NameValuePair(strH14, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH15 = wr0.h0.h(h0Var2, d0Var, "a_apiStatsMMEControllerwhiteBoxUpdateItem", null, 4, null);
        if (strH15 != null) {
            arrayList.add(new NameValuePair(strH15, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH16 = wr0.h0.h(h0Var2, d0Var, "a_apiStatsMMEControllerwhiteBoxDestroyItem", null, 4, null);
        if (strH16 != null) {
            arrayList.add(new NameValuePair(strH16, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH17 = wr0.h0.h(h0Var2, d0Var, "a_apiStatsMMEControllerauthenticate", null, 4, null);
        if (strH17 != null) {
            arrayList.add(new NameValuePair(strH17, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH18 = wr0.h0.h(h0Var2, d0Var, "a_apiStatsInitiate", null, 4, null);
        if (strH18 != null) {
            arrayList.add(new NameValuePair(strH18, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH19 = wr0.h0.h(h0Var2, d0Var, "MME:printDeviceDescription:", null, 4, null);
        if (strH19 != null) {
            arrayList.add(new NameValuePair(strH19, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH20 = wr0.h0.h(h0Var2, d0Var, "MME:init:", null, 4, null);
        if (strH20 != null) {
            arrayList.add(new NameValuePair(strH20, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH21 = wr0.h0.h(h0Var2, d0Var, "MME:Overloads:init:", null, 4, null);
        if (strH21 != null) {
            arrayList.add(new NameValuePair(strH21, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH22 = wr0.h0.h(h0Var2, d0Var, "MME:upgrade:", null, 4, null);
        if (strH22 != null) {
            arrayList.add(new NameValuePair(strH22, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH23 = wr0.h0.h(h0Var2, d0Var, "MME:Overloads:upgrade:", null, 4, null);
        if (strH23 != null) {
            arrayList.add(new NameValuePair(strH23, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH24 = wr0.h0.h(h0Var2, d0Var, "MME:generateRegistrationPayload:", null, 4, null);
        if (strH24 != null) {
            arrayList.add(new NameValuePair(strH24, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH25 = wr0.h0.h(h0Var2, d0Var, "MME:Overloads:generateRegistrationPayload:", null, 4, null);
        if (strH25 != null) {
            int i7 = c;
            if ((i7 * (e + i7)) % f != 0) {
                c = f();
                d = f();
            }
            arrayList.add(new NameValuePair(strH25, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH26 = wr0.h0.h(h0Var2, d0Var, "MME:getRootDetectionState:", null, 4, null);
        if (strH26 != null) {
            arrayList.add(new NameValuePair(strH26, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH27 = wr0.h0.h(h0Var2, d0Var, "MME:getMalwareDetectionState:", null, 4, null);
        if (strH27 != null) {
            NameValuePair nameValuePair = new NameValuePair(strH27, (String) null, 2, (DefaultConstructorMarker) null);
            int i8 = c;
            if ((i8 * (e + i8)) % e() != 0) {
                c = f();
                d = f();
            }
            arrayList.add(nameValuePair);
        }
        String strH28 = wr0.h0.h(h0Var2, d0Var, "MME:whiteBoxCreateItem:", null, 4, null);
        if (strH28 != null) {
            arrayList.add(new NameValuePair(strH28, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH29 = wr0.h0.h(h0Var2, d0Var, "MEManager:whiteBoxReadItem:", null, 4, null);
        if (strH29 != null) {
            arrayList.add(new NameValuePair(strH29, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH30 = wr0.h0.h(h0Var2, d0Var, "MME:whiteBoxUpdateItem:", null, 4, null);
        if (strH30 != null) {
            arrayList.add(new NameValuePair(strH30, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH31 = wr0.h0.h(h0Var2, d0Var, "MME:whiteBoxDestroyItem:", null, 4, null);
        if (strH31 != null) {
            arrayList.add(new NameValuePair(strH31, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH32 = wr0.h0.h(h0Var2, d0Var, "MME:authenticate:", null, 4, null);
        if (strH32 != null) {
            arrayList.add(new NameValuePair(strH32, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH33 = wr0.h0.h(h0Var2, d0Var, "MME:isBiometricsEnrolled:", null, 4, null);
        if (strH33 != null) {
            arrayList.add(new NameValuePair(strH33, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH34 = wr0.h0.h(h0Var2, d0Var, "MME:isRegistered:", null, 4, null);
        if (strH34 != null) {
            arrayList.add(new NameValuePair(strH34, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH35 = wr0.h0.h(h0Var2, d0Var, "MME:generateLogPayload:", null, 4, null);
        if (strH35 != null) {
            arrayList.add(new NameValuePair(strH35, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH36 = wr0.h0.h(h0Var2, d0Var, "MME:generateCustomLogPayload:", null, 4, null);
        if (strH36 != null) {
            arrayList.add(new NameValuePair(strH36, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH37 = wr0.h0.h(h0Var2, d0Var, "MME:generateListRequestPayload:", null, 4, null);
        if (strH37 != null) {
            arrayList.add(new NameValuePair(strH37, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH38 = wr0.h0.h(h0Var2, d0Var, "MME:generateDeltaRequestPayload:", null, 4, null);
        if (strH38 != null) {
            arrayList.add(new NameValuePair(strH38, (String) null, 2, (DefaultConstructorMarker) null));
        }
        int iF = f();
        if ((iF * (e + iF)) % f != 0) {
            c = 54;
            d = f();
        }
        String strH39 = wr0.h0.h(h0Var2, d0Var, "MME:getListVersion:", null, 4, null);
        if (strH39 != null) {
            arrayList.add(new NameValuePair(strH39, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH40 = wr0.h0.h(h0Var2, d0Var, "MME:handlePayload:", null, 4, null);
        if (strH40 != null) {
            arrayList.add(new NameValuePair(strH40, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH41 = wr0.h0.h(h0Var2, d0Var, "MME:unRegister:", null, 4, null);
        if (strH41 != null) {
            arrayList.add(new NameValuePair(strH41, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH42 = wr0.h0.h(h0Var2, d0Var, "MME:controlDebug:", null, 4, null);
        if (strH42 != null) {
            arrayList.add(new NameValuePair(strH42, (String) null, 2, (DefaultConstructorMarker) null));
            int iF2 = f();
            if ((iF2 * (e + iF2)) % f != 0) {
                c = f();
                d = 47;
            }
        }
        if (((f() + e) * f()) % f != d) {
            c = 81;
            d = 22;
        }
        String strH43 = wr0.h0.h(h0Var2, d0Var, "MMEController:getPendingMessagesFromServer:", null, 4, null);
        if (strH43 != null) {
            arrayList.add(new NameValuePair(strH43, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH44 = wr0.h0.h(h0Var2, d0Var, "MME:generateCustomerResponsePayload:", null, 4, null);
        if (strH44 != null) {
            arrayList.add(new NameValuePair(strH44, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH45 = wr0.h0.h(h0Var2, d0Var, "MME:generateUpdateDeviceTokenPayload:", null, 4, null);
        if (strH45 != null) {
            arrayList.add(new NameValuePair(strH45, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH46 = wr0.h0.h(h0Var2, d0Var, "MME:isDeviceTokenUpdated:", null, 4, null);
        if (strH46 != null) {
            arrayList.add(new NameValuePair(strH46, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH47 = wr0.h0.h(h0Var2, d0Var, "MMEController:sendCustomerResponse:", null, 4, null);
        if (strH47 != null) {
            arrayList.add(new NameValuePair(strH47, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH48 = wr0.h0.h(h0Var2, d0Var, "MME:generatePendingMessagesRequest:", null, 4, null);
        if (strH48 != null) {
            arrayList.add(new NameValuePair(strH48, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH49 = wr0.h0.h(h0Var2, d0Var, "MMEController:updateDeviceToken:", null, 4, null);
        if (strH49 != null) {
            arrayList.add(new NameValuePair(strH49, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH50 = wr0.h0.h(h0Var2, d0Var, "screenStart:", null, 4, null);
        if (strH50 != null) {
            arrayList.add(new NameValuePair(strH50, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH51 = wr0.h0.h(h0Var2, d0Var, "screenEnd:", null, 4, null);
        if (strH51 != null) {
            arrayList.add(new NameValuePair(strH51, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH52 = wr0.h0.h(h0Var2, d0Var, "upload:", null, 4, null);
        if (strH52 != null) {
            arrayList.add(new NameValuePair(strH52, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH53 = wr0.h0.h(h0Var2, d0Var, "dispatchEvents:", null, 4, null);
        if (strH53 != null) {
            arrayList.add(new NameValuePair(strH53, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH54 = wr0.h0.h(h0Var2, d0Var, "randomLargeLong:", null, 4, null);
        if (strH54 != null) {
            arrayList.add(new NameValuePair(strH54, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH55 = wr0.h0.h(h0Var2, d0Var, "getSessionId:", null, 4, null);
        if (strH55 != null) {
            arrayList.add(new NameValuePair(strH55, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH56 = wr0.h0.h(h0Var2, d0Var, "setSessionId:", null, 4, null);
        if (strH56 != null) {
            arrayList.add(new NameValuePair(strH56, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH57 = wr0.h0.h(h0Var2, d0Var, "getUbaSessionId:", null, 4, null);
        if (strH57 != null) {
            arrayList.add(new NameValuePair(strH57, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String strH58 = wr0.h0.h(h0Var2, d0Var, "MMEWrapper:start:", null, 4, null);
        if (strH58 != null) {
            arrayList.add(new NameValuePair(strH58, (String) null, 2, (DefaultConstructorMarker) null));
            int i9 = c;
            if ((i9 * (e + i9)) % f != 0) {
                c = 96;
                d = f();
            }
            if (((f() + g()) * f()) % f != d) {
                c = f();
                d = f();
            }
            int i10 = c;
            if (((e + i10) * i10) % f != d) {
                c = 53;
                d = f();
            }
        }
        String strH59 = wr0.h0.h(h0Var2, d0Var, "MMEWrapper:sendDeviceData:", null, 4, null);
        if (strH59 != null) {
            arrayList.add(new NameValuePair(strH59, (String) null, 2, (DefaultConstructorMarker) null));
        }
        String[] strArr = new String[23];
        strArr[0] = "MMESuspendable:init:";
        strArr[1] = "MMESuspendable:upgrade:";
        strArr[2] = "MMESuspendable:isRegistered:";
        strArr[3] = "MMESuspendable:generateLogPayload:";
        strArr[4] = "MMESuspendable:generateListRequestPayload:";
        if (((f() + e) * f()) % f != d) {
            c = f();
            d = f();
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
            wr0.h0 h0Var3 = h0Var2;
            if (wr0.h0.h(h0Var3, wr0.d0.f202041C041C041C, str, null, 4, null) != null) {
                arrayList.add(new NameValuePair(str, (String) null, 2, (DefaultConstructorMarker) null));
            }
            if (((f() + e) * f()) % f != d) {
                c = f();
                d = f();
            }
            h0Var2 = h0Var3;
        }
        return arrayList;
    }

    @Nullable
    public final Object b(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        Object objR = b.r(str, continuation);
        return objR == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objR : Unit.INSTANCE;
    }

    @NotNull
    public final f2 d(@NotNull kotlinx.coroutines.p0 p0Var, @NotNull wr0.h0 h0Var) {
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        int i = c;
        if ((i * (e + i)) % f != 0) {
            c = 77;
            d = f();
            int i2 = c;
            if ((i2 * (e + i2)) % f != 0) {
                c = f();
                d = 48;
            }
        }
        Intrinsics.checkNotNullParameter(h0Var, "storage");
        return kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(h0Var, null), 3, (Object) null);
    }
}
