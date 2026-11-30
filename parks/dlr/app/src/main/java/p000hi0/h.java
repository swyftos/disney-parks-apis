package p000hi0;

import android.content.Context;
import com.salesforce.android.smi.database.room.AuthorizationDatabase;
import com.salesforce.android.smi.database.room.CoreDatabase;
import gh0.c;
import gh0.e;
import gh0.f;
import hh0.v1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010JK\u0010\u0019\u001a\u00020\u000e2:\u0010\u0018\u001a6\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0017\u0012\u00150\u0015j\u0002`\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u000e0\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001e\u001a\n \u001b*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010#\u001a\u00020\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010'\u001a\u00020$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010%\u001a\u0004\b\u001c\u0010&¨\u0006("}, d2 = {"Lhi0/h;", "Lgh0/f;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "organizationId", "developerName", "Lgh0/c;", "e", "(Ljava/lang/String;Ljava/lang/String;)Lgh0/c;", "", "clearAuthorization", "", "c", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "message", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "block", "a", "(Lkotlin/jvm/functions/Function2;)V", "kotlin.jvm.PlatformType", "b", "Landroid/content/Context;", "appContext", "Lgh0/a;", "Lgh0/a;", "d", "()Lgh0/a;", "authorizationStore", "Lgh0/e;", "Lgh0/e;", "()Lgh0/e;", "deviceRegistrationStore", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h implements f {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Context appContext;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final gh0.a authorizationStore;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final e deviceRegistrationStore;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.InternalStorage", f = "InternalStorage.kt", i = {0}, l = {31, 34}, m = "clear", n = {"clearAuthorization"}, s = {"Z$0"}, v = 1)
    static final class a extends ContinuationImpl {
        boolean o;
        /* synthetic */ Object p;
        int r;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return h.this.c(false, this);
        }
    }

    public h(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext;
        b.Companion companion = b.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "appContext");
        this.authorizationStore = companion.a(applicationContext);
        g.Companion companion2 = g.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "appContext");
        ki0.a.Companion companion3 = ki0.a.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "appContext");
        this.deviceRegistrationStore = companion2.a(applicationContext, companion3.j(applicationContext));
    }

    @Override // gh0.f
    public void a(@NotNull Function2<? super String, ? super Exception, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        v1.INSTANCE.l(block);
    }

    @Override // gh0.f
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public e getDeviceRegistrationStore() {
        return this.deviceRegistrationStore;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006c, code lost:
    
        if (r6.f(r0) == r1) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // gh0.f
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object c(boolean z, @NotNull Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.r = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.r;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    z = aVar.o;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            CoreDatabase.Companion companion = CoreDatabase.INSTANCE;
            Context context = this.appContext;
            Intrinsics.checkNotNullExpressionValue(context, "appContext");
            CoreDatabase coreDatabase = (CoreDatabase) companion.j(context);
            aVar.o = z;
            aVar.r = 1;
            if (coreDatabase.n(aVar) == coroutine_suspended) {
            }
            return coroutine_suspended;
            if (z) {
                AuthorizationDatabase.Companion companion2 = AuthorizationDatabase.INSTANCE;
                Context context2 = this.appContext;
                Intrinsics.checkNotNullExpressionValue(context2, "appContext");
                AuthorizationDatabase authorizationDatabase = (AuthorizationDatabase) companion2.j(context2);
                aVar.r = 2;
            }
        } catch (Exception e) {
            v1.INSTANCE.i().invoke("Failed to clear database", e);
        }
        return Unit.INSTANCE;
    }

    @Override // gh0.f
    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public gh0.a getAuthorizationStore() {
        return this.authorizationStore;
    }

    @Override // gh0.f
    @NotNull
    public c e(@NotNull String organizationId, @NotNull String developerName) {
        Intrinsics.checkNotNullParameter(organizationId, "organizationId");
        Intrinsics.checkNotNullParameter(developerName, "developerName");
        Context context = this.appContext;
        Intrinsics.checkNotNullExpressionValue(context, "appContext");
        return new e(context, organizationId, developerName);
    }
}
