package r9;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.os.CancellationSignal;
import android.util.Pair;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.Closeable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0015\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\r\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\tJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0015H&¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b\"\u0010#JE\u0010(\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010\u00022\u0012\u0010'\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010&\u0018\u00010%H&¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b*\u0010+J)\u0010-\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010,\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010&0%H&¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u000eH&¢\u0006\u0004\b/\u0010\u0010J\u000f\u00100\u001a\u00020\u0007H&¢\u0006\u0004\b0\u0010\tR\u001c\u00105\u001a\u00020\u001d8&@&X¦\u000e¢\u0006\f\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0014\u00106\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\u0010R\u0016\u00109\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010;\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u0010R(\u0010@\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020=\u0018\u00010<8&X¦\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006AÀ\u0006\u0001"}, d2 = {"Lr9/c;", "Ljava/io/Closeable;", ResidentOffersDataFactory.EMPTY_STRING, "sql", "Lr9/g;", "w1", "(Ljava/lang/String;)Lr9/g;", ResidentOffersDataFactory.EMPTY_STRING, "beginTransaction", "()V", "z", "T", "b1", "V0", ResidentOffersDataFactory.EMPTY_STRING, "p", "()Z", "query", "Landroid/database/Cursor;", "I1", "(Ljava/lang/String;)Landroid/database/Cursor;", "Lr9/f;", "E1", "(Lr9/f;)Landroid/database/Cursor;", "Landroid/os/CancellationSignal;", "cancellationSignal", "C1", "(Lr9/f;Landroid/os/CancellationSignal;)Landroid/database/Cursor;", "table", ResidentOffersDataFactory.EMPTY_STRING, "conflictAlgorithm", "Landroid/content/ContentValues;", "values", ResidentOffersDataFactory.EMPTY_STRING, "f0", "(Ljava/lang/String;ILandroid/content/ContentValues;)J", "whereClause", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "whereArgs", "F1", "(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I", "F0", "(Ljava/lang/String;)V", "bindArgs", "X0", "(Ljava/lang/String;[Ljava/lang/Object;)V", "U0", "u", "getVersion", "()I", "t1", "(I)V", "version", "isOpen", "getPath", "()Ljava/lang/String;", "path", "V1", "isWriteAheadLoggingEnabled", ResidentOffersDataFactory.EMPTY_STRING, "Landroid/util/Pair;", "t", "()Ljava/util/List;", "attachedDbs", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface c extends Closeable {
    @NotNull
    Cursor C1(@NotNull f query, @Nullable CancellationSignal cancellationSignal);

    @NotNull
    Cursor E1(@NotNull f query);

    void F0(@NotNull String sql) throws SQLException;

    int F1(@NotNull String table, int conflictAlgorithm, @NotNull ContentValues values, @Nullable String whereClause, @Nullable Object[] whereArgs);

    @NotNull
    Cursor I1(@NotNull String query);

    default void T() {
        beginTransaction();
    }

    boolean U0();

    void V0();

    boolean V1();

    void X0(@NotNull String sql, @NotNull Object[] bindArgs) throws SQLException;

    void b1();

    void beginTransaction();

    long f0(@NotNull String table, int conflictAlgorithm, @NotNull ContentValues values) throws SQLException;

    @Nullable
    String getPath();

    int getVersion();

    boolean isOpen();

    boolean p();

    @Nullable
    List<Pair<String, String>> t();

    void t1(int i);

    void u();

    @NotNull
    g w1(@NotNull String sql);

    void z();
}
