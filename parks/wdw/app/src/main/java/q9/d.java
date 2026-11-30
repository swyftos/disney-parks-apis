package q9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\b\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J!\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000b\u001a\u00020\u00072\b\b\u0001\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\u00072\b\b\u0001\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00072\b\b\u0001\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u00072\b\b\u0001\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\n2\b\b\u0001\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u00192\b\b\u0001\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\r2\b\b\u0001\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020 2\b\b\u0001\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u00020\u00102\b\b\u0001\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u00020 2\b\b\u0001\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b%\u0010\"J\u000f\u0010&\u001a\u00020\u0003H&¢\u0006\u0004\b&\u0010'J\u0019\u0010(\u001a\u00020\u00102\b\b\u0001\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b(\u0010$J\u0015\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020 H&¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0007H&¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0007H&¢\u0006\u0004\b0\u0010/ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00061À\u0006\u0001"}, d2 = {"Lq9/d;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", ResidentOffersDataFactory.EMPTY_STRING, "index", ResidentOffersDataFactory.EMPTY_STRING, "value", ResidentOffersDataFactory.EMPTY_STRING, "g", "(I[B)V", ResidentOffersDataFactory.EMPTY_STRING, "i", "(ID)V", ResidentOffersDataFactory.EMPTY_STRING, "f", "(IJ)V", ResidentOffersDataFactory.EMPTY_STRING, "R0", "(ILjava/lang/String;)V", "h", "(I)V", "getBlob", "(I)[B", "getDouble", "(I)D", ResidentOffersDataFactory.EMPTY_STRING, "getFloat", "(I)F", "getLong", "(I)J", "getInt", "(I)I", ResidentOffersDataFactory.EMPTY_STRING, "getBoolean", "(I)Z", "L1", "(I)Ljava/lang/String;", "isNull", "getColumnCount", "()I", "getColumnName", ResidentOffersDataFactory.EMPTY_STRING, "getColumnNames", "()Ljava/util/List;", "A0", "()Z", "reset", "()V", "close", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSQLiteStatement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SQLiteStatement.kt\nandroidx/sqlite/SQLiteStatement\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,233:1\n1#2:234\n*E\n"})
public interface d extends AutoCloseable {
    boolean A0();

    @NotNull
    String L1(int index);

    void R0(int index, @NotNull String value);

    @Override // java.lang.AutoCloseable
    void close();

    void f(int index, long value);

    void g(int index, @NotNull byte[] value);

    @NotNull
    byte[] getBlob(int index);

    default boolean getBoolean(int index) {
        return getLong(index) != 0;
    }

    int getColumnCount();

    @NotNull
    String getColumnName(int index);

    @NotNull
    default List<String> getColumnNames() {
        int columnCount = getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i = 0; i < columnCount; i++) {
            arrayList.add(getColumnName(i));
        }
        return arrayList;
    }

    double getDouble(int index);

    default float getFloat(int index) {
        return (float) getDouble(index);
    }

    default int getInt(int index) {
        return (int) getLong(index);
    }

    long getLong(int index);

    void h(int index);

    void i(int index, double value);

    boolean isNull(int index);

    void reset();
}
