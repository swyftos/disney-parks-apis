package apptentive.com.android.feedback.payload;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayloadSQLiteHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\u001a$\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0002\u001a\u001c\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\t*\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a\u0014\u0010\f\u001a\u00020\u0001*\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a\u001c\u0010\r\u001a\n \n*\u0004\u0018\u00010\u00040\u0004*\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a\u001c\u0010\u000e\u001a\u00020\u000f*\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\tH\u0002\u001a\u001c\u0010\u000e\u001a\u00020\u000f*\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0001H\u0002\u001a\u001c\u0010\u000e\u001a\u00020\u000f*\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0002\u001aK\u0010\u0011\u001a\u00020\u000b*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0002\u0010\u0017¨\u0006\u0018"}, d2 = {"delete", "", "Landroid/database/sqlite/SQLiteDatabase;", "tableName", "", "column", "Lapptentive/com/android/feedback/payload/Column;", "value", "getBlob", "", "kotlin.jvm.PlatformType", "Landroid/database/Cursor;", "getInt", "getString", "put", "", "Landroid/content/ContentValues;", "select", "where", "selectionArgs", "", "orderBy", "limit", "(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Lapptentive/com/android/feedback/payload/Column;Ljava/lang/Integer;)Landroid/database/Cursor;", "apptentive-feedback_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class PayloadSQLiteHelperKt {
    static /* synthetic */ Cursor select$default(SQLiteDatabase sQLiteDatabase, String str, String str2, String[] strArr, Column column, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            strArr = null;
        }
        if ((i & 16) != 0) {
            num = null;
        }
        return select(sQLiteDatabase, str, str2, strArr, column, num);
    }

    private static final Cursor select(SQLiteDatabase sQLiteDatabase, String str, String str2, String[] strArr, Column column, Integer num) {
        String str3 = column.getName() + " ASC";
        String string = num != null ? num.toString() : null;
        Cursor cursorQuery = sQLiteDatabase == null ? sQLiteDatabase.query(str, null, str2, strArr, null, null, str3, string) : SQLiteInstrumentation.query(sQLiteDatabase, str, (String[]) null, str2, strArr, (String) null, (String) null, str3, string);
        Intrinsics.checkNotNullExpressionValue(cursorQuery, "query(\n        tableName…  limit?.toString()\n    )");
        return cursorQuery;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int delete(SQLiteDatabase sQLiteDatabase, String str, Column column, String str2) {
        String str3 = column.getName() + " = ?";
        String[] strArr = {str2};
        return sQLiteDatabase == null ? sQLiteDatabase.delete(str, str3, strArr) : SQLiteInstrumentation.delete(sQLiteDatabase, str, str3, strArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void put(ContentValues contentValues, Column column, String str) {
        contentValues.put(column.getName(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void put(ContentValues contentValues, Column column, int i) {
        contentValues.put(column.getName(), Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void put(ContentValues contentValues, Column column, byte[] bArr) {
        contentValues.put(column.getName(), bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getString(Cursor cursor, Column column) {
        return cursor.getString(column.getIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getInt(Cursor cursor, Column column) {
        return cursor.getInt(column.getIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] getBlob(Cursor cursor, Column column) {
        return cursor.getBlob(column.getIndex());
    }
}
