package io.ktor.utils.io.internal;

import com.couchbase.lite.internal.core.C4Constants;
import io.ktor.utils.io.ByteChannelSequentialBase;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SequentialCopyTo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\u001a'\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\u0006\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"Lio/ktor/utils/io/ByteChannelSequentialBase;", "dst", "", "limit", "copyToSequentialImpl", "(Lio/ktor/utils/io/ByteChannelSequentialBase;Lio/ktor/utils/io/ByteChannelSequentialBase;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "copyToTail", "ktor-io"}, k = 2, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class SequentialCopyToKt {

    /* JADX INFO: renamed from: io.ktor.utils.io.internal.SequentialCopyToKt$copyToSequentialImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: SequentialCopyTo.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "io.ktor.utils.io.internal.SequentialCopyToKt", f = "SequentialCopyTo.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {26, 31, 39}, m = "copyToSequentialImpl", n = {"$this$copyToSequentialImpl", "dst", "limit", "remainingLimit", "$this$copyToSequentialImpl", "dst", "limit", "remainingLimit", "$this$copyToSequentialImpl", "dst", "limit", "remainingLimit", "transferred"}, s = {"L$0", "L$1", "J$0", "J$1", "L$0", "L$1", "J$0", "J$1", "L$0", "L$1", "J$0", "J$1", "J$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        long J$1;
        long J$2;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SequentialCopyToKt.copyToSequentialImpl(null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.internal.SequentialCopyToKt$copyToTail$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SequentialCopyTo.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "io.ktor.utils.io.internal.SequentialCopyToKt", f = "SequentialCopyTo.kt", i = {0, 0, 1, 1}, l = {60, 66}, m = "copyToTail", n = {"dst", "lastPiece", "lastPiece", "rc"}, s = {"L$0", "L$1", "L$0", "I$0"})
    static final class C03871 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C03871(Continuation<? super C03871> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SequentialCopyToKt.copyToTail(null, null, 0L, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008f  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:35:0x00af  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00d2 -> B:44:0x00d5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00db -> B:50:0x00f0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00ed -> B:50:0x00f0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object copyToSequentialImpl(io.ktor.utils.io.ByteChannelSequentialBase r18, io.ktor.utils.io.ByteChannelSequentialBase r19, long r20, kotlin.coroutines.Continuation<? super java.lang.Long> r22) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.internal.SequentialCopyToKt.copyToSequentialImpl(io.ktor.utils.io.ByteChannelSequentialBase, io.ktor.utils.io.ByteChannelSequentialBase, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10, types: [io.ktor.utils.io.core.internal.ChunkBuffer] */
    /* JADX WARN: Type inference failed for: r9v17 */
    public static final Object copyToTail(ByteChannelSequentialBase byteChannelSequentialBase, ByteChannelSequentialBase byteChannelSequentialBase2, long j, Continuation<? super Long> continuation) throws Throwable {
        Continuation<? super Unit> c03871;
        ChunkBuffer chunkBufferBorrow;
        Object available;
        ByteChannelSequentialBase byteChannelSequentialBase3;
        int iIntValue;
        if (continuation instanceof C03871) {
            c03871 = (C03871) continuation;
            int i = c03871.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03871.label = i - Integer.MIN_VALUE;
            } else {
                c03871 = new C03871(continuation);
            }
        } else {
            c03871 = new C03871(continuation);
        }
        Object obj = c03871.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03871.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                chunkBufferBorrow = ChunkBuffer.INSTANCE.getPool().borrow();
                try {
                    chunkBufferBorrow.resetForWrite((int) RangesKt.coerceAtMost(j, chunkBufferBorrow.getCapacity()));
                    c03871.L$0 = byteChannelSequentialBase2;
                    c03871.L$1 = chunkBufferBorrow;
                    c03871.label = 1;
                    available = byteChannelSequentialBase.readAvailable(chunkBufferBorrow, c03871);
                    byteChannelSequentialBase3 = byteChannelSequentialBase2;
                    if (available == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                } catch (Throwable th) {
                    th = th;
                    byteChannelSequentialBase2 = chunkBufferBorrow;
                    byteChannelSequentialBase2.release(ChunkBuffer.INSTANCE.getPool());
                    throw th;
                }
            }
            if (i2 == 1) {
                ChunkBuffer chunkBuffer = (ChunkBuffer) c03871.L$1;
                ByteChannelSequentialBase byteChannelSequentialBase4 = (ByteChannelSequentialBase) c03871.L$0;
                ResultKt.throwOnFailure(obj);
                byteChannelSequentialBase3 = byteChannelSequentialBase4;
                available = obj;
                chunkBufferBorrow = chunkBuffer;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iIntValue = c03871.I$0;
                ChunkBuffer chunkBuffer2 = (ChunkBuffer) c03871.L$0;
                ResultKt.throwOnFailure(obj);
                byteChannelSequentialBase2 = chunkBuffer2;
            }
            Long lBoxLong = Boxing.boxLong(iIntValue);
            byteChannelSequentialBase2.release(ChunkBuffer.INSTANCE.getPool());
            return lBoxLong;
            iIntValue = ((Number) available).intValue();
            if (iIntValue == -1) {
                ChunkBuffer.Companion companion = ChunkBuffer.INSTANCE;
                chunkBufferBorrow.release(companion.getPool());
                Long lBoxLong2 = Boxing.boxLong(0L);
                chunkBufferBorrow.release(companion.getPool());
                return lBoxLong2;
            }
            c03871.L$0 = chunkBufferBorrow;
            c03871.L$1 = null;
            c03871.I$0 = iIntValue;
            c03871.label = 2;
            if (byteChannelSequentialBase3.writeFully(chunkBufferBorrow, c03871) != coroutine_suspended) {
                byteChannelSequentialBase2 = chunkBufferBorrow;
                Long lBoxLong3 = Boxing.boxLong(iIntValue);
                byteChannelSequentialBase2.release(ChunkBuffer.INSTANCE.getPool());
                return lBoxLong3;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
