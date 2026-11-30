package com.salesforce.android.smi.database.room;

import ai0.c;
import ai0.i;
import androidx.room.m0;
import androidx.room.r;
import com.salesforce.android.smi.database.room.AuthorizationDatabase_Impl;
import f9.t;
import j9.b;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000f\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000e0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u001a\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r\u0012\u0004\u0012\u00020\u00120\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/salesforce/android/smi/database/room/AuthorizationDatabase_Impl;", "Lcom/salesforce/android/smi/database/room/AuthorizationDatabase;", "<init>", "()V", "Landroidx/room/m0;", "createOpenDelegate", "()Landroidx/room/m0;", "Landroidx/room/r;", "createInvalidationTracker", "()Landroidx/room/r;", "", "clearAllTables", "", "Lkotlin/reflect/KClass;", "", "getRequiredTypeConverterClasses", "()Ljava/util/Map;", "", "Lb9/a;", "getRequiredAutoMigrationSpecClasses", "()Ljava/util/Set;", "autoMigrationSpecs", "Lb9/b;", "createAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "Lai0/c;", "e", "()Lai0/c;", "Lkotlin/Lazy;", "b", "Lkotlin/Lazy;", "_authorizationTokenDao", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AuthorizationDatabase_Impl extends AuthorizationDatabase {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Lazy<c> _authorizationTokenDao = LazyKt.lazy(new Function0() { // from class: yh0.b
        public final Object invoke() {
            return AuthorizationDatabase_Impl.g(this.a);
        }
    });

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/salesforce/android/smi/database/room/AuthorizationDatabase_Impl$a", "Landroidx/room/m0;", "Lj9/b;", "connection", "", "createAllTables", "(Lj9/b;)V", "dropAllTables", "onCreate", "onOpen", "onPreMigrate", "onPostMigrate", "Landroidx/room/m0$a;", "onValidateSchema", "(Lj9/b;)Landroidx/room/m0$a;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends m0 {
        a() {
            super(1, "011ff6707b1816ff75f2855ad308d145", "ebf4a29c7fa16934910b96b8c4b27ad2");
        }

        public void createAllTables(b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseAuthorizationToken` (`jwt` TEXT NOT NULL, `refreshToken` TEXT NOT NULL, `lastEventId` TEXT NOT NULL DEFAULT '0', `isAuthenticated` INTEGER NOT NULL DEFAULT false, PRIMARY KEY(`isAuthenticated`))");
            j9.a.a(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            j9.a.a(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '011ff6707b1816ff75f2855ad308d145')");
        }

        public void dropAllTables(b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            j9.a.a(connection, "DROP TABLE IF EXISTS `DatabaseAuthorizationToken`");
        }

        public void onCreate(b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
        }

        public void onOpen(b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            AuthorizationDatabase_Impl.this.internalInitInvalidationTracker(connection);
        }

        public void onPostMigrate(b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
        }

        public void onPreMigrate(b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            f9.c.a(connection);
        }

        public m0.a onValidateSchema(b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("jwt", new t.a("jwt", "TEXT", true, 0, (String) null, 1));
            linkedHashMap.put("refreshToken", new t.a("refreshToken", "TEXT", true, 0, (String) null, 1));
            linkedHashMap.put("lastEventId", new t.a("lastEventId", "TEXT", true, 0, "'0'", 1));
            linkedHashMap.put("isAuthenticated", new t.a("isAuthenticated", "INTEGER", true, 1, "false", 1));
            t tVar = new t("DatabaseAuthorizationToken", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
            t tVarA = t.e.a(connection, "DatabaseAuthorizationToken");
            if (tVar.equals(tVarA)) {
                return new m0.a(true, (String) null);
            }
            return new m0.a(false, "DatabaseAuthorizationToken(com.salesforce.android.smi.database.room.model.DatabaseAuthorizationToken).\n Expected:\n" + tVar + "\n Found:\n" + tVarA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i g(AuthorizationDatabase_Impl authorizationDatabase_Impl) {
        return new i(authorizationDatabase_Impl);
    }

    public void clearAllTables() {
        super.performClear(false, new String[]{"DatabaseAuthorizationToken"});
    }

    public List<b9.b> createAutoMigrations(Map<KClass<? extends b9.a>, ? extends b9.a> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return new ArrayList();
    }

    protected r createInvalidationTracker() {
        return new r(this, new LinkedHashMap(), new LinkedHashMap(), new String[]{"DatabaseAuthorizationToken"});
    }

    @Override // com.salesforce.android.smi.database.room.AuthorizationDatabase
    public c e() {
        return (c) this._authorizationTokenDao.getValue();
    }

    public Set<KClass<? extends b9.a>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    protected Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(c.class), i.INSTANCE.a());
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: createOpenDelegate, reason: merged with bridge method [inline-methods] */
    public m0 m42createOpenDelegate() {
        return new a();
    }
}
