package androidx.media3.exoplayer.offline;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.StreamKey;
import com.google.common.base.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import s6.r;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a implements r {
    private static final String f = p(3, 4);
    private static final String[] g = {"id", "mime_type", "uri", "stream_keys", "custom_cache_key", "data", "state", "start_time_ms", "update_time_ms", "content_length", "stop_reason", "failure_reason", "percent_downloaded", "bytes_downloaded", "key_set_id"};
    private final String a;
    private final String b;
    private final b6.b c;
    private final Object d;
    private boolean e;

    private static final class b implements s6.a {
        private final Cursor a;

        @Override // s6.a
        public c C() {
            return a.n(this.a);
        }

        @Override // s6.a, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.a.close();
        }

        @Override // s6.a
        public int getPosition() {
            return this.a.getPosition();
        }

        @Override // s6.a
        public boolean moveToPosition(int i) {
            return this.a.moveToPosition(i);
        }

        private b(Cursor cursor) {
            this.a = cursor;
        }
    }

    public a(b6.b bVar) {
        this(bVar, "");
    }

    private static List<StreamKey> j(String str) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : t0.v1(str, ",")) {
                String[] strArrV1 = t0.v1(str2, "\\.");
                p.y(strArrV1.length == 3);
                arrayList.add(new StreamKey(Integer.parseInt(strArrV1[0]), Integer.parseInt(strArrV1[1]), Integer.parseInt(strArrV1[2])));
            }
        }
        return arrayList;
    }

    static String k(List<StreamKey> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            StreamKey streamKey = list.get(i);
            sb.append(streamKey.a);
            sb.append('.');
            sb.append(streamKey.b);
            sb.append('.');
            sb.append(streamKey.c);
            sb.append(',');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    private void l() throws b6.a {
        synchronized (this.d) {
            if (this.e) {
                return;
            }
            try {
                int iB = b6.d.b(this.c.getReadableDatabase(), 0, this.a);
                if (iB != 3) {
                    SQLiteDatabase writableDatabase = this.c.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        b6.d.d(writableDatabase, 0, this.a, 3);
                        List<c> listR = iB == 2 ? r(writableDatabase) : new ArrayList<>();
                        writableDatabase.execSQL("DROP TABLE IF EXISTS " + this.b);
                        writableDatabase.execSQL("CREATE TABLE " + this.b + " (id TEXT PRIMARY KEY NOT NULL,mime_type TEXT,uri TEXT NOT NULL,stream_keys TEXT NOT NULL,custom_cache_key TEXT,data BLOB NOT NULL,state INTEGER NOT NULL,start_time_ms INTEGER NOT NULL,update_time_ms INTEGER NOT NULL,content_length INTEGER NOT NULL,stop_reason INTEGER NOT NULL,failure_reason INTEGER NOT NULL,percent_downloaded REAL NOT NULL,bytes_downloaded INTEGER NOT NULL,key_set_id BLOB NOT NULL)");
                        Iterator<c> it = listR.iterator();
                        while (it.hasNext()) {
                            s(it.next(), writableDatabase);
                        }
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th2) {
                        writableDatabase.endTransaction();
                        throw th2;
                    }
                }
                this.e = true;
            } catch (SQLException e) {
                throw new b6.a(e);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: b6.a */
    private Cursor m(String str, String[] strArr) throws b6.a {
        try {
            return this.c.getReadableDatabase().query(this.b, g, str, strArr, null, null, "start_time_ms ASC");
        } catch (SQLiteException e) {
            throw new b6.a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static c n(Cursor cursor) {
        byte[] blob = cursor.getBlob(14);
        DownloadRequest.b bVarF = new DownloadRequest.b((String) p.s(cursor.getString(0)), Uri.parse((String) p.s(cursor.getString(2)))).e(cursor.getString(1)).f(j(cursor.getString(3)));
        if (blob.length <= 0) {
            blob = null;
        }
        DownloadRequest downloadRequestA = bVarF.d(blob).b(cursor.getString(4)).c(cursor.getBlob(5)).a();
        s6.k kVar = new s6.k();
        kVar.a = cursor.getLong(13);
        kVar.b = cursor.getFloat(12);
        int i = cursor.getInt(6);
        return new c(downloadRequestA, i, cursor.getLong(7), cursor.getLong(8), cursor.getLong(9), cursor.getInt(10), i == 4 ? cursor.getInt(11) : 0, kVar);
    }

    private static c o(Cursor cursor) {
        DownloadRequest downloadRequestA = new DownloadRequest.b((String) p.s(cursor.getString(0)), Uri.parse((String) p.s(cursor.getString(2)))).e(q(cursor.getString(1))).f(j(cursor.getString(3))).b(cursor.getString(4)).c(cursor.getBlob(5)).a();
        s6.k kVar = new s6.k();
        kVar.a = cursor.getLong(13);
        kVar.b = cursor.getFloat(12);
        int i = cursor.getInt(6);
        return new c(downloadRequestA, i, cursor.getLong(7), cursor.getLong(8), cursor.getLong(9), cursor.getInt(10), i == 4 ? cursor.getInt(11) : 0, kVar);
    }

    private static String p(int... iArr) {
        if (iArr.length == 0) {
            return "1";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("state");
        sb.append(" IN (");
        for (int i = 0; i < iArr.length; i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(iArr[i]);
        }
        sb.append(')');
        return sb.toString();
    }

    private static String q(String str) {
        if ("dash".equals(str)) {
            return "application/dash+xml";
        }
        if ("hls".equals(str)) {
            return "application/x-mpegURL";
        }
        return "ss".equals(str) ? "application/vnd.ms-sstr+xml" : "video/x-unknown";
    }

    private List<c> r(SQLiteDatabase sQLiteDatabase) {
        ArrayList arrayList = new ArrayList();
        if (!t0.z1(sQLiteDatabase, this.b)) {
            return arrayList;
        }
        Cursor cursorQuery = sQLiteDatabase.query(this.b, new String[]{"id", "title", "uri", "stream_keys", "custom_cache_key", "data", "state", "start_time_ms", "update_time_ms", "content_length", "stop_reason", "failure_reason", "percent_downloaded", "bytes_downloaded"}, null, null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                arrayList.add(o(cursorQuery));
            } catch (Throwable th2) {
                if (cursorQuery == null) {
                    throw th2;
                }
                try {
                    cursorQuery.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        }
        cursorQuery.close();
        return arrayList;
    }

    private void s(c cVar, SQLiteDatabase sQLiteDatabase) {
        byte[] bArr = cVar.a.e;
        if (bArr == null) {
            bArr = t0.f;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", cVar.a.a);
        contentValues.put("mime_type", cVar.a.c);
        contentValues.put("uri", cVar.a.b.toString());
        contentValues.put("stream_keys", k(cVar.a.d));
        contentValues.put("custom_cache_key", cVar.a.f);
        contentValues.put("data", cVar.a.g);
        contentValues.put("state", Integer.valueOf(cVar.b));
        contentValues.put("start_time_ms", Long.valueOf(cVar.c));
        contentValues.put("update_time_ms", Long.valueOf(cVar.d));
        contentValues.put("content_length", Long.valueOf(cVar.e));
        contentValues.put("stop_reason", Integer.valueOf(cVar.f));
        contentValues.put("failure_reason", Integer.valueOf(cVar.g));
        contentValues.put("percent_downloaded", Float.valueOf(cVar.b()));
        contentValues.put("bytes_downloaded", Long.valueOf(cVar.a()));
        contentValues.put("key_set_id", bArr);
        sQLiteDatabase.replaceOrThrow(this.b, null, contentValues);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: b6.a */
    @Override // s6.r
    public void a(String str, int i) throws b6.a {
        l();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("stop_reason", Integer.valueOf(i));
            this.c.getWritableDatabase().update(this.b, contentValues, f + " AND id = ?", new String[]{str});
        } catch (SQLException e) {
            throw new b6.a(e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: b6.a */
    @Override // s6.r
    public void b(c cVar) throws b6.a {
        l();
        try {
            s(cVar, this.c.getWritableDatabase());
        } catch (SQLiteException e) {
            throw new b6.a(e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: b6.a */
    @Override // s6.r
    public void c(String str) throws b6.a {
        l();
        try {
            this.c.getWritableDatabase().delete(this.b, "id = ?", new String[]{str});
        } catch (SQLiteException e) {
            throw new b6.a(e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: b6.a */
    @Override // s6.h
    public s6.a d(int... iArr) throws b6.a {
        l();
        return new b(m(p(iArr), null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: b6.a */
    @Override // s6.h
    public c e(String str) throws b6.a {
        l();
        try {
            Cursor cursorM = m("id = ?", new String[]{str});
            try {
                if (cursorM.getCount() == 0) {
                    cursorM.close();
                    return null;
                }
                cursorM.moveToNext();
                c cVarN = n(cursorM);
                cursorM.close();
                return cVarN;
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
        } catch (SQLiteException e) {
            throw new b6.a(e);
        }
        throw new b6.a(e);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: b6.a */
    @Override // s6.r
    public void f(int i) throws b6.a {
        l();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("stop_reason", Integer.valueOf(i));
            this.c.getWritableDatabase().update(this.b, contentValues, f, null);
        } catch (SQLException e) {
            throw new b6.a(e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: b6.a */
    @Override // s6.r
    public void g() throws b6.a {
        l();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("state", (Integer) 5);
            contentValues.put("failure_reason", (Integer) 0);
            this.c.getWritableDatabase().update(this.b, contentValues, null, null);
        } catch (SQLException e) {
            throw new b6.a(e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: b6.a */
    @Override // s6.r
    public void h() throws b6.a {
        l();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("state", (Integer) 0);
            this.c.getWritableDatabase().update(this.b, contentValues, "state = 2", null);
        } catch (SQLException e) {
            throw new b6.a(e);
        }
    }

    public a(b6.b bVar, String str) {
        this.a = str;
        this.c = bVar;
        this.b = "ExoPlayerDownloads" + str;
        this.d = new Object();
    }
}
