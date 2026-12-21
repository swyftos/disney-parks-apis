package Eb;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import p144kotlin.Metadata;
import p144kotlin.collections.AbstractC4410d;
import p144kotlin.collections.C4416j;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: Options.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004:\u0001\u001aB!\b\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"LEb/q;", "Lkotlin/collections/d;", "LEb/g;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "", "byteStrings", "", "trie", "<init>", "([LEb/g;[I)V", "", "index", "i", "(I)LEb/g;", "b", "[LEb/g;", "j", "()[LEb/g;", "c", "[I", "k", "()[I", "d", "()I", "size", "a", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class q extends AbstractC4410d<g> implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final g[] byteStrings;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int[] trie;

    /* JADX INFO: renamed from: Eb.q$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Options.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J[\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\u00142\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u0013\"\u00020\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u00020\u0004*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"LEb/q$a;", "", "<init>", "()V", "", "nodeOffset", "LEb/d;", "node", "", "byteStringOffset", "", "LEb/g;", "byteStrings", "fromIndex", "toIndex", "indexes", "Lza/G;", "a", "(JLEb/d;ILjava/util/List;IILjava/util/List;)V", "", "LEb/q;", "d", "([LEb/g;)LEb/q;", "c", "(LEb/d;)J", "intCount", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        private final void a(long nodeOffset, C0797d node, int byteStringOffset, List<? extends g> byteStrings, int fromIndex, int toIndex, List<Integer> indexes) throws IOException {
            int i10;
            int i11;
            int i12;
            long j10;
            int i13 = byteStringOffset;
            if (fromIndex >= toIndex) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            for (int i14 = fromIndex; i14 < toIndex; i14++) {
                if (byteStrings.get(i14).x() < i13) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            g gVar = byteStrings.get(fromIndex);
            g gVar2 = byteStrings.get(toIndex - 1);
            if (i13 == gVar.x()) {
                int iIntValue = indexes.get(fromIndex).intValue();
                int i15 = fromIndex + 1;
                g gVar3 = byteStrings.get(i15);
                i10 = i15;
                i11 = iIntValue;
                gVar = gVar3;
            } else {
                i10 = fromIndex;
                i11 = -1;
            }
            if (gVar.j(i13) == gVar2.j(i13)) {
                int iMin = Math.min(gVar.x(), gVar2.x());
                int i16 = 0;
                for (int i17 = i13; i17 < iMin && gVar.j(i17) == gVar2.j(i17); i17++) {
                    i16++;
                }
                long jC = nodeOffset + c(node) + ((long) 2) + ((long) i16) + 1;
                node.w(-i16);
                node.w(i11);
                int i18 = i13 + i16;
                while (i13 < i18) {
                    node.w(gVar.j(i13) & 255);
                    i13++;
                }
                if (i10 + 1 == toIndex) {
                    if (i18 != byteStrings.get(i10).x()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    node.w(indexes.get(i10).intValue());
                    return;
                } else {
                    C0797d c0797d = new C0797d();
                    node.w(((int) (c(c0797d) + jC)) * (-1));
                    a(jC, c0797d, i18, byteStrings, i10, toIndex, indexes);
                    node.k0(c0797d);
                    return;
                }
            }
            int i19 = 1;
            for (int i20 = i10 + 1; i20 < toIndex; i20++) {
                if (byteStrings.get(i20 - 1).j(i13) != byteStrings.get(i20).j(i13)) {
                    i19++;
                }
            }
            long jC2 = nodeOffset + c(node) + ((long) 2) + ((long) (i19 * 2));
            node.w(i19);
            node.w(i11);
            for (int i21 = i10; i21 < toIndex; i21++) {
                byte bJ = byteStrings.get(i21).j(i13);
                if (i21 == i10 || bJ != byteStrings.get(i21 - 1).j(i13)) {
                    node.w(bJ & 255);
                }
            }
            C0797d c0797d2 = new C0797d();
            while (i10 < toIndex) {
                byte bJ2 = byteStrings.get(i10).j(i13);
                int i22 = i10 + 1;
                int i23 = i22;
                while (true) {
                    if (i23 >= toIndex) {
                        i12 = toIndex;
                        break;
                    } else {
                        if (bJ2 != byteStrings.get(i23).j(i13)) {
                            i12 = i23;
                            break;
                        }
                        i23++;
                    }
                }
                if (i22 == i12 && i13 + 1 == byteStrings.get(i10).x()) {
                    node.w(indexes.get(i10).intValue());
                    j10 = jC2;
                } else {
                    node.w(((int) (c(c0797d2) + jC2)) * (-1));
                    j10 = jC2;
                    a(j10, c0797d2, i13 + 1, byteStrings, i10, i12, indexes);
                }
                jC2 = j10;
                i10 = i12;
            }
            node.k0(c0797d2);
        }

        static /* synthetic */ void b(Companion companion, long j10, C0797d c0797d, int i10, List list, int i11, int i12, List list2, int i13, Object obj) throws IOException {
            if ((i13 & 1) != 0) {
                j10 = 0;
            }
            companion.a(j10, c0797d, (i13 & 4) != 0 ? 0 : i10, list, (i13 & 16) != 0 ? 0 : i11, (i13 & 32) != 0 ? list.size() : i12, list2);
        }

        private final long c(C0797d c0797d) {
            return c0797d.getSize() / ((long) 4);
        }

        public final q d(g... byteStrings) throws IOException {
            C4448t.f(byteStrings, "byteStrings");
            C4440k c4440k = null;
            int i10 = 0;
            if (byteStrings.length == 0) {
                return new q(new g[0], new int[]{0, -1}, c4440k);
            }
            List listU0 = C4416j.u0(byteStrings);
            C4423q.z(listU0);
            ArrayList arrayList = new ArrayList(byteStrings.length);
            for (g gVar : byteStrings) {
                arrayList.add(-1);
            }
            Integer[] numArr = (Integer[]) arrayList.toArray(new Integer[0]);
            List listQ = C4423q.q(Arrays.copyOf(numArr, numArr.length));
            int length = byteStrings.length;
            int i11 = 0;
            int i12 = 0;
            while (i11 < length) {
                listQ.set(C4423q.j(listU0, byteStrings[i11], 0, 0, 6, null), Integer.valueOf(i12));
                i11++;
                i12++;
            }
            if (((g) listU0.get(0)).x() <= 0) {
                throw new IllegalArgumentException("the empty byte string is not a supported option");
            }
            int i13 = 0;
            while (i13 < listU0.size()) {
                g gVar2 = (g) listU0.get(i13);
                int i14 = i13 + 1;
                int i15 = i14;
                while (i15 < listU0.size()) {
                    g gVar3 = (g) listU0.get(i15);
                    if (!gVar3.y(gVar2)) {
                        break;
                    }
                    if (gVar3.x() == gVar2.x()) {
                        throw new IllegalArgumentException(("duplicate option: " + gVar3).toString());
                    }
                    if (((Number) listQ.get(i15)).intValue() > ((Number) listQ.get(i13)).intValue()) {
                        listU0.remove(i15);
                        listQ.remove(i15);
                    } else {
                        i15++;
                    }
                }
                i13 = i14;
            }
            C0797d c0797d = new C0797d();
            b(this, 0L, c0797d, 0, listU0, 0, 0, listQ, 53, null);
            int[] iArr = new int[(int) c(c0797d)];
            while (!c0797d.u0()) {
                iArr[i10] = c0797d.readInt();
                i10++;
            }
            Object[] objArrCopyOf = Arrays.copyOf(byteStrings, byteStrings.length);
            C4448t.e(objArrCopyOf, "copyOf(this, size)");
            return new q((g[]) objArrCopyOf, iArr, c4440k);
        }

        private Companion() {
        }
    }

    public /* synthetic */ q(g[] gVarArr, int[] iArr, C4440k c4440k) {
        this(gVarArr, iArr);
    }

    public static final q t(g... gVarArr) {
        return INSTANCE.d(gVarArr);
    }

    @Override // p144kotlin.collections.AbstractC4408b, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof g) {
            return h((g) obj);
        }
        return false;
    }

    @Override // p144kotlin.collections.AbstractC4408b
    /* JADX INFO: renamed from: d */
    public int get_size() {
        return this.byteStrings.length;
    }

    public /* bridge */ boolean h(g gVar) {
        return super.contains(gVar);
    }

    @Override // p144kotlin.collections.AbstractC4410d, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public g get(int index) {
        return this.byteStrings[index];
    }

    @Override // p144kotlin.collections.AbstractC4410d, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof g) {
            return r((g) obj);
        }
        return -1;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final g[] getByteStrings() {
        return this.byteStrings;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int[] getTrie() {
        return this.trie;
    }

    @Override // p144kotlin.collections.AbstractC4410d, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof g) {
            return s((g) obj);
        }
        return -1;
    }

    public /* bridge */ int r(g gVar) {
        return super.indexOf(gVar);
    }

    public /* bridge */ int s(g gVar) {
        return super.lastIndexOf(gVar);
    }

    private q(g[] gVarArr, int[] iArr) {
        this.byteStrings = gVarArr;
        this.trie = iArr;
    }
}
