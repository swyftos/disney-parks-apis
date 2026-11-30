package p000;

import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.mobilekeys.endpointApi.dto.SetupCommand;
import com.assaabloy.mobilekeys.endpointApi.dto.SetupCommandType;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςήςςήή, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0099 {

    /* JADX INFO: renamed from: ВВ0412В0412В0412, reason: contains not printable characters */
    private final InterfaceC0305 f436041204120412;

    /* JADX INFO: renamed from: В04120412В0412В0412, reason: contains not printable characters */
    private int f4350412041204120412 = 0;

    /* JADX INFO: renamed from: ВВВ04120412В0412, reason: contains not printable characters */
    private int f437041204120412 = 0;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςήςςήή$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: В0412В04120412В0412, reason: contains not printable characters */
        public static final /* synthetic */ int[] f4380412041204120412;

        static {
            int[] iArr = new int[SetupCommandType.values().length];
            f4380412041204120412 = iArr;
            try {
                iArr[SetupCommandType.CDM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4380412041204120412[SetupCommandType.POLL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4380412041204120412[SetupCommandType.PERSONALIZE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4380412041204120412[SetupCommandType.AKE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C0099(InterfaceC0305 interfaceC0305) {
        this.f436041204120412 = interfaceC0305;
    }

    /* JADX INFO: renamed from: Ё04010401ЁЁЁ0401, reason: contains not printable characters */
    private InternalErrorCode m675040104010401(InternalErrorCode internalErrorCode) {
        return internalErrorCode != null ? internalErrorCode : InternalErrorCode.UNKNOWN_ERROR;
    }

    /* JADX INFO: renamed from: Ё040104010401ЁЁ0401, reason: contains not printable characters */
    public void m6760401040104010401(int i, InternalErrorCode internalErrorCode) {
        this.f436041204120412.mo1160047104710471(new C0263(i, m675040104010401(internalErrorCode)));
    }

    /* JADX INFO: renamed from: Ё0401Ё0401ЁЁ0401, reason: contains not printable characters */
    public void m677040104010401(ApiException apiException, int i) {
        this.f436041204120412.mo1160047104710471(new C0257(apiException, Integer.valueOf(i)));
    }

    /* JADX INFO: renamed from: Ё0401ЁЁ0401Ё0401, reason: contains not printable characters */
    public void m678040104010401(SetupCommand setupCommand, InternalErrorCode internalErrorCode, int i) {
        InternalErrorCode internalErrorCodeM675040104010401 = m675040104010401(internalErrorCode);
        int iOrdinal = setupCommand.getCommandType().ordinal();
        if (iOrdinal == 0) {
            this.f436041204120412.mo1160047104710471(new C0233(i, internalErrorCodeM675040104010401));
            return;
        }
        if (iOrdinal == 1) {
            this.f4350412041204120412++;
            return;
        }
        if (iOrdinal == 2) {
            this.f436041204120412.mo1160047104710471(new C0245(i, internalErrorCodeM675040104010401, this.f4350412041204120412));
        } else {
            if (iOrdinal != 3) {
                return;
            }
            InterfaceC0305 interfaceC0305 = this.f436041204120412;
            int i2 = this.f437041204120412 + 1;
            this.f437041204120412 = i2;
            interfaceC0305.mo1160047104710471(new C0270(i, i2, internalErrorCodeM675040104010401));
        }
    }

    /* JADX INFO: renamed from: ЁЁ04010401ЁЁ0401, reason: contains not printable characters */
    public void m679040104010401(int i) {
        this.f436041204120412.mo1160047104710471(new C0263(i));
    }

    /* JADX INFO: renamed from: ЁЁ0401Ё0401Ё0401, reason: contains not printable characters */
    public void m680040104010401(String str) {
        this.f436041204120412.mo116404710471(str);
    }

    /* JADX INFO: renamed from: ЁЁЁ0401ЁЁ0401, reason: contains not printable characters */
    public void m68104010401() {
        this.f436041204120412.mo1160047104710471(new C0297());
    }

    /* JADX INFO: renamed from: ЁЁЁЁ0401Ё0401, reason: contains not printable characters */
    public void m68204010401(SetupCommand setupCommand, int i) {
        int iOrdinal = setupCommand.getCommandType().ordinal();
        if (iOrdinal == 0) {
            this.f436041204120412.mo1160047104710471(new C0233(i));
            return;
        }
        if (iOrdinal == 1) {
            this.f4350412041204120412++;
            return;
        }
        if (iOrdinal == 2) {
            this.f436041204120412.mo1160047104710471(new C0245(i, this.f4350412041204120412));
        } else {
            if (iOrdinal != 3) {
                return;
            }
            InterfaceC0305 interfaceC0305 = this.f436041204120412;
            int i2 = this.f437041204120412 + 1;
            this.f437041204120412 = i2;
            interfaceC0305.mo1160047104710471(new C0270(i, i2));
        }
    }
}
