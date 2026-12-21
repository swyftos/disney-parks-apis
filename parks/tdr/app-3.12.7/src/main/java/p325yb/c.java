package p325yb;

import Eb.A;
import Eb.C0797d;
import Eb.f;
import Eb.g;
import Eb.n;
import com.disney.id.android.Guest;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p144kotlin.Metadata;
import p144kotlin.collections.C4416j;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p234rb.d;
import p314y0.e;

/* JADX INFO: compiled from: Hpack.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\n\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R#\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u000e\u0010\b¨\u0006\u0015"}, d2 = {"Lyb/c;", "", "<init>", "()V", "", "LEb/g;", "", "d", "()Ljava/util/Map;", "name", "a", "(LEb/g;)LEb/g;", "", "Lyb/b;", "b", "[Lyb/b;", "c", "()[Lyb/b;", "STATIC_HEADER_TABLE", "Ljava/util/Map;", "NAME_TO_FIRST_INDEX", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f61024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final p325yb.b[] STATIC_HEADER_TABLE;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final Map<g, Integer> NAME_TO_FIRST_INDEX;

    static {
        c cVar = new c();
        f61024a = cVar;
        p325yb.b bVar = new p325yb.b(p325yb.b.f61020j, "");
        g gVar = p325yb.b.f61017g;
        p325yb.b bVar2 = new p325yb.b(gVar, "GET");
        p325yb.b bVar3 = new p325yb.b(gVar, "POST");
        g gVar2 = p325yb.b.f61018h;
        p325yb.b bVar4 = new p325yb.b(gVar2, "/");
        p325yb.b bVar5 = new p325yb.b(gVar2, "/index.html");
        g gVar3 = p325yb.b.f61019i;
        p325yb.b bVar6 = new p325yb.b(gVar3, "http");
        p325yb.b bVar7 = new p325yb.b(gVar3, "https");
        g gVar4 = p325yb.b.f61016f;
        STATIC_HEADER_TABLE = new p325yb.b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, new p325yb.b(gVar4, "200"), new p325yb.b(gVar4, "204"), new p325yb.b(gVar4, "206"), new p325yb.b(gVar4, "304"), new p325yb.b(gVar4, "400"), new p325yb.b(gVar4, "404"), new p325yb.b(gVar4, "500"), new p325yb.b("accept-charset", ""), new p325yb.b("accept-encoding", "gzip, deflate"), new p325yb.b("accept-language", ""), new p325yb.b("accept-ranges", ""), new p325yb.b("accept", ""), new p325yb.b("access-control-allow-origin", ""), new p325yb.b("age", ""), new p325yb.b("allow", ""), new p325yb.b("authorization", ""), new p325yb.b("cache-control", ""), new p325yb.b("content-disposition", ""), new p325yb.b("content-encoding", ""), new p325yb.b("content-language", ""), new p325yb.b("content-length", ""), new p325yb.b("content-location", ""), new p325yb.b("content-range", ""), new p325yb.b("content-type", ""), new p325yb.b("cookie", ""), new p325yb.b("date", ""), new p325yb.b(Guest.ETAG, ""), new p325yb.b("expect", ""), new p325yb.b("expires", ""), new p325yb.b("from", ""), new p325yb.b("host", ""), new p325yb.b("if-match", ""), new p325yb.b("if-modified-since", ""), new p325yb.b("if-none-match", ""), new p325yb.b("if-range", ""), new p325yb.b("if-unmodified-since", ""), new p325yb.b("last-modified", ""), new p325yb.b("link", ""), new p325yb.b("location", ""), new p325yb.b("max-forwards", ""), new p325yb.b("proxy-authenticate", ""), new p325yb.b("proxy-authorization", ""), new p325yb.b("range", ""), new p325yb.b("referer", ""), new p325yb.b("refresh", ""), new p325yb.b("retry-after", ""), new p325yb.b("server", ""), new p325yb.b("set-cookie", ""), new p325yb.b("strict-transport-security", ""), new p325yb.b("transfer-encoding", ""), new p325yb.b("user-agent", ""), new p325yb.b("vary", ""), new p325yb.b("via", ""), new p325yb.b("www-authenticate", "")};
        NAME_TO_FIRST_INDEX = cVar.d();
    }

    private c() {
    }

    private final Map<g, Integer> d() {
        p325yb.b[] bVarArr = STATIC_HEADER_TABLE;
        LinkedHashMap linkedHashMap = new LinkedHashMap(bVarArr.length);
        int length = bVarArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            p325yb.b[] bVarArr2 = STATIC_HEADER_TABLE;
            if (!linkedHashMap.containsKey(bVarArr2[i10].name)) {
                linkedHashMap.put(bVarArr2[i10].name, Integer.valueOf(i10));
            }
        }
        Map<g, Integer> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        C4448t.e(mapUnmodifiableMap, "unmodifiableMap(result)");
        return mapUnmodifiableMap;
    }

    public final g a(g name) throws IOException {
        C4448t.f(name, "name");
        int iX = name.x();
        for (int i10 = 0; i10 < iX; i10++) {
            byte bJ = name.j(i10);
            if (65 <= bJ && bJ < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + name.C());
            }
        }
        return name;
    }

    public final Map<g, Integer> b() {
        return NAME_TO_FIRST_INDEX;
    }

    public final p325yb.b[] c() {
        return STATIC_HEADER_TABLE;
    }

    /* JADX INFO: compiled from: Hpack.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u000bJ\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u000bJ\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010$J\u0013\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001f0%¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\t¢\u0006\u0004\b(\u0010\u000bJ\u001d\u0010+\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u0004¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0019¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010/R\u0016\u0010\u0006\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010/R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u001f008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00101R\u0014\u0010\u0003\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00104R\u001e\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f058\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b&\u00106R\u0016\u00108\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010/R\u0016\u00109\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b!\u0010/R\u0016\u0010:\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010/¨\u0006;"}, d2 = {"Lyb/c$a;", "", "LEb/A;", "source", "", "headerTableSizeSetting", "maxDynamicTableByteCount", "<init>", "(LEb/A;II)V", "Lza/G;", "a", "()V", "b", "bytesToRecover", "d", "(I)I", "index", "l", "(I)V", "c", "p", "q", "nameIndex", "n", "o", "LEb/g;", "f", "(I)LEb/g;", "", "h", "(I)Z", "Lyb/b;", "entry", "g", "(ILyb/b;)V", "i", "()I", "", "e", "()Ljava/util/List;", "k", "firstByte", "prefixMask", "m", "(II)I", "j", "()LEb/g;", "I", "", "Ljava/util/List;", "headerList", "LEb/f;", "LEb/f;", "", "[Lyb/b;", "dynamicTable", "nextHeaderIndex", "headerCount", "dynamicTableByteCount", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int headerTableSizeSetting;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private int maxDynamicTableByteCount;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final List<p325yb.b> headerList;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final f source;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        public p325yb.b[] dynamicTable;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private int nextHeaderIndex;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        public int headerCount;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        public int dynamicTableByteCount;

        public a(A source, int i10, int i11) {
            C4448t.f(source, "source");
            this.headerTableSizeSetting = i10;
            this.maxDynamicTableByteCount = i11;
            this.headerList = new ArrayList();
            this.source = n.b(source);
            p325yb.b[] bVarArr = new p325yb.b[8];
            this.dynamicTable = bVarArr;
            this.nextHeaderIndex = bVarArr.length - 1;
        }

        private final void a() {
            int i10 = this.maxDynamicTableByteCount;
            int i11 = this.dynamicTableByteCount;
            if (i10 < i11) {
                if (i10 == 0) {
                    b();
                } else {
                    d(i11 - i10);
                }
            }
        }

        private final void b() {
            C4416j.o(this.dynamicTable, null, 0, 0, 6, null);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
        }

        private final int c(int index) {
            return this.nextHeaderIndex + 1 + index;
        }

        private final int d(int bytesToRecover) {
            int i10;
            int i11 = 0;
            if (bytesToRecover > 0) {
                int length = this.dynamicTable.length;
                while (true) {
                    length--;
                    i10 = this.nextHeaderIndex;
                    if (length < i10 || bytesToRecover <= 0) {
                        break;
                    }
                    p325yb.b bVar = this.dynamicTable[length];
                    C4448t.c(bVar);
                    int i12 = bVar.hpackSize;
                    bytesToRecover -= i12;
                    this.dynamicTableByteCount -= i12;
                    this.headerCount--;
                    i11++;
                }
                p325yb.b[] bVarArr = this.dynamicTable;
                System.arraycopy(bVarArr, i10 + 1, bVarArr, i10 + 1 + i11, this.headerCount);
                this.nextHeaderIndex += i11;
            }
            return i11;
        }

        private final g f(int index) throws IOException {
            if (h(index)) {
                return c.f61024a.c()[index].name;
            }
            int iC = c(index - c.f61024a.c().length);
            if (iC >= 0) {
                p325yb.b[] bVarArr = this.dynamicTable;
                if (iC < bVarArr.length) {
                    p325yb.b bVar = bVarArr[iC];
                    C4448t.c(bVar);
                    return bVar.name;
                }
            }
            throw new IOException("Header index too large " + (index + 1));
        }

        private final void g(int index, p325yb.b entry) {
            this.headerList.add(entry);
            int i10 = entry.hpackSize;
            if (index != -1) {
                p325yb.b bVar = this.dynamicTable[c(index)];
                C4448t.c(bVar);
                i10 -= bVar.hpackSize;
            }
            int i11 = this.maxDynamicTableByteCount;
            if (i10 > i11) {
                b();
                return;
            }
            int iD = d((this.dynamicTableByteCount + i10) - i11);
            if (index == -1) {
                int i12 = this.headerCount + 1;
                p325yb.b[] bVarArr = this.dynamicTable;
                if (i12 > bVarArr.length) {
                    p325yb.b[] bVarArr2 = new p325yb.b[bVarArr.length * 2];
                    System.arraycopy(bVarArr, 0, bVarArr2, bVarArr.length, bVarArr.length);
                    this.nextHeaderIndex = this.dynamicTable.length - 1;
                    this.dynamicTable = bVarArr2;
                }
                int i13 = this.nextHeaderIndex;
                this.nextHeaderIndex = i13 - 1;
                this.dynamicTable[i13] = entry;
                this.headerCount++;
            } else {
                this.dynamicTable[index + c(index) + iD] = entry;
            }
            this.dynamicTableByteCount += i10;
        }

        private final boolean h(int index) {
            return index >= 0 && index <= c.f61024a.c().length - 1;
        }

        private final int i() throws IOException {
            return d.d(this.source.readByte(), 255);
        }

        private final void l(int index) throws IOException {
            if (h(index)) {
                this.headerList.add(c.f61024a.c()[index]);
                return;
            }
            int iC = c(index - c.f61024a.c().length);
            if (iC >= 0) {
                p325yb.b[] bVarArr = this.dynamicTable;
                if (iC < bVarArr.length) {
                    List<p325yb.b> list = this.headerList;
                    p325yb.b bVar = bVarArr[iC];
                    C4448t.c(bVar);
                    list.add(bVar);
                    return;
                }
            }
            throw new IOException("Header index too large " + (index + 1));
        }

        private final void n(int nameIndex) throws IOException {
            g(-1, new p325yb.b(f(nameIndex), j()));
        }

        private final void o() throws IOException {
            g(-1, new p325yb.b(c.f61024a.a(j()), j()));
        }

        private final void p(int index) throws IOException {
            this.headerList.add(new p325yb.b(f(index), j()));
        }

        private final void q() throws IOException {
            this.headerList.add(new p325yb.b(c.f61024a.a(j()), j()));
        }

        public final List<p325yb.b> e() {
            List<p325yb.b> listC1 = C4423q.c1(this.headerList);
            this.headerList.clear();
            return listC1;
        }

        public final g j() throws IOException {
            int i10 = i();
            boolean z10 = (i10 & 128) == 128;
            long jM = m(i10, 127);
            if (!z10) {
                return this.source.l0(jM);
            }
            C0797d c0797d = new C0797d();
            j.f61184a.b(this.source, jM, c0797d);
            return c0797d.J0();
        }

        public final void k() throws IOException {
            while (!this.source.u0()) {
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
                        throw new IOException("Invalid dynamic table size update " + this.maxDynamicTableByteCount);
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
            int i10 = firstByte & prefixMask;
            if (i10 < prefixMask) {
                return i10;
            }
            int i11 = 0;
            while (true) {
                int i12 = i();
                if ((i12 & 128) == 0) {
                    return prefixMask + (i12 << i11);
                }
                prefixMask += (i12 & 127) << i11;
                i11 += 7;
            }
        }

        public /* synthetic */ a(A a10, int i10, int i11, int i12, C4440k c4440k) {
            this(a10, i10, (i12 & 4) != 0 ? i10 : i11);
        }
    }

    /* JADX INFO: compiled from: Hpack.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\b\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u001b\u0010\u0017\u001a\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010#R\u0016\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010&R\u0016\u0010'\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010$R\u0016\u0010(\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010%R\u0016\u0010)\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b \u0010$R\u001e\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100*8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010+R\u0016\u0010-\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010$R\u0016\u0010/\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b.\u0010$R\u0016\u00101\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b0\u0010$¨\u00062"}, d2 = {"Lyb/c$b;", "", "", "headerTableSizeSetting", "", "useCompression", "LEb/d;", "out", "<init>", "(IZLEb/d;)V", "Lza/G;", "b", "()V", "bytesToRecover", "c", "(I)I", "Lyb/b;", "entry", "d", "(Lyb/b;)V", "a", "", "headerBlock", "g", "(Ljava/util/List;)V", "value", "prefixMask", "bits", "h", "(III)V", "LEb/g;", Guest.DATA, "f", "(LEb/g;)V", "e", "(I)V", "I", "Z", "LEb/d;", "smallestHeaderTableSizeSetting", "emitDynamicTableSizeUpdate", "maxDynamicTableByteCount", "", "[Lyb/b;", "dynamicTable", "nextHeaderIndex", "i", "headerCount", "j", "dynamicTableByteCount", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public int headerTableSizeSetting;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final boolean useCompression;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final C0797d out;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private int smallestHeaderTableSizeSetting;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private boolean emitDynamicTableSizeUpdate;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        public int maxDynamicTableByteCount;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        public p325yb.b[] dynamicTable;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private int nextHeaderIndex;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        public int headerCount;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        public int dynamicTableByteCount;

        public b(int i10, boolean z10, C0797d out) {
            C4448t.f(out, "out");
            this.headerTableSizeSetting = i10;
            this.useCompression = z10;
            this.out = out;
            this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
            this.maxDynamicTableByteCount = i10;
            p325yb.b[] bVarArr = new p325yb.b[8];
            this.dynamicTable = bVarArr;
            this.nextHeaderIndex = bVarArr.length - 1;
        }

        private final void a() {
            int i10 = this.maxDynamicTableByteCount;
            int i11 = this.dynamicTableByteCount;
            if (i10 < i11) {
                if (i10 == 0) {
                    b();
                } else {
                    c(i11 - i10);
                }
            }
        }

        private final void b() {
            C4416j.o(this.dynamicTable, null, 0, 0, 6, null);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
        }

        private final int c(int bytesToRecover) {
            int i10;
            int i11 = 0;
            if (bytesToRecover > 0) {
                int length = this.dynamicTable.length;
                while (true) {
                    length--;
                    i10 = this.nextHeaderIndex;
                    if (length < i10 || bytesToRecover <= 0) {
                        break;
                    }
                    p325yb.b bVar = this.dynamicTable[length];
                    C4448t.c(bVar);
                    bytesToRecover -= bVar.hpackSize;
                    int i12 = this.dynamicTableByteCount;
                    p325yb.b bVar2 = this.dynamicTable[length];
                    C4448t.c(bVar2);
                    this.dynamicTableByteCount = i12 - bVar2.hpackSize;
                    this.headerCount--;
                    i11++;
                }
                p325yb.b[] bVarArr = this.dynamicTable;
                System.arraycopy(bVarArr, i10 + 1, bVarArr, i10 + 1 + i11, this.headerCount);
                p325yb.b[] bVarArr2 = this.dynamicTable;
                int i13 = this.nextHeaderIndex;
                Arrays.fill(bVarArr2, i13 + 1, i13 + 1 + i11, (Object) null);
                this.nextHeaderIndex += i11;
            }
            return i11;
        }

        private final void d(p325yb.b entry) {
            int i10 = entry.hpackSize;
            int i11 = this.maxDynamicTableByteCount;
            if (i10 > i11) {
                b();
                return;
            }
            c((this.dynamicTableByteCount + i10) - i11);
            int i12 = this.headerCount + 1;
            p325yb.b[] bVarArr = this.dynamicTable;
            if (i12 > bVarArr.length) {
                p325yb.b[] bVarArr2 = new p325yb.b[bVarArr.length * 2];
                System.arraycopy(bVarArr, 0, bVarArr2, bVarArr.length, bVarArr.length);
                this.nextHeaderIndex = this.dynamicTable.length - 1;
                this.dynamicTable = bVarArr2;
            }
            int i13 = this.nextHeaderIndex;
            this.nextHeaderIndex = i13 - 1;
            this.dynamicTable[i13] = entry;
            this.headerCount++;
            this.dynamicTableByteCount += i10;
        }

        public final void e(int headerTableSizeSetting) {
            this.headerTableSizeSetting = headerTableSizeSetting;
            int iMin = Math.min(headerTableSizeSetting, 16384);
            int i10 = this.maxDynamicTableByteCount;
            if (i10 == iMin) {
                return;
            }
            if (iMin < i10) {
                this.smallestHeaderTableSizeSetting = Math.min(this.smallestHeaderTableSizeSetting, iMin);
            }
            this.emitDynamicTableSizeUpdate = true;
            this.maxDynamicTableByteCount = iMin;
            a();
        }

        public final void f(g data) throws IOException {
            C4448t.f(data, "data");
            if (this.useCompression) {
                j jVar = j.f61184a;
                if (jVar.d(data) < data.x()) {
                    C0797d c0797d = new C0797d();
                    jVar.c(data, c0797d);
                    g gVarJ0 = c0797d.J0();
                    h(gVarJ0.x(), 127, 128);
                    this.out.z(gVarJ0);
                    return;
                }
            }
            h(data.x(), 127, 0);
            this.out.z(data);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0077  */
        public final void g(List<p325yb.b> headerBlock) throws IOException {
            int length;
            int length2;
            C4448t.f(headerBlock, "headerBlock");
            if (this.emitDynamicTableSizeUpdate) {
                int i10 = this.smallestHeaderTableSizeSetting;
                if (i10 < this.maxDynamicTableByteCount) {
                    h(i10, 31, 32);
                }
                this.emitDynamicTableSizeUpdate = false;
                this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
                h(this.maxDynamicTableByteCount, 31, 32);
            }
            int size = headerBlock.size();
            for (int i11 = 0; i11 < size; i11++) {
                p325yb.b bVar = headerBlock.get(i11);
                g gVarB = bVar.name.B();
                g gVar = bVar.value;
                c cVar = c.f61024a;
                Integer num = cVar.b().get(gVarB);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (2 > length2 || length2 >= 8) {
                        length = length2;
                        length2 = -1;
                    } else if (C4448t.a(cVar.c()[iIntValue].value, gVar)) {
                        length = length2;
                    } else if (C4448t.a(cVar.c()[length2].value, gVar)) {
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
                    int length3 = this.dynamicTable.length;
                    for (int i12 = this.nextHeaderIndex + 1; i12 < length3; i12++) {
                        p325yb.b bVar2 = this.dynamicTable[i12];
                        C4448t.c(bVar2);
                        if (C4448t.a(bVar2.name, gVarB)) {
                            p325yb.b bVar3 = this.dynamicTable[i12];
                            C4448t.c(bVar3);
                            if (C4448t.a(bVar3.value, gVar)) {
                                length2 = c.f61024a.c().length + (i12 - this.nextHeaderIndex);
                                break;
                            } else if (length == -1) {
                                length = (i12 - this.nextHeaderIndex) + c.f61024a.c().length;
                            }
                        }
                    }
                }
                if (length2 != -1) {
                    h(length2, 127, 128);
                } else if (length == -1) {
                    this.out.v0(64);
                    f(gVarB);
                    f(gVar);
                    d(bVar);
                } else if (!gVarB.y(p325yb.b.f61015e) || C4448t.a(p325yb.b.f61020j, gVarB)) {
                    h(length, 63, 64);
                    f(gVar);
                    d(bVar);
                } else {
                    h(length, 15, 0);
                    f(gVar);
                }
            }
        }

        public final void h(int value, int prefixMask, int bits) {
            if (value < prefixMask) {
                this.out.v0(value | bits);
                return;
            }
            this.out.v0(bits | prefixMask);
            int i10 = value - prefixMask;
            while (i10 >= 128) {
                this.out.v0(128 | (i10 & 127));
                i10 >>>= 7;
            }
            this.out.v0(i10);
        }

        public /* synthetic */ b(int i10, boolean z10, C0797d c0797d, int i11, C4440k c4440k) {
            this((i11 & 1) != 0 ? 4096 : i10, (i11 & 2) != 0 ? true : z10, c0797d);
        }
    }
}
