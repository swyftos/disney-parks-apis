package wn0;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import io.flutter.embedding.android.KeyboardMap;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import okhttp3.internal.ws.WebSocketProtocol;
import okio.BufferedSource;
import okio.a0;
import okio.g0;
import okio.t0;
import org.apache.tika.pipes.PipesConfigBase;
import rrdmyaixwdidvtq.C0150;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0000¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u00020\u0005*\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0017\u001a\u00020\u0013*\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a5\u0010\u001f\u001a\u00020\u001d*\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00192\u0018\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u0013\u0010!\u001a\u00020\u001d*\u00020\u0010H\u0000¢\u0006\u0004\b!\u0010\"\u001a\u001b\u0010$\u001a\u00020\u0005*\u00020\u00102\u0006\u0010#\u001a\u00020\u0005H\u0000¢\u0006\u0004\b$\u0010%\u001a\u001f\u0010&\u001a\u0004\u0018\u00010\u0005*\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b&\u0010%\u001a\u0017\u0010(\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u001cH\u0000¢\u0006\u0004\b(\u0010)\u001a!\u0010,\u001a\u0004\u0018\u00010\u001c2\u0006\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0019H\u0000¢\u0006\u0004\b,\u0010-\"\u0018\u00101\u001a\u00020.*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Lokio/g0;", "zipPath", "Lokio/k;", "fileSystem", "Lkotlin/Function1;", "Lwn0/o;", "", "predicate", "Lokio/t0;", "i", "(Lokio/g0;Lokio/k;Lkotlin/jvm/functions/Function1;)Lokio/t0;", "", "entries", "", "e", "(Ljava/util/List;)Ljava/util/Map;", "Lokio/BufferedSource;", "l", "(Lokio/BufferedSource;)Lwn0/o;", "Lwn0/i;", "o", "(Lokio/BufferedSource;)Lwn0/i;", "regularRecord", "t", "(Lokio/BufferedSource;Lwn0/i;)Lwn0/i;", "", "extraSize", "Lkotlin/Function2;", "", "", "block", "p", "(Lokio/BufferedSource;ILkotlin/jvm/functions/Function2;)V", "u", "(Lokio/BufferedSource;)V", "centralDirectoryZipEntry", "q", "(Lokio/BufferedSource;Lwn0/o;)Lwn0/o;", "r", "filetime", "g", "(J)J", "date", "time", "f", "(II)Ljava/lang/Long;", "", "h", "(I)Ljava/lang/String;", "hex", "okio"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nZipFiles.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZipFiles.kt\nokio/internal/ZipFilesKt\n+ 2 Okio.kt\nokio/Okio__OkioKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,503:1\n58#2,4:504\n58#2,4:508\n58#2,22:512\n66#2,10:534\n62#2,3:544\n77#2,3:547\n58#2,22:550\n66#2,10:572\n62#2,3:582\n77#2,3:585\n1056#3:588\n*S KotlinDebug\n*F\n+ 1 ZipFiles.kt\nokio/internal/ZipFilesKt\n*L\n66#1:504,4\n101#1:508,4\n109#1:512,22\n101#1:534,10\n101#1:544,3\n101#1:547,3\n125#1:550,22\n66#1:572,10\n66#1:582,3\n66#1:585,3\n155#1:588\n*E\n"})
public final class t {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 ZipFiles.kt\nokio/internal/ZipFilesKt\n*L\n1#1,328:1\n155#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(((o) t).getCanonicalPath(), ((o) t2).getCanonicalPath());
        }
    }

    private static final Map<g0, o> e(List<o> list) {
        g0 g0VarE = g0.Companion.e(g0.INSTANCE, Constants.SEPARATOR, false, 1, null);
        Map<g0, o> mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to(g0VarE, new o(g0VarE, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null)));
        for (o oVar : CollectionsKt.sortedWith(list, new a())) {
            if (mapMutableMapOf.put(oVar.getCanonicalPath(), oVar) == null) {
                while (true) {
                    g0 g0VarH = oVar.getCanonicalPath().h();
                    if (g0VarH == null) {
                        break;
                    }
                    o oVar2 = mapMutableMapOf.get(g0VarH);
                    if (oVar2 != null) {
                        oVar2.c().add(oVar.getCanonicalPath());
                        break;
                    }
                    o oVar3 = new o(g0VarH, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null);
                    mapMutableMapOf.put(g0VarH, oVar3);
                    oVar3.c().add(oVar.getCanonicalPath());
                    oVar = oVar3;
                }
            }
        }
        return mapMutableMapOf;
    }

    public static final Long f(int i, int i2) {
        if (i2 == -1) {
            return null;
        }
        return Long.valueOf(w.a(((i >> 9) & 127) + 1980, (i >> 5) & 15, i & 31, (i2 >> 11) & 31, (i2 >> 5) & 63, (i2 & 31) << 1));
    }

    public static final long g(long j) {
        return (j / ((long) PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS)) - 11644473600000L;
    }

    private static final String h(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("0x");
        String string = Integer.toString(i, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        return sb.toString();
    }

    public static final t0 i(g0 zipPath, okio.k fileSystem, Function1<? super o, Boolean> predicate) throws IOException {
        Throwable th;
        Throwable th2;
        Throwable th3;
        Intrinsics.checkNotNullParameter(zipPath, "zipPath");
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        okio.i iVarOpenReadOnly = fileSystem.openReadOnly(zipPath);
        try {
            long size = iVarOpenReadOnly.size() - ((long) 22);
            if (size < 0) {
                throw new IOException("not a zip: size=" + iVarOpenReadOnly.size());
            }
            long jMax = Math.max(size - 65536, 0L);
            do {
                BufferedSource bufferedSourceC = a0.c(iVarOpenReadOnly.A(size));
                try {
                    if (bufferedSourceC.b2() == 101010256) {
                        i iVarO = o(bufferedSourceC);
                        String strJ = bufferedSourceC.J(iVarO.getCommentByteCount());
                        bufferedSourceC.close();
                        long j = size - ((long) 20);
                        Throwable th4 = null;
                        if (j > 0) {
                            BufferedSource bufferedSourceC2 = a0.c(iVarOpenReadOnly.A(j));
                            try {
                                if (bufferedSourceC2.b2() == 117853008) {
                                    int iB2 = bufferedSourceC2.b2();
                                    long jE = bufferedSourceC2.E();
                                    if (bufferedSourceC2.b2() != 1 || iB2 != 0) {
                                        throw new IOException("unsupported zip: spanned");
                                    }
                                    BufferedSource bufferedSourceC3 = a0.c(iVarOpenReadOnly.A(jE));
                                    try {
                                        int iB3 = bufferedSourceC3.b2();
                                        if (iB3 != 101075792) {
                                            throw new IOException("bad zip: expected " + h(101075792) + " but was " + h(iB3));
                                        }
                                        iVarO = t(bufferedSourceC3, iVarO);
                                        Unit unit = Unit.INSTANCE;
                                        if (bufferedSourceC3 != null) {
                                            try {
                                                bufferedSourceC3.close();
                                            } catch (Throwable th5) {
                                                th3 = th5;
                                            }
                                        }
                                        th3 = null;
                                        if (th3 != null) {
                                            throw th3;
                                        }
                                    } catch (Throwable th6) {
                                        if (bufferedSourceC3 != null) {
                                            try {
                                                bufferedSourceC3.close();
                                                Unit unit2 = Unit.INSTANCE;
                                            } catch (Throwable th7) {
                                                try {
                                                    ExceptionsKt.addSuppressed(th6, th7);
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    iVarO = iVarO;
                                                    if (bufferedSourceC2 != null) {
                                                        try {
                                                            bufferedSourceC2.close();
                                                            Unit unit3 = Unit.INSTANCE;
                                                        } catch (Throwable th9) {
                                                            ExceptionsKt.addSuppressed(th, th9);
                                                        }
                                                    }
                                                    th2 = th;
                                                }
                                            }
                                        }
                                        th3 = th6;
                                        iVarO = iVarO;
                                    }
                                }
                                Unit unit4 = Unit.INSTANCE;
                                if (bufferedSourceC2 != null) {
                                    try {
                                        bufferedSourceC2.close();
                                    } catch (Throwable th10) {
                                        th2 = th10;
                                    }
                                }
                                th2 = null;
                            } catch (Throwable th11) {
                                th = th11;
                            }
                            if (th2 != null) {
                                throw th2;
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        BufferedSource bufferedSourceC4 = a0.c(iVarOpenReadOnly.A(iVarO.getCentralDirectoryOffset()));
                        try {
                            long entryCount = iVarO.getEntryCount();
                            for (long j2 = 0; j2 < entryCount; j2++) {
                                o oVarL = l(bufferedSourceC4);
                                if (oVarL.getOrg.apache.tika.mime.MimeTypesReaderMetKeys.MATCH_OFFSET_ATTR java.lang.String() >= iVarO.getCentralDirectoryOffset()) {
                                    throw new IOException("bad zip: local file header offset >= central directory offset");
                                }
                                if (predicate.invoke(oVarL).booleanValue()) {
                                    arrayList.add(oVarL);
                                }
                            }
                            Unit unit5 = Unit.INSTANCE;
                            if (bufferedSourceC4 != null) {
                                try {
                                    bufferedSourceC4.close();
                                } catch (Throwable th12) {
                                    th4 = th12;
                                }
                            }
                        } catch (Throwable th13) {
                            if (bufferedSourceC4 != null) {
                                try {
                                    bufferedSourceC4.close();
                                    Unit unit6 = Unit.INSTANCE;
                                } catch (Throwable th14) {
                                    ExceptionsKt.addSuppressed(th13, th14);
                                }
                            }
                            th4 = th13;
                        }
                        if (th4 != null) {
                            throw th4;
                        }
                        t0 t0Var = new t0(zipPath, fileSystem, e(arrayList), strJ);
                        if (iVarOpenReadOnly != null) {
                            try {
                                iVarOpenReadOnly.close();
                                Unit unit7 = Unit.INSTANCE;
                            } catch (Throwable unused) {
                            }
                        }
                        return t0Var;
                    }
                    bufferedSourceC.close();
                    size--;
                } catch (Throwable th15) {
                    bufferedSourceC.close();
                    throw th15;
                }
            } while (size >= jMax);
            throw new IOException("not a zip: end of central directory signature not found");
        } catch (Throwable th16) {
            if (iVarOpenReadOnly == null) {
                throw th16;
            }
            try {
                iVarOpenReadOnly.close();
                Unit unit8 = Unit.INSTANCE;
                throw th16;
            } catch (Throwable th17) {
                ExceptionsKt.addSuppressed(th16, th17);
                throw th16;
            }
        }
    }

    public static /* synthetic */ t0 j(g0 g0Var, okio.k kVar, Function1 function1, int i, Object obj) throws IOException {
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: wn0.r
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(t.k((o) obj2));
                }
            };
        }
        return i(g0Var, kVar, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(o it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final o l(final BufferedSource bufferedSource) throws IOException {
        Intrinsics.checkNotNullParameter(bufferedSource, "<this>");
        int iB2 = bufferedSource.b2();
        if (iB2 != 33639248) {
            throw new IOException("bad zip: expected " + h(33639248) + " but was " + h(iB2));
        }
        bufferedSource.skip(4L);
        short sD = bufferedSource.D();
        int i = sD & UShort.MAX_VALUE;
        if ((sD & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + h(i));
        }
        int iD = bufferedSource.D() & UShort.MAX_VALUE;
        int iD2 = bufferedSource.D() & UShort.MAX_VALUE;
        int iD3 = bufferedSource.D() & UShort.MAX_VALUE;
        long jB2 = ((long) bufferedSource.b2()) & KeyboardMap.kValueMask;
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = ((long) bufferedSource.b2()) & KeyboardMap.kValueMask;
        final Ref.LongRef longRef2 = new Ref.LongRef();
        longRef2.element = ((long) bufferedSource.b2()) & KeyboardMap.kValueMask;
        int iD4 = bufferedSource.D() & UShort.MAX_VALUE;
        int iD5 = bufferedSource.D() & UShort.MAX_VALUE;
        int iD6 = bufferedSource.D() & UShort.MAX_VALUE;
        bufferedSource.skip(8L);
        final Ref.LongRef longRef3 = new Ref.LongRef();
        longRef3.element = ((long) bufferedSource.b2()) & KeyboardMap.kValueMask;
        String strJ = bufferedSource.J(iD4);
        if (StringsKt.contains$default((CharSequence) strJ, (char) 0, false, 2, (Object) null)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        long j = longRef2.element == KeyboardMap.kValueMask ? 8 : 0L;
        if (longRef.element == KeyboardMap.kValueMask) {
            j += (long) 8;
        }
        if (longRef3.element == KeyboardMap.kValueMask) {
            j += (long) 8;
        }
        final long j2 = j;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        p(bufferedSource, iD5, new Function2() { // from class: wn0.q
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return t.m(booleanRef, j2, longRef2, bufferedSource, longRef, longRef3, objectRef, objectRef2, objectRef3, ((Integer) obj).intValue(), ((Long) obj2).longValue());
            }
        });
        if (j2 <= 0 || booleanRef.element) {
            return new o(g0.Companion.e(g0.INSTANCE, Constants.SEPARATOR, false, 1, null).l(strJ), StringsKt.endsWith$default(strJ, Constants.SEPARATOR, false, 2, (Object) null), bufferedSource.J(iD6), jB2, longRef.element, longRef2.element, iD, longRef3.element, iD3, iD2, (Long) objectRef.element, (Long) objectRef2.element, (Long) objectRef3.element, null, null, null, C0150.f179041F041F, null);
        }
        throw new IOException("bad zip: zip64 extra required but absent");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Ref.BooleanRef booleanRef, long j, Ref.LongRef longRef, final BufferedSource bufferedSource, Ref.LongRef longRef2, Ref.LongRef longRef3, final Ref.ObjectRef objectRef, final Ref.ObjectRef objectRef2, final Ref.ObjectRef objectRef3, int i, long j2) throws IOException {
        if (i != 1) {
            if (i == 10) {
                if (j2 < 4) {
                    throw new IOException("bad zip: NTFS extra too short");
                }
                bufferedSource.skip(4L);
                p(bufferedSource, (int) (j2 - 4), new Function2() { // from class: wn0.s
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return t.n(objectRef, bufferedSource, objectRef2, objectRef3, ((Integer) obj).intValue(), ((Long) obj2).longValue());
                    }
                });
            }
        } else {
            if (booleanRef.element) {
                throw new IOException("bad zip: zip64 extra repeated");
            }
            booleanRef.element = true;
            if (j2 < j) {
                throw new IOException("bad zip: zip64 extra too short");
            }
            long jE = longRef.element;
            if (jE == KeyboardMap.kValueMask) {
                jE = bufferedSource.E();
            }
            longRef.element = jE;
            longRef2.element = longRef2.element == KeyboardMap.kValueMask ? bufferedSource.E() : 0L;
            longRef3.element = longRef3.element == KeyboardMap.kValueMask ? bufferedSource.E() : 0L;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r2v6, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r6v4, types: [T, java.lang.Long] */
    public static final Unit n(Ref.ObjectRef objectRef, BufferedSource bufferedSource, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3, int i, long j) throws IOException {
        if (i == 1) {
            if (objectRef.element != 0) {
                throw new IOException("bad zip: NTFS extra attribute tag 0x0001 repeated");
            }
            if (j != 24) {
                throw new IOException("bad zip: NTFS extra attribute tag 0x0001 size != 24");
            }
            objectRef.element = Long.valueOf(bufferedSource.E());
            objectRef2.element = Long.valueOf(bufferedSource.E());
            objectRef3.element = Long.valueOf(bufferedSource.E());
        }
        return Unit.INSTANCE;
    }

    private static final i o(BufferedSource bufferedSource) throws IOException {
        int iD = bufferedSource.D() & UShort.MAX_VALUE;
        int iD2 = bufferedSource.D() & UShort.MAX_VALUE;
        long jD = bufferedSource.D() & UShort.MAX_VALUE;
        if (jD != (bufferedSource.D() & UShort.MAX_VALUE) || iD != 0 || iD2 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        bufferedSource.skip(4L);
        return new i(jD, KeyboardMap.kValueMask & ((long) bufferedSource.b2()), bufferedSource.D() & UShort.MAX_VALUE);
    }

    private static final void p(BufferedSource bufferedSource, int i, Function2<? super Integer, ? super Long, Unit> function2) throws IOException {
        long j = i;
        while (j != 0) {
            if (j < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int iD = bufferedSource.D() & UShort.MAX_VALUE;
            long jD = ((long) bufferedSource.D()) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
            long j2 = j - ((long) 4);
            if (j2 < jD) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            bufferedSource.t1(jD);
            long size = bufferedSource.getBufferField().getSize();
            function2.invoke(Integer.valueOf(iD), Long.valueOf(jD));
            long size2 = (bufferedSource.getBufferField().getSize() + jD) - size;
            if (size2 < 0) {
                throw new IOException("unsupported zip: too many bytes processed for " + iD);
            }
            if (size2 > 0) {
                bufferedSource.getBufferField().skip(size2);
            }
            j = j2 - jD;
        }
    }

    public static final o q(BufferedSource bufferedSource, o centralDirectoryZipEntry) throws IOException {
        Intrinsics.checkNotNullParameter(bufferedSource, "<this>");
        Intrinsics.checkNotNullParameter(centralDirectoryZipEntry, "centralDirectoryZipEntry");
        o oVarR = r(bufferedSource, centralDirectoryZipEntry);
        Intrinsics.checkNotNull(oVarR);
        return oVarR;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final o r(final BufferedSource bufferedSource, o oVar) throws IOException {
        int iB2 = bufferedSource.b2();
        if (iB2 != 67324752) {
            throw new IOException("bad zip: expected " + h(67324752) + " but was " + h(iB2));
        }
        bufferedSource.skip(2L);
        short sD = bufferedSource.D();
        int i = sD & UShort.MAX_VALUE;
        if ((sD & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + h(i));
        }
        bufferedSource.skip(18L);
        long jD = ((long) bufferedSource.D()) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
        int iD = bufferedSource.D() & UShort.MAX_VALUE;
        bufferedSource.skip(jD);
        if (oVar == null) {
            bufferedSource.skip(iD);
            return null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        p(bufferedSource, iD, new Function2() { // from class: wn0.p
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return t.s(bufferedSource, objectRef, objectRef2, objectRef3, ((Integer) obj).intValue(), ((Long) obj2).longValue());
            }
        });
        return oVar.a((Integer) objectRef.element, (Integer) objectRef2.element, (Integer) objectRef3.element);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r10v2, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r13v6, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v5, types: [T, java.lang.Integer] */
    public static final Unit s(BufferedSource bufferedSource, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3, int i, long j) throws IOException {
        if (i == 21589) {
            if (j < 1) {
                throw new IOException("bad zip: extended timestamp extra too short");
            }
            byte b = bufferedSource.readByte();
            boolean z = (b & 1) == 1;
            boolean z2 = (b & 2) == 2;
            boolean z3 = (b & 4) == 4;
            long j2 = z ? 5L : 1L;
            if (z2) {
                j2 += 4;
            }
            if (z3) {
                j2 += 4;
            }
            if (j < j2) {
                throw new IOException("bad zip: extended timestamp extra too short");
            }
            if (z) {
                objectRef.element = Integer.valueOf(bufferedSource.b2());
            }
            if (z2) {
                objectRef2.element = Integer.valueOf(bufferedSource.b2());
            }
            if (z3) {
                objectRef3.element = Integer.valueOf(bufferedSource.b2());
            }
        }
        return Unit.INSTANCE;
    }

    private static final i t(BufferedSource bufferedSource, i iVar) throws IOException {
        bufferedSource.skip(12L);
        int iB2 = bufferedSource.b2();
        int iB3 = bufferedSource.b2();
        long jE = bufferedSource.E();
        if (jE != bufferedSource.E() || iB2 != 0 || iB3 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        bufferedSource.skip(8L);
        return new i(jE, bufferedSource.E(), iVar.getCommentByteCount());
    }

    public static final void u(BufferedSource bufferedSource) throws IOException {
        Intrinsics.checkNotNullParameter(bufferedSource, "<this>");
        r(bufferedSource, null);
    }
}
