package kotlinx.coroutines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Deprecated(level = DeprecationLevel.ERROR, message = "This is internal API and may be removed in the future releases")
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\n½\u0001¾\u0001¿\u0001À\u0001Á\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020\u0014*\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b$\u0010!J\u0019\u0010&\u001a\u00020%2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b0\u00101J%\u00105\u001a\u00020\u00142\n\u00103\u001a\u0006\u0012\u0002\b\u0003022\b\u00104\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b5\u00106J\u001b\u00107\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u00020\u000f2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b9\u0010:J\u001b\u0010;\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b;\u00108J\u0019\u0010<\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\t\u001a\u00020\u0017H\u0002¢\u0006\u0004\b<\u0010=J\u001f\u0010>\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b>\u0010?J%\u0010@\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b@\u0010AJ#\u0010B\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bB\u0010CJ*\u0010F\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010E\u001a\u00020D2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0082\u0010¢\u0006\u0004\bF\u0010GJ)\u0010I\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010H\u001a\u00020D2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bI\u0010JJ\u0015\u0010L\u001a\u0004\u0018\u00010D*\u00020KH\u0002¢\u0006\u0004\bL\u0010MJ\u0019\u0010O\u001a\u00020N2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bO\u0010PJ\u0012\u0010Q\u001a\u0004\u0018\u00010\nH\u0082@¢\u0006\u0004\bQ\u00101J%\u0010R\u001a\u00020\u00142\n\u00103\u001a\u0006\u0012\u0002\b\u0003022\b\u00104\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bR\u00106J%\u0010T\u001a\u0004\u0018\u00010\n2\b\u00104\u001a\u0004\u0018\u00010\n2\b\u0010S\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bT\u0010AJ\u0019\u0010V\u001a\u00020\u00142\b\u0010U\u001a\u0004\u0018\u00010\u0001H\u0004¢\u0006\u0004\bV\u0010WJ\r\u0010X\u001a\u00020\u0004¢\u0006\u0004\bX\u0010/J\u000f\u0010Y\u001a\u00020\u0014H\u0014¢\u0006\u0004\bY\u0010ZJ\u0011\u0010]\u001a\u00060[j\u0002`\\¢\u0006\u0004\b]\u0010^J#\u0010`\u001a\u00060[j\u0002`\\*\u00020\u000f2\n\b\u0002\u0010_\u001a\u0004\u0018\u00010NH\u0004¢\u0006\u0004\b`\u0010aJ6\u0010h\u001a\u00020g2'\u0010f\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\bc\u0012\b\bd\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00140bj\u0002`e¢\u0006\u0004\bh\u0010iJF\u0010h\u001a\u00020g2\u0006\u0010j\u001a\u00020\u00042\u0006\u0010k\u001a\u00020\u00042'\u0010f\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\bc\u0012\b\bd\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00140bj\u0002`e¢\u0006\u0004\bh\u0010lJ\u001f\u0010n\u001a\u00020g2\u0006\u0010k\u001a\u00020\u00042\u0006\u0010m\u001a\u00020+H\u0000¢\u0006\u0004\bn\u0010oJ\u0010\u0010p\u001a\u00020\u0014H\u0086@¢\u0006\u0004\bp\u00101J\u0017\u0010q\u001a\u00020\u00142\u0006\u0010m\u001a\u00020+H\u0000¢\u0006\u0004\bq\u0010-J\u001f\u0010r\u001a\u00020\u00142\u000e\u0010\u001f\u001a\n\u0018\u00010[j\u0004\u0018\u0001`\\H\u0016¢\u0006\u0004\br\u0010sJ\u000f\u0010t\u001a\u00020NH\u0014¢\u0006\u0004\bt\u0010uJ\u0019\u0010r\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0017¢\u0006\u0004\br\u0010#J\u0017\u0010v\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\bv\u0010wJ\u0015\u0010y\u001a\u00020\u00142\u0006\u0010x\u001a\u00020\u0003¢\u0006\u0004\by\u0010zJ\u0017\u0010{\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\b{\u0010#J\u0017\u0010|\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b|\u0010#J\u0019\u0010}\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b}\u0010~J\u0013\u0010\u007f\u001a\u00060[j\u0002`\\H\u0016¢\u0006\u0004\b\u007f\u0010^J\u001b\u0010\u0080\u0001\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0005\b\u0080\u0001\u0010~J\u001d\u0010\u0081\u0001\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0005\b\u0081\u0001\u00108J\u0019\u0010\u0083\u0001\u001a\u00030\u0082\u00012\u0006\u0010E\u001a\u00020\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001a\u0010\u0086\u0001\u001a\u00020\u00142\u0007\u0010\u0085\u0001\u001a\u00020\u000fH\u0010¢\u0006\u0005\b\u0086\u0001\u0010wJ\u001b\u0010\u0087\u0001\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0005\b\u0087\u0001\u0010wJ\u001a\u0010\u0088\u0001\u001a\u00020\u00042\u0007\u0010\u0085\u0001\u001a\u00020\u000fH\u0014¢\u0006\u0005\b\u0088\u0001\u0010#J\u001c\u0010\u0089\u0001\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u001c\u0010\u008b\u0001\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0006\b\u008b\u0001\u0010\u008a\u0001J\u0011\u0010\u008c\u0001\u001a\u00020NH\u0016¢\u0006\u0005\b\u008c\u0001\u0010uJ\u0011\u0010\u008d\u0001\u001a\u00020NH\u0007¢\u0006\u0005\b\u008d\u0001\u0010uJ\u0011\u0010\u008e\u0001\u001a\u00020NH\u0010¢\u0006\u0005\b\u008e\u0001\u0010uJ\u0012\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u000f¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0014\u0010\u0091\u0001\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u0014\u0010\u0093\u0001\u001a\u0004\u0018\u00010\nH\u0084@¢\u0006\u0005\b\u0093\u0001\u00101R\u001e\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0094\u0001\u0010:R\u0019\u0010\u0099\u0001\u001a\u0007\u0012\u0002\b\u00030\u0096\u00018F¢\u0006\b\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R0\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u0082\u00012\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0082\u00018@@@X\u0080\u000e¢\u0006\u0010\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0018\u0010U\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b \u0001\u0010¡\u0001R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8@X\u0080\u0004¢\u0006\b\u001a\u0006\b¢\u0001\u0010\u0092\u0001R\u0016\u0010£\u0001\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b£\u0001\u0010/R\u0013\u0010¤\u0001\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\b¤\u0001\u0010/R\u0013\u0010¥\u0001\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\b¥\u0001\u0010/R\u001c\u0010ª\u0001\u001a\u00030¦\u00018F¢\u0006\u000f\u0012\u0005\b©\u0001\u0010Z\u001a\u0006\b§\u0001\u0010¨\u0001R\u0016\u0010¬\u0001\u001a\u00020\u00048PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b«\u0001\u0010/R\u001b\u0010°\u0001\u001a\t\u0012\u0004\u0012\u00020\u00010\u00ad\u00018F¢\u0006\b\u001a\u0006\b®\u0001\u0010¯\u0001R\u0016\u0010²\u0001\u001a\u00020\u00048TX\u0094\u0004¢\u0006\u0007\u001a\u0005\b±\u0001\u0010/R\u0016\u0010´\u0001\u001a\u00020\u00048PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b³\u0001\u0010/R#\u0010¹\u0001\u001a\u0007\u0012\u0002\b\u00030µ\u00018DX\u0084\u0004¢\u0006\u000f\u0012\u0005\b¸\u0001\u0010Z\u001a\u0006\b¶\u0001\u0010·\u0001R\u0015\u0010»\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\n0º\u00018\u0002X\u0082\u0004R\u0016\u0010¼\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0082\u00010º\u00018\u0002X\u0082\u0004¨\u0006Â\u0001"}, d2 = {"Lkotlinx/coroutines/l2;", "Lkotlinx/coroutines/f2;", "Lkotlinx/coroutines/w;", "Lkotlinx/coroutines/u2;", "", "active", "<init>", "(Z)V", "Lkotlinx/coroutines/l2$c;", "state", "", "proposedUpdate", "Q", "(Lkotlinx/coroutines/l2$c;Ljava/lang/Object;)Ljava/lang/Object;", "", "", "exceptions", "U", "(Lkotlinx/coroutines/l2$c;Ljava/util/List;)Ljava/lang/Throwable;", "rootCause", "", "z", "(Ljava/lang/Throwable;Ljava/util/List;)V", "Lkotlinx/coroutines/z1;", "update", "J0", "(Lkotlinx/coroutines/z1;Ljava/lang/Object;)Z", "N", "(Lkotlinx/coroutines/z1;Ljava/lang/Object;)V", "Lkotlinx/coroutines/q2;", "list", "cause", "s0", "(Lkotlinx/coroutines/q2;Ljava/lang/Throwable;)V", "K", "(Ljava/lang/Throwable;)Z", "t0", "", "E0", "(Ljava/lang/Object;)I", "Lkotlinx/coroutines/l1;", "z0", "(Lkotlinx/coroutines/l1;)V", "Lkotlinx/coroutines/k2;", "A0", "(Lkotlinx/coroutines/k2;)V", "l0", "()Z", "m0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lqn0/k;", "select", "ignoredParam", "B0", "(Lqn0/k;Ljava/lang/Object;)V", "J", "(Ljava/lang/Object;)Ljava/lang/Object;", "P", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "n0", "b0", "(Lkotlinx/coroutines/z1;)Lkotlinx/coroutines/q2;", "K0", "(Lkotlinx/coroutines/z1;Ljava/lang/Throwable;)Z", "L0", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "M0", "(Lkotlinx/coroutines/z1;Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/v;", "child", "N0", "(Lkotlinx/coroutines/l2$c;Lkotlinx/coroutines/v;Ljava/lang/Object;)Z", "lastChild", "O", "(Lkotlinx/coroutines/l2$c;Lkotlinx/coroutines/v;Ljava/lang/Object;)V", "Lnn0/p;", "r0", "(Lnn0/p;)Lkotlinx/coroutines/v;", "", "F0", "(Ljava/lang/Object;)Ljava/lang/String;", "E", "v0", "result", "u0", "parent", "i0", "(Lkotlinx/coroutines/f2;)V", "start", "y0", "()V", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "getCancellationException", "()Ljava/util/concurrent/CancellationException;", "message", "G0", "(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/CompletionHandler;", "handler", "Lkotlinx/coroutines/i1;", "invokeOnCompletion", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/i1;", "onCancelling", "invokeImmediately", "(ZZLkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/i1;", "node", "j0", "(ZLkotlinx/coroutines/k2;)Lkotlinx/coroutines/i1;", "join", "C0", "cancel", "(Ljava/util/concurrent/CancellationException;)V", "L", "()Ljava/lang/String;", "I", "(Ljava/lang/Throwable;)V", "parentJob", "f", "(Lkotlinx/coroutines/u2;)V", "M", "G", "H", "(Ljava/lang/Object;)Z", "W", "o0", "p0", "Lkotlinx/coroutines/u;", "attachChild", "(Lkotlinx/coroutines/w;)Lkotlinx/coroutines/u;", "exception", "h0", "w0", "g0", "x0", "(Ljava/lang/Object;)V", "A", "toString", "I0", "q0", "getCompletionExceptionOrNull", "()Ljava/lang/Throwable;", "R", "()Ljava/lang/Object;", "D", "S", "exceptionOrNull", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR, MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "c0", "()Lkotlinx/coroutines/u;", "D0", "(Lkotlinx/coroutines/u;)V", "parentHandle", "getParent", "()Lkotlinx/coroutines/f2;", "d0", "isActive", "isCompleted", "isCancelled", "Lqn0/e;", "getOnJoin", "()Lqn0/e;", "getOnJoin$annotations", "onJoin", "a0", "onCancelComplete", "Lkotlin/sequences/Sequence;", "getChildren", "()Lkotlin/sequences/Sequence;", "children", "k0", "isScopedCoroutine", "Y", "handlesException", "Lqn0/g;", "Z", "()Lqn0/g;", "getOnAwaitInternal$annotations", "onAwaitInternal", "Lkotlinx/atomicfu/AtomicRef;", "_state", "_parentHandle", "e", "c", "b", "a", "d", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJobSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 4 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Concurrent.kt\nkotlinx/coroutines/internal/ConcurrentKt\n+ 7 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n+ 8 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListHead\n+ 9 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,1583:1\n732#1,3:1587\n361#1,2:1597\n363#1,5:1602\n368#1,5:1608\n373#1,2:1616\n361#1,2:1618\n363#1,5:1623\n368#1,5:1629\n373#1,2:1637\n169#1,2:1645\n734#1:1647\n536#1:1648\n169#1,2:1649\n537#1,15:1651\n169#1,2:1666\n169#1,2:1668\n169#1,2:1681\n732#1,3:1683\n732#1,3:1686\n169#1,2:1689\n732#1,3:1691\n169#1,2:1694\n169#1,2:1698\n169#1,2:1700\n536#1:1704\n169#1,2:1705\n537#1,15:1707\n1#2:1584\n1#2:1607\n1#2:1628\n29#3:1585\n29#3:1696\n29#3:1702\n16#4:1586\n16#4:1697\n16#4:1703\n295#5,2:1590\n295#5,2:1592\n23#6:1594\n159#7:1595\n159#7:1596\n149#7,4:1722\n273#8,3:1599\n276#8,3:1613\n273#8,3:1620\n276#8,3:1634\n273#8,6:1639\n426#9,11:1670\n*S KotlinDebug\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport\n*L\n241#1:1587,3\n324#1:1597,2\n324#1:1602,5\n324#1:1608,5\n324#1:1616,2\n357#1:1618,2\n357#1:1623,5\n357#1:1629,5\n357#1:1637,2\n377#1:1645,2\n422#1:1647\n468#1:1648\n468#1:1649,2\n468#1:1651,15\n536#1:1666,2\n579#1:1668,2\n621#1:1681,2\n648#1:1683,3\n657#1:1686,3\n721#1:1689,2\n750#1:1691,3\n763#1:1694,2\n836#1:1698,2\n858#1:1700,2\n1023#1:1704\n1023#1:1705,2\n1023#1:1707,15\n324#1:1607\n357#1:1628\n204#1:1585\n766#1:1696\n911#1:1702\n204#1:1586\n766#1:1697\n911#1:1703\n252#1:1590,2\n256#1:1592,2\n264#1:1594\n270#1:1595\n272#1:1596\n1327#1:1722,4\n324#1:1599,3\n324#1:1613,3\n357#1:1620,3\n357#1:1634,3\n362#1:1639,6\n585#1:1670,11\n*E\n"})
public class l2 implements f2, w, u2 {
    private static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(l2.class, Object.class, "_state$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(l2.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lkotlinx/coroutines/l2$a;", "T", "Lkotlinx/coroutines/p;", "Lkotlin/coroutines/Continuation;", "delegate", "Lkotlinx/coroutines/l2;", "job", "<init>", "(Lkotlin/coroutines/Continuation;Lkotlinx/coroutines/l2;)V", "Lkotlinx/coroutines/f2;", "parent", "", "r", "(Lkotlinx/coroutines/f2;)Ljava/lang/Throwable;", "", "K", "()Ljava/lang/String;", "i", "Lkotlinx/coroutines/l2;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nJobSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport$AwaitContinuation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1583:1\n1#2:1584\n*E\n"})
    private static final class a<T> extends p<T> {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private final l2 job;

        public a(Continuation<? super T> continuation, l2 l2Var) {
            super(continuation, 1);
            this.job = l2Var;
        }

        @Override // kotlinx.coroutines.p
        protected String K() {
            return "AwaitContinuation";
        }

        @Override // kotlinx.coroutines.p
        public Throwable r(f2 parent) {
            Throwable thE;
            Object objD0 = this.job.d0();
            if (!(objD0 instanceof c) || (thE = ((c) objD0).e()) == null) {
                return objD0 instanceof c0 ? ((c0) objD0).cause : parent.getCancellationException();
            }
            return thE;
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lkotlinx/coroutines/l2$b;", "Lkotlinx/coroutines/k2;", "Lkotlinx/coroutines/l2;", "parent", "Lkotlinx/coroutines/l2$c;", "state", "Lkotlinx/coroutines/v;", "child", "", "proposedUpdate", "<init>", "(Lkotlinx/coroutines/l2;Lkotlinx/coroutines/l2$c;Lkotlinx/coroutines/v;Ljava/lang/Object;)V", "", "cause", "", "v", "(Ljava/lang/Throwable;)V", "e", "Lkotlinx/coroutines/l2;", "f", "Lkotlinx/coroutines/l2$c;", "g", "Lkotlinx/coroutines/v;", "h", "Ljava/lang/Object;", "", "u", "()Z", "onCancelling", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class b extends k2 {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final l2 parent;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final c state;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final v child;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final Object proposedUpdate;

        public b(l2 l2Var, c cVar, v vVar, Object obj) {
            this.parent = l2Var;
            this.state = cVar;
            this.child = vVar;
            this.proposedUpdate = obj;
        }

        @Override // kotlinx.coroutines.k2
        public boolean u() {
            return false;
        }

        @Override // kotlinx.coroutines.k2
        public void v(Throwable cause) {
            this.parent.O(this.state, this.child, this.proposedUpdate);
        }
    }

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B!\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\b0\fj\b\u0012\u0004\u0012\u00020\b`\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR(\u0010#\u001a\u0004\u0018\u00010\u00012\b\u0010\u001e\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R(\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010\u0017R\u0011\u0010,\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b+\u0010%R\u0011\u0010.\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b-\u0010%R\u0014\u0010/\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010%R\u000b\u00101\u001a\u0002008\u0002X\u0082\u0004R\u0013\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b028\u0002X\u0082\u0004R\u0013\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001028\u0002X\u0082\u0004¨\u00065"}, d2 = {"Lkotlinx/coroutines/l2$c;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "Lkotlinx/coroutines/z1;", "Lkotlinx/coroutines/q2;", "list", "", "isCompleting", "", "rootCause", "<init>", "(Lkotlinx/coroutines/q2;ZLjava/lang/Throwable;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "()Ljava/util/ArrayList;", "proposedException", "", "l", "(Ljava/lang/Throwable;)Ljava/util/List;", "exception", "", "b", "(Ljava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "a", "Lkotlinx/coroutines/q2;", "()Lkotlinx/coroutines/q2;", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "d", "()Ljava/lang/Object;", "n", "(Ljava/lang/Object;)V", "exceptionsHolder", "j", "()Z", "m", "(Z)V", "e", "()Ljava/lang/Throwable;", "o", "k", "isSealed", "i", "isCancelling", "isActive", "Lkotlinx/atomicfu/AtomicBoolean;", "_isCompleting", "Lkotlinx/atomicfu/AtomicRef;", "_rootCause", "_exceptionsHolder", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nJobSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport$Finishing\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1583:1\n1#2:1584\n*E\n"})
    private static final class c implements z1 {
        private static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting$volatile");
        private static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause$volatile");
        private static final /* synthetic */ AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final q2 list;

        public c(q2 q2Var, boolean z, Throwable th) {
            this.list = q2Var;
            this._isCompleting$volatile = z ? 1 : 0;
            this._rootCause$volatile = th;
        }

        private final ArrayList<Throwable> c() {
            return new ArrayList<>(4);
        }

        private final Object d() {
            return d.get(this);
        }

        private final void n(Object obj) {
            d.set(this, obj);
        }

        @Override // kotlinx.coroutines.z1
        /* JADX INFO: renamed from: a, reason: from getter */
        public q2 getList() {
            return this.list;
        }

        public final void b(Throwable exception) {
            Throwable thE = e();
            if (thE == null) {
                o(exception);
                return;
            }
            if (exception == thE) {
                return;
            }
            Object objD = d();
            if (objD == null) {
                n(exception);
                return;
            }
            if (objD instanceof Throwable) {
                if (exception == objD) {
                    return;
                }
                ArrayList<Throwable> arrayListC = c();
                arrayListC.add(objD);
                arrayListC.add(exception);
                n(arrayListC);
                return;
            }
            if (objD instanceof ArrayList) {
                ((ArrayList) objD).add(exception);
                return;
            }
            throw new IllegalStateException(("State is " + objD).toString());
        }

        public final Throwable e() {
            return (Throwable) c.get(this);
        }

        public final boolean i() {
            return e() != null;
        }

        @Override // kotlinx.coroutines.z1
        /* JADX INFO: renamed from: isActive */
        public boolean getIsActive() {
            return e() == null;
        }

        public final boolean j() {
            return b.get(this) == 1;
        }

        public final boolean k() {
            return d() == m2.e;
        }

        public final List<Throwable> l(Throwable proposedException) {
            ArrayList<Throwable> arrayListC;
            Object objD = d();
            if (objD == null) {
                arrayListC = c();
            } else if (objD instanceof Throwable) {
                ArrayList<Throwable> arrayListC2 = c();
                arrayListC2.add(objD);
                arrayListC = arrayListC2;
            } else {
                if (!(objD instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + objD).toString());
                }
                arrayListC = (ArrayList) objD;
            }
            Throwable thE = e();
            if (thE != null) {
                arrayListC.add(0, thE);
            }
            if (proposedException != null && !Intrinsics.areEqual(proposedException, thE)) {
                arrayListC.add(proposedException);
            }
            n(m2.e);
            return arrayListC;
        }

        public final void m(boolean z) {
            b.set(this, z ? 1 : 0);
        }

        public final void o(Throwable th) {
            c.set(this, th);
        }

        public String toString() {
            return "Finishing[cancelling=" + i() + ", completing=" + j() + ", rootCause=" + e() + ", exceptions=" + d() + ", list=" + getList() + AbstractJsonLexerKt.END_LIST;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lkotlinx/coroutines/l2$d;", "Lkotlinx/coroutines/k2;", "Lqn0/k;", "select", "<init>", "(Lkotlinx/coroutines/l2;Lqn0/k;)V", "", "cause", "", "v", "(Ljava/lang/Throwable;)V", "e", "Lqn0/k;", "", "u", "()Z", "onCancelling", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class d extends k2 {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final qn0.k<?> select;

        public d(qn0.k<?> kVar) {
            this.select = kVar;
        }

        @Override // kotlinx.coroutines.k2
        public boolean u() {
            return false;
        }

        @Override // kotlinx.coroutines.k2
        public void v(Throwable cause) {
            Object objD0 = l2.this.d0();
            if (!(objD0 instanceof c0)) {
                objD0 = m2.h(objD0);
            }
            this.select.f(l2.this, objD0);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lkotlinx/coroutines/l2$e;", "Lkotlinx/coroutines/k2;", "Lqn0/k;", "select", "<init>", "(Lkotlinx/coroutines/l2;Lqn0/k;)V", "", "cause", "", "v", "(Ljava/lang/Throwable;)V", "e", "Lqn0/k;", "", "u", "()Z", "onCancelling", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class e extends k2 {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final qn0.k<?> select;

        public e(qn0.k<?> kVar) {
            this.select = kVar;
        }

        @Override // kotlinx.coroutines.k2
        public boolean u() {
            return false;
        }

        @Override // kotlinx.coroutines.k2
        public void v(Throwable cause) {
            this.select.f(l2.this, Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/sequences/SequenceScope;", "Lkotlinx/coroutines/f2;", "", "<anonymous>", "(Lkotlin/sequences/SequenceScope;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "kotlinx.coroutines.JobSupport$children$1", f = "JobSupport.kt", i = {1, 1, 1}, l = {1003, WebSocketProtocol.CLOSE_NO_STATUS_CODE}, m = "invokeSuspend", n = {"$this$sequence", "this_$iv", "cur$iv"}, s = {"L$0", "L$1", "L$2"})
    @SourceDebugExtension({"SMAP\nJobSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport$children$1\n+ 2 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListHead\n*L\n1#1,1583:1\n273#2,6:1584\n*S KotlinDebug\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport$children$1\n*L\n1005#1:1584,6\n*E\n"})
    static final class f extends RestrictedSuspendLambda implements Function2<SequenceScope<? super f2>, Continuation<? super Unit>, Object> {
        Object j;
        Object k;
        int l;
        private /* synthetic */ Object m;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = l2.this.new f(continuation);
            fVar.m = obj;
            return fVar;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0069  */
        /* JADX WARN: Code duplicated, block: B:24:0x006d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x006b -> B:27:0x0081). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007e -> B:27:0x0081). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.l
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2a
                if (r1 == r3) goto L26
                if (r1 != r2) goto L1e
                java.lang.Object r1 = r5.k
                nn0.p r1 = (nn0.p) r1
                java.lang.Object r3 = r5.j
                nn0.o r3 = (nn0.o) r3
                java.lang.Object r4 = r5.m
                kotlin.sequences.SequenceScope r4 = (kotlin.sequences.SequenceScope) r4
                kotlin.ResultKt.throwOnFailure(r6)
                goto L81
            L1e:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L26:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L86
            L2a:
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.Object r6 = r5.m
                kotlin.sequences.SequenceScope r6 = (kotlin.sequences.SequenceScope) r6
                kotlinx.coroutines.l2 r1 = kotlinx.coroutines.l2.this
                java.lang.Object r1 = r1.d0()
                boolean r4 = r1 instanceof kotlinx.coroutines.v
                if (r4 == 0) goto L48
                kotlinx.coroutines.v r1 = (kotlinx.coroutines.v) r1
                kotlinx.coroutines.w r1 = r1.childJob
                r5.l = r3
                java.lang.Object r5 = r6.yield(r1, r5)
                if (r5 != r0) goto L86
                goto L80
            L48:
                boolean r3 = r1 instanceof kotlinx.coroutines.z1
                if (r3 == 0) goto L86
                kotlinx.coroutines.z1 r1 = (kotlinx.coroutines.z1) r1
                kotlinx.coroutines.q2 r1 = r1.getList()
                if (r1 == 0) goto L86
                java.lang.Object r3 = r1.j()
                java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r4)
                nn0.p r3 = (nn0.p) r3
                r4 = r3
                r3 = r1
                r1 = r4
                r4 = r6
            L63:
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r6 != 0) goto L86
                boolean r6 = r1 instanceof kotlinx.coroutines.v
                if (r6 == 0) goto L81
                r6 = r1
                kotlinx.coroutines.v r6 = (kotlinx.coroutines.v) r6
                kotlinx.coroutines.w r6 = r6.childJob
                r5.m = r4
                r5.j = r3
                r5.k = r1
                r5.l = r2
                java.lang.Object r6 = r4.yield(r6, r5)
                if (r6 != r0) goto L81
            L80:
                return r0
            L81:
                nn0.p r1 = r1.k()
                goto L63
            L86:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.l2.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope<? super f2> sequenceScope, Continuation<? super Unit> continuation) {
            return ((f) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class g extends FunctionReferenceImpl implements Function3<l2, qn0.k<?>, Object, Unit> {
        public static final g a = new g();

        g() {
            super(3, l2.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        public final void a(l2 l2Var, qn0.k<?> kVar, Object obj) {
            l2Var.v0(kVar, obj);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(l2 l2Var, qn0.k<?> kVar, Object obj) {
            a(l2Var, kVar, obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class h extends FunctionReferenceImpl implements Function3<l2, Object, Object, Object> {
        public static final h a = new h();

        h() {
            super(3, l2.class, "onAwaitInternalProcessResFunc", "onAwaitInternalProcessResFunc(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(l2 l2Var, Object obj, Object obj2) {
            return l2Var.u0(obj, obj2);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class i extends FunctionReferenceImpl implements Function3<l2, qn0.k<?>, Object, Unit> {
        public static final i a = new i();

        i() {
            super(3, l2.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        public final void a(l2 l2Var, qn0.k<?> kVar, Object obj) {
            l2Var.B0(kVar, obj);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(l2 l2Var, qn0.k<?> kVar, Object obj) {
            a(l2Var, kVar, obj);
            return Unit.INSTANCE;
        }
    }

    public l2(boolean z) {
        this._state$volatile = z ? m2.g : m2.f;
    }

    private final void A0(k2 state) {
        state.e(new q2());
        androidx.concurrent.futures.b.a(a, this, state, state.k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B0(qn0.k<?> select, Object ignoredParam) {
        if (l0()) {
            select.e(j2.o(this, false, new e(select), 1, null));
        } else {
            select.d(Unit.INSTANCE);
        }
    }

    private final Object E(Continuation<Object> continuation) {
        a aVar = new a(IntrinsicsKt.intercepted(continuation), this);
        aVar.D();
        r.a(aVar, j2.o(this, false, new v2(aVar), 1, null));
        Object objV = aVar.v();
        if (objV == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objV;
    }

    private final int E0(Object state) {
        if (state instanceof l1) {
            if (((l1) state).getIsActive()) {
                return 0;
            }
            if (!androidx.concurrent.futures.b.a(a, this, state, m2.g)) {
                return -1;
            }
            y0();
            return 1;
        }
        if (!(state instanceof y1)) {
            return 0;
        }
        if (!androidx.concurrent.futures.b.a(a, this, state, ((y1) state).getList())) {
            return -1;
        }
        y0();
        return 1;
    }

    private final String F0(Object state) {
        if (!(state instanceof c)) {
            if (state instanceof z1) {
                return ((z1) state).getIsActive() ? "Active" : "New";
            }
            return state instanceof c0 ? "Cancelled" : "Completed";
        }
        c cVar = (c) state;
        if (cVar.i()) {
            return "Cancelling";
        }
        return cVar.j() ? "Completing" : "Active";
    }

    public static /* synthetic */ CancellationException H0(l2 l2Var, Throwable th, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i2 & 1) != 0) {
            str = null;
        }
        return l2Var.G0(th, str);
    }

    private final Object J(Object cause) {
        Object objL0;
        do {
            Object objD0 = d0();
            if (!(objD0 instanceof z1) || ((objD0 instanceof c) && ((c) objD0).j())) {
                return m2.a;
            }
            objL0 = L0(objD0, new c0(P(cause), false, 2, null));
        } while (objL0 == m2.c);
        return objL0;
    }

    private final boolean J0(z1 state, Object update) throws Throwable {
        if (!androidx.concurrent.futures.b.a(a, this, state, m2.g(update))) {
            return false;
        }
        w0(null);
        x0(update);
        N(state, update);
        return true;
    }

    private final boolean K(Throwable cause) {
        if (k0()) {
            return true;
        }
        boolean z = cause instanceof CancellationException;
        u uVarC0 = c0();
        if (uVarC0 == null || uVarC0 == s2.a) {
            return z;
        }
        return uVarC0.b(cause) || z;
    }

    private final boolean K0(z1 state, Throwable rootCause) throws Throwable {
        q2 q2VarB0 = b0(state);
        if (q2VarB0 == null) {
            return false;
        }
        if (!androidx.concurrent.futures.b.a(a, this, state, new c(q2VarB0, false, rootCause))) {
            return false;
        }
        s0(q2VarB0, rootCause);
        return true;
    }

    private final Object L0(Object state, Object proposedUpdate) {
        if (!(state instanceof z1)) {
            return m2.a;
        }
        if ((!(state instanceof l1) && !(state instanceof k2)) || (state instanceof v) || (proposedUpdate instanceof c0)) {
            return M0((z1) state, proposedUpdate);
        }
        return J0((z1) state, proposedUpdate) ? proposedUpdate : m2.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    private final Object M0(z1 state, Object proposedUpdate) throws Throwable {
        q2 q2VarB0 = b0(state);
        if (q2VarB0 == null) {
            return m2.c;
        }
        c cVar = state instanceof c ? (c) state : null;
        if (cVar == null) {
            cVar = new c(q2VarB0, false, null);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (cVar) {
            if (cVar.j()) {
                return m2.a;
            }
            cVar.m(true);
            if (cVar != state && !androidx.concurrent.futures.b.a(a, this, state, cVar)) {
                return m2.c;
            }
            boolean zI = cVar.i();
            c0 c0Var = proposedUpdate instanceof c0 ? (c0) proposedUpdate : null;
            if (c0Var != null) {
                cVar.b(c0Var.cause);
            }
            ?? E = zI ? 0 : cVar.e();
            objectRef.element = E;
            Unit unit = Unit.INSTANCE;
            if (E != 0) {
                s0(q2VarB0, E);
            }
            v vVarR0 = r0(q2VarB0);
            if (vVarR0 != null && N0(cVar, vVarR0, proposedUpdate)) {
                return m2.b;
            }
            q2VarB0.f(2);
            v vVarR1 = r0(q2VarB0);
            return (vVarR1 == null || !N0(cVar, vVarR1, proposedUpdate)) ? Q(cVar, proposedUpdate) : m2.b;
        }
    }

    private final void N(z1 state, Object update) throws Throwable {
        u uVarC0 = c0();
        if (uVarC0 != null) {
            uVarC0.dispose();
            D0(s2.a);
        }
        c0 c0Var = update instanceof c0 ? (c0) update : null;
        Throwable th = c0Var != null ? c0Var.cause : null;
        if (!(state instanceof k2)) {
            q2 list = state.getList();
            if (list != null) {
                t0(list, th);
                return;
            }
            return;
        }
        try {
            ((k2) state).v(th);
        } catch (Throwable th2) {
            h0(new d0("Exception in completion handler " + state + " for " + this, th2));
        }
    }

    private final boolean N0(c state, v child, Object proposedUpdate) {
        while (i2.n(child.childJob, false, new b(this, state, child, proposedUpdate)) == s2.a) {
            child = r0(child);
            if (child == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(c state, v lastChild, Object proposedUpdate) {
        v vVarR0 = r0(lastChild);
        if (vVarR0 == null || !N0(state, vVarR0, proposedUpdate)) {
            state.getList().f(2);
            v vVarR1 = r0(lastChild);
            if (vVarR1 == null || !N0(state, vVarR1, proposedUpdate)) {
                A(Q(state, proposedUpdate));
            }
        }
    }

    private final Throwable P(Object cause) {
        if (cause == null ? true : cause instanceof Throwable) {
            Throwable th = (Throwable) cause;
            return th == null ? new g2(L(), null, this) : th;
        }
        Intrinsics.checkNotNull(cause, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((u2) cause).W();
    }

    private final Object Q(c state, Object proposedUpdate) throws Throwable {
        boolean zI;
        Throwable thU;
        c0 c0Var = proposedUpdate instanceof c0 ? (c0) proposedUpdate : null;
        Throwable th = c0Var != null ? c0Var.cause : null;
        synchronized (state) {
            zI = state.i();
            List<Throwable> listL = state.l(th);
            thU = U(state, listL);
            if (thU != null) {
                z(thU, listL);
            }
        }
        if (thU != null && thU != th) {
            proposedUpdate = new c0(thU, false, 2, null);
        }
        if (thU != null && (K(thU) || g0(thU))) {
            Intrinsics.checkNotNull(proposedUpdate, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((c0) proposedUpdate).c();
        }
        if (!zI) {
            w0(thU);
        }
        x0(proposedUpdate);
        androidx.concurrent.futures.b.a(a, this, state, m2.g(proposedUpdate));
        N(state, proposedUpdate);
        return proposedUpdate;
    }

    private final Throwable S(Object obj) {
        c0 c0Var = obj instanceof c0 ? (c0) obj : null;
        if (c0Var != null) {
            return c0Var.cause;
        }
        return null;
    }

    private final Throwable U(c state, List<? extends Throwable> exceptions) {
        Object next;
        Object obj = null;
        if (exceptions.isEmpty()) {
            if (state.i()) {
                return new g2(L(), null, this);
            }
            return null;
        }
        List<? extends Throwable> list = exceptions;
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = exceptions.get(0);
        if (th2 instanceof k3) {
            for (Object obj2 : list) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof k3)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    private final q2 b0(z1 state) {
        q2 list = state.getList();
        if (list != null) {
            return list;
        }
        if (state instanceof l1) {
            return new q2();
        }
        if (state instanceof k2) {
            A0((k2) state);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + state).toString());
    }

    private final boolean l0() {
        Object objD0;
        do {
            objD0 = d0();
            if (!(objD0 instanceof z1)) {
                return false;
            }
        } while (E0(objD0) < 0);
        return true;
    }

    private final Object m0(Continuation<? super Unit> continuation) {
        p pVar = new p(IntrinsicsKt.intercepted(continuation), 1);
        pVar.D();
        r.a(pVar, j2.o(this, false, new w2(pVar), 1, null));
        Object objV = pVar.v();
        if (objV == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objV == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objV : Unit.INSTANCE;
    }

    private final Object n0(Object cause) throws Throwable {
        Throwable thP = null;
        while (true) {
            Object objD0 = d0();
            if (objD0 instanceof c) {
                synchronized (objD0) {
                    if (((c) objD0).k()) {
                        return m2.d;
                    }
                    boolean zI = ((c) objD0).i();
                    if (cause != null || !zI) {
                        if (thP == null) {
                            thP = P(cause);
                        }
                        ((c) objD0).b(thP);
                    }
                    Throwable thE = zI ? null : ((c) objD0).e();
                    if (thE != null) {
                        s0(((c) objD0).getList(), thE);
                    }
                    return m2.a;
                }
            }
            if (!(objD0 instanceof z1)) {
                return m2.d;
            }
            if (thP == null) {
                thP = P(cause);
            }
            z1 z1Var = (z1) objD0;
            if (!z1Var.getIsActive()) {
                Object objL0 = L0(objD0, new c0(thP, false, 2, null));
                if (objL0 == m2.a) {
                    throw new IllegalStateException(("Cannot happen in " + objD0).toString());
                }
                if (objL0 != m2.c) {
                    return objL0;
                }
            } else if (K0(z1Var, thP)) {
                return m2.a;
            }
        }
    }

    private final v r0(nn0.p pVar) {
        while (pVar.p()) {
            pVar = pVar.l();
        }
        while (true) {
            pVar = pVar.k();
            if (!pVar.p()) {
                if (pVar instanceof v) {
                    return (v) pVar;
                }
                if (pVar instanceof q2) {
                    return null;
                }
            }
        }
    }

    private final void s0(q2 list, Throwable cause) throws Throwable {
        w0(cause);
        list.f(4);
        Object objJ = list.j();
        Intrinsics.checkNotNull(objJ, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        d0 d0Var = null;
        for (nn0.p pVarK = (nn0.p) objJ; !Intrinsics.areEqual(pVarK, list); pVarK = pVarK.k()) {
            if ((pVarK instanceof k2) && ((k2) pVarK).u()) {
                try {
                    ((k2) pVarK).v(cause);
                } catch (Throwable th) {
                    if (d0Var != null) {
                        ExceptionsKt.addSuppressed(d0Var, th);
                    } else {
                        d0Var = new d0("Exception in completion handler " + pVarK + " for " + this, th);
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
        }
        if (d0Var != null) {
            h0(d0Var);
        }
        K(cause);
    }

    private final void t0(q2 q2Var, Throwable th) throws Throwable {
        q2Var.f(1);
        Object objJ = q2Var.j();
        Intrinsics.checkNotNull(objJ, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        d0 d0Var = null;
        for (nn0.p pVarK = (nn0.p) objJ; !Intrinsics.areEqual(pVarK, q2Var); pVarK = pVarK.k()) {
            if (pVarK instanceof k2) {
                try {
                    ((k2) pVarK).v(th);
                } catch (Throwable th2) {
                    if (d0Var != null) {
                        ExceptionsKt.addSuppressed(d0Var, th2);
                    } else {
                        d0Var = new d0("Exception in completion handler " + pVarK + " for " + this, th2);
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
        }
        if (d0Var != null) {
            h0(d0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object u0(Object ignoredParam, Object result) throws Throwable {
        if (result instanceof c0) {
            throw ((c0) result).cause;
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v0(qn0.k<?> select, Object ignoredParam) {
        Object objD0;
        do {
            objD0 = d0();
            if (!(objD0 instanceof z1)) {
                if (!(objD0 instanceof c0)) {
                    objD0 = m2.h(objD0);
                }
                select.d(objD0);
                return;
            }
        } while (E0(objD0) < 0);
        select.e(j2.o(this, false, new d(select), 1, null));
    }

    private final void z(Throwable rootCause, List<? extends Throwable> exceptions) {
        if (exceptions.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(exceptions.size()));
        for (Throwable th : exceptions) {
            if (th != rootCause && th != rootCause && !(th instanceof CancellationException) && setNewSetFromMap.add(th)) {
                ExceptionsKt.addSuppressed(rootCause, th);
            }
        }
    }

    private final void z0(l1 state) {
        q2 q2Var = new q2();
        Object y1Var = q2Var;
        if (!state.getIsActive()) {
            y1Var = new y1(q2Var);
        }
        androidx.concurrent.futures.b.a(a, this, state, y1Var);
    }

    protected void A(Object state) {
    }

    public final void C0(k2 node) {
        Object objD0;
        do {
            objD0 = d0();
            if (!(objD0 instanceof k2)) {
                if (!(objD0 instanceof z1) || ((z1) objD0).getList() == null) {
                    return;
                }
                node.q();
                return;
            }
            if (objD0 != node) {
                return;
            }
        } while (!androidx.concurrent.futures.b.a(a, this, objD0, m2.g));
    }

    protected final Object D(Continuation<Object> continuation) throws Throwable {
        Object objD0;
        do {
            objD0 = d0();
            if (!(objD0 instanceof z1)) {
                if (objD0 instanceof c0) {
                    throw ((c0) objD0).cause;
                }
                return m2.h(objD0);
            }
        } while (E0(objD0) < 0);
        return E(continuation);
    }

    public final void D0(u uVar) {
        b.set(this, uVar);
    }

    public final boolean G(Throwable cause) {
        return H(cause);
    }

    protected final CancellationException G0(Throwable th, String str) {
        CancellationException g2Var = th instanceof CancellationException ? (CancellationException) th : null;
        if (g2Var == null) {
            if (str == null) {
                str = L();
            }
            g2Var = new g2(str, th, this);
        }
        return g2Var;
    }

    public final boolean H(Object cause) throws Throwable {
        Object objN0 = m2.a;
        if (a0() && (objN0 = J(cause)) == m2.b) {
            return true;
        }
        if (objN0 == m2.a) {
            objN0 = n0(cause);
        }
        if (objN0 == m2.a || objN0 == m2.b) {
            return true;
        }
        if (objN0 == m2.d) {
            return false;
        }
        A(objN0);
        return true;
    }

    public void I(Throwable cause) throws Throwable {
        H(cause);
    }

    public final String I0() {
        return q0() + AbstractJsonLexerKt.BEGIN_OBJ + F0(d0()) + AbstractJsonLexerKt.END_OBJ;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String L() {
        return "Job was cancelled";
    }

    public boolean M(Throwable cause) {
        if (cause instanceof CancellationException) {
            return true;
        }
        return H(cause) && getHandlesException();
    }

    public final Object R() throws Throwable {
        Object objD0 = d0();
        if (objD0 instanceof z1) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (objD0 instanceof c0) {
            throw ((c0) objD0).cause;
        }
        return m2.h(objD0);
    }

    @Override // kotlinx.coroutines.u2
    public CancellationException W() {
        Throwable thE;
        Object objD0 = d0();
        if (objD0 instanceof c) {
            thE = ((c) objD0).e();
        } else if (objD0 instanceof c0) {
            thE = ((c0) objD0).cause;
        } else {
            if (objD0 instanceof z1) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objD0).toString());
            }
            thE = null;
        }
        CancellationException cancellationException = thE instanceof CancellationException ? (CancellationException) thE : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new g2("Parent job is " + F0(objD0), thE, this);
    }

    /* JADX INFO: renamed from: Y */
    public boolean getHandlesException() {
        return true;
    }

    protected final qn0.g<?> Z() {
        g gVar = g.a;
        Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        Function3 function3 = (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(gVar, 3);
        h hVar = h.a;
        Intrinsics.checkNotNull(hVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new qn0.h(this, function3, (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(hVar, 3), null, 8, null);
    }

    public boolean a0() {
        return false;
    }

    @Override // kotlinx.coroutines.f2
    public final u attachChild(w child) {
        v vVar = new v(child);
        vVar.w(this);
        while (true) {
            Object objD0 = d0();
            if (objD0 instanceof l1) {
                l1 l1Var = (l1) objD0;
                if (!l1Var.getIsActive()) {
                    z0(l1Var);
                } else if (androidx.concurrent.futures.b.a(a, this, objD0, vVar)) {
                    return vVar;
                }
            } else {
                Throwable thE = null;
                if (!(objD0 instanceof z1)) {
                    Object objD1 = d0();
                    c0 c0Var = objD1 instanceof c0 ? (c0) objD1 : null;
                    vVar.v(c0Var != null ? c0Var.cause : null);
                    return s2.a;
                }
                q2 list = ((z1) objD0).getList();
                if (list != null) {
                    if (!list.c(vVar, 7)) {
                        boolean zC = list.c(vVar, 3);
                        Object objD2 = d0();
                        if (objD2 instanceof c) {
                            thE = ((c) objD2).e();
                        } else {
                            c0 c0Var2 = objD2 instanceof c0 ? (c0) objD2 : null;
                            if (c0Var2 != null) {
                                thE = c0Var2.cause;
                            }
                        }
                        vVar.v(thE);
                        if (!zC) {
                            return s2.a;
                        }
                    }
                    return vVar;
                }
                Intrinsics.checkNotNull(objD0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                A0((k2) objD0);
            }
        }
    }

    public final u c0() {
        return (u) b.get(this);
    }

    @Override // kotlinx.coroutines.f2
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ void cancel() {
        cancel((CancellationException) null);
    }

    public final Object d0() {
        return a.get(this);
    }

    @Override // kotlinx.coroutines.w
    public final void f(u2 parentJob) throws Throwable {
        H(parentJob);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <R> R fold(R r, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) f2.a.c(this, r, function2);
    }

    protected boolean g0(Throwable exception) {
        return false;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> key) {
        return (E) f2.a.d(this, key);
    }

    @Override // kotlinx.coroutines.f2
    public final CancellationException getCancellationException() {
        Object objD0 = d0();
        if (!(objD0 instanceof c)) {
            if (objD0 instanceof z1) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (objD0 instanceof c0) {
                return H0(this, ((c0) objD0).cause, null, 1, null);
            }
            return new g2(t0.a(this) + " has completed normally", null, this);
        }
        Throwable thE = ((c) objD0).e();
        if (thE != null) {
            CancellationException cancellationExceptionG0 = G0(thE, t0.a(this) + " is cancelling");
            if (cancellationExceptionG0 != null) {
                return cancellationExceptionG0;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    @Override // kotlinx.coroutines.f2
    public final Sequence<f2> getChildren() {
        return SequencesKt.sequence(new f(null));
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object objD0 = d0();
        if (objD0 instanceof z1) {
            throw new IllegalStateException("This job has not completed yet");
        }
        return S(objD0);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final CoroutineContext.Key<?> getKey() {
        return f2.INSTANCE;
    }

    @Override // kotlinx.coroutines.f2
    public final qn0.e getOnJoin() {
        i iVar = i.a;
        Intrinsics.checkNotNull(iVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        return new qn0.f(this, (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(iVar, 3), null, 4, null);
    }

    @Override // kotlinx.coroutines.f2
    public f2 getParent() {
        u uVarC0 = c0();
        if (uVarC0 != null) {
            return uVarC0.getParent();
        }
        return null;
    }

    public void h0(Throwable exception) throws Throwable {
        throw exception;
    }

    protected final void i0(f2 parent) {
        if (parent == null) {
            D0(s2.a);
            return;
        }
        parent.start();
        u uVarAttachChild = parent.attachChild(this);
        D0(uVarAttachChild);
        if (isCompleted()) {
            uVarAttachChild.dispose();
            D0(s2.a);
        }
    }

    @Override // kotlinx.coroutines.f2
    public final i1 invokeOnCompletion(Function1<? super Throwable, Unit> handler) {
        return j0(true, new e2(handler));
    }

    @Override // kotlinx.coroutines.f2
    public boolean isActive() {
        Object objD0 = d0();
        return (objD0 instanceof z1) && ((z1) objD0).getIsActive();
    }

    @Override // kotlinx.coroutines.f2
    public final boolean isCancelled() {
        Object objD0 = d0();
        if (objD0 instanceof c0) {
            return true;
        }
        return (objD0 instanceof c) && ((c) objD0).i();
    }

    @Override // kotlinx.coroutines.f2
    public final boolean isCompleted() {
        return !(d0() instanceof z1);
    }

    public final i1 j0(boolean invokeImmediately, k2 node) {
        boolean z;
        boolean zC;
        node.w(this);
        while (true) {
            Object objD0 = d0();
            z = true;
            if (!(objD0 instanceof l1)) {
                if (!(objD0 instanceof z1)) {
                    z = false;
                    break;
                }
                z1 z1Var = (z1) objD0;
                q2 list = z1Var.getList();
                if (list == null) {
                    Intrinsics.checkNotNull(objD0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    A0((k2) objD0);
                } else {
                    if (node.u()) {
                        c cVar = z1Var instanceof c ? (c) z1Var : null;
                        Throwable thE = cVar != null ? cVar.e() : null;
                        if (thE != null) {
                            if (invokeImmediately) {
                                node.v(thE);
                            }
                            return s2.a;
                        }
                        zC = list.c(node, 5);
                    } else {
                        zC = list.c(node, 1);
                    }
                    if (zC) {
                        break;
                    }
                }
            } else {
                l1 l1Var = (l1) objD0;
                if (!l1Var.getIsActive()) {
                    z0(l1Var);
                } else if (androidx.concurrent.futures.b.a(a, this, objD0, node)) {
                    break;
                }
            }
        }
        if (z) {
            return node;
        }
        if (invokeImmediately) {
            Object objD1 = d0();
            c0 c0Var = objD1 instanceof c0 ? (c0) objD1 : null;
            node.v(c0Var != null ? c0Var.cause : null);
        }
        return s2.a;
    }

    @Override // kotlinx.coroutines.f2
    public final Object join(Continuation<? super Unit> continuation) {
        if (l0()) {
            Object objM0 = m0(continuation);
            return objM0 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM0 : Unit.INSTANCE;
        }
        i2.k(continuation.getContext());
        return Unit.INSTANCE;
    }

    protected boolean k0() {
        return false;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.Key<?> key) {
        return f2.a.e(this, key);
    }

    public final boolean o0(Object proposedUpdate) {
        Object objL0;
        do {
            objL0 = L0(d0(), proposedUpdate);
            if (objL0 == m2.a) {
                return false;
            }
            if (objL0 == m2.b) {
                return true;
            }
        } while (objL0 == m2.c);
        A(objL0);
        return true;
    }

    public final Object p0(Object proposedUpdate) {
        Object objL0;
        do {
            objL0 = L0(d0(), proposedUpdate);
            if (objL0 == m2.a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + proposedUpdate, S(proposedUpdate));
            }
        } while (objL0 == m2.c);
        return objL0;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return f2.a.f(this, coroutineContext);
    }

    public String q0() {
        return t0.a(this);
    }

    @Override // kotlinx.coroutines.f2
    public final boolean start() {
        int iE0;
        do {
            iE0 = E0(d0());
            if (iE0 == 0) {
                return false;
            }
        } while (iE0 != 1);
        return true;
    }

    public String toString() {
        return I0() + '@' + t0.b(this);
    }

    protected void w0(Throwable cause) {
    }

    protected void x0(Object state) {
    }

    protected void y0() {
    }

    @Override // kotlinx.coroutines.f2
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Added since 1.2.0 for binary compatibility with versions <= 1.1.x")
    public /* synthetic */ boolean cancel(Throwable cause) throws Throwable {
        Throwable g2Var;
        if (cause == null || (g2Var = H0(this, cause, null, 1, null)) == null) {
            g2Var = new g2(L(), null, this);
        }
        I(g2Var);
        return true;
    }

    @Override // kotlinx.coroutines.f2
    @Deprecated(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
    public f2 plus(f2 f2Var) {
        return f2.a.g(this, f2Var);
    }

    @Override // kotlinx.coroutines.f2
    public final i1 invokeOnCompletion(boolean onCancelling, boolean invokeImmediately, Function1<? super Throwable, Unit> handler) {
        k2 e2Var;
        if (onCancelling) {
            e2Var = new d2(handler);
        } else {
            e2Var = new e2(handler);
        }
        return j0(invokeImmediately, e2Var);
    }

    @Override // kotlinx.coroutines.f2, kn0.x
    public void cancel(CancellationException cause) throws Throwable {
        if (cause == null) {
            cause = new g2(L(), null, this);
        }
        I(cause);
    }
}
