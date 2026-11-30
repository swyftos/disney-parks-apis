package u90;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Instrumented
final class t0 extends SQLiteOpenHelper {
    private static final String c = "INSERT INTO global_log_event_state VALUES (" + System.currentTimeMillis() + ")";
    static int d = 5;
    private static final a e;
    private static final a f;
    private static final a g;
    private static final a h;
    private static final a i;
    private static final List<a> j;
    private final int a;
    private boolean b;

    public interface a {
        void a(SQLiteDatabase sQLiteDatabase);
    }

    static {
        a aVar = new a() { // from class: u90.o0
            @Override // u90.t0.a
            public final void a(SQLiteDatabase sQLiteDatabase) {
                t0.a(sQLiteDatabase);
            }
        };
        e = aVar;
        a aVar2 = new a() { // from class: u90.p0
            @Override // u90.t0.a
            public final void a(SQLiteDatabase sQLiteDatabase) {
                t0.i(sQLiteDatabase);
            }
        };
        f = aVar2;
        a aVar3 = new a() { // from class: u90.q0
            @Override // u90.t0.a
            public final void a(SQLiteDatabase sQLiteDatabase) {
                t0.b(sQLiteDatabase);
            }
        };
        g = aVar3;
        a aVar4 = new a() { // from class: u90.r0
            @Override // u90.t0.a
            public final void a(SQLiteDatabase sQLiteDatabase) {
                t0.k(sQLiteDatabase);
            }
        };
        h = aVar4;
        a aVar5 = new a() { // from class: u90.s0
            @Override // u90.t0.a
            public final void a(SQLiteDatabase sQLiteDatabase) {
                t0.f(sQLiteDatabase);
            }
        };
        i = aVar5;
        j = Arrays.asList(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    @Inject
    t0(Context context, @Named("SQLITE_DB_NAME") String str, @Named("SCHEMA_VERSION") int i2) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i2);
        this.b = false;
        this.a = i2;
    }

    public static /* synthetic */ void a(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)");
        }
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)");
        }
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)");
        }
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE INDEX events_backend_id on events(context_id)");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE INDEX events_backend_id on events(context_id)");
        }
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)");
        }
    }

    public static /* synthetic */ void b(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN payload_encoding TEXT");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "ALTER TABLE events ADD COLUMN payload_encoding TEXT");
        }
    }

    public static /* synthetic */ void f(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS log_event_dropped");
        }
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS global_log_event_state");
        }
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE log_event_dropped (log_source VARCHAR(45) NOT NULL,reason INTEGER NOT NULL,events_dropped_count BIGINT NOT NULL,PRIMARY KEY(log_source, reason))");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE log_event_dropped (log_source VARCHAR(45) NOT NULL,reason INTEGER NOT NULL,events_dropped_count BIGINT NOT NULL,PRIMARY KEY(log_source, reason))");
        }
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)");
        }
        String str = c;
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL(str);
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, str);
        }
    }

    public static /* synthetic */ void i(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
        }
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
        }
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("DROP INDEX contexts_backend_priority");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP INDEX contexts_backend_priority");
        }
    }

    public static /* synthetic */ void k(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1");
        }
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS event_payloads");
        }
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))");
        }
    }

    private void l(SQLiteDatabase sQLiteDatabase) {
        if (this.b) {
            return;
        }
        onConfigure(sQLiteDatabase);
    }

    private void q(SQLiteDatabase sQLiteDatabase, int i2) {
        l(sQLiteDatabase);
        s(sQLiteDatabase, 0, i2);
    }

    private void s(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        List<a> list = j;
        if (i3 <= list.size()) {
            while (i2 < i3) {
                j.get(i2).a(sQLiteDatabase);
                i2++;
            }
            return;
        }
        throw new IllegalArgumentException("Migration from " + i2 + " to " + i3 + " was requested, but cannot be performed. Only " + list.size() + " migrations are provided");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.b = true;
        String[] strArr = new String[0];
        (sQLiteDatabase == null ? sQLiteDatabase.rawQuery("PRAGMA busy_timeout=0;", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabase, "PRAGMA busy_timeout=0;", strArr)).close();
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        q(sQLiteDatabase, this.a);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("DROP TABLE events");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE events");
        }
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("DROP TABLE event_metadata");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE event_metadata");
        }
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("DROP TABLE transport_contexts");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE transport_contexts");
        }
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS event_payloads");
        }
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS log_event_dropped");
        }
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS global_log_event_state");
        }
        q(sQLiteDatabase, i3);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        l(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        l(sQLiteDatabase);
        s(sQLiteDatabase, i2, i3);
    }
}
