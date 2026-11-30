package okio;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004:\u0001\u000fB!\b\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lokio/e0;", "Lkotlin/collections/AbstractList;", "Lokio/g;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "", "byteStrings", "", "trie", "<init>", "([Lokio/g;[I)V", "", "index", "f", "(I)Lokio/g;", "a", "[Lokio/g;", "g", "()[Lokio/g;", "b", "[I", "h", "()[I", "getSize", "()I", "size", "c", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e0 extends AbstractList<g> implements RandomAccess {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final g[] byteStrings;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int[] trie;

    /* JADX INFO: renamed from: okio.e0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J[\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\u00142\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u0013\"\u00020\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u00020\u0004*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lokio/e0$a;", "", "<init>", "()V", "", "nodeOffset", "Lokio/e;", "node", "", "byteStringOffset", "", "Lokio/g;", "byteStrings", "fromIndex", "toIndex", "indexes", "", "a", "(JLokio/e;ILjava/util/List;IILjava/util/List;)V", "", "Lokio/e0;", "d", "([Lokio/g;)Lokio/e0;", "c", "(Lokio/e;)J", "intCount", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOptions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Options.kt\nokio/Options$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,238:1\n1#2:239\n13870#3,3:240\n73#4:243\n73#4:244\n*S KotlinDebug\n*F\n+ 1 Options.kt\nokio/Options$Companion\n*L\n48#1:240,3\n153#1:243\n210#1:244\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void a(long nodeOffset, e node, int byteStringOffset, List<? extends g> byteStrings, int fromIndex, int toIndex, List<Integer> indexes) throws IOException {
            int i;
            int i2;
            int i3;
            long j;
            int i4 = byteStringOffset;
            if (fromIndex >= toIndex) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            for (int i5 = fromIndex; i5 < toIndex; i5++) {
                if (byteStrings.get(i5).size() < i4) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            g gVar = byteStrings.get(fromIndex);
            g gVar2 = byteStrings.get(toIndex - 1);
            if (i4 == gVar.size()) {
                int iIntValue = indexes.get(fromIndex).intValue();
                int i6 = fromIndex + 1;
                g gVar3 = byteStrings.get(i6);
                i = i6;
                i2 = iIntValue;
                gVar = gVar3;
            } else {
                i = fromIndex;
                i2 = -1;
            }
            if (gVar.h(i4) == gVar2.h(i4)) {
                int iMin = Math.min(gVar.size(), gVar2.size());
                int i7 = 0;
                for (int i8 = i4; i8 < iMin && gVar.h(i8) == gVar2.h(i8); i8++) {
                    i7++;
                }
                long jC = nodeOffset + c(node) + ((long) 2) + ((long) i7) + 1;
                node.writeInt(-i7);
                node.writeInt(i2);
                int i9 = i4 + i7;
                while (i4 < i9) {
                    node.writeInt(gVar.h(i4) & 255);
                    i4++;
                }
                if (i + 1 == toIndex) {
                    if (i9 != byteStrings.get(i).size()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    node.writeInt(indexes.get(i).intValue());
                    return;
                } else {
                    e eVar = new e();
                    node.writeInt(((int) (c(eVar) + jC)) * (-1));
                    a(jC, eVar, i9, byteStrings, i, toIndex, indexes);
                    node.h1(eVar);
                    return;
                }
            }
            int i10 = 1;
            for (int i11 = i + 1; i11 < toIndex; i11++) {
                if (byteStrings.get(i11 - 1).h(i4) != byteStrings.get(i11).h(i4)) {
                    i10++;
                }
            }
            long jC2 = nodeOffset + c(node) + ((long) 2) + ((long) (i10 * 2));
            node.writeInt(i10);
            node.writeInt(i2);
            for (int i12 = i; i12 < toIndex; i12++) {
                byte bH = byteStrings.get(i12).h(i4);
                if (i12 == i || bH != byteStrings.get(i12 - 1).h(i4)) {
                    node.writeInt(bH & 255);
                }
            }
            e eVar2 = new e();
            while (i < toIndex) {
                byte bH2 = byteStrings.get(i).h(i4);
                int i13 = i + 1;
                int i14 = i13;
                while (true) {
                    if (i14 >= toIndex) {
                        i3 = toIndex;
                        break;
                    } else {
                        if (bH2 != byteStrings.get(i14).h(i4)) {
                            i3 = i14;
                            break;
                        }
                        i14++;
                    }
                }
                if (i13 == i3 && i4 + 1 == byteStrings.get(i).size()) {
                    node.writeInt(indexes.get(i).intValue());
                    j = jC2;
                } else {
                    node.writeInt(((int) (c(eVar2) + jC2)) * (-1));
                    j = jC2;
                    a(j, eVar2, i4 + 1, byteStrings, i, i3, indexes);
                }
                jC2 = j;
                i = i3;
            }
            node.h1(eVar2);
        }

        static /* synthetic */ void b(Companion companion, long j, e eVar, int i, List list, int i2, int i3, List list2, int i4, Object obj) throws IOException {
            if ((i4 & 1) != 0) {
                j = 0;
            }
            companion.a(j, eVar, (i4 & 4) != 0 ? 0 : i, list, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? list.size() : i3, list2);
        }

        private final long c(e eVar) {
            return eVar.getSize() / ((long) 4);
        }

        @JvmStatic
        public final e0 d(g... byteStrings) throws IOException {
            Intrinsics.checkNotNullParameter(byteStrings, "byteStrings");
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (byteStrings.length == 0) {
                return new e0(new g[0], new int[]{0, -1}, defaultConstructorMarker);
            }
            List mutableList = ArraysKt.toMutableList(byteStrings);
            CollectionsKt.sort(mutableList);
            int size = mutableList.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                arrayList.add(-1);
            }
            int length = byteStrings.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                arrayList.set(CollectionsKt.binarySearch$default(mutableList, byteStrings[i2], 0, 0, 6, (Object) null), Integer.valueOf(i3));
                i2++;
                i3++;
            }
            if (((g) mutableList.get(0)).size() <= 0) {
                throw new IllegalArgumentException("the empty byte string is not a supported option");
            }
            int i4 = 0;
            while (i4 < mutableList.size()) {
                g gVar = (g) mutableList.get(i4);
                int i5 = i4 + 1;
                int i6 = i5;
                while (i6 < mutableList.size()) {
                    g gVar2 = (g) mutableList.get(i6);
                    if (!gVar2.F(gVar)) {
                        break;
                    }
                    if (gVar2.size() == gVar.size()) {
                        throw new IllegalArgumentException(("duplicate option: " + gVar2).toString());
                    }
                    if (((Number) arrayList.get(i6)).intValue() > ((Number) arrayList.get(i4)).intValue()) {
                        mutableList.remove(i6);
                        ((Number) arrayList.remove(i6)).intValue();
                    } else {
                        i6++;
                    }
                }
                i4 = i5;
            }
            e eVar = new e();
            b(this, 0L, eVar, 0, mutableList, 0, 0, arrayList, 53, null);
            int iC = (int) c(eVar);
            int[] iArr = new int[iC];
            for (int i7 = 0; i7 < iC; i7++) {
                iArr[i7] = eVar.readInt();
            }
            Object[] objArrCopyOf = Arrays.copyOf(byteStrings, byteStrings.length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            return new e0((g[]) objArrCopyOf, iArr, defaultConstructorMarker);
        }

        private Companion() {
        }
    }

    public /* synthetic */ e0(g[] gVarArr, int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(gVarArr, iArr);
    }

    @JvmStatic
    public static final e0 m(g... gVarArr) {
        return INSTANCE.d(gVarArr);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof g) {
            return d((g) obj);
        }
        return false;
    }

    public /* bridge */ boolean d(g gVar) {
        return super.contains(gVar);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public g get(int index) {
        return this.byteStrings[index];
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final g[] getByteStrings() {
        return this.byteStrings;
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    /* JADX INFO: renamed from: getSize */
    public int get_size() {
        return this.byteStrings.length;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int[] getTrie() {
        return this.trie;
    }

    public /* bridge */ int i(g gVar) {
        return super.indexOf(gVar);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof g) {
            return i((g) obj);
        }
        return -1;
    }

    public /* bridge */ int j(g gVar) {
        return super.lastIndexOf(gVar);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof g) {
            return j((g) obj);
        }
        return -1;
    }

    private e0(g[] gVarArr, int[] iArr) {
        this.byteStrings = gVarArr;
        this.trie = iArr;
    }
}
