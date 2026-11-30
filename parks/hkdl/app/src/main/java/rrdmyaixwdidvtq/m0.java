package rrdmyaixwdidvtq;

import com.inmobile.sse.models.ServerKeys;
import gq0.i1;
import gq0.p1;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/inmobile/sse/core/MigrationManager;", "", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "storage", "Lcom/inmobile/sse/serialization/JsonSerializationService;", "serializationService", "<init>", "(Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;Lcom/inmobile/sse/serialization/JsonSerializationService;)V", "", "existingVer", "", "runUpgrade", "(I)V", "upgradeIfNecessary", "()V", "Lcom/inmobile/sse/core/storage/StorageContainer;", "clearBox", "Lcom/inmobile/sse/core/storage/StorageContainer;", "greyBox", "Lcom/inmobile/sse/serialization/JsonSerializationService;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class m0 {
    private static final a d;
    public static int e = 5;
    public static int f = 0;
    public static int g = 1;
    public static int h = 2;
    private final p1 a;
    private final gq0.j0 b;
    private final gq0.j0 c;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/inmobile/sse/core/MigrationManager$Companion;", "", "<init>", "()V", "", "greyBoxKeySchemaVersion", "Ljava/lang/String;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        a aVar = new a(null);
        int i = e;
        if ((i * (g + i)) % e() != 0) {
            e = d();
            f = d();
        }
        d = aVar;
        int i2 = e;
        if ((i2 * (g + i2)) % h != 0) {
            e = 51;
            f = d();
        }
    }

    public m0(gq0.h0 storage, p1 serializationService) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(serializationService, "serializationService");
        this.a = serializationService;
        this.b = gq0.e0.h(storage);
        this.c = gq0.e0.f(storage);
    }

    private final void b(int i) {
        Object objM21constructorimpl;
        if (i < 1) {
            try {
                Result.Companion companion = Result.INSTANCE;
                String strF = this.b.f("Q@843cU");
                Intrinsics.checkNotNull(strF);
                ServerKeys serverKeys = (ServerKeys) this.a.f(strF, ServerKeys.class);
                String strF2 = this.b.f("K9M4b(q");
                Intrinsics.checkNotNull(strF2);
                objM21constructorimpl = Result.m21constructorimpl(new l0(strF2, i1.i(serverKeys.getEncryptionPubKey()), i1.i(serverKeys.getEncryptionPubKey()), this.b.f("L0D4^32"), this.c.f("a_advertId")));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m28isSuccessimpl(objM21constructorimpl)) {
                l0 l0Var = (l0) objM21constructorimpl;
                int i2 = e;
                if (((g + i2) * i2) % h != f) {
                    e = 14;
                    f = d();
                }
                gq0.e0.e(this.c, "s_initParams", l0Var, l0.f.a());
            }
            if (this.c.g("a_registeredState")) {
                if (Intrinsics.areEqual(this.c.b("a_registeredState"), Boolean.TRUE)) {
                    this.c.h("b_registeredState", true);
                    this.c.h("b_instructionSetReceived", true);
                }
                this.c.a("a_registeredState");
            }
            this.b.a("L0D4^32");
            this.b.a("K9M4b(q");
            this.b.a("Q@843cU");
            int i3 = e;
            if (((g + i3) * i3) % h != f) {
                e = d();
                f = d();
                int i4 = e;
                if ((i4 * (g + i4)) % e() != 0) {
                    e = 20;
                    f = 4;
                }
            }
            this.c.a("a_advertId");
            this.b.a("a_publicSDKToServerKey");
            this.b.a("a_publicVerificationKey");
        }
    }

    public static int c() {
        return 1;
    }

    public static int d() {
        return 74;
    }

    public static int e() {
        return 2;
    }

    public final void a() {
        int iIntValue;
        Integer numD = this.c.d("i_schema");
        if (numD != null) {
            int i = e;
            if (((g + i) * i) % e() != f) {
                e = d();
                f = d();
            }
            iIntValue = numD.intValue();
        } else {
            iIntValue = 0;
        }
        int i2 = e;
        if ((i2 * (c() + i2)) % e() != 0) {
            e = d();
            f = 92;
        }
        if (iIntValue != 1) {
            b(iIntValue);
            int i3 = e;
            if ((i3 * (g + i3)) % h != 0) {
                e = 7;
                f = d();
            }
            this.c.c("i_schema", 1);
        }
    }
}
