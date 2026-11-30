package p001yi0;

import ai0.k5;
import aj0.a;
import android.content.Context;
import com.salesforce.android.smi.database.room.CoreDatabase;
import com.salesforce.android.smi.network.data.model.DeviceRegistrationStatus;
import ii0.DatabaseNotificationToken;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001aB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u0010\u0010\u000fJ\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u001a\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0004\b\u001c\u0010\u0016J\u0010\u0010\u001d\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u001d\u0010\u0016J\u0010\u0010\u001e\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u001e\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010 R\u0014\u0010$\u001a\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lyi0/g;", "Lxh0/e;", "Landroid/content/Context;", "context", "Laj0/a;", "device", "<init>", "(Landroid/content/Context;Laj0/a;)V", "Lai0/k5;", "l", "()Lai0/k5;", "Lii0/n;", "databaseNotificationToken", "", "n", "(Lii0/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "o", "Lcom/salesforce/android/smi/network/data/model/DeviceRegistrationStatus;", "status", "m", "(Lcom/salesforce/android/smi/network/data/model/DeviceRegistrationStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "token", "", "force", "a", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "b", "c", "Landroid/content/Context;", "Laj0/a;", "Lcom/salesforce/android/smi/database/room/CoreDatabase;", "k", "()Lcom/salesforce/android/smi/database/room/CoreDatabase;", "coreDatabase", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInternalDeviceRegistrationStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalDeviceRegistrationStore.kt\ncom/salesforce/android/smi/database/storage/InternalDeviceRegistrationStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n1#2:97\n*E\n"})
public final class g implements xh0.e {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static DatabaseNotificationToken e;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final a device;

    /* JADX INFO: renamed from: yi0.g$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lyi0/g$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Laj0/a;", "device", "Lyi0/g;", "a", "(Landroid/content/Context;Laj0/a;)Lyi0/g;", "Lii0/n;", "databaseNotificationTokenCache", "Lii0/n;", "getDatabaseNotificationTokenCache$database_release", "()Lii0/n;", "b", "(Lii0/n;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final g a(Context context, a device) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(device, "device");
            return new g(context, device, null);
        }

        public final void b(DatabaseNotificationToken databaseNotificationToken) {
            g.e = databaseNotificationToken;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] a = new int[DeviceRegistrationStatus.values().length];
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalDeviceRegistrationStore", f = "InternalDeviceRegistrationStore.kt", i = {}, l = {79, 81}, m = "forceRead", n = {}, s = {}, v = 1)
    static final class c extends ContinuationImpl {
        Object j;
        /* synthetic */ Object k;
        int m;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= Integer.MIN_VALUE;
            return g.this.j(this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalDeviceRegistrationStore", f = "InternalDeviceRegistrationStore.kt", i = {}, l = {37}, m = "readUnregistered", n = {}, s = {}, v = 1)
    static final class d extends ContinuationImpl {
        /* synthetic */ Object j;
        int l;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= Integer.MIN_VALUE;
            return g.this.d(this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalDeviceRegistrationStore", f = "InternalDeviceRegistrationStore.kt", i = {0}, l = {71}, m = "readWithCache", n = {"status"}, s = {"L$0"}, v = 1)
    static final class e extends ContinuationImpl {
        Object j;
        /* synthetic */ Object k;
        int m;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= Integer.MIN_VALUE;
            return g.this.m(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalDeviceRegistrationStore", f = "InternalDeviceRegistrationStore.kt", i = {0}, l = {52, 61}, m = "save", n = {"databaseNotificationToken"}, s = {"L$0"}, v = 1)
    static final class f extends ContinuationImpl {
        Object j;
        /* synthetic */ Object k;
        int m;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= Integer.MIN_VALUE;
            return g.this.n(null, this);
        }
    }

    /* JADX INFO: renamed from: yi0.g$g, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalDeviceRegistrationStore", f = "InternalDeviceRegistrationStore.kt", i = {0}, l = {65}, m = "saveForce", n = {"databaseNotificationToken"}, s = {"L$0"}, v = 1)
    static final class C0060g extends ContinuationImpl {
        Object j;
        /* synthetic */ Object k;
        int m;

        C0060g(Continuation<? super C0060g> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= Integer.MIN_VALUE;
            return g.this.o(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalDeviceRegistrationStore", f = "InternalDeviceRegistrationStore.kt", i = {}, l = {45, 46}, m = "updateCapabilityVersion", n = {}, s = {}, v = 1)
    static final class h extends ContinuationImpl {
        /* synthetic */ Object j;
        int l;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= Integer.MIN_VALUE;
            return g.this.c(this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalDeviceRegistrationStore", f = "InternalDeviceRegistrationStore.kt", i = {}, l = {40, 41}, m = "updateStatusRegistered", n = {}, s = {}, v = 1)
    static final class i extends ContinuationImpl {
        /* synthetic */ Object j;
        int l;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= Integer.MIN_VALUE;
            return g.this.b(this);
        }
    }

    public /* synthetic */ g(Context context, a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        if (r12 == r0) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(Continuation<? super DatabaseNotificationToken> continuation) {
        c cVar;
        DatabaseNotificationToken databaseNotificationToken;
        String deviceId;
        Object objA;
        String str;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i2 = cVar.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.m = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        c cVar2 = cVar;
        Object objJ = cVar2.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cVar2.m;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.throwOnFailure(objJ);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str2 = (String) cVar2.j;
                ResultKt.throwOnFailure(objJ);
                str = str2;
            }
            databaseNotificationToken = new DatabaseNotificationToken(str, (String) objJ, null, null, null, 0L, 60, null);
            e = databaseNotificationToken;
            return databaseNotificationToken;
        }
        ResultKt.throwOnFailure(objJ);
        k5 k5VarL = l();
        if (k5VarL == null) {
            databaseNotificationToken = null;
            if (databaseNotificationToken == null) {
                deviceId = this.device.getDeviceId();
                cVar2.j = deviceId;
                cVar2.m = 2;
                objA = xh0.e.b.a(this, null, true, cVar2, 1, null);
                if (objA != coroutine_suspended) {
                    str = deviceId;
                    objJ = objA;
                    databaseNotificationToken = new DatabaseNotificationToken(str, (String) objJ, null, null, null, 0L, 60, null);
                }
            }
            e = databaseNotificationToken;
            return databaseNotificationToken;
        }
        cVar2.m = 1;
        objJ = k5VarL.j(cVar2);
        return coroutine_suspended;
        databaseNotificationToken = (DatabaseNotificationToken) objJ;
        if (databaseNotificationToken == null) {
            deviceId = this.device.getDeviceId();
            cVar2.j = deviceId;
            cVar2.m = 2;
            objA = xh0.e.b.a(this, null, true, cVar2, 1, null);
            if (objA != coroutine_suspended) {
                str = deviceId;
                objJ = objA;
                databaseNotificationToken = new DatabaseNotificationToken(str, (String) objJ, null, null, null, 0L, 60, null);
            }
            return coroutine_suspended;
        }
        e = databaseNotificationToken;
        return databaseNotificationToken;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final CoreDatabase k() {
        return (CoreDatabase) CoreDatabase.INSTANCE.h(this.context);
    }

    private final k5 l() {
        try {
            return k().N();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0075 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(DeviceRegistrationStatus deviceRegistrationStatus, Continuation<? super DatabaseNotificationToken> continuation) {
        e eVar;
        DatabaseNotificationToken databaseNotificationToken;
        int i2;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i3 = eVar.m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                eVar.m = i3 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objJ = eVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = eVar.m;
        boolean z = true;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objJ);
            databaseNotificationToken = e;
            if (databaseNotificationToken == null) {
                eVar.j = deviceRegistrationStatus;
                eVar.m = 1;
                objJ = j(eVar);
                if (objJ == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (deviceRegistrationStatus == null) {
                i2 = -1;
            } else {
                i2 = b.a[deviceRegistrationStatus.ordinal()];
            }
            if (i2 != -1) {
                if (Intrinsics.areEqual(databaseNotificationToken.getCapabilitiesVersion(), aj0.f.a.getCapabilitiesVersion()) && databaseNotificationToken.getStatus() != deviceRegistrationStatus) {
                    z = false;
                }
                if (z) {
                    return null;
                }
            }
            return databaseNotificationToken;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        deviceRegistrationStatus = (DeviceRegistrationStatus) eVar.j;
        ResultKt.throwOnFailure(objJ);
        databaseNotificationToken = (DatabaseNotificationToken) objJ;
        if (deviceRegistrationStatus == null) {
            i2 = -1;
        } else {
            i2 = b.a[deviceRegistrationStatus.ordinal()];
        }
        if (i2 != -1) {
            if (Intrinsics.areEqual(databaseNotificationToken.getCapabilitiesVersion(), aj0.f.a.getCapabilitiesVersion())) {
                z = false;
            }
            if (z) {
                return null;
            }
        }
        return databaseNotificationToken;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(DatabaseNotificationToken databaseNotificationToken, Continuation<? super String> continuation) throws Exception {
        f fVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i2 = fVar.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fVar.m = i2 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object objJ = fVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = fVar.m;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objJ);
            fVar.j = databaseNotificationToken;
            fVar.m = 1;
            objJ = j(fVar);
            if (objJ != coroutine_suspended) {
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objJ);
            return objJ;
        }
        databaseNotificationToken = (DatabaseNotificationToken) fVar.j;
        ResultKt.throwOnFailure(objJ);
        DatabaseNotificationToken databaseNotificationToken2 = (DatabaseNotificationToken) objJ;
        if (Intrinsics.areEqual(databaseNotificationToken2.getDeviceToken(), databaseNotificationToken.getDeviceToken()) && Intrinsics.areEqual(databaseNotificationToken2.getDeviceId(), databaseNotificationToken.getDeviceId())) {
            return databaseNotificationToken.getDeviceToken();
        }
        fVar.j = null;
        fVar.m = 2;
        Object objO = o(databaseNotificationToken, fVar);
        return objO == coroutine_suspended ? coroutine_suspended : objO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(DatabaseNotificationToken databaseNotificationToken, Continuation<? super String> continuation) throws Exception {
        C0060g c0060g;
        Long l;
        if (continuation instanceof C0060g) {
            c0060g = (C0060g) continuation;
            int i2 = c0060g.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0060g.m = i2 - Integer.MIN_VALUE;
            } else {
                c0060g = new C0060g(continuation);
            }
        } else {
            c0060g = new C0060g(continuation);
        }
        Object objE = c0060g.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c0060g.m;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objE);
            k5 k5VarL = l();
            if (k5VarL != null) {
                c0060g.j = databaseNotificationToken;
                c0060g.m = 1;
                objE = k5VarL.e(databaseNotificationToken, c0060g);
                if (objE == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                l = null;
            }
            if (l != null && l.longValue() == -1) {
                throw new Exception("Unknown error occurred saving FCM token");
            }
            String deviceToken = databaseNotificationToken.getDeviceToken();
            e = databaseNotificationToken;
            return deviceToken;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        databaseNotificationToken = (DatabaseNotificationToken) c0060g.j;
        ResultKt.throwOnFailure(objE);
        l = (Long) objE;
        if (l != null) {
            throw new Exception("Unknown error occurred saving FCM token");
        }
        String deviceToken2 = databaseNotificationToken.getDeviceToken();
        e = databaseNotificationToken;
        return deviceToken2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // xh0.e
    public Object a(String str, boolean z, Continuation<? super String> continuation) throws Exception {
        DatabaseNotificationToken databaseNotificationToken = new DatabaseNotificationToken(this.device.getDeviceId(), str, null, null, null, 0L, 60, null);
        if (z) {
            Object objO = o(databaseNotificationToken, continuation);
            return objO == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objO : (String) objO;
        }
        if (z) {
            throw new NoWhenBranchMatchedException();
        }
        Object objN = n(databaseNotificationToken, continuation);
        return objN == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objN : (String) objN;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        if (r6 == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0054, code lost:
    
        if (r6 == r1) goto L24;
     */
    @Override // xh0.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(Continuation<? super String> continuation) {
        i iVar;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i2 = iVar.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iVar.l = i2 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        } else {
            iVar = new i(continuation);
        }
        Object objL = iVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = iVar.l;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.throwOnFailure(objL);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objL);
            }
            return ((DatabaseNotificationToken) objL).getDeviceToken();
        }
        ResultKt.throwOnFailure(objL);
        k5 k5VarL = l();
        if (k5VarL != null) {
            DeviceRegistrationStatus deviceRegistrationStatus = DeviceRegistrationStatus.Registered;
            iVar.l = 1;
            objL = k5VarL.l(deviceRegistrationStatus, iVar);
        } else {
            iVar.l = 2;
            objL = j(iVar);
        }
        return coroutine_suspended;
        iVar.l = 2;
        objL = j(iVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        if (r6 == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0058, code lost:
    
        if (r6 == r1) goto L24;
     */
    @Override // xh0.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object c(Continuation<? super String> continuation) {
        h hVar;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i2 = hVar.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hVar.l = i2 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object objK = hVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = hVar.l;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.throwOnFailure(objK);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objK);
            }
            return ((DatabaseNotificationToken) objK).getDeviceToken();
        }
        ResultKt.throwOnFailure(objK);
        k5 k5VarL = l();
        if (k5VarL != null) {
            String capabilitiesVersion = aj0.f.a.getCapabilitiesVersion();
            hVar.l = 1;
            objK = k5VarL.k(capabilitiesVersion, hVar);
        } else {
            hVar.l = 2;
            objK = j(hVar);
        }
        return coroutine_suspended;
        hVar.l = 2;
        objK = j(hVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // xh0.e
    public Object d(Continuation<? super String> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i2 = dVar.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.l = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object objM = dVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dVar.l;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objM);
            DeviceRegistrationStatus deviceRegistrationStatus = DeviceRegistrationStatus.Unregistered;
            dVar.l = 1;
            objM = m(deviceRegistrationStatus, dVar);
            if (objM == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objM);
        }
        DatabaseNotificationToken databaseNotificationToken = (DatabaseNotificationToken) objM;
        if (databaseNotificationToken != null) {
            return databaseNotificationToken.getDeviceToken();
        }
        return null;
    }

    private g(Context context, a aVar) {
        this.context = context;
        this.device = aVar;
    }
}
