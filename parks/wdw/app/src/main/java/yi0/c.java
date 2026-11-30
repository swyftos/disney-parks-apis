package yi0;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00122\u00020\u0001:\u0001\u0014B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001b\u001a\n \u0019*\u0004\u0018\u00010\u00180\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001a¨\u0006\u001c"}, d2 = {"Lyi0/c;", "", "", "basePath", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Ljava/lang/String;Lkotlinx/coroutines/l0;)V", "name", "Ljava/io/File;", "c", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fileName", "Ljava/io/InputStream;", "inputStream", "e", "(Ljava/lang/String;Ljava/io/InputStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "file", "d", "(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ljava/lang/String;", "b", "Lkotlinx/coroutines/l0;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "Ljava/util/logging/Logger;", "logger", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c {

    @NotNull
    private static final String e;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String basePath;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final l0 ioDispatcher;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Logger logger;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Ljava/io/File;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/io/File;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.util.FileFactory$create$2", f = "FileFactory.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nFileFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileFactory.kt\ncom/salesforce/android/smi/core/internal/util/FileFactory$create$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,72:1\n1#2:73\n*E\n"})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super File>, Object> {
        int o;
        final /* synthetic */ String q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.q = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new b(this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            oo0.a.a.b(c.this.basePath);
            c cVar = c.this;
            String str = this.q;
            return new File(cVar.basePath + "/" + str);
        }

        public final Object invoke(p0 p0Var, Continuation<? super File> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: yi0.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Ljava/io/File;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/io/File;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.util.FileFactory$saveFile$2", f = "FileFactory.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0067c extends SuspendLambda implements Function2<p0, Continuation<? super File>, Object> {
        int o;
        final /* synthetic */ File q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0067c(File file, Continuation<? super C0067c> continuation) {
            super(2, continuation);
            this.q = file;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new C0067c(this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) throws IOException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c cVar = c.this;
                String name = this.q.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                this.o = 1;
                obj = cVar.c(name, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            File file = (File) obj;
            if (!file.exists()) {
                file.createNewFile();
                FileChannel channel = new FileInputStream(this.q).getChannel();
                FileChannel channel2 = new FileOutputStream(file).getChannel();
                try {
                    try {
                        channel.transferTo(0L, channel.size(), channel2);
                        channel.close();
                        if (channel2 != null) {
                            channel2.close();
                        }
                    } catch (Exception e) {
                        c.this.logger.log(Level.WARNING, "Failed to save file: " + e.getMessage());
                        if (channel != null) {
                            channel.close();
                        }
                        if (channel2 != null) {
                        }
                    }
                } catch (Throwable th) {
                    if (channel != null) {
                        channel.close();
                    }
                    if (channel2 == null) {
                        throw th;
                    }
                    channel2.close();
                    throw th;
                }
            }
            return this.q;
        }

        public final Object invoke(p0 p0Var, Continuation<? super File> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Ljava/io/File;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/io/File;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.util.FileFactory$writeToFile$2", f = "FileFactory.kt", i = {}, l = {32}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nFileFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileFactory.kt\ncom/salesforce/android/smi/core/internal/util/FileFactory$writeToFile$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,72:1\n1#2:73\n*E\n"})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super File>, Object> {
        int o;
        final /* synthetic */ String q;
        final /* synthetic */ InputStream r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, InputStream inputStream, Continuation<? super d> continuation) {
            super(2, continuation);
            this.q = str;
            this.r = inputStream;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new d(this.q, this.r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c cVar = c.this;
                String str = this.q;
                this.o = 1;
                obj = cVar.c(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            File file = (File) obj;
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            InputStream inputStream = this.r;
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i2 = inputStream.read(bArr);
                    if (i2 == -1) {
                        fileOutputStream.flush();
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i2);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super File> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        String simpleName = c.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        e = simpleName;
    }

    public c(@NotNull String str, @NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(str, "basePath");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        this.basePath = str;
        this.ioDispatcher = l0Var;
        this.logger = Logger.getLogger(e);
    }

    @Nullable
    public final Object c(@NotNull String str, @NotNull Continuation<? super File> continuation) {
        return i.g(this.ioDispatcher, new b(str, null), continuation);
    }

    @Nullable
    public final Object d(@NotNull File file, @NotNull Continuation<? super File> continuation) {
        return i.g(this.ioDispatcher, new C0067c(file, null), continuation);
    }

    @Nullable
    public final Object e(@NotNull String str, @NotNull InputStream inputStream, @NotNull Continuation<? super File> continuation) {
        return i.g(this.ioDispatcher, new d(str, inputStream, null), continuation);
    }

    public /* synthetic */ c(String str, l0 l0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? g1.b() : l0Var);
    }
}
