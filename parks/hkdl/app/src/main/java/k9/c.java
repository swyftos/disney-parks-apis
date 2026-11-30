package k9;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.os.CancellationSignal;
import android.util.Pair;
import java.io.Closeable;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0015\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\r\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\tJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0015H&¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b\"\u0010#JE\u0010(\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010\u00022\u0012\u0010'\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010&\u0018\u00010%H&¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b*\u0010+J)\u0010-\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010,\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010&0%H&¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u000eH&¢\u0006\u0004\b/\u0010\u0010J\u000f\u00100\u001a\u00020\u0007H&¢\u0006\u0004\b0\u0010\tR\u001c\u00105\u001a\u00020\u001d8&@&X¦\u000e¢\u0006\f\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0014\u00106\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\u0010R\u0016\u00109\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010;\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u0010R(\u0010@\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020=\u0018\u00010<8&X¦\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006AÀ\u0006\u0001"}, d2 = {"Lk9/c;", "Ljava/io/Closeable;", "", "sql", "Lk9/g;", "G1", "(Ljava/lang/String;)Lk9/g;", "", "beginTransaction", "()V", "w", "Q", "c1", "X0", "", "h", "()Z", "query", "Landroid/database/Cursor;", "T1", "(Ljava/lang/String;)Landroid/database/Cursor;", "Lk9/f;", "l1", "(Lk9/f;)Landroid/database/Cursor;", "Landroid/os/CancellationSignal;", "cancellationSignal", "P", "(Lk9/f;Landroid/os/CancellationSignal;)Landroid/database/Cursor;", "table", "", "conflictAlgorithm", "Landroid/content/ContentValues;", "values", "", "c0", "(Ljava/lang/String;ILandroid/content/ContentValues;)J", "whereClause", "", "", "whereArgs", "P1", "(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I", "G0", "(Ljava/lang/String;)V", "bindArgs", "Z0", "(Ljava/lang/String;[Ljava/lang/Object;)V", "W0", "o", "getVersion", "()I", "A1", "(I)V", "version", "isOpen", "getPath", "()Ljava/lang/String;", "path", "e2", "isWriteAheadLoggingEnabled", "", "Landroid/util/Pair;", "m", "()Ljava/util/List;", "attachedDbs", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface c extends Closeable {
    void A1(int i);

    void G0(String sql) throws SQLException;

    g G1(String sql);

    Cursor P(f query, CancellationSignal cancellationSignal);

    int P1(String table, int conflictAlgorithm, ContentValues values, String whereClause, Object[] whereArgs);

    default void Q() {
        beginTransaction();
    }

    Cursor T1(String query);

    boolean W0();

    void X0();

    void Z0(String sql, Object[] bindArgs) throws SQLException;

    void beginTransaction();

    long c0(String table, int conflictAlgorithm, ContentValues values) throws SQLException;

    void c1();

    boolean e2();

    String getPath();

    int getVersion();

    boolean h();

    boolean isOpen();

    Cursor l1(f query);

    List<Pair<String, String>> m();

    void o();

    void w();
}
