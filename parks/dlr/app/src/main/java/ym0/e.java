package ym0;

import bn0.b0;
import bn0.c0;
import bn0.d0;
import bn0.s0;
import com.disney.wdpro.dash.dao.f0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.q3;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;
import p000kotlin.time.DurationKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b6\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0003:«\u0001B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\"\b\u0002\u0010\b\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b\f\u0010\rJ6\u0010\u0013\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\u0006*\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJG\u0010 \u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!JG\u0010\"\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010!J\u0017\u0010$\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u0011H\u0003¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u0011H\u0002¢\u0006\u0004\b'\u0010%J\u001b\u0010(\u001a\u00020\u001e*\u00020\u001c2\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b(\u0010)J.\u0010+\u001a\u00028\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b+\u0010,J)\u0010-\u001a\u00020\u0006*\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b-\u0010\u0017J\u001d\u0010.\u001a\u00020\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0002¢\u0006\u0004\b.\u0010/J4\u00101\u001a\b\u0012\u0004\u0012\u00028\u0000002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b1\u0010,J#\u00102\u001a\u00020\u00062\u0012\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u0000000\u0018H\u0002¢\u0006\u0004\b2\u0010/J9\u00103\u001a\u0004\u0018\u00010\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b3\u00104J9\u00105\u001a\u0004\u0018\u00010\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b5\u00104J)\u00106\u001a\u00020\u001e*\u00020\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0006H\u0002¢\u0006\u0004\b8\u00109J-\u0010;\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u0011H\u0002¢\u0006\u0004\b;\u0010<J-\u0010=\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u0011H\u0002¢\u0006\u0004\b=\u0010<J\u0019\u0010?\u001a\u00020\u00062\b\b\u0002\u0010>\u001a\u00020\u0011H\u0002¢\u0006\u0004\b?\u0010@J%\u0010D\u001a\u00020\u00062\n\u0010B\u001a\u0006\u0012\u0002\b\u00030A2\b\u0010C\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\bD\u0010EJ\u001b\u0010F\u001a\u00020\u00062\n\u0010B\u001a\u0006\u0012\u0002\b\u00030AH\u0002¢\u0006\u0004\bF\u0010GJ%\u0010I\u001a\u0004\u0018\u00010\u001c2\b\u0010C\u001a\u0004\u0018\u00010\u001c2\b\u0010H\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\bI\u0010JJ%\u0010K\u001a\u0004\u0018\u00010\u001c2\b\u0010C\u001a\u0004\u0018\u00010\u001c2\b\u0010H\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\bK\u0010JJ\u000f\u0010L\u001a\u00020\u0006H\u0002¢\u0006\u0004\bL\u00109J\u000f\u0010M\u001a\u00020\u0006H\u0002¢\u0006\u0004\bM\u00109J\u000f\u0010N\u001a\u00020\u0006H\u0002¢\u0006\u0004\bN\u00109J\u000f\u0010O\u001a\u00020\u0006H\u0002¢\u0006\u0004\bO\u00109J\u000f\u0010P\u001a\u00020\u0006H\u0002¢\u0006\u0004\bP\u00109J\u001d\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010Q\u001a\u00020\u0011H\u0002¢\u0006\u0004\bR\u0010SJ\u0017\u0010T\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020\u0011H\u0002¢\u0006\u0004\bT\u0010@J\u0015\u0010U\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bU\u0010VJ\u001d\u0010X\u001a\u00020\u00112\f\u0010W\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bX\u0010YJ\u001d\u0010Z\u001a\u00020\u00062\f\u0010W\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bZ\u0010[J%\u0010]\u001a\u00020\u00062\f\u0010W\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\\\u001a\u00020\u0011H\u0002¢\u0006\u0004\b]\u0010^J\u0013\u0010_\u001a\u00020\u0006*\u00020\u0015H\u0002¢\u0006\u0004\b_\u0010`J\u0013\u0010a\u001a\u00020\u0006*\u00020\u0015H\u0002¢\u0006\u0004\ba\u0010`J\u001b\u0010c\u001a\u00020\u0006*\u00020\u00152\u0006\u0010b\u001a\u00020\u001eH\u0002¢\u0006\u0004\bc\u0010dJ\u001f\u0010g\u001a\u00020\u001e2\u0006\u0010e\u001a\u00020\u00112\u0006\u0010f\u001a\u00020\u001eH\u0002¢\u0006\u0004\bg\u0010hJ-\u0010j\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010i\u001a\u00020\u0011H\u0002¢\u0006\u0004\bj\u0010<J-\u0010m\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010k\u001a\u00020\u00112\f\u0010l\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bm\u0010nJ-\u0010o\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010k\u001a\u00020\u00112\f\u0010l\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bo\u0010nJ5\u0010q\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010k\u001a\u00020\u00112\f\u0010l\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010p\u001a\u00020\u0011H\u0002¢\u0006\u0004\bq\u0010rJ%\u0010s\u001a\u00020\u00062\u0006\u0010k\u001a\u00020\u00112\f\u0010l\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bs\u0010tJ\u0017\u0010v\u001a\u00020\u00062\u0006\u0010u\u001a\u00020\u0011H\u0002¢\u0006\u0004\bv\u0010@J\u0017\u0010w\u001a\u00020\u00062\u0006\u0010u\u001a\u00020\u0011H\u0002¢\u0006\u0004\bw\u0010@JG\u0010{\u001a \u0012\u0004\u0012\u00020y\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000000\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020\u00060x*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0007H\u0002¢\u0006\u0004\b{\u0010|J.\u0010\u007f\u001a\u00020\u00062\u0006\u0010}\u001a\u00020y2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u0000002\u0006\u0010~\u001a\u00020zH\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001JO\u0010\u0082\u0001\u001a\u001d\u0012\u0004\u0012\u00020y\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020\u00060\u0081\u0001*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u00072\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001JC\u0010\u0084\u0001\u001a\u001a\u0012\u0004\u0012\u00020y\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020\u00060x*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0007H\u0002¢\u0006\u0005\b\u0084\u0001\u0010|J*\u0010\u0085\u0001\u001a\u00020\u00062\u0006\u0010}\u001a\u00020y2\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010~\u001a\u00020zH\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0080\u0001J\u001a\u0010\u0086\u0001\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0096@¢\u0006\u0005\b\u0086\u0001\u0010\rJ \u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\u0006002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J \u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u0006002\u0006\u0010\u000b\u001a\u00028\u0000H\u0004¢\u0006\u0006\b\u0089\u0001\u0010\u0088\u0001J\u0011\u0010\u008a\u0001\u001a\u00020\u0006H\u0014¢\u0006\u0005\b\u008a\u0001\u00109J\u0011\u0010\u008b\u0001\u001a\u00020\u0006H\u0014¢\u0006\u0005\b\u008b\u0001\u00109J\u0013\u0010\u008c\u0001\u001a\u00028\u0000H\u0096@¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0019\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00028\u000000H\u0096@¢\u0006\u0006\b\u008e\u0001\u0010\u008d\u0001J\u0018\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00028\u000000H\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001a\u0010\u0092\u0001\u001a\u00020\u00062\u0007\u0010\u0091\u0001\u001a\u00020\u0011H\u0004¢\u0006\u0005\b\u0092\u0001\u0010@J\u0019\u0010\u0093\u0001\u001a\u00020\u00062\u0006\u0010i\u001a\u00020\u0011H\u0000¢\u0006\u0005\b\u0093\u0001\u0010@J\u001a\u0010\u0095\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0094\u0001H\u0096\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0011\u0010\u0097\u0001\u001a\u00020\u0006H\u0014¢\u0006\u0005\b\u0097\u0001\u00109J\u001c\u0010\u0098\u0001\u001a\u00020\u001e2\b\u0010}\u001a\u0004\u0018\u00010yH\u0016¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\"\u0010\u009c\u0001\u001a\u00020\u00062\u0010\u0010}\u001a\f\u0018\u00010\u009a\u0001j\u0005\u0018\u0001`\u009b\u0001¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001c\u0010\u009e\u0001\u001a\u00020\u001e2\b\u0010}\u001a\u0004\u0018\u00010yH\u0010¢\u0006\u0006\b\u009e\u0001\u0010\u0099\u0001J%\u0010\u009f\u0001\u001a\u00020\u001e2\b\u0010}\u001a\u0004\u0018\u00010y2\u0007\u0010\u009c\u0001\u001a\u00020\u001eH\u0014¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J:\u0010¤\u0001\u001a\u00020\u00062&\u0010£\u0001\u001a!\u0012\u0017\u0012\u0015\u0018\u00010y¢\u0006\u000e\b¡\u0001\u0012\t\b¢\u0001\u0012\u0004\b\b(}\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u0012\u0010¦\u0001\u001a\u00020\u001eH\u0000¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u0013\u0010©\u0001\u001a\u00030¨\u0001H\u0016¢\u0006\u0006\b©\u0001\u0010ª\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R/\u0010\b\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u00078\u0000X\u0081\u0004¢\u0006\u0007\n\u0005\b:\u0010\u00ad\u0001R\u0098\u0001\u0010´\u0001\u001a|\u0012\u0019\u0012\u0017\u0012\u0002\b\u00030A¢\u0006\u000e\b¡\u0001\u0012\t\b¢\u0001\u0012\u0004\b\b(B\u0012\u0018\u0012\u0016\u0018\u00010\u001c¢\u0006\u000f\b¡\u0001\u0012\n\b¢\u0001\u0012\u0005\b\b(®\u0001\u0012\u0018\u0012\u0016\u0018\u00010\u001c¢\u0006\u000f\b¡\u0001\u0012\n\b¢\u0001\u0012\u0005\b\b(¯\u0001\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020y\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020\u00060\u0081\u0001\u0018\u00010\u0081\u0001j\u0005\u0018\u0001`°\u00018\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\b±\u0001\u0010²\u0001\u0012\u0005\b³\u0001\u00109R\u0017\u0010·\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\b\u001a\u0006\bµ\u0001\u0010¶\u0001R\u0017\u0010¹\u0001\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\b\u001a\u0006\b¸\u0001\u0010§\u0001R\u0017\u0010¼\u0001\u001a\u00020y8BX\u0082\u0004¢\u0006\b\u001a\u0006\bº\u0001\u0010»\u0001R\u001a\u0010¾\u0001\u001a\u00020\u001e*\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b½\u0001\u0010%R\u001a\u0010À\u0001\u001a\u00020\u001e*\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¿\u0001\u0010%R\u0016\u0010\\\u001a\u00020\u00118@X\u0080\u0004¢\u0006\b\u001a\u0006\bÁ\u0001\u0010¶\u0001R\u0017\u0010Ã\u0001\u001a\u00020\u00118@X\u0080\u0004¢\u0006\b\u001a\u0006\bÂ\u0001\u0010¶\u0001R%\u0010È\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000Ä\u00018VX\u0096\u0004¢\u0006\u000f\u0012\u0005\bÇ\u0001\u00109\u001a\u0006\bÅ\u0001\u0010Æ\u0001R+\u0010Ë\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u0000000Ä\u00018VX\u0096\u0004¢\u0006\u000f\u0012\u0005\bÊ\u0001\u00109\u001a\u0006\bÉ\u0001\u0010Æ\u0001R\u0019\u0010Í\u0001\u001a\u0004\u0018\u00010y8DX\u0084\u0004¢\u0006\b\u001a\u0006\bÌ\u0001\u0010»\u0001R\u0017\u0010Ï\u0001\u001a\u00020y8DX\u0084\u0004¢\u0006\b\u001a\u0006\bÎ\u0001\u0010»\u0001R\u0017\u0010Ñ\u0001\u001a\u00020\u001e8TX\u0094\u0004¢\u0006\b\u001a\u0006\bÐ\u0001\u0010§\u0001R\u001e\u0010Ô\u0001\u001a\u00020\u001e8VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bÓ\u0001\u00109\u001a\u0006\bÒ\u0001\u0010§\u0001R\u001d\u0010f\u001a\u00020\u001e8VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bÖ\u0001\u00109\u001a\u0006\bÕ\u0001\u0010§\u0001R\r\u0010Ø\u0001\u001a\u00030×\u00018\u0002X\u0082\u0004R\r\u0010Ù\u0001\u001a\u00030×\u00018\u0002X\u0082\u0004R\r\u0010Ú\u0001\u001a\u00030×\u00018\u0002X\u0082\u0004R\r\u0010Û\u0001\u001a\u00030×\u00018\u0002X\u0082\u0004R\u0019\u0010Ý\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0Ü\u00018\u0002X\u0082\u0004R\u0019\u0010Þ\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0Ü\u00018\u0002X\u0082\u0004R\u0019\u0010ß\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0Ü\u00018\u0002X\u0082\u0004R\u0015\u0010à\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0Ü\u00018\u0002X\u0082\u0004R\u0015\u0010á\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0Ü\u00018\u0002X\u0082\u0004¨\u0006â\u0001"}, d2 = {"Lym0/e;", "E", "Lym0/g;", "", "capacity", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(ILkotlin/jvm/functions/Function1;)V", "element", "P0", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lym0/l;", "segment", "index", "", "s", "j1", "(Lym0/l;ILjava/lang/Object;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/q3;", "W0", "(Lkotlinx/coroutines/q3;Lym0/l;I)V", "Lkotlinx/coroutines/n;", "cont", "Q0", "(Ljava/lang/Object;Lkotlinx/coroutines/n;)V", "", "waiter", "", "closed", "s1", "(Lym0/l;ILjava/lang/Object;JLjava/lang/Object;Z)I", "t1", "curSendersAndCloseStatus", "k1", "(J)Z", "curSenders", "Q", "l1", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "r", "c1", "(Lym0/l;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "V0", "N0", "(Lkotlinx/coroutines/n;)V", "Lym0/k;", "b1", "M0", "q1", "(Lym0/l;IJLjava/lang/Object;)Ljava/lang/Object;", "r1", "m1", "(Ljava/lang/Object;Lym0/l;I)Z", "a0", "()V", "b", "o1", "(Lym0/l;IJ)Z", "p1", "nAttempts", "u0", "(J)V", "Lfn0/k;", "select", "ignoredParam", "d1", "(Lfn0/k;Ljava/lang/Object;)V", "O0", "(Lfn0/k;)V", "selectResult", "X0", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "Y0", "w0", "H0", "G0", "F0", "Y", "sendersCur", "X", "(J)Lym0/l;", "V", "T", "()Lym0/l;", "lastSegment", "E0", "(Lym0/l;)J", "e1", "(Lym0/l;)V", "sendersCounter", "S", "(Lym0/l;J)V", "f1", "(Lkotlinx/coroutines/q3;)V", "g1", "receiver", "h1", "(Lkotlinx/coroutines/q3;Z)V", "sendersAndCloseStatusCur", "isClosedForReceive", "y0", "(JZ)Z", "globalIndex", "x0", "id", "startFrom", "d0", "(JLym0/l;)Lym0/l;", "c0", "currentBufferEndCounter", "b0", "(JLym0/l;J)Lym0/l;", "I0", "(JLym0/l;)V", "value", "v1", "u1", "Lkotlin/reflect/KFunction3;", "", "Lkotlin/coroutines/CoroutineContext;", "P", "(Lkotlin/jvm/functions/Function1;)Lkotlin/reflect/KFunction;", "cause", "context", "J0", "(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", "Lkotlin/Function3;", "M", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Lkotlin/jvm/functions/Function3;", "N", "K0", "p", "e", "(Ljava/lang/Object;)Ljava/lang/Object;", "n1", "S0", "R0", "l", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "g", "()Ljava/lang/Object;", "globalCellIndex", "Z", "w1", "Lym0/i;", "iterator", "()Lym0/i;", "L0", "o", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cancel", "(Ljava/util/concurrent/CancellationException;)V", "R", "U", "(Ljava/lang/Throwable;Z)Z", "Lkotlin/ParameterName;", f0.NAME_PROPERTY, "handler", "d", "(Lkotlin/jvm/functions/Function1;)V", "t0", "()Z", "", "toString", "()Ljava/lang/String;", "a", "I", "Lkotlin/jvm/functions/Function1;", "param", "internalResult", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "c", "Lkotlin/jvm/functions/Function3;", "getOnUndeliveredElementReceiveCancellationConstructor$annotations", "onUndeliveredElementReceiveCancellationConstructor", "f0", "()J", "bufferEndCounter", "D0", "isRendezvousOrUnlimited", "k0", "()Ljava/lang/Throwable;", "receiveException", "B0", "isClosedForSend0", "A0", "isClosedForReceive0", "r0", "n0", "receiversCounter", "Lfn0/g;", "k", "()Lfn0/g;", "getOnReceive$annotations", "onReceive", "f", "getOnReceiveCatching$annotations", "onReceiveCatching", "h0", "closeCause", "o0", "sendException", "C0", "isConflatedDropOldest", "i", "isClosedForSend$annotations", "isClosedForSend", "z0", "isClosedForReceive$annotations", "Lkotlinx/atomicfu/AtomicLong;", "sendersAndCloseStatus", "receivers", "bufferEnd", "completedExpandBuffersAndPauseFlag", "Lkotlinx/atomicfu/AtomicRef;", "sendSegment", "receiveSegment", "bufferEndSegment", "_closeCause", "closeHandler", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBufferedChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannelKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 5 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 6 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n+ 7 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$sendImpl$1\n+ 8 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$receiveImpl$1\n+ 9 InlineList.kt\nkotlinx/coroutines/internal/InlineList\n+ 10 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,3116:1\n270#1,6:3119\n277#1,68:3126\n394#1,18:3217\n241#1:3235\n266#1,10:3236\n277#1,48:3247\n415#1:3295\n331#1,14:3296\n419#1,3:3311\n241#1:3324\n266#1,10:3325\n277#1,68:3336\n241#1:3414\n266#1,10:3415\n277#1,68:3426\n241#1:3498\n266#1,10:3499\n277#1,68:3510\n241#1:3579\n266#1,10:3580\n277#1,68:3591\n906#1,52:3661\n984#1,8:3717\n878#1:3725\n902#1,33:3726\n994#1:3759\n936#1,14:3760\n955#1,3:3775\n999#1,6:3778\n906#1,52:3792\n984#1,8:3848\n878#1:3856\n902#1,33:3857\n994#1:3890\n936#1,14:3891\n955#1,3:3906\n999#1,6:3909\n878#1:3924\n902#1,48:3925\n955#1,3:3974\n878#1:3977\n902#1,48:3978\n955#1,3:4027\n241#1:4039\n266#1,10:4040\n277#1,68:4051\n878#1:4120\n902#1,48:4121\n955#1,3:4170\n1#2:3117\n3099#3:3118\n3099#3:3125\n3099#3:3246\n3099#3:3335\n3099#3:3425\n3099#3:3497\n3099#3:3509\n3099#3:3590\n3099#3:3660\n3099#3:3923\n3099#3:4030\n3099#3:4031\n3113#3:4032\n3113#3:4033\n3112#3:4034\n3112#3:4035\n3112#3:4036\n3113#3:4037\n3112#3:4038\n3099#3:4050\n3100#3:4173\n3099#3:4174\n3099#3:4175\n3099#3:4176\n3100#3:4177\n3099#3:4178\n3100#3:4201\n3099#3:4202\n3099#3:4203\n3100#3:4204\n3099#3:4254\n3100#3:4255\n3100#3:4256\n3100#3:4274\n3100#3:4275\n426#4,9:3194\n435#4,2:3211\n444#4,4:3213\n448#4,8:3314\n426#4,9:3405\n435#4,2:3495\n444#4,4:3713\n448#4,8:3784\n444#4,4:3844\n448#4,8:3915\n204#5:3203\n205#5:3206\n204#5:3207\n205#5:3210\n57#6,2:3204\n57#6,2:3208\n57#6,2:3322\n266#7:3310\n266#7:3404\n266#7:3494\n266#7:3578\n266#7:3659\n266#7:4119\n902#8:3774\n902#8:3905\n902#8:3973\n902#8:4026\n902#8:4169\n33#9,11:4179\n33#9,11:4190\n68#10,3:4205\n42#10,8:4208\n68#10,3:4216\n42#10,8:4219\n42#10,8:4227\n68#10,3:4235\n42#10,8:4238\n42#10,8:4246\n774#11:4257\n865#11,2:4258\n2318#11,14:4260\n774#11:4276\n865#11,2:4277\n2318#11,14:4279\n774#11:4293\n865#11,2:4294\n2318#11,14:4296\n*S KotlinDebug\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel\n*L\n110#1:3119,6\n110#1:3126,68\n151#1:3217,18\n151#1:3235\n151#1:3236,10\n151#1:3247,48\n151#1:3295\n151#1:3296,14\n151#1:3311,3\n191#1:3324\n191#1:3325,10\n191#1:3336,68\n222#1:3414\n222#1:3415,10\n222#1:3426,68\n353#1:3498\n353#1:3499,10\n353#1:3510,68\n411#1:3579\n411#1:3580,10\n411#1:3591,68\n687#1:3661,52\n716#1:3717,8\n716#1:3725\n716#1:3726,33\n716#1:3759\n716#1:3760,14\n716#1:3775,3\n716#1:3778,6\n752#1:3792,52\n768#1:3848,8\n768#1:3856\n768#1:3857,33\n768#1:3890\n768#1:3891,14\n768#1:3906,3\n768#1:3909,6\n801#1:3924\n801#1:3925,48\n801#1:3974,3\n991#1:3977\n991#1:3978,48\n991#1:4027,3\n1484#1:4039\n1484#1:4040,10\n1484#1:4051,68\n1532#1:4120\n1532#1:4121,48\n1532#1:4170,3\n67#1:3118\n110#1:3125\n151#1:3246\n191#1:3335\n222#1:3425\n275#1:3497\n353#1:3509\n411#1:3590\n626#1:3660\n791#1:3923\n1027#1:4030\n1076#1:4031\n1394#1:4032\n1396#1:4033\n1426#1:4034\n1436#1:4035\n1445#1:4036\n1446#1:4037\n1453#1:4038\n1484#1:4050\n1898#1:4173\n1900#1:4174\n1902#1:4175\n1915#1:4176\n1926#1:4177\n1927#1:4178\n2229#1:4201\n2242#1:4202\n2252#1:4203\n2255#1:4204\n2572#1:4254\n2574#1:4255\n2599#1:4256\n2661#1:4274\n2662#1:4275\n131#1:3194,9\n131#1:3211,2\n150#1:3213,4\n150#1:3314,8\n218#1:3405,9\n218#1:3495,2\n715#1:3713,4\n715#1:3784,8\n766#1:3844,4\n766#1:3915,8\n135#1:3203\n135#1:3206\n138#1:3207\n138#1:3210\n135#1:3204,2\n138#1:3208,2\n180#1:3322,2\n151#1:3310\n191#1:3404\n222#1:3494\n353#1:3578\n411#1:3659\n1484#1:4119\n716#1:3774\n768#1:3905\n801#1:3973\n991#1:4026\n1532#1:4169\n2131#1:4179,11\n2186#1:4190,11\n2394#1:4205,3\n2394#1:4208,8\n2449#1:4216,3\n2449#1:4219,8\n2468#1:4227,8\n2498#1:4235,3\n2498#1:4238,8\n2559#1:4246,8\n2608#1:4257\n2608#1:4258,2\n2609#1:4260,14\n2673#1:4276\n2673#1:4277,2\n2674#1:4279,14\n2714#1:4293\n2714#1:4294,2\n2715#1:4296,14\n*E\n"})
public class e<E> implements ym0.g<E> {
    private static final /* synthetic */ AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(e.class, "sendersAndCloseStatus$volatile");
    private static final /* synthetic */ AtomicLongFieldUpdater e = AtomicLongFieldUpdater.newUpdater(e.class, "receivers$volatile");
    private static final /* synthetic */ AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(e.class, "bufferEnd$volatile");
    private static final /* synthetic */ AtomicLongFieldUpdater g = AtomicLongFieldUpdater.newUpdater(e.class, "completedExpandBuffersAndPauseFlag$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "sendSegment$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "receiveSegment$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "bufferEndSegment$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater k = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_closeCause$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater l = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int capacity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @JvmField
    @Nullable
    public final Function1<E, Unit> onUndeliveredElement;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final Function3<fn0.k<?>, Object, Object, Function3<Throwable, Object, CoroutineContext, Unit>> onUndeliveredElementReceiveCancellationConstructor;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\u000e\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005H\u0096B¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u00020\u00102\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u00152\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00028\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u0012R\u0018\u0010 \u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001fR\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\"¨\u0006$"}, d2 = {"Lym0/e$a;", "Lym0/i;", "Lkotlinx/coroutines/q3;", "<init>", "(Lym0/e;)V", "", "g", "()Z", "Lym0/l;", "segment", "", "index", "", "r", "f", "(Lym0/l;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "h", "()V", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbn0/b0;", "a", "(Lbn0/b0;I)V", "next", "()Ljava/lang/Object;", "element", "i", "(Ljava/lang/Object;)Z", "j", "", "Ljava/lang/Object;", "receiveResult", "Lkotlinx/coroutines/p;", "Lkotlinx/coroutines/p;", "continuation", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBufferedChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$BufferedChannelIterator\n+ 2 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$receiveImpl$1\n+ 5 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3116:1\n906#2,52:3117\n984#2,8:3173\n878#2:3181\n902#2,33:3182\n994#2:3215\n936#2,14:3216\n955#2,3:3231\n999#2,6:3234\n444#3,4:3169\n448#3,8:3240\n902#4:3230\n57#5,2:3248\n57#5,2:3251\n1#6:3250\n*S KotlinDebug\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$BufferedChannelIterator\n*L\n1619#1:3117,52\n1657#1:3173,8\n1657#1:3181\n1657#1:3182,33\n1657#1:3215\n1657#1:3216,14\n1657#1:3231,3\n1657#1:3234,6\n1655#1:3169,4\n1655#1:3240,8\n1657#1:3230\n1693#1:3248,2\n1741#1:3251,2\n*E\n"})
    private final class a implements ym0.i<E>, q3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Nullable
        private Object receiveResult = ym0.f.p;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        private kotlinx.coroutines.p<? super Boolean> continuation;

        public a() {
        }

        private final Object f(l<E> lVar, int i, long j, Continuation<? super Boolean> continuation) throws Throwable {
            Boolean boolBoxBoolean;
            Function1<E, Unit> function1;
            l lVar2;
            e<E> eVar = e.this;
            kotlinx.coroutines.p pVarB = kotlinx.coroutines.r.b(IntrinsicsKt.intercepted(continuation));
            try {
                this.continuation = pVarB;
                Object objQ1 = eVar.q1(lVar, i, j, this);
                if (objQ1 == ym0.f.m) {
                    eVar.V0(this, lVar, i);
                } else {
                    Function3 function3M = null;
                    if (objQ1 == ym0.f.o) {
                        if (j < eVar.r0()) {
                            lVar.c();
                        }
                        l lVar3 = (l) e.l0().get(eVar);
                        while (true) {
                            if (eVar.z0()) {
                                h();
                            } else {
                                long andIncrement = e.m0().getAndIncrement(eVar);
                                int i2 = ym0.f.b;
                                long j2 = andIncrement / ((long) i2);
                                int i3 = (int) (andIncrement % ((long) i2));
                                if (lVar3.id != j2) {
                                    l lVarC0 = eVar.c0(j2, lVar3);
                                    if (lVarC0 != null) {
                                        lVar2 = lVarC0;
                                    }
                                } else {
                                    lVar2 = lVar3;
                                }
                                objQ1 = eVar.q1(lVar2, i3, andIncrement, this);
                                l lVar4 = lVar2;
                                if (objQ1 == ym0.f.m) {
                                    eVar.V0(this, lVar4, i3);
                                } else if (objQ1 == ym0.f.o) {
                                    if (andIncrement < eVar.r0()) {
                                        lVar4.c();
                                    }
                                    lVar3 = lVar4;
                                } else {
                                    if (objQ1 == ym0.f.n) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    lVar4.c();
                                    this.receiveResult = objQ1;
                                    this.continuation = null;
                                    boolBoxBoolean = Boxing.boxBoolean(true);
                                    function1 = eVar.onUndeliveredElement;
                                    if (function1 != null) {
                                        function3M = eVar.M(function1, objQ1);
                                    }
                                    pVarB.j(boolBoxBoolean, function3M);
                                }
                            }
                        }
                    } else {
                        lVar.c();
                        this.receiveResult = objQ1;
                        this.continuation = null;
                        boolBoxBoolean = Boxing.boxBoolean(true);
                        function1 = eVar.onUndeliveredElement;
                        if (function1 != null) {
                            function3M = eVar.M(function1, objQ1);
                        }
                        pVarB.j(boolBoxBoolean, function3M);
                    }
                }
                Object objU = pVarB.u();
                if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(continuation);
                }
                return objU;
            } catch (Throwable th) {
                pVarB.M();
                throw th;
            }
        }

        private final boolean g() throws Throwable {
            this.receiveResult = ym0.f.z();
            Throwable thH0 = e.this.h0();
            if (thH0 == null) {
                return false;
            }
            throw d0.a(thH0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void h() {
            kotlinx.coroutines.p<? super Boolean> pVar = this.continuation;
            Intrinsics.checkNotNull(pVar);
            this.continuation = null;
            this.receiveResult = ym0.f.z();
            Throwable thH0 = e.this.h0();
            if (thH0 == null) {
                Result.Companion companion = Result.Companion;
                pVar.resumeWith(Result.constructor-impl(Boolean.FALSE));
            } else {
                Result.Companion companion2 = Result.Companion;
                pVar.resumeWith(Result.constructor-impl(ResultKt.createFailure(thH0)));
            }
        }

        @Override // kotlinx.coroutines.q3
        public void a(@NotNull b0<?> segment, int index) {
            kotlinx.coroutines.p<? super Boolean> pVar = this.continuation;
            if (pVar != null) {
                pVar.a(segment, index);
            }
        }

        @Override // ym0.i
        @Nullable
        public Object b(@NotNull Continuation<? super Boolean> continuation) throws Throwable {
            l<E> lVarC0;
            boolean zG = true;
            if (this.receiveResult == ym0.f.p || this.receiveResult == ym0.f.z()) {
                e<E> eVar = e.this;
                l<E> lVar = (l) e.l0().get(eVar);
                while (!eVar.z0()) {
                    long andIncrement = e.m0().getAndIncrement(eVar);
                    int i = ym0.f.b;
                    long j = andIncrement / ((long) i);
                    int i2 = (int) (andIncrement % ((long) i));
                    if (lVar.id != j) {
                        lVarC0 = eVar.c0(j, lVar);
                        if (lVarC0 == null) {
                            continue;
                        }
                    } else {
                        lVarC0 = lVar;
                    }
                    Object objQ1 = eVar.q1(lVarC0, i2, andIncrement, null);
                    if (objQ1 == ym0.f.m) {
                        throw new IllegalStateException("unreachable");
                    }
                    if (objQ1 == ym0.f.o) {
                        if (andIncrement < eVar.r0()) {
                            lVarC0.c();
                        }
                        lVar = lVarC0;
                    } else {
                        if (objQ1 == ym0.f.n) {
                            return f(lVarC0, i2, andIncrement, continuation);
                        }
                        lVarC0.c();
                        this.receiveResult = objQ1;
                    }
                }
                zG = g();
            }
            return Boxing.boxBoolean(zG);
        }

        public final boolean i(E element) {
            kotlinx.coroutines.p<? super Boolean> pVar = this.continuation;
            Intrinsics.checkNotNull(pVar);
            this.continuation = null;
            this.receiveResult = element;
            Boolean bool = Boolean.TRUE;
            e<E> eVar = e.this;
            Function1<E, Unit> function1 = eVar.onUndeliveredElement;
            return ym0.f.B(pVar, bool, function1 != null ? eVar.M(function1, element) : null);
        }

        public final void j() {
            kotlinx.coroutines.p<? super Boolean> pVar = this.continuation;
            Intrinsics.checkNotNull(pVar);
            this.continuation = null;
            this.receiveResult = ym0.f.z();
            Throwable thH0 = e.this.h0();
            if (thH0 == null) {
                Result.Companion companion = Result.Companion;
                pVar.resumeWith(Result.constructor-impl(Boolean.FALSE));
            } else {
                Result.Companion companion2 = Result.Companion;
                pVar.resumeWith(Result.constructor-impl(ResultKt.createFailure(thH0)));
            }
        }

        @Override // ym0.i
        public E next() throws Throwable {
            E e = (E) this.receiveResult;
            if (e == ym0.f.p) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.receiveResult = ym0.f.p;
            if (e != ym0.f.z()) {
                return e;
            }
            throw d0.a(e.this.k0());
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lym0/e$b;", "Lkotlinx/coroutines/q3;", "Lkotlinx/coroutines/n;", "", "cont", "Lkotlinx/coroutines/n;", "b", "()Lkotlinx/coroutines/n;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class b implements q3 {
        @NotNull
        public final kotlinx.coroutines.n<Boolean> b() {
            throw null;
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class c extends FunctionReferenceImpl implements Function3<Throwable, E, CoroutineContext, Unit> {
        c(Object obj) {
            super(3, obj, e.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        public final void a(Throwable th, E e, CoroutineContext coroutineContext) {
            ((e) ((CallableReference) this).receiver).K0(th, e, coroutineContext);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((Throwable) obj, obj2, (CoroutineContext) obj3);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class d extends FunctionReferenceImpl implements Function3<Throwable, k<? extends E>, CoroutineContext, Unit> {
        d(Object obj) {
            super(3, obj, e.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        public final void a(Throwable th, Object obj, CoroutineContext coroutineContext) {
            ((e) ((CallableReference) this).receiver).J0(th, obj, coroutineContext);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((Throwable) obj, ((k) obj2).getHolder(), (CoroutineContext) obj3);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: ym0.e$e, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class C0160e extends FunctionReferenceImpl implements Function3<e<?>, fn0.k<?>, Object, Unit> {
        public static final C0160e l = new C0160e();

        C0160e() {
            super(3, e.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        public final void a(e<?> eVar, fn0.k<?> kVar, Object obj) {
            eVar.d1(kVar, obj);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((e) obj, (fn0.k) obj2, obj3);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class f extends FunctionReferenceImpl implements Function3<e<?>, Object, Object, Object> {
        public static final f l = new f();

        f() {
            super(3, e.class, "processResultSelectReceive", "processResultSelectReceive(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(e<?> eVar, Object obj, Object obj2) {
            return eVar.X0(obj, obj2);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class g extends FunctionReferenceImpl implements Function3<e<?>, fn0.k<?>, Object, Unit> {
        public static final g l = new g();

        g() {
            super(3, e.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        public final void a(e<?> eVar, fn0.k<?> kVar, Object obj) {
            eVar.d1(kVar, obj);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((e) obj, (fn0.k) obj2, obj3);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class h extends FunctionReferenceImpl implements Function3<e<?>, Object, Object, Object> {
        public static final h l = new h();

        h() {
            super(3, e.class, "processResultSelectReceiveCatching", "processResultSelectReceiveCatching(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(e<?> eVar, Object obj, Object obj2) {
            return eVar.Y0(obj, obj2);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.BufferedChannel", f = "BufferedChannel.kt", i = {}, l = {759}, m = "receiveCatching-JP2dKIU$suspendImpl", n = {}, s = {})
    static final class i<E> extends ContinuationImpl {
        /* synthetic */ Object o;
        final /* synthetic */ e<E> p;
        int q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(e<E> eVar, Continuation<? super i> continuation) {
            super(continuation);
            this.p = eVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            Object objA1 = e.a1(this.p, this);
            return objA1 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA1 : k.b(objA1);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.BufferedChannel", f = "BufferedChannel.kt", i = {0, 0, 0, 0}, l = {3117}, m = "receiveCatchingOnNoWaiterSuspend-GKJJFZk", n = {"this", "segment", "index", "r"}, s = {"L$0", "L$1", "I$0", "J$0"})
    static final class j extends ContinuationImpl {
        Object o;
        Object p;
        int q;
        long r;
        /* synthetic */ Object s;
        final /* synthetic */ e<E> t;
        int u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(e<E> eVar, Continuation<? super j> continuation) {
            super(continuation);
            this.t = eVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            this.s = obj;
            this.u |= Integer.MIN_VALUE;
            Object objB1 = this.t.b1(null, 0, 0L, this);
            return objB1 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB1 : k.b(objB1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(int i2, @Nullable Function1<? super E, Unit> function1) {
        this.capacity = i2;
        this.onUndeliveredElement = function1;
        if (i2 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i2 + ", should be >=0").toString());
        }
        this.bufferEnd$volatile = ym0.f.A(i2);
        this.completedExpandBuffersAndPauseFlag$volatile = f0();
        l lVar = new l(0L, null, this, 3);
        this.sendSegment$volatile = lVar;
        this.receiveSegment$volatile = lVar;
        if (D0()) {
            lVar = ym0.f.a;
            Intrinsics.checkNotNull(lVar, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = lVar;
        this.onUndeliveredElementReceiveCancellationConstructor = function1 != 0 ? new Function3() { // from class: ym0.b
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return e.T0(this.a, (fn0.k) obj, obj2, obj3);
            }
        } : null;
        this._closeCause$volatile = ym0.f.s;
    }

    private final boolean A0(long j2) {
        return y0(j2, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean B0(long j2) {
        return y0(j2, false);
    }

    private final boolean D0() {
        long jF0 = f0();
        return jF0 == 0 || jF0 == Long.MAX_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long E0(l<E> lastSegment) {
        do {
            int i2 = ym0.f.b;
            while (true) {
                i2--;
                if (-1 < i2) {
                    long j2 = (lastSegment.id * ((long) ym0.f.b)) + ((long) i2);
                    if (j2 >= n0()) {
                        while (true) {
                            Object objB = lastSegment.B(i2);
                            if (objB != null && objB != ym0.f.e) {
                                if (objB != ym0.f.d) {
                                    break;
                                }
                                return j2;
                            }
                            if (lastSegment.v(i2, objB, ym0.f.z())) {
                                lastSegment.t();
                                break;
                            }
                        }
                    } else {
                        return -1L;
                    }
                }
            }
            lastSegment = (l) lastSegment.h();
        } while (lastSegment != null);
        return -1L;
    }

    private final void F0() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            if (((int) (j2 >> 60)) != 0) {
                return;
            }
            e<E> eVar = this;
            if (atomicLongFieldUpdater.compareAndSet(eVar, j2, ym0.f.w(1152921504606846975L & j2, 1))) {
                return;
            } else {
                this = eVar;
            }
        }
    }

    private final void G0() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            e<E> eVar = this;
            if (atomicLongFieldUpdater.compareAndSet(eVar, j2, ym0.f.w(1152921504606846975L & j2, 3))) {
                return;
            } else {
                this = eVar;
            }
        }
    }

    private final void H0() {
        long jW;
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            int i2 = (int) (j2 >> 60);
            if (i2 == 0) {
                jW = ym0.f.w(1152921504606846975L & j2, 2);
            } else if (i2 != 1) {
                return;
            } else {
                jW = ym0.f.w(1152921504606846975L & j2, 3);
            }
            e<E> eVar = this;
            if (atomicLongFieldUpdater.compareAndSet(eVar, j2, jW)) {
                return;
            } else {
                this = eVar;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void I0(long id, l<E> startFrom) {
        l<E> lVar;
        l<E> lVar2;
        while (startFrom.id < id && (lVar2 = (l) startFrom.f()) != null) {
            startFrom = lVar2;
        }
        while (true) {
            if (!startFrom.k() || (lVar = (l) startFrom.f()) == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
                while (true) {
                    b0 b0Var = (b0) atomicReferenceFieldUpdater.get(this);
                    if (b0Var.id >= startFrom.id) {
                        return;
                    }
                    if (!startFrom.u()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, b0Var, startFrom)) {
                        if (b0Var.p()) {
                            b0Var.n();
                            return;
                        }
                        return;
                    } else if (startFrom.p()) {
                        startFrom.n();
                    }
                }
            } else {
                startFrom = lVar;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J0(Throwable cause, Object element, CoroutineContext context) {
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        Intrinsics.checkNotNull(function1);
        Object objF = k.f(element);
        Intrinsics.checkNotNull(objF);
        bn0.x.a(function1, objF, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K0(Throwable cause, E element, CoroutineContext context) {
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        Intrinsics.checkNotNull(function1);
        bn0.x.a(function1, element, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Function3<Throwable, Object, CoroutineContext, Unit> M(final Function1<? super E, Unit> function1, final E e2) {
        return new Function3() { // from class: ym0.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return e.O(function1, e2, (Throwable) obj, obj2, (CoroutineContext) obj3);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M0(kotlinx.coroutines.n<? super k<? extends E>> cont) {
        Result.Companion companion = Result.Companion;
        cont.resumeWith(Result.constructor-impl(k.b(k.INSTANCE.a(h0()))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final KFunction<Unit> N(Function1<? super E, Unit> function1) {
        return new c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N0(kotlinx.coroutines.n<? super E> cont) {
        Result.Companion companion = Result.Companion;
        cont.resumeWith(Result.constructor-impl(ResultKt.createFailure(k0())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O(Function1 function1, Object obj, Throwable th, Object obj2, CoroutineContext coroutineContext) {
        bn0.x.a(function1, obj, coroutineContext);
        return Unit.INSTANCE;
    }

    private final void O0(fn0.k<?> select) {
        select.e(ym0.f.z());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final KFunction<Unit> P(Function1<? super E, Unit> function1) {
        return new d(this);
    }

    private final Object P0(E e2, Continuation<? super Unit> continuation) throws Throwable {
        s0 s0VarC;
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.intercepted(continuation), 1);
        pVar.C();
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        if (function1 == null || (s0VarC = bn0.x.c(function1, e2, null, 2, null)) == null) {
            Throwable thO0 = o0();
            Result.Companion companion = Result.Companion;
            pVar.resumeWith(Result.constructor-impl(ResultKt.createFailure(thO0)));
        } else {
            ExceptionsKt.addSuppressed(s0VarC, o0());
            Result.Companion companion2 = Result.Companion;
            pVar.resumeWith(Result.constructor-impl(ResultKt.createFailure(s0VarC)));
        }
        Object objU = pVar.u();
        if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objU == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objU : Unit.INSTANCE;
    }

    private final boolean Q(long curSenders) {
        return curSenders < f0() || curSenders < n0() + ((long) this.capacity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q0(E element, kotlinx.coroutines.n<? super Unit> cont) {
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        if (function1 != null) {
            bn0.x.a(function1, element, cont.getContext());
        }
        Throwable thO0 = o0();
        Result.Companion companion = Result.Companion;
        cont.resumeWith(Result.constructor-impl(ResultKt.createFailure(thO0)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void S(l<E> lastSegment, long sendersCounter) {
        Object objB = bn0.k.b(null, 1, null);
        loop0: while (lastSegment != null) {
            for (int i2 = ym0.f.b - 1; -1 < i2; i2--) {
                if ((lastSegment.id * ((long) ym0.f.b)) + ((long) i2) < sendersCounter) {
                    break loop0;
                }
                while (true) {
                    Object objB2 = lastSegment.B(i2);
                    if (objB2 != null && objB2 != ym0.f.e) {
                        if (!(objB2 instanceof WaiterEB)) {
                            if (!(objB2 instanceof q3)) {
                                break;
                            }
                            if (lastSegment.v(i2, objB2, ym0.f.z())) {
                                objB = bn0.k.c(objB, objB2);
                                lastSegment.C(i2, true);
                                break;
                            }
                        } else {
                            if (lastSegment.v(i2, objB2, ym0.f.z())) {
                                objB = bn0.k.c(objB, ((WaiterEB) objB2).waiter);
                                lastSegment.C(i2, true);
                                break;
                            }
                        }
                    } else {
                        if (lastSegment.v(i2, objB2, ym0.f.z())) {
                            lastSegment.t();
                            break;
                        }
                    }
                }
            }
            lastSegment = (l) lastSegment.h();
        }
        if (objB != null) {
            if (!(objB instanceof ArrayList)) {
                f1((q3) objB);
                return;
            }
            Intrinsics.checkNotNull(objB, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ArrayList arrayList = (ArrayList) objB;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                f1((q3) arrayList.get(size));
            }
        }
    }

    private final l<E> T() {
        Object obj = j.get(this);
        l lVar = (l) h.get(this);
        if (lVar.id > ((l) obj).id) {
            obj = lVar;
        }
        l lVar2 = (l) i.get(this);
        if (lVar2.id > ((l) obj).id) {
            obj = lVar2;
        }
        return (l) bn0.b.b((bn0.c) obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function3 T0(final e eVar, final fn0.k kVar, Object obj, final Object obj2) {
        return new Function3() { // from class: ym0.d
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return e.U0(obj2, eVar, kVar, (Throwable) obj3, obj4, (CoroutineContext) obj5);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U0(Object obj, e eVar, fn0.k kVar, Throwable th, Object obj2, CoroutineContext coroutineContext) {
        if (obj != ym0.f.z()) {
            bn0.x.a(eVar.onUndeliveredElement, obj, kVar.getContext());
        }
        return Unit.INSTANCE;
    }

    private final void V(long sendersCur) {
        e1(X(sendersCur));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V0(q3 q3Var, l<E> lVar, int i2) {
        S0();
        q3Var.a(lVar, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W0(q3 q3Var, l<E> lVar, int i2) {
        q3Var.a(lVar, i2 + ym0.f.b);
    }

    private final l<E> X(long sendersCur) {
        l<E> lVarT = T();
        if (C0()) {
            long jE0 = E0(lVarT);
            if (jE0 != -1) {
                Z(jE0);
            }
        }
        S(lVarT, sendersCur);
        return lVarT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object X0(Object ignoredParam, Object selectResult) throws Throwable {
        if (selectResult != ym0.f.z()) {
            return selectResult;
        }
        throw k0();
    }

    private final void Y() {
        i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object Y0(Object ignoredParam, Object selectResult) {
        return k.b(selectResult == ym0.f.z() ? k.INSTANCE.a(h0()) : k.INSTANCE.c(selectResult));
    }

    static /* synthetic */ <E> Object Z0(e<E> eVar, Continuation<? super E> continuation) throws Throwable {
        l<E> lVar;
        l<E> lVar2 = (l) l0().get(eVar);
        while (!eVar.z0()) {
            long andIncrement = m0().getAndIncrement(eVar);
            int i2 = ym0.f.b;
            long j2 = andIncrement / ((long) i2);
            int i3 = (int) (andIncrement % ((long) i2));
            if (lVar2.id != j2) {
                l<E> lVarC0 = eVar.c0(j2, lVar2);
                if (lVarC0 == null) {
                    continue;
                } else {
                    lVar = lVarC0;
                }
            } else {
                lVar = lVar2;
            }
            e<E> eVar2 = eVar;
            Object objQ1 = eVar2.q1(lVar, i3, andIncrement, null);
            if (objQ1 == ym0.f.m) {
                throw new IllegalStateException("unexpected");
            }
            if (objQ1 != ym0.f.o) {
                if (objQ1 == ym0.f.n) {
                    return eVar2.c1(lVar, i3, andIncrement, continuation);
                }
                lVar.c();
                return objQ1;
            }
            if (andIncrement < eVar2.r0()) {
                lVar.c();
            }
            eVar = eVar2;
            lVar2 = lVar;
        }
        throw d0.a(eVar.k0());
    }

    private final void a0() {
        e<E> eVar;
        if (D0()) {
            return;
        }
        l<E> lVar = (l) j.get(this);
        while (true) {
            long andIncrement = f.getAndIncrement(this);
            int i2 = ym0.f.b;
            long j2 = andIncrement / ((long) i2);
            if (this.r0() <= andIncrement) {
                if (lVar.id < j2 && lVar.f() != 0) {
                    this.I0(j2, lVar);
                }
                v0(this, 0L, 1, null);
                return;
            }
            if (lVar.id != j2) {
                eVar = this;
                l<E> lVarB0 = eVar.b0(j2, lVar, andIncrement);
                if (lVarB0 == null) {
                    continue;
                } else {
                    lVar = lVarB0;
                }
                this = eVar;
            } else {
                eVar = this;
            }
            if (eVar.o1(lVar, (int) (andIncrement % ((long) i2)), andIncrement)) {
                v0(eVar, 0L, 1, null);
                return;
            } else {
                v0(eVar, 0L, 1, null);
                this = eVar;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ <E> Object a1(e<E> eVar, Continuation<? super k<? extends E>> continuation) throws Throwable {
        i iVar;
        l<E> lVar;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i2 = iVar.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iVar.q = i2 - Integer.MIN_VALUE;
            } else {
                iVar = new i(eVar, continuation);
            }
        } else {
            iVar = new i(eVar, continuation);
        }
        i iVar2 = iVar;
        Object obj = iVar2.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = iVar2.q;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((k) obj).getHolder();
        }
        ResultKt.throwOnFailure(obj);
        l<E> lVar2 = (l) l0().get(eVar);
        while (!eVar.z0()) {
            long andIncrement = m0().getAndIncrement(eVar);
            int i4 = ym0.f.b;
            long j2 = andIncrement / ((long) i4);
            int i5 = (int) (andIncrement % ((long) i4));
            if (lVar2.id != j2) {
                l<E> lVarC0 = eVar.c0(j2, lVar2);
                if (lVarC0 == null) {
                    continue;
                } else {
                    lVar = lVarC0;
                }
            } else {
                lVar = lVar2;
            }
            e<E> eVar2 = eVar;
            Object objQ1 = eVar2.q1(lVar, i5, andIncrement, null);
            if (objQ1 == ym0.f.m) {
                throw new IllegalStateException("unexpected");
            }
            if (objQ1 != ym0.f.o) {
                if (objQ1 != ym0.f.n) {
                    lVar.c();
                    return k.INSTANCE.c(objQ1);
                }
                iVar2.q = 1;
                Object objB1 = eVar2.b1(lVar, i5, andIncrement, iVar2);
                return objB1 == coroutine_suspended ? coroutine_suspended : objB1;
            }
            if (andIncrement < eVar2.r0()) {
                lVar.c();
            }
            eVar = eVar2;
            lVar2 = lVar;
        }
        return k.INSTANCE.a(eVar.h0());
    }

    private final l<E> b0(long id, l<E> startFrom, long currentBufferEndCounter) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
        Function2 function2Y = ym0.f.y();
        loop0: while (true) {
            objC = bn0.b.c(startFrom, id, function2Y);
            if (!c0.c(objC)) {
                b0 b0VarB = c0.b(objC);
                while (true) {
                    b0 b0Var = (b0) atomicReferenceFieldUpdater.get(this);
                    if (b0Var.id >= b0VarB.id) {
                        break loop0;
                    }
                    if (!b0VarB.u()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, b0Var, b0VarB)) {
                        if (!b0Var.p()) {
                            break loop0;
                        }
                        b0Var.n();
                        break loop0;
                    }
                    if (b0VarB.p()) {
                        b0VarB.n();
                    }
                }
            } else {
                break;
            }
        }
        if (c0.c(objC)) {
            Y();
            I0(id, startFrom);
            v0(this, 0L, 1, null);
            return null;
        }
        l<E> lVar = (l) c0.b(objC);
        if (lVar.id <= id) {
            return lVar;
        }
        long j2 = lVar.id;
        int i2 = ym0.f.b;
        if (f.compareAndSet(this, currentBufferEndCounter + 1, j2 * ((long) i2))) {
            u0((lVar.id * ((long) i2)) - currentBufferEndCounter);
        } else {
            v0(this, 0L, 1, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object b1(l<E> lVar, int i2, long j2, Continuation<? super k<? extends E>> continuation) throws Throwable {
        j jVar;
        k kVarB;
        l lVar2;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i3 = jVar.u;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                jVar.u = i3 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, continuation);
            }
        } else {
            jVar = new j(this, continuation);
        }
        Object objU = jVar.s;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = jVar.u;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objU);
            jVar.o = this;
            jVar.p = lVar;
            jVar.q = i2;
            jVar.r = j2;
            jVar.u = 1;
            kotlinx.coroutines.p pVarB = kotlinx.coroutines.r.b(IntrinsicsKt.intercepted(jVar));
            try {
                Intrinsics.checkNotNull(pVarB, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlinx.coroutines.channels.ChannelResult<E of kotlinx.coroutines.channels.BufferedChannel>>");
                w wVar = new w(pVarB);
                Object objQ1 = q1(lVar, i2, j2, wVar);
                if (objQ1 == ym0.f.m) {
                    V0(wVar, lVar, i2);
                } else {
                    KFunction kFunctionP = null;
                    if (objQ1 == ym0.f.o) {
                        if (j2 < r0()) {
                            lVar.c();
                        }
                        l lVar3 = (l) l0().get(this);
                        while (true) {
                            if (z0()) {
                                M0(pVarB);
                            } else {
                                long andIncrement = m0().getAndIncrement(this);
                                int i5 = ym0.f.b;
                                long j3 = andIncrement / ((long) i5);
                                int i6 = (int) (andIncrement % ((long) i5));
                                if (lVar3.id != j3) {
                                    l lVarC0 = c0(j3, lVar3);
                                    if (lVarC0 != null) {
                                        lVar2 = lVarC0;
                                    }
                                } else {
                                    lVar2 = lVar3;
                                }
                                Object objQ2 = q1(lVar2, i6, andIncrement, wVar);
                                l lVar4 = lVar2;
                                if (objQ2 == ym0.f.m) {
                                    V0(wVar, lVar4, i6);
                                } else if (objQ2 == ym0.f.o) {
                                    if (andIncrement < r0()) {
                                        lVar4.c();
                                    }
                                    lVar3 = lVar4;
                                } else {
                                    if (objQ2 == ym0.f.n) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    lVar4.c();
                                    kVarB = k.b(k.INSTANCE.c(objQ2));
                                    Function1<E, Unit> function1 = this.onUndeliveredElement;
                                    if (function1 != null) {
                                        kFunctionP = P(function1);
                                    }
                                }
                            }
                        }
                    } else {
                        lVar.c();
                        kVarB = k.b(k.INSTANCE.c(objQ1));
                        Function1<E, Unit> function2 = this.onUndeliveredElement;
                        if (function2 != null) {
                            kFunctionP = P(function2);
                        }
                    }
                    pVarB.j(kVarB, (Function3) kFunctionP);
                }
                objU = pVarB.u();
                if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(jVar);
                }
                if (objU == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Throwable th) {
                pVarB.M();
                throw th;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objU);
        }
        return ((k) objU).getHolder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final l<E> c0(long id, l<E> startFrom) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
        Function2 function2Y = ym0.f.y();
        loop0: while (true) {
            objC = bn0.b.c(startFrom, id, function2Y);
            if (!c0.c(objC)) {
                b0 b0VarB = c0.b(objC);
                while (true) {
                    b0 b0Var = (b0) atomicReferenceFieldUpdater.get(this);
                    if (b0Var.id >= b0VarB.id) {
                        break loop0;
                    }
                    if (!b0VarB.u()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, b0Var, b0VarB)) {
                        if (!b0Var.p()) {
                            break loop0;
                        }
                        b0Var.n();
                        break loop0;
                    }
                    if (b0VarB.p()) {
                        b0VarB.n();
                    }
                }
            } else {
                break;
            }
        }
        if (c0.c(objC)) {
            Y();
            if (startFrom.id * ((long) ym0.f.b) < r0()) {
                startFrom.c();
            }
            return null;
        }
        l<E> lVar = (l) c0.b(objC);
        if (!D0() && id <= f0() / ((long) ym0.f.b)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = j;
            while (true) {
                b0 b0Var2 = (b0) atomicReferenceFieldUpdater2.get(this);
                if (b0Var2.id >= lVar.id || !lVar.u()) {
                    break;
                }
                if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater2, this, b0Var2, lVar)) {
                    if (!b0Var2.p()) {
                        break;
                    }
                    b0Var2.n();
                    break;
                }
                if (lVar.p()) {
                    lVar.n();
                }
            }
        }
        long j2 = lVar.id;
        if (j2 <= id) {
            return lVar;
        }
        int i2 = ym0.f.b;
        u1(j2 * ((long) i2));
        if (lVar.id * ((long) i2) < r0()) {
            lVar.c();
        }
        return null;
    }

    private final Object c1(l<E> lVar, int i2, long j2, Continuation<? super E> continuation) throws Throwable {
        l lVar2;
        KFunction kFunctionB = kotlinx.coroutines.r.b(IntrinsicsKt.intercepted(continuation));
        try {
            Object objQ1 = q1(lVar, i2, j2, kFunctionB);
            if (objQ1 != ym0.f.m) {
                KFunction kFunctionN = null;
                if (objQ1 == ym0.f.o) {
                    if (j2 < r0()) {
                        lVar.c();
                    }
                    l lVar3 = (l) l0().get(this);
                    while (true) {
                        if (z0()) {
                            N0(kFunctionB);
                            break;
                        }
                        long andIncrement = m0().getAndIncrement(this);
                        int i3 = ym0.f.b;
                        long j3 = andIncrement / ((long) i3);
                        int i4 = (int) (andIncrement % ((long) i3));
                        if (lVar3.id != j3) {
                            l lVarC0 = c0(j3, lVar3);
                            if (lVarC0 != null) {
                                lVar2 = lVarC0;
                            }
                        } else {
                            lVar2 = lVar3;
                        }
                        objQ1 = q1(lVar2, i4, andIncrement, kFunctionB);
                        l lVar4 = lVar2;
                        if (objQ1 == ym0.f.m) {
                            kFunctionN = kFunctionB != null ? kFunctionB : null;
                            if (kFunctionN == null) {
                                break;
                            }
                            V0(kFunctionN, lVar4, i4);
                            break;
                        }
                        if (objQ1 == ym0.f.o) {
                            if (andIncrement < r0()) {
                                lVar4.c();
                            }
                            lVar3 = lVar4;
                        } else {
                            if (objQ1 == ym0.f.n) {
                                throw new IllegalStateException("unexpected");
                            }
                            lVar4.c();
                            Function1<E, Unit> function1 = this.onUndeliveredElement;
                            if (function1 != null) {
                                kFunctionN = N(function1);
                            }
                        }
                    }
                } else {
                    lVar.c();
                    Function1<E, Unit> function2 = this.onUndeliveredElement;
                    if (function2 != null) {
                        kFunctionN = N(function2);
                    }
                }
                kFunctionB.j(objQ1, (Function3) kFunctionN);
                break;
            }
            V0(kFunctionB, lVar, i2);
            Object objU = kFunctionB.u();
            if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objU;
        } catch (Throwable th) {
            kFunctionB.M();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final l<E> d0(long id, l<E> startFrom) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        Function2 function2Y = ym0.f.y();
        loop0: while (true) {
            objC = bn0.b.c(startFrom, id, function2Y);
            if (!c0.c(objC)) {
                b0 b0VarB = c0.b(objC);
                while (true) {
                    b0 b0Var = (b0) atomicReferenceFieldUpdater.get(this);
                    if (b0Var.id >= b0VarB.id) {
                        break loop0;
                    }
                    if (!b0VarB.u()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, b0Var, b0VarB)) {
                        if (!b0Var.p()) {
                            break loop0;
                        }
                        b0Var.n();
                        break loop0;
                    }
                    if (b0VarB.p()) {
                        b0VarB.n();
                    }
                }
            } else {
                break;
            }
        }
        if (c0.c(objC)) {
            Y();
            if (startFrom.id * ((long) ym0.f.b) < n0()) {
                startFrom.c();
            }
            return null;
        }
        l<E> lVar = (l) c0.b(objC);
        long j2 = lVar.id;
        if (j2 <= id) {
            return lVar;
        }
        int i2 = ym0.f.b;
        v1(j2 * ((long) i2));
        if (lVar.id * ((long) i2) < n0()) {
            lVar.c();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d1(fn0.k<?> select, Object ignoredParam) {
        l lVar;
        l lVar2 = (l) l0().get(this);
        while (!this.z0()) {
            long andIncrement = m0().getAndIncrement(this);
            int i2 = ym0.f.b;
            long j2 = andIncrement / ((long) i2);
            int i3 = (int) (andIncrement % ((long) i2));
            if (lVar2.id != j2) {
                l lVarC0 = this.c0(j2, lVar2);
                if (lVarC0 == null) {
                    continue;
                } else {
                    lVar = lVarC0;
                }
            } else {
                lVar = lVar2;
            }
            e<E> eVar = this;
            fn0.k<?> kVar = select;
            Object objQ1 = eVar.q1(lVar, i3, andIncrement, kVar);
            lVar2 = lVar;
            if (objQ1 == ym0.f.m) {
                q3 q3Var = kVar instanceof q3 ? (q3) kVar : null;
                if (q3Var != null) {
                    eVar.V0(q3Var, lVar2, i3);
                    return;
                }
                return;
            }
            if (objQ1 != ym0.f.o) {
                if (objQ1 == ym0.f.n) {
                    throw new IllegalStateException("unexpected");
                }
                lVar2.c();
                kVar.e(objQ1);
                return;
            }
            if (andIncrement < eVar.r0()) {
                lVar2.c();
            }
            this = eVar;
            select = kVar;
        }
        this.O0(select);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e1(l<E> lastSegment) {
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        s0 s0VarB = null;
        Object objB = bn0.k.b(null, 1, null);
        loop0: do {
            for (int i2 = ym0.f.b - 1; -1 < i2; i2--) {
                long j2 = (lastSegment.id * ((long) ym0.f.b)) + ((long) i2);
                while (true) {
                    Object objB2 = lastSegment.B(i2);
                    if (objB2 == ym0.f.i) {
                        break loop0;
                    }
                    if (objB2 != ym0.f.d) {
                        if (objB2 != ym0.f.e && objB2 != null) {
                            if (!(objB2 instanceof q3) && !(objB2 instanceof WaiterEB)) {
                                if (objB2 != ym0.f.g && objB2 != ym0.f.f) {
                                    if (objB2 != ym0.f.g) {
                                        break;
                                    }
                                } else {
                                    break loop0;
                                }
                            } else {
                                if (j2 < n0()) {
                                    break loop0;
                                }
                                q3 q3Var = objB2 instanceof WaiterEB ? ((WaiterEB) objB2).waiter : (q3) objB2;
                                if (lastSegment.v(i2, objB2, ym0.f.z())) {
                                    if (function1 != null) {
                                        s0VarB = bn0.x.b(function1, lastSegment.A(i2), s0VarB);
                                    }
                                    objB = bn0.k.c(objB, q3Var);
                                    lastSegment.w(i2);
                                    lastSegment.t();
                                    break;
                                }
                            }
                        } else {
                            if (lastSegment.v(i2, objB2, ym0.f.z())) {
                                lastSegment.t();
                                break;
                            }
                        }
                    } else {
                        if (j2 < n0()) {
                            break loop0;
                        }
                        if (lastSegment.v(i2, objB2, ym0.f.z())) {
                            if (function1 != null) {
                                s0VarB = bn0.x.b(function1, lastSegment.A(i2), s0VarB);
                            }
                            lastSegment.w(i2);
                            lastSegment.t();
                            break;
                        }
                    }
                }
            }
            lastSegment = (l) lastSegment.h();
        } while (lastSegment != null);
        if (objB != null) {
            if (objB instanceof ArrayList) {
                Intrinsics.checkNotNull(objB, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
                ArrayList arrayList = (ArrayList) objB;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    g1((q3) arrayList.get(size));
                }
            } else {
                g1((q3) objB);
            }
        }
        if (s0VarB != null) {
            throw s0VarB;
        }
    }

    private final long f0() {
        return f.get(this);
    }

    private final void f1(q3 q3Var) {
        h1(q3Var, true);
    }

    private final void g1(q3 q3Var) {
        h1(q3Var, false);
    }

    private final void h1(q3 q3Var, boolean z) {
        if (q3Var instanceof b) {
            kotlinx.coroutines.n<Boolean> nVarB = ((b) q3Var).b();
            Result.Companion companion = Result.Companion;
            nVarB.resumeWith(Result.constructor-impl(Boolean.FALSE));
            return;
        }
        if (q3Var instanceof kotlinx.coroutines.n) {
            Continuation continuation = (Continuation) q3Var;
            Result.Companion companion2 = Result.Companion;
            continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(z ? k0() : o0())));
        } else if (q3Var instanceof w) {
            kotlinx.coroutines.p<k<? extends E>> pVar = ((w) q3Var).cont;
            Result.Companion companion3 = Result.Companion;
            pVar.resumeWith(Result.constructor-impl(k.b(k.INSTANCE.a(h0()))));
        } else if (q3Var instanceof a) {
            ((a) q3Var).j();
        } else {
            if (q3Var instanceof fn0.k) {
                ((fn0.k) q3Var).g(this, ym0.f.z());
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + q3Var).toString());
        }
    }

    static /* synthetic */ <E> Object i1(e<E> eVar, E e2, Continuation<? super Unit> continuation) throws Throwable {
        l<E> lVar;
        l<E> lVar2 = (l) p0().get(eVar);
        while (true) {
            long andIncrement = q0().getAndIncrement(eVar);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zB0 = eVar.B0(andIncrement);
            int i2 = ym0.f.b;
            long j3 = j2 / ((long) i2);
            int i3 = (int) (j2 % ((long) i2));
            if (lVar2.id != j3) {
                l<E> lVarD0 = eVar.d0(j3, lVar2);
                if (lVarD0 != null) {
                    lVar = lVarD0;
                } else if (zB0) {
                    Object objP0 = eVar.P0(e2, continuation);
                    if (objP0 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    return objP0;
                }
            } else {
                lVar = lVar2;
            }
            e<E> eVar2 = eVar;
            E e3 = e2;
            int iS1 = eVar2.s1(lVar, i3, e3, j2, null, zB0);
            if (iS1 == 0) {
                lVar.c();
                break;
            }
            if (iS1 != 1) {
                if (iS1 == 2) {
                    if (!zB0) {
                        break;
                    }
                    lVar.t();
                    Object objP1 = eVar2.P0(e3, continuation);
                    if (objP1 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    return objP1;
                }
                if (iS1 == 3) {
                    Object objJ1 = eVar2.j1(lVar, i3, e3, j2, continuation);
                    if (objJ1 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    return objJ1;
                }
                if (iS1 == 4) {
                    if (j2 < eVar2.n0()) {
                        lVar.c();
                    }
                    Object objP2 = eVar2.P0(e3, continuation);
                    if (objP2 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    return objP2;
                }
                if (iS1 == 5) {
                    lVar.c();
                }
                eVar = eVar2;
                lVar2 = lVar;
                e2 = e3;
            } else {
                break;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x00fa  */
    private final Object j1(l<E> lVar, int i2, E e2, long j2, Continuation<? super Unit> continuation) throws Throwable {
        Unit unit;
        Object objU;
        kotlinx.coroutines.p pVarB = kotlinx.coroutines.r.b(IntrinsicsKt.intercepted(continuation));
        try {
            int iS1 = s1(lVar, i2, e2, j2, pVarB, false);
            if (iS1 == 0) {
                lVar.c();
                Result.Companion companion = Result.Companion;
                unit = Unit.INSTANCE;
            } else {
                if (iS1 != 1) {
                    if (iS1 != 2) {
                        if (iS1 != 4) {
                            if (iS1 != 5) {
                                throw new IllegalStateException("unexpected");
                            }
                            lVar.c();
                            l lVar2 = (l) p0().get(this);
                            while (true) {
                                long andIncrement = q0().getAndIncrement(this);
                                long j3 = 1152921504606846975L & andIncrement;
                                boolean zB0 = B0(andIncrement);
                                int i3 = ym0.f.b;
                                long j4 = j3 / ((long) i3);
                                int i4 = (int) (j3 % ((long) i3));
                                if (lVar2.id != j4) {
                                    l lVarD0 = d0(j4, lVar2);
                                    if (lVarD0 != null) {
                                        lVar2 = lVarD0;
                                    } else if (zB0) {
                                    }
                                }
                                int iS2 = s1(lVar2, i4, e2, j3, pVarB, zB0);
                                if (iS2 == 0) {
                                    lVar2.c();
                                    Result.Companion companion2 = Result.Companion;
                                    unit = Unit.INSTANCE;
                                } else if (iS2 == 1) {
                                    Result.Companion companion3 = Result.Companion;
                                    unit = Unit.INSTANCE;
                                } else if (iS2 == 2) {
                                    if (!zB0) {
                                        kotlinx.coroutines.p pVar = pVarB != null ? pVarB : null;
                                        if (pVar == null) {
                                            break;
                                        }
                                        W0(pVar, lVar2, i4);
                                        break;
                                    }
                                    lVar2.t();
                                } else {
                                    if (iS2 == 3) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    if (iS2 != 4) {
                                        if (iS2 == 5) {
                                            lVar2.c();
                                        }
                                    } else if (j3 < n0()) {
                                        lVar2.c();
                                    }
                                }
                            }
                        } else if (j2 < n0()) {
                            lVar.c();
                        }
                        Q0(e2, pVarB);
                        break;
                    } else {
                        W0(pVarB, lVar, i2);
                    }
                    objU = pVarB.u();
                    if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(continuation);
                    }
                    if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objU;
                    }
                    return Unit.INSTANCE;
                }
                Result.Companion companion4 = Result.Companion;
                unit = Unit.INSTANCE;
            }
            pVarB.resumeWith(Result.constructor-impl(unit));
            objU = pVarB.u();
            if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objU;
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            pVarB.M();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Throwable k0() {
        Throwable thH0 = h0();
        return thH0 == null ? new p("Channel was closed") : thH0;
    }

    private final boolean k1(long curSendersAndCloseStatus) {
        if (B0(curSendersAndCloseStatus)) {
            return false;
        }
        return !Q(curSendersAndCloseStatus & 1152921504606846975L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater l0() {
        return i;
    }

    private final boolean l1(Object obj, E e2) {
        if (obj instanceof fn0.k) {
            return ((fn0.k) obj).g(this, e2);
        }
        if (obj instanceof w) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            kotlinx.coroutines.p<k<? extends E>> pVar = ((w) obj).cont;
            k kVarB = k.b(k.INSTANCE.c(e2));
            Function1<E, Unit> function1 = this.onUndeliveredElement;
            return ym0.f.B(pVar, kVarB, (Function3) (function1 != null ? P(function1) : null));
        }
        if (obj instanceof a) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((a) obj).i(e2);
        }
        if (obj instanceof kotlinx.coroutines.n) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            kotlinx.coroutines.n nVar = (kotlinx.coroutines.n) obj;
            Function1<E, Unit> function2 = this.onUndeliveredElement;
            return ym0.f.B(nVar, e2, (Function3) (function2 != null ? N(function2) : null));
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater m0() {
        return e;
    }

    private final boolean m1(Object obj, l<E> lVar, int i2) {
        if (obj instanceof kotlinx.coroutines.n) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return ym0.f.C((kotlinx.coroutines.n) obj, Unit.INSTANCE, null, 2, null);
        }
        if (obj instanceof fn0.k) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            fn0.m mVarX = ((fn0.j) obj).x(this, Unit.INSTANCE);
            if (mVarX == fn0.m.REREGISTER) {
                lVar.w(i2);
            }
            return mVarX == fn0.m.SUCCESSFUL;
        }
        if (obj instanceof b) {
            return ym0.f.C(((b) obj).b(), Boolean.TRUE, null, 2, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    private final boolean o1(l<E> segment, int index, long b2) {
        Object objB = segment.B(index);
        if (!(objB instanceof q3) || b2 < e.get(this) || !segment.v(index, objB, ym0.f.g)) {
            return p1(segment, index, b2);
        }
        if (m1(objB, segment, index)) {
            segment.F(index, ym0.f.d);
            return true;
        }
        segment.F(index, ym0.f.j);
        segment.C(index, false);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater p0() {
        return h;
    }

    private final boolean p1(l<E> segment, int index, long b2) {
        while (true) {
            Object objB = segment.B(index);
            if (objB instanceof q3) {
                if (b2 < e.get(this)) {
                    if (segment.v(index, objB, new WaiterEB((q3) objB))) {
                        return true;
                    }
                } else if (segment.v(index, objB, ym0.f.g)) {
                    if (m1(objB, segment, index)) {
                        segment.F(index, ym0.f.d);
                        return true;
                    }
                    segment.F(index, ym0.f.j);
                    segment.C(index, false);
                    return false;
                }
            } else {
                if (objB == ym0.f.j) {
                    return false;
                }
                if (objB == null) {
                    if (segment.v(index, objB, ym0.f.e)) {
                        return true;
                    }
                } else {
                    if (objB == ym0.f.d || objB == ym0.f.h || objB == ym0.f.i || objB == ym0.f.k || objB == ym0.f.z()) {
                        return true;
                    }
                    if (objB != ym0.f.f) {
                        throw new IllegalStateException(("Unexpected cell state: " + objB).toString());
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater q0() {
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object q1(l<E> segment, int index, long r, Object waiter) {
        Object objB = segment.B(index);
        if (objB == null) {
            if (r >= (d.get(this) & 1152921504606846975L)) {
                if (waiter == null) {
                    return ym0.f.n;
                }
                if (segment.v(index, objB, waiter)) {
                    a0();
                    return ym0.f.m;
                }
            }
        } else if (objB == ym0.f.d && segment.v(index, objB, ym0.f.i)) {
            a0();
            return segment.D(index);
        }
        return r1(segment, index, r, waiter);
    }

    private final Object r1(l<E> segment, int index, long r, Object waiter) {
        while (true) {
            Object objB = segment.B(index);
            if (objB == null || objB == ym0.f.e) {
                if (r < (d.get(this) & 1152921504606846975L)) {
                    if (segment.v(index, objB, ym0.f.h)) {
                        a0();
                        return ym0.f.o;
                    }
                } else {
                    if (waiter == null) {
                        return ym0.f.n;
                    }
                    if (segment.v(index, objB, waiter)) {
                        a0();
                        return ym0.f.m;
                    }
                }
            } else {
                if (objB != ym0.f.d) {
                    if (objB != ym0.f.j && objB != ym0.f.h) {
                        if (objB == ym0.f.z()) {
                            a0();
                            return ym0.f.o;
                        }
                        if (objB != ym0.f.g && segment.v(index, objB, ym0.f.f)) {
                            boolean z = objB instanceof WaiterEB;
                            if (z) {
                                objB = ((WaiterEB) objB).waiter;
                            }
                            if (m1(objB, segment, index)) {
                                segment.F(index, ym0.f.i);
                                a0();
                                return segment.D(index);
                            }
                            segment.F(index, ym0.f.j);
                            segment.C(index, false);
                            if (z) {
                                a0();
                            }
                            return ym0.f.o;
                        }
                    }
                    return ym0.f.o;
                }
                if (segment.v(index, objB, ym0.f.i)) {
                    a0();
                    return segment.D(index);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int s1(l<E> segment, int index, E element, long s, Object waiter, boolean closed) {
        segment.G(index, element);
        if (closed) {
            return t1(segment, index, element, s, waiter, closed);
        }
        Object objB = segment.B(index);
        if (objB == null) {
            if (Q(s)) {
                if (segment.v(index, null, ym0.f.d)) {
                    return 1;
                }
            } else {
                if (waiter == null) {
                    return 3;
                }
                if (segment.v(index, null, waiter)) {
                    return 2;
                }
            }
        } else if (objB instanceof q3) {
            segment.w(index);
            if (l1(objB, element)) {
                segment.F(index, ym0.f.i);
                R0();
                return 0;
            }
            if (segment.x(index, ym0.f.k) == ym0.f.k) {
                return 5;
            }
            segment.C(index, true);
            return 5;
        }
        return t1(segment, index, element, s, waiter, closed);
    }

    private final int t1(l<E> segment, int index, E element, long s, Object waiter, boolean closed) {
        while (true) {
            Object objB = segment.B(index);
            if (objB == null) {
                if (!Q(s) || closed) {
                    if (closed) {
                        if (segment.v(index, null, ym0.f.j)) {
                            segment.C(index, false);
                            return 4;
                        }
                    } else {
                        if (waiter == null) {
                            return 3;
                        }
                        if (segment.v(index, null, waiter)) {
                            return 2;
                        }
                    }
                } else if (segment.v(index, null, ym0.f.d)) {
                    return 1;
                }
            } else {
                if (objB != ym0.f.e) {
                    if (objB == ym0.f.k) {
                        segment.w(index);
                        return 5;
                    }
                    if (objB == ym0.f.h) {
                        segment.w(index);
                        return 5;
                    }
                    if (objB == ym0.f.z()) {
                        segment.w(index);
                        Y();
                        return 4;
                    }
                    segment.w(index);
                    if (objB instanceof WaiterEB) {
                        objB = ((WaiterEB) objB).waiter;
                    }
                    if (l1(objB, element)) {
                        segment.F(index, ym0.f.i);
                        R0();
                        return 0;
                    }
                    if (segment.x(index, ym0.f.k) != ym0.f.k) {
                        segment.C(index, true);
                    }
                    return 5;
                }
                if (segment.v(index, objB, ym0.f.d)) {
                    return 1;
                }
            }
        }
    }

    private final void u0(long nAttempts) {
        if ((g.addAndGet(this, nAttempts) & 4611686018427387904L) != 0) {
            while ((g.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    private final void u1(long value) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = e;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            if (j2 >= value) {
                return;
            }
            e<E> eVar = this;
            long j3 = value;
            if (e.compareAndSet(eVar, j2, j3)) {
                return;
            }
            this = eVar;
            value = j3;
        }
    }

    static /* synthetic */ void v0(e eVar, long j2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i2 & 1) != 0) {
            j2 = 1;
        }
        eVar.u0(j2);
    }

    private final void v1(long value) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            long j3 = 1152921504606846975L & j2;
            if (j3 >= value) {
                return;
            }
            e<E> eVar = this;
            if (d.compareAndSet(eVar, j2, ym0.f.w(j3, (int) (j2 >> 60)))) {
                return;
            } else {
                this = eVar;
            }
        }
    }

    private final void w0() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj, obj == null ? ym0.f.q : ym0.f.r));
        if (obj == null) {
            return;
        }
        ((Function1) obj).invoke(h0());
    }

    private final boolean x0(l<E> segment, int index, long globalIndex) {
        Object objB;
        do {
            objB = segment.B(index);
            if (objB != null && objB != ym0.f.e) {
                if (objB == ym0.f.d) {
                    return true;
                }
                if (objB == ym0.f.j || objB == ym0.f.z() || objB == ym0.f.i || objB == ym0.f.h) {
                    return false;
                }
                if (objB == ym0.f.g) {
                    return true;
                }
                return objB != ym0.f.f && globalIndex == n0();
            }
        } while (!segment.v(index, objB, ym0.f.h));
        a0();
        return false;
    }

    private final boolean y0(long sendersAndCloseStatusCur, boolean isClosedForReceive) {
        int i2 = (int) (sendersAndCloseStatusCur >> 60);
        if (i2 == 0 || i2 == 1) {
            return false;
        }
        if (i2 == 2) {
            X(sendersAndCloseStatusCur & 1152921504606846975L);
            return (isClosedForReceive && t0()) ? false : true;
        }
        if (i2 == 3) {
            V(sendersAndCloseStatusCur & 1152921504606846975L);
            return true;
        }
        throw new IllegalStateException(("unexpected close status: " + i2).toString());
    }

    protected boolean C0() {
        return false;
    }

    protected void L0() {
    }

    public boolean R(@Nullable Throwable cause) {
        if (cause == null) {
            cause = new CancellationException("Channel was cancelled");
        }
        return U(cause, true);
    }

    protected void R0() {
    }

    protected void S0() {
    }

    protected boolean U(@Nullable Throwable cause, boolean cancel) {
        if (cancel) {
            F0();
        }
        boolean zA = androidx.concurrent.futures.b.a(k, this, ym0.f.s, cause);
        if (cancel) {
            G0();
        } else {
            H0();
        }
        Y();
        L0();
        if (zA) {
            w0();
        }
        return zA;
    }

    protected final void Z(long globalCellIndex) {
        l<E> lVar;
        s0 s0VarC;
        l<E> lVar2 = (l) i.get(this);
        while (true) {
            long j2 = e.get(this);
            if (globalCellIndex < Math.max(((long) this.capacity) + j2, this.f0())) {
                return;
            }
            e<E> eVar = this;
            this = eVar;
            if (e.compareAndSet(eVar, j2, 1 + j2)) {
                int i2 = ym0.f.b;
                long j3 = j2 / ((long) i2);
                int i3 = (int) (j2 % ((long) i2));
                if (lVar2.id != j3) {
                    l<E> lVarC0 = this.c0(j3, lVar2);
                    if (lVarC0 != null) {
                        lVar = lVarC0;
                    }
                } else {
                    lVar = lVar2;
                }
                Object objQ1 = this.q1(lVar, i3, j2, null);
                if (objQ1 != ym0.f.o) {
                    lVar.c();
                    Function1<E, Unit> function1 = this.onUndeliveredElement;
                    if (function1 != null && (s0VarC = bn0.x.c(function1, objQ1, null, 2, null)) != null) {
                        throw s0VarC;
                    }
                } else if (j2 < this.r0()) {
                    lVar.c();
                }
                lVar2 = lVar;
            }
        }
    }

    @Override // ym0.x
    public final void cancel(@Nullable CancellationException cause) {
        R(cause);
    }

    @Override // ym0.y
    public void d(@NotNull Function1<? super Throwable, Unit> handler) {
        if (androidx.concurrent.futures.b.a(l, this, (Object) null, handler)) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != ym0.f.q) {
                if (obj == ym0.f.r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
        } while (!androidx.concurrent.futures.b.a(l, this, ym0.f.q, ym0.f.r));
        handler.invoke(h0());
    }

    @Override // ym0.y
    @NotNull
    public Object e(E element) {
        l lVar;
        if (k1(d.get(this))) {
            return k.INSTANCE.b();
        }
        Object obj = ym0.f.j;
        l lVar2 = (l) p0().get(this);
        while (true) {
            long andIncrement = q0().getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zB0 = this.B0(andIncrement);
            int i2 = ym0.f.b;
            long j3 = j2 / ((long) i2);
            int i3 = (int) (j2 % ((long) i2));
            if (lVar2.id != j3) {
                l lVarD0 = this.d0(j3, lVar2);
                if (lVarD0 != null) {
                    lVar = lVarD0;
                } else if (zB0) {
                    return k.INSTANCE.a(this.o0());
                }
            } else {
                lVar = lVar2;
            }
            int iS1 = this.s1(lVar, i3, element, j2, obj, zB0);
            e<E> eVar = this;
            lVar2 = lVar;
            if (iS1 == 0) {
                lVar2.c();
                return k.INSTANCE.c(Unit.INSTANCE);
            }
            if (iS1 == 1) {
                return k.INSTANCE.c(Unit.INSTANCE);
            }
            if (iS1 == 2) {
                if (zB0) {
                    lVar2.t();
                    return k.INSTANCE.a(eVar.o0());
                }
                q3 q3Var = obj instanceof q3 ? (q3) obj : null;
                if (q3Var != null) {
                    eVar.W0(q3Var, lVar2, i3);
                }
                lVar2.t();
                return k.INSTANCE.b();
            }
            if (iS1 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iS1 == 4) {
                if (j2 < eVar.n0()) {
                    lVar2.c();
                }
                return k.INSTANCE.a(eVar.o0());
            }
            if (iS1 == 5) {
                lVar2.c();
            }
            this = eVar;
            element = element;
        }
    }

    @Override // ym0.x
    @NotNull
    public fn0.g<k<E>> f() {
        g gVar = g.l;
        Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        Function3 function3 = (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(gVar, 3);
        h hVar = h.l;
        Intrinsics.checkNotNull(hVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new fn0.h(this, function3, (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(hVar, 3), this.onUndeliveredElementReceiveCancellationConstructor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ym0.x
    @NotNull
    public Object g() {
        l lVarC0;
        long j2 = e.get(this);
        long j3 = d.get(this);
        if (A0(j3)) {
            return k.INSTANCE.a(h0());
        }
        if (j2 >= (j3 & 1152921504606846975L)) {
            return k.INSTANCE.b();
        }
        Object obj = ym0.f.k;
        l lVar = (l) l0().get(this);
        while (!this.z0()) {
            long andIncrement = m0().getAndIncrement(this);
            int i2 = ym0.f.b;
            long j4 = andIncrement / ((long) i2);
            int i3 = (int) (andIncrement % ((long) i2));
            if (lVar.id != j4) {
                lVarC0 = this.c0(j4, lVar);
                if (lVarC0 == null) {
                    continue;
                }
            } else {
                lVarC0 = lVar;
            }
            e<E> eVar = this;
            Object objQ1 = eVar.q1(lVarC0, i3, andIncrement, obj);
            lVar = lVarC0;
            if (objQ1 == ym0.f.m) {
                q3 q3Var = obj instanceof q3 ? (q3) obj : null;
                if (q3Var != null) {
                    eVar.V0(q3Var, lVar, i3);
                }
                eVar.w1(andIncrement);
                lVar.t();
                return k.INSTANCE.b();
            }
            if (objQ1 != ym0.f.o) {
                if (objQ1 == ym0.f.n) {
                    throw new IllegalStateException("unexpected");
                }
                lVar.c();
                return k.INSTANCE.c(objQ1);
            }
            if (andIncrement < eVar.r0()) {
                lVar.c();
            }
            this = eVar;
        }
        return k.INSTANCE.a(this.h0());
    }

    @Override // ym0.x
    @Nullable
    public Object h(@NotNull Continuation<? super k<? extends E>> continuation) {
        return a1(this, continuation);
    }

    @Nullable
    protected final Throwable h0() {
        return (Throwable) k.get(this);
    }

    @Override // ym0.y
    public boolean i() {
        return B0(d.get(this));
    }

    @Override // ym0.x
    @NotNull
    public ym0.i<E> iterator() {
        return new a();
    }

    @Override // ym0.x
    @NotNull
    public fn0.g<E> k() {
        C0160e c0160e = C0160e.l;
        Intrinsics.checkNotNull(c0160e, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        Function3 function3 = (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(c0160e, 3);
        f fVar = f.l;
        Intrinsics.checkNotNull(fVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new fn0.h(this, function3, (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(fVar, 3), this.onUndeliveredElementReceiveCancellationConstructor);
    }

    @Override // ym0.x
    @Nullable
    public Object l(@NotNull Continuation<? super E> continuation) {
        return Z0(this, continuation);
    }

    public final long n0() {
        return e.get(this);
    }

    @NotNull
    protected final Object n1(E element) {
        l lVarD0;
        Object obj = ym0.f.d;
        l lVar = (l) p0().get(this);
        while (true) {
            long andIncrement = q0().getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zB0 = this.B0(andIncrement);
            int i2 = ym0.f.b;
            long j3 = j2 / ((long) i2);
            int i3 = (int) (j2 % ((long) i2));
            if (lVar.id != j3) {
                lVarD0 = this.d0(j3, lVar);
                if (lVarD0 == null) {
                    if (zB0) {
                        return k.INSTANCE.a(this.o0());
                    }
                }
            } else {
                lVarD0 = lVar;
            }
            E e2 = element;
            int iS1 = this.s1(lVarD0, i3, e2, j2, obj, zB0);
            e<E> eVar = this;
            lVar = lVarD0;
            if (iS1 == 0) {
                lVar.c();
                return k.INSTANCE.c(Unit.INSTANCE);
            }
            if (iS1 == 1) {
                return k.INSTANCE.c(Unit.INSTANCE);
            }
            if (iS1 == 2) {
                if (zB0) {
                    lVar.t();
                    return k.INSTANCE.a(eVar.o0());
                }
                q3 q3Var = obj instanceof q3 ? (q3) obj : null;
                if (q3Var != null) {
                    eVar.W0(q3Var, lVar, i3);
                }
                eVar.Z((lVar.id * ((long) i2)) + ((long) i3));
                return k.INSTANCE.c(Unit.INSTANCE);
            }
            if (iS1 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iS1 == 4) {
                if (j2 < eVar.n0()) {
                    lVar.c();
                }
                return k.INSTANCE.a(eVar.o0());
            }
            if (iS1 == 5) {
                lVar.c();
            }
            this = eVar;
            element = e2;
        }
    }

    @Override // ym0.y
    public boolean o(@Nullable Throwable cause) {
        return U(cause, false);
    }

    @NotNull
    protected final Throwable o0() {
        Throwable thH0 = h0();
        return thH0 == null ? new q("Channel was closed") : thH0;
    }

    @Override // ym0.y
    @Nullable
    public Object p(E e2, @NotNull Continuation<? super Unit> continuation) {
        return i1(this, e2, continuation);
    }

    public final long r0() {
        return d.get(this) & 1152921504606846975L;
    }

    public final boolean t0() {
        while (true) {
            l<E> lVarC0 = (l) i.get(this);
            long jN0 = n0();
            if (r0() <= jN0) {
                return false;
            }
            int i2 = ym0.f.b;
            long j2 = jN0 / ((long) i2);
            if (lVarC0.id == j2 || (lVarC0 = c0(j2, lVarC0)) != null) {
                lVarC0.c();
                if (x0(lVarC0, (int) (jN0 % ((long) i2)), jN0)) {
                    return true;
                }
                e.compareAndSet(this, jN0, 1 + jN0);
            } else if (((l) i.get(this)).id < j2) {
                return false;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i2 = (int) (d.get(this) >> 60);
        if (i2 == 2) {
            sb.append("closed,");
        } else if (i2 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.capacity + AbstractJsonLexerKt.COMMA);
        sb.append("data=[");
        int i3 = 0;
        List listListOf = CollectionsKt.listOf(new l[]{i.get(this), h.get(this), j.get(this)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((l) obj) != ym0.f.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j2 = ((l) next).id;
            do {
                Object next2 = it.next();
                long j3 = ((l) next2).id;
                if (j2 > j3) {
                    next = next2;
                    j2 = j3;
                }
            } while (it.hasNext());
        }
        l lVar = (l) next;
        long jN0 = n0();
        long jR0 = r0();
        loop2: while (true) {
            int i4 = ym0.f.b;
            for (int i5 = i3; i5 < i4; i5++) {
                long j4 = (lVar.id * ((long) ym0.f.b)) + ((long) i5);
                if (j4 >= jR0 && j4 >= jN0) {
                    break loop2;
                }
                Object objB = lVar.B(i5);
                Object objA = lVar.A(i5);
                if (objB instanceof kotlinx.coroutines.n) {
                    string = (j4 >= jN0 || j4 < jR0) ? (j4 >= jR0 || j4 < jN0) ? "cont" : "send" : "receive";
                } else if (objB instanceof fn0.k) {
                    string = (j4 >= jN0 || j4 < jR0) ? (j4 >= jR0 || j4 < jN0) ? "select" : "onSend" : "onReceive";
                } else if (objB instanceof w) {
                    string = "receiveCatching";
                } else if (objB instanceof b) {
                    string = "sendBroadcast";
                } else if (objB instanceof WaiterEB) {
                    string = "EB(" + objB + ')';
                } else if (Intrinsics.areEqual(objB, ym0.f.f) || Intrinsics.areEqual(objB, ym0.f.g)) {
                    string = "resuming_sender";
                } else {
                    if (objB != null && !Intrinsics.areEqual(objB, ym0.f.e) && !Intrinsics.areEqual(objB, ym0.f.i) && !Intrinsics.areEqual(objB, ym0.f.h) && !Intrinsics.areEqual(objB, ym0.f.k) && !Intrinsics.areEqual(objB, ym0.f.j) && !Intrinsics.areEqual(objB, ym0.f.z())) {
                        string = objB.toString();
                    }
                }
                if (objA != null) {
                    sb.append('(' + string + AbstractJsonLexerKt.COMMA + objA + "),");
                } else {
                    sb.append(string + AbstractJsonLexerKt.COMMA);
                }
            }
            lVar = (l) lVar.f();
            if (lVar == null) {
                break;
            }
            i3 = 0;
        }
        if (StringsKt.last(sb) == ',') {
            Intrinsics.checkNotNullExpressionValue(sb.deleteCharAt(sb.length() - 1), "deleteCharAt(...)");
        }
        sb.append("]");
        return sb.toString();
    }

    public final void w1(long globalIndex) {
        e<E> eVar = this;
        if (eVar.D0()) {
            return;
        }
        while (eVar.f0() <= globalIndex) {
            eVar = this;
        }
        int i2 = ym0.f.c;
        for (int i3 = 0; i3 < i2; i3++) {
            long jF0 = eVar.f0();
            if (jF0 == (DurationKt.MAX_MILLIS & g.get(eVar)) && jF0 == eVar.f0()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = g;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(eVar);
            if (atomicLongFieldUpdater.compareAndSet(eVar, j2, ym0.f.v(j2 & DurationKt.MAX_MILLIS, true))) {
                break;
            } else {
                eVar = this;
            }
        }
        while (true) {
            long jF1 = eVar.f0();
            long j3 = g.get(eVar);
            long j4 = j3 & DurationKt.MAX_MILLIS;
            boolean z = (4611686018427387904L & j3) != 0;
            if (jF1 == j4 && jF1 == eVar.f0()) {
                break;
            }
            if (z) {
                eVar = this;
            } else {
                eVar = this;
                g.compareAndSet(eVar, j3, ym0.f.v(j4, true));
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = g;
        while (true) {
            long j5 = atomicLongFieldUpdater2.get(eVar);
            boolean zCompareAndSet = atomicLongFieldUpdater2.compareAndSet(eVar, j5, ym0.f.v(j5 & DurationKt.MAX_MILLIS, false));
            AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
            if (zCompareAndSet) {
                return;
            }
            atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
            eVar = this;
        }
    }

    public boolean z0() {
        return A0(d.get(this));
    }
}
