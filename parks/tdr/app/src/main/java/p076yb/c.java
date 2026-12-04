package p076yb;

import Eb.A;
import Eb.C0325d;
import Eb.f;
import Eb.g;
import Eb.n;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1314j;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p053rb.d;

/* JADX INFO: compiled from: Hpack.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\n\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R#\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u000e\u0010\b¨\u0006\u0015"}, d2 = {"Lyb/c;", "", "<init>", "()V", "", "LEb/g;", "", "d", "()Ljava/util/Map;", "name", "a", "(LEb/g;)LEb/g;", "", "Lyb/b;", "b", "[Lyb/b;", "c", "()[Lyb/b;", "STATIC_HEADER_TABLE", "Ljava/util/Map;", "NAME_TO_FIRST_INDEX", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class c {
    public static final c a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final p076yb.b[] STATIC_HEADER_TABLE;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final Map<g, Integer> NAME_TO_FIRST_INDEX;

    static {
        c cVar = new c();
        a = cVar;
        p076yb.b bVar = new p076yb.b(p076yb.b.j, "");
        g gVar = p076yb.b.g;
        p076yb.b bVar2 = new p076yb.b(gVar, "GET");
        p076yb.b bVar3 = new p076yb.b(gVar, "POST");
        g gVar2 = p076yb.b.h;
        p076yb.b bVar4 = new p076yb.b(gVar2, "/");
        p076yb.b bVar5 = new p076yb.b(gVar2, "/index.html");
        g gVar3 = p076yb.b.i;
        p076yb.b bVar6 = new p076yb.b(gVar3, "http");
        p076yb.b bVar7 = new p076yb.b(gVar3, "https");
        g gVar4 = p076yb.b.f;
        STATIC_HEADER_TABLE = new p076yb.b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, new p076yb.b(gVar4, "200"), new p076yb.b(gVar4, "204"), new p076yb.b(gVar4, "206"), new p076yb.b(gVar4, "304"), new p076yb.b(gVar4, "400"), new p076yb.b(gVar4, "404"), new p076yb.b(gVar4, "500"), new p076yb.b("accept-charset", ""), new p076yb.b("accept-encoding", "gzip, deflate"), new p076yb.b("accept-language", ""), new p076yb.b("accept-ranges", ""), new p076yb.b("accept", ""), new p076yb.b("access-control-allow-origin", ""), new p076yb.b("age", ""), new p076yb.b("allow", ""), new p076yb.b("authorization", ""), new p076yb.b("cache-control", ""), new p076yb.b("content-disposition", ""), new p076yb.b("content-encoding", ""), new p076yb.b("content-language", ""), new p076yb.b("content-length", ""), new p076yb.b("content-location", ""), new p076yb.b("content-range", ""), new p076yb.b("content-type", ""), new p076yb.b("cookie", ""), new p076yb.b("date", ""), new p076yb.b("etag", ""), new p076yb.b("expect", ""), new p076yb.b("expires", ""), new p076yb.b("from", ""), new p076yb.b("host", ""), new p076yb.b("if-match", ""), new p076yb.b("if-modified-since", ""), new p076yb.b("if-none-match", ""), new p076yb.b("if-range", ""), new p076yb.b("if-unmodified-since", ""), new p076yb.b("last-modified", ""), new p076yb.b("link", ""), new p076yb.b("location", ""), new p076yb.b("max-forwards", ""), new p076yb.b("proxy-authenticate", ""), new p076yb.b("proxy-authorization", ""), new p076yb.b("range", ""), new p076yb.b("referer", ""), new p076yb.b("refresh", ""), new p076yb.b("retry-after", ""), new p076yb.b("server", ""), new p076yb.b("set-cookie", ""), new p076yb.b("strict-transport-security", ""), new p076yb.b("transfer-encoding", ""), new p076yb.b("user-agent", ""), new p076yb.b("vary", ""), new p076yb.b("via", ""), new p076yb.b("www-authenticate", "")};
        NAME_TO_FIRST_INDEX = cVar.d();
    }

    private c() {
    }

    private final Map<g, Integer> d() {
        p076yb.b[] bVarArr = STATIC_HEADER_TABLE;
        LinkedHashMap linkedHashMap = new LinkedHashMap(bVarArr.length);
        int length = bVarArr.length;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            p076yb.b[] bVarArr2 = STATIC_HEADER_TABLE;
            if (!linkedHashMap.containsKey(bVarArr2[i].name)) {
                linkedHashMap.put(bVarArr2[i].name, Integer.valueOf(i));
            }
            i = i2;
        }
        Map<g, Integer> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        C1346t.e(mapUnmodifiableMap, "unmodifiableMap(result)");
        return mapUnmodifiableMap;
    }

    public final g a(g name) throws IOException {
        C1346t.f(name, "name");
        int iX = name.x();
        int i = 0;
        while (i < iX) {
            int i2 = i + 1;
            byte bJ = name.j(i);
            if (65 <= bJ && bJ <= 90) {
                throw new IOException(C1346t.n("PROTOCOL_ERROR response malformed: mixed case name: ", name.C()));
            }
            i = i2;
        }
        return name;
    }

    public final Map<g, Integer> b() {
        return NAME_TO_FIRST_INDEX;
    }

    public final p076yb.b[] c() {
        return STATIC_HEADER_TABLE;
    }

    /* JADX INFO: compiled from: Hpack.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u000bJ\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u000bJ\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010$J\u0013\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001f0%¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\t¢\u0006\u0004\b(\u0010\u000bJ\u001d\u0010+\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u0004¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0019¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010/R\u0016\u0010\u0006\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010/R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u001f008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00101R\u0014\u0010\u0003\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00104R\u001e\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f058\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b&\u00106R\u0016\u00108\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010/R\u0016\u00109\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b!\u0010/R\u0016\u0010:\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010/¨\u0006;"}, d2 = {"Lyb/c$a;", "", "LEb/A;", "source", "", "headerTableSizeSetting", "maxDynamicTableByteCount", "<init>", "(LEb/A;II)V", "Lza/G;", "a", "()V", "b", "bytesToRecover", "d", "(I)I", "index", "l", "(I)V", "c", "p", "q", "nameIndex", "n", "o", "LEb/g;", "f", "(I)LEb/g;", "", "h", "(I)Z", "Lyb/b;", "entry", "g", "(ILyb/b;)V", "i", "()I", "", "e", "()Ljava/util/List;", "k", "firstByte", "prefixMask", "m", "(II)I", "j", "()LEb/g;", "I", "", "Ljava/util/List;", "headerList", "LEb/f;", "LEb/f;", "", "[Lyb/b;", "dynamicTable", "nextHeaderIndex", "headerCount", "dynamicTableByteCount", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int headerTableSizeSetting;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private int maxDynamicTableByteCount;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final List<p076yb.b> headerList;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final f source;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public p076yb.b[] dynamicTable;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private int nextHeaderIndex;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public int headerCount;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public int dynamicTableByteCount;

        public a(A source, int i, int i2) {
            C1346t.f(source, "source");
            this.headerTableSizeSetting = i;
            this.maxDynamicTableByteCount = i2;
            this.headerList = new ArrayList();
            this.source = n.b(source);
            p076yb.b[] bVarArr = new p076yb.b[8];
            this.dynamicTable = bVarArr;
            this.nextHeaderIndex = bVarArr.length - 1;
        }

        private final void a() {
            int i = this.maxDynamicTableByteCount;
            int i2 = this.dynamicTableByteCount;
            if (i < i2) {
                if (i == 0) {
                    b();
                } else {
                    d(i2 - i);
                }
            }
        }

        private final void b() {
            C1314j.o(this.dynamicTable, null, 0, 0, 6, null);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
        }

        private final int c(int index) {
            return this.nextHeaderIndex + 1 + index;
        }

        private final int d(int bytesToRecover) {
            int i;
            int i2 = 0;
            if (bytesToRecover > 0) {
                int length = this.dynamicTable.length;
                while (true) {
                    length--;
                    i = this.nextHeaderIndex;
                    if (length < i || bytesToRecover <= 0) {
                        break;
                    }
                    p076yb.b bVar = this.dynamicTable[length];
                    C1346t.c(bVar);
                    int i3 = bVar.hpackSize;
                    bytesToRecover -= i3;
                    this.dynamicTableByteCount -= i3;
                    this.headerCount--;
                    i2++;
                }
                p076yb.b[] bVarArr = this.dynamicTable;
                System.arraycopy(bVarArr, i + 1, bVarArr, i + 1 + i2, this.headerCount);
                this.nextHeaderIndex += i2;
            }
            return i2;
        }

        private final g f(int index) throws IOException {
            if (h(index)) {
                return c.a.c()[index].name;
            }
            int iC = c(index - c.a.c().length);
            if (iC >= 0) {
                p076yb.b[] bVarArr = this.dynamicTable;
                if (iC < bVarArr.length) {
                    p076yb.b bVar = bVarArr[iC];
                    C1346t.c(bVar);
                    return bVar.name;
                }
            }
            throw new IOException(C1346t.n("Header index too large ", Integer.valueOf(index + 1)));
        }

        private final void g(int index, p076yb.b entry) {
            this.headerList.add(entry);
            int i = entry.hpackSize;
            if (index != -1) {
                p076yb.b bVar = this.dynamicTable[c(index)];
                C1346t.c(bVar);
                i -= bVar.hpackSize;
            }
            int i2 = this.maxDynamicTableByteCount;
            if (i > i2) {
                b();
                return;
            }
            int iD = d((this.dynamicTableByteCount + i) - i2);
            if (index == -1) {
                int i3 = this.headerCount + 1;
                p076yb.b[] bVarArr = this.dynamicTable;
                if (i3 > bVarArr.length) {
                    p076yb.b[] bVarArr2 = new p076yb.b[bVarArr.length * 2];
                    System.arraycopy(bVarArr, 0, bVarArr2, bVarArr.length, bVarArr.length);
                    this.nextHeaderIndex = this.dynamicTable.length - 1;
                    this.dynamicTable = bVarArr2;
                }
                int i4 = this.nextHeaderIndex;
                this.nextHeaderIndex = i4 - 1;
                this.dynamicTable[i4] = entry;
                this.headerCount++;
            } else {
                this.dynamicTable[index + c(index) + iD] = entry;
            }
            this.dynamicTableByteCount += i;
        }

        private final boolean h(int index) {
            return index >= 0 && index <= c.a.c().length - 1;
        }

        private final int i() throws IOException {
            return d.d(this.source.readByte(), 255);
        }

        private final void l(int index) throws IOException {
            if (h(index)) {
                this.headerList.add(c.a.c()[index]);
                return;
            }
            int iC = c(index - c.a.c().length);
            if (iC >= 0) {
                p076yb.b[] bVarArr = this.dynamicTable;
                if (iC < bVarArr.length) {
                    List<p076yb.b> list = this.headerList;
                    p076yb.b bVar = bVarArr[iC];
                    C1346t.c(bVar);
                    list.add(bVar);
                    return;
                }
            }
            throw new IOException(C1346t.n("Header index too large ", Integer.valueOf(index + 1)));
        }

        private final void n(int nameIndex) throws IOException {
            g(-1, new p076yb.b(f(nameIndex), j()));
        }

        private final void o() throws IOException {
            g(-1, new p076yb.b(c.a.a(j()), j()));
        }

        private final void p(int index) throws IOException {
            this.headerList.add(new p076yb.b(f(index), j()));
        }

        private final void q() throws IOException {
            this.headerList.add(new p076yb.b(c.a.a(j()), j()));
        }

        public final List<p076yb.b> e() {
            List<p076yb.b> listC1 = C1321q.c1(this.headerList);
            this.headerList.clear();
            return listC1;
        }

        public final g j() throws IOException {
            int i = i();
            boolean z = (i & 128) == 128;
            long jM = m(i, 127);
            if (!z) {
                return this.source.i0(jM);
            }
            C0325d c0325d = new C0325d();
            j.a.b(this.source, jM, c0325d);
            return c0325d.H0();
        }

        public final void k() throws IOException {
            while (!this.source.r0()) {
                int iD = d.d(this.source.readByte(), 255);
                if (iD == 128) {
                    throw new IOException("index == 0");
                }
                if ((iD & 128) == 128) {
                    l(m(iD, 127) - 1);
                } else if (iD == 64) {
                    o();
                } else if ((iD & 64) == 64) {
                    n(m(iD, 63) - 1);
                } else if ((iD & 32) == 32) {
                    int iM = m(iD, 31);
                    this.maxDynamicTableByteCount = iM;
                    if (iM < 0 || iM > this.headerTableSizeSetting) {
                        throw new IOException(C1346t.n("Invalid dynamic table size update ", Integer.valueOf(this.maxDynamicTableByteCount)));
                    }
                    a();
                } else if (iD == 16 || iD == 0) {
                    q();
                } else {
                    p(m(iD, 15) - 1);
                }
            }
        }

        public final int m(int firstByte, int prefixMask) throws IOException {
            int i = firstByte & prefixMask;
            if (i < prefixMask) {
                return i;
            }
            int i2 = 0;
            while (true) {
                int i3 = i();
                if ((i3 & 128) == 0) {
                    return prefixMask + (i3 << i2);
                }
                prefixMask += (i3 & 127) << i2;
                i2 += 7;
            }
        }

        public /* synthetic */ a(A a, int i, int i2, int i3, C1338k c1338k) {
            this(a, i, (i3 & 4) != 0 ? i : i2);
        }
    }

    /* JADX INFO: compiled from: Hpack.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\b\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u001b\u0010\u0017\u001a\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010#R\u0016\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010&R\u0016\u0010'\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010$R\u0016\u0010(\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010%R\u0016\u0010)\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b \u0010$R\u001e\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100*8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010+R\u0016\u0010-\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010$R\u0016\u0010/\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b.\u0010$R\u0016\u00101\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b0\u0010$¨\u00062"}, d2 = {"Lyb/c$b;", "", "", "headerTableSizeSetting", "", "useCompression", "LEb/d;", "out", "<init>", "(IZLEb/d;)V", "Lza/G;", "b", "()V", "bytesToRecover", "c", "(I)I", "Lyb/b;", "entry", "d", "(Lyb/b;)V", "a", "", "headerBlock", "g", "(Ljava/util/List;)V", "value", "prefixMask", "bits", "h", "(III)V", "LEb/g;", "data", "f", "(LEb/g;)V", "e", "(I)V", "I", "Z", "LEb/d;", "smallestHeaderTableSizeSetting", "emitDynamicTableSizeUpdate", "maxDynamicTableByteCount", "", "[Lyb/b;", "dynamicTable", "nextHeaderIndex", "i", "headerCount", "j", "dynamicTableByteCount", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public int headerTableSizeSetting;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final boolean useCompression;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final C0325d out;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private int smallestHeaderTableSizeSetting;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private boolean emitDynamicTableSizeUpdate;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public int maxDynamicTableByteCount;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public p076yb.b[] dynamicTable;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private int nextHeaderIndex;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public int headerCount;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public int dynamicTableByteCount;

        public b(int i, boolean z, C0325d out) {
            C1346t.f(out, "out");
            this.headerTableSizeSetting = i;
            this.useCompression = z;
            this.out = out;
            this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
            this.maxDynamicTableByteCount = i;
            p076yb.b[] bVarArr = new p076yb.b[8];
            this.dynamicTable = bVarArr;
            this.nextHeaderIndex = bVarArr.length - 1;
        }

        private final void a() {
            int i = this.maxDynamicTableByteCount;
            int i2 = this.dynamicTableByteCount;
            if (i < i2) {
                if (i == 0) {
                    b();
                } else {
                    c(i2 - i);
                }
            }
        }

        private final void b() {
            C1314j.o(this.dynamicTable, null, 0, 0, 6, null);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
        }

        private final int c(int bytesToRecover) {
            int i;
            int i2 = 0;
            if (bytesToRecover > 0) {
                int length = this.dynamicTable.length;
                while (true) {
                    length--;
                    i = this.nextHeaderIndex;
                    if (length < i || bytesToRecover <= 0) {
                        break;
                    }
                    p076yb.b bVar = this.dynamicTable[length];
                    C1346t.c(bVar);
                    bytesToRecover -= bVar.hpackSize;
                    int i3 = this.dynamicTableByteCount;
                    p076yb.b bVar2 = this.dynamicTable[length];
                    C1346t.c(bVar2);
                    this.dynamicTableByteCount = i3 - bVar2.hpackSize;
                    this.headerCount--;
                    i2++;
                }
                p076yb.b[] bVarArr = this.dynamicTable;
                System.arraycopy(bVarArr, i + 1, bVarArr, i + 1 + i2, this.headerCount);
                p076yb.b[] bVarArr2 = this.dynamicTable;
                int i4 = this.nextHeaderIndex;
                Arrays.fill(bVarArr2, i4 + 1, i4 + 1 + i2, (Object) null);
                this.nextHeaderIndex += i2;
            }
            return i2;
        }

        private final void d(p076yb.b entry) {
            int i = entry.hpackSize;
            int i2 = this.maxDynamicTableByteCount;
            if (i > i2) {
                b();
                return;
            }
            c((this.dynamicTableByteCount + i) - i2);
            int i3 = this.headerCount + 1;
            p076yb.b[] bVarArr = this.dynamicTable;
            if (i3 > bVarArr.length) {
                p076yb.b[] bVarArr2 = new p076yb.b[bVarArr.length * 2];
                System.arraycopy(bVarArr, 0, bVarArr2, bVarArr.length, bVarArr.length);
                this.nextHeaderIndex = this.dynamicTable.length - 1;
                this.dynamicTable = bVarArr2;
            }
            int i4 = this.nextHeaderIndex;
            this.nextHeaderIndex = i4 - 1;
            this.dynamicTable[i4] = entry;
            this.headerCount++;
            this.dynamicTableByteCount += i;
        }

        public final void e(int headerTableSizeSetting) {
            this.headerTableSizeSetting = headerTableSizeSetting;
            int iMin = Math.min(headerTableSizeSetting, 16384);
            int i = this.maxDynamicTableByteCount;
            if (i == iMin) {
                return;
            }
            if (iMin < i) {
                this.smallestHeaderTableSizeSetting = Math.min(this.smallestHeaderTableSizeSetting, iMin);
            }
            this.emitDynamicTableSizeUpdate = true;
            this.maxDynamicTableByteCount = iMin;
            a();
        }

        public final void f(g data) throws IOException {
            C1346t.f(data, "data");
            if (this.useCompression) {
                j jVar = j.a;
                if (jVar.d(data) < data.x()) {
                    C0325d c0325d = new C0325d();
                    jVar.c(data, c0325d);
                    g gVarH0 = c0325d.H0();
                    h(gVarH0.x(), 127, 128);
                    this.out.x(gVarH0);
                    return;
                }
            }
            h(data.x(), 127, 0);
            this.out.x(data);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0079  */
        public final void g(List<p076yb.b> headerBlock) throws IOException {
            int length;
            int length2;
            C1346t.f(headerBlock, "headerBlock");
            if (this.emitDynamicTableSizeUpdate) {
                int i = this.smallestHeaderTableSizeSetting;
                if (i < this.maxDynamicTableByteCount) {
                    h(i, 31, 32);
                }
                this.emitDynamicTableSizeUpdate = false;
                this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
                h(this.maxDynamicTableByteCount, 31, 32);
            }
            int size = headerBlock.size();
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                p076yb.b bVar = headerBlock.get(i2);
                g gVarZ = bVar.name.z();
                g gVar = bVar.value;
                c cVar = c.a;
                Integer num = cVar.b().get(gVarZ);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (2 > length2 || length2 >= 8) {
                        length = length2;
                        length2 = -1;
                    } else if (C1346t.a(cVar.c()[iIntValue].value, gVar)) {
                        length = length2;
                    } else if (C1346t.a(cVar.c()[length2].value, gVar)) {
                        length = length2;
                        length2 = iIntValue + 2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length2 == -1) {
                    int i4 = this.nextHeaderIndex + 1;
                    int length3 = this.dynamicTable.length;
                    while (i4 < length3) {
                        int i5 = i4 + 1;
                        p076yb.b bVar2 = this.dynamicTable[i4];
                        C1346t.c(bVar2);
                        if (C1346t.a(bVar2.name, gVarZ)) {
                            p076yb.b bVar3 = this.dynamicTable[i4];
                            C1346t.c(bVar3);
                            if (C1346t.a(bVar3.value, gVar)) {
                                length2 = c.a.c().length + (i4 - this.nextHeaderIndex);
                                break;
                            } else if (length == -1) {
                                length = c.a.c().length + (i4 - this.nextHeaderIndex);
                            }
                        }
                        i4 = i5;
                    }
                }
                if (length2 != -1) {
                    h(length2, 127, 128);
                } else if (length == -1) {
                    this.out.s0(64);
                    f(gVarZ);
                    f(gVar);
                    d(bVar);
                } else if (!gVarZ.y(p076yb.b.e) || C1346t.a(p076yb.b.j, gVarZ)) {
                    h(length, 63, 64);
                    f(gVar);
                    d(bVar);
                } else {
                    h(length, 15, 0);
                    f(gVar);
                }
                i2 = i3;
            }
        }

        public final void h(int value, int prefixMask, int bits) {
            if (value < prefixMask) {
                this.out.s0(value | bits);
                return;
            }
            this.out.s0(bits | prefixMask);
            int i = value - prefixMask;
            while (i >= 128) {
                this.out.s0(128 | (i & 127));
                i >>>= 7;
            }
            this.out.s0(i);
        }

        public /* synthetic */ b(int i, boolean z, C0325d c0325d, int i2, C1338k c1338k) {
            this((i2 & 1) != 0 ? 4096 : i, (i2 & 2) != 0 ? true : z, c0325d);
        }
    }
}
