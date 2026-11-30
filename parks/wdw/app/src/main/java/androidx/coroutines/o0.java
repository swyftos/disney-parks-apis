package androidx.coroutines;

import android.database.Cursor;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r9.a;
import r9.d;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated(message = "Replaced by RoomConnectionManager and no longer used in generated code.")
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 \u000e2\u00020\u0001:\u0003\u0012\u001b#B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ'\u0010\u0017\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u000fR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001c\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\"R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\"¨\u0006$"}, d2 = {"Landroidx/room/o0;", "Lr9/d$a;", "Landroidx/room/f;", "configuration", "Landroidx/room/o0$b;", "delegate", ResidentOffersDataFactory.EMPTY_STRING, "identityHash", "legacyHash", "<init>", "(Landroidx/room/f;Landroidx/room/o0$b;Ljava/lang/String;Ljava/lang/String;)V", "Lr9/c;", "db", ResidentOffersDataFactory.EMPTY_STRING, "h", "(Lr9/c;)V", "j", "i", "b", "d", ResidentOffersDataFactory.EMPTY_STRING, "oldVersion", "newVersion", "g", "(Lr9/c;II)V", "e", "f", "c", "Landroidx/room/f;", ResidentOffersDataFactory.EMPTY_STRING, "Landroidx/room/f0$b;", "Ljava/util/List;", "callbacks", "Landroidx/room/o0$b;", "Ljava/lang/String;", "a", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRoomOpenHelper.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomOpenHelper.android.kt\nandroidx/room/RoomOpenHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 CursorUtil.android.kt\nandroidx/room/util/CursorUtil\n*L\n1#1,278:1\n1869#2,2:279\n1869#2,2:281\n1869#2,2:283\n1869#2,2:285\n146#3:287\n*S KotlinDebug\n*F\n+ 1 RoomOpenHelper.android.kt\nandroidx/room/RoomOpenHelper\n*L\n81#1:279,2\n90#1:281,2\n112#1:283,2\n135#1:285,2\n143#1:287\n*E\n"})
public class o0 extends d.a {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private f configuration;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private final List<f0.b> callbacks;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final b delegate;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final String identityHash;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final String legacyHash;

    /* JADX INFO: renamed from: androidx.room.o0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/room/o0$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lr9/c;", "db", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Lr9/c;)Z", "b", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Lr9/c;)V", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRoomOpenHelper.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomOpenHelper.android.kt\nandroidx/room/RoomOpenHelper$Companion\n+ 2 CursorUtil.android.kt\nandroidx/room/util/CursorUtil\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,278:1\n146#2:279\n146#2:280\n146#2:281\n1869#3,2:282\n*S KotlinDebug\n*F\n+ 1 RoomOpenHelper.android.kt\nandroidx/room/RoomOpenHelper$Companion\n*L\n242#1:279\n249#1:280\n256#1:281\n268#1:282,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull r9.c db) {
            Intrinsics.checkNotNullParameter(db, "db");
            Cursor cursorI1 = db.I1("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
            try {
                List listCreateListBuilder = CollectionsKt.createListBuilder();
                while (cursorI1.moveToNext()) {
                    String string = cursorI1.getString(0);
                    Intrinsics.checkNotNull(string);
                    if (!StringsKt.startsWith$default(string, "sqlite_", false, 2, (Object) null) && !Intrinsics.areEqual(string, "android_metadata")) {
                        listCreateListBuilder.add(TuplesKt.to(string, Boolean.valueOf(Intrinsics.areEqual(cursorI1.getString(1), "view"))));
                    }
                }
                List<Pair> listBuild = CollectionsKt.build(listCreateListBuilder);
                CloseableKt.closeFinally(cursorI1, (Throwable) null);
                for (Pair pair : listBuild) {
                    String str = (String) pair.component1();
                    if (((Boolean) pair.component2()).booleanValue()) {
                        db.F0("DROP VIEW IF EXISTS " + str);
                    } else {
                        db.F0("DROP TABLE IF EXISTS " + str);
                    }
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(cursorI1, th2);
                    throw th3;
                }
            }
        }

        public final boolean b(@NotNull r9.c db) {
            Intrinsics.checkNotNullParameter(db, "db");
            Cursor cursorI1 = db.I1("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
            try {
                boolean z = false;
                if (cursorI1.moveToFirst() && cursorI1.getInt(0) == 0) {
                    z = true;
                }
                CloseableKt.closeFinally(cursorI1, (Throwable) null);
                return z;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(cursorI1, th2);
                    throw th3;
                }
            }
        }

        public final boolean c(@NotNull r9.c db) {
            Intrinsics.checkNotNullParameter(db, "db");
            Cursor cursorI1 = db.I1("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
            try {
                boolean z = false;
                if (cursorI1.moveToFirst() && cursorI1.getInt(0) != 0) {
                    z = true;
                }
                CloseableKt.closeFinally(cursorI1, (Throwable) null);
                return z;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(cursorI1, th2);
                    throw th3;
                }
            }
        }

        private Companion() {
        }
    }

    @Deprecated(message = "Replaced by OpenDelegate  and no longer used in generated code.")
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\r\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0015¢\u0006\u0004\b\u000e\u0010\nJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/room/o0$b;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "version", "<init>", "(I)V", "Lr9/c;", "db", ResidentOffersDataFactory.EMPTY_STRING, "dropAllTables", "(Lr9/c;)V", "createAllTables", "onOpen", "onCreate", "validateMigration", "Landroidx/room/o0$c;", "onValidateSchema", "(Lr9/c;)Landroidx/room/o0$c;", "onPreMigrate", "onPostMigrate", "I", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class b {

        @JvmField
        public final int version;

        public b(int i) {
            this.version = i;
        }

        public abstract void createAllTables(@NotNull r9.c db);

        public abstract void dropAllTables(@NotNull r9.c db);

        public abstract void onCreate(@NotNull r9.c db);

        public abstract void onOpen(@NotNull r9.c db);

        public void onPostMigrate(@NotNull r9.c db) {
            Intrinsics.checkNotNullParameter(db, "db");
        }

        public void onPreMigrate(@NotNull r9.c db) {
            Intrinsics.checkNotNullParameter(db, "db");
        }

        @NotNull
        public c onValidateSchema(@NotNull r9.c db) {
            Intrinsics.checkNotNullParameter(db, "db");
            validateMigration(db);
            return new c(true, null);
        }

        @Deprecated(message = "Use [onValidateSchema(SupportSQLiteDatabase)]")
        protected void validateMigration(@NotNull r9.c db) {
            Intrinsics.checkNotNullParameter(db, "db");
            throw new UnsupportedOperationException("validateMigration is deprecated");
        }
    }

    @Deprecated(message = "Replaced by OpenDelegate.ValidationResult and no longer used in generated code.")
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/room/o0$c;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "isValid", ResidentOffersDataFactory.EMPTY_STRING, "expectedFoundMsg", "<init>", "(ZLjava/lang/String;)V", "a", "Z", "b", "Ljava/lang/String;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @JvmField
        public final boolean isValid;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @JvmField
        @Nullable
        public final String expectedFoundMsg;

        public c(boolean z, @Nullable String str) {
            this.isValid = z;
            this.expectedFoundMsg = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(@NotNull f fVar, @NotNull b bVar, @NotNull String str, @NotNull String str2) {
        super(bVar.version);
        Intrinsics.checkNotNullParameter(fVar, "configuration");
        Intrinsics.checkNotNullParameter(bVar, "delegate");
        Intrinsics.checkNotNullParameter(str, "identityHash");
        Intrinsics.checkNotNullParameter(str2, "legacyHash");
        this.callbacks = fVar.callbacks;
        this.configuration = fVar;
        this.delegate = bVar;
        this.identityHash = str;
        this.legacyHash = str2;
    }

    private final void h(r9.c db) {
        if (!INSTANCE.c(db)) {
            c cVarOnValidateSchema = this.delegate.onValidateSchema(db);
            if (cVarOnValidateSchema.isValid) {
                this.delegate.onPostMigrate(db);
                j(db);
                return;
            } else {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + cVarOnValidateSchema.expectedFoundMsg);
            }
        }
        Cursor cursorE1 = db.E1(new a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
        try {
            String string = cursorE1.moveToFirst() ? cursorE1.getString(0) : null;
            CloseableKt.closeFinally(cursorE1, (Throwable) null);
            if (Intrinsics.areEqual(this.identityHash, string) || Intrinsics.areEqual(this.legacyHash, string)) {
                return;
            }
            throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + this.identityHash + ", found: " + string);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(cursorE1, th2);
                throw th3;
            }
        }
    }

    private final void i(r9.c db) {
        db.F0("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    private final void j(r9.c db) {
        i(db);
        db.F0(l0.a(this.identityHash));
    }

    @Override // r9.d.a
    public void b(@NotNull r9.c db) {
        Intrinsics.checkNotNullParameter(db, "db");
        super.b(db);
    }

    @Override // r9.d.a
    public void d(@NotNull r9.c db) {
        Intrinsics.checkNotNullParameter(db, "db");
        boolean zB = INSTANCE.b(db);
        this.delegate.createAllTables(db);
        if (!zB) {
            c cVarOnValidateSchema = this.delegate.onValidateSchema(db);
            if (!cVarOnValidateSchema.isValid) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + cVarOnValidateSchema.expectedFoundMsg);
            }
        }
        j(db);
        this.delegate.onCreate(db);
        List<f0.b> list = this.callbacks;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((f0.b) it.next()).b(db);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @Override // r9.d.a
    public void e(@NotNull r9.c db, int oldVersion, int newVersion) throws NotImplementedError {
        Intrinsics.checkNotNullParameter(db, "db");
        g(db, oldVersion, newVersion);
    }

    @Override // r9.d.a
    public void f(@NotNull r9.c db) {
        Intrinsics.checkNotNullParameter(db, "db");
        super.f(db);
        h(db);
        this.delegate.onOpen(db);
        List<f0.b> list = this.callbacks;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((f0.b) it.next()).f(db);
            }
        }
        this.configuration = null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @Override // r9.d.a
    public void g(@NotNull r9.c db, int oldVersion, int newVersion) throws NotImplementedError {
        List<i9.b> listD;
        Intrinsics.checkNotNullParameter(db, "db");
        f fVar = this.configuration;
        if (fVar != null && (listD = fVar.migrationContainer.d(oldVersion, newVersion)) != null) {
            this.delegate.onPreMigrate(db);
            Iterator<T> it = listD.iterator();
            while (it.hasNext()) {
                ((i9.b) it.next()).migrate(new t9.a(db));
            }
            c cVarOnValidateSchema = this.delegate.onValidateSchema(db);
            if (cVarOnValidateSchema.isValid) {
                this.delegate.onPostMigrate(db);
                j(db);
                return;
            } else {
                throw new IllegalStateException("Migration didn't properly handle: " + cVarOnValidateSchema.expectedFoundMsg);
            }
        }
        f fVar2 = this.configuration;
        if (fVar2 == null || fVar2.e(oldVersion, newVersion)) {
            throw new IllegalStateException("A migration from " + oldVersion + " to " + newVersion + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        if (fVar2.allowDestructiveMigrationForAllTables) {
            INSTANCE.a(db);
        } else {
            this.delegate.dropAllTables(db);
        }
        List<f0.b> list = this.callbacks;
        if (list != null) {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                ((f0.b) it2.next()).d(db);
            }
        }
        this.delegate.createAllTables(db);
    }
}
