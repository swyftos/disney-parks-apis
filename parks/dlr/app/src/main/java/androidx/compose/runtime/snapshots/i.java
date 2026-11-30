package androidx.compose.runtime.snapshots;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010(\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\b\u0001\u0018\u0000 '2\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001:\u0001!B5\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0002j\u0002`\u0003\u0012\u000e\u0010\t\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\r2\n\u0010\f\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\u00002\n\u0010\f\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u00002\n\u0010\f\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0000¢\u0006\u0004\b\u0017\u0010\u0015J\u001a\u0010\u0019\u001a\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0018H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00060\u0002j\u0002`\u00032\n\u0010\u001b\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"R\u0018\u0010\u0006\u001a\u00060\u0002j\u0002`\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u001c\u0010\t\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Landroidx/compose/runtime/snapshots/i;", "", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "upperSet", "lowerSet", "lowerBound", "", "Landroidx/compose/runtime/snapshots/SnapshotIdArray;", "belowBound", "<init>", "(JJJ[J)V", "id", "", "l", "(J)Z", "p", "(J)Landroidx/compose/runtime/snapshots/i;", "k", "ids", "j", "(Landroidx/compose/runtime/snapshots/i;)Landroidx/compose/runtime/snapshots/i;", "bits", "o", "", "iterator", "()Ljava/util/Iterator;", "default", "m", "(J)J", "", "toString", "()Ljava/lang/String;", "a", "J", "b", "c", "d", "[J", "e", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotIdSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotIdSet.kt\nandroidx/compose/runtime/snapshots/SnapshotIdSet\n+ 2 SnapshotId.jvm.kt\nandroidx/compose/runtime/snapshots/SnapshotId_jvmKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,315:1\n274#1,7:355\n281#1,4:366\n288#1,8:371\n276#1:379\n274#1,7:380\n281#1,4:391\n288#1,8:396\n276#1:404\n274#1,7:405\n281#1,4:416\n288#1,8:421\n276#1:429\n274#1,7:430\n281#1,4:441\n288#1,8:446\n276#1:454\n274#1,7:455\n281#1,4:466\n288#1,8:471\n276#1:479\n280#1:480\n281#1,4:485\n288#1,8:490\n38#2:316\n34#2:317\n46#2:318\n34#2:319\n46#2:320\n34#2:321\n38#2:323\n34#2:324\n46#2:325\n34#2:326\n46#2:327\n34#2:328\n36#2,9:329\n34#2,7:338\n31#2:345\n36#2:346\n36#2:347\n143#2:348\n38#2:349\n34#2:350\n46#2:351\n34#2:352\n46#2:353\n34#2:354\n83#2,4:362\n36#2:370\n83#2,4:387\n36#2:395\n83#2,4:412\n36#2:420\n83#2,4:437\n36#2:445\n83#2,4:462\n36#2:470\n83#2,4:481\n36#2:489\n83#2,4:498\n36#2:502\n36#2:503\n68#2:504\n36#2:505\n36#2:506\n1#3:322\n1557#4:507\n1628#4,3:508\n*S KotlinDebug\n*F\n+ 1 SnapshotIdSet.kt\nandroidx/compose/runtime/snapshots/SnapshotIdSet\n*L\n198#1:355,7\n198#1:366,4\n198#1:371,8\n198#1:379\n218#1:380,7\n218#1:391,4\n218#1:396,8\n218#1:404\n222#1:405,7\n222#1:416,4\n222#1:421,8\n222#1:429\n242#1:430,7\n242#1:441,4\n242#1:446,8\n242#1:454\n245#1:455,7\n245#1:466,4\n245#1:471,8\n245#1:479\n275#1:480\n275#1:485,4\n275#1:490,8\n55#1:316\n56#1:317\n57#1:318\n58#1:319\n59#1:320\n60#1:321\n67#1:323\n68#1:324\n69#1:325\n78#1:326\n79#1:327\n88#1:328\n96#1:329,9\n97#1:338,7\n99#1:345\n106#1:346\n117#1:347\n131#1:348\n147#1:349\n148#1:350\n149#1:351\n158#1:352\n159#1:353\n168#1:354\n198#1:362,4\n198#1:370\n218#1:387,4\n218#1:395\n222#1:412,4\n222#1:420\n242#1:437,4\n242#1:445\n245#1:462,4\n245#1:470\n275#1:481,4\n275#1:489\n280#1:498,4\n284#1:502\n291#1:503\n299#1:504\n300#1:505\n301#1:506\n306#1:507\n306#1:508,3\n*E\n"})
public final class i implements Iterable<Long>, KMappedMarker {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private static final i f4846f = new i(0, 0, 0, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long upperSet;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long lowerSet;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long lowerBound;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final long[] belowBound;

    /* JADX INFO: renamed from: androidx.compose.runtime.snapshots.i$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/runtime/snapshots/i$a;", "", "<init>", "()V", "Landroidx/compose/runtime/snapshots/i;", "EMPTY", "Landroidx/compose/runtime/snapshots/i;", "a", "()Landroidx/compose/runtime/snapshots/i;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final i a() {
            return i.f4846f;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\f\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1", f = "SnapshotIdSet.kt", i = {0, 0, 1, 1, 2, 2}, l = {252, 256, 263}, m = "invokeSuspend", n = {"$this$sequence", "$this$forEach$iv", "$this$sequence", "index", "$this$sequence", "index"}, s = {"L$0", "L$1", "L$0", "I$0", "L$0", "I$0"})
    @SourceDebugExtension({"SMAP\nSnapshotIdSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotIdSet.kt\nandroidx/compose/runtime/snapshots/SnapshotIdSet$iterator$1\n+ 2 SnapshotId.jvm.kt\nandroidx/compose/runtime/snapshots/SnapshotId_jvmKt\n*L\n1#1,315:1\n83#2,4:316\n36#2:320\n36#2:321\n*S KotlinDebug\n*F\n+ 1 SnapshotIdSet.kt\nandroidx/compose/runtime/snapshots/SnapshotIdSet$iterator$1\n*L\n252#1:316,4\n256#1:320\n263#1:321\n*E\n"})
    static final class b extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Long>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f4851o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f4852p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f4853q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f4854r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private /* synthetic */ Object f4855s;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = i.this.new b(continuation);
            bVar.f4855s = obj;
            return bVar;
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00c8  */
        /* JADX WARN: Code duplicated, block: B:38:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:41:0x00f2  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0079 -> B:19:0x007d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009b -> B:30:0x00b8). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00b5 -> B:30:0x00b8). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00d3 -> B:43:0x00f4). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00f2 -> B:42:0x00f3). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 249
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.i.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(SequenceScope<? super Long> sequenceScope, Continuation<? super Unit> continuation) {
            return create(sequenceScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private i(long j6, long j7, long j8, long[] jArr) {
        this.upperSet = j6;
        this.lowerSet = j7;
        this.lowerBound = j8;
        this.belowBound = jArr;
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<Long> iterator() {
        return SequencesKt.sequence(new b(null)).iterator();
    }

    @NotNull
    public final i j(@NotNull i ids) {
        i iVar = f4846f;
        if (ids == iVar) {
            return this;
        }
        if (this == iVar) {
            return iVar;
        }
        long j6 = ids.lowerBound;
        long j7 = this.lowerBound;
        if (j6 == j7) {
            long[] jArr = ids.belowBound;
            long[] jArr2 = this.belowBound;
            if (jArr == jArr2) {
                return new i((~ids.upperSet) & this.upperSet, this.lowerSet & (~ids.lowerSet), j7, jArr2);
            }
        }
        long[] jArr3 = ids.belowBound;
        if (jArr3 != null) {
            for (long j8 : jArr3) {
                this = this.k(j8);
            }
        }
        if (ids.lowerSet != 0) {
            for (int i6 = 0; i6 < 64; i6++) {
                if ((ids.lowerSet & (1 << i6)) != 0) {
                    this = this.k(ids.lowerBound + ((long) i6));
                }
            }
        }
        if (ids.upperSet != 0) {
            for (int i7 = 0; i7 < 64; i7++) {
                if ((ids.upperSet & (1 << i7)) != 0) {
                    this = this.k(ids.lowerBound + ((long) i7) + ((long) 64));
                }
            }
        }
        return this;
    }

    @NotNull
    public final i k(long id) {
        long[] jArr;
        int iA;
        long j6 = id - this.lowerBound;
        long j7 = 0;
        if (Intrinsics.compare(j6, j7) >= 0 && Intrinsics.compare(j6, 64) < 0) {
            long j8 = 1 << ((int) j6);
            long j9 = this.lowerSet;
            if ((j9 & j8) != 0) {
                return new i(this.upperSet, j9 & (~j8), this.lowerBound, this.belowBound);
            }
        } else if (Intrinsics.compare(j6, 64) >= 0 && Intrinsics.compare(j6, 128) < 0) {
            long j10 = 1 << (((int) j6) - 64);
            long j11 = this.upperSet;
            if ((j11 & j10) != 0) {
                return new i(j11 & (~j10), this.lowerSet, this.lowerBound, this.belowBound);
            }
        } else if (Intrinsics.compare(j6, j7) < 0 && (jArr = this.belowBound) != null && (iA = y1.i.a(jArr, id)) >= 0) {
            return new i(this.upperSet, this.lowerSet, this.lowerBound, y1.i.e(jArr, iA));
        }
        return this;
    }

    public final boolean l(long id) {
        long[] jArr;
        long j6 = id - this.lowerBound;
        long j7 = 0;
        if (Intrinsics.compare(j6, j7) >= 0 && Intrinsics.compare(j6, 64) < 0) {
            return ((1 << ((int) j6)) & this.lowerSet) != 0;
        }
        if (Intrinsics.compare(j6, 64) < 0 || Intrinsics.compare(j6, 128) >= 0) {
            return Intrinsics.compare(j6, j7) <= 0 && (jArr = this.belowBound) != null && y1.i.a(jArr, id) >= 0;
        }
        return ((1 << (((int) j6) - 64)) & this.upperSet) != 0;
    }

    public final long m(long j6) {
        long[] jArr = this.belowBound;
        if (jArr != null) {
            return jArr[0];
        }
        long j7 = this.lowerSet;
        if (j7 != 0) {
            return this.lowerBound + ((long) Long.numberOfTrailingZeros(j7));
        }
        long j8 = this.upperSet;
        return j8 != 0 ? this.lowerBound + ((long) 64) + ((long) Long.numberOfTrailingZeros(j8)) : j6;
    }

    @NotNull
    public final i o(@NotNull i bits) {
        i iVar = f4846f;
        if (bits == iVar) {
            return this;
        }
        if (this == iVar) {
            return bits;
        }
        long j6 = bits.lowerBound;
        long j7 = this.lowerBound;
        if (j6 == j7) {
            long[] jArr = bits.belowBound;
            long[] jArr2 = this.belowBound;
            if (jArr == jArr2) {
                return new i(bits.upperSet | this.upperSet, this.lowerSet | bits.lowerSet, j7, jArr2);
            }
        }
        int i6 = 0;
        if (this.belowBound == null) {
            long[] jArr3 = this.belowBound;
            if (jArr3 != null) {
                for (long j8 : jArr3) {
                    bits = bits.p(j8);
                }
            }
            if (this.lowerSet != 0) {
                for (int i7 = 0; i7 < 64; i7++) {
                    if ((this.lowerSet & (1 << i7)) != 0) {
                        bits = bits.p(this.lowerBound + ((long) i7));
                    }
                }
            }
            if (this.upperSet != 0) {
                while (i6 < 64) {
                    if ((this.upperSet & (1 << i6)) != 0) {
                        bits = bits.p(this.lowerBound + ((long) i6) + ((long) 64));
                    }
                    i6++;
                }
            }
            return bits;
        }
        long[] jArr4 = bits.belowBound;
        if (jArr4 != null) {
            for (long j9 : jArr4) {
                this = this.p(j9);
            }
        }
        if (bits.lowerSet != 0) {
            for (int i8 = 0; i8 < 64; i8++) {
                if ((bits.lowerSet & (1 << i8)) != 0) {
                    this = this.p(bits.lowerBound + ((long) i8));
                }
            }
        }
        if (bits.upperSet != 0) {
            while (i6 < 64) {
                if ((bits.upperSet & (1 << i6)) != 0) {
                    this = this.p(bits.lowerBound + ((long) i6) + ((long) 64));
                }
                i6++;
            }
        }
        return this;
    }

    @NotNull
    public final i p(long id) {
        long j6;
        long j7;
        long[] jArrB;
        long j8 = id - this.lowerBound;
        long j9 = 0;
        if (Intrinsics.compare(j8, j9) < 0 || Intrinsics.compare(j8, 64) >= 0) {
            long j10 = 64;
            if (Intrinsics.compare(j8, j10) < 0 || Intrinsics.compare(j8, 128) >= 0) {
                long j11 = 128;
                if (Intrinsics.compare(j8, j11) < 0) {
                    long[] jArr = this.belowBound;
                    if (jArr == null) {
                        return new i(this.upperSet, this.lowerSet, this.lowerBound, new long[]{id});
                    }
                    int iA = y1.i.a(jArr, id);
                    if (iA < 0) {
                        return new i(this.upperSet, this.lowerSet, this.lowerBound, y1.i.d(jArr, -(iA + 1), id));
                    }
                } else if (!l(id)) {
                    long j12 = this.upperSet;
                    long j13 = this.lowerSet;
                    long j14 = this.lowerBound;
                    long j15 = 1;
                    long j16 = ((id + j15) / j10) * j10;
                    if (Intrinsics.compare(j16, j9) < 0) {
                        j16 = (Long.MAX_VALUE - j11) + j15;
                    }
                    y1.h hVar = null;
                    long j17 = j12;
                    while (true) {
                        if (Intrinsics.compare(j14, j16) >= 0) {
                            j6 = j13;
                            j7 = j14;
                            break;
                        }
                        if (j13 != 0) {
                            if (hVar == null) {
                                hVar = new y1.h(this.belowBound);
                            }
                            int i6 = 0;
                            while (i6 < 64) {
                                long j18 = j13;
                                if ((j13 & (1 << i6)) != 0) {
                                    hVar.a(((long) i6) + j14);
                                }
                                i6++;
                                j13 = j18;
                            }
                        }
                        if (j17 == 0) {
                            j7 = j16;
                            j6 = 0;
                            break;
                        }
                        j14 += j10;
                        j13 = j17;
                        j17 = 0;
                    }
                    if (hVar == null || (jArrB = hVar.b()) == null) {
                        jArrB = this.belowBound;
                    }
                    return new i(j17, j6, j7, jArrB).p(id);
                }
            } else {
                long j19 = 1 << (((int) j8) - 64);
                long j20 = this.upperSet;
                if ((j20 & j19) == 0) {
                    return new i(j20 | j19, this.lowerSet, this.lowerBound, this.belowBound);
                }
            }
        } else {
            long j21 = 1 << ((int) j8);
            long j22 = this.lowerSet;
            if ((j22 & j21) == 0) {
                return new i(this.upperSet, j22 | j21, this.lowerBound, this.belowBound);
            }
        }
        return this;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(this, 10));
        Iterator<Long> it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next().longValue()));
        }
        sb.append(y1.b.d(arrayList, null, null, null, 0, null, null, 63, null));
        sb.append(']');
        return sb.toString();
    }
}
