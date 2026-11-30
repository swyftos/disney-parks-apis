package com.google.protobuf;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class q {
    private static final Logger a = Logger.getLogger(q.class.getName());
    private static final int[] b = new int[0];
    private static final b[] c = new b[0];
    private static final g[] d = new g[0];
    private static final e[] e = new e[0];
    private static final m[] f = new m[0];
    private static final l[] g = new l[0];

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[g.b.values().length];
            b = iArr;
            try {
                iArr[g.b.ENUM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[g.b.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[g.c.values().length];
            a = iArr2;
            try {
                iArr2[g.c.INT32.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[g.c.SINT32.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[g.c.SFIXED32.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[g.c.UINT32.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[g.c.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[g.c.INT64.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[g.c.SINT64.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[g.c.SFIXED64.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[g.c.UINT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[g.c.FIXED64.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[g.c.FLOAT.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[g.c.DOUBLE.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[g.c.BOOL.ordinal()] = 13;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[g.c.STRING.ordinal()] = 14;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[g.c.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[g.c.ENUM.ordinal()] = 16;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                a[g.c.MESSAGE.ordinal()] = 17;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[g.c.GROUP.ordinal()] = 18;
            } catch (NoSuchFieldError unused20) {
            }
        }
    }

    public static final class b extends i {
        private final int a;
        private p.b b;
        private final String c;
        private final h d;
        private final b e;
        private final b[] f;
        private final e[] g;
        private final g[] h;
        private final g[] i;
        private final g[] j;
        private final l[] k;
        private final int l;
        private final int[] m;
        private final int[] n;

        /* synthetic */ b(p.b bVar, h hVar, b bVar2, int i, a aVar) throws d {
            this(bVar, hVar, bVar2, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g() throws d {
            for (b bVar : this.f) {
                bVar.g();
            }
            for (g gVar : this.h) {
                gVar.j();
            }
            Arrays.sort(this.i);
            u();
            for (g gVar2 : this.j) {
                gVar2.j();
            }
        }

        private void u() throws d {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                g[] gVarArr = this.i;
                if (i2 >= gVarArr.length) {
                    return;
                }
                g gVar = gVarArr[i];
                g gVar2 = gVarArr[i2];
                if (gVar.getNumber() == gVar2.getNumber()) {
                    throw new d(gVar2, "Field number " + gVar2.getNumber() + " has already been used in \"" + gVar2.l().c() + "\" by field \"" + gVar.d() + "\".", (a) null);
                }
                i = i2;
            }
        }

        @Override // com.google.protobuf.q.i
        public h a() {
            return this.d;
        }

        @Override // com.google.protobuf.q.i
        public String c() {
            return this.c;
        }

        @Override // com.google.protobuf.q.i
        public String d() {
            return this.b.getName();
        }

        public g h(String str) {
            i iVarC = this.d.h.c(this.c + '.' + str);
            if (iVarC instanceof g) {
                return (g) iVarC;
            }
            return null;
        }

        public g i(int i) {
            g[] gVarArr = this.i;
            return (g) q.j(gVarArr, gVarArr.length, g.m, i);
        }

        public List<e> j() {
            return Collections.unmodifiableList(Arrays.asList(this.g));
        }

        public List<g> k() {
            return Collections.unmodifiableList(Arrays.asList(this.h));
        }

        public List<b> l() {
            return Collections.unmodifiableList(Arrays.asList(this.f));
        }

        public List<l> o() {
            return Collections.unmodifiableList(Arrays.asList(this.k));
        }

        public p.n p() {
            return this.b.D0();
        }

        public List<l> q() {
            return Collections.unmodifiableList(Arrays.asList(this.k).subList(0, this.l));
        }

        public boolean r() {
            return !this.b.t0().isEmpty();
        }

        public boolean s(int i) {
            int iBinarySearch = Arrays.binarySearch(this.m, i);
            if (iBinarySearch < 0) {
                iBinarySearch = (~iBinarySearch) - 1;
            }
            return iBinarySearch >= 0 && i < this.n[iBinarySearch];
        }

        @Override // com.google.protobuf.q.i
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public p.b e() {
            return this.b;
        }

        b(String str) throws d {
            String strSubstring;
            String strSubstring2;
            super(null);
            int iLastIndexOf = str.lastIndexOf(46);
            if (iLastIndexOf != -1) {
                strSubstring2 = str.substring(iLastIndexOf + 1);
                strSubstring = str.substring(0, iLastIndexOf);
            } else {
                strSubstring = "";
                strSubstring2 = str;
            }
            this.a = 0;
            this.b = p.b.L0().F0(strSubstring2).C(p.b.c.a0().a0(1).X(536870912).build()).build();
            this.c = str;
            this.e = null;
            this.f = q.c;
            this.g = q.e;
            this.h = q.d;
            this.i = q.d;
            this.j = q.d;
            this.k = q.g;
            this.l = 0;
            this.d = new h(strSubstring, this);
            this.m = new int[]{1};
            this.n = new int[]{536870912};
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private b(p.b bVar, h hVar, b bVar2, int i) throws d {
            l[] lVarArr;
            b[] bVarArr;
            e[] eVarArr;
            g[] gVarArr;
            g[] gVarArr2;
            a aVar = null;
            super(aVar);
            this.a = i;
            this.b = bVar;
            this.c = q.k(hVar, bVar2, bVar.getName());
            this.d = hVar;
            this.e = bVar2;
            if (bVar.B0() > 0) {
                lVarArr = new l[bVar.B0()];
            } else {
                lVarArr = q.g;
            }
            this.k = lVarArr;
            int i2 = 0;
            for (int i3 = 0; i3 < bVar.B0(); i3++) {
                this.k[i3] = new l(bVar.A0(i3), hVar, this, i3, null);
            }
            if (bVar.y0() > 0) {
                bVarArr = new b[bVar.y0()];
            } else {
                bVarArr = q.c;
            }
            this.f = bVarArr;
            for (int i4 = 0; i4 < bVar.y0(); i4++) {
                this.f[i4] = new b(bVar.x0(i4), hVar, this, i4);
            }
            if (bVar.m0() > 0) {
                eVarArr = new e[bVar.m0()];
            } else {
                eVarArr = q.e;
            }
            this.g = eVarArr;
            for (int i5 = 0; i5 < bVar.m0(); i5++) {
                this.g[i5] = new e(bVar.l0(i5), hVar, this, i5, null);
            }
            if (bVar.v0() > 0) {
                gVarArr = new g[bVar.v0()];
            } else {
                gVarArr = q.d;
            }
            this.h = gVarArr;
            for (int i6 = 0; i6 < bVar.v0(); i6++) {
                this.h[i6] = new g(bVar.u0(i6), hVar, this, i6, false, null);
            }
            this.i = bVar.v0() > 0 ? (g[]) this.h.clone() : q.d;
            if (bVar.p0() > 0) {
                gVarArr2 = new g[bVar.p0()];
            } else {
                gVarArr2 = q.d;
            }
            this.j = gVarArr2;
            for (int i7 = 0; i7 < bVar.p0(); i7++) {
                this.j[i7] = new g(bVar.o0(i7), hVar, this, i7, true, null);
            }
            for (int i8 = 0; i8 < bVar.B0(); i8++) {
                l lVar = this.k[i8];
                lVar.g = new g[lVar.k()];
                this.k[i8].f = 0;
            }
            for (int i9 = 0; i9 < bVar.v0(); i9++) {
                l lVarK = this.h[i9].k();
                if (lVarK != null) {
                    lVarK.g[l.i(lVarK)] = this.h[i9];
                }
            }
            int i10 = 0;
            for (l lVar2 : this.k) {
                if (lVar2.p()) {
                    i10++;
                } else if (i10 > 0) {
                    throw new d(this, "Synthetic oneofs must come last.", aVar);
                }
            }
            this.l = this.k.length - i10;
            hVar.h.b(this);
            if (bVar.s0() > 0) {
                this.m = new int[bVar.s0()];
                this.n = new int[bVar.s0()];
                for (p.b.c cVar : bVar.t0()) {
                    this.m[i2] = cVar.V();
                    this.n[i2] = cVar.T();
                    i2++;
                }
                Arrays.sort(this.m);
                Arrays.sort(this.n);
                return;
            }
            this.m = q.b;
            this.n = q.b;
        }
    }

    private static final class c {
        private final Set<h> a;
        private final boolean b;
        private final Map<String, i> c = new HashMap();

        private static final class a extends i {
            private final String a;
            private final String b;
            private final h c;

            a(String str, String str2, h hVar) {
                super(null);
                this.c = hVar;
                this.b = str2;
                this.a = str;
            }

            @Override // com.google.protobuf.q.i
            public h a() {
                return this.c;
            }

            @Override // com.google.protobuf.q.i
            public String c() {
                return this.b;
            }

            @Override // com.google.protobuf.q.i
            public String d() {
                return this.a;
            }

            @Override // com.google.protobuf.q.i
            public h1 e() {
                return this.c.e();
            }
        }

        enum b {
            TYPES_ONLY,
            AGGREGATES_ONLY,
            ALL_SYMBOLS
        }

        c(h[] hVarArr, boolean z) {
            this.a = Collections.newSetFromMap(new IdentityHashMap(hVarArr.length));
            this.b = z;
            for (h hVar : hVarArr) {
                this.a.add(hVar);
                e(hVar);
            }
            for (h hVar2 : this.a) {
                try {
                    a(hVar2.l(), hVar2);
                } catch (d e) {
                    throw new AssertionError(e);
                }
            }
        }

        private void e(h hVar) {
            for (h hVar2 : hVar.o()) {
                if (this.a.add(hVar2)) {
                    e(hVar2);
                }
            }
        }

        static void i(i iVar) throws d {
            String strD = iVar.d();
            a aVar = null;
            if (strD.length() == 0) {
                throw new d(iVar, "Missing name.", aVar);
            }
            for (int i = 0; i < strD.length(); i++) {
                char cCharAt = strD.charAt(i);
                if (('a' > cCharAt || cCharAt > 'z') && (('A' > cCharAt || cCharAt > 'Z') && cCharAt != '_' && ('0' > cCharAt || cCharAt > '9' || i <= 0))) {
                    throw new d(iVar, '\"' + strD + "\" is not a valid identifier.", aVar);
                }
            }
        }

        void a(String str, h hVar) throws d {
            String strSubstring;
            int iLastIndexOf = str.lastIndexOf(46);
            if (iLastIndexOf == -1) {
                strSubstring = str;
            } else {
                a(str.substring(0, iLastIndexOf), hVar);
                strSubstring = str.substring(iLastIndexOf + 1);
            }
            i iVarPut = this.c.put(str, new a(strSubstring, str, hVar));
            if (iVarPut != null) {
                this.c.put(str, iVarPut);
                if (iVarPut instanceof a) {
                    return;
                }
                throw new d(hVar, '\"' + strSubstring + "\" is already defined (as something other than a package) in file \"" + iVarPut.a().d() + "\".", (a) null);
            }
        }

        void b(i iVar) throws d {
            i(iVar);
            String strC = iVar.c();
            i iVarPut = this.c.put(strC, iVar);
            if (iVarPut != null) {
                this.c.put(strC, iVarPut);
                a aVar = null;
                if (iVar.a() != iVarPut.a()) {
                    throw new d(iVar, '\"' + strC + "\" is already defined in file \"" + iVarPut.a().d() + "\".", aVar);
                }
                int iLastIndexOf = strC.lastIndexOf(46);
                if (iLastIndexOf == -1) {
                    throw new d(iVar, '\"' + strC + "\" is already defined.", aVar);
                }
                throw new d(iVar, '\"' + strC.substring(iLastIndexOf + 1) + "\" is already defined in \"" + strC.substring(0, iLastIndexOf) + "\".", aVar);
            }
        }

        i c(String str) {
            return d(str, b.ALL_SYMBOLS);
        }

        i d(String str, b bVar) {
            i iVar = this.c.get(str);
            if (iVar != null && (bVar == b.ALL_SYMBOLS || ((bVar == b.TYPES_ONLY && g(iVar)) || (bVar == b.AGGREGATES_ONLY && f(iVar))))) {
                return iVar;
            }
            Iterator<h> it = this.a.iterator();
            while (it.hasNext()) {
                i iVar2 = it.next().h.c.get(str);
                if (iVar2 != null && (bVar == b.ALL_SYMBOLS || ((bVar == b.TYPES_ONLY && g(iVar2)) || (bVar == b.AGGREGATES_ONLY && f(iVar2))))) {
                    return iVar2;
                }
            }
            return null;
        }

        boolean f(i iVar) {
            return (iVar instanceof b) || (iVar instanceof e) || (iVar instanceof a) || (iVar instanceof m);
        }

        boolean g(i iVar) {
            return (iVar instanceof b) || (iVar instanceof e);
        }

        i h(String str, i iVar, b bVar) throws d {
            i iVarD;
            String string;
            if (str.startsWith(".")) {
                string = str.substring(1);
                iVarD = d(string, bVar);
            } else {
                int iIndexOf = str.indexOf(46);
                String strSubstring = iIndexOf == -1 ? str : str.substring(0, iIndexOf);
                StringBuilder sb = new StringBuilder(iVar.c());
                while (true) {
                    int iLastIndexOf = sb.lastIndexOf(".");
                    if (iLastIndexOf == -1) {
                        iVarD = d(str, bVar);
                        string = str;
                        break;
                    }
                    int i = iLastIndexOf + 1;
                    sb.setLength(i);
                    sb.append(strSubstring);
                    i iVarD2 = d(sb.toString(), b.AGGREGATES_ONLY);
                    if (iVarD2 != null) {
                        if (iIndexOf != -1) {
                            sb.setLength(i);
                            sb.append(str);
                            iVarD = d(sb.toString(), bVar);
                        } else {
                            iVarD = iVarD2;
                        }
                        string = sb.toString();
                        break;
                    }
                    sb.setLength(iLastIndexOf);
                }
            }
            if (iVarD != null) {
                return iVarD;
            }
            if (!this.b || bVar != b.TYPES_ONLY) {
                throw new d(iVar, '\"' + str + "\" is not defined.", (a) null);
            }
            q.a.warning("The descriptor for message type \"" + str + "\" cannot be found and a placeholder is created for it");
            b bVar2 = new b(string);
            this.a.add(bVar2.a());
            return bVar2;
        }
    }

    public static class d extends Exception {
        private static final long serialVersionUID = 5750205775490483148L;
        private final String a;
        private final h1 b;
        private final String c;

        /* synthetic */ d(h hVar, String str, a aVar) {
            this(hVar, str);
        }

        /* synthetic */ d(i iVar, String str, a aVar) {
            this(iVar, str);
        }

        /* synthetic */ d(i iVar, String str, Throwable th, a aVar) {
            this(iVar, str, th);
        }

        private d(i iVar, String str) {
            super(iVar.c() + ComposeSessionReplayConstants.Formats.COLON_SPACE + str);
            this.a = iVar.c();
            this.b = iVar.e();
            this.c = str;
        }

        private d(i iVar, String str, Throwable th) {
            this(iVar, str);
            initCause(th);
        }

        private d(h hVar, String str) {
            super(hVar.d() + ComposeSessionReplayConstants.Formats.COLON_SPACE + str);
            this.a = hVar.d();
            this.b = hVar.e();
            this.c = str;
        }
    }

    public static final class e extends i implements m0.d<f> {
        private final int a;
        private p.d b;
        private final String c;
        private final h d;
        private final b e;
        private final f[] f;
        private final f[] g;
        private final int h;
        private Map<Integer, WeakReference<f>> i;
        private ReferenceQueue<f> j;

        private static class a extends WeakReference<f> {
            private final int a;

            /* synthetic */ a(int i, f fVar, a aVar) {
                this(i, fVar);
            }

            private a(int i, f fVar) {
                super(fVar);
                this.a = i;
            }
        }

        /* synthetic */ e(p.d dVar, h hVar, b bVar, int i, a aVar) throws d {
            this(dVar, hVar, bVar, i);
        }

        @Override // com.google.protobuf.q.i
        public h a() {
            return this.d;
        }

        @Override // com.google.protobuf.q.i
        public String c() {
            return this.c;
        }

        @Override // com.google.protobuf.q.i
        public String d() {
            return this.b.getName();
        }

        public f g(String str) {
            i iVarC = this.d.h.c(this.c + '.' + str);
            if (iVarC instanceof f) {
                return (f) iVarC;
            }
            return null;
        }

        @Override // com.google.protobuf.m0.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public f findValueByNumber(int i) {
            return (f) q.j(this.g, this.h, f.f, i);
        }

        public f i(int i) {
            f fVar;
            f fVarFindValueByNumber = findValueByNumber(i);
            if (fVarFindValueByNumber != null) {
                return fVarFindValueByNumber;
            }
            synchronized (this) {
                try {
                    if (this.j == null) {
                        this.j = new ReferenceQueue<>();
                        this.i = new HashMap();
                    } else {
                        while (true) {
                            a aVar = (a) this.j.poll();
                            if (aVar == null) {
                                break;
                            }
                            this.i.remove(Integer.valueOf(aVar.a));
                        }
                    }
                    WeakReference<f> weakReference = this.i.get(Integer.valueOf(i));
                    a aVar2 = null;
                    fVar = weakReference == null ? null : weakReference.get();
                    if (fVar == null) {
                        fVar = new f(this, Integer.valueOf(i), aVar2);
                        this.i.put(Integer.valueOf(i), new a(i, fVar, aVar2));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return fVar;
        }

        public List<f> j() {
            return Collections.unmodifiableList(Arrays.asList(this.f));
        }

        @Override // com.google.protobuf.q.i
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public p.d e() {
            return this.b;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private e(p.d dVar, h hVar, b bVar, int i) throws d {
            a aVar = null;
            super(aVar);
            this.i = null;
            this.j = null;
            this.a = i;
            this.b = dVar;
            this.c = q.k(hVar, bVar, dVar.getName());
            this.d = hVar;
            this.e = bVar;
            if (dVar.h0() == 0) {
                throw new d(this, "Enums must contain at least one value.", aVar);
            }
            this.f = new f[dVar.h0()];
            int i2 = 0;
            for (int i3 = 0; i3 < dVar.h0(); i3++) {
                this.f[i3] = new f(dVar.g0(i3), hVar, this, i3, null);
            }
            f[] fVarArr = (f[]) this.f.clone();
            this.g = fVarArr;
            Arrays.sort(fVarArr, f.e);
            for (int i4 = 1; i4 < dVar.h0(); i4++) {
                f[] fVarArr2 = this.g;
                f fVar = fVarArr2[i2];
                f fVar2 = fVarArr2[i4];
                if (fVar.getNumber() != fVar2.getNumber()) {
                    i2++;
                    this.g[i2] = fVar2;
                }
            }
            int i5 = i2 + 1;
            this.h = i5;
            Arrays.fill(this.g, i5, dVar.h0(), (Object) null);
            hVar.h.b(this);
        }
    }

    public static final class f extends i implements m0.c {
        static final Comparator<f> e = new a();
        static final k<f> f = new b();
        private final int a;
        private p.f b;
        private final String c;
        private final e d;

        class a implements Comparator<f> {
            a() {
            }

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(f fVar, f fVar2) {
                return Integer.valueOf(fVar.getNumber()).compareTo(Integer.valueOf(fVar2.getNumber()));
            }
        }

        class b implements k<f> {
            b() {
            }

            @Override // com.google.protobuf.q.k
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public int a(f fVar) {
                return fVar.getNumber();
            }
        }

        /* synthetic */ f(p.f fVar, h hVar, e eVar, int i, a aVar) throws d {
            this(fVar, hVar, eVar, i);
        }

        @Override // com.google.protobuf.q.i
        public h a() {
            return this.d.d;
        }

        @Override // com.google.protobuf.q.i
        public String c() {
            return this.c;
        }

        @Override // com.google.protobuf.q.i
        public String d() {
            return this.b.getName();
        }

        public int f() {
            return this.a;
        }

        public e g() {
            return this.d;
        }

        @Override // com.google.protobuf.m0.c
        public int getNumber() {
            return this.b.U();
        }

        @Override // com.google.protobuf.q.i
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public p.f e() {
            return this.b;
        }

        public String toString() {
            return this.b.getName();
        }

        /* synthetic */ f(e eVar, Integer num, a aVar) {
            this(eVar, num);
        }

        private f(p.f fVar, h hVar, e eVar, int i) throws d {
            super(null);
            this.a = i;
            this.b = fVar;
            this.d = eVar;
            this.c = eVar.c() + '.' + fVar.getName();
            hVar.h.b(this);
        }

        private f(e eVar, Integer num) {
            super(null);
            p.f fVarE = p.f.a0().Y("UNKNOWN_ENUM_VALUE_" + eVar.d() + ComposeSessionReplayConstants.CacheKeys.SEPARATOR + num).Z(num.intValue()).build();
            this.a = -1;
            this.b = fVarE;
            this.d = eVar;
            this.c = eVar.c() + '.' + fVarE.getName();
        }
    }

    public static final class g extends i implements Comparable<g>, f0.c<g> {
        private static final k<g> m = new a();
        private static final e3.b[] n = e3.b.values();
        private final int a;
        private p.j b;
        private final String c;
        private final h d;
        private final b e;
        private final boolean f;
        private c g;
        private b h;
        private b i;
        private l j;
        private e k;
        private Object l;

        class a implements k<g> {
            a() {
            }

            @Override // com.google.protobuf.q.k
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public int a(g gVar) {
                return gVar.getNumber();
            }
        }

        public enum b {
            INT(0),
            LONG(0L),
            FLOAT(Float.valueOf(0.0f)),
            DOUBLE(Double.valueOf(0.0d)),
            BOOLEAN(Boolean.FALSE),
            STRING(""),
            BYTE_STRING(com.google.protobuf.j.b),
            ENUM(null),
            MESSAGE(null);

            private final Object defaultDefault;

            b(Object obj) {
                this.defaultDefault = obj;
            }
        }

        /* JADX WARN: Enum visitor error
        jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INT64' uses external variables
        	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
        	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
        	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
        	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
        	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
        	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
         */
        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        public static final class c {
            private static final /* synthetic */ c[] $VALUES;
            public static final c BOOL;
            public static final c BYTES;
            public static final c DOUBLE;
            public static final c ENUM;
            public static final c FIXED32;
            public static final c FIXED64;
            public static final c FLOAT;
            public static final c GROUP;
            public static final c INT32;
            public static final c INT64;
            public static final c MESSAGE;
            public static final c SFIXED32;
            public static final c SFIXED64;
            public static final c SINT32;
            public static final c SINT64;
            public static final c STRING;
            public static final c UINT32;
            public static final c UINT64;
            private static final c[] types;
            private final b javaType;

            static {
                c cVar = new c("DOUBLE", 0, b.DOUBLE);
                DOUBLE = cVar;
                c cVar2 = new c("FLOAT", 1, b.FLOAT);
                FLOAT = cVar2;
                b bVar = b.LONG;
                c cVar3 = new c("INT64", 2, bVar);
                INT64 = cVar3;
                c cVar4 = new c("UINT64", 3, bVar);
                UINT64 = cVar4;
                b bVar2 = b.INT;
                c cVar5 = new c("INT32", 4, bVar2);
                INT32 = cVar5;
                c cVar6 = new c("FIXED64", 5, bVar);
                FIXED64 = cVar6;
                c cVar7 = new c("FIXED32", 6, bVar2);
                FIXED32 = cVar7;
                c cVar8 = new c("BOOL", 7, b.BOOLEAN);
                BOOL = cVar8;
                c cVar9 = new c("STRING", 8, b.STRING);
                STRING = cVar9;
                b bVar3 = b.MESSAGE;
                c cVar10 = new c("GROUP", 9, bVar3);
                GROUP = cVar10;
                c cVar11 = new c("MESSAGE", 10, bVar3);
                MESSAGE = cVar11;
                c cVar12 = new c("BYTES", 11, b.BYTE_STRING);
                BYTES = cVar12;
                c cVar13 = new c("UINT32", 12, bVar2);
                UINT32 = cVar13;
                c cVar14 = new c("ENUM", 13, b.ENUM);
                ENUM = cVar14;
                c cVar15 = new c("SFIXED32", 14, bVar2);
                SFIXED32 = cVar15;
                c cVar16 = new c("SFIXED64", 15, bVar);
                SFIXED64 = cVar16;
                c cVar17 = new c("SINT32", 16, bVar2);
                SINT32 = cVar17;
                c cVar18 = new c("SINT64", 17, bVar);
                SINT64 = cVar18;
                $VALUES = new c[]{cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9, cVar10, cVar11, cVar12, cVar13, cVar14, cVar15, cVar16, cVar17, cVar18};
                types = values();
            }

            private c(String str, int i, b bVar) {
                super(str, i);
                this.javaType = bVar;
            }

            public static c valueOf(String str) {
                return (c) Enum.valueOf(c.class, str);
            }

            public static c[] values() {
                return (c[]) $VALUES.clone();
            }

            public b getJavaType() {
                return this.javaType;
            }

            public p.j.d toProto() {
                return p.j.d.forNumber(ordinal() + 1);
            }

            public static c valueOf(p.j.d dVar) {
                return types[dVar.getNumber() - 1];
            }
        }

        static {
            if (c.types.length != p.j.d.values().length) {
                throw new RuntimeException("descriptor.proto has a new declared type but Descriptors.java wasn't updated.");
            }
        }

        /* synthetic */ g(p.j jVar, h hVar, b bVar, int i, boolean z, a aVar) throws d {
            this(jVar, hVar, bVar, i, z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public void j() throws d {
            a aVar = null;
            if (this.b.t0()) {
                i iVarH = this.d.h.h(this.b.j0(), this, c.b.TYPES_ONLY);
                if (!(iVarH instanceof b)) {
                    throw new d(this, '\"' + this.b.j0() + "\" is not a message type.", aVar);
                }
                this.h = (b) iVarH;
                if (!l().s(getNumber())) {
                    throw new d(this, '\"' + l().c() + "\" does not declare " + getNumber() + " as an extension number.", aVar);
                }
            }
            if (this.b.C0()) {
                i iVarH2 = this.d.h.h(this.b.r0(), this, c.b.TYPES_ONLY);
                if (!this.b.B0()) {
                    if (iVarH2 instanceof b) {
                        this.g = c.MESSAGE;
                    } else {
                        if (!(iVarH2 instanceof e)) {
                            throw new d(this, '\"' + this.b.r0() + "\" is not a type.", aVar);
                        }
                        this.g = c.ENUM;
                    }
                }
                if (s() == b.MESSAGE) {
                    if (!(iVarH2 instanceof b)) {
                        throw new d(this, '\"' + this.b.r0() + "\" is not a message type.", aVar);
                    }
                    this.i = (b) iVarH2;
                    if (this.b.s0()) {
                        throw new d(this, "Messages can't have default values.", aVar);
                    }
                } else {
                    if (s() != b.ENUM) {
                        throw new d(this, "Field with primitive type has type_name.", aVar);
                    }
                    if (!(iVarH2 instanceof e)) {
                        throw new d(this, '\"' + this.b.r0() + "\" is not an enum type.", aVar);
                    }
                    this.k = (e) iVarH2;
                }
            } else if (s() == b.MESSAGE || s() == b.ENUM) {
                throw new d(this, "Field with message or enum type missing type_name.", aVar);
            }
            if (this.b.o0().w0() && !C()) {
                throw new d(this, "[packed = true] can only be specified for repeated primitive fields.", aVar);
            }
            if (this.b.s0()) {
                if (isRepeated()) {
                    throw new d(this, "Repeated fields cannot have default values.", aVar);
                }
                try {
                    switch (a.a[w().ordinal()]) {
                        case 1:
                        case 2:
                        case 3:
                            this.l = Integer.valueOf(o2.j(this.b.i0()));
                            break;
                        case 4:
                        case 5:
                            this.l = Integer.valueOf(o2.m(this.b.i0()));
                            break;
                        case 6:
                        case 7:
                        case 8:
                            this.l = Long.valueOf(o2.k(this.b.i0()));
                            break;
                        case 9:
                        case 10:
                            this.l = Long.valueOf(o2.n(this.b.i0()));
                            break;
                        case TYPE_MESSAGE_VALUE:
                            if (this.b.i0().equals("inf")) {
                                this.l = Float.valueOf(Float.POSITIVE_INFINITY);
                            } else if (this.b.i0().equals("-inf")) {
                                this.l = Float.valueOf(Float.NEGATIVE_INFINITY);
                            } else if (!this.b.i0().equals("nan")) {
                                this.l = Float.valueOf(this.b.i0());
                            } else {
                                this.l = Float.valueOf(Float.NaN);
                            }
                            break;
                        case TYPE_BYTES_VALUE:
                            if (this.b.i0().equals("inf")) {
                                this.l = Double.valueOf(Double.POSITIVE_INFINITY);
                            } else if (this.b.i0().equals("-inf")) {
                                this.l = Double.valueOf(Double.NEGATIVE_INFINITY);
                            } else if (!this.b.i0().equals("nan")) {
                                this.l = Double.valueOf(this.b.i0());
                            } else {
                                this.l = Double.valueOf(Double.NaN);
                            }
                            break;
                        case TYPE_UINT32_VALUE:
                            this.l = Boolean.valueOf(this.b.i0());
                            break;
                        case 14:
                            this.l = this.b.i0();
                            break;
                        case TYPE_SFIXED32_VALUE:
                            try {
                                this.l = o2.p(this.b.i0());
                            } catch (o2.b e) {
                                throw new d(this, "Couldn't parse default value: " + e.getMessage(), e, aVar);
                            }
                            break;
                        case 16:
                            f fVarG = this.k.g(this.b.i0());
                            this.l = fVarG;
                            if (fVarG == null) {
                                throw new d(this, "Unknown enum default value: \"" + this.b.i0() + '\"', aVar);
                            }
                            break;
                            break;
                        case TYPE_SINT32_VALUE:
                        case TYPE_SINT64_VALUE:
                            throw new d(this, "Message type had default value.", aVar);
                    }
                } catch (NumberFormatException e2) {
                    throw new d(this, "Could not parse default value: \"" + this.b.i0() + '\"', e2, aVar);
                }
            } else if (isRepeated()) {
                this.l = Collections.EMPTY_LIST;
            } else {
                int i = a.b[s().ordinal()];
                if (i == 1) {
                    this.l = this.k.j().get(0);
                } else if (i != 2) {
                    this.l = s().defaultDefault;
                } else {
                    this.l = null;
                }
            }
            b bVar = this.h;
            if (bVar == null || !bVar.p().k0()) {
                return;
            }
            if (!z()) {
                throw new d(this, "MessageSets cannot have fields, only extensions.", aVar);
            }
            if (!B() || w() != c.MESSAGE) {
                throw new d(this, "Extensions of MessageSets must be optional messages.", aVar);
            }
        }

        public boolean A() {
            return w() == c.MESSAGE && isRepeated() && t().p().j0();
        }

        public boolean B() {
            return this.b.l0() == p.j.c.LABEL_OPTIONAL;
        }

        public boolean C() {
            return isRepeated() && getLiteType().isPackable();
        }

        public boolean D() {
            return this.b.l0() == p.j.c.LABEL_REQUIRED;
        }

        public boolean E() {
            return w() == c.ENUM && a().p() == h.a.PROTO2;
        }

        public boolean F() {
            if (this.g != c.STRING) {
                return false;
            }
            if (l().p().j0() || a().p() == h.a.PROTO3) {
                return true;
            }
            return a().k().T0();
        }

        @Override // com.google.protobuf.q.i
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public p.j e() {
            return this.b;
        }

        @Override // com.google.protobuf.q.i
        public h a() {
            return this.d;
        }

        @Override // com.google.protobuf.f0.c
        public k1.a b(k1.a aVar, k1 k1Var) {
            return ((h1.a) aVar).mergeFrom((h1) k1Var);
        }

        @Override // com.google.protobuf.q.i
        public String c() {
            return this.c;
        }

        @Override // com.google.protobuf.q.i
        public String d() {
            return this.b.getName();
        }

        @Override // com.google.protobuf.f0.c
        public e3.c getLiteJavaType() {
            return getLiteType().getJavaType();
        }

        @Override // com.google.protobuf.f0.c
        public e3.b getLiteType() {
            return n[this.g.ordinal()];
        }

        @Override // com.google.protobuf.f0.c
        public int getNumber() {
            return this.b.m0();
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public int compareTo(g gVar) {
            if (gVar.h == this.h) {
                return getNumber() - gVar.getNumber();
            }
            throw new IllegalArgumentException("FieldDescriptors can only be compared to other FieldDescriptors for fields of the same message type.");
        }

        @Override // com.google.protobuf.f0.c
        public boolean isPacked() {
            if (!C()) {
                return false;
            }
            if (a().p() == h.a.PROTO2) {
                return u().w0();
            }
            return !u().L0() || u().w0();
        }

        @Override // com.google.protobuf.f0.c
        public boolean isRepeated() {
            return this.b.l0() == p.j.c.LABEL_REPEATED;
        }

        public l k() {
            return this.j;
        }

        public b l() {
            return this.h;
        }

        public Object o() {
            if (s() != b.MESSAGE) {
                return this.l;
            }
            throw new UnsupportedOperationException("FieldDescriptor.getDefaultValue() called on an embedded message field.");
        }

        public e p() {
            if (s() == b.ENUM) {
                return this.k;
            }
            throw new UnsupportedOperationException(String.format("This field is not of enum type. (%s)", this.c));
        }

        public b q() {
            if (z()) {
                return this.e;
            }
            throw new UnsupportedOperationException(String.format("This field is not an extension. (%s)", this.c));
        }

        public int r() {
            return this.a;
        }

        public b s() {
            return this.g.getJavaType();
        }

        public b t() {
            if (s() == b.MESSAGE) {
                return this.i;
            }
            throw new UnsupportedOperationException(String.format("This field is not of message type. (%s)", this.c));
        }

        public String toString() {
            return c();
        }

        public p.k u() {
            return this.b.o0();
        }

        public l v() {
            l lVar = this.j;
            if (lVar == null || lVar.p()) {
                return null;
            }
            return this.j;
        }

        public c w() {
            return this.g;
        }

        @Deprecated
        public boolean x() {
            if (this.f) {
                return true;
            }
            return this.d.p() == h.a.PROTO2 && B() && k() == null;
        }

        public boolean y() {
            if (isRepeated()) {
                return false;
            }
            return w() == c.MESSAGE || w() == c.GROUP || k() != null || this.d.p() == h.a.PROTO2;
        }

        public boolean z() {
            return this.b.t0();
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private g(p.j jVar, h hVar, b bVar, int i, boolean z) throws d {
            a aVar = null;
            super(aVar);
            this.a = i;
            this.b = jVar;
            this.c = q.k(hVar, bVar, jVar.getName());
            this.d = hVar;
            if (jVar.B0()) {
                this.g = c.valueOf(jVar.q0());
            }
            this.f = jVar.p0();
            if (getNumber() <= 0) {
                throw new d(this, "Field numbers must be positive integers.", aVar);
            }
            if (z) {
                if (!jVar.t0()) {
                    throw new d(this, "FieldDescriptorProto.extendee not set for extension field.", aVar);
                }
                this.h = null;
                if (bVar != null) {
                    this.e = bVar;
                } else {
                    this.e = null;
                }
                if (jVar.y0()) {
                    throw new d(this, "FieldDescriptorProto.oneof_index set for extension field.", aVar);
                }
                this.j = null;
            } else {
                if (jVar.t0()) {
                    throw new d(this, "FieldDescriptorProto.extendee set for non-extension field.", aVar);
                }
                this.h = bVar;
                if (!jVar.y0()) {
                    this.j = null;
                } else {
                    if (jVar.n0() < 0 || jVar.n0() >= bVar.e().B0()) {
                        throw new d(this, "FieldDescriptorProto.oneof_index is out of range for type " + bVar.d(), aVar);
                    }
                    l lVar = bVar.o().get(jVar.n0());
                    this.j = lVar;
                    l.i(lVar);
                }
                this.e = null;
            }
            hVar.h.b(this);
        }
    }

    public static abstract class i {
        /* synthetic */ i(a aVar) {
            this();
        }

        public abstract h a();

        public abstract String c();

        public abstract String d();

        public abstract h1 e();

        private i() {
        }
    }

    public static final class j extends i {
        private final int a;
        private p.o b;
        private final String c;
        private final h d;
        private final m e;
        private b f;
        private b g;

        /* synthetic */ j(p.o oVar, h hVar, m mVar, int i, a aVar) throws d {
            this(oVar, hVar, mVar, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g() throws d {
            c cVar = a().h;
            String strB0 = this.b.b0();
            c.b bVar = c.b.TYPES_ONLY;
            i iVarH = cVar.h(strB0, this, bVar);
            a aVar = null;
            if (!(iVarH instanceof b)) {
                throw new d(this, '\"' + this.b.b0() + "\" is not a message type.", aVar);
            }
            this.f = (b) iVarH;
            i iVarH2 = a().h.h(this.b.e0(), this, bVar);
            if (iVarH2 instanceof b) {
                this.g = (b) iVarH2;
                return;
            }
            throw new d(this, '\"' + this.b.e0() + "\" is not a message type.", aVar);
        }

        @Override // com.google.protobuf.q.i
        public h a() {
            return this.d;
        }

        @Override // com.google.protobuf.q.i
        public String c() {
            return this.c;
        }

        @Override // com.google.protobuf.q.i
        public String d() {
            return this.b.getName();
        }

        @Override // com.google.protobuf.q.i
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public p.o e() {
            return this.b;
        }

        private j(p.o oVar, h hVar, m mVar, int i) throws d {
            super(null);
            this.a = i;
            this.b = oVar;
            this.d = hVar;
            this.e = mVar;
            this.c = mVar.c() + '.' + oVar.getName();
            hVar.h.b(this);
        }
    }

    private interface k<T> {
        int a(T t);
    }

    public static final class l extends i {
        private final int a;
        private p.q b;
        private final String c;
        private final h d;
        private b e;
        private int f;
        private g[] g;

        /* synthetic */ l(p.q qVar, h hVar, b bVar, int i, a aVar) {
            this(qVar, hVar, bVar, i);
        }

        static /* synthetic */ int i(l lVar) {
            int i = lVar.f;
            lVar.f = i + 1;
            return i;
        }

        @Override // com.google.protobuf.q.i
        public h a() {
            return this.d;
        }

        @Override // com.google.protobuf.q.i
        public String c() {
            return this.c;
        }

        @Override // com.google.protobuf.q.i
        public String d() {
            return this.b.getName();
        }

        public b j() {
            return this.e;
        }

        public int k() {
            return this.f;
        }

        public List<g> l() {
            return Collections.unmodifiableList(Arrays.asList(this.g));
        }

        public int o() {
            return this.a;
        }

        @Deprecated
        public boolean p() {
            g[] gVarArr = this.g;
            return gVarArr.length == 1 && gVarArr[0].f;
        }

        @Override // com.google.protobuf.q.i
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public p.q e() {
            return this.b;
        }

        private l(p.q qVar, h hVar, b bVar, int i) {
            super(null);
            this.b = qVar;
            this.c = q.k(hVar, bVar, qVar.getName());
            this.d = hVar;
            this.a = i;
            this.e = bVar;
            this.f = 0;
        }
    }

    public static final class m extends i {
        private final int a;
        private p.s b;
        private final String c;
        private final h d;
        private j[] e;

        /* synthetic */ m(p.s sVar, h hVar, int i, a aVar) throws d {
            this(sVar, hVar, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g() throws d {
            for (j jVar : this.e) {
                jVar.g();
            }
        }

        @Override // com.google.protobuf.q.i
        public h a() {
            return this.d;
        }

        @Override // com.google.protobuf.q.i
        public String c() {
            return this.c;
        }

        @Override // com.google.protobuf.q.i
        public String d() {
            return this.b.getName();
        }

        @Override // com.google.protobuf.q.i
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public p.s e() {
            return this.b;
        }

        private m(p.s sVar, h hVar, int i) throws d {
            super(null);
            this.a = i;
            this.b = sVar;
            this.c = q.k(hVar, null, sVar.getName());
            this.d = hVar;
            this.e = new j[sVar.W()];
            for (int i2 = 0; i2 < sVar.W(); i2++) {
                this.e[i2] = new j(sVar.V(i2), hVar, this, i2, null);
            }
            hVar.h.b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> T j(T[] tArr, int i2, k<T> kVar, int i3) {
        int i4 = i2 - 1;
        int i5 = 0;
        while (i5 <= i4) {
            int i6 = (i5 + i4) / 2;
            T t = tArr[i6];
            int iA = kVar.a(t);
            if (i3 < iA) {
                i4 = i6 - 1;
            } else {
                if (i3 <= iA) {
                    return t;
                }
                i5 = i6 + 1;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String k(h hVar, b bVar, String str) {
        if (bVar != null) {
            return bVar.c() + '.' + str;
        }
        String strL = hVar.l();
        if (strL.isEmpty()) {
            return str;
        }
        return strL + '.' + str;
    }

    public static final class h extends i {
        private p.l a;
        private final b[] b;
        private final e[] c;
        private final m[] d;
        private final g[] e;
        private final h[] f;
        private final h[] g;
        private final c h;

        @Deprecated
        public enum a {
            UNKNOWN("unknown"),
            PROTO2("proto2"),
            PROTO3("proto3"),
            EDITIONS("editions");

            private final String name;

            a(String str) {
                this.name = str;
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private h(p.l lVar, h[] hVarArr, c cVar, boolean z) throws d {
            a aVar = null;
            super(aVar);
            this.h = cVar;
            this.a = lVar;
            this.f = (h[]) hVarArr.clone();
            HashMap map = new HashMap();
            for (h hVar : hVarArr) {
                map.put(hVar.d(), hVar);
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < lVar.F0(); i++) {
                int iE0 = lVar.E0(i);
                if (iE0 < 0 || iE0 >= lVar.q0()) {
                    throw new d(this, "Invalid public dependency index.", aVar);
                }
                String strP0 = lVar.p0(iE0);
                h hVar2 = (h) map.get(strP0);
                if (hVar2 != null) {
                    arrayList.add(hVar2);
                } else if (!z) {
                    throw new d(this, "Invalid public dependency: " + strP0, aVar);
                }
            }
            h[] hVarArr2 = new h[arrayList.size()];
            this.g = hVarArr2;
            arrayList.toArray(hVarArr2);
            cVar.a(l(), this);
            this.b = lVar.A0() > 0 ? new b[lVar.A0()] : q.c;
            for (int i2 = 0; i2 < lVar.A0(); i2++) {
                this.b[i2] = new b(lVar.z0(i2), this, null, i2, null);
            }
            this.c = lVar.u0() > 0 ? new e[lVar.u0()] : q.e;
            for (int i3 = 0; i3 < lVar.u0(); i3++) {
                this.c[i3] = new e(lVar.t0(i3), this, null, i3, null);
            }
            this.d = lVar.I0() > 0 ? new m[lVar.I0()] : q.f;
            for (int i4 = 0; i4 < lVar.I0(); i4++) {
                this.d[i4] = new m(lVar.H0(i4), this, i4, aVar);
            }
            this.e = lVar.x0() > 0 ? new g[lVar.x0()] : q.d;
            for (int i5 = 0; i5 < lVar.x0(); i5++) {
                this.e[i5] = new g(lVar.w0(i5), this, null, i5, true, null);
            }
        }

        public static h g(p.l lVar, h[] hVarArr, boolean z) throws d {
            h hVar = new h(lVar, hVarArr, new c(hVarArr, z), z);
            hVar.h();
            return hVar;
        }

        private void h() throws d {
            for (b bVar : this.b) {
                bVar.g();
            }
            for (m mVar : this.d) {
                mVar.g();
            }
            for (g gVar : this.e) {
                gVar.j();
            }
        }

        public static h q(String[] strArr, h[] hVarArr) {
            try {
                p.l lVarA1 = p.l.a1(r(strArr));
                try {
                    return g(lVarA1, hVarArr, true);
                } catch (d e) {
                    throw new IllegalArgumentException("Invalid embedded descriptor for \"" + lVarA1.getName() + "\".", e);
                }
            } catch (n0 e2) {
                throw new IllegalArgumentException("Failed to parse protocol buffer descriptor for generated code.", e2);
            }
        }

        private static byte[] r(String[] strArr) {
            if (strArr.length == 1) {
                return strArr[0].getBytes(m0.c);
            }
            StringBuilder sb = new StringBuilder();
            for (String str : strArr) {
                sb.append(str);
            }
            return sb.toString().getBytes(m0.c);
        }

        @Override // com.google.protobuf.q.i
        public h a() {
            return this;
        }

        @Override // com.google.protobuf.q.i
        public String c() {
            return this.a.getName();
        }

        @Override // com.google.protobuf.q.i
        public String d() {
            return this.a.getName();
        }

        public List<e> i() {
            return Collections.unmodifiableList(Arrays.asList(this.c));
        }

        public List<b> j() {
            return Collections.unmodifiableList(Arrays.asList(this.b));
        }

        public p.m k() {
            return this.a.C0();
        }

        public String l() {
            return this.a.D0();
        }

        public List<h> o() {
            return Collections.unmodifiableList(Arrays.asList(this.g));
        }

        @Deprecated
        public a p() {
            a aVar = a.PROTO3;
            if (aVar.name.equals(this.a.M0())) {
                return aVar;
            }
            a aVar2 = a.EDITIONS;
            return aVar2.name.equals(this.a.M0()) ? aVar2 : a.PROTO2;
        }

        @Override // com.google.protobuf.q.i
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public p.l e() {
            return this.a;
        }

        h(String str, b bVar) throws d {
            super(null);
            c cVar = new c(new h[0], true);
            this.h = cVar;
            this.a = p.l.X0().C0(bVar.c() + ".placeholder.proto").D0(str).C(bVar.e()).build();
            this.f = new h[0];
            this.g = new h[0];
            this.b = new b[]{bVar};
            this.c = q.e;
            this.d = q.f;
            this.e = q.d;
            cVar.a(str, this);
            cVar.b(bVar);
        }
    }
}
