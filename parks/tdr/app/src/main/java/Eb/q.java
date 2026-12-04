package Eb;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.AbstractC1308d;
import p032kotlin.collections.C1314j;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: Options.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004:\u0001\u001aB!\b\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"LEb/q;", "Lkotlin/collections/d;", "LEb/g;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "", "byteStrings", "", "trie", "<init>", "([LEb/g;[I)V", "", "index", "i", "(I)LEb/g;", "b", "[LEb/g;", "k", "()[LEb/g;", "c", "[I", "n", "()[I", "d", "()I", "size", "a", "okio"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 8, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class q extends AbstractC1308d<g> implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final g[] byteStrings;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int[] trie;

    /* JADX INFO: renamed from: Eb.q$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Options.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J[\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\u00142\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u0013\"\u00020\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u00020\u0004*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"LEb/q$a;", "", "<init>", "()V", "", "nodeOffset", "LEb/d;", "node", "", "byteStringOffset", "", "LEb/g;", "byteStrings", "fromIndex", "toIndex", "indexes", "Lza/G;", "a", "(JLEb/d;ILjava/util/List;IILjava/util/List;)V", "", "LEb/q;", "d", "([LEb/g;)LEb/q;", "c", "(LEb/d;)J", "intCount", "okio"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 8, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        private final void a(long nodeOffset, C0325d node, int byteStringOffset, List<? extends g> byteStrings, int fromIndex, int toIndex, List<Integer> indexes) throws IOException {
            int i;
            int i2;
            int i3;
            long j;
            int i4 = byteStringOffset;
            if (fromIndex >= toIndex) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            for (int i5 = fromIndex; i5 < toIndex; i5++) {
                if (byteStrings.get(i5).x() < i4) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            g gVar = byteStrings.get(fromIndex);
            g gVar2 = byteStrings.get(toIndex - 1);
            if (i4 == gVar.x()) {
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
            if (gVar.j(i4) == gVar2.j(i4)) {
                int iMin = Math.min(gVar.x(), gVar2.x());
                int i7 = 0;
                for (int i8 = i4; i8 < iMin && gVar.j(i8) == gVar2.j(i8); i8++) {
                    i7++;
                }
                long jC = nodeOffset + c(node) + ((long) 2) + ((long) i7) + 1;
                node.v(-i7);
                node.v(i2);
                int i10 = i4 + i7;
                while (i4 < i10) {
                    node.v(gVar.j(i4) & 255);
                    i4++;
                }
                if (i + 1 == toIndex) {
                    if (i10 != byteStrings.get(i).x()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    node.v(indexes.get(i).intValue());
                    return;
                } else {
                    C0325d c0325d = new C0325d();
                    node.v(((int) (c(c0325d) + jC)) * (-1));
                    a(jC, c0325d, i10, byteStrings, i, toIndex, indexes);
                    node.h0(c0325d);
                    return;
                }
            }
            int i11 = 1;
            for (int i12 = i + 1; i12 < toIndex; i12++) {
                if (byteStrings.get(i12 - 1).j(i4) != byteStrings.get(i12).j(i4)) {
                    i11++;
                }
            }
            long jC2 = nodeOffset + c(node) + ((long) 2) + ((long) (i11 * 2));
            node.v(i11);
            node.v(i2);
            for (int i13 = i; i13 < toIndex; i13++) {
                byte bJ = byteStrings.get(i13).j(i4);
                if (i13 == i || bJ != byteStrings.get(i13 - 1).j(i4)) {
                    node.v(bJ & 255);
                }
            }
            C0325d c0325d2 = new C0325d();
            while (i < toIndex) {
                byte bJ2 = byteStrings.get(i).j(i4);
                int i14 = i + 1;
                int i15 = i14;
                while (true) {
                    if (i15 >= toIndex) {
                        i3 = toIndex;
                        break;
                    } else {
                        if (bJ2 != byteStrings.get(i15).j(i4)) {
                            i3 = i15;
                            break;
                        }
                        i15++;
                    }
                }
                if (i14 == i3 && i4 + 1 == byteStrings.get(i).x()) {
                    node.v(indexes.get(i).intValue());
                    j = jC2;
                } else {
                    node.v(((int) (c(c0325d2) + jC2)) * (-1));
                    j = jC2;
                    a(j, c0325d2, i4 + 1, byteStrings, i, i3, indexes);
                }
                jC2 = j;
                i = i3;
            }
            node.h0(c0325d2);
        }

        static /* synthetic */ void b(Companion companion, long j, C0325d c0325d, int i, List list, int i2, int i3, List list2, int i4, Object obj) throws IOException {
            if ((i4 & 1) != 0) {
                j = 0;
            }
            companion.a(j, c0325d, (i4 & 4) != 0 ? 0 : i, list, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? list.size() : i3, list2);
        }

        private final long c(C0325d c0325d) {
            return c0325d.getSize() / ((long) 4);
        }

        public final q d(g... byteStrings) throws IOException {
            C1346t.f(byteStrings, "byteStrings");
            C1338k c1338k = null;
            int i = 0;
            if (byteStrings.length == 0) {
                return new q(new g[0], new int[]{0, -1}, c1338k);
            }
            List listU0 = C1314j.u0(byteStrings);
            C1321q.z(listU0);
            ArrayList arrayList = new ArrayList(byteStrings.length);
            for (g gVar : byteStrings) {
                arrayList.add(-1);
            }
            Integer[] numArr = (Integer[]) arrayList.toArray(new Integer[0]);
            List listQ = C1321q.q(Arrays.copyOf(numArr, numArr.length));
            int length = byteStrings.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                listQ.set(C1321q.j(listU0, byteStrings[i2], 0, 0, 6, null), Integer.valueOf(i3));
                i2++;
                i3++;
            }
            if (((g) listU0.get(0)).x() <= 0) {
                throw new IllegalArgumentException("the empty byte string is not a supported option");
            }
            int i4 = 0;
            while (i4 < listU0.size()) {
                g gVar2 = (g) listU0.get(i4);
                int i5 = i4 + 1;
                int i6 = i5;
                while (i6 < listU0.size()) {
                    g gVar3 = (g) listU0.get(i6);
                    if (!gVar3.y(gVar2)) {
                        break;
                    }
                    if (gVar3.x() == gVar2.x()) {
                        throw new IllegalArgumentException(("duplicate option: " + gVar3).toString());
                    }
                    if (((Number) listQ.get(i6)).intValue() > ((Number) listQ.get(i4)).intValue()) {
                        listU0.remove(i6);
                        listQ.remove(i6);
                    } else {
                        i6++;
                    }
                }
                i4 = i5;
            }
            C0325d c0325d = new C0325d();
            b(this, 0L, c0325d, 0, listU0, 0, 0, listQ, 53, null);
            int[] iArr = new int[(int) c(c0325d)];
            while (!c0325d.r0()) {
                iArr[i] = c0325d.readInt();
                i++;
            }
            Object[] objArrCopyOf = Arrays.copyOf(byteStrings, byteStrings.length);
            C1346t.e(objArrCopyOf, "copyOf(this, size)");
            return new q((g[]) objArrCopyOf, iArr, c1338k);
        }

        private Companion() {
        }
    }

    public /* synthetic */ q(g[] gVarArr, int[] iArr, C1338k c1338k) {
        this(gVarArr, iArr);
    }

    public static final q t(g... gVarArr) {
        return INSTANCE.d(gVarArr);
    }

    @Override // p032kotlin.collections.AbstractC1306b, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof g) {
            return h((g) obj);
        }
        return false;
    }

    @Override // p032kotlin.collections.AbstractC1306b
    /* JADX INFO: renamed from: d */
    public int get_size() {
        return this.byteStrings.length;
    }

    public /* bridge */ boolean h(g gVar) {
        return super.contains(gVar);
    }

    @Override // p032kotlin.collections.AbstractC1308d, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public g get(int index) {
        return this.byteStrings[index];
    }

    @Override // p032kotlin.collections.AbstractC1308d, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof g) {
            return r((g) obj);
        }
        return -1;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final g[] getByteStrings() {
        return this.byteStrings;
    }

    @Override // p032kotlin.collections.AbstractC1308d, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof g) {
            return s((g) obj);
        }
        return -1;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final int[] getTrie() {
        return this.trie;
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
