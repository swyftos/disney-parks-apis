package com.disney.ix.asset.ext;

import android.database.Cursor;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Cursor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\u001aO\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042,\u0010\u0005\u001a(\u0012\u0004\u0012\u00020\u0002\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u0002H\u00010\u0006¢\u0006\u0002\b\u000bH\u0002¢\u0006\u0002\u0010\f\u001a\u0016\u0010\r\u001a\u0004\u0018\u00010\u0004*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u001b\u0010\u000e\u001a\u0004\u0018\u00010\u0007*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¢\u0006\u0002\u0010\u000f\u001a\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u0011*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¢\u0006\u0002\u0010\u0012¨\u0006\u0013"}, d2 = {"getColumnOrNull", CoreConstants.Wrapper.Type.REACT_NATIVE, "Landroid/database/Cursor;", "columnName", "", "blockIfPresent", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "col", "Lkotlin/ExtensionFunctionType;", "(Landroid/database/Cursor;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "getStringOrNull", "getIntOrNull", "(Landroid/database/Cursor;Ljava/lang/String;)Ljava/lang/Integer;", "getLongOrNull", "", "(Landroid/database/Cursor;Ljava/lang/String;)Ljava/lang/Long;", "assets_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CursorKt {
    private static final <R> R getColumnOrNull(Cursor cursor, String str, Function2<? super Cursor, ? super Integer, ? extends R> function2) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex == -1) {
            return null;
        }
        return function2.invoke(cursor, Integer.valueOf(columnIndex));
    }

    public static final String getStringOrNull(Cursor cursor, String columnName) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        Intrinsics.checkNotNullParameter(columnName, "columnName");
        return (String) getColumnOrNull(cursor, columnName, new Function2() { // from class: com.disney.ix.asset.ext.CursorKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CursorKt.getStringOrNull$lambda$0((Cursor) obj, ((Integer) obj2).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getStringOrNull$lambda$0(Cursor getColumnOrNull, int i) {
        Intrinsics.checkNotNullParameter(getColumnOrNull, "$this$getColumnOrNull");
        return getColumnOrNull.getString(i);
    }

    public static final Integer getIntOrNull(Cursor cursor, String columnName) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        Intrinsics.checkNotNullParameter(columnName, "columnName");
        return (Integer) getColumnOrNull(cursor, columnName, new Function2() { // from class: com.disney.ix.asset.ext.CursorKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(CursorKt.getIntOrNull$lambda$1((Cursor) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getIntOrNull$lambda$1(Cursor getColumnOrNull, int i) {
        Intrinsics.checkNotNullParameter(getColumnOrNull, "$this$getColumnOrNull");
        return getColumnOrNull.getInt(i);
    }

    public static final Long getLongOrNull(Cursor cursor, String columnName) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        Intrinsics.checkNotNullParameter(columnName, "columnName");
        return (Long) getColumnOrNull(cursor, columnName, new Function2() { // from class: com.disney.ix.asset.ext.CursorKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Long.valueOf(CursorKt.getLongOrNull$lambda$2((Cursor) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long getLongOrNull$lambda$2(Cursor getColumnOrNull, int i) {
        Intrinsics.checkNotNullParameter(getColumnOrNull, "$this$getColumnOrNull");
        return getColumnOrNull.getLong(i);
    }
}
