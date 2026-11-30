package m9;

import android.database.SQLException;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lq9/b;", "connection", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Lq9/b;)V", "db", ResidentOffersDataFactory.EMPTY_STRING, "tableName", "b", "(Lq9/b;Ljava/lang/String;)V", "Lq9/d;", "stmt", "c", "(Lq9/d;)Ljava/lang/String;", "room-runtime"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/room/util/DBUtil")
@SourceDebugExtension({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,171:1\n1869#2,2:172\n*S KotlinDebug\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n*L\n109#1:172,2\n*E\n"})
final /* synthetic */ class d {
    public static final void a(@NotNull q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "connection");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        q9.d dVarC0 = bVar.C0("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (dVarC0.A0()) {
            try {
                listCreateListBuilder.add(dVarC0.L1(0));
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AutoCloseableKt.closeFinally(dVarC0, th2);
                    throw th3;
                }
            }
        }
        Unit unit = Unit.INSTANCE;
        AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
        for (String str : CollectionsKt.build(listCreateListBuilder)) {
            if (StringsKt.startsWith$default(str, "room_fts_content_sync_", false, 2, (Object) null)) {
                q9.a.a(bVar, "DROP TRIGGER IF EXISTS " + str);
            }
        }
    }

    public static final void b(@NotNull q9.b bVar, @NotNull String str) {
        Intrinsics.checkNotNullParameter(bVar, "db");
        Intrinsics.checkNotNullParameter(str, "tableName");
        q9.d dVarC0 = bVar.C0("PRAGMA foreign_key_check(`" + str + "`)");
        try {
            if (dVarC0.A0()) {
                throw new SQLException(c(dVarC0));
            }
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarC0, th2);
                throw th3;
            }
        }
    }

    private static final String c(q9.d dVar) {
        StringBuilder sb = new StringBuilder();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = 0;
        do {
            if (i == 0) {
                sb.append("Foreign key violation(s) detected in '");
                sb.append(dVar.L1(0));
                sb.append("'.\n");
            }
            String strL1 = dVar.L1(3);
            if (!linkedHashMap.containsKey(strL1)) {
                linkedHashMap.put(strL1, dVar.L1(2));
            }
            i++;
        } while (dVar.A0());
        sb.append("Number of different violations discovered: ");
        sb.append(linkedHashMap.keySet().size());
        sb.append("\n");
        sb.append("Number of rows in violation: ");
        sb.append(i);
        sb.append("\n");
        sb.append("Violation(s) detected in the following constraint(s):\n");
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            sb.append("\tParent Table = ");
            sb.append(str2);
            sb.append(", Foreign Key Constraint Index = ");
            sb.append(str);
            sb.append("\n");
        }
        return sb.toString();
    }
}
