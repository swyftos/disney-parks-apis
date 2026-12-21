package S1;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: SupportSQLiteOpenHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface c extends Closeable {

    /* JADX INFO: compiled from: SupportSQLiteOpenHelper.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f11044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f11045b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f11046c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f11047d;

        /* JADX INFO: compiled from: SupportSQLiteOpenHelper.java */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Context f11048a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            String f11049b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            a f11050c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            boolean f11051d;

            a(Context context) {
                this.f11048a = context;
            }

            public b a() {
                if (this.f11050c == null) {
                    throw new IllegalArgumentException("Must set a callback to create the configuration.");
                }
                if (this.f11048a == null) {
                    throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
                }
                if (this.f11051d && TextUtils.isEmpty(this.f11049b)) {
                    throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
                }
                return new b(this.f11048a, this.f11049b, this.f11050c, this.f11051d);
            }

            public a b(a aVar) {
                this.f11050c = aVar;
                return this;
            }

            public a c(String str) {
                this.f11049b = str;
                return this;
            }

            public a d(boolean z10) {
                this.f11051d = z10;
                return this;
            }
        }

        b(Context context, String str, a aVar, boolean z10) {
            this.f11044a = context;
            this.f11045b = str;
            this.f11046c = aVar;
            this.f11047d = z10;
        }

        public static a a(Context context) {
            return new a(context);
        }
    }

    /* JADX INFO: renamed from: S1.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SupportSQLiteOpenHelper.java */
    public interface InterfaceC0117c {
        c a(b bVar);
    }

    S1.b B0();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    String getDatabaseName();

    void setWriteAheadLoggingEnabled(boolean z10);

    /* JADX INFO: compiled from: SupportSQLiteOpenHelper.java */
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11043a;

        public a(int i10) {
            this.f11043a = i10;
        }

        private void a(String str) {
            if (str.equalsIgnoreCase(":memory:") || str.trim().length() == 0) {
                return;
            }
            Log.w("SupportSQLite", "deleting the database file: " + str);
            try {
                SQLiteDatabase.deleteDatabase(new File(str));
            } catch (Exception e10) {
                Log.w("SupportSQLite", "delete failed: ", e10);
            }
        }

        public void c(S1.b bVar) {
            Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + bVar.getPath());
            if (!bVar.isOpen()) {
                a(bVar.getPath());
                return;
            }
            List<Pair<String, String>> listP = null;
            try {
                try {
                    listP = bVar.p();
                } catch (SQLiteException unused) {
                }
                try {
                    bVar.close();
                } catch (IOException unused2) {
                }
            } finally {
                if (listP != null) {
                    Iterator<Pair<String, String>> it = listP.iterator();
                    while (it.hasNext()) {
                        a((String) it.next().second);
                    }
                } else {
                    a(bVar.getPath());
                }
            }
        }

        public abstract void d(S1.b bVar);

        public abstract void e(S1.b bVar, int i10, int i11);

        public abstract void g(S1.b bVar, int i10, int i11);

        public void b(S1.b bVar) {
        }

        public void f(S1.b bVar) {
        }
    }
}
