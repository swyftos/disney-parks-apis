package rrdmyaixwdidvtq;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.inmobile.InMobileException;
import com.inmobile.InMobileFailedException;
import com.inmobile.RootLog;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰϕΰΰΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0010!\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J'\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\rH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\nH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015H\u0003J\u0019\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\nH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J\b\u0010\u0018\u001a\u00020\u0004H\u0002J\u001f\u0010\u0019\u001a\u00020\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u001bH\u0082Hø\u0001\u0000¢\u0006\u0002\u0010\u001cJ'\u0010\u001d\u001a\u00020\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u001b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0082Hø\u0001\u0000¢\u0006\u0002\u0010 J?\u0010!\u001a\u00020\"2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u001b2\b\b\u0002\u0010#\u001a\u00020$2\u0014\b\u0004\u0010%\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\"0&H\u0082Hø\u0001\u0000¢\u0006\u0002\u0010(J\u0012\u0010)\u001a\b\u0012\u0004\u0012\u00020+0**\u00020,H\u0002J\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040**\u0004\u0018\u00010,H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006."}, d2 = {"Lcom/inmobile/sse/utilities/RootDetection;", "", "()V", "ROOT_SDK_VERSION", "", "rootSDKVersion", "sigFileVersion", "getSigFileVersion", "()Ljava/lang/String;", "detectRoot", "", "detectHiddenBinaries", "binaries", "", "(ZLjava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectRootCloak", "isRooted", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findRootApplications", "", "applicationSet", "", "getRootDetectionLog", "Lcom/inmobile/RootLog;", "loadRootSigFile", "runCommand", "commandWithArgs", "", "([Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runCommandForHead", "lines", "", "([Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runCommandWithTimeout", "", Constants.TIMEOUT, "", "outputHandler", "Lkotlin/Function1;", "Ljava/io/BufferedReader;", "([Ljava/lang/String;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "asObjectSequence", "Lkotlin/sequences/Sequence;", "Lorg/json/JSONObject;", "Lorg/json/JSONArray;", "asStringSequence", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nRootDetection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RootDetection.kt\ncom/inmobile/sse/utilities/RootDetection\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,402:1\n391#1,2:412\n359#1,7:414\n379#1,2:421\n399#1:423\n383#1,2:426\n359#1,7:428\n379#1,9:435\n383#1,2:444\n359#1,7:446\n379#1,9:453\n359#1,7:462\n379#1,2:469\n359#1,7:471\n379#1,2:478\n1295#2,2:403\n1295#2,2:408\n1295#2:410\n1295#2:411\n1296#2:424\n1296#2:425\n1855#3,2:405\n1#4:407\n*S KotlinDebug\n*F\n+ 1 RootDetection.kt\ncom/inmobile/sse/utilities/RootDetection\n*L\n327#1:412,2\n327#1:414,7\n327#1:421,2\n327#1:423\n339#1:426,2\n339#1:428,7\n339#1:435,9\n347#1:444,2\n347#1:446,7\n347#1:453,9\n384#1:462,7\n384#1:469,2\n392#1:471,7\n392#1:478,2\n116#1:403,2\n298#1:408,2\n310#1:410\n325#1:411\n325#1:424\n310#1:425\n220#1:405,2\n*E\n"})
public final class C0459 {

    /* JADX INFO: renamed from: ф044404440444ф04440444, reason: contains not printable characters */
    public static int f187604440444044404440444 = 32;

    /* JADX INFO: renamed from: ф0444ф0444ф04440444, reason: contains not printable characters */
    public static int f18770444044404440444 = 1;

    /* JADX INFO: renamed from: фф04440444ф04440444, reason: contains not printable characters */
    public static int f18780444044404440444 = 2;

    /* JADX INFO: renamed from: ффф0444ф04440444, reason: contains not printable characters */
    public static int f1879044404440444;

    /* JADX INFO: renamed from: Ѹ0478Ѹ0478ѸѸ0478, reason: contains not printable characters */
    public static final C0459 f1880047804780478 = new C0459();

    /* JADX INFO: renamed from: ѸѸѸѸ0478Ѹ0478, reason: contains not printable characters */
    private static final String f188104780478;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰϕΰΰΰ$πζζζπππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lkotlin/sequences/Sequence;", "", "it", "Lorg/json/JSONObject;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0460 extends Lambda implements Function1<JSONObject, Sequence<? extends String>> {

        /* JADX INFO: renamed from: ннннн043Dн, reason: contains not printable characters */
        public static final C0460 f1882043D;

        static {
            C0460 c0460 = new C0460();
            int iM3836045F045F = m3836045F045F();
            int iM3835045F045F045F = (iM3836045F045F * (m3835045F045F045F() + iM3836045F045F)) % m3833045F045F045F045F();
            f1882043D = c0460;
        }

        public C0460() {
            super(1);
        }

        /* JADX INFO: renamed from: џ045F045F045Fџџ045F, reason: contains not printable characters */
        public static int m3833045F045F045F045F() {
            return 2;
        }

        /* JADX INFO: renamed from: џ045Fџ045Fџџ045F, reason: contains not printable characters */
        public static int m3834045F045F045F() {
            return 0;
        }

        /* JADX INFO: renamed from: џџ045F045Fџџ045F, reason: contains not printable characters */
        public static int m3835045F045F045F() {
            return 1;
        }

        /* JADX INFO: renamed from: џџџ045Fџџ045F, reason: contains not printable characters */
        public static int m3836045F045F() {
            return 70;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM3836045F045F = m3836045F045F() + m3835045F045F045F();
            int iM3836045F045F2 = ((m3836045F045F() + m3835045F045F045F()) * m3836045F045F()) % m3833045F045F045F045F();
            m3834045F045F045F();
            int iM3836045F045F3 = (iM3836045F045F * m3836045F045F()) % m3833045F045F045F045F();
            m3834045F045F045F();
            return m383704030403040304030403((JSONObject) obj);
        }

        /* JADX INFO: renamed from: Ѓ04030403Ѓ040304030403, reason: contains not printable characters */
        public final Sequence<String> m383704030403040304030403(JSONObject jSONObject) {
            if (((m3836045F045F() + m3835045F045F045F()) * m3836045F045F()) % m3833045F045F045F045F() != m3834045F045F045F()) {
                int iM3836045F045F = m3836045F045F();
                int iM3835045F045F045F = (iM3836045F045F * (m3835045F045F045F() + iM3836045F045F)) % m3833045F045F045F045F();
            }
            Intrinsics.checkNotNullParameter(jSONObject, "it");
            return C0459.m3825047204720472(C0459.f1880047804780478, jSONObject.names());
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰϕΰΰΰ$πζζππζπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.utilities.RootDetection$sigFileVersion$1", f = "RootDetection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0461 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: нн043Dнн043D043D, reason: contains not printable characters */
        public int f1883043D043D043D;

        public C0461(Continuation<? super C0461> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: ђ045204520452ђ0452ђ, reason: contains not printable characters */
        public static int m38380452045204520452() {
            return 1;
        }

        /* JADX INFO: renamed from: ђ0452ђђ04520452ђ, reason: contains not printable characters */
        public static int m3839045204520452() {
            return 0;
        }

        /* JADX INFO: renamed from: ђђ04520452ђ0452ђ, reason: contains not printable characters */
        public static int m3840045204520452() {
            return 93;
        }

        /* JADX INFO: renamed from: ђђђђ04520452ђ, reason: contains not printable characters */
        public static int m384104520452() {
            return 2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0461 c0461 = new C0461(continuation);
            int iM3840045204520452 = ((m3840045204520452() + m38380452045204520452()) * m3840045204520452()) % m384104520452();
            int iM3840045204520453 = ((m3840045204520452() + m38380452045204520452()) * m3840045204520452()) % m384104520452();
            m3839045204520452();
            m3839045204520452();
            return c0461;
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f1883043D043D043D == 0) {
                ResultKt.throwOnFailure(obj);
                String strM3059046704670467 = C0303.m3059046704670467(C0351.f1424044A044A044A044A.m3309040704070407().m329704290429(), "rootSigListVersion", null, 2, null);
                return strM3059046704670467 == null ? "" : strM3059046704670467;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            int iM3840045204520452 = m3840045204520452();
            if ((iM3840045204520452 * (m38380452045204520452() + iM3840045204520452)) % m384104520452() == 0) {
                throw illegalStateException;
            }
            int iM3840045204520453 = m3840045204520452();
            int iM38380452045204520452 = (iM3840045204520453 * (m38380452045204520452() + iM3840045204520453)) % m384104520452();
            throw illegalStateException;
        }

        /* JADX INFO: renamed from: ѲѲѲ04720472ѲѲ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            C0461 c0461Create = create(coroutineScope, continuation);
            Unit unit = Unit.INSTANCE;
            int iM3840045204520452 = m3840045204520452();
            if ((iM3840045204520452 * (m38380452045204520452() + iM3840045204520452)) % m384104520452() != 0) {
                int iM3840045204520453 = ((m3840045204520452() + m38380452045204520452()) * m3840045204520452()) % m384104520452();
                m3839045204520452();
            }
            return c0461Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰϕΰΰΰ$πζζππππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Ljava/io/File;", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0462 extends Lambda implements Function1<String, File> {

        /* JADX INFO: renamed from: Ѹ0478Ѹ0478047804780478, reason: contains not printable characters */
        public static final C0462 f188404780478047804780478 = new C0462();

        public C0462() {
            super(1);
        }

        /* JADX INFO: renamed from: џ045F045F045Fџ045Fџ, reason: contains not printable characters */
        public static int m3843045F045F045F045F() {
            return 1;
        }

        /* JADX INFO: renamed from: џ045Fџ045Fџ045Fџ, reason: contains not printable characters */
        public static int m3844045F045F045F() {
            return 40;
        }

        /* JADX INFO: renamed from: џџ045F045Fџ045Fџ, reason: contains not printable characters */
        public static int m3845045F045F045F() {
            return 0;
        }

        /* JADX INFO: renamed from: џџџџ045F045Fџ, reason: contains not printable characters */
        public static int m3846045F045F() {
            return 2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM3844045F045F045F = m3844045F045F045F() + m3843045F045F045F045F();
            int iM3844045F045F045F2 = m3844045F045F045F();
            int iM3843045F045F045F045F = (iM3844045F045F045F2 * (m3843045F045F045F045F() + iM3844045F045F045F2)) % m3846045F045F();
            int iM3844045F045F045F3 = (iM3844045F045F045F * m3844045F045F045F()) % m3846045F045F();
            m3845045F045F045F();
            return m38470403040304030403((String) obj);
        }

        /* JADX INFO: renamed from: Ѓ0403ЃЃ040304030403, reason: contains not printable characters */
        public final File m38470403040304030403(String str) {
            int iM3844045F045F045F = ((m3844045F045F045F() + m3843045F045F045F045F()) * m3844045F045F045F()) % m3846045F045F();
            m3845045F045F045F();
            Intrinsics.checkNotNullParameter(str, "it");
            return new File(str);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰϕΰΰΰ$πζπζζππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¨\u0006\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/inmobile/sse/utilities/RootDetection$runCommandWithTimeout$2$1"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.utilities.RootDetection$runCommandForHead$$inlined$runCommandWithTimeout$default$1", f = "RootDetection.kt", i = {0}, l = {366}, m = "invokeSuspend", n = {"$this$coroutineScope"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nRootDetection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RootDetection.kt\ncom/inmobile/sse/utilities/RootDetection$runCommandWithTimeout$2$1\n+ 2 RootDetection.kt\ncom/inmobile/sse/utilities/RootDetection\n*L\n1#1,402:1\n393#2,6:403\n*E\n"})
    public final class C0463 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: н043D043D043D043D043Dн, reason: contains not printable characters */
        public final /* synthetic */ String[] f1885043D043D043D043D043D;

        /* JADX INFO: renamed from: н043Dн043D043D043Dн, reason: contains not printable characters */
        public int f1886043D043D043D043D;

        /* JADX INFO: renamed from: н043Dнннн043D, reason: contains not printable characters */
        public final /* synthetic */ int f1887043D043D;

        /* JADX INFO: renamed from: нн043D043D043D043Dн, reason: contains not printable characters */
        private /* synthetic */ Object f1888043D043D043D043D;

        /* JADX INFO: renamed from: нн043Dннн043D, reason: contains not printable characters */
        public final /* synthetic */ Ref.ObjectRef f1889043D043D;

        /* JADX INFO: renamed from: нннннн043D, reason: contains not printable characters */
        public final /* synthetic */ long f1890043D;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰϕΰΰΰ$πζπζζππ$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\u008a@¨\u0006\u0004"}, d2 = {"<anonymous>", "Ljava/lang/Process;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;", "com/inmobile/sse/utilities/RootDetection$runCommandWithTimeout$2$1$process$1"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.inmobile.sse.utilities.RootDetection$runCommandWithTimeout$2$1$process$1", f = "RootDetection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nRootDetection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RootDetection.kt\ncom/inmobile/sse/utilities/RootDetection$runCommandWithTimeout$2$1$process$1\n*L\n1#1,402:1\n*E\n"})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Process>, Object> {

            /* JADX INFO: renamed from: н043D043Dннн043D, reason: contains not printable characters */
            public int f1891043D043D043D;

            /* JADX INFO: renamed from: ннн043Dнн043D, reason: contains not printable characters */
            public final /* synthetic */ String[] f1892043D043D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(String[] strArr, Continuation continuation) {
                super(2, continuation);
                this.f1892043D043D = strArr;
            }

            /* JADX INFO: renamed from: ђ04520452ђђђђ, reason: contains not printable characters */
            public static int m385304520452() {
                return 0;
            }

            /* JADX INFO: renamed from: ђ0452ђ0452ђђђ, reason: contains not printable characters */
            public static int m385404520452() {
                return 2;
            }

            /* JADX INFO: renamed from: ђђ0452ђђђђ, reason: contains not printable characters */
            public static int m38550452() {
                return 85;
            }

            /* JADX INFO: renamed from: ђђђ0452ђђђ, reason: contains not printable characters */
            public static int m38560452() {
                return 1;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f1892043D043D, continuation);
                int iM38550452 = ((m38550452() + m38560452()) * m38550452()) % m385404520452();
                m385304520452();
                int iM38550453 = ((m38550452() + m38560452()) * m38550452()) % m385404520452();
                m385304520452();
                return anonymousClass1;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                int iM38550452 = ((m38550452() + m38560452()) * m38550452()) % m385404520452();
                m385304520452();
                int iM38550453 = m38550452();
                int iM38560452 = (iM38550453 * (m38560452() + iM38550453)) % m385404520452();
                return m38570472((CoroutineScope) obj, (Continuation) obj2);
            }

            public final Object invokeSuspend(Object obj) {
                int iM38550452 = ((m38550452() + m38560452()) * m38550452()) % m385404520452();
                m385304520452();
                int iM38550453 = ((m38550452() + m38560452()) * m38550452()) % m385404520452();
                m385304520452();
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f1891043D043D043D != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Runtime.getRuntime().exec(this.f1892043D043D);
            }

            /* JADX INFO: renamed from: ѲѲѲ0472ѲѲѲ, reason: contains not printable characters */
            public final Object m38570472(CoroutineScope coroutineScope, Continuation<? super Process> continuation) {
                Object objInvokeSuspend = create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                int iM38550452 = ((m38550452() + m38560452()) * m38550452()) % m385404520452();
                m385304520452();
                return objInvokeSuspend;
            }
        }

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰϕΰΰΰ$πζπζζππ$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¨\u0006\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/inmobile/sse/utilities/RootDetection$runCommandWithTimeout$2$1$timeoutJob$1"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.inmobile.sse.utilities.RootDetection$runCommandWithTimeout$2$1$timeoutJob$1", f = "RootDetection.kt", i = {}, l = {370}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nRootDetection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RootDetection.kt\ncom/inmobile/sse/utilities/RootDetection$runCommandWithTimeout$2$1$timeoutJob$1\n*L\n1#1,402:1\n*E\n"})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: н043D043D043Dнн043D, reason: contains not printable characters */
            public final /* synthetic */ Process f1893043D043D043D043D;

            /* JADX INFO: renamed from: н043Dн043Dнн043D, reason: contains not printable characters */
            public int f1894043D043D043D;

            /* JADX INFO: renamed from: нн043D043Dнн043D, reason: contains not printable characters */
            public final /* synthetic */ long f1895043D043D043D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(long j, Process process, Continuation continuation) {
                super(2, continuation);
                this.f1895043D043D043D = j;
                this.f1893043D043D043D043D = process;
            }

            /* JADX INFO: renamed from: ђ045204520452ђђђ, reason: contains not printable characters */
            public static int m3858045204520452() {
                return 0;
            }

            /* JADX INFO: renamed from: ђ0452ђђ0452ђђ, reason: contains not printable characters */
            public static int m385904520452() {
                return 2;
            }

            /* JADX INFO: renamed from: ђђ04520452ђђђ, reason: contains not printable characters */
            public static int m386004520452() {
                return 3;
            }

            /* JADX INFO: renamed from: ђђђђ0452ђђ, reason: contains not printable characters */
            public static int m38610452() {
                return 1;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.f1895043D043D043D, this.f1893043D043D043D043D, continuation);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                int iM386004520452 = m386004520452();
                int iM38610452 = (iM386004520452 * (m38610452() + iM386004520452)) % m385904520452();
                return m386204720472((CoroutineScope) obj, (Continuation) obj2);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.f1894043D043D043D;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j = this.f1895043D043D043D;
                    this.f1894043D043D043D = 1;
                    Object objDelay = DelayKt.delay(j, this);
                    if (((m386004520452() + m38610452()) * m386004520452()) % m385904520452() != m3858045204520452()) {
                        int iM386004520452 = m386004520452();
                        int iM38610452 = (iM386004520452 * (m38610452() + iM386004520452)) % m385904520452();
                    }
                    if (objDelay == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.f1893043D043D043D043D.destroy();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: Ѳ0472Ѳ0472ѲѲѲ, reason: contains not printable characters */
            public final Object m386204720472(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                int iM386004520452 = m386004520452();
                int iM38610452 = (iM386004520452 * (m38610452() + iM386004520452)) % m385904520452();
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0463(String[] strArr, long j, Continuation continuation, int i, Ref.ObjectRef objectRef) {
            super(2, continuation);
            this.f1885043D043D043D043D043D = strArr;
            this.f1890043D = j;
            this.f1887043D043D = i;
            this.f1889043D043D = objectRef;
        }

        /* JADX INFO: renamed from: ђ0452ђђђђђ, reason: contains not printable characters */
        public static int m38480452() {
            return 0;
        }

        /* JADX INFO: renamed from: џ045Fџ045F045F045F045F, reason: contains not printable characters */
        public static int m3849045F045F045F045F045F() {
            return 1;
        }

        /* JADX INFO: renamed from: џџ045F045F045F045F045F, reason: contains not printable characters */
        public static int m3850045F045F045F045F045F() {
            return 2;
        }

        /* JADX INFO: renamed from: џџџ045F045F045F045F, reason: contains not printable characters */
        public static int m3851045F045F045F045F() {
            return 36;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0463 c0463 = new C0463(this.f1885043D043D043D043D043D, this.f1890043D, continuation, this.f1887043D043D, this.f1889043D043D);
            if (((m3851045F045F045F045F() + m3849045F045F045F045F045F()) * m3851045F045F045F045F()) % m3850045F045F045F045F045F() != m38480452()) {
                int iM3851045F045F045F045F = m3851045F045F045F045F();
                int iM3849045F045F045F045F045F = (iM3851045F045F045F045F * (m3849045F045F045F045F045F() + iM3851045F045F045F045F)) % m3850045F045F045F045F045F();
            }
            c0463.f1888043D043D043D043D = obj;
            return c0463;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            Object objM385204720472 = m385204720472((CoroutineScope) obj, (Continuation) obj2);
            int iM3851045F045F045F045F = m3851045F045F045F045F();
            int iM3849045F045F045F045F045F = m3849045F045F045F045F045F();
            int iM3851045F045F045F045F2 = ((m3851045F045F045F045F() + m3849045F045F045F045F045F()) * m3851045F045F045F045F()) % m3850045F045F045F045F045F();
            m38480452();
            int iM3850045F045F045F045F045F = (iM3851045F045F045F045F * (iM3849045F045F045F045F045F + iM3851045F045F045F045F)) % m3850045F045F045F045F045F();
            return objM385204720472;
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1886043D043D043D043D;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.f1888043D043D043D043D;
                CoroutineDispatcher io = Dispatchers.getIO();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f1885043D043D043D043D043D, null);
                this.f1888043D043D043D043D = coroutineScope2;
                this.f1886043D043D043D043D = 1;
                Object objWithContext = BuildersKt.withContext(io, anonymousClass1, this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                coroutineScope = coroutineScope2;
                obj = objWithContext;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                CoroutineScope coroutineScope3 = (CoroutineScope) this.f1888043D043D043D043D;
                ResultKt.throwOnFailure(obj);
                coroutineScope = coroutineScope3;
            }
            Process process = (Process) obj;
            int iM3851045F045F045F045F = m3851045F045F045F045F();
            int iM3849045F045F045F045F045F = (iM3851045F045F045F045F * (m3849045F045F045F045F045F() + iM3851045F045F045F045F)) % m3850045F045F045F045F045F();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.f1890043D, process, null);
            int iM3851045F045F045F045F2 = m3851045F045F045F045F();
            int iM3849045F045F045F045F045F2 = (iM3851045F045F045F045F2 * (m3849045F045F045F045F045F() + iM3851045F045F045F045F2)) % m3850045F045F045F045F045F();
            Job jobLaunch$default = BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, anonymousClass2, 3, (Object) null);
            InputStream inputStream = process.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "process.inputStream");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), 8192);
            try {
                StringBuilder sb = new StringBuilder();
                for (int i2 = 0; i2 < this.f1887043D043D; i2++) {
                    sb.append(bufferedReader.readLine());
                    Intrinsics.checkNotNullExpressionValue(sb, "append(value)");
                    sb.append('\n');
                    Intrinsics.checkNotNullExpressionValue(sb, "append('\\n')");
                }
                Ref.ObjectRef objectRef = this.f1889043D043D;
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
                objectRef.element = string;
                Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
                process.destroy();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: ѲѲ04720472ѲѲѲ, reason: contains not printable characters */
        public final Object m385204720472(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            C0463 c0463Create = create(coroutineScope, continuation);
            int iM3851045F045F045F045F = ((m3851045F045F045F045F() + m3849045F045F045F045F045F()) * m3851045F045F045F045F()) % m3850045F045F045F045F045F();
            m38480452();
            Object objInvokeSuspend = c0463Create.invokeSuspend(Unit.INSTANCE);
            int iM3851045F045F045F045F2 = m3851045F045F045F045F();
            int iM3849045F045F045F045F045F = (iM3851045F045F045F045F2 * (m3849045F045F045F045F045F() + iM3851045F045F045F045F2)) % m3850045F045F045F045F045F();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰϕΰΰΰ$πζπζπππ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.utilities.RootDetection", f = "RootDetection.kt", i = {0, 0, 0, 1, 1, 1}, l = {411, 429}, m = "detectRootCloak", n = {"this", "result$iv", "isRooted", "getPropResult", "result$iv", "isRooted"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0"})
    public static final class C0464 extends ContinuationImpl {

        /* JADX INFO: renamed from: н043D043Dнннн, reason: contains not printable characters */
        public boolean f1896043D043D;

        /* JADX INFO: renamed from: н043Dннннн, reason: contains not printable characters */
        public Object f1898043D;

        /* JADX INFO: renamed from: нн043D043Dннн, reason: contains not printable characters */
        public int f1899043D043D;

        /* JADX INFO: renamed from: нн043Dнннн, reason: contains not printable characters */
        public Object f1900043D;

        /* JADX INFO: renamed from: ннн043Dннн, reason: contains not printable characters */
        public /* synthetic */ Object f1901043D;

        public C0464(Continuation<? super C0464> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: џ045F045F045F045F045Fџ, reason: contains not printable characters */
        public static int m3863045F045F045F045F045F() {
            return 1;
        }

        /* JADX INFO: renamed from: џ045Fџ045F045F045Fџ, reason: contains not printable characters */
        public static int m3864045F045F045F045F() {
            return 44;
        }

        /* JADX INFO: renamed from: џџ045F045F045F045Fџ, reason: contains not printable characters */
        public static int m3865045F045F045F045F() {
            return 0;
        }

        /* JADX INFO: renamed from: џџџџџџ045F, reason: contains not printable characters */
        public static int m3866045F() {
            return 2;
        }

        public final Object invokeSuspend(Object obj) {
            this.f1901043D = obj;
            this.f1899043D043D |= Integer.MIN_VALUE;
            int iM3864045F045F045F045F = ((m3864045F045F045F045F() + m3863045F045F045F045F045F()) * m3864045F045F045F045F()) % m3866045F();
            int iM3864045F045F045F045F2 = m3864045F045F045F045F();
            int iM3863045F045F045F045F045F = (iM3864045F045F045F045F2 * (m3863045F045F045F045F045F() + iM3864045F045F045F045F2)) % m3866045F();
            m3865045F045F045F045F();
            return C0459.m38220472047204720472(C0459.this, false, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰϕΰΰΰ$πζππζππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lkotlin/sequences/Sequence;", "", "it", "Lorg/json/JSONObject;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0465 extends Lambda implements Function1<JSONObject, Sequence<? extends String>> {

        /* JADX INFO: renamed from: нн043Dнн043Dн, reason: contains not printable characters */
        public static final C0465 f1902043D043D = new C0465();

        static {
            int iM3870045F045F045F = ((m3870045F045F045F() + m3869045F045F045F045F()) * m3870045F045F045F()) % m3867045F045F045F045F045F();
            m3868045F045F045F045F();
            int iM3870045F045F045F2 = ((m3870045F045F045F() + m3869045F045F045F045F()) * m3870045F045F045F()) % m3867045F045F045F045F045F();
            m3868045F045F045F045F();
        }

        public C0465() {
            super(1);
        }

        /* JADX INFO: renamed from: џ045F045F045F045Fџ045F, reason: contains not printable characters */
        public static int m3867045F045F045F045F045F() {
            return 2;
        }

        /* JADX INFO: renamed from: џ045Fџ045F045Fџ045F, reason: contains not printable characters */
        public static int m3868045F045F045F045F() {
            return 0;
        }

        /* JADX INFO: renamed from: џџ045F045F045Fџ045F, reason: contains not printable characters */
        public static int m3869045F045F045F045F() {
            return 1;
        }

        /* JADX INFO: renamed from: џџџ045F045Fџ045F, reason: contains not printable characters */
        public static int m3870045F045F045F() {
            return 81;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM3870045F045F045F = m3870045F045F045F();
            int iM3869045F045F045F045F = (iM3870045F045F045F * (m3869045F045F045F045F() + iM3870045F045F045F)) % m3867045F045F045F045F045F();
            int iM3870045F045F045F2 = ((m3870045F045F045F() + m3869045F045F045F045F()) * m3870045F045F045F()) % m3867045F045F045F045F045F();
            m3868045F045F045F045F();
            return m387104030403040304030403((JSONObject) obj);
        }

        /* JADX INFO: renamed from: Ѓ0403Ѓ0403040304030403, reason: contains not printable characters */
        public final Sequence<String> m387104030403040304030403(JSONObject jSONObject) {
            int iM3870045F045F045F = ((m3870045F045F045F() + m3869045F045F045F045F()) * m3870045F045F045F()) % m3867045F045F045F045F045F();
            m3868045F045F045F045F();
            Intrinsics.checkNotNullParameter(jSONObject, "it");
            C0459 c0459 = C0459.f1880047804780478;
            int iM3870045F045F045F2 = m3870045F045F045F();
            int iM3869045F045F045F045F = (iM3870045F045F045F2 * (m3869045F045F045F045F() + iM3870045F045F045F2)) % m3867045F045F045F045F045F();
            return C0459.m3825047204720472(c0459, jSONObject.names());
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰϕΰΰΰ$πζπππππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "file", "Ljava/io/File;", "kotlin.jvm.PlatformType", "invoke", "(Ljava/io/File;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0466 extends Lambda implements Function1<File, Boolean> {

        /* JADX INFO: renamed from: Ѹ04780478Ѹ047804780478, reason: contains not printable characters */
        public static final C0466 f190304780478047804780478;

        static {
            int iM3873045F045F045F = ((m3873045F045F045F() + m3874045F045F045F()) * m3873045F045F045F()) % m3872045F045F045F045F();
            m3875045F();
            f190304780478047804780478 = new C0466();
        }

        public C0466() {
            super(1);
        }

        /* JADX INFO: renamed from: џ045F045F045F045Fџџ, reason: contains not printable characters */
        public static int m3872045F045F045F045F() {
            return 2;
        }

        /* JADX INFO: renamed from: џ045Fџ045F045Fџџ, reason: contains not printable characters */
        public static int m3873045F045F045F() {
            return 59;
        }

        /* JADX INFO: renamed from: џџ045F045F045Fџџ, reason: contains not printable characters */
        public static int m3874045F045F045F() {
            return 1;
        }

        /* JADX INFO: renamed from: џџџџџ045Fџ, reason: contains not printable characters */
        public static int m3875045F() {
            return 0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Boolean boolM387604030403040304030403 = m387604030403040304030403((File) obj);
            int iM3873045F045F045F = ((m3873045F045F045F() + m3874045F045F045F()) * m3873045F045F045F()) % m3872045F045F045F045F();
            m3875045F();
            return boolM387604030403040304030403;
        }

        /* JADX INFO: renamed from: Ѓ040304030403Ѓ04030403, reason: contains not printable characters */
        public final Boolean m387604030403040304030403(File file) {
            int iM3873045F045F045F = m3873045F045F045F();
            int iM3874045F045F045F = (iM3873045F045F045F * (m3874045F045F045F() + iM3873045F045F045F)) % m3872045F045F045F045F();
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "file.name");
            boolean z = false;
            if (!StringsKt.contains$default(name, "qcamera", false, 2, (Object) null)) {
                String name2 = file.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "file.name");
                if (!StringsKt.contains$default(name2, "qmiproxy", false, 2, (Object) null)) {
                    String name3 = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name3, "file.name");
                    if (!StringsKt.contains$default(name3, "wifitest", false, 2, (Object) null)) {
                        String name4 = file.getName();
                        int iM3873045F045F045F2 = m3873045F045F045F();
                        int iM3874045F045F045F2 = (iM3873045F045F045F2 * (m3874045F045F045F() + iM3873045F045F045F2)) % m3872045F045F045F045F();
                        Intrinsics.checkNotNullExpressionValue(name4, "file.name");
                        if (!StringsKt.contains$default(name4, "app_process", false, 2, (Object) null)) {
                            z = true;
                        }
                    }
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰϕΰΰΰ$ππζζπππ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.utilities.RootDetection", f = "RootDetection.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {165, 166}, m = "getRootDetectionLog", n = {"this", "rootReasonCode", "rootApplicationList", "rootHiderApplicationList", "rootStatus", "rootReasonCode", "rootApplicationList", "rootHiderApplicationList", "rootStatus", "isRooted"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "Z$0"})
    public static final class C0467 extends ContinuationImpl {

        /* JADX INFO: renamed from: н043D043D043D043Dнн, reason: contains not printable characters */
        public int f1904043D043D043D043D;

        /* JADX INFO: renamed from: н043D043D043Dннн, reason: contains not printable characters */
        public Object f1905043D043D043D;

        /* JADX INFO: renamed from: н043D043Dн043Dнн, reason: contains not printable characters */
        public Object f1906043D043D043D;

        /* JADX INFO: renamed from: н043Dн043D043Dнн, reason: contains not printable characters */
        public /* synthetic */ Object f1907043D043D043D;

        /* JADX INFO: renamed from: н043Dнн043Dнн, reason: contains not printable characters */
        public Object f1908043D043D;

        /* JADX INFO: renamed from: нн043Dн043Dнн, reason: contains not printable characters */
        public Object f1910043D043D;

        /* JADX INFO: renamed from: ннн043D043Dнн, reason: contains not printable characters */
        public boolean f1911043D043D;

        /* JADX INFO: renamed from: нннн043Dнн, reason: contains not printable characters */
        public Object f1912043D;

        public C0467(Continuation<? super C0467> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: џ045F045Fџџџ045F, reason: contains not printable characters */
        public static int m3877045F045F045F() {
            return 2;
        }

        /* JADX INFO: renamed from: џ045Fџџџџ045F, reason: contains not printable characters */
        public static int m3878045F045F() {
            return 29;
        }

        /* JADX INFO: renamed from: џџ045Fџџџ045F, reason: contains not printable characters */
        public static int m3879045F045F() {
            return 1;
        }

        public final Object invokeSuspend(Object obj) {
            this.f1907043D043D043D = obj;
            this.f1904043D043D043D043D |= Integer.MIN_VALUE;
            int iM3878045F045F = m3878045F045F();
            int iM3879045F045F = (iM3878045F045F * (m3879045F045F() + iM3878045F045F)) % m3877045F045F045F();
            int iM3878045F045F2 = m3878045F045F();
            int iM3879045F045F2 = (iM3878045F045F2 * (m3879045F045F() + iM3878045F045F2)) % m3877045F045F045F();
            return C0459.this.m3831047204720472(false, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰϕΰΰΰ$ππζπζππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¨\u0006\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/inmobile/sse/utilities/RootDetection$runCommandWithTimeout$2$1"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.utilities.RootDetection$runCommand$$inlined$runCommandWithTimeout$default$1", f = "RootDetection.kt", i = {0}, l = {366}, m = "invokeSuspend", n = {"$this$coroutineScope"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nRootDetection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RootDetection.kt\ncom/inmobile/sse/utilities/RootDetection$runCommandWithTimeout$2$1\n+ 2 RootDetection.kt\ncom/inmobile/sse/utilities/RootDetection\n*L\n1#1,402:1\n385#2,2:403\n*E\n"})
    public final class C0468 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: н043D043D043Dн043Dн, reason: contains not printable characters */
        public final /* synthetic */ Ref.ObjectRef f1913043D043D043D043D;

        /* JADX INFO: renamed from: н043D043Dнн043Dн, reason: contains not printable characters */
        public int f1914043D043D043D;

        /* JADX INFO: renamed from: н043Dн043Dн043Dн, reason: contains not printable characters */
        public final /* synthetic */ String[] f1915043D043D043D;

        /* JADX INFO: renamed from: нн043D043Dн043Dн, reason: contains not printable characters */
        public final /* synthetic */ long f1916043D043D043D;

        /* JADX INFO: renamed from: ннн043Dн043Dн, reason: contains not printable characters */
        private /* synthetic */ Object f1917043D043D;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰϕΰΰΰ$ππζπζππ$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\u008a@¨\u0006\u0004"}, d2 = {"<anonymous>", "Ljava/lang/Process;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;", "com/inmobile/sse/utilities/RootDetection$runCommandWithTimeout$2$1$process$1"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.inmobile.sse.utilities.RootDetection$runCommandWithTimeout$2$1$process$1", f = "RootDetection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nRootDetection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RootDetection.kt\ncom/inmobile/sse/utilities/RootDetection$runCommandWithTimeout$2$1$process$1\n*L\n1#1,402:1\n*E\n"})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Process>, Object> {

            /* JADX INFO: renamed from: н043Dнн043D043Dн, reason: contains not printable characters */
            public final /* synthetic */ String[] f1918043D043D043D;

            /* JADX INFO: renamed from: нннн043D043Dн, reason: contains not printable characters */
            public int f1919043D043D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(String[] strArr, Continuation continuation) {
                super(2, continuation);
                this.f1918043D043D043D = strArr;
            }

            /* JADX INFO: renamed from: џ045F045F045Fџ045F045F, reason: contains not printable characters */
            public static int m3885045F045F045F045F045F() {
                return 2;
            }

            /* JADX INFO: renamed from: џ045Fџ045Fџ045F045F, reason: contains not printable characters */
            public static int m3886045F045F045F045F() {
                return 0;
            }

            /* JADX INFO: renamed from: џџ045F045Fџ045F045F, reason: contains not printable characters */
            public static int m3887045F045F045F045F() {
                return 1;
            }

            /* JADX INFO: renamed from: џџџ045Fџ045F045F, reason: contains not printable characters */
            public static int m3888045F045F045F() {
                return 89;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f1918043D043D043D, continuation);
                int iM3888045F045F045F = m3888045F045F045F();
                if ((iM3888045F045F045F * (m3887045F045F045F045F() + iM3888045F045F045F)) % m3885045F045F045F045F045F() != 0) {
                    int iM3888045F045F045F2 = m3888045F045F045F();
                    int iM3887045F045F045F045F = (iM3888045F045F045F2 * (m3887045F045F045F045F() + iM3888045F045F045F2)) % m3885045F045F045F045F045F();
                }
                return anonymousClass1;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                int iM3888045F045F045F = m3888045F045F045F();
                int iM3887045F045F045F045F = (iM3888045F045F045F * (m3887045F045F045F045F() + iM3888045F045F045F)) % m3885045F045F045F045F045F();
                int iM3888045F045F045F2 = ((m3888045F045F045F() + m3887045F045F045F045F()) * m3888045F045F045F()) % m3885045F045F045F045F045F();
                m3886045F045F045F045F();
                return m388904030403040304030403((CoroutineScope) obj, (Continuation) obj2);
            }

            public final Object invokeSuspend(Object obj) {
                int iM3888045F045F045F = ((m3888045F045F045F() + m3887045F045F045F045F()) * m3888045F045F045F()) % m3885045F045F045F045F045F();
                m3886045F045F045F045F();
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f1919043D043D == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Runtime.getRuntime().exec(this.f1918043D043D043D);
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iM3888045F045F045F2 = m3888045F045F045F();
                int iM3887045F045F045F045F = (iM3888045F045F045F2 * (m3887045F045F045F045F() + iM3888045F045F045F2)) % m3885045F045F045F045F045F();
                throw illegalStateException;
            }

            /* JADX INFO: renamed from: ЃЃ04030403040304030403, reason: contains not printable characters */
            public final Object m388904030403040304030403(CoroutineScope coroutineScope, Continuation<? super Process> continuation) {
                int iM3888045F045F045F = ((m3888045F045F045F() + m3887045F045F045F045F()) * m3888045F045F045F()) % m3885045F045F045F045F045F();
                m3886045F045F045F045F();
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰϕΰΰΰ$ππζπζππ$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¨\u0006\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/inmobile/sse/utilities/RootDetection$runCommandWithTimeout$2$1$timeoutJob$1"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.inmobile.sse.utilities.RootDetection$runCommandWithTimeout$2$1$timeoutJob$1", f = "RootDetection.kt", i = {}, l = {370}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nRootDetection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RootDetection.kt\ncom/inmobile/sse/utilities/RootDetection$runCommandWithTimeout$2$1$timeoutJob$1\n*L\n1#1,402:1\n*E\n"})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: н043D043Dн043D043Dн, reason: contains not printable characters */
            public final /* synthetic */ long f1920043D043D043D043D;

            /* JADX INFO: renamed from: нн043Dн043D043Dн, reason: contains not printable characters */
            public int f1921043D043D043D;

            /* JADX INFO: renamed from: ннн043D043D043Dн, reason: contains not printable characters */
            public final /* synthetic */ Process f1922043D043D043D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(long j, Process process, Continuation continuation) {
                super(2, continuation);
                this.f1920043D043D043D043D = j;
                this.f1922043D043D043D = process;
            }

            /* JADX INFO: renamed from: џ045F045Fџ045F045F045F, reason: contains not printable characters */
            public static int m3890045F045F045F045F045F() {
                return 2;
            }

            /* JADX INFO: renamed from: џ045Fџџ045F045F045F, reason: contains not printable characters */
            public static int m3891045F045F045F045F() {
                return 0;
            }

            /* JADX INFO: renamed from: џџ045Fџ045F045F045F, reason: contains not printable characters */
            public static int m3892045F045F045F045F() {
                return 1;
            }

            /* JADX INFO: renamed from: џџџџ045F045F045F, reason: contains not printable characters */
            public static int m3893045F045F045F() {
                return 92;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.f1920043D043D043D043D, this.f1922043D043D043D, continuation);
                int iM3893045F045F045F = ((m3893045F045F045F() + m3892045F045F045F045F()) * m3893045F045F045F()) % m3890045F045F045F045F045F();
                m3891045F045F045F045F();
                return anonymousClass2;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                CoroutineScope coroutineScope = (CoroutineScope) obj;
                Continuation<? super Unit> continuation = (Continuation) obj2;
                if (((m3893045F045F045F() + m3892045F045F045F045F()) * m3893045F045F045F()) % m3890045F045F045F045F045F() != m3891045F045F045F045F()) {
                    int iM3893045F045F045F = m3893045F045F045F();
                    int iM3892045F045F045F045F = (iM3893045F045F045F * (m3892045F045F045F045F() + iM3893045F045F045F)) % m3890045F045F045F045F045F();
                }
                return m38940472(coroutineScope, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int iM3893045F045F045F = ((m3893045F045F045F() + m3892045F045F045F045F()) * m3893045F045F045F()) % m3890045F045F045F045F045F();
                m3891045F045F045F045F();
                int i = this.f1921043D043D043D;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j = this.f1920043D043D043D043D;
                    this.f1921043D043D043D = 1;
                    Object objDelay = DelayKt.delay(j, this);
                    int iM3893045F045F045F2 = ((m3893045F045F045F() + m3892045F045F045F045F()) * m3893045F045F045F()) % m3890045F045F045F045F045F();
                    m3891045F045F045F045F();
                    if (objDelay == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.f1922043D043D043D.destroy();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: Ѳ0472ѲѲѲѲѲ, reason: contains not printable characters */
            public final Object m38940472(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0468(String[] strArr, long j, Continuation continuation, Ref.ObjectRef objectRef) {
            super(2, continuation);
            this.f1915043D043D043D = strArr;
            this.f1916043D043D043D = j;
            this.f1913043D043D043D043D = objectRef;
        }

        /* JADX INFO: renamed from: џ045F045Fџџ045F045F, reason: contains not printable characters */
        public static int m3880045F045F045F045F() {
            return 0;
        }

        /* JADX INFO: renamed from: џ045Fџџџ045F045F, reason: contains not printable characters */
        public static int m3881045F045F045F() {
            return 1;
        }

        /* JADX INFO: renamed from: џџ045Fџџ045F045F, reason: contains not printable characters */
        public static int m3882045F045F045F() {
            return 2;
        }

        /* JADX INFO: renamed from: џџџџџ045F045F, reason: contains not printable characters */
        public static int m3883045F045F() {
            return 58;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int iM3883045F045F = ((m3883045F045F() + m3881045F045F045F()) * m3883045F045F()) % m3882045F045F045F();
            m3880045F045F045F045F();
            C0468 c0468 = new C0468(this.f1915043D043D043D, this.f1916043D043D043D, continuation, this.f1913043D043D043D043D);
            int iM3883045F045F2 = ((m3883045F045F() + m3881045F045F045F()) * m3883045F045F()) % m3882045F045F045F();
            m3880045F045F045F045F();
            c0468.f1917043D043D = obj;
            return c0468;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM3883045F045F = m3883045F045F();
            int iM3881045F045F045F = (iM3883045F045F * (m3881045F045F045F() + iM3883045F045F)) % m3882045F045F045F();
            return m38840472((CoroutineScope) obj, (Continuation) obj2);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1914043D043D043D;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.f1917043D043D;
                CoroutineDispatcher io = Dispatchers.getIO();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f1915043D043D043D, null);
                this.f1917043D043D = coroutineScope2;
                this.f1914043D043D043D = 1;
                Object objWithContext = BuildersKt.withContext(io, anonymousClass1, this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                coroutineScope = coroutineScope2;
                obj = objWithContext;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                CoroutineScope coroutineScope3 = (CoroutineScope) this.f1917043D043D;
                ResultKt.throwOnFailure(obj);
                coroutineScope = coroutineScope3;
            }
            Process process = (Process) obj;
            Job jobLaunch$default = BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(this.f1916043D043D043D, process, null), 3, (Object) null);
            InputStream inputStream = process.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "process.inputStream");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), 8192);
            int iM3883045F045F = m3883045F045F();
            int iM3881045F045F045F = (iM3883045F045F * (m3881045F045F045F() + iM3883045F045F)) % m3882045F045F045F();
            try {
                this.f1913043D043D043D043D.element = StringsKt.trim(TextStreamsKt.readText(bufferedReader)).toString();
                Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
                process.destroy();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: ѲѲ0472ѲѲѲѲ, reason: contains not printable characters */
        public final Object m38840472(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            C0468 c0468Create = create(coroutineScope, continuation);
            if (((m3883045F045F() + m3881045F045F045F()) * m3883045F045F()) % m3882045F045F045F() != m3880045F045F045F045F()) {
                int iM3883045F045F = ((m3883045F045F() + m3881045F045F045F()) * m3883045F045F()) % m3882045F045F045F();
                m3880045F045F045F045F();
            }
            return c0468Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰϕΰΰΰ$ππζππππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "file", "Ljava/io/File;", "kotlin.jvm.PlatformType", "invoke", "(Ljava/io/File;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0469 extends Lambda implements Function1<File, Boolean> {

        /* JADX INFO: renamed from: ѸѸѸ0478047804780478, reason: contains not printable characters */
        public final /* synthetic */ long f19230478047804780478;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0469(long j) {
            super(1);
            this.f19230478047804780478 = j;
        }

        /* JADX INFO: renamed from: џ045F045Fџџ045Fџ, reason: contains not printable characters */
        public static int m3895045F045F045F() {
            return 1;
        }

        /* JADX INFO: renamed from: џ045Fџџџ045Fџ, reason: contains not printable characters */
        public static int m3896045F045F() {
            return 86;
        }

        /* JADX INFO: renamed from: џџ045Fџџ045Fџ, reason: contains not printable characters */
        public static int m3897045F045F() {
            return 0;
        }

        /* JADX INFO: renamed from: џџџ045Fџ045Fџ, reason: contains not printable characters */
        public static int m3898045F045F() {
            return 2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM3896045F045F = ((m3896045F045F() + m3895045F045F045F()) * m3896045F045F()) % m3898045F045F();
            m3897045F045F();
            int iM3896045F045F2 = ((m3896045F045F() + m3895045F045F045F()) * m3896045F045F()) % m3898045F045F();
            m3897045F045F();
            return m3899040304030403((File) obj);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0048  */
        /* JADX INFO: renamed from: ЃЃЃЃ040304030403, reason: contains not printable characters */
        public final Boolean m3899040304030403(File file) {
            boolean z;
            if (this.f19230478047804780478 - file.lastModified() != 0) {
                long length = file.length();
                if (((m3896045F045F() + m3895045F045F045F()) * m3896045F045F()) % m3898045F045F() != m3897045F045F()) {
                    int iM3896045F045F = ((m3896045F045F() + m3895045F045F045F()) * m3896045F045F()) % m3898045F045F();
                    m3897045F045F();
                }
                if (length > 10000) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰϕΰΰΰ$πππζπππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Ljava/io/File;", "invoke", "(Ljava/io/File;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0470 extends Lambda implements Function1<File, Boolean> {

        /* JADX INFO: renamed from: ѸѸ04780478047804780478, reason: contains not printable characters */
        public static final C0470 f192404780478047804780478 = new C0470();

        static {
            int iM3901045F045F045F = m3901045F045F045F();
            int iM3902045F045F045F = m3902045F045F045F();
            int iM3901045F045F045F2 = m3901045F045F045F();
            int iM3902045F045F045F2 = (iM3901045F045F045F2 * (m3902045F045F045F() + iM3901045F045F045F2)) % m3900045F045F045F045F();
            int iM3900045F045F045F045F = (iM3901045F045F045F * (iM3902045F045F045F + iM3901045F045F045F)) % m3900045F045F045F045F();
        }

        public C0470() {
            super(1);
        }

        /* JADX INFO: renamed from: џ045F045Fџ045F045Fџ, reason: contains not printable characters */
        public static int m3900045F045F045F045F() {
            return 2;
        }

        /* JADX INFO: renamed from: џ045Fџџ045F045Fџ, reason: contains not printable characters */
        public static int m3901045F045F045F() {
            return 96;
        }

        /* JADX INFO: renamed from: џџ045Fџ045F045Fџ, reason: contains not printable characters */
        public static int m3902045F045F045F() {
            return 1;
        }

        /* JADX INFO: renamed from: џџџ045F045F045Fџ, reason: contains not printable characters */
        public static int m3903045F045F045F() {
            return 0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
            Boolean boolM39040403040304030403 = m39040403040304030403((File) obj);
            int iM3901045F045F045F = m3901045F045F045F();
            int iM3902045F045F045F = m3902045F045F045F();
            int iM3901045F045F045F2 = ((m3901045F045F045F() + m3902045F045F045F()) * m3901045F045F045F()) % m3900045F045F045F045F();
            m3903045F045F045F();
            int iM3901045F045F045F3 = ((iM3901045F045F045F + iM3902045F045F045F) * m3901045F045F045F()) % m3900045F045F045F045F();
            m3903045F045F045F();
            return boolM39040403040304030403;
        }

        /* JADX INFO: renamed from: ЃЃ0403Ѓ040304030403, reason: contains not printable characters */
        public final Boolean m39040403040304030403(File file) throws Throwable {
            Intrinsics.checkNotNullParameter(file, "it");
            int iM3901045F045F045F = m3901045F045F045F();
            int iM3902045F045F045F = (iM3901045F045F045F * (m3902045F045F045F() + iM3901045F045F045F)) % m3900045F045F045F045F();
            try {
                Boolean bool = (Boolean) Class.forName(C0237.m277804720472047204720472(",\u007f!),\u000bz'`9<U", (char) (C0325.m3165041504150415() ^ (-1960808864)), (char) (C0327.m317104150415() ^ (-125442655)))).getMethod(C0237.m27820472047204720472("{\u0007X~\t|{\u000e\n\u000e\u0016", (char) (C0325.m3165041504150415() ^ (-1960808769)), (char) (C0326.m3169041504150415() ^ 1675860130), (char) (C0325.m3165041504150415() ^ (-1960808927))), null).invoke(file, null);
                bool.booleanValue();
                int iM3901045F045F045F2 = m3901045F045F045F();
                int iM3902045F045F045F2 = (iM3901045F045F045F2 * (m3902045F045F045F() + iM3901045F045F045F2)) % m3900045F045F045F045F();
                return bool;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰϕΰΰΰ$ππππζππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lkotlin/sequences/Sequence;", "", "it", "Lorg/json/JSONObject;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0471 extends Lambda implements Function1<JSONObject, Sequence<? extends String>> {

        /* JADX INFO: renamed from: н043Dннн043Dн, reason: contains not printable characters */
        public static final C0471 f1925043D043D;

        static {
            int iM3908045F045F = ((m3908045F045F() + m3907045F045F045F()) * m3908045F045F()) % m3905045F045F045F045F();
            m3906045F045F045F();
            f1925043D043D = new C0471();
            int iM3908045F045F2 = ((m3908045F045F() + m3907045F045F045F()) * m3908045F045F()) % m3905045F045F045F045F();
            m3906045F045F045F();
        }

        public C0471() {
            super(1);
        }

        /* JADX INFO: renamed from: џ045F045Fџ045Fџ045F, reason: contains not printable characters */
        public static int m3905045F045F045F045F() {
            return 2;
        }

        /* JADX INFO: renamed from: џ045Fџџ045Fџ045F, reason: contains not printable characters */
        public static int m3906045F045F045F() {
            return 0;
        }

        /* JADX INFO: renamed from: џџ045Fџ045Fџ045F, reason: contains not printable characters */
        public static int m3907045F045F045F() {
            return 1;
        }

        /* JADX INFO: renamed from: џџџџ045Fџ045F, reason: contains not printable characters */
        public static int m3908045F045F() {
            return 67;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM3908045F045F = m3908045F045F() + m3907045F045F045F();
            int iM3908045F045F2 = m3908045F045F();
            int iM3908045F045F3 = ((m3908045F045F() + m3907045F045F045F()) * m3908045F045F()) % m3905045F045F045F045F();
            m3906045F045F045F();
            int iM3905045F045F045F045F = (iM3908045F045F * iM3908045F045F2) % m3905045F045F045F045F();
            m3906045F045F045F();
            return m39090403040304030403((JSONObject) obj);
        }

        /* JADX INFO: renamed from: ЃЃЃ0403040304030403, reason: contains not printable characters */
        public final Sequence<String> m39090403040304030403(JSONObject jSONObject) {
            if (((m3908045F045F() + m3907045F045F045F()) * m3908045F045F()) % m3905045F045F045F045F() != m3906045F045F045F()) {
                int iM3908045F045F = m3908045F045F();
                int iM3907045F045F045F = (iM3908045F045F * (m3907045F045F045F() + iM3908045F045F)) % m3905045F045F045F045F();
            }
            Intrinsics.checkNotNullParameter(jSONObject, "it");
            return C0459.m3825047204720472(C0459.f1880047804780478, jSONObject.names());
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰϕΰΰΰ$ϕΰΰϕΰΰΰ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Lorg/json/JSONObject;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.utilities.RootDetection$asObjectSequence$1", f = "RootDetection.kt", i = {0, 0}, l = {DelegateType.PAST_VOYAGE_STATEROOM_DETAIL}, m = "invokeSuspend", n = {"$this$sequence", "i"}, s = {"L$0", "I$0"})
    public static final class C0472 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super JSONObject>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Ѹ04780478Ѹ0478Ѹ0478, reason: contains not printable characters */
        public int f19260478047804780478;

        /* JADX INFO: renamed from: Ѹ0478Ѹ04780478Ѹ0478, reason: contains not printable characters */
        public final /* synthetic */ JSONArray f19270478047804780478;

        /* JADX INFO: renamed from: Ѹ0478ѸѸ0478Ѹ0478, reason: contains not printable characters */
        public int f1928047804780478;

        /* JADX INFO: renamed from: ѸѸ0478Ѹ0478Ѹ0478, reason: contains not printable characters */
        public int f1929047804780478;

        /* JADX INFO: renamed from: ѸѸѸ04780478Ѹ0478, reason: contains not printable characters */
        private /* synthetic */ Object f1930047804780478;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0472(JSONArray jSONArray, Continuation<? super C0472> continuation) {
            super(2, continuation);
            this.f19270478047804780478 = jSONArray;
        }

        /* JADX INFO: renamed from: ф04440444ф044404440444, reason: contains not printable characters */
        public static int m391004440444044404440444() {
            return 6;
        }

        /* JADX INFO: renamed from: ф0444ф0444044404440444, reason: contains not printable characters */
        public static int m391104440444044404440444() {
            return 2;
        }

        /* JADX INFO: renamed from: фф04440444044404440444, reason: contains not printable characters */
        public static int m391204440444044404440444() {
            return 0;
        }

        /* JADX INFO: renamed from: ффф0444044404440444, reason: contains not printable characters */
        public static int m39130444044404440444() {
            return 1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0472 c0472 = new C0472(this.f19270478047804780478, continuation);
            int iM391004440444044404440444 = m391004440444044404440444();
            int iM39130444044404440444 = m39130444044404440444() + iM391004440444044404440444;
            int iM391004440444044404440445 = m391004440444044404440444();
            int iM39130444044404440445 = (iM391004440444044404440445 * (m39130444044404440444() + iM391004440444044404440445)) % m391104440444044404440444();
            int iM391104440444044404440444 = (iM391004440444044404440444 * iM39130444044404440444) % m391104440444044404440444();
            c0472.f1930047804780478 = obj;
            return c0472;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM391004440444044404440444 = ((m391004440444044404440444() + m39130444044404440444()) * m391004440444044404440444()) % m391104440444044404440444();
            m391204440444044404440444();
            int iM391004440444044404440445 = ((m391004440444044404440444() + m39130444044404440444()) * m391004440444044404440444()) % m391104440444044404440444();
            m391204440444044404440444();
            return m3914040304030403((SequenceScope) obj, (Continuation) obj2);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0046  */
        /* JADX WARN: Code duplicated, block: B:12:0x005f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x005d -> B:14:0x006f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.f19260478047804780478
                r2 = 1
                if (r1 == 0) goto L1f
                if (r1 != r2) goto L17
                int r1 = r6.f1929047804780478
                int r3 = r6.f1928047804780478
                java.lang.Object r4 = r6.f1930047804780478
                kotlin.sequences.SequenceScope r4 = (kotlin.sequences.SequenceScope) r4
                kotlin.ResultKt.throwOnFailure(r7)
                goto L6f
            L17:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1f:
                kotlin.ResultKt.throwOnFailure(r7)
                int r7 = m391004440444044404440444()
                int r1 = m39130444044404440444()
                int r7 = r7 + r1
                int r1 = m391004440444044404440444()
                int r7 = r7 * r1
                int r1 = m391104440444044404440444()
                int r7 = r7 % r1
                m391204440444044404440444()
                java.lang.Object r7 = r6.f1930047804780478
                kotlin.sequences.SequenceScope r7 = (kotlin.sequences.SequenceScope) r7
                org.json.JSONArray r1 = r6.f19270478047804780478
                int r1 = r1.length()
                r3 = 0
                r4 = r7
            L44:
                if (r3 >= r1) goto L71
                org.json.JSONArray r7 = r6.f19270478047804780478
                org.json.JSONObject r7 = r7.getJSONObject(r3)
                java.lang.String r5 = "jsonArray.getJSONObject(i)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r5)
                r6.f1930047804780478 = r4
                r6.f1928047804780478 = r3
                r6.f1929047804780478 = r1
                r6.f19260478047804780478 = r2
                java.lang.Object r7 = r4.yield(r7, r6)
                if (r7 != r0) goto L6f
                int r6 = m391004440444044404440444()
                int r7 = m39130444044404440444()
                int r7 = r7 + r6
                int r6 = r6 * r7
                int r7 = m391104440444044404440444()
                int r6 = r6 % r7
                return r0
            L6f:
                int r3 = r3 + r2
                goto L44
            L71:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.C0459.C0472.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: ЃЃЃ0403Ѓ04030403, reason: contains not printable characters */
        public final Object m3914040304030403(SequenceScope<? super JSONObject> sequenceScope, Continuation<? super Unit> continuation) {
            int iM391004440444044404440444 = m391004440444044404440444();
            int iM39130444044404440444 = (iM391004440444044404440444 * (m39130444044404440444() + iM391004440444044404440444)) % m391104440444044404440444();
            return create(sequenceScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰϕΰΰΰ$ϕΰϕΰΰΰΰ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.utilities.RootDetection", f = "RootDetection.kt", i = {0, 0}, l = {416}, m = "detectRoot", n = {"result$iv", "lsModifiedTime"}, s = {"L$2", "J$0"})
    public static final class C0473 extends ContinuationImpl {

        /* JADX INFO: renamed from: Ѹ047804780478Ѹ04780478, reason: contains not printable characters */
        public /* synthetic */ Object f193104780478047804780478;

        /* JADX INFO: renamed from: Ѹ04780478ѸѸ04780478, reason: contains not printable characters */
        public long f19320478047804780478;

        /* JADX INFO: renamed from: Ѹ0478Ѹ0478Ѹ04780478, reason: contains not printable characters */
        public Object f19330478047804780478;

        /* JADX INFO: renamed from: Ѹ0478ѸѸ047804780478, reason: contains not printable characters */
        public int f19340478047804780478;

        /* JADX INFO: renamed from: ѸѸ04780478Ѹ04780478, reason: contains not printable characters */
        public Object f19350478047804780478;

        /* JADX INFO: renamed from: ѸѸѸ0478Ѹ04780478, reason: contains not printable characters */
        public Object f1936047804780478;

        public C0473(Continuation<? super C0473> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: џ045F045F045Fџџџ, reason: contains not printable characters */
        public static int m3915045F045F045F() {
            return 1;
        }

        /* JADX INFO: renamed from: џ045Fџ045Fџџџ, reason: contains not printable characters */
        public static int m3916045F045F() {
            return 83;
        }

        /* JADX INFO: renamed from: џџ045F045Fџџџ, reason: contains not printable characters */
        public static int m3917045F045F() {
            return 0;
        }

        /* JADX INFO: renamed from: џџџџ045Fџџ, reason: contains not printable characters */
        public static int m3918045F() {
            return 2;
        }

        public final Object invokeSuspend(Object obj) {
            this.f193104780478047804780478 = obj;
            int i = this.f19340478047804780478 | Integer.MIN_VALUE;
            int iM3916045F045F = ((m3916045F045F() + m3915045F045F045F()) * m3916045F045F()) % m3918045F();
            m3917045F045F();
            this.f19340478047804780478 = i;
            int iM3916045F045F2 = m3916045F045F();
            int iM3915045F045F045F = (iM3916045F045F2 * (m3915045F045F045F() + iM3916045F045F2)) % m3918045F();
            return C0459.m3827047204720472(C0459.this, false, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰϕΰΰΰ$ϕϕΰΰΰΰΰ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "file", "Ljava/io/File;", "kotlin.jvm.PlatformType", "invoke", "(Ljava/io/File;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0474 extends Lambda implements Function1<File, Boolean> {

        /* JADX INFO: renamed from: ѸѸ0478Ѹ047804780478, reason: contains not printable characters */
        public static final C0474 f19380478047804780478;

        static {
            C0474 c0474 = new C0474();
            if (((m3920045F045F() + m3919045F045F045F()) * m3920045F045F()) % m3922045F045F() != m3921045F045F()) {
                int iM3920045F045F = ((m3920045F045F() + m3919045F045F045F()) * m3920045F045F()) % m3922045F045F();
                m3921045F045F();
            }
            f19380478047804780478 = c0474;
        }

        public C0474() {
            super(1);
        }

        /* JADX INFO: renamed from: џ045F045Fџ045Fџџ, reason: contains not printable characters */
        public static int m3919045F045F045F() {
            return 1;
        }

        /* JADX INFO: renamed from: џ045Fџџ045Fџџ, reason: contains not printable characters */
        public static int m3920045F045F() {
            return 18;
        }

        /* JADX INFO: renamed from: џџ045Fџ045Fџџ, reason: contains not printable characters */
        public static int m3921045F045F() {
            return 0;
        }

        /* JADX INFO: renamed from: џџџ045F045Fџџ, reason: contains not printable characters */
        public static int m3922045F045F() {
            return 2;
        }

        /* JADX INFO: renamed from: ЃЃ04030403Ѓ04030403, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final Boolean invoke(File file) {
            int iM3920045F045F = m3920045F045F();
            int iM3919045F045F045F = (iM3920045F045F * (m3919045F045F045F() + iM3920045F045F)) % m3922045F045F();
            Boolean boolValueOf = Boolean.valueOf(file.isFile());
            int iM3920045F045F2 = ((m3920045F045F() + m3919045F045F045F()) * m3920045F045F()) % m3922045F045F();
            m3921045F045F();
            return boolValueOf;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰϕΰΰΰ$ϕϕϕΰΰΰΰ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.utilities.RootDetection$asStringSequence$1", f = "RootDetection.kt", i = {0, 0}, l = {58}, m = "invokeSuspend", n = {"$this$sequence", "i"}, s = {"L$0", "I$0"})
    public static final class C0475 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super String>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Ѹ0478047804780478Ѹ0478, reason: contains not printable characters */
        public int f193904780478047804780478;

        /* JADX INFO: renamed from: Ѹ0478ѸѸѸ04780478, reason: contains not printable characters */
        private /* synthetic */ Object f1940047804780478;

        /* JADX INFO: renamed from: ѸѸ047804780478Ѹ0478, reason: contains not printable characters */
        public int f19410478047804780478;

        /* JADX INFO: renamed from: ѸѸ0478ѸѸ04780478, reason: contains not printable characters */
        public final /* synthetic */ JSONArray f1942047804780478;

        /* JADX INFO: renamed from: ѸѸѸѸѸ04780478, reason: contains not printable characters */
        public int f194304780478;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0475(JSONArray jSONArray, Continuation<? super C0475> continuation) {
            super(2, continuation);
            this.f1942047804780478 = jSONArray;
        }

        /* JADX INFO: renamed from: џ045F045Fџџџџ, reason: contains not printable characters */
        public static int m3924045F045F() {
            return 1;
        }

        /* JADX INFO: renamed from: џ045Fџџџџџ, reason: contains not printable characters */
        public static int m3925045F() {
            return 66;
        }

        /* JADX INFO: renamed from: џџ045Fџџџџ, reason: contains not printable characters */
        public static int m3926045F() {
            return 0;
        }

        /* JADX INFO: renamed from: џџџ045Fџџџ, reason: contains not printable characters */
        public static int m3927045F() {
            return 2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0475 c0475 = new C0475(this.f1942047804780478, continuation);
            if (((m3925045F() + m3924045F045F()) * m3925045F()) % m3927045F() != m3926045F()) {
                int iM3925045F = m3925045F();
                int iM3924045F045F = (iM3925045F * (m3924045F045F() + iM3925045F)) % m3927045F();
            }
            c0475.f1940047804780478 = obj;
            return c0475;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM3925045F = ((m3925045F() + m3924045F045F()) * m3925045F()) % m3927045F();
            m3926045F();
            Object objM39280403040304030403 = m39280403040304030403((SequenceScope) obj, (Continuation) obj2);
            int iM3925045F2 = m3925045F();
            int iM3924045F045F = (iM3925045F2 * (m3924045F045F() + iM3925045F2)) % m3927045F();
            return objM39280403040304030403;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x005c  */
        /* JADX WARN: Code duplicated, block: B:12:0x0075 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0073 -> B:13:0x0076). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.f194304780478
                r2 = 1
                if (r1 == 0) goto L1f
                if (r1 != r2) goto L17
                int r1 = r6.f193904780478047804780478
                int r3 = r6.f19410478047804780478
                java.lang.Object r4 = r6.f1940047804780478
                kotlin.sequences.SequenceScope r4 = (kotlin.sequences.SequenceScope) r4
                kotlin.ResultKt.throwOnFailure(r7)
                goto L76
            L17:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1f:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.f1940047804780478
                kotlin.sequences.SequenceScope r7 = (kotlin.sequences.SequenceScope) r7
                int r1 = m3925045F()
                int r3 = m3924045F045F()
                int r1 = r1 + r3
                int r3 = m3925045F()
                int r1 = r1 * r3
                int r3 = m3927045F()
                int r1 = r1 % r3
                m3926045F()
                int r1 = m3925045F()
                int r3 = m3924045F045F()
                int r1 = r1 + r3
                int r3 = m3925045F()
                int r1 = r1 * r3
                int r3 = m3927045F()
                int r1 = r1 % r3
                m3926045F()
                org.json.JSONArray r1 = r6.f1942047804780478
                int r1 = r1.length()
                r3 = 0
                r4 = r7
            L5a:
                if (r3 >= r1) goto L78
                org.json.JSONArray r7 = r6.f1942047804780478
                java.lang.String r7 = r7.getString(r3)
                java.lang.String r5 = "jsonArray.getString(i)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r5)
                r6.f1940047804780478 = r4
                r6.f19410478047804780478 = r3
                r6.f193904780478047804780478 = r1
                r6.f194304780478 = r2
                java.lang.Object r7 = r4.yield(r7, r6)
                if (r7 != r0) goto L76
                return r0
            L76:
                int r3 = r3 + r2
                goto L5a
            L78:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.C0459.C0475.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: Ѓ0403Ѓ0403Ѓ04030403, reason: contains not printable characters */
        public final Object m39280403040304030403(SequenceScope<? super String> sequenceScope, Continuation<? super Unit> continuation) {
            if (((m3925045F() + m3924045F045F()) * m3925045F()) % m3927045F() != m3926045F()) {
                int iM3925045F = ((m3925045F() + m3924045F045F()) * m3925045F()) % m3927045F();
                m3926045F();
            }
            return create(sequenceScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        C0461 c0461 = new C0461(null);
        int i = f187604440444044404440444;
        if ((i * (f18770444044404440444 + i)) % f18780444044404440444 != 0) {
            f187604440444044404440444 = 64;
            f1879044404440444 = m38180444044404440444();
        }
        f188104780478 = (String) BuildersKt.runBlocking$default((CoroutineContext) null, c0461, 1, (Object) null);
    }

    private C0459() {
    }

    /* JADX INFO: renamed from: ф04440444фф04440444, reason: contains not printable characters */
    public static int m38180444044404440444() {
        return 81;
    }

    /* JADX INFO: renamed from: ф0444фф044404440444, reason: contains not printable characters */
    public static int m38190444044404440444() {
        return 0;
    }

    /* JADX INFO: renamed from: фф0444ф044404440444, reason: contains not printable characters */
    public static int m38200444044404440444() {
        return 1;
    }

    /* JADX INFO: renamed from: фффф044404440444, reason: contains not printable characters */
    public static int m3821044404440444() {
        return 2;
    }

    /* JADX INFO: renamed from: Ѳ0472047204720472ѲѲ, reason: contains not printable characters */
    public static final /* synthetic */ Object m38220472047204720472(C0459 c0459, boolean z, Continuation continuation) {
        int iM38180444044404440444 = m38180444044404440444();
        if ((iM38180444044404440444 * (f18770444044404440444 + iM38180444044404440444)) % f18780444044404440444 != 0) {
            f187604440444044404440444 = m38180444044404440444();
            f1879044404440444 = 80;
        }
        Object objM3824047204720472 = c0459.m3824047204720472(z, continuation);
        int i = f187604440444044404440444;
        if (((f18770444044404440444 + i) * i) % f18780444044404440444 != f1879044404440444) {
            f187604440444044404440444 = 33;
            f1879044404440444 = 78;
        }
        return objM3824047204720472;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: renamed from: Ѳ047204720472Ѳ0472Ѳ, reason: contains not printable characters */
    private final String m38230472047204720472() throws InMobileFailedException {
        C0351.C0353 c0353 = C0351.f1424044A044A044A044A;
        int i = f187604440444044404440444;
        if (((f18770444044404440444 + i) * i) % f18780444044404440444 != f1879044404440444) {
            f187604440444044404440444 = m38180444044404440444();
            f1879044404440444 = m38180444044404440444();
        }
        C0303 c0303M329704290429 = c0353.m3309040704070407().m329704290429();
        int i2 = f187604440444044404440444;
        if ((i2 * (m38200444044404440444() + i2)) % f18780444044404440444 != 0) {
            f187604440444044404440444 = 88;
            f1879044404440444 = 5;
        }
        String strM3077046704670467 = c0303M329704290429.m3077046704670467("rootSigList");
        if (strM3077046704670467 != null) {
            if (!(strM3077046704670467.length() == 0)) {
                return strM3077046704670467;
            }
        }
        throw new InMobileFailedException("MISSING_ROOT_SIGNATURES", "Root signature file is null or empty");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0033  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:57:0x0129  */
    /* JADX WARN: Code duplicated, block: B:70:0x015c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:77:0x0168 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x002a  */
    /* JADX INFO: renamed from: Ѳ04720472ѲѲ0472Ѳ, reason: contains not printable characters */
    private final Object m3824047204720472(boolean z, Continuation<? super String> continuation) {
        C0464 c0464;
        int i;
        int i2;
        boolean z2;
        Ref.ObjectRef objectRef;
        String str;
        boolean zExists;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        boolean z3;
        String str2;
        Ref.ObjectRef objectRef4;
        C0468 c0468;
        if (continuation instanceof C0464) {
            c0464 = (C0464) continuation;
            int i3 = c0464.f1899043D043D;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0464.f1899043D043D = i3 - Integer.MIN_VALUE;
            } else {
                c0464 = new C0464(continuation);
                i = f187604440444044404440444;
                i2 = f18770444044404440444;
                if (((i + i2) * i) % f18780444044404440444 != f1879044404440444) {
                    if ((i * (i2 + i)) % m3821044404440444() != 0) {
                        f187604440444044404440444 = m38180444044404440444();
                        f1879044404440444 = 43;
                    }
                    f187604440444044404440444 = 73;
                    f1879044404440444 = m38180444044404440444();
                }
            }
        } else {
            c0464 = new C0464(continuation);
            i = f187604440444044404440444;
            i2 = f18770444044404440444;
            if (((i + i2) * i) % f18780444044404440444 != f1879044404440444) {
                if ((i * (i2 + i)) % m3821044404440444() != 0) {
                    f187604440444044404440444 = m38180444044404440444();
                    f1879044404440444 = 43;
                }
                f187604440444044404440444 = 73;
                f1879044404440444 = m38180444044404440444();
            }
        }
        Object obj = c0464.f1901043D;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c0464.f1899043D043D;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            String[] strArr = {"getprop", "supolicy.loaded"};
            Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
            objectRef5.element = "";
            try {
                Result.Companion companion = Result.Companion;
                C0468 c0469 = new C0468(strArr, 50L, null, objectRef5);
                c0464.f1898043D = this;
                c0464.f1900043D = objectRef5;
                z2 = z;
                try {
                    c0464.f1896043D043D = z2;
                    c0464.f1899043D043D = 1;
                    if (CoroutineScopeKt.coroutineScope(c0469, c0464) != coroutine_suspended) {
                        objectRef = objectRef5;
                        Result.constructor-impl(Unit.INSTANCE);
                        str = (String) objectRef.element;
                        zExists = new File("sbin/supersu/suhide/suhide").exists();
                        if (!zExists) {
                            String[] strArr2 = {"pm", "list", "packages", "-e", "suhide"};
                            objectRef2 = new Ref.ObjectRef();
                            objectRef2.element = "";
                            c0468 = new C0468(strArr2, 50L, null, objectRef2);
                            objectRef3 = objectRef2;
                            c0464.f1898043D = str;
                            c0464.f1900043D = objectRef3;
                            c0464.f1896043D043D = z2;
                            c0464.f1899043D043D = 2;
                            if (CoroutineScopeKt.coroutineScope(c0468, c0464) != coroutine_suspended) {
                                z3 = z2;
                                str2 = str;
                                objectRef4 = objectRef3;
                                Result.constructor-impl(Unit.INSTANCE);
                                z2 = z3;
                                zExists = Intrinsics.areEqual(objectRef4.element, "eu.chainfire.suhide");
                                str = str2;
                            }
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    objectRef = objectRef5;
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                    str = (String) objectRef.element;
                    zExists = new File("sbin/supersu/suhide/suhide").exists();
                    if (!zExists) {
                        String[] strArr3 = {"pm", "list", "packages", "-e", "suhide"};
                        objectRef2 = new Ref.ObjectRef();
                        objectRef2.element = "";
                        c0468 = new C0468(strArr3, 50L, null, objectRef2);
                        objectRef3 = objectRef2;
                        c0464.f1898043D = str;
                        c0464.f1900043D = objectRef3;
                        c0464.f1896043D043D = z2;
                        c0464.f1899043D043D = 2;
                        if (CoroutineScopeKt.coroutineScope(c0468, c0464) != coroutine_suspended) {
                            z3 = z2;
                            str2 = str;
                            objectRef4 = objectRef3;
                            Result.constructor-impl(Unit.INSTANCE);
                            z2 = z3;
                            zExists = Intrinsics.areEqual(objectRef4.element, "eu.chainfire.suhide");
                            str = str2;
                        }
                        return coroutine_suspended;
                    }
                    if (Intrinsics.areEqual(str, "1")) {
                    }
                    if (zExists) {
                        return "DEVICE_ROOTED_WITH_CLOAK";
                    }
                    return "DEVICE_ROOTED";
                }
            } catch (Throwable th2) {
                th = th2;
                z2 = z;
            }
            return coroutine_suspended;
        }
        if (i4 == 1) {
            boolean z4 = c0464.f1896043D043D;
            objectRef = (Ref.ObjectRef) c0464.f1900043D;
            try {
                ResultKt.throwOnFailure(obj);
                z2 = z4;
                try {
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    th = th3;
                    Result.Companion companion3 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            } catch (Throwable th4) {
                th = th4;
                z2 = z4;
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
                str = (String) objectRef.element;
                zExists = new File("sbin/supersu/suhide/suhide").exists();
                if (!zExists) {
                    String[] strArr4 = {"pm", "list", "packages", "-e", "suhide"};
                    objectRef2 = new Ref.ObjectRef();
                    objectRef2.element = "";
                    try {
                        try {
                            c0468 = new C0468(strArr4, 50L, null, objectRef2);
                            objectRef3 = objectRef2;
                            try {
                                c0464.f1898043D = str;
                                c0464.f1900043D = objectRef3;
                                c0464.f1896043D043D = z2;
                                c0464.f1899043D043D = 2;
                                if (CoroutineScopeKt.coroutineScope(c0468, c0464) != coroutine_suspended) {
                                    z3 = z2;
                                    str2 = str;
                                    objectRef4 = objectRef3;
                                    Result.constructor-impl(Unit.INSTANCE);
                                    z2 = z3;
                                    zExists = Intrinsics.areEqual(objectRef4.element, "eu.chainfire.suhide");
                                    str = str2;
                                }
                                return coroutine_suspended;
                            } catch (Throwable th5) {
                                th = th5;
                                z3 = z2;
                                str2 = str;
                                objectRef4 = objectRef3;
                                Result.Companion companion5 = Result.Companion;
                                Result.constructor-impl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            objectRef3 = objectRef2;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        objectRef3 = objectRef2;
                    }
                }
                if (Intrinsics.areEqual(str, "1")) {
                }
                if (zExists) {
                    return "DEVICE_ROOTED_WITH_CLOAK";
                }
                return "DEVICE_ROOTED";
            }
            str = (String) objectRef.element;
            zExists = new File("sbin/supersu/suhide/suhide").exists();
            if (!zExists) {
                String[] strArr5 = {"pm", "list", "packages", "-e", "suhide"};
                objectRef2 = new Ref.ObjectRef();
                objectRef2.element = "";
                c0468 = new C0468(strArr5, 50L, null, objectRef2);
                objectRef3 = objectRef2;
                c0464.f1898043D = str;
                c0464.f1900043D = objectRef3;
                c0464.f1896043D043D = z2;
                c0464.f1899043D043D = 2;
                if (CoroutineScopeKt.coroutineScope(c0468, c0464) != coroutine_suspended) {
                    z3 = z2;
                    str2 = str;
                    objectRef4 = objectRef3;
                    Result.constructor-impl(Unit.INSTANCE);
                    z2 = z3;
                    zExists = Intrinsics.areEqual(objectRef4.element, "eu.chainfire.suhide");
                    str = str2;
                }
                return coroutine_suspended;
            }
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z3 = c0464.f1896043D043D;
            objectRef4 = (Ref.ObjectRef) c0464.f1900043D;
            str2 = (String) c0464.f1898043D;
            int iM38180444044404440444 = m38180444044404440444();
            if ((iM38180444044404440444 * (f18770444044404440444 + iM38180444044404440444)) % f18780444044404440444 != 0) {
                f187604440444044404440444 = 26;
                f1879044404440444 = m38180444044404440444();
            }
            try {
                ResultKt.throwOnFailure(obj);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th8) {
                th = th8;
                Result.Companion companion6 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            z2 = z3;
            zExists = Intrinsics.areEqual(objectRef4.element, "eu.chainfire.suhide");
            str = str2;
        }
        if (Intrinsics.areEqual(str, "1") && !z2) {
            return zExists ? "DEVICE_ROOTED_WITH_CLOAK" : "DEVICE_NOT_ROOTED";
        }
        if (zExists) {
            return "DEVICE_ROOTED_WITH_CLOAK";
        }
        return "DEVICE_ROOTED";
    }

    /* JADX INFO: renamed from: Ѳ0472Ѳ04720472ѲѲ, reason: contains not printable characters */
    public static final /* synthetic */ Sequence m3825047204720472(C0459 c0459, JSONArray jSONArray) {
        int i = f187604440444044404440444;
        int i2 = f18770444044404440444;
        int i3 = f18780444044404440444;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f1879044404440444;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f187604440444044404440444 = 56;
                f1879044404440444 = m38180444044404440444();
            }
            f187604440444044404440444 = 66;
            f1879044404440444 = m38180444044404440444();
        }
        return c0459.m382604720472(jSONArray);
    }

    /* JADX INFO: renamed from: Ѳ0472ѲѲѲ0472Ѳ, reason: contains not printable characters */
    private final Sequence<String> m382604720472(JSONArray jSONArray) {
        if (jSONArray != null) {
            return SequencesKt.sequence(new C0475(jSONArray, null));
        }
        Sequence<String> sequenceSequenceOf = SequencesKt.sequenceOf(new String[0]);
        int i = f187604440444044404440444;
        if (((f18770444044404440444 + i) * i) % f18780444044404440444 != m38190444044404440444()) {
            f187604440444044404440444 = m38180444044404440444();
            f1879044404440444 = m38180444044404440444();
        }
        int i2 = f187604440444044404440444;
        if (((f18770444044404440444 + i2) * i2) % f18780444044404440444 != f1879044404440444) {
            f187604440444044404440444 = 22;
            f1879044404440444 = m38180444044404440444();
        }
        return sequenceSequenceOf;
    }

    /* JADX INFO: renamed from: ѲѲ047204720472ѲѲ, reason: contains not printable characters */
    public static final /* synthetic */ Object m3827047204720472(C0459 c0459, boolean z, Collection collection, Continuation continuation) {
        int i = f187604440444044404440444;
        if (((f18770444044404440444 + i) * i) % m3821044404440444() != f1879044404440444) {
            f187604440444044404440444 = 58;
            f1879044404440444 = m38180444044404440444();
        }
        int i2 = f187604440444044404440444;
        if ((i2 * (f18770444044404440444 + i2)) % f18780444044404440444 != 0) {
            f187604440444044404440444 = m38180444044404440444();
            f1879044404440444 = m38180444044404440444();
        }
        return c0459.m382804720472(z, collection, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0278 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x01b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x01a3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:69:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:76:0x0222  */
    /* JADX WARN: Code duplicated, block: B:79:0x0232 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:90:0x0268  */
    /* JADX WARN: Code duplicated, block: B:94:0x0275  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x01d6 -> B:67:0x01dc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x0230 -> B:80:0x0233). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: ѲѲ0472ѲѲ0472Ѳ, reason: contains not printable characters */
    private final java.lang.Object m382804720472(boolean r20, java.util.Collection<java.lang.String> r21, kotlin.coroutines.Continuation<? super java.lang.Boolean> r22) {
        /*
            Method dump skipped, instruction units count: 650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.C0459.m382804720472(boolean, java.util.Collection, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @SuppressLint({"QueryPermissionsNeeded"})
    /* JADX INFO: renamed from: ѲѲѲ0472Ѳ0472Ѳ, reason: contains not printable characters */
    private final List<String> m382904720472(Set<String> set) throws Exception {
        try {
            PackageManager packageManager = (PackageManager) Class.forName(C0237.m277804720472047204720472("\u0013M3(\u00075JN*9<\u001a5F^tF\u00070LSAM", (char) (C0325.m3165041504150415() ^ (-1960808825)), (char) (C0328.m31720415041504150415() ^ 326586953))).getMethod(C0237.m27820472047204720472("\"!1\u000e #,#*)\u0012'5)0/=", (char) (C0328.m31720415041504150415() ^ 326587033), (char) (C0327.m317104150415() ^ (-125442768)), (char) (C0328.m31720415041504150415() ^ 326586957)), null).invoke(C0351.f1424044A044A044A044A.m3309040704070407().m32890407040704070407(), null);
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage((String) it.next());
                if (launchIntentForPackage != null) {
                    PackageManager.ResolveInfoFlags resolveInfoFlagsOf = PackageManager.ResolveInfoFlags.of(65536L);
                    int i = f187604440444044404440444;
                    if ((i * (f18770444044404440444 + i)) % f18780444044404440444 != 0) {
                        f187604440444044404440444 = m38180444044404440444();
                        f1879044404440444 = 19;
                    }
                    List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(launchIntentForPackage, resolveInfoFlagsOf);
                    Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "if (Build.VERSION.SDK_IN…T_ONLY)\n                }");
                    if (!listQueryIntentActivities.isEmpty()) {
                        if (((f187604440444044404440444 + m38200444044404440444()) * f187604440444044404440444) % f18780444044404440444 != m38190444044404440444()) {
                            f187604440444044404440444 = 7;
                            f1879044404440444 = m38180444044404440444();
                        }
                        String str = listQueryIntentActivities.get(0).activityInfo.applicationInfo.packageName;
                        Intrinsics.checkNotNullExpressionValue(str, "packageName");
                        arrayList.add(str);
                    }
                }
            }
            return arrayList;
        } catch (InvocationTargetException e) {
            throw e.getCause();
        } catch (Exception e2) {
            throw e2;
        }
    }

    /* JADX INFO: renamed from: ѲѲѲѲѲ0472Ѳ, reason: contains not printable characters */
    private final Sequence<JSONObject> m38300472(JSONArray jSONArray) {
        int i = f187604440444044404440444;
        if (((f18770444044404440444 + i) * i) % f18780444044404440444 != f1879044404440444) {
            f187604440444044404440444 = m38180444044404440444();
            f1879044404440444 = m38180444044404440444();
        }
        C0472 c0472 = new C0472(jSONArray, null);
        int i2 = f187604440444044404440444;
        if ((i2 * (f18770444044404440444 + i2)) % f18780444044404440444 != 0) {
            f187604440444044404440444 = 30;
            f1879044404440444 = m38180444044404440444();
        }
        return SequencesKt.sequence(c0472);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02a0 A[Catch: Exception -> 0x02a8, TryCatch #2 {Exception -> 0x02a8, blocks: (B:97:0x026d, B:99:0x0298, B:102:0x02a4, B:101:0x02a0, B:92:0x025a, B:96:0x026b, B:31:0x00b1, B:32:0x00e5, B:34:0x00ec, B:36:0x00f8, B:38:0x00fe, B:40:0x0106, B:42:0x010e, B:43:0x0112, B:44:0x0116, B:48:0x0142, B:50:0x0174, B:51:0x018d, B:55:0x01af, B:54:0x01ad, B:52:0x0197), top: B:111:0x00b1, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0230 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0232  */
    /* JADX WARN: Code duplicated, block: B:79:0x0235  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0237 A[Catch: Exception -> 0x007d, TryCatch #1 {Exception -> 0x007d, blocks: (B:19:0x0078, B:67:0x0207, B:70:0x020d, B:76:0x022d, B:88:0x0251, B:80:0x0237, B:83:0x0242, B:85:0x0246), top: B:109:0x0078 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0242 A[Catch: Exception -> 0x007d, TryCatch #1 {Exception -> 0x007d, blocks: (B:19:0x0078, B:67:0x0207, B:70:0x020d, B:76:0x022d, B:88:0x0251, B:80:0x0237, B:83:0x0242, B:85:0x0246), top: B:109:0x0078 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0246 A[Catch: Exception -> 0x007d, TryCatch #1 {Exception -> 0x007d, blocks: (B:19:0x0078, B:67:0x0207, B:70:0x020d, B:76:0x022d, B:88:0x0251, B:80:0x0237, B:83:0x0242, B:85:0x0246), top: B:109:0x0078 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0268  */
    /* JADX WARN: Code duplicated, block: B:95:0x0269  */
    /* JADX WARN: Code duplicated, block: B:99:0x0298 A[Catch: Exception -> 0x02a8, TryCatch #2 {Exception -> 0x02a8, blocks: (B:97:0x026d, B:99:0x0298, B:102:0x02a4, B:101:0x02a0, B:92:0x025a, B:96:0x026b, B:31:0x00b1, B:32:0x00e5, B:34:0x00ec, B:36:0x00f8, B:38:0x00fe, B:40:0x0106, B:42:0x010e, B:43:0x0112, B:44:0x0116, B:48:0x0142, B:50:0x0174, B:51:0x018d, B:55:0x01af, B:54:0x01ad, B:52:0x0197), top: B:111:0x00b1, inners: #0 }] */
    /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ0472Ѳ, reason: contains not printable characters */
    public final Object m3831047204720472(boolean z, Continuation<? super RootLog> continuation) throws InMobileException {
        C0467 c0467;
        List<String> list;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        Ref.ObjectRef objectRef4;
        Ref.ObjectRef objectRef5;
        boolean z2;
        List<String> list2;
        List list3;
        List listEmptyList;
        Object obj;
        String str;
        C0459 c0459 = this;
        String str2 = "TAMPER_DETECTED";
        if (continuation instanceof C0467) {
            c0467 = (C0467) continuation;
            int i = c0467.f1904043D043D043D043D;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0467.f1904043D043D043D043D = i - Integer.MIN_VALUE;
            } else {
                c0467 = c0459.new C0467(continuation);
            }
        } else {
            c0467 = c0459.new C0467(continuation);
        }
        Object obj2 = c0467.f1907043D043D043D;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0467.f1904043D043D043D043D;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            try {
                JSONArray jSONArray = new JSONObject(c0459.m38230472047204720472()).getJSONArray("entry");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                JSONArray jSONArray2 = jSONArray.getJSONObject(0).getJSONArray("su");
                Intrinsics.checkNotNullExpressionValue(jSONArray2, "jsonArray.getJSONObject(…      .getJSONArray(\"su\")");
                Iterator it = SequencesKt.flatMap(c0459.m38300472(jSONArray2), C0460.f1882043D).iterator();
                while (true) {
                    list = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    String str3 = (String) it.next();
                    if (!StringsKt.startsWith$default(str3, "/", false, 2, (Object) null)) {
                        linkedHashSet2.add(str3);
                    } else if (!Intrinsics.areEqual(str3, "/") && !StringsKt.startsWith$default(str3, "//", false, 2, (Object) null) && str3.length() < 32) {
                        linkedHashSet.add(str3);
                    }
                }
                JSONArray jSONArray3 = jSONArray.getJSONObject(1).getJSONArray("hiders");
                Intrinsics.checkNotNullExpressionValue(jSONArray3, "jsonArray.getJSONObject(…  .getJSONArray(\"hiders\")");
                Sequence<JSONObject> sequenceM38300472 = c0459.m38300472(jSONArray3);
                int i3 = f187604440444044404440444;
                if (((f18770444044404440444 + i3) * i3) % m3821044404440444() != f1879044404440444) {
                    f187604440444044404440444 = m38180444044404440444();
                    f1879044404440444 = 65;
                }
                Set<String> set = SequencesKt.toSet(SequencesKt.flatMap(sequenceM38300472, C0465.f1902043D043D));
                JSONArray jSONArray4 = jSONArray.getJSONObject(2).getJSONArray("related_apps");
                Intrinsics.checkNotNullExpressionValue(jSONArray4, "jsonArray.getJSONObject(…JSONArray(\"related_apps\")");
                linkedHashSet2.addAll(SequencesKt.toSet(SequencesKt.flatMap(c0459.m38300472(jSONArray4), C0471.f1925043D043D)));
                if (linkedHashSet.isEmpty()) {
                    CollectionsKt.addAll(linkedHashSet, new String[]{"su", "daemonsu", "amphoras", "sugote", "rh007", "suhappy", "supolicy"});
                }
                Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
                Ref.ObjectRef objectRef7 = new Ref.ObjectRef();
                try {
                    objectRef7.element = c0459.m382904720472(linkedHashSet2);
                    List<String> listM382904720472 = c0459.m382904720472(set);
                    ((List) objectRef7.element).addAll(listM382904720472);
                    list = listM382904720472;
                } catch (Exception unused) {
                    objectRef7.element = null;
                }
                objectRef = new Ref.ObjectRef();
                int i4 = f187604440444044404440444;
                if (((f18770444044404440444 + i4) * i4) % f18780444044404440444 != f1879044404440444) {
                    f187604440444044404440444 = m38180444044404440444();
                    f1879044404440444 = m38180444044404440444();
                }
                try {
                    c0467.f1905043D043D043D = c0459;
                    c0467.f1912043D = objectRef6;
                    c0467.f1908043D043D = objectRef7;
                    c0467.f1910043D043D = list;
                    c0467.f1906043D043D043D = objectRef;
                    c0467.f1904043D043D043D043D = 1;
                    Object objM382804720472 = c0459.m382804720472(z, linkedHashSet, c0467);
                    if (objM382804720472 != coroutine_suspended) {
                        objectRef5 = objectRef6;
                        obj2 = objM382804720472;
                        objectRef4 = objectRef7;
                    }
                    return coroutine_suspended;
                } catch (Exception e) {
                    e = e;
                    objectRef2 = objectRef6;
                    objectRef3 = objectRef;
                    objectRef4 = objectRef7;
                    objectRef3.element = "COMPROMISED";
                    if (!Intrinsics.areEqual("TAMPER_DETECTED", e.getLocalizedMessage())) {
                        str2 = "INTERNAL_ERROR";
                    }
                    objectRef2.element = str2;
                }
            } catch (Exception e2) {
                throw new InMobileException("SIGFILE_CORRUPT", "Root signature file is corrupt: " + e2.getMessage(), (InMobileException.θθππθθθ) null, 4, (DefaultConstructorMarker) null);
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z2 = c0467.f1911043D043D;
                Object obj3 = c0467.f1906043D043D043D;
                int i5 = f187604440444044404440444;
                if (((f18770444044404440444 + i5) * i5) % m3821044404440444() != f1879044404440444) {
                    int i6 = f187604440444044404440444;
                    if ((i6 * (f18770444044404440444 + i6)) % f18780444044404440444 != 0) {
                        f187604440444044404440444 = m38180444044404440444();
                        f1879044404440444 = m38180444044404440444();
                    }
                    f187604440444044404440444 = 98;
                    f1879044404440444 = m38180444044404440444();
                }
                objectRef = (Ref.ObjectRef) obj3;
                objectRef3 = (Ref.ObjectRef) c0467.f1910043D043D;
                list2 = (List) c0467.f1908043D043D;
                objectRef4 = (Ref.ObjectRef) c0467.f1912043D;
                objectRef2 = (Ref.ObjectRef) c0467.f1905043D043D043D;
                try {
                    ResultKt.throwOnFailure(obj2);
                    objectRef.element = obj2;
                    if (!z2 && list2 != null && !list2.isEmpty()) {
                        int i7 = f187604440444044404440444;
                        if ((i7 * (f18770444044404440444 + i7)) % f18780444044404440444 != 0) {
                            f187604440444044404440444 = m38180444044404440444();
                            f1879044404440444 = 69;
                        }
                        str = "DEVICE_ROOTED_WITH_CLOAK";
                    } else if (z2) {
                        str = "DEVICE_ROOTED";
                    } else {
                        if (list2 != null || list2.isEmpty()) {
                            obj = objectRef4.element;
                            if (obj != null && !((Collection) obj).isEmpty()) {
                                str = "ROOT_APPLICATIONS_INSTALLED";
                            }
                            objectRef2.element = "NO_ERROR";
                            RootLog rootLog = new RootLog("5.0.1", "5.0.1", C0351.f1424044A044A044A044A.m3309040704070407().m329704290429().m30680467046704670467("rootSigListVersion", ""));
                            rootLog.setRootStatus$sse_stNormalRelease((String) objectRef3.element);
                            rootLog.setRootReasonCode$sse_stNormalRelease((String) objectRef2.element);
                            list3 = (List) objectRef4.element;
                            if (list3 != null || (listEmptyList = CollectionsKt.toList(list3)) == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            rootLog.setRootList$sse_stNormalRelease(listEmptyList);
                            return rootLog;
                        }
                        str = "ROOT_CLOAKER_DETECTED";
                    }
                    objectRef3.element = str;
                    objectRef2.element = "NO_ERROR";
                } catch (Exception e3) {
                    e = e3;
                    objectRef3.element = "COMPROMISED";
                    if (!Intrinsics.areEqual("TAMPER_DETECTED", e.getLocalizedMessage())) {
                        str2 = "INTERNAL_ERROR";
                    }
                    objectRef2.element = str2;
                }
                RootLog rootLog2 = new RootLog("5.0.1", "5.0.1", C0351.f1424044A044A044A044A.m3309040704070407().m329704290429().m30680467046704670467("rootSigListVersion", ""));
                rootLog2.setRootStatus$sse_stNormalRelease((String) objectRef3.element);
                rootLog2.setRootReasonCode$sse_stNormalRelease((String) objectRef2.element);
                list3 = (List) objectRef4.element;
                if (list3 != null) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                rootLog2.setRootList$sse_stNormalRelease(listEmptyList);
                return rootLog2;
            }
            objectRef = (Ref.ObjectRef) c0467.f1906043D043D043D;
            List<String> list4 = (List) c0467.f1910043D043D;
            objectRef4 = (Ref.ObjectRef) c0467.f1908043D043D;
            objectRef5 = (Ref.ObjectRef) c0467.f1912043D;
            C0459 c04510 = (C0459) c0467.f1905043D043D043D;
            try {
                ResultKt.throwOnFailure(obj2);
                list = list4;
                c0459 = c04510;
            } catch (Exception e4) {
                e = e4;
                objectRef3 = objectRef;
                objectRef2 = objectRef5;
                objectRef3.element = "COMPROMISED";
                if (!Intrinsics.areEqual("TAMPER_DETECTED", e.getLocalizedMessage())) {
                    str2 = "INTERNAL_ERROR";
                }
                objectRef2.element = str2;
            }
        }
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        c0467.f1905043D043D043D = objectRef5;
        c0467.f1912043D = objectRef4;
        c0467.f1908043D043D = list;
        c0467.f1910043D043D = objectRef;
        c0467.f1906043D043D043D = objectRef;
        c0467.f1911043D043D = zBooleanValue;
        c0467.f1904043D043D043D043D = 2;
        Object objM3824047204720472 = c0459.m3824047204720472(zBooleanValue, c0467);
        if (objM3824047204720472 != coroutine_suspended) {
            obj2 = objM3824047204720472;
            z2 = zBooleanValue;
            objectRef3 = objectRef;
            objectRef2 = objectRef5;
            list2 = list;
            objectRef.element = obj2;
            if (!z2) {
                if (z2) {
                    str = "DEVICE_ROOTED";
                } else if (list2 != null) {
                    obj = objectRef4.element;
                    if (obj != null) {
                        str = "ROOT_APPLICATIONS_INSTALLED";
                    }
                } else {
                    obj = objectRef4.element;
                    if (obj != null) {
                        str = "ROOT_APPLICATIONS_INSTALLED";
                    }
                }
                objectRef3.element = str;
            } else {
                if (z2) {
                    str = "DEVICE_ROOTED";
                } else if (list2 != null) {
                    obj = objectRef4.element;
                    if (obj != null) {
                        str = "ROOT_APPLICATIONS_INSTALLED";
                    }
                } else {
                    obj = objectRef4.element;
                    if (obj != null) {
                        str = "ROOT_APPLICATIONS_INSTALLED";
                    }
                }
                objectRef3.element = str;
            }
            objectRef2.element = "NO_ERROR";
            RootLog rootLog3 = new RootLog("5.0.1", "5.0.1", C0351.f1424044A044A044A044A.m3309040704070407().m329704290429().m30680467046704670467("rootSigListVersion", ""));
            rootLog3.setRootStatus$sse_stNormalRelease((String) objectRef3.element);
            rootLog3.setRootReasonCode$sse_stNormalRelease((String) objectRef2.element);
            list3 = (List) objectRef4.element;
            if (list3 != null) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            rootLog3.setRootList$sse_stNormalRelease(listEmptyList);
            return rootLog3;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: renamed from: ѲѲ04720472Ѳ0472Ѳ, reason: contains not printable characters */
    public final String m3832047204720472() {
        String str = f188104780478;
        if (((m38180444044404440444() + f18770444044404440444) * m38180444044404440444()) % f18780444044404440444 != f1879044404440444) {
            int i = f187604440444044404440444;
            if (((f18770444044404440444 + i) * i) % m3821044404440444() != f1879044404440444) {
                f187604440444044404440444 = m38180444044404440444();
                f1879044404440444 = 2;
            }
            f1879044404440444 = m38180444044404440444();
        }
        return str;
    }
}
