package io.ktor.util;

import com.couchbase.lite.internal.core.C4Constants;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteChannelKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelKt;
import io.ktor.utils.io.core.ByteReadPacket;
import io.ktor.utils.io.core.CloseableJVMKt;
import io.ktor.utils.io.core.StringsKt;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* JADX INFO: compiled from: ByteChannels.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\u001a%\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\r\u001a\u00020\f*\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlin/Pair;", "split", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlinx/coroutines/CoroutineScope;)Lkotlin/Pair;", "Lio/ktor/utils/io/ByteWriteChannel;", "first", "second", "", "copyToBoth", "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;Lio/ktor/utils/io/ByteWriteChannel;)V", "", "toByteArray", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-utils"}, k = 2, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ByteChannelsKt {

    /* JADX INFO: renamed from: io.ktor.util.ByteChannelsKt$toByteArray$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteChannels.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "io.ktor.util.ByteChannelsKt", f = "ByteChannels.kt", i = {}, l = {91}, m = "toByteArray", n = {}, s = {})
    static final class C03661 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C03661(Continuation<? super C03661> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteChannelsKt.toByteArray(null, this);
        }
    }

    public static final Pair<ByteReadChannel, ByteReadChannel> split(ByteReadChannel byteReadChannel, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(byteReadChannel, "<this>");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        final ByteChannel ByteChannel = ByteChannelKt.ByteChannel(true);
        final ByteChannel ByteChannel2 = ByteChannelKt.ByteChannel(true);
        BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C03641(byteReadChannel, ByteChannel, ByteChannel2, null), 3, (Object) null).invokeOnCompletion(new Function1<Throwable, Unit>() { // from class: io.ktor.util.ByteChannelsKt.split.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable th) {
                if (th == null) {
                    return;
                }
                ByteChannel.cancel(th);
                ByteChannel2.cancel(th);
            }
        });
        return TuplesKt.to(ByteChannel, ByteChannel2);
    }

    /* JADX INFO: renamed from: io.ktor.util.ByteChannelsKt$split$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteChannels.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "io.ktor.util.ByteChannelsKt$split$1", f = "ByteChannels.kt", i = {0, 0, 1, 1}, l = {27, 31}, m = "invokeSuspend", n = {"$this$launch", "buffer", "$this$launch", "buffer"}, s = {"L$0", "L$1", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nByteChannels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ByteChannels.kt\nio/ktor/util/ByteChannelsKt$split$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1#2:93\n*E\n"})
    static final class C03641 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteChannel $first;
        final /* synthetic */ ByteChannel $second;
        final /* synthetic */ ByteReadChannel $this_split;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03641(ByteReadChannel byteReadChannel, ByteChannel byteChannel, ByteChannel byteChannel2, Continuation<? super C03641> continuation) {
            super(2, continuation);
            this.$this_split = byteReadChannel;
            this.$first = byteChannel;
            this.$second = byteChannel2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03641 c03641 = new C03641(this.$this_split, this.$first, this.$second, continuation);
            c03641.L$0 = obj;
            return c03641;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0044 A[Catch: all -> 0x001a, PHI: r1 r4
  0x0044: PHI (r1v6 ??) = (r1v11 ??), (r1v12 ??), (r1v13 ??) binds: [B:16:0x0032, B:23:0x0097, B:7:0x0016] A[DONT_GENERATE, DONT_INLINE]
  0x0044: PHI (r4v2 kotlinx.coroutines.CoroutineScope) = 
  (r4v0 kotlinx.coroutines.CoroutineScope)
  (r4v1 kotlinx.coroutines.CoroutineScope)
  (r4v6 kotlinx.coroutines.CoroutineScope)
 binds: [B:16:0x0032, B:23:0x0097, B:7:0x0016] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x001a, blocks: (B:7:0x0016, B:17:0x0044, B:19:0x004c, B:22:0x005b, B:25:0x009a, B:29:0x00b4, B:14:0x002e), top: B:37:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:19:0x004c A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:7:0x0016, B:17:0x0044, B:19:0x004c, B:22:0x005b, B:25:0x009a, B:29:0x00b4, B:14:0x002e), top: B:37:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:21:0x005a  */
        /* JADX WARN: Code duplicated, block: B:22:0x005b A[Catch: all -> 0x001a, PHI: r1 r4 r13
  0x005b: PHI (r1v5 ??) = (r1v14 ??), (r1v15 ??) binds: [B:20:0x0058, B:14:0x002e] A[DONT_GENERATE, DONT_INLINE]
  0x005b: PHI (r4v1 kotlinx.coroutines.CoroutineScope) = (r4v2 kotlinx.coroutines.CoroutineScope), (r4v4 kotlinx.coroutines.CoroutineScope) binds: [B:20:0x0058, B:14:0x002e] A[DONT_GENERATE, DONT_INLINE]
  0x005b: PHI (r13v7 java.lang.Object) = (r13v20 java.lang.Object), (r13v0 java.lang.Object) binds: [B:20:0x0058, B:14:0x002e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x001a, blocks: (B:7:0x0016, B:17:0x0044, B:19:0x004c, B:22:0x005b, B:25:0x009a, B:29:0x00b4, B:14:0x002e), top: B:37:0x0008 }] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v5, types: [byte[], java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v6, types: [byte[], java.lang.Object] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0097 -> B:17:0x0044). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 227
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.ByteChannelsKt.C03641.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: io.ktor.util.ByteChannelsKt$split$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ByteChannels.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "io.ktor.util.ByteChannelsKt$split$1$1", f = "ByteChannels.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
        static final class C00451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ byte[] $buffer;
            final /* synthetic */ ByteChannel $first;
            final /* synthetic */ int $read;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00451(ByteChannel byteChannel, byte[] bArr, int i, Continuation<? super C00451> continuation) {
                super(2, continuation);
                this.$first = byteChannel;
                this.$buffer = bArr;
                this.$read = i;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00451(this.$first, this.$buffer, this.$read, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ByteChannel byteChannel = this.$first;
                    byte[] bArr = this.$buffer;
                    int i2 = this.$read;
                    this.label = 1;
                    if (byteChannel.writeFully(bArr, 0, i2, this) == coroutine_suspended) {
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
        }

        /* JADX INFO: renamed from: io.ktor.util.ByteChannelsKt$split$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: ByteChannels.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "io.ktor.util.ByteChannelsKt$split$1$2", f = "ByteChannels.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ byte[] $buffer;
            final /* synthetic */ int $read;
            final /* synthetic */ ByteChannel $second;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(ByteChannel byteChannel, byte[] bArr, int i, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$second = byteChannel;
                this.$buffer = bArr;
                this.$read = i;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$second, this.$buffer, this.$read, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ByteChannel byteChannel = this.$second;
                    byte[] bArr = this.$buffer;
                    int i2 = this.$read;
                    this.label = 1;
                    if (byteChannel.writeFully(bArr, 0, i2, this) == coroutine_suspended) {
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
        }
    }

    /* JADX INFO: renamed from: io.ktor.util.ByteChannelsKt$copyToBoth$1, reason: invalid class name */
    /* JADX INFO: compiled from: ByteChannels.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "io.ktor.util.ByteChannelsKt$copyToBoth$1", f = "ByteChannels.kt", i = {1, 1, 1, 2, 2}, l = {61, 63, 64}, m = "invokeSuspend", n = {"$this$use$iv", "it", "closed$iv", "$this$use$iv", "closed$iv"}, s = {"L$0", "L$4", "I$0", "L$0", "I$0"})
    @SourceDebugExtension({"SMAP\nByteChannels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ByteChannels.kt\nio/ktor/util/ByteChannelsKt$copyToBoth$1\n+ 2 Closeable.kt\nio/ktor/utils/io/core/CloseableKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n8#2,4:93\n22#2,4:97\n12#2,9:101\n1#3:110\n*S KotlinDebug\n*F\n+ 1 ByteChannels.kt\nio/ktor/util/ByteChannelsKt$copyToBoth$1\n*L\n61#1:93,4\n61#1:97,4\n61#1:101,9\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteWriteChannel $first;
        final /* synthetic */ ByteWriteChannel $second;
        final /* synthetic */ ByteReadChannel $this_copyToBoth;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, ByteWriteChannel byteWriteChannel2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_copyToBoth = byteReadChannel;
            this.$first = byteWriteChannel;
            this.$second = byteWriteChannel2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_copyToBoth, this.$first, this.$second, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x006b A[Catch: all -> 0x005d, TryCatch #6 {all -> 0x005d, blocks: (B:44:0x00e1, B:24:0x0063, B:26:0x006b, B:28:0x0073, B:30:0x007b, B:33:0x0092, B:53:0x00f1, B:54:0x00f2, B:57:0x0105, B:19:0x0059, B:51:0x00ef, B:50:0x00ec, B:47:0x00e7, B:34:0x009b, B:43:0x00d4), top: B:76:0x0059, inners: #0, #3 }] */
        /* JADX WARN: Code duplicated, block: B:37:0x00b7  */
        /* JADX WARN: Code duplicated, block: B:38:0x00b8 A[Catch: all -> 0x0027, PHI: r1 r6 r7 r8 r10 r12
  0x00b8: PHI (r1v3 io.ktor.utils.io.ByteReadChannel) = (r1v4 io.ktor.utils.io.ByteReadChannel), (r1v8 io.ktor.utils.io.ByteReadChannel) binds: [B:36:0x00b5, B:16:0x004b] A[DONT_GENERATE, DONT_INLINE]
  0x00b8: PHI (r6v2 io.ktor.utils.io.ByteWriteChannel) = (r6v3 io.ktor.utils.io.ByteWriteChannel), (r6v9 io.ktor.utils.io.ByteWriteChannel) binds: [B:36:0x00b5, B:16:0x004b] A[DONT_GENERATE, DONT_INLINE]
  0x00b8: PHI (r7v2 io.ktor.utils.io.ByteWriteChannel) = (r7v3 io.ktor.utils.io.ByteWriteChannel), (r7v8 io.ktor.utils.io.ByteWriteChannel) binds: [B:36:0x00b5, B:16:0x004b] A[DONT_GENERATE, DONT_INLINE]
  0x00b8: PHI (r8v3 java.io.Closeable) = (r8v5 java.io.Closeable), (r8v11 java.io.Closeable) binds: [B:36:0x00b5, B:16:0x004b] A[DONT_GENERATE, DONT_INLINE]
  0x00b8: PHI (r10v0 int) = (r10v1 int), (r10v4 int) binds: [B:36:0x00b5, B:16:0x004b] A[DONT_GENERATE, DONT_INLINE]
  0x00b8: PHI (r12v9 io.ktor.utils.io.core.ByteReadPacket) = (r12v14 io.ktor.utils.io.core.ByteReadPacket), (r12v27 io.ktor.utils.io.core.ByteReadPacket) binds: [B:36:0x00b5, B:16:0x004b] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {all -> 0x0027, blocks: (B:8:0x0022, B:41:0x00d1, B:35:0x009e, B:38:0x00b8), top: B:73:0x0022 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x0105 A[Catch: all -> 0x005d, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x005d, blocks: (B:44:0x00e1, B:24:0x0063, B:26:0x006b, B:28:0x0073, B:30:0x007b, B:33:0x0092, B:53:0x00f1, B:54:0x00f2, B:57:0x0105, B:19:0x0059, B:51:0x00ef, B:50:0x00ec, B:47:0x00e7, B:34:0x009b, B:43:0x00d4), top: B:76:0x0059, inners: #0, #3 }] */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00ce, code lost:
        
            if (r6.writePacket(r12, r11) == r0) goto L40;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00ce -> B:41:0x00d1). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            Closeable closeable;
            ByteWriteChannel byteWriteChannel;
            ByteWriteChannel byteWriteChannel2;
            ByteReadChannel byteReadChannel;
            ByteReadPacket byteReadPacket;
            int i;
            ByteReadPacket byteReadPacketCopy;
            Throwable closedCause;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$this_copyToBoth.isClosedForRead()) {
                }
                closedCause = this.$this_copyToBoth.getClosedCause();
                if (closedCause != null) {
                    throw closedCause;
                }
                return Unit.INSTANCE;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    int i3 = this.I$0;
                    ByteReadPacket byteReadPacket2 = (ByteReadPacket) this.L$4;
                    ByteReadChannel byteReadChannel2 = (ByteReadChannel) this.L$3;
                    ByteWriteChannel byteWriteChannel3 = (ByteWriteChannel) this.L$2;
                    ByteWriteChannel byteWriteChannel4 = (ByteWriteChannel) this.L$1;
                    Closeable closeable2 = (Closeable) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        byteReadPacket = byteReadPacket2;
                        byteWriteChannel2 = byteWriteChannel3;
                        closeable = closeable2;
                        i = i3;
                        byteReadChannel = byteReadChannel2;
                        byteWriteChannel = byteWriteChannel4;
                    } catch (Throwable th2) {
                        th = th2;
                        byteReadChannel = byteReadChannel2;
                        byteWriteChannel2 = byteWriteChannel3;
                        byteWriteChannel = byteWriteChannel4;
                        closeable = closeable2;
                        byteReadChannel.cancel(th);
                        byteWriteChannel.close(th);
                        Boxing.boxBoolean(byteWriteChannel2.close(th));
                        closeable.close();
                        if (this.$this_copyToBoth.isClosedForRead()) {
                        }
                        closedCause = this.$this_copyToBoth.getClosedCause();
                        if (closedCause != null) {
                            throw closedCause;
                        }
                        return Unit.INSTANCE;
                    }
                    ByteReadPacket byteReadPacketCopy2 = byteReadPacket.copy();
                    this.L$0 = closeable;
                    this.L$1 = byteWriteChannel;
                    this.L$2 = byteWriteChannel2;
                    this.L$3 = byteReadChannel;
                    this.L$4 = null;
                    this.I$0 = i;
                    this.label = 3;
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    byteReadChannel = (ByteReadChannel) this.L$3;
                    byteWriteChannel2 = (ByteWriteChannel) this.L$2;
                    byteWriteChannel = (ByteWriteChannel) this.L$1;
                    closeable = (Closeable) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            byteReadChannel.cancel(th);
                            byteWriteChannel.close(th);
                            Boxing.boxBoolean(byteWriteChannel2.close(th));
                            closeable.close();
                            if (this.$this_copyToBoth.isClosedForRead()) {
                            }
                            closedCause = this.$this_copyToBoth.getClosedCause();
                            if (closedCause != null) {
                                throw closedCause;
                            }
                            return Unit.INSTANCE;
                        } catch (Throwable th4) {
                            try {
                                closeable.close();
                            } catch (Throwable th5) {
                                CloseableJVMKt.addSuppressedInternal(th4, th5);
                            }
                            throw th4;
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
                closeable.close();
                if (this.$this_copyToBoth.isClosedForRead() && (!this.$first.isClosedForWrite() || !this.$second.isClosedForWrite())) {
                    ByteReadChannel byteReadChannel3 = this.$this_copyToBoth;
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 1;
                    obj = byteReadChannel3.readRemaining(4096L, this);
                    if (obj != coroutine_suspended) {
                        closeable = (Closeable) obj;
                        byteWriteChannel = this.$first;
                        byteWriteChannel2 = this.$second;
                        byteReadChannel = this.$this_copyToBoth;
                        byteReadPacket = (ByteReadPacket) closeable;
                        byteReadPacketCopy = byteReadPacket.copy();
                        this.L$0 = closeable;
                        this.L$1 = byteWriteChannel;
                        this.L$2 = byteWriteChannel2;
                        this.L$3 = byteReadChannel;
                        this.L$4 = byteReadPacket;
                        i = 0;
                        this.I$0 = 0;
                        this.label = 2;
                        if (byteWriteChannel.writePacket(byteReadPacketCopy, this) == coroutine_suspended) {
                            ByteReadPacket byteReadPacketCopy3 = byteReadPacket.copy();
                            this.L$0 = closeable;
                            this.L$1 = byteWriteChannel;
                            this.L$2 = byteWriteChannel2;
                            this.L$3 = byteReadChannel;
                            this.L$4 = null;
                            this.I$0 = i;
                            this.label = 3;
                        }
                    }
                    return coroutine_suspended;
                }
                closedCause = this.$this_copyToBoth.getClosedCause();
                if (closedCause != null) {
                    throw closedCause;
                }
                return Unit.INSTANCE;
            }
            try {
                ResultKt.throwOnFailure(obj);
                closeable = (Closeable) obj;
                byteWriteChannel = this.$first;
                byteWriteChannel2 = this.$second;
                byteReadChannel = this.$this_copyToBoth;
                byteReadPacket = (ByteReadPacket) closeable;
                byteReadPacketCopy = byteReadPacket.copy();
                this.L$0 = closeable;
                this.L$1 = byteWriteChannel;
                this.L$2 = byteWriteChannel2;
                this.L$3 = byteReadChannel;
                this.L$4 = byteReadPacket;
                i = 0;
                this.I$0 = 0;
                this.label = 2;
                if (byteWriteChannel.writePacket(byteReadPacketCopy, this) == coroutine_suspended) {
                    ByteReadPacket byteReadPacketCopy4 = byteReadPacket.copy();
                    this.L$0 = closeable;
                    this.L$1 = byteWriteChannel;
                    this.L$2 = byteWriteChannel2;
                    this.L$3 = byteReadChannel;
                    this.L$4 = null;
                    this.I$0 = i;
                    this.label = 3;
                }
                return coroutine_suspended;
            } catch (Throwable th6) {
                try {
                    this.$first.close(th6);
                    this.$second.close(th6);
                } finally {
                    ByteWriteChannelKt.close(this.$first);
                    ByteWriteChannelKt.close(this.$second);
                }
            }
        }
    }

    public static final void copyToBoth(ByteReadChannel byteReadChannel, final ByteWriteChannel byteWriteChannel, final ByteWriteChannel byteWriteChannel2) {
        Intrinsics.checkNotNullParameter(byteReadChannel, "<this>");
        Intrinsics.checkNotNullParameter(byteWriteChannel, "first");
        Intrinsics.checkNotNullParameter(byteWriteChannel2, "second");
        BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getUnconfined(), (CoroutineStart) null, new AnonymousClass1(byteReadChannel, byteWriteChannel, byteWriteChannel2, null), 2, (Object) null).invokeOnCompletion(new Function1<Throwable, Unit>() { // from class: io.ktor.util.ByteChannelsKt.copyToBoth.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable th) {
                if (th == null) {
                    return;
                }
                byteWriteChannel.close(th);
                byteWriteChannel2.close(th);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object toByteArray(ByteReadChannel byteReadChannel, Continuation<? super byte[]> continuation) {
        C03661 c03661;
        if (continuation instanceof C03661) {
            c03661 = (C03661) continuation;
            int i = c03661.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03661.label = i - Integer.MIN_VALUE;
            } else {
                c03661 = new C03661(continuation);
            }
        } else {
            c03661 = new C03661(continuation);
        }
        C03661 c03662 = c03661;
        Object remaining$default = c03662.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03662.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(remaining$default);
            c03662.label = 1;
            remaining$default = ByteReadChannel.DefaultImpls.readRemaining$default(byteReadChannel, 0L, c03662, 1, null);
            if (remaining$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(remaining$default);
        }
        return StringsKt.readBytes$default((ByteReadPacket) remaining$default, 0, 1, null);
    }
}
