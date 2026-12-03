package T1;

import android.database.Cursor;
import android.database.SQLException;
import android.os.CancellationSignal;
import android.util.Pair;
import java.io.Closeable;
import java.util.List;

/* JADX INFO: compiled from: SupportSQLiteDatabase.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface b extends Closeable {
    void C();

    Cursor D(e eVar, CancellationSignal cancellationSignal);

    void F(String str, Object[] objArr) throws SQLException;

    void K();

    boolean P0();

    Cursor a0(e eVar);

    void beginTransaction();

    String getPath();

    boolean isOpen();

    f n0(String str);

    List<Pair<String, String>> o();

    void q(String str) throws SQLException;

    Cursor z0(String str);
}
