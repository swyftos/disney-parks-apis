package rrdmyaixwdidvtq;

import com.inmobile.sse.models.ServerKeys;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.bookmarks.Bookmarks;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψξξξξψ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/inmobile/sse/core/MigrationManager;", "", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", Bookmarks.ELEMENT, "Lcom/inmobile/sse/serialization/JsonSerializationService;", "serializationService", "<init>", "(Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;Lcom/inmobile/sse/serialization/JsonSerializationService;)V", "", "existingVer", "", "runUpgrade", "(I)V", "upgradeIfNecessary", "()V", "Lcom/inmobile/sse/core/storage/StorageContainer;", "clearBox", "Lcom/inmobile/sse/core/storage/StorageContainer;", "greyBox", "Lcom/inmobile/sse/serialization/JsonSerializationService;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0576 {

    /* JADX INFO: renamed from: РРРР04200420Р, reason: contains not printable characters */
    private static final C0577 f404504200420;

    /* JADX INFO: renamed from: ж04360436ж0436ж0436, reason: contains not printable characters */
    public static int f40460436043604360436 = 1;

    /* JADX INFO: renamed from: ж0436жж0436ж0436, reason: contains not printable characters */
    public static int f4047043604360436 = 5;

    /* JADX INFO: renamed from: жж043604360436ж0436, reason: contains not printable characters */
    public static int f40480436043604360436 = 2;

    /* JADX INFO: renamed from: жж0436ж0436ж0436, reason: contains not printable characters */
    public static int f4049043604360436;

    /* JADX INFO: renamed from: Р04200420Р04200420Р, reason: contains not printable characters */
    private final InterfaceC0541 f40500420042004200420;

    /* JADX INFO: renamed from: Р0420РР04200420Р, reason: contains not printable characters */
    private final C0720 f4051042004200420;

    /* JADX INFO: renamed from: РР0420Р04200420Р, reason: contains not printable characters */
    private final InterfaceC0541 f4052042004200420;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψξξξξψ$ψξξξξξψ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/inmobile/sse/core/MigrationManager$Companion;", "", "()V", "greyBoxKeySchemaVersion", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public private static final class C0577 {
        private C0577() {
        }

        public /* synthetic */ C0577(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        C0577 c0577 = new C0577(null);
        int i = f4047043604360436;
        if ((i * (f40460436043604360436 + i)) % m10573043604360436() != 0) {
            f4047043604360436 = m105720436043604360436();
            f4049043604360436 = m105720436043604360436();
        }
        f404504200420 = c0577;
        int i2 = f4047043604360436;
        if ((i2 * (f40460436043604360436 + i2)) % f40480436043604360436 != 0) {
            f4047043604360436 = 51;
            f4049043604360436 = m105720436043604360436();
        }
    }

    public C0576(C0536 storage, C0720 serializationService) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(serializationService, "serializationService");
        this.f4051042004200420 = serializationService;
        this.f4052042004200420 = C0513.m10281046704670467(storage);
        this.f40500420042004200420 = C0513.m102790467046704670467(storage);
    }

    /* JADX INFO: renamed from: ЩЩ042904290429ЩЩ, reason: contains not printable characters */
    private final void m10570042904290429(int i) {
        Object objM7411constructorimpl;
        if (i < 1) {
            try {
                Result.Companion companion = Result.INSTANCE;
                String strMo1029204670467 = this.f4052042004200420.mo1029204670467("Q@843cU");
                Intrinsics.checkNotNull(strMo1029204670467);
                ServerKeys serverKeys = (ServerKeys) this.f4051042004200420.m11331042404240424(strMo1029204670467, ServerKeys.class);
                String strMo1029204670468 = this.f4052042004200420.mo1029204670467("K9M4b(q");
                Intrinsics.checkNotNull(strMo1029204670468);
                objM7411constructorimpl = Result.m7411constructorimpl(new C0570(strMo1029204670468, C0709.m11267047F047F047F(serverKeys.getEncryptionPubKey()), C0709.m11267047F047F047F(serverKeys.getEncryptionPubKey()), this.f4052042004200420.mo1029204670467("L0D4^32"), this.f40500420042004200420.mo1029204670467("a_advertId")));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m7418isSuccessimpl(objM7411constructorimpl)) {
                C0570 c0570 = (C0570) objM7411constructorimpl;
                int i2 = f4047043604360436;
                if (((f40460436043604360436 + i2) * i2) % f40480436043604360436 != f4049043604360436) {
                    f4047043604360436 = 14;
                    f4049043604360436 = m105720436043604360436();
                }
                C0513.m1027804670467046704670467(this.f40500420042004200420, "s_initParams", c0570, C0570.f4015044A044A044A.m1055104070407());
            }
            if (this.f40500420042004200420.mo1029104670467("a_registeredState")) {
                if (Intrinsics.areEqual(this.f40500420042004200420.mo1043704670467("a_registeredState"), Boolean.TRUE)) {
                    this.f40500420042004200420.mo10436046704670467("b_registeredState", true);
                    this.f40500420042004200420.mo10436046704670467("b_instructionSetReceived", true);
                }
                this.f40500420042004200420.mo1029304670467("a_registeredState");
            }
            this.f4052042004200420.mo1029304670467("L0D4^32");
            this.f4052042004200420.mo1029304670467("K9M4b(q");
            this.f4052042004200420.mo1029304670467("Q@843cU");
            int i3 = f4047043604360436;
            if (((f40460436043604360436 + i3) * i3) % f40480436043604360436 != f4049043604360436) {
                f4047043604360436 = m105720436043604360436();
                f4049043604360436 = m105720436043604360436();
                int i4 = f4047043604360436;
                if ((i4 * (f40460436043604360436 + i4)) % m10573043604360436() != 0) {
                    f4047043604360436 = 20;
                    f4049043604360436 = 4;
                }
            }
            this.f40500420042004200420.mo1029304670467("a_advertId");
            this.f4052042004200420.mo1029304670467("a_publicSDKToServerKey");
            this.f4052042004200420.mo1029304670467("a_publicVerificationKey");
        }
    }

    /* JADX INFO: renamed from: ж0436043604360436ж0436, reason: contains not printable characters */
    public static int m1057104360436043604360436() {
        return 1;
    }

    /* JADX INFO: renamed from: ж0436ж04360436ж0436, reason: contains not printable characters */
    public static int m105720436043604360436() {
        return 74;
    }

    /* JADX INFO: renamed from: жжж04360436ж0436, reason: contains not printable characters */
    public static int m10573043604360436() {
        return 2;
    }

    /* JADX INFO: renamed from: Щ0429042904290429ЩЩ, reason: contains not printable characters */
    public final void m105740429042904290429() {
        int iIntValue;
        Integer numMo10435046704670467 = this.f40500420042004200420.mo10435046704670467("i_schema");
        if (numMo10435046704670467 != null) {
            int i = f4047043604360436;
            if (((f40460436043604360436 + i) * i) % m10573043604360436() != f4049043604360436) {
                f4047043604360436 = m105720436043604360436();
                f4049043604360436 = m105720436043604360436();
            }
            iIntValue = numMo10435046704670467.intValue();
        } else {
            iIntValue = 0;
        }
        int i2 = f4047043604360436;
        if ((i2 * (m1057104360436043604360436() + i2)) % m10573043604360436() != 0) {
            f4047043604360436 = m105720436043604360436();
            f4049043604360436 = 92;
        }
        if (iIntValue != 1) {
            m10570042904290429(iIntValue);
            int i3 = f4047043604360436;
            if ((i3 * (f40460436043604360436 + i3)) % f40480436043604360436 != 0) {
                f4047043604360436 = 7;
                f4049043604360436 = m105720436043604360436();
            }
            this.f40500420042004200420.mo104340467046704670467("i_schema", 1);
        }
    }
}
