package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.inmobile.InMobileException;
import com.inmobile.InMobileFailedException;
import com.inmobile.MLScoring;
import com.inmobile.MLScoringLog;
import com.inmobile.MLScoringResults;
import com.inmobile.MMEConstants;
import com.inmobile.MMEUtilities;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.μμϑϑϑμϑ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006¨\u0006\n"}, d2 = {"Lcom/inmobile/sse/datacollection/core/MLDataProvider;", "", "()V", "getEventType", "", "eventType", "Lcom/inmobile/MMEConstants$MLEventType;", "getMLScoringLog", "Lcom/inmobile/MLScoringLog;", "mlEventType", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class C0208 {

    /* JADX INFO: renamed from: й0439й04390439й0439, reason: contains not printable characters */
    public static final C0208 f7590439043904390439;

    /* JADX INFO: renamed from: Ҁ048004800480ҀҀҀ, reason: contains not printable characters */
    public static int f760048004800480 = 2;

    /* JADX INFO: renamed from: Ҁ0480Ҁ0480ҀҀҀ, reason: contains not printable characters */
    public static int f76104800480 = 69;

    /* JADX INFO: renamed from: ҀҀ04800480ҀҀҀ, reason: contains not printable characters */
    public static int f76204800480 = 1;

    /* JADX INFO: renamed from: ҀҀҀҀ0480ҀҀ, reason: contains not printable characters */
    public static int f7630480;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.μμϑϑϑμϑ$μϑϑϑϑμϑ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class C0209 {

        /* JADX INFO: renamed from: йй043904390439й0439, reason: contains not printable characters */
        public static final /* synthetic */ int[] f7640439043904390439;

        /* JADX INFO: renamed from: Ҁ04800480Ҁ0480ҀҀ, reason: contains not printable characters */
        public static int f765048004800480 = 0;

        /* JADX INFO: renamed from: Ҁ0480Ҁ04800480ҀҀ, reason: contains not printable characters */
        public static int f766048004800480 = 2;

        /* JADX INFO: renamed from: ҀҀ0480Ҁ0480ҀҀ, reason: contains not printable characters */
        public static int f76704800480 = 68;

        /* JADX INFO: renamed from: ҀҀҀ04800480ҀҀ, reason: contains not printable characters */
        public static int f76804800480 = 1;

        static {
            int[] iArr = new int[MMEConstants.MLEventType.values().length];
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
                int i = f76704800480;
                if ((i * (f76804800480 + i)) % f766048004800480 != 0) {
                    f76704800480 = 76;
                    f765048004800480 = m2664048004800480();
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
                int i2 = f76704800480;
                if (((f76804800480 + i2) * i2) % f766048004800480 != f765048004800480) {
                    f76704800480 = 90;
                    f765048004800480 = 48;
                }
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[MMEConstants.MLEventType.WITHDRAWAL.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            f7640439043904390439 = iArr;
        }

        /* JADX INFO: renamed from: ҀҀ048004800480ҀҀ, reason: contains not printable characters */
        public static int m2664048004800480() {
            return 18;
        }
    }

    static {
        int i = f76104800480;
        if ((i * (f76204800480 + i)) % f760048004800480 != 0) {
            f76104800480 = m266204800480();
            f7630480 = m266204800480();
        }
        f7590439043904390439 = new C0208();
        int i2 = f76104800480;
        if (((f76204800480 + i2) * i2) % f760048004800480 != f7630480) {
            f76104800480 = m266204800480();
            f7630480 = 88;
        }
    }

    private C0208() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: renamed from: Х0425ХХ04250425Х, reason: contains not printable characters */
    private final String m2661042504250425(MMEConstants.MLEventType mLEventType) throws NoWhenBranchMatchedException {
        switch (C0209.f7640439043904390439[mLEventType.ordinal()]) {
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
                return "transfer";
            case 13:
                return "usernameForgot";
            case 14:
                return "verification";
            case 15:
                return "withdrawal";
            default:
                NoWhenBranchMatchedException noWhenBranchMatchedException = new NoWhenBranchMatchedException();
                int i = f76104800480;
                int i2 = f76204800480;
                int i3 = f760048004800480;
                if (((i + i2) * i) % i3 == 0) {
                    throw noWhenBranchMatchedException;
                }
                if (((i2 + i) * i) % i3 != f7630480) {
                    f76104800480 = m266204800480();
                    f7630480 = 65;
                }
                f76104800480 = m266204800480();
                f7630480 = m266204800480();
                throw noWhenBranchMatchedException;
        }
    }

    /* JADX INFO: renamed from: Ҁ0480ҀҀ0480ҀҀ, reason: contains not printable characters */
    public static int m266204800480() {
        return 57;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: renamed from: ХХ0425Х04250425Х, reason: contains not printable characters */
    public final MLScoringLog m2663042504250425(MMEConstants.MLEventType mLEventType) throws NoWhenBranchMatchedException, InMobileException, InMobileFailedException {
        Intrinsics.checkNotNullParameter(mLEventType, "mlEventType");
        try {
            String formattedDateTime$sse_stNormalRelease = MMEUtilities.INSTANCE.getFormattedDateTime$sse_stNormalRelease(System.currentTimeMillis());
            String strM2661042504250425 = m2661042504250425(mLEventType);
            int i = f76104800480;
            if ((i * (f76204800480 + i)) % f760048004800480 != 0) {
                f76104800480 = 69;
                f76204800480 = 0;
            }
            MLScoringLog mLScoringLog = new MLScoringLog("type", new MLScoring(CollectionsKt.listOf(new MLScoringResults[]{new MLScoringResults(formattedDateTime$sse_stNormalRelease, "prediction_value", 50, 1, "1.0", strM2661042504250425, (String) null), new MLScoringResults(formattedDateTime$sse_stNormalRelease, "prediction_value", 125, 2, "model_version", strM2661042504250425, "Failed to get model"), new MLScoringResults(formattedDateTime$sse_stNormalRelease, "prediction_value", 150, 3, "model_version", strM2661042504250425, "Unable to execute model, out of memory.")})));
            int i2 = f76104800480;
            if (((f76204800480 + i2) * i2) % f760048004800480 != f7630480) {
                f76104800480 = m266204800480();
                f7630480 = m266204800480();
            }
            return mLScoringLog;
        } catch (Exception unused) {
            throw new InMobileFailedException("MISSING_LOCAL_MODEL_SIGNATURES", "Local model signature file(s) are corrupt");
        }
    }
}
