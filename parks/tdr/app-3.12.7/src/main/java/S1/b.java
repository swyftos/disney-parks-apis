package S1;

import android.database.Cursor;
import android.database.SQLException;
import android.os.CancellationSignal;
import android.util.Pair;
import java.io.Closeable;
import java.util.List;

/* JADX INFO: compiled from: SupportSQLiteDatabase.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface b extends Closeable {
    Cursor D0(String str);

    void G();

    void J(String str, Object[] objArr) throws SQLException;

    void N();

    boolean P0();

    Cursor S0(e eVar);

    void beginTransaction();

    String getPath();

    boolean isOpen();

    List<Pair<String, String>> p();

    f q0(String str);

    void r(String str) throws SQLException;

    Cursor s0(e eVar, CancellationSignal cancellationSignal);
}
