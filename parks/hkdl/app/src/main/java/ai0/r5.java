package ai0;

import com.salesforce.android.smi.network.data.domain.auth.Auth;
import com.salesforce.android.smi.network.data.model.DeviceRegistrationStatus;
import ii0.DatabaseNotificationToken;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 *2\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J$\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00122\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0012H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0016\u0010\u0011J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001fR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010&¨\u0006+"}, d2 = {"Lai0/r5;", "Lai0/k5;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lcom/salesforce/android/smi/network/data/model/DeviceRegistrationStatus;", "_value", "", "s", "(Lcom/salesforce/android/smi/network/data/model/DeviceRegistrationStatus;)Ljava/lang/String;", "t", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/model/DeviceRegistrationStatus;", "Lii0/n;", "obj", "", "v", "(Lii0/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "z", "j", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "status", "l", "(Lcom/salesforce/android/smi/network/data/model/DeviceRegistrationStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", Auth.CAPABILITIES_KEY, "k", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/f0;", "Landroidx/room/j;", "b", "Landroidx/room/j;", "__insertAdapterOfDatabaseNotificationToken", "Landroidx/room/h;", "c", "Landroidx/room/h;", "__deleteAdapterOfDatabaseNotificationToken", "d", "__updateAdapterOfDatabaseNotificationToken", "e", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class r5 extends k5 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final androidx.room.f0 __db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final androidx.room.j<DatabaseNotificationToken> __insertAdapterOfDatabaseNotificationToken;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final androidx.room.h<DatabaseNotificationToken> __deleteAdapterOfDatabaseNotificationToken;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final androidx.room.h<DatabaseNotificationToken> __updateAdapterOfDatabaseNotificationToken;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"ai0/r5$a", "Landroidx/room/j;", "Lii0/n;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lii0/n;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends androidx.room.j<DatabaseNotificationToken> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, DatabaseNotificationToken entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.S0(1, entity.getDeviceId());
            statement.S0(2, entity.getDeviceToken());
            String appVersion = entity.getAppVersion();
            if (appVersion == null) {
                statement.p(3);
            } else {
                statement.S0(3, appVersion);
            }
            statement.S0(4, r5.this.s(entity.getStatus()));
            statement.S0(5, entity.getCapabilitiesVersion());
            statement.d(6, entity.getId());
        }

        protected String createQuery() {
            return "INSERT OR IGNORE INTO `DatabaseNotificationToken` (`deviceId`,`deviceToken`,`appVersion`,`status`,`capabilitiesVersion`,`id`) VALUES (?,?,?,?,?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"ai0/r5$b", "Landroidx/room/h;", "Lii0/n;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lii0/n;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends androidx.room.h<DatabaseNotificationToken> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, DatabaseNotificationToken entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.d(1, entity.getId());
        }

        protected String createQuery() {
            return "DELETE FROM `DatabaseNotificationToken` WHERE `id` = ?";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"ai0/r5$c", "Landroidx/room/h;", "Lii0/n;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lii0/n;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends androidx.room.h<DatabaseNotificationToken> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, DatabaseNotificationToken entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.S0(1, entity.getDeviceId());
            statement.S0(2, entity.getDeviceToken());
            String appVersion = entity.getAppVersion();
            if (appVersion == null) {
                statement.p(3);
            } else {
                statement.S0(3, appVersion);
            }
            statement.S0(4, r5.this.s(entity.getStatus()));
            statement.S0(5, entity.getCapabilitiesVersion());
            statement.d(6, entity.getId());
            statement.d(7, entity.getId());
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `DatabaseNotificationToken` SET `deviceId` = ?,`deviceToken` = ?,`appVersion` = ?,`status` = ?,`capabilitiesVersion` = ?,`id` = ? WHERE `id` = ?";
        }
    }

    /* JADX INFO: renamed from: ai0.r5$d, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lai0/r5$d;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<KClass<?>> a() {
            return CollectionsKt.emptyList();
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class e {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DeviceRegistrationStatus.values().length];
            try {
                iArr[DeviceRegistrationStatus.Unregistered.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeviceRegistrationStatus.Registered.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public r5(androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfDatabaseNotificationToken = new a();
        this.__deleteAdapterOfDatabaseNotificationToken = new b();
        this.__updateAdapterOfDatabaseNotificationToken = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int A(r5 r5Var, DatabaseNotificationToken databaseNotificationToken, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return r5Var.__updateAdapterOfDatabaseNotificationToken.handle(bVar, databaseNotificationToken);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int B(String str, String str2, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.S0(1, str2);
            dVarD0.B0();
            return f9.n.b(bVar);
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int C(String str, r5 r5Var, DeviceRegistrationStatus deviceRegistrationStatus, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.S0(1, r5Var.s(deviceRegistrationStatus));
            dVarD0.B0();
            return f9.n.b(bVar);
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String s(DeviceRegistrationStatus _value) throws NoWhenBranchMatchedException {
        int i = e.a[_value.ordinal()];
        if (i == 1) {
            return "Unregistered";
        }
        if (i == 2) {
            return "Registered";
        }
        throw new NoWhenBranchMatchedException();
    }

    private final DeviceRegistrationStatus t(String _value) {
        if (Intrinsics.areEqual(_value, "Unregistered")) {
            return DeviceRegistrationStatus.Unregistered;
        }
        if (Intrinsics.areEqual(_value, "Registered")) {
            return DeviceRegistrationStatus.Registered;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long w(r5 r5Var, DatabaseNotificationToken databaseNotificationToken, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return r5Var.__insertAdapterOfDatabaseNotificationToken.insertAndReturnId(bVar, databaseNotificationToken);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List x(r5 r5Var, List list, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return r5Var.__insertAdapterOfDatabaseNotificationToken.insertAndReturnIdsList(bVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DatabaseNotificationToken y(String str, r5 r5Var, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            int iD = f9.o.d(dVarD0, "deviceId");
            int iD2 = f9.o.d(dVarD0, "deviceToken");
            int iD3 = f9.o.d(dVarD0, "appVersion");
            int iD4 = f9.o.d(dVarD0, "status");
            int iD5 = f9.o.d(dVarD0, Auth.CAPABILITIES_KEY);
            int iD6 = f9.o.d(dVarD0, "id");
            DatabaseNotificationToken databaseNotificationToken = null;
            if (dVarD0.B0()) {
                databaseNotificationToken = new DatabaseNotificationToken(dVarD0.V1(iD), dVarD0.V1(iD2), dVarD0.isNull(iD3) ? null : dVarD0.V1(iD3), r5Var.t(dVarD0.V1(iD4)), dVarD0.V1(iD5), dVarD0.getLong(iD6));
            }
            return databaseNotificationToken;
        } finally {
            dVarD0.close();
        }
    }

    @Override // ai0.j
    public Object a(final List<DatabaseNotificationToken> list, Continuation<? super List<Long>> continuation) {
        return f9.c.f(this.__db, false, true, new Function1() { // from class: ai0.q5
            public final Object invoke(Object obj) {
                return r5.x(this.a, list, (j9.b) obj);
            }
        }, continuation);
    }

    @Override // ai0.k5
    public Object j(Continuation<? super DatabaseNotificationToken> continuation) {
        final String str = "SELECT * FROM DatabaseNotificationToken WHERE id=1 LIMIT 1";
        return f9.c.f(this.__db, true, false, new Function1() { // from class: ai0.p5
            public final Object invoke(Object obj) {
                return r5.y(str, this, (j9.b) obj);
            }
        }, continuation);
    }

    @Override // ai0.k5
    public Object k(final String str, Continuation<? super Integer> continuation) {
        final String str2 = "UPDATE DatabaseNotificationToken SET capabilitiesVersion=? WHERE id=1";
        return f9.c.f(this.__db, false, true, new Function1() { // from class: ai0.n5
            public final Object invoke(Object obj) {
                return Integer.valueOf(r5.B(str2, str, (j9.b) obj));
            }
        }, continuation);
    }

    @Override // ai0.k5
    public Object l(final DeviceRegistrationStatus deviceRegistrationStatus, Continuation<? super Integer> continuation) {
        final String str = "UPDATE DatabaseNotificationToken SET status=? WHERE id=1";
        return f9.c.f(this.__db, false, true, new Function1() { // from class: ai0.o5
            public final Object invoke(Object obj) {
                return Integer.valueOf(r5.C(str, this, deviceRegistrationStatus, (j9.b) obj));
            }
        }, continuation);
    }

    @Override // ai0.j
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public Object b(final DatabaseNotificationToken databaseNotificationToken, Continuation<? super Long> continuation) {
        return f9.c.f(this.__db, false, true, new Function1() { // from class: ai0.l5
            public final Object invoke(Object obj) {
                return Long.valueOf(r5.w(this.a, databaseNotificationToken, (j9.b) obj));
            }
        }, continuation);
    }

    @Override // ai0.j
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public Object c(final DatabaseNotificationToken databaseNotificationToken, Continuation<? super Integer> continuation) {
        return f9.c.f(this.__db, false, true, new Function1() { // from class: ai0.m5
            public final Object invoke(Object obj) {
                return Integer.valueOf(r5.A(this.a, databaseNotificationToken, (j9.b) obj));
            }
        }, continuation);
    }
}
