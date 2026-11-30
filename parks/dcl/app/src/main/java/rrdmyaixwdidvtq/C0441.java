package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.inmobile.InMobileException;
import com.inmobile.InMobileFailedException;
import com.inmobile.MLScoring;
import com.inmobile.MLScoringLog;
import com.inmobile.MLScoringResults;
import com.inmobile.MMEConstants;
import com.inmobile.MMEUtilities;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.workgroup.packet.RoomTransfer;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.μμϑϑϑμϑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006¨\u0006\n"}, d2 = {"Lcom/inmobile/sse/datacollection/core/MLDataProvider;", "", "()V", "getEventType", "", AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, "Lcom/inmobile/MMEConstants$MLEventType;", "getMLScoringLog", "Lcom/inmobile/MLScoringLog;", "mlEventType", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0441 {

    /* JADX INFO: renamed from: й0439й04390439й0439, reason: contains not printable characters */
    public static final C0441 f34220439043904390439;

    /* JADX INFO: renamed from: Ҁ048004800480ҀҀҀ, reason: contains not printable characters */
    public static int f3423048004800480 = 2;

    /* JADX INFO: renamed from: Ҁ0480Ҁ0480ҀҀҀ, reason: contains not printable characters */
    public static int f342404800480 = 69;

    /* JADX INFO: renamed from: ҀҀ04800480ҀҀҀ, reason: contains not printable characters */
    public static int f342504800480 = 1;

    /* JADX INFO: renamed from: ҀҀҀҀ0480ҀҀ, reason: contains not printable characters */
    public static int f34260480;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.μμϑϑϑμϑ$μϑϑϑϑμϑ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class C0442 {

        /* JADX INFO: renamed from: йй043904390439й0439, reason: contains not printable characters */
        public static final /* synthetic */ int[] f34270439043904390439;

        /* JADX INFO: renamed from: Ҁ04800480Ҁ0480ҀҀ, reason: contains not printable characters */
        public static int f3428048004800480 = 0;

        /* JADX INFO: renamed from: Ҁ0480Ҁ04800480ҀҀ, reason: contains not printable characters */
        public static int f3429048004800480 = 2;

        /* JADX INFO: renamed from: ҀҀ0480Ҁ0480ҀҀ, reason: contains not printable characters */
        public static int f343004800480 = 68;

        /* JADX INFO: renamed from: ҀҀҀ04800480ҀҀ, reason: contains not printable characters */
        public static int f343104800480 = 1;

        static {
            int[] iArr = new int[MMEConstants.MLEventType.valuesCustom().length];
            try {
                iArr[MMEConstants.MLEventType.ACCOUNT_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MMEConstants.MLEventType.ACCOUNT_UPDATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MMEConstants.MLEventType.CHARGEBACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MMEConstants.MLEventType.GIFT_CARD_BALANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MMEConstants.MLEventType.LISTING_CREATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MMEConstants.MLEventType.LISTING_UPDATE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[MMEConstants.MLEventType.LOGIN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                int iOrdinal = MMEConstants.MLEventType.LOGOUT.ordinal();
                int i = f343004800480;
                if ((i * (f343104800480 + i)) % f3429048004800480 != 0) {
                    f343004800480 = 76;
                    f3428048004800480 = m9994048004800480();
                }
                iArr[iOrdinal] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[MMEConstants.MLEventType.PASSWORD_FORGOT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[MMEConstants.MLEventType.PASSWORD_UPDATE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[MMEConstants.MLEventType.PAYMENT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[MMEConstants.MLEventType.TRANSFER.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[MMEConstants.MLEventType.USERNAME_FORGOT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[MMEConstants.MLEventType.VERIFICATION.ordinal()] = 14;
                int i2 = f343004800480;
                if (((f343104800480 + i2) * i2) % f3429048004800480 != f3428048004800480) {
                    f343004800480 = 90;
                    f3428048004800480 = 48;
                }
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[MMEConstants.MLEventType.WITHDRAWAL.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            f34270439043904390439 = iArr;
        }

        /* JADX INFO: renamed from: ҀҀ048004800480ҀҀ, reason: contains not printable characters */
        public static int m9994048004800480() {
            return 18;
        }
    }

    static {
        int i = f342404800480;
        if ((i * (f342504800480 + i)) % f3423048004800480 != 0) {
            f342404800480 = m999204800480();
            f34260480 = m999204800480();
        }
        f34220439043904390439 = new C0441();
        int i2 = f342404800480;
        if (((f342504800480 + i2) * i2) % f3423048004800480 != f34260480) {
            f342404800480 = m999204800480();
            f34260480 = 88;
        }
    }

    private C0441() {
    }

    /* JADX INFO: renamed from: Х0425ХХ04250425Х, reason: contains not printable characters */
    private final String m9991042504250425(MMEConstants.MLEventType mLEventType) {
        switch (C0442.f34270439043904390439[mLEventType.ordinal()]) {
            case 1:
                return "accountCreate";
            case 2:
                return "accountUpdate";
            case 3:
                return "chargeback";
            case 4:
                return "giftCardBalance";
            case 5:
                return "listingCreate";
            case 6:
                return "listingUpdate";
            case 7:
                return "login";
            case 8:
                return AnalyticsConstants.LOG_OUT;
            case 9:
                return "passwordForgot";
            case 10:
                return "passwordUpdate";
            case 11:
                return "payment";
            case 12:
                return RoomTransfer.ELEMENT_NAME;
            case 13:
                return "usernameForgot";
            case 14:
                return "verification";
            case 15:
                return "withdrawal";
            default:
                NoWhenBranchMatchedException noWhenBranchMatchedException = new NoWhenBranchMatchedException();
                int i = f342404800480;
                int i2 = f342504800480;
                int i3 = f3423048004800480;
                if (((i + i2) * i) % i3 == 0) {
                    throw noWhenBranchMatchedException;
                }
                if (((i2 + i) * i) % i3 != f34260480) {
                    f342404800480 = m999204800480();
                    f34260480 = 65;
                }
                f342404800480 = m999204800480();
                f34260480 = m999204800480();
                throw noWhenBranchMatchedException;
        }
    }

    /* JADX INFO: renamed from: Ҁ0480ҀҀ0480ҀҀ, reason: contains not printable characters */
    public static int m999204800480() {
        return 57;
    }

    /* JADX INFO: renamed from: ХХ0425Х04250425Х, reason: contains not printable characters */
    public final MLScoringLog m9993042504250425(MMEConstants.MLEventType mlEventType) throws InMobileException {
        Intrinsics.checkNotNullParameter(mlEventType, "mlEventType");
        try {
            String formattedDateTime$sse_stNormalRelease = MMEUtilities.INSTANCE.getFormattedDateTime$sse_stNormalRelease(System.currentTimeMillis());
            String strM9991042504250425 = m9991042504250425(mlEventType);
            int i = f342404800480;
            if ((i * (f342504800480 + i)) % f3423048004800480 != 0) {
                f342404800480 = 69;
                f342504800480 = 0;
            }
            MLScoringLog mLScoringLog = new MLScoringLog("type", new MLScoring(CollectionsKt.listOf((Object[]) new MLScoringResults[]{new MLScoringResults(formattedDateTime$sse_stNormalRelease, "prediction_value", 50, 1, "1.0", strM9991042504250425, null), new MLScoringResults(formattedDateTime$sse_stNormalRelease, "prediction_value", 125, 2, "model_version", strM9991042504250425, "Failed to get model"), new MLScoringResults(formattedDateTime$sse_stNormalRelease, "prediction_value", 150, 3, "model_version", strM9991042504250425, "Unable to execute model, out of memory.")})));
            int i2 = f342404800480;
            if (((f342504800480 + i2) * i2) % f3423048004800480 != f34260480) {
                f342404800480 = m999204800480();
                f34260480 = m999204800480();
            }
            return mLScoringLog;
        } catch (Exception unused) {
            throw new InMobileFailedException(MMEConstants.MISSING_MODEL_SIGNATURES, "Local model signature file(s) are corrupt");
        }
    }
}
