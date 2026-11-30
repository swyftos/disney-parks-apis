package okio;

import java.io.Closeable;
import java.io.IOException;
import java.nio.file.FileSystem;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0010\b&\u0018\u0000 E2\u00060\u0001j\u0002`\u0002:\u0001FB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\f\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00112\u0006\u0010\u0010\u001a\u00020\u0005H&¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u0005H&¢\u0006\u0004\b\u0014\u0010\u0013J'\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00162\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00162\u0006\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0017\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0005H&¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010 \u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\r2\b\b\u0002\u0010\u001f\u001a\u00020\rH&¢\u0006\u0004\b \u0010!J\u0015\u0010 \u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b \u0010\u001dJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\u0005H&¢\u0006\u0004\b#\u0010$JG\u0010,\u001a\u00028\u0000\"\u0004\b\u0000\u0010%2\u0006\u0010\u001a\u001a\u00020\u00052\u0017\u0010)\u001a\u0013\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00028\u00000&¢\u0006\u0002\b(H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b*\u0010+J!\u0010.\u001a\u00020-2\u0006\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\rH&¢\u0006\u0004\b.\u0010/J\u0015\u0010.\u001a\u00020-2\u0006\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b.\u00100JQ\u00105\u001a\u00028\u0000\"\u0004\b\u0000\u0010%2\u0006\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\r2\u0017\u00102\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00028\u00000&¢\u0006\u0002\b(H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0003 \u0001¢\u0006\u0004\b3\u00104J!\u00106\u001a\u00020-2\u0006\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u001f\u001a\u00020\rH&¢\u0006\u0004\b6\u0010/J\u0015\u00106\u001a\u00020-2\u0006\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b6\u00100J!\u00108\u001a\u0002072\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\rH&¢\u0006\u0004\b8\u00109J\u0015\u00108\u001a\u0002072\u0006\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b8\u0010:J\u001f\u0010;\u001a\u0002072\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\r¢\u0006\u0004\b;\u00109J\u0015\u0010;\u001a\u0002072\u0006\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b;\u0010:J\u001f\u0010=\u001a\u0002072\u0006\u0010#\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\u0005H&¢\u0006\u0004\b=\u0010>J\u001f\u0010?\u001a\u0002072\u0006\u0010#\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\u0005H\u0016¢\u0006\u0004\b?\u0010>J!\u0010@\u001a\u0002072\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u001f\u001a\u00020\rH&¢\u0006\u0004\b@\u00109J\u0015\u0010@\u001a\u0002072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b@\u0010:J!\u0010B\u001a\u0002072\u0006\u0010A\u001a\u00020\u00052\b\b\u0002\u0010\u001f\u001a\u00020\rH\u0016¢\u0006\u0004\bB\u00109J\u0015\u0010B\u001a\u0002072\u0006\u0010A\u001a\u00020\u0005¢\u0006\u0004\bB\u0010:J\u001f\u0010C\u001a\u0002072\u0006\u0010#\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\u0005H&¢\u0006\u0004\bC\u0010>J\u000f\u0010D\u001a\u000207H\u0016¢\u0006\u0004\bD\u0010\u0004\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006G"}, d2 = {"Lokio/k;", "Ljava/io/Closeable;", "Lokio/Closeable;", "<init>", "()V", "Lokio/g0;", "path", "canonicalize", "(Lokio/g0;)Lokio/g0;", "Lokio/j;", "metadata", "(Lokio/g0;)Lokio/j;", "metadataOrNull", "", "exists", "(Lokio/g0;)Z", "dir", "", "list", "(Lokio/g0;)Ljava/util/List;", "listOrNull", "followSymlinks", "Lkotlin/sequences/Sequence;", "listRecursively", "(Lokio/g0;Z)Lkotlin/sequences/Sequence;", "(Lokio/g0;)Lkotlin/sequences/Sequence;", "file", "Lokio/i;", "openReadOnly", "(Lokio/g0;)Lokio/i;", "mustCreate", "mustExist", "openReadWrite", "(Lokio/g0;ZZ)Lokio/i;", "Lokio/q0;", "source", "(Lokio/g0;)Lokio/q0;", "T", "Lkotlin/Function1;", "Lokio/BufferedSource;", "Lkotlin/ExtensionFunctionType;", "readerAction", "-read", "(Lokio/g0;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "read", "Lokio/o0;", "sink", "(Lokio/g0;Z)Lokio/o0;", "(Lokio/g0;)Lokio/o0;", "Lokio/f;", "writerAction", "-write", "(Lokio/g0;ZLkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "write", "appendingSink", "", "createDirectory", "(Lokio/g0;Z)V", "(Lokio/g0;)V", "createDirectories", "target", "atomicMove", "(Lokio/g0;Lokio/g0;)V", "copy", "delete", "fileOrDirectory", "deleteRecursively", "createSymlink", "close", "Companion", "a", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileSystem.kt\nokio/FileSystem\n+ 2 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,191:1\n58#2,22:192\n58#2,22:214\n*S KotlinDebug\n*F\n+ 1 FileSystem.kt\nokio/FileSystem\n*L\n73#1:192,22\n95#1:214,22\n*E\n"})
public abstract class k implements Closeable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    public static final k RESOURCES;

    @JvmField
    @NotNull
    public static final k SYSTEM;

    @JvmField
    @NotNull
    public static final g0 SYSTEM_TEMPORARY_DIRECTORY;

    /* JADX INFO: renamed from: okio.k$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\t¨\u0006\u000e"}, d2 = {"Lokio/k$a;", "", "<init>", "()V", "Ljava/nio/file/FileSystem;", "Lokio/k;", "a", "(Ljava/nio/file/FileSystem;)Lokio/k;", "SYSTEM", "Lokio/k;", "Lokio/g0;", "SYSTEM_TEMPORARY_DIRECTORY", "Lokio/g0;", "RESOURCES", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @JvmName(name = "get")
        @NotNull
        public final k a(@NotNull FileSystem fileSystem) {
            Intrinsics.checkNotNullParameter(fileSystem, "<this>");
            return new y(fileSystem);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX INFO: renamed from: -write$default, reason: not valid java name */
    public static /* synthetic */ Object m386write$default(k kVar, g0 g0Var, boolean z, Function1 function1, int i, Object obj) throws IOException {
        ?? r4;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: write");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(g0Var, "file");
        Intrinsics.checkNotNullParameter(function1, "writerAction");
        f fVarB = a0.b(kVar.sink(g0Var, z));
        Object th = null;
        try {
            Object objInvoke = function1.invoke(fVarB);
            InlineMarker.finallyStart(1);
            if (fVarB != null) {
                try {
                    fVarB.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            InlineMarker.finallyEnd(1);
            r4 = th;
            th = objInvoke;
        } catch (Throwable th3) {
            InlineMarker.finallyStart(1);
            if (fVarB != null) {
                try {
                    fVarB.close();
                } catch (Throwable th4) {
                    ExceptionsKt.addSuppressed(th3, th4);
                }
            }
            InlineMarker.finallyEnd(1);
            r4 = th3;
        }
        if (r4 == 0) {
            return th;
        }
        throw r4;
    }

    static {
        k wVar;
        try {
            Class.forName("java.nio.file.Files");
            wVar = new z();
        } catch (ClassNotFoundException unused) {
            wVar = new w();
        }
        SYSTEM = wVar;
        g0.Companion companion = g0.INSTANCE;
        String property = System.getProperty("java.io.tmpdir");
        Intrinsics.checkNotNullExpressionValue(property, "getProperty(...)");
        SYSTEM_TEMPORARY_DIRECTORY = g0.Companion.f(companion, property, false, 1, null);
        ClassLoader classLoader = on0.m.class.getClassLoader();
        Intrinsics.checkNotNullExpressionValue(classLoader, "getClassLoader(...)");
        RESOURCES = new on0.m(classLoader, false, null, 4, null);
    }

    public static /* synthetic */ o0 appendingSink$default(k kVar, g0 g0Var, boolean z, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: appendingSink");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return kVar.appendingSink(g0Var, z);
    }

    public static /* synthetic */ void createDirectories$default(k kVar, g0 g0Var, boolean z, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectories");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        kVar.createDirectories(g0Var, z);
    }

    public static /* synthetic */ void createDirectory$default(k kVar, g0 g0Var, boolean z, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectory");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        kVar.createDirectory(g0Var, z);
    }

    public static /* synthetic */ void delete$default(k kVar, g0 g0Var, boolean z, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        kVar.delete(g0Var, z);
    }

    public static /* synthetic */ void deleteRecursively$default(k kVar, g0 g0Var, boolean z, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteRecursively");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        kVar.deleteRecursively(g0Var, z);
    }

    @JvmStatic
    @JvmName(name = "get")
    @NotNull
    public static final k get(@NotNull FileSystem fileSystem) {
        return INSTANCE.a(fileSystem);
    }

    public static /* synthetic */ Sequence listRecursively$default(k kVar, g0 g0Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: listRecursively");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return kVar.listRecursively(g0Var, z);
    }

    public static /* synthetic */ i openReadWrite$default(k kVar, g0 g0Var, boolean z, boolean z2, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openReadWrite");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        return kVar.openReadWrite(g0Var, z, z2);
    }

    public static /* synthetic */ o0 sink$default(k kVar, g0 g0Var, boolean z, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sink");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return kVar.sink(g0Var, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    @JvmName(name = "-read")
    /* JADX INFO: renamed from: -read, reason: not valid java name */
    public final <T> T m387read(@NotNull g0 file, @NotNull Function1<? super BufferedSource, ? extends T> readerAction) throws IOException {
        ?? r4;
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(readerAction, "readerAction");
        BufferedSource bufferedSourceC = a0.c(source(file));
        T t = null;
        try {
            Object objInvoke = readerAction.invoke(bufferedSourceC);
            InlineMarker.finallyStart(1);
            if (bufferedSourceC != null) {
                try {
                    bufferedSourceC.close();
                } catch (Throwable 
                /*  JADX ERROR: Method code generation error
                    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getCodeVar()" because "ssaVar" is null
                    	at jadx.core.codegen.RegionGen.makeCatchBlock(RegionGen.java:372)
                    	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:335)
                    	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                    	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                    */
                /*
                    this = this;
                    java.lang.String r0 = "file"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    java.lang.String r0 = "readerAction"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    okio.q0 r2 = r2.source(r3)
                    okio.BufferedSource r2 = okio.a0.c(r2)
                    r3 = 1
                    r0 = 0
                    java.lang.Object r4 = r4.invoke(r2)     // Catch: java.lang.Throwable -> L29
                    kotlin.jvm.internal.InlineMarker.finallyStart(r3)
                    if (r2 == 0) goto L22
                    r2.close()     // Catch: java.lang.Throwable -> L21
                    goto L22
                L21:
                    r0 = move-exception
                L22:
                    kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
                    r1 = r0
                    r0 = r4
                    r4 = r1
                    goto L3a
                L29:
                    r4 = move-exception
                    kotlin.jvm.internal.InlineMarker.finallyStart(r3)
                    if (r2 == 0) goto L37
                    r2.close()     // Catch: java.lang.Throwable -> L33
                    goto L37
                L33:
                    r2 = move-exception
                    kotlin.ExceptionsKt.addSuppressed(r4, r2)
                L37:
                    kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
                L3a:
                    if (r4 != 0) goto L3d
                    return r0
                L3d:
                    throw r4
                */
                throw new UnsupportedOperationException("Method not decompiled: okio.k.m387read(okio.g0, kotlin.jvm.functions.Function1):java.lang.Object");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r5v4 */
            /* JADX WARN: Type inference failed for: r5v5 */
            @JvmName(name = "-write")
            /* JADX INFO: renamed from: -write, reason: not valid java name */
            public final <T> T m388write(@NotNull g0 file, boolean mustCreate, @NotNull Function1<? super f, ? extends T> writerAction) throws IOException {
                ?? r5;
                Intrinsics.checkNotNullParameter(file, "file");
                Intrinsics.checkNotNullParameter(writerAction, "writerAction");
                f fVarB = a0.b(sink(file, mustCreate));
                T t = null;
                try {
                    Object objInvoke = writerAction.invoke(fVarB);
                    InlineMarker.finallyStart(1);
                    if (fVarB != null) {
                        try {
                            fVarB.close();
                        } catch (Throwable 
                        /*  JADX ERROR: Method code generation error
                            java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getCodeVar()" because "ssaVar" is null
                            	at jadx.core.codegen.RegionGen.makeCatchBlock(RegionGen.java:372)
                            	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:335)
                            	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                            	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                            */
                        /*
                            this = this;
                            java.lang.String r0 = "file"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                            java.lang.String r0 = "writerAction"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                            okio.o0 r2 = r2.sink(r3, r4)
                            okio.f r2 = okio.a0.b(r2)
                            r3 = 1
                            r4 = 0
                            java.lang.Object r5 = r5.invoke(r2)     // Catch: java.lang.Throwable -> L29
                            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
                            if (r2 == 0) goto L22
                            r2.close()     // Catch: java.lang.Throwable -> L21
                            goto L22
                        L21:
                            r4 = move-exception
                        L22:
                            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
                            r1 = r5
                            r5 = r4
                            r4 = r1
                            goto L3a
                        L29:
                            r5 = move-exception
                            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
                            if (r2 == 0) goto L37
                            r2.close()     // Catch: java.lang.Throwable -> L33
                            goto L37
                        L33:
                            r2 = move-exception
                            kotlin.ExceptionsKt.addSuppressed(r5, r2)
                        L37:
                            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
                        L3a:
                            if (r5 != 0) goto L3d
                            return r4
                        L3d:
                            throw r5
                        */
                        throw new UnsupportedOperationException("Method not decompiled: okio.k.m388write(okio.g0, boolean, kotlin.jvm.functions.Function1):java.lang.Object");
                    }

                    @NotNull
                    public final o0 appendingSink(@NotNull g0 file) throws IOException {
                        Intrinsics.checkNotNullParameter(file, "file");
                        return appendingSink(file, false);
                    }

                    @NotNull
                    public abstract o0 appendingSink(@NotNull g0 file, boolean mustExist) throws IOException;

                    public abstract void atomicMove(@NotNull g0 source, @NotNull g0 target) throws IOException;

                    @NotNull
                    public abstract g0 canonicalize(@NotNull g0 path) throws IOException;

                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public void close() throws IOException {
                    }

                    public void copy(@NotNull g0 source, @NotNull g0 target) throws IOException {
                        Intrinsics.checkNotNullParameter(source, "source");
                        Intrinsics.checkNotNullParameter(target, "target");
                        on0.d.b(this, source, target);
                    }

                    public final void createDirectories(@NotNull g0 dir, boolean mustCreate) throws IOException {
                        Intrinsics.checkNotNullParameter(dir, "dir");
                        on0.d.c(this, dir, mustCreate);
                    }

                    public final void createDirectory(@NotNull g0 dir) throws IOException {
                        Intrinsics.checkNotNullParameter(dir, "dir");
                        createDirectory(dir, false);
                    }

                    public abstract void createDirectory(@NotNull g0 dir, boolean mustCreate) throws IOException;

                    public abstract void createSymlink(@NotNull g0 source, @NotNull g0 target) throws IOException;

                    public final void delete(@NotNull g0 path) throws IOException {
                        Intrinsics.checkNotNullParameter(path, "path");
                        delete(path, false);
                    }

                    public abstract void delete(@NotNull g0 path, boolean mustExist) throws IOException;

                    public void deleteRecursively(@NotNull g0 fileOrDirectory, boolean mustExist) throws IOException {
                        Intrinsics.checkNotNullParameter(fileOrDirectory, "fileOrDirectory");
                        on0.d.d(this, fileOrDirectory, mustExist);
                    }

                    public final boolean exists(@NotNull g0 path) throws IOException {
                        Intrinsics.checkNotNullParameter(path, "path");
                        return on0.d.e(this, path);
                    }

                    @NotNull
                    public abstract List<g0> list(@NotNull g0 dir) throws IOException;

                    @Nullable
                    public abstract List<g0> listOrNull(@NotNull g0 dir);

                    @NotNull
                    public Sequence<g0> listRecursively(@NotNull g0 dir, boolean followSymlinks) {
                        Intrinsics.checkNotNullParameter(dir, "dir");
                        return on0.d.f(this, dir, followSymlinks);
                    }

                    @NotNull
                    public final j metadata(@NotNull g0 path) throws IOException {
                        Intrinsics.checkNotNullParameter(path, "path");
                        return on0.d.g(this, path);
                    }

                    @Nullable
                    public abstract j metadataOrNull(@NotNull g0 path) throws IOException;

                    @NotNull
                    public abstract i openReadOnly(@NotNull g0 file) throws IOException;

                    @NotNull
                    public final i openReadWrite(@NotNull g0 file) throws IOException {
                        Intrinsics.checkNotNullParameter(file, "file");
                        return openReadWrite(file, false, false);
                    }

                    @NotNull
                    public abstract i openReadWrite(@NotNull g0 file, boolean mustCreate, boolean mustExist) throws IOException;

                    @NotNull
                    public final o0 sink(@NotNull g0 file) throws IOException {
                        Intrinsics.checkNotNullParameter(file, "file");
                        return sink(file, false);
                    }

                    @NotNull
                    public abstract o0 sink(@NotNull g0 file, boolean mustCreate) throws IOException;

                    @NotNull
                    public abstract q0 source(@NotNull g0 file) throws IOException;

                    public final void createDirectories(@NotNull g0 dir) throws IOException {
                        Intrinsics.checkNotNullParameter(dir, "dir");
                        createDirectories(dir, false);
                    }

                    public final void deleteRecursively(@NotNull g0 fileOrDirectory) throws IOException {
                        Intrinsics.checkNotNullParameter(fileOrDirectory, "fileOrDirectory");
                        deleteRecursively(fileOrDirectory, false);
                    }

                    @NotNull
                    public final Sequence<g0> listRecursively(@NotNull g0 dir) {
                        Intrinsics.checkNotNullParameter(dir, "dir");
                        return listRecursively(dir, false);
                    }
                }
