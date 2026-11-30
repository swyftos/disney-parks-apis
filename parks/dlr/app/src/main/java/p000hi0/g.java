package p000hi0;

import android.content.Context;
import com.salesforce.android.smi.database.room.CoreDatabase;
import jh0.l5;
import ki0.a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rh0.DatabaseNotificationToken;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000  2\u00020\u0001:\u0001#B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u0010\u0010\u000fJ\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u001a\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001c\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0004\b\u001f\u0010\u0016J\u0010\u0010 \u001a\u00020\rH\u0096@¢\u0006\u0004\b \u0010\u0016J\u0010\u0010!\u001a\u00020\rH\u0096@¢\u0006\u0004\b!\u0010\u0016J\u0010\u0010#\u001a\u00020\"H\u0096@¢\u0006\u0004\b#\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010%R\u0014\u0010)\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lhi0/g;", "Lgh0/e;", "Landroid/content/Context;", "context", "Lki0/a;", "device", "<init>", "(Landroid/content/Context;Lki0/a;)V", "Ljh0/l5;", "n", "()Ljh0/l5;", "Lrh0/n;", "databaseNotificationToken", "", "q", "(Lrh0/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "r", "Lki0/e;", "status", "o", "(Lki0/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "token", "", "force", "c", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "id", "b", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "d", "e", "", "a", "Landroid/content/Context;", "Lki0/a;", "Lcom/salesforce/android/smi/database/room/CoreDatabase;", "m", "()Lcom/salesforce/android/smi/database/room/CoreDatabase;", "coreDatabase", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInternalDeviceRegistrationStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalDeviceRegistrationStore.kt\ncom/salesforce/android/smi/database/storage/InternalDeviceRegistrationStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n1#2:97\n*E\n"})
public final class g implements gh0.e {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static DatabaseNotificationToken e;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final a device;

    /* JADX INFO: renamed from: hi0.g$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lhi0/g$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lki0/a;", "device", "Lhi0/g;", "a", "(Landroid/content/Context;Lki0/a;)Lhi0/g;", "Lrh0/n;", "databaseNotificationTokenCache", "Lrh0/n;", "getDatabaseNotificationTokenCache$database_release", "()Lrh0/n;", "b", "(Lrh0/n;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final g a(@NotNull Context context, @NotNull a device) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(device, "device");
            return new g(context, device, null);
        }

        public final void b(@Nullable DatabaseNotificationToken databaseNotificationToken) {
            g.e = databaseNotificationToken;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] a = new int[ki0.e.values().length];
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalDeviceRegistrationStore", f = "InternalDeviceRegistrationStore.kt", i = {}, l = {49}, m = "delete", n = {}, s = {}, v = 1)
    static final class c extends ContinuationImpl {
        /* synthetic */ Object o;
        int q;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return g.this.a(this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalDeviceRegistrationStore", f = "InternalDeviceRegistrationStore.kt", i = {}, l = {79, 81}, m = "forceRead", n = {}, s = {}, v = 1)
    static final class d extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        int r;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return g.this.l(this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalDeviceRegistrationStore", f = "InternalDeviceRegistrationStore.kt", i = {}, l = {35}, m = "read", n = {}, s = {}, v = 1)
    static final class e extends ContinuationImpl {
        /* synthetic */ Object o;
        int q;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return g.this.b(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalDeviceRegistrationStore", f = "InternalDeviceRegistrationStore.kt", i = {}, l = {37}, m = "readUnregistered", n = {}, s = {}, v = 1)
    static final class f extends ContinuationImpl {
        /* synthetic */ Object o;
        int q;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return g.this.f(this);
        }
    }

    /* JADX INFO: renamed from: hi0.g$g, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalDeviceRegistrationStore", f = "InternalDeviceRegistrationStore.kt", i = {0}, l = {71}, m = "readWithCache", n = {"status"}, s = {"L$0"}, v = 1)
    static final class C0053g extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        int r;

        C0053g(Continuation<? super C0053g> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return g.this.o(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalDeviceRegistrationStore", f = "InternalDeviceRegistrationStore.kt", i = {0}, l = {52, 61}, m = "save", n = {"databaseNotificationToken"}, s = {"L$0"}, v = 1)
    static final class h extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        int r;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return g.this.q(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalDeviceRegistrationStore", f = "InternalDeviceRegistrationStore.kt", i = {0}, l = {65}, m = "saveForce", n = {"databaseNotificationToken"}, s = {"L$0"}, v = 1)
    static final class i extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        int r;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return g.this.r(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalDeviceRegistrationStore", f = "InternalDeviceRegistrationStore.kt", i = {}, l = {45, 46}, m = "updateCapabilityVersion", n = {}, s = {}, v = 1)
    static final class j extends ContinuationImpl {
        /* synthetic */ Object o;
        int q;

        j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return g.this.e(this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalDeviceRegistrationStore", f = "InternalDeviceRegistrationStore.kt", i = {}, l = {40, 41}, m = "updateStatusRegistered", n = {}, s = {}, v = 1)
    static final class k extends ContinuationImpl {
        /* synthetic */ Object o;
        int q;

        k(Continuation<? super k> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return g.this.d(this);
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
    public final Object l(Continuation<? super DatabaseNotificationToken> continuation) {
        d dVar;
        DatabaseNotificationToken databaseNotificationToken;
        String deviceId;
        Object objA;
        String str;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i2 = dVar.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.r = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        d dVar2 = dVar;
        Object objK = dVar2.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dVar2.r;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.throwOnFailure(objK);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str2 = (String) dVar2.o;
                ResultKt.throwOnFailure(objK);
                str = str2;
            }
            databaseNotificationToken = new DatabaseNotificationToken(str, (String) objK, null, null, null, 0L, 60, null);
            e = databaseNotificationToken;
            return databaseNotificationToken;
        }
        ResultKt.throwOnFailure(objK);
        l5 l5VarN = n();
        if (l5VarN == null) {
            databaseNotificationToken = null;
            if (databaseNotificationToken == null) {
                deviceId = this.device.getDeviceId();
                dVar2.o = deviceId;
                dVar2.r = 2;
                objA = gh0.e.b.a(this, null, true, dVar2, 1, null);
                if (objA != coroutine_suspended) {
                    str = deviceId;
                    objK = objA;
                    databaseNotificationToken = new DatabaseNotificationToken(str, (String) objK, null, null, null, 0L, 60, null);
                }
            }
            e = databaseNotificationToken;
            return databaseNotificationToken;
        }
        dVar2.r = 1;
        objK = l5VarN.k(dVar2);
        return coroutine_suspended;
        databaseNotificationToken = (DatabaseNotificationToken) objK;
        if (databaseNotificationToken == null) {
            deviceId = this.device.getDeviceId();
            dVar2.o = deviceId;
            dVar2.r = 2;
            objA = gh0.e.b.a(this, null, true, dVar2, 1, null);
            if (objA != coroutine_suspended) {
                str = deviceId;
                objK = objA;
                databaseNotificationToken = new DatabaseNotificationToken(str, (String) objK, null, null, null, 0L, 60, null);
            }
            return coroutine_suspended;
        }
        e = databaseNotificationToken;
        return databaseNotificationToken;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final CoreDatabase m() {
        return (CoreDatabase) CoreDatabase.INSTANCE.j(this.context);
    }

    private final l5 n() {
        try {
            return m().O();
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
    public final Object o(ki0.e eVar, Continuation<? super DatabaseNotificationToken> continuation) {
        C0053g c0053g;
        DatabaseNotificationToken databaseNotificationToken;
        int i2;
        if (continuation instanceof C0053g) {
            c0053g = (C0053g) continuation;
            int i3 = c0053g.r;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0053g.r = i3 - Integer.MIN_VALUE;
            } else {
                c0053g = new C0053g(continuation);
            }
        } else {
            c0053g = new C0053g(continuation);
        }
        Object objL = c0053g.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c0053g.r;
        boolean z = true;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objL);
            databaseNotificationToken = e;
            if (databaseNotificationToken == null) {
                c0053g.o = eVar;
                c0053g.r = 1;
                objL = l(c0053g);
                if (objL == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (eVar == null) {
                i2 = -1;
            } else {
                i2 = b.a[eVar.ordinal()];
            }
            if (i2 != -1) {
                if (Intrinsics.areEqual(databaseNotificationToken.getCapabilitiesVersion(), ki0.g.a.getCapabilitiesVersion()) && databaseNotificationToken.getStatus() != eVar) {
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
        eVar = (ki0.e) c0053g.o;
        ResultKt.throwOnFailure(objL);
        databaseNotificationToken = (DatabaseNotificationToken) objL;
        if (eVar == null) {
            i2 = -1;
        } else {
            i2 = b.a[eVar.ordinal()];
        }
        if (i2 != -1) {
            if (Intrinsics.areEqual(databaseNotificationToken.getCapabilitiesVersion(), ki0.g.a.getCapabilitiesVersion())) {
                z = false;
            }
            if (z) {
                return null;
            }
        }
        return databaseNotificationToken;
    }

    static /* synthetic */ Object p(g gVar, ki0.e eVar, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            eVar = null;
        }
        return gVar.o(eVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(DatabaseNotificationToken databaseNotificationToken, Continuation<? super String> continuation) throws Exception {
        h hVar;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i2 = hVar.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hVar.r = i2 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object objL = hVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = hVar.r;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objL);
            hVar.o = databaseNotificationToken;
            hVar.r = 1;
            objL = l(hVar);
            if (objL != coroutine_suspended) {
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objL);
            return objL;
        }
        databaseNotificationToken = (DatabaseNotificationToken) hVar.o;
        ResultKt.throwOnFailure(objL);
        DatabaseNotificationToken databaseNotificationToken2 = (DatabaseNotificationToken) objL;
        if (Intrinsics.areEqual(databaseNotificationToken2.getDeviceToken(), databaseNotificationToken.getDeviceToken()) && Intrinsics.areEqual(databaseNotificationToken2.getDeviceId(), databaseNotificationToken.getDeviceId())) {
            return databaseNotificationToken.getDeviceToken();
        }
        hVar.o = null;
        hVar.r = 2;
        Object objR = r(databaseNotificationToken, hVar);
        return objR == coroutine_suspended ? coroutine_suspended : objR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(DatabaseNotificationToken databaseNotificationToken, Continuation<? super String> continuation) throws Exception {
        i iVar;
        Long l;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i2 = iVar.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iVar.r = i2 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        } else {
            iVar = new i(continuation);
        }
        Object objE = iVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = iVar.r;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objE);
            l5 l5VarN = n();
            if (l5VarN != null) {
                iVar.o = databaseNotificationToken;
                iVar.r = 1;
                objE = l5VarN.e(databaseNotificationToken, iVar);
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
        databaseNotificationToken = (DatabaseNotificationToken) iVar.o;
        ResultKt.throwOnFailure(objE);
        l = (Long) objE;
        if (l != null) {
            throw new Exception("Unknown error occurred saving FCM token");
        }
        String deviceToken2 = databaseNotificationToken.getDeviceToken();
        e = databaseNotificationToken;
        return deviceToken2;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // gh0.e
    @Nullable
    public Object a(@NotNull Continuation<? super Integer> continuation) {
        c cVar;
        Integer num;
        int iIntValue;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i2 = cVar.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.q = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objJ = cVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cVar.q;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objJ);
            l5 l5VarN = n();
            if (l5VarN != null) {
                cVar.q = 1;
                objJ = l5VarN.j(cVar);
                if (objJ == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                num = null;
            }
            e = null;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            return Boxing.boxInt(iIntValue);
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objJ);
        num = (Integer) objJ;
        e = null;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        return Boxing.boxInt(iIntValue);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // gh0.e
    @Nullable
    public Object b(@NotNull String str, @NotNull Continuation<? super String> continuation) {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i2 = eVar.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eVar.q = i2 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objP = eVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = eVar.q;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objP);
            eVar.q = 1;
            objP = p(this, null, eVar, 1, null);
            if (objP == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objP);
        }
        DatabaseNotificationToken databaseNotificationToken = (DatabaseNotificationToken) objP;
        if (databaseNotificationToken != null) {
            return databaseNotificationToken.getDeviceToken();
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // gh0.e
    @Nullable
    public Object c(@NotNull String str, boolean z, @NotNull Continuation<? super String> continuation) throws Exception {
        DatabaseNotificationToken databaseNotificationToken = new DatabaseNotificationToken(this.device.getDeviceId(), str, null, null, null, 0L, 60, null);
        if (z) {
            Object objR = r(databaseNotificationToken, continuation);
            return objR == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objR : (String) objR;
        }
        if (z) {
            throw new NoWhenBranchMatchedException();
        }
        Object objQ = q(databaseNotificationToken, continuation);
        return objQ == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objQ : (String) objQ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        if (r6 == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0054, code lost:
    
        if (r6 == r1) goto L24;
     */
    @Override // gh0.e
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object d(@NotNull Continuation<? super String> continuation) {
        k kVar;
        if (continuation instanceof k) {
            kVar = (k) continuation;
            int i2 = kVar.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kVar.q = i2 - Integer.MIN_VALUE;
            } else {
                kVar = new k(continuation);
            }
        } else {
            kVar = new k(continuation);
        }
        Object objM = kVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = kVar.q;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.throwOnFailure(objM);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objM);
            }
            return ((DatabaseNotificationToken) objM).getDeviceToken();
        }
        ResultKt.throwOnFailure(objM);
        l5 l5VarN = n();
        if (l5VarN != null) {
            ki0.e eVar = ki0.e.Registered;
            kVar.q = 1;
            objM = l5VarN.m(eVar, kVar);
        } else {
            kVar.q = 2;
            objM = l(kVar);
        }
        return coroutine_suspended;
        kVar.q = 2;
        objM = l(kVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        if (r6 == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0058, code lost:
    
        if (r6 == r1) goto L24;
     */
    @Override // gh0.e
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object e(@NotNull Continuation<? super String> continuation) {
        j jVar;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i2 = jVar.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jVar.q = i2 - Integer.MIN_VALUE;
            } else {
                jVar = new j(continuation);
            }
        } else {
            jVar = new j(continuation);
        }
        Object objL = jVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = jVar.q;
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
        l5 l5VarN = n();
        if (l5VarN != null) {
            String capabilitiesVersion = ki0.g.a.getCapabilitiesVersion();
            jVar.q = 1;
            objL = l5VarN.l(capabilitiesVersion, jVar);
        } else {
            jVar.q = 2;
            objL = l(jVar);
        }
        return coroutine_suspended;
        jVar.q = 2;
        objL = l(jVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // gh0.e
    @Nullable
    public Object f(@NotNull Continuation<? super String> continuation) {
        f fVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i2 = fVar.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fVar.q = i2 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object objO = fVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = fVar.q;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objO);
            ki0.e eVar = ki0.e.Unregistered;
            fVar.q = 1;
            objO = o(eVar, fVar);
            if (objO == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objO);
        }
        DatabaseNotificationToken databaseNotificationToken = (DatabaseNotificationToken) objO;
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
