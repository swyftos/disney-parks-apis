package io.ktor.client.engine.android;

import com.couchbase.lite.internal.core.C4Constants;
import io.ktor.client.call.UnsupportedContentTypeException;
import io.ktor.http.HttpMethod;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.CoroutinesKt;
import io.ktor.utils.io.jvm.javaio.WritingKt;
import java.io.Closeable;
import java.io.OutputStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* JADX INFO: compiled from: AndroidClientEngine.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a%\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0080@ø\u0001\u0000¢\u0006\u0002\u0010\n\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"METHODS_WITHOUT_BODY", "", "Lio/ktor/http/HttpMethod;", "writeTo", "", "Lio/ktor/http/content/OutgoingContent;", "stream", "Ljava/io/OutputStream;", "callContext", "Lkotlin/coroutines/CoroutineContext;", "(Lio/ktor/http/content/OutgoingContent;Ljava/io/OutputStream;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-client-android"}, k = 2, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AndroidClientEngineKt {
    private static final List<HttpMethod> METHODS_WITHOUT_BODY;

    /* JADX INFO: renamed from: io.ktor.client.engine.android.AndroidClientEngineKt$writeTo$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidClientEngine.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "io.ktor.client.engine.android.AndroidClientEngineKt", f = "AndroidClientEngine.kt", i = {}, l = {116, 123}, m = "writeTo", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidClientEngineKt.writeTo(null, null, null, this);
        }
    }

    static {
        HttpMethod.Companion companion = HttpMethod.INSTANCE;
        METHODS_WITHOUT_BODY = CollectionsKt.listOf(new HttpMethod[]{companion.getGet(), companion.getHead()});
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a4, code lost:
    
        if (io.ktor.utils.io.jvm.javaio.WritingKt.copyTo$default(r0, r1, 0, r4, 2, null) == r7) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [io.ktor.http.content.OutgoingContent] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.io.OutputStream, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object writeTo(OutgoingContent outgoingContent, OutputStream outputStream, CoroutineContext coroutineContext, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        ?? r15;
        ?? r1 = outputStream;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objCopyTo$default = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objCopyTo$default);
                try {
                    try {
                        if (!(outgoingContent instanceof OutgoingContent.ByteArrayContent)) {
                            if (outgoingContent instanceof OutgoingContent.ReadChannelContent) {
                                ByteReadChannel from = ((OutgoingContent.ReadChannelContent) outgoingContent).getChannel();
                                anonymousClass2.L$0 = r1;
                                anonymousClass2.label = 1;
                                objCopyTo$default = WritingKt.copyTo$default(from, r1, 0L, anonymousClass2, 2, null);
                                if (objCopyTo$default != coroutine_suspended) {
                                    r15 = r1;
                                    ((Number) objCopyTo$default).longValue();
                                    outgoingContent = r15;
                                }
                            } else if (outgoingContent instanceof OutgoingContent.WriteChannelContent) {
                                ByteReadChannel channel = CoroutinesKt.writer$default((CoroutineScope) GlobalScope.INSTANCE, coroutineContext, false, (Function2) new AndroidClientEngineKt$writeTo$2$channel$1(outgoingContent, null), 2, (Object) null).getChannel();
                                anonymousClass2.L$0 = r1;
                                anonymousClass2.label = 2;
                            } else if (!(outgoingContent instanceof OutgoingContent.NoContent)) {
                                throw new UnsupportedContentTypeException(outgoingContent);
                            }
                            return coroutine_suspended;
                        }
                        r1.write(((OutgoingContent.ByteArrayContent) outgoingContent).getBytes());
                        outgoingContent = outputStream;
                    } catch (Throwable th) {
                        th = th;
                        Throwable th2 = th;
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally((Closeable) r1, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    r1 = outputStream;
                }
            } else if (i2 == 1) {
                Closeable closeable = (Closeable) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objCopyTo$default);
                r15 = closeable;
                ((Number) objCopyTo$default).longValue();
                outgoingContent = r15;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Closeable closeable2 = (Closeable) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objCopyTo$default);
                outgoingContent = closeable2;
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally((Closeable) outgoingContent, (Throwable) null);
            return Unit.INSTANCE;
        } catch (Throwable th5) {
            th = th5;
            r1 = outgoingContent;
        }
    }
}
