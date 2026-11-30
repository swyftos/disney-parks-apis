package androidx.collection;

import androidx.core.app.NotificationCompat;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ULong;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\b\t\n\u0002\u0010\u001e\n\u0002\b\t\n\u0002\u0010#\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010!\u001a\u00020\u001a2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f¢\u0006\u0004\b!\u0010\"J\u001e\u0010#\u001a\u00020\u00072\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0086\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0004\b%\u0010\u001cJ\u0018\u0010&\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b&\u0010\u001eJ\u001b\u0010'\u001a\u00020\u001a2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f¢\u0006\u0004\b'\u0010\"J\u001e\u0010(\u001a\u00020\u00072\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0086\u0002¢\u0006\u0004\b(\u0010$J\u001b\u0010*\u001a\u00020\u001a2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000)¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u0003H\u0001¢\u0006\u0004\b-\u0010\u0006J\r\u0010.\u001a\u00020\u0007¢\u0006\u0004\b.\u0010\fJ\u000f\u0010/\u001a\u00020\u0007H\u0000¢\u0006\u0004\b/\u0010\fJ\u000f\u00100\u001a\u00020\u0007H\u0000¢\u0006\u0004\b0\u0010\fJ\u0017\u00102\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u0003H\u0000¢\u0006\u0004\b2\u0010\u0006J\u0013\u00104\u001a\b\u0012\u0004\u0012\u00028\u000003¢\u0006\u0004\b4\u00105R\u0016\u00107\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u00106¨\u00068"}, d2 = {"Landroidx/collection/r0;", "E", "Landroidx/collection/c1;", "", "initialCapacity", "<init>", "(I)V", "", "s", "capacity", "r", "q", "()V", "element", "m", "(Ljava/lang/Object;)I", "hash1", "n", "(I)I", "", "mapping", "p", "([J)V", "", "o", "([I)V", "", "g", "(Ljava/lang/Object;)Z", "w", "(Ljava/lang/Object;)V", "", "elements", "h", "(Ljava/lang/Iterable;)Z", "v", "(Ljava/lang/Iterable;)V", "x", "u", "y", "t", "", "B", "(Ljava/util/Collection;)Z", "index", "z", "k", "i", "l", "newCapacity", "A", "", "j", "()Ljava/util/Set;", "I", "growthLimit", "collection"}, k = 1, mv = {1, NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrderedScatterSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderedScatterSet.kt\nandroidx/collection/MutableOrderedScatterSet\n+ 2 RuntimeHelpers.kt\nandroidx/collection/internal/RuntimeHelpersKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 SieveCache.kt\nandroidx/collection/SieveCacheKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 9 OrderedScatterSet.kt\nandroidx/collection/OrderedScatterSet\n+ 10 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 11 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,1511:1\n1033#1:1524\n1035#1,2:1526\n1038#1,6:1529\n1033#1:1535\n1035#1,2:1537\n1038#1,6:1540\n1046#1,3:1839\n1049#1:1843\n1051#1,2:1845\n1054#1,5:1848\n1060#1,5:1854\n59#2,5:1512\n1#3:1517\n1254#4,6:1518\n1399#4:1574\n1270#4:1578\n1165#4,3:1596\n1179#4:1600\n1175#4:1603\n1372#4,3:1607\n1386#4,3:1611\n1312#4:1615\n1303#4:1617\n1297#4:1618\n1309#4:1623\n1393#4:1625\n1165#4,3:1635\n1179#4:1639\n1175#4:1642\n1372#4,3:1646\n1386#4,3:1650\n1312#4:1654\n1303#4:1656\n1297#4:1657\n1309#4:1662\n1393#4:1664\n1399#4:1701\n1270#4:1705\n1399#4:1729\n1270#4:1733\n1399#4:1750\n1270#4:1754\n1399#4:1771\n1270#4:1775\n1399#4:1792\n1270#4:1796\n1399#4:1813\n1270#4:1817\n1230#4:1827\n1254#4,6:1828\n1242#4:1834\n1241#4,4:1835\n1254#4,6:1865\n1165#4,3:1871\n1175#4:1874\n1179#4:1875\n1372#4,3:1876\n1386#4,3:1879\n1312#4:1882\n1303#4:1883\n1297#4:1884\n1309#4:1885\n1393#4:1886\n1265#4:1887\n1220#4:1888\n1262#4:1889\n1220#4:1890\n1230#4:1891\n1254#4,6:1892\n1242#4:1898\n1241#4,4:1899\n1372#4,3:1903\n1399#4:1906\n1297#4:1907\n1144#4,14:1909\n1220#4:1923\n1165#4,3:1924\n1175#4:1927\n1179#4:1928\n1254#4,6:1929\n1220#4:1936\n1179#4:1937\n1254#4,6:1938\n1254#4,6:1944\n1179#4:1955\n1254#4,6:1956\n1268#4:1967\n1220#4:1968\n1165#4,3:1969\n1175#4:1972\n1179#4:1973\n1230#4:1974\n1254#4,6:1975\n1242#4:1981\n1241#4,4:1982\n1111#5:1525\n1114#5:1528\n1111#5:1536\n1114#5:1539\n1123#5:1559\n1123#5:1686\n1123#5:1842\n1127#5:1844\n1117#5:1847\n1114#5:1853\n1111#5:1859\n1114#5:1860\n1123#5:1861\n1127#5:1862\n1117#5:1863\n1114#5:1864\n1127#5:1908\n1132#5:1935\n1144#5:1950\n1138#5:1951\n1141#5:1952\n1132#5:1953\n1132#5:1954\n1144#5:1962\n1138#5:1963\n1135#5:1964\n1132#5:1965\n1132#5:1966\n1123#5:1986\n1127#5:1987\n1096#5,2:1988\n1147#5:1990\n1098#5,2:1991\n1147#5:1993\n1147#5:1994\n1147#5:1995\n1123#5:1996\n1127#5:1997\n1103#5,4:1998\n13309#6,2:1546\n13309#6,2:1673\n1855#7,2:1548\n1855#7,2:1677\n1313#8,2:1550\n1313#8,2:1675\n301#9,7:1552\n308#9,4:1560\n510#9:1595\n511#9:1599\n513#9,2:1601\n515#9,3:1604\n518#9:1610\n519#9:1614\n520#9:1616\n521#9,4:1619\n527#9:1624\n528#9,8:1626\n510#9:1634\n511#9:1638\n513#9,2:1640\n515#9,3:1643\n518#9:1649\n519#9:1653\n520#9:1655\n521#9,4:1658\n527#9:1663\n528#9,8:1665\n301#9,7:1679\n308#9,4:1687\n269#9,7:1722\n280#9,3:1730\n283#9,9:1734\n269#9,7:1743\n280#9,3:1751\n283#9,9:1755\n269#9,7:1764\n280#9,3:1772\n283#9,9:1776\n269#9,7:1785\n280#9,3:1793\n283#9,9:1797\n269#9,7:1806\n280#9,3:1814\n283#9,9:1818\n231#10,3:1564\n200#10,7:1567\n211#10,3:1575\n214#10,9:1579\n234#10:1588\n231#10,3:1691\n200#10,7:1694\n211#10,3:1702\n214#10,9:1706\n234#10:1715\n287#11,6:1589\n287#11,6:1716\n*S KotlinDebug\n*F\n+ 1 OrderedScatterSet.kt\nandroidx/collection/MutableOrderedScatterSet\n*L\n635#1:1524\n635#1:1526,2\n635#1:1529,6\n647#1:1535\n647#1:1537,2\n647#1:1540,6\n1029#1:1839,3\n1029#1:1843\n1029#1:1845,2\n1029#1:1848,5\n1029#1:1854,5\n587#1:1512,5\n616#1:1518,6\n770#1:1574\n770#1:1578\n790#1:1596,3\n790#1:1600\n790#1:1603\n790#1:1607,3\n790#1:1611,3\n790#1:1615\n790#1:1617\n790#1:1618\n790#1:1623\n790#1:1625\n804#1:1635,3\n804#1:1639\n804#1:1642\n804#1:1646,3\n804#1:1650,3\n804#1:1654\n804#1:1656\n804#1:1657\n804#1:1662\n804#1:1664\n924#1:1701\n924#1:1705\n939#1:1729\n939#1:1733\n956#1:1750\n956#1:1754\n973#1:1771\n973#1:1775\n991#1:1792\n991#1:1796\n1011#1:1813\n1011#1:1817\n1026#1:1827\n1026#1:1828,6\n1026#1:1834\n1026#1:1835,4\n1071#1:1865,6\n1087#1:1871,3\n1088#1:1874\n1089#1:1875\n1096#1:1876,3\n1097#1:1879,3\n1098#1:1882\n1099#1:1883\n1099#1:1884\n1103#1:1885\n1106#1:1886\n1115#1:1887\n1115#1:1888\n1121#1:1889\n1121#1:1890\n1122#1:1891\n1122#1:1892,6\n1122#1:1898\n1122#1:1899,4\n1136#1:1903,3\n1137#1:1906\n1139#1:1907\n1250#1:1909,14\n1256#1:1923\n1270#1:1924,3\n1271#1:1927\n1282#1:1928\n1283#1:1929,6\n1297#1:1936\n1300#1:1937\n1301#1:1938,6\n1302#1:1944,6\n1321#1:1955\n1322#1:1956,6\n1377#1:1967\n1377#1:1968\n1379#1:1969,3\n1380#1:1972\n1382#1:1973\n1382#1:1974\n1382#1:1975,6\n1382#1:1981\n1382#1:1982,4\n635#1:1525\n635#1:1528\n647#1:1536\n647#1:1539\n761#1:1559\n915#1:1686\n1029#1:1842\n1029#1:1844\n1029#1:1847\n1029#1:1853\n1033#1:1859\n1036#1:1860\n1048#1:1861\n1049#1:1862\n1052#1:1863\n1058#1:1864\n1173#1:1908\n1287#1:1935\n1311#1:1950\n1313#1:1951\n1314#1:1952\n1316#1:1953\n1318#1:1954\n1333#1:1962\n1335#1:1963\n1336#1:1964\n1338#1:1965\n1342#1:1966\n1397#1:1986\n1398#1:1987\n1399#1:1988,2\n1399#1:1990\n1399#1:1991,2\n1399#1:1993\n1401#1:1994\n1402#1:1995\n1409#1:1996\n1410#1:1997\n1411#1:1998,4\n734#1:1546,2\n888#1:1673,2\n743#1:1548,2\n906#1:1677,2\n752#1:1550,2\n897#1:1675,2\n761#1:1552,7\n761#1:1560,4\n790#1:1595\n790#1:1599\n790#1:1601,2\n790#1:1604,3\n790#1:1610\n790#1:1614\n790#1:1616\n790#1:1619,4\n790#1:1624\n790#1:1626,8\n804#1:1634\n804#1:1638\n804#1:1640,2\n804#1:1643,3\n804#1:1649\n804#1:1653\n804#1:1655\n804#1:1658,4\n804#1:1663\n804#1:1665,8\n915#1:1679,7\n915#1:1687,4\n939#1:1722,7\n939#1:1730,3\n939#1:1734,9\n956#1:1743,7\n956#1:1751,3\n956#1:1755,9\n973#1:1764,7\n973#1:1772,3\n973#1:1776,9\n991#1:1785,7\n991#1:1793,3\n991#1:1797,9\n1011#1:1806,7\n1011#1:1814,3\n1011#1:1818,9\n770#1:1564,3\n770#1:1567,7\n770#1:1575,3\n770#1:1579,9\n770#1:1588\n924#1:1691,3\n924#1:1694,7\n924#1:1702,3\n924#1:1706,9\n924#1:1715\n779#1:1589,6\n933#1:1716,6\n*E\n"})
public final class r0<E> extends c1<E> {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int growthLimit;

    public /* synthetic */ r0(int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 6 : i6);
    }

    private final int m(E element) {
        int iHashCode = (element != null ? element.hashCode() : 0) * (-862048943);
        int i6 = iHashCode ^ (iHashCode << 16);
        int i7 = i6 >>> 7;
        int i8 = i6 & 127;
        int i9 = this._capacity;
        int i10 = i7 & i9;
        int i11 = 0;
        while (true) {
            long[] jArr = this.metadata;
            int i12 = i10 >> 3;
            int i13 = (i10 & 7) << 3;
            long j6 = ((jArr[i12 + 1] << (64 - i13)) & ((-i13) >> 63)) | (jArr[i12] >>> i13);
            long j7 = i8;
            int i14 = i8;
            long j8 = j6 ^ (j7 * 72340172838076673L);
            for (long j9 = (~j8) & (j8 - 72340172838076673L) & (-9187201950435737472L); j9 != 0; j9 &= j9 - 1) {
                int iNumberOfTrailingZeros = (i10 + (Long.numberOfTrailingZeros(j9) >> 3)) & i9;
                if (Intrinsics.areEqual(this.elements[iNumberOfTrailingZeros], element)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j6) << 6) & j6 & (-9187201950435737472L)) != 0) {
                int iN = n(i7);
                if (this.growthLimit == 0 && ((this.metadata[iN >> 3] >> ((iN & 7) << 3)) & 255) != 254) {
                    i();
                    iN = n(i7);
                }
                this._size++;
                int i15 = this.growthLimit;
                long[] jArr2 = this.metadata;
                int i16 = iN >> 3;
                long j10 = jArr2[i16];
                int i17 = (iN & 7) << 3;
                this.growthLimit = i15 - (((j10 >> i17) & 255) == 128 ? 1 : 0);
                int i18 = this._capacity;
                long j11 = ((~(255 << i17)) & j10) | (j7 << i17);
                jArr2[i16] = j11;
                jArr2[(((iN - 7) & i18) + (i18 & 7)) >> 3] = j11;
                return iN;
            }
            i11 += 8;
            i10 = (i10 + i11) & i9;
            i8 = i14;
        }
    }

    private final int n(int hash1) {
        int i6 = this._capacity;
        int i7 = hash1 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr = this.metadata;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j6 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j7 = j6 & ((~j6) << 7) & (-9187201950435737472L);
            if (j7 != 0) {
                return (i7 + (Long.numberOfTrailingZeros(j7) >> 3)) & i6;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
        }
    }

    private final void o(int[] mapping) {
        long[] jArr = this.nodes;
        int length = jArr.length;
        int i6 = 0;
        while (true) {
            int i7 = Integer.MAX_VALUE;
            if (i6 >= length) {
                break;
            }
            long j6 = jArr[i6];
            int i8 = (int) ((j6 >> 31) & 2147483647L);
            int i9 = (int) (j6 & 2147483647L);
            long j7 = ((j6 & (-4611686018427387904L)) | ((long) (i8 == Integer.MAX_VALUE ? Integer.MAX_VALUE : mapping[i8]))) << 31;
            if (i9 != Integer.MAX_VALUE) {
                i7 = mapping[i9];
            }
            jArr[i6] = j7 | ((long) i7);
            i6++;
        }
        int i10 = this.head;
        if (i10 != Integer.MAX_VALUE) {
            this.head = mapping[i10];
        }
        int i11 = this.tail;
        if (i11 != Integer.MAX_VALUE) {
            this.tail = mapping[i11];
        }
    }

    private final void p(long[] mapping) {
        long[] jArr = this.nodes;
        int length = jArr.length;
        int i6 = 0;
        while (true) {
            int i7 = Integer.MAX_VALUE;
            if (i6 >= length) {
                break;
            }
            long j6 = jArr[i6];
            int i8 = (int) ((j6 >> 31) & 2147483647L);
            int i9 = (int) (j6 & 2147483647L);
            long j7 = ((j6 & (-4611686018427387904L)) | ((long) (i8 == Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) (mapping[i8] & 4294967295L)))) << 31;
            if (i9 != Integer.MAX_VALUE) {
                i7 = (int) (4294967295L & mapping[i9]);
            }
            jArr[i6] = ((long) i7) | j7;
            i6++;
        }
        int i10 = this.head;
        if (i10 != Integer.MAX_VALUE) {
            this.head = (int) (mapping[i10] & 4294967295L);
        }
        int i11 = this.tail;
        if (i11 != Integer.MAX_VALUE) {
            this.tail = (int) (mapping[i11] & 4294967295L);
        }
    }

    private final void q() {
        this.growthLimit = g1.b(get_capacity()) - this._size;
    }

    private final void r(int capacity) {
        long[] jArr;
        if (capacity == 0) {
            jArr = g1.f2577a;
        } else {
            long[] jArr2 = new long[((capacity + 15) & (-8)) >> 3];
            ArraysKt.fill$default(jArr2, -9187201950435737472L, 0, 0, 6, (Object) null);
            jArr = jArr2;
        }
        this.metadata = jArr;
        int i6 = capacity >> 3;
        long j6 = 255 << ((capacity & 7) << 3);
        jArr[i6] = (jArr[i6] & (~j6)) | j6;
        q();
    }

    private final void s(int initialCapacity) {
        long[] jArrA;
        int iMax = initialCapacity > 0 ? Math.max(7, g1.e(initialCapacity)) : 0;
        this._capacity = iMax;
        r(iMax);
        this.elements = iMax == 0 ? y.a.f22849c : new Object[iMax];
        if (iMax == 0) {
            jArrA = k1.a();
        } else {
            long[] jArr = new long[iMax];
            ArraysKt.fill$default(jArr, 4611686018427387903L, 0, 0, 6, (Object) null);
            jArrA = jArr;
        }
        this.nodes = jArrA;
    }

    public final void A(int newCapacity) {
        long[] jArr = this.metadata;
        Object[] objArr = this.elements;
        long[] jArr2 = this.nodes;
        int i6 = this._capacity;
        int[] iArr = new int[i6];
        s(newCapacity);
        long[] jArr3 = this.metadata;
        Object[] objArr2 = this.elements;
        long[] jArr4 = this.nodes;
        int i7 = this._capacity;
        int i8 = 0;
        while (i8 < i6) {
            if (((jArr[i8 >> 3] >> ((i8 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i8];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i9 = iHashCode ^ (iHashCode << 16);
                int iN = n(i9 >>> 7);
                long j6 = i9 & 127;
                int i10 = iN >> 3;
                int i11 = (iN & 7) << 3;
                long j7 = (jArr3[i10] & (~(255 << i11))) | (j6 << i11);
                jArr3[i10] = j7;
                jArr3[(((iN - 7) & i7) + (i7 & 7)) >> 3] = j7;
                objArr2[iN] = obj;
                jArr4[iN] = jArr2[i8];
                iArr[i8] = iN;
            }
            i8++;
            jArr = jArr;
            objArr = objArr;
        }
        o(iArr);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0054 A[LOOP:0: B:5:0x0016->B:17:0x0054, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0057 A[EDGE_INSN: B:24:0x0057->B:18:0x0057 BREAK  A[LOOP:0: B:5:0x0016->B:17:0x0054], SYNTHETIC] */
    public final boolean B(@NotNull Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Object[] objArr = this.elements;
        int i6 = this._size;
        long[] jArr = this.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i7 = 0;
            while (true) {
                long j6 = jArr[i7];
                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i7 != length) {
                        break;
                        break;
                    }
                    i7++;
                } else {
                    int i8 = 8 - ((~(i7 - length)) >>> 31);
                    for (int i9 = 0; i9 < i8; i9++) {
                        if ((255 & j6) < 128) {
                            int i10 = (i7 << 3) + i9;
                            if (!CollectionsKt.contains(elements, objArr[i10])) {
                                z(i10);
                            }
                        }
                        j6 >>= 8;
                    }
                    if (i8 != 8) {
                        break;
                    }
                    if (i7 != length) {
                        break;
                    }
                    i7++;
                }
            }
        }
        return i6 != this._size;
    }

    public final boolean g(E element) {
        int i6 = get_size();
        int iM = m(element);
        this.elements[iM] = element;
        long[] jArr = this.nodes;
        int i7 = this.head;
        jArr[iM] = (((long) i7) & 2147483647L) | 4611686016279904256L;
        if (i7 != Integer.MAX_VALUE) {
            jArr[i7] = ((((long) iM) & 2147483647L) << 31) | (jArr[i7] & (-4611686016279904257L));
        }
        this.head = iM;
        if (this.tail == Integer.MAX_VALUE) {
            this.tail = iM;
        }
        return get_size() != i6;
    }

    public final boolean h(@NotNull Iterable<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        int i6 = get_size();
        v(elements);
        return i6 != get_size();
    }

    public final void i() {
        if (this._capacity <= 8 || Long.compareUnsigned(ULong.constructor-impl(ULong.constructor-impl(this._size) * 32), ULong.constructor-impl(ULong.constructor-impl(this._capacity) * 25)) > 0) {
            A(g1.d(this._capacity));
        } else {
            l();
        }
    }

    @NotNull
    public final Set<E> j() {
        return new s0(this);
    }

    public final void k() {
        this._size = 0;
        long[] jArr = this.metadata;
        if (jArr != g1.f2577a) {
            ArraysKt.fill$default(jArr, -9187201950435737472L, 0, 0, 6, (Object) null);
            long[] jArr2 = this.metadata;
            int i6 = this._capacity;
            int i7 = i6 >> 3;
            long j6 = 255 << ((i6 & 7) << 3);
            jArr2[i7] = (jArr2[i7] & (~j6)) | j6;
        }
        ArraysKt.fill(this.elements, (Object) null, 0, this._capacity);
        ArraysKt.fill$default(this.nodes, 4611686018427387903L, 0, 0, 6, (Object) null);
        this.head = Integer.MAX_VALUE;
        this.tail = Integer.MAX_VALUE;
        q();
    }

    public final void l() {
        int i6;
        long[] jArr = this.metadata;
        if (jArr == null) {
            return;
        }
        int i7 = this._capacity;
        Object[] objArr = this.elements;
        long[] jArr2 = this.nodes;
        long[] jArr3 = new long[i7];
        long j6 = 9223372034707292159L;
        int i8 = 0;
        ArraysKt.fill(jArr3, 9223372034707292159L, 0, i7);
        int i9 = (i7 + 7) >> 3;
        for (int i10 = 0; i10 < i9; i10++) {
            long j7 = jArr[i10] & (-9187201950435737472L);
            jArr[i10] = (-72340172838076674L) & ((~j7) + (j7 >>> 7));
        }
        int lastIndex = ArraysKt.getLastIndex(jArr);
        int i11 = lastIndex - 1;
        jArr[i11] = (jArr[i11] & 72057594037927935L) | (-72057594037927936L);
        jArr[lastIndex] = jArr[0];
        int i12 = 0;
        while (i12 != i7) {
            int i13 = i12 >> 3;
            int i14 = (i12 & 7) << 3;
            long j8 = (jArr[i13] >> i14) & 255;
            if (j8 != 128 && j8 == 254) {
                Object obj = objArr[i12];
                int iHashCode = (obj != null ? obj.hashCode() : i8) * (-862048943);
                int i15 = iHashCode ^ (iHashCode << 16);
                int i16 = i15 >>> 7;
                long j9 = j6;
                int iN = n(i16);
                int i17 = i16 & i7;
                if (((iN - i17) & i7) / 8 == ((i12 - i17) & i7) / 8) {
                    jArr[i13] = (((long) (i15 & 127)) << i14) | (jArr[i13] & (~(255 << i14)));
                    if (jArr3[i12] == j9) {
                        long j10 = i12;
                        jArr3[i12] = j10 | (j10 << 32);
                    }
                    jArr[jArr.length - 1] = jArr[i8];
                    i12++;
                    j6 = j9;
                } else {
                    int i18 = iN >> 3;
                    long j11 = jArr[i18];
                    int i19 = (iN & 7) << 3;
                    int i20 = i8;
                    if (((j11 >> i19) & 255) == 128) {
                        int i21 = i12;
                        jArr[i18] = (j11 & (~(255 << i19))) | (((long) (i15 & 127)) << i19);
                        jArr[i13] = (jArr[i13] & (~(255 << i14))) | (128 << i14);
                        objArr[iN] = objArr[i21];
                        objArr[i21] = null;
                        jArr2[iN] = jArr2[i21];
                        jArr2[i21] = 4611686018427387903L;
                        int i22 = (int) ((jArr3[i21] >> 32) & 4294967295L);
                        if (i22 != Integer.MAX_VALUE) {
                            jArr3[i22] = (jArr3[i22] & (-4294967296L)) | ((long) iN);
                            jArr3[i21] = (jArr3[i21] & 4294967295L) | (-4294967296L);
                        } else {
                            jArr3[i21] = (((long) Integer.MAX_VALUE) << 32) | ((long) iN);
                        }
                        i6 = i21;
                        jArr3[iN] = ((long) Integer.MAX_VALUE) | (((long) i6) << 32);
                    } else {
                        jArr[i18] = (((long) (i15 & 127)) << i19) | (j11 & (~(255 << i19)));
                        Object obj2 = objArr[iN];
                        objArr[iN] = objArr[i12];
                        objArr[i12] = obj2;
                        long j12 = jArr2[iN];
                        jArr2[iN] = jArr2[i12];
                        jArr2[i12] = j12;
                        int i23 = (int) ((jArr3[i12] >> 32) & 4294967295L);
                        if (i23 != Integer.MAX_VALUE) {
                            long j13 = iN;
                            jArr3[i23] = (jArr3[i23] & (-4294967296L)) | j13;
                            jArr3[i12] = (jArr3[i12] & 4294967295L) | (j13 << 32);
                        } else {
                            long j14 = iN;
                            jArr3[i12] = j14 | (j14 << 32);
                            i23 = i12;
                        }
                        jArr3[iN] = (((long) i23) << 32) | ((long) i12);
                        i6 = i12 - 1;
                    }
                    jArr[jArr.length - 1] = jArr[i20];
                    i12 = i6 + 1;
                    j6 = j9;
                    i8 = i20;
                }
            } else {
                i12++;
            }
        }
        q();
        p(jArr3);
    }

    public final void t(@NotNull Iterable<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator<? extends E> it = elements.iterator();
        while (it.hasNext()) {
            u(it.next());
        }
    }

    public final void u(E element) {
        int iNumberOfTrailingZeros;
        int i6 = 0;
        int iHashCode = (element != null ? element.hashCode() : 0) * (-862048943);
        int i7 = iHashCode ^ (iHashCode << 16);
        int i8 = i7 & 127;
        int i9 = this._capacity;
        int i10 = i7 >>> 7;
        loop0: while (true) {
            int i11 = i10 & i9;
            long[] jArr = this.metadata;
            int i12 = i11 >> 3;
            int i13 = (i11 & 7) << 3;
            long j6 = ((jArr[i12 + 1] << (64 - i13)) & ((-i13) >> 63)) | (jArr[i12] >>> i13);
            long j7 = (((long) i8) * 72340172838076673L) ^ j6;
            for (long j8 = (~j7) & (j7 - 72340172838076673L) & (-9187201950435737472L); j8 != 0; j8 &= j8 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j8) >> 3) + i11) & i9;
                if (Intrinsics.areEqual(this.elements[iNumberOfTrailingZeros], element)) {
                    break loop0;
                }
            }
            if ((j6 & ((~j6) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            } else {
                i6 += 8;
                i10 = i11 + i6;
            }
        }
        if (iNumberOfTrailingZeros >= 0) {
            z(iNumberOfTrailingZeros);
        }
    }

    public final void v(@NotNull Iterable<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator<? extends E> it = elements.iterator();
        while (it.hasNext()) {
            w(it.next());
        }
    }

    public final void w(E element) {
        int iM = m(element);
        this.elements[iM] = element;
        long[] jArr = this.nodes;
        int i6 = this.head;
        jArr[iM] = (((long) i6) & 2147483647L) | 4611686016279904256L;
        if (i6 != Integer.MAX_VALUE) {
            jArr[i6] = ((((long) iM) & 2147483647L) << 31) | (jArr[i6] & (-4611686016279904257L));
        }
        this.head = iM;
        if (this.tail == Integer.MAX_VALUE) {
            this.tail = iM;
        }
    }

    public final boolean x(E element) {
        int iNumberOfTrailingZeros;
        int iHashCode = (element != null ? element.hashCode() : 0) * (-862048943);
        int i6 = iHashCode ^ (iHashCode << 16);
        int i7 = i6 & 127;
        int i8 = this._capacity;
        int i9 = (i6 >>> 7) & i8;
        int i10 = 0;
        loop0: while (true) {
            long[] jArr = this.metadata;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            long j6 = ((jArr[i11 + 1] << (64 - i12)) & ((-i12) >> 63)) | (jArr[i11] >>> i12);
            long j7 = (((long) i7) * 72340172838076673L) ^ j6;
            for (long j8 = (~j7) & (j7 - 72340172838076673L) & (-9187201950435737472L); j8 != 0; j8 &= j8 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j8) >> 3) + i9) & i8;
                if (Intrinsics.areEqual(this.elements[iNumberOfTrailingZeros], element)) {
                    break loop0;
                }
            }
            if ((j6 & ((~j6) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i10 += 8;
            i9 = (i9 + i10) & i8;
        }
        boolean z5 = iNumberOfTrailingZeros >= 0;
        if (z5) {
            z(iNumberOfTrailingZeros);
        }
        return z5;
    }

    public final boolean y(@NotNull Iterable<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        int i6 = get_size();
        t(elements);
        return i6 != get_size();
    }

    @PublishedApi
    public final void z(int index) {
        this._size--;
        long[] jArr = this.metadata;
        int i6 = this._capacity;
        int i7 = index >> 3;
        int i8 = (index & 7) << 3;
        long j6 = (jArr[i7] & (~(255 << i8))) | (254 << i8);
        jArr[i7] = j6;
        jArr[(((index - 7) & i6) + (i6 & 7)) >> 3] = j6;
        this.elements[index] = null;
        long[] jArr2 = this.nodes;
        long j7 = jArr2[index];
        int i9 = (int) ((j7 >> 31) & 2147483647L);
        int i10 = (int) (j7 & 2147483647L);
        if (i9 != Integer.MAX_VALUE) {
            jArr2[i9] = (jArr2[i9] & (-2147483648L)) | (((long) i10) & 2147483647L);
        } else {
            this.head = i10;
        }
        if (i10 != Integer.MAX_VALUE) {
            jArr2[i10] = ((((long) i9) & 2147483647L) << 31) | (jArr2[i10] & (-4611686016279904257L));
        } else {
            this.tail = i9;
        }
        jArr2[index] = 4611686018427387903L;
    }

    public r0(int i6) {
        super(null);
        if (!(i6 >= 0)) {
            y.d.a("Capacity must be a positive value.");
        }
        s(g1.f(i6));
    }
}
