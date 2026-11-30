package d6;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.common.collect.b2;
import com.google.common.collect.p0;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, k> f11960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<String> f11961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseBooleanArray f11962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseBooleanArray f11963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f11964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f11965f;

    private static final class a implements c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String[] f11966e = {"id", "key", "metadata"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b6.b f11967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray<k> f11968b = new SparseArray<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f11969c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f11970d;

        public a(b6.b bVar) {
            this.f11967a = bVar;
        }

        private void i(SQLiteDatabase sQLiteDatabase, k kVar) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            l.r(kVar.d(), new DataOutputStream(byteArrayOutputStream));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(kVar.f11953a));
            contentValues.put("key", kVar.f11954b);
            contentValues.put("metadata", byteArray);
            sQLiteDatabase.replaceOrThrow((String) com.google.common.base.p.s(this.f11970d), null, contentValues);
        }

        private static void j(b6.b bVar, String str) throws b6.a {
            try {
                String strN = n(str);
                SQLiteDatabase writableDatabase = bVar.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    b6.d.c(writableDatabase, 1, str);
                    l(writableDatabase, strN);
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e7) {
                throw new b6.a(e7);
            }
        }

        private void k(SQLiteDatabase sQLiteDatabase, int i6) {
            sQLiteDatabase.delete((String) com.google.common.base.p.s(this.f11970d), "id = ?", new String[]{Integer.toString(i6)});
        }

        private static void l(SQLiteDatabase sQLiteDatabase, String str) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        }

        private Cursor m() {
            return this.f11967a.getReadableDatabase().query((String) com.google.common.base.p.s(this.f11970d), f11966e, null, null, null, null, null);
        }

        private static String n(String str) {
            return "ExoPlayerCacheIndex" + str;
        }

        private void o(SQLiteDatabase sQLiteDatabase) throws b6.a {
            b6.d.d(sQLiteDatabase, 1, (String) com.google.common.base.p.s(this.f11969c), 1);
            l(sQLiteDatabase, (String) com.google.common.base.p.s(this.f11970d));
            sQLiteDatabase.execSQL("CREATE TABLE " + this.f11970d + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
        }

        @Override // d6.l.c
        public void a(long j6) {
            String hexString = Long.toHexString(j6);
            this.f11969c = hexString;
            this.f11970d = n(hexString);
        }

        @Override // d6.l.c
        public void b(HashMap<String, k> map) throws IOException {
            try {
                SQLiteDatabase writableDatabase = this.f11967a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    o(writableDatabase);
                    Iterator<k> it = map.values().iterator();
                    while (it.hasNext()) {
                        i(writableDatabase, it.next());
                    }
                    writableDatabase.setTransactionSuccessful();
                    this.f11968b.clear();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e7) {
                throw new b6.a(e7);
            }
        }

        @Override // d6.l.c
        public void c(k kVar) {
            this.f11968b.put(kVar.f11953a, kVar);
        }

        @Override // d6.l.c
        public void d(k kVar, boolean z6) {
            if (z6) {
                this.f11968b.delete(kVar.f11953a);
            } else {
                this.f11968b.put(kVar.f11953a, null);
            }
        }

        @Override // d6.l.c
        public boolean e() throws b6.a {
            try {
                return b6.d.b(this.f11967a.getReadableDatabase(), 1, (String) com.google.common.base.p.s(this.f11969c)) != -1;
            } catch (SQLException e7) {
                throw new b6.a(e7);
            }
        }

        @Override // d6.l.c
        public void f(HashMap<String, k> map) throws IOException {
            if (this.f11968b.size() == 0) {
                return;
            }
            try {
                SQLiteDatabase writableDatabase = this.f11967a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                for (int i6 = 0; i6 < this.f11968b.size(); i6++) {
                    try {
                        k kVarValueAt = this.f11968b.valueAt(i6);
                        if (kVarValueAt == null) {
                            k(writableDatabase, this.f11968b.keyAt(i6));
                        } else {
                            i(writableDatabase, kVarValueAt);
                        }
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                writableDatabase.setTransactionSuccessful();
                this.f11968b.clear();
                writableDatabase.endTransaction();
            } catch (SQLException e7) {
                throw new b6.a(e7);
            }
        }

        @Override // d6.l.c
        public void g(HashMap<String, k> map, SparseArray<String> sparseArray) throws IOException {
            com.google.common.base.p.y(this.f11968b.size() == 0);
            try {
                if (b6.d.b(this.f11967a.getReadableDatabase(), 1, (String) com.google.common.base.p.s(this.f11969c)) != 1) {
                    SQLiteDatabase writableDatabase = this.f11967a.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        o(writableDatabase);
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                Cursor cursorM = m();
                while (cursorM.moveToNext()) {
                    try {
                        k kVar = new k(cursorM.getInt(0), (String) com.google.common.base.p.s(cursorM.getString(1)), l.o(new DataInputStream(new ByteArrayInputStream(cursorM.getBlob(2)))));
                        map.put(kVar.f11954b, kVar);
                        sparseArray.put(kVar.f11953a, kVar.f11954b);
                    } catch (Throwable th2) {
                        if (cursorM != null) {
                            try {
                                cursorM.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                }
                cursorM.close();
            } catch (SQLiteException e7) {
                map.clear();
                sparseArray.clear();
                throw new b6.a(e7);
            }
        }

        @Override // d6.l.c
        public void h() throws b6.a {
            j(this.f11967a, (String) com.google.common.base.p.s(this.f11969c));
        }
    }

    private static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f11971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Cipher f11972b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final SecretKeySpec f11973c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final SecureRandom f11974d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final z5.b f11975e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f11976f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private q f11977g;

        public b(File file, byte[] bArr, boolean z6) {
            Cipher cipher;
            SecretKeySpec secretKeySpec;
            com.google.common.base.p.y((bArr == null && z6) ? false : true);
            if (bArr != null) {
                com.google.common.base.p.d(bArr.length == 16);
                try {
                    cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
                    secretKeySpec = new SecretKeySpec(bArr, "AES");
                } catch (NoSuchAlgorithmException | NoSuchPaddingException e7) {
                    throw new IllegalStateException(e7);
                }
            } else {
                com.google.common.base.p.d(!z6);
                cipher = null;
                secretKeySpec = null;
            }
            this.f11971a = z6;
            this.f11972b = cipher;
            this.f11973c = secretKeySpec;
            this.f11974d = z6 ? new SecureRandom() : null;
            this.f11975e = new z5.b(file);
        }

        private int i(k kVar, int i6) {
            int i7;
            int iHashCode;
            int iHashCode2 = (kVar.f11953a * 31) + kVar.f11954b.hashCode();
            if (i6 < 2) {
                long jB = m.b(kVar.d());
                i7 = iHashCode2 * 31;
                iHashCode = (int) (jB ^ (jB >>> 32));
            } else {
                i7 = iHashCode2 * 31;
                iHashCode = kVar.d().hashCode();
            }
            return i7 + iHashCode;
        }

        private k j(int i6, DataInputStream dataInputStream) throws IOException {
            o oVarO;
            int i7 = dataInputStream.readInt();
            String utf = dataInputStream.readUTF();
            if (i6 < 2) {
                long j6 = dataInputStream.readLong();
                n nVar = new n();
                n.g(nVar, j6);
                oVarO = o.f11980c.f(nVar);
            } else {
                oVarO = l.o(dataInputStream);
            }
            return new k(i7, utf, oVarO);
        }

        private boolean k(HashMap<String, k> map, SparseArray<String> sparseArray) throws Throwable {
            if (!this.f11975e.c()) {
                return true;
            }
            DataInputStream dataInputStream = null;
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(this.f11975e.d());
                DataInputStream dataInputStream2 = new DataInputStream(bufferedInputStream);
                try {
                    int i6 = dataInputStream2.readInt();
                    if (i6 >= 0 && i6 <= 2) {
                        if ((dataInputStream2.readInt() & 1) != 0) {
                            if (this.f11972b == null) {
                                t0.m(dataInputStream2);
                                return false;
                            }
                            byte[] bArr = new byte[16];
                            dataInputStream2.readFully(bArr);
                            try {
                                this.f11972b.init(2, (Key) t0.i(this.f11973c), new IvParameterSpec(bArr));
                                dataInputStream2 = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f11972b));
                            } catch (InvalidAlgorithmParameterException | InvalidKeyException e7) {
                                throw new IllegalStateException(e7);
                            }
                        } else if (this.f11971a) {
                            this.f11976f = true;
                        }
                        int i7 = dataInputStream2.readInt();
                        int i8 = 0;
                        for (int i9 = 0; i9 < i7; i9++) {
                            k kVarJ = j(i6, dataInputStream2);
                            map.put(kVarJ.f11954b, kVarJ);
                            sparseArray.put(kVarJ.f11953a, kVarJ.f11954b);
                            i8 += i(kVarJ, i6);
                        }
                        int i10 = dataInputStream2.readInt();
                        boolean z6 = dataInputStream2.read() == -1;
                        if (i10 == i8 && z6) {
                            t0.m(dataInputStream2);
                            return true;
                        }
                        t0.m(dataInputStream2);
                        return false;
                    }
                    t0.m(dataInputStream2);
                    return false;
                } catch (IOException unused) {
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        t0.m(dataInputStream);
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        t0.m(dataInputStream);
                    }
                    throw th;
                }
            } catch (IOException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        }

        private void l(k kVar, DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeInt(kVar.f11953a);
            dataOutputStream.writeUTF(kVar.f11954b);
            l.r(kVar.d(), dataOutputStream);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        private void m(HashMap<String, k> map) throws Throwable {
            DataOutputStream dataOutputStream = null;
            try {
                OutputStream outputStreamF = this.f11975e.f();
                q qVar = this.f11977g;
                if (qVar == null) {
                    this.f11977g = new q(outputStreamF);
                } else {
                    qVar.a(outputStreamF);
                }
                q qVar2 = this.f11977g;
                DataOutputStream dataOutputStream2 = new DataOutputStream(qVar2);
                try {
                    dataOutputStream2.writeInt(2);
                    dataOutputStream2.writeInt(this.f11971a ? 1 : 0);
                    if (this.f11971a) {
                        byte[] bArr = new byte[16];
                        ((SecureRandom) t0.i(this.f11974d)).nextBytes(bArr);
                        dataOutputStream2.write(bArr);
                        try {
                            ((Cipher) t0.i(this.f11972b)).init(1, (Key) t0.i(this.f11973c), new IvParameterSpec(bArr));
                            dataOutputStream2.flush();
                            dataOutputStream2 = new DataOutputStream(new CipherOutputStream(qVar2, this.f11972b));
                        } catch (InvalidAlgorithmParameterException | InvalidKeyException e7) {
                            throw new IllegalStateException(e7);
                        }
                    }
                    dataOutputStream2.writeInt(map.size());
                    int i6 = 0;
                    for (k kVar : map.values()) {
                        l(kVar, dataOutputStream2);
                        i6 += i(kVar, 2);
                    }
                    dataOutputStream2.writeInt(i6);
                    this.f11975e.b(dataOutputStream2);
                    t0.m(null);
                } catch (Throwable th) {
                    th = th;
                    dataOutputStream = dataOutputStream2;
                    t0.m(dataOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @Override // d6.l.c
        public void a(long j6) {
        }

        @Override // d6.l.c
        public void b(HashMap<String, k> map) throws Throwable {
            m(map);
            this.f11976f = false;
        }

        @Override // d6.l.c
        public void c(k kVar) {
            this.f11976f = true;
        }

        @Override // d6.l.c
        public void d(k kVar, boolean z6) {
            this.f11976f = true;
        }

        @Override // d6.l.c
        public boolean e() {
            return this.f11975e.c();
        }

        @Override // d6.l.c
        public void f(HashMap<String, k> map) throws Throwable {
            if (this.f11976f) {
                b(map);
            }
        }

        @Override // d6.l.c
        public void g(HashMap<String, k> map, SparseArray<String> sparseArray) {
            com.google.common.base.p.y(!this.f11976f);
            if (k(map, sparseArray)) {
                return;
            }
            map.clear();
            sparseArray.clear();
            this.f11975e.a();
        }

        @Override // d6.l.c
        public void h() {
            this.f11975e.a();
        }
    }

    private interface c {
        void a(long j6);

        void b(HashMap<String, k> map) throws IOException;

        void c(k kVar);

        void d(k kVar, boolean z6);

        boolean e() throws IOException;

        void f(HashMap<String, k> map) throws IOException;

        void g(HashMap<String, k> map, SparseArray<String> sparseArray) throws IOException;

        void h() throws IOException;
    }

    public l(b6.b bVar, File file, byte[] bArr, boolean z6, boolean z7) {
        com.google.common.base.p.y((bVar == null && file == null) ? false : true);
        this.f11960a = new HashMap<>();
        this.f11961b = new SparseArray<>();
        this.f11962c = new SparseBooleanArray();
        this.f11963d = new SparseBooleanArray();
        a aVar = bVar != null ? new a(bVar) : null;
        b bVar2 = file != null ? new b(new File(file, "cached_content_index.exi"), bArr, z6) : null;
        if (aVar == null || (bVar2 != null && z7)) {
            this.f11964e = (c) t0.i(bVar2);
            this.f11965f = aVar;
        } else {
            this.f11964e = aVar;
            this.f11965f = bVar2;
        }
    }

    private k c(String str) {
        int iJ = j(this.f11961b);
        k kVar = new k(iJ, str);
        this.f11960a.put(str, kVar);
        this.f11961b.put(iJ, str);
        this.f11963d.put(iJ, true);
        this.f11964e.c(kVar);
        return kVar;
    }

    static int j(SparseArray<String> sparseArray) {
        int size = sparseArray.size();
        int i6 = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt >= 0) {
            return iKeyAt;
        }
        while (i6 < size && i6 == sparseArray.keyAt(i6)) {
            i6++;
        }
        return i6;
    }

    public static boolean m(String str) {
        return str.startsWith("cached_content_index.exi");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static o o(DataInputStream dataInputStream) throws IOException {
        int i6 = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i7 = 0; i7 < i6; i7++) {
            String utf = dataInputStream.readUTF();
            int i8 = dataInputStream.readInt();
            if (i8 < 0) {
                throw new IOException("Invalid value size: " + i8);
            }
            int iMin = Math.min(i8, 10485760);
            byte[] bArrCopyOf = t0.f24896f;
            int i9 = 0;
            while (i9 != i8) {
                int i10 = i9 + iMin;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i10);
                dataInputStream.readFully(bArrCopyOf, i9, iMin);
                iMin = Math.min(i8 - i10, 10485760);
                i9 = i10;
            }
            map.put(utf, bArrCopyOf);
        }
        return new o(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(o oVar, DataOutputStream dataOutputStream) throws IOException {
        Set<Map.Entry<String, byte[]>> setG = oVar.g();
        dataOutputStream.writeInt(setG.size());
        for (Map.Entry<String, byte[]> entry : setG) {
            dataOutputStream.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            dataOutputStream.writeInt(value.length);
            dataOutputStream.write(value);
        }
    }

    public void d(String str, n nVar) {
        k kVarK = k(str);
        if (kVarK.b(nVar)) {
            this.f11964e.c(kVarK);
        }
    }

    public int e(String str) {
        return k(str).f11953a;
    }

    public k f(String str) {
        return this.f11960a.get(str);
    }

    public Collection<k> g() {
        return Collections.unmodifiableCollection(this.f11960a.values());
    }

    public m h(String str) {
        k kVarF = f(str);
        return kVarF != null ? kVarF.d() : o.f11980c;
    }

    public String i(int i6) {
        return this.f11961b.get(i6);
    }

    public k k(String str) {
        k kVar = this.f11960a.get(str);
        return kVar == null ? c(str) : kVar;
    }

    public void l(long j6) throws IOException {
        c cVar;
        this.f11964e.a(j6);
        c cVar2 = this.f11965f;
        if (cVar2 != null) {
            cVar2.a(j6);
        }
        if (this.f11964e.e() || (cVar = this.f11965f) == null || !cVar.e()) {
            this.f11964e.g(this.f11960a, this.f11961b);
        } else {
            this.f11965f.g(this.f11960a, this.f11961b);
            this.f11964e.b(this.f11960a);
        }
        c cVar3 = this.f11965f;
        if (cVar3 != null) {
            cVar3.h();
            this.f11965f = null;
        }
    }

    public void n(String str) {
        k kVar = this.f11960a.get(str);
        if (kVar != null && kVar.g() && kVar.i()) {
            this.f11960a.remove(str);
            int i6 = kVar.f11953a;
            boolean z6 = this.f11963d.get(i6);
            this.f11964e.d(kVar, z6);
            if (z6) {
                this.f11961b.remove(i6);
                this.f11963d.delete(i6);
            } else {
                this.f11961b.put(i6, null);
                this.f11962c.put(i6, true);
            }
        }
    }

    public void p() {
        b2 b2VarH = p0.q(this.f11960a.keySet()).h();
        while (b2VarH.hasNext()) {
            n((String) b2VarH.next());
        }
    }

    public void q() throws IOException {
        this.f11964e.f(this.f11960a);
        int size = this.f11962c.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f11961b.remove(this.f11962c.keyAt(i6));
        }
        this.f11962c.clear();
        this.f11963d.clear();
    }
}
