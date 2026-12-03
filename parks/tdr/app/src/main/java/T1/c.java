package T1;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface c extends Closeable {

    /* JADX INFO: compiled from: SupportSQLiteOpenHelper.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f4289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f4290b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f4291c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f4292d;

        /* JADX INFO: compiled from: SupportSQLiteOpenHelper.java */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Context f4293a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            String f4294b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            a f4295c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            boolean f4296d;

            a(Context context) {
                this.f4293a = context;
            }

            public b a() {
                if (this.f4295c == null) {
                    throw new IllegalArgumentException("Must set a callback to create the configuration.");
                }
                if (this.f4293a == null) {
                    throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
                }
                if (this.f4296d && TextUtils.isEmpty(this.f4294b)) {
                    throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
                }
                return new b(this.f4293a, this.f4294b, this.f4295c, this.f4296d);
            }

            public a b(a aVar) {
                this.f4295c = aVar;
                return this;
            }

            public a c(String str) {
                this.f4294b = str;
                return this;
            }

            public a d(boolean z4) {
                this.f4296d = z4;
                return this;
            }
        }

        b(Context context, String str, a aVar, boolean z4) {
            this.f4289a = context;
            this.f4290b = str;
            this.f4291c = aVar;
            this.f4292d = z4;
        }

        public static a a(Context context) {
            return new a(context);
        }
    }

    /* JADX INFO: renamed from: T1.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SupportSQLiteOpenHelper.java */
    public interface InterfaceC0047c {
        c a(b bVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    String getDatabaseName();

    void setWriteAheadLoggingEnabled(boolean z4);

    T1.b x0();

    /* JADX INFO: compiled from: SupportSQLiteOpenHelper.java */
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4288a;

        public a(int i5) {
            this.f4288a = i5;
        }

        private void a(String str) {
            if (str.equalsIgnoreCase(":memory:") || str.trim().length() == 0) {
                return;
            }
            Log.w("SupportSQLite", "deleting the database file: " + str);
            try {
                SQLiteDatabase.deleteDatabase(new File(str));
            } catch (Exception e5) {
                Log.w("SupportSQLite", "delete failed: ", e5);
            }
        }

        public void c(T1.b bVar) {
            Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + bVar.getPath());
            if (!bVar.isOpen()) {
                a(bVar.getPath());
                return;
            }
            List<Pair<String, String>> listO = null;
            try {
                try {
                    listO = bVar.o();
                } catch (SQLiteException unused) {
                }
                try {
                    bVar.close();
                } catch (IOException unused2) {
                }
            } finally {
                if (listO != null) {
                    Iterator<Pair<String, String>> it = listO.iterator();
                    while (it.hasNext()) {
                        a((String) it.next().second);
                    }
                } else {
                    a(bVar.getPath());
                }
            }
        }

        public abstract void d(T1.b bVar);

        public abstract void e(T1.b bVar, int i5, int i6);

        public abstract void g(T1.b bVar, int i5, int i6);

        public void b(T1.b bVar) {
        }

        public void f(T1.b bVar) {
        }
    }
}
