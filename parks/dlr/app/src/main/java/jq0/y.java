package jq0;

import com.disney.wdpro.opp.dine.common.DinePlanGuestStatus;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderState;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/inmobile/sse/datacollection/core/MLDataProvider;", "", "<init>", "()V", "Lcom/inmobile/MMEConstants$MLEventType;", "eventType", "", "getEventType", "(Lcom/inmobile/MMEConstants$MLEventType;)Ljava/lang/String;", "mlEventType", "Lcom/inmobile/MLScoringLog;", "getMLScoringLog", "(Lcom/inmobile/MMEConstants$MLEventType;)Lcom/inmobile/MLScoringLog;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class y {

    @NotNull
    public static final y a;
    public static int b = 69;
    public static int c = 1;
    public static int d = 2;
    public static int e;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static int b = 68;
        public static int c = 0;
        public static int d = 1;
        public static int e = 2;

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
                int i = b;
                if ((i * (d + i)) % e != 0) {
                    b = 76;
                    c = a();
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
                int i2 = b;
                if (((d + i2) * i2) % e != c) {
                    b = 90;
                    c = 48;
                }
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[MMEConstants.MLEventType.WITHDRAWAL.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            a = iArr;
        }

        public static int a() {
            return 18;
        }
    }

    static {
        int i = b;
        if ((i * (c + i)) % d != 0) {
            b = c();
            e = c();
        }
        a = new y();
        int i2 = b;
        if (((c + i2) * i2) % d != e) {
            b = c();
            e = 88;
        }
    }

    private y() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String a(MMEConstants.MLEventType mLEventType) throws NoWhenBranchMatchedException {
        switch (a.a[mLEventType.ordinal()]) {
            case 1:
                return "accountCreate";
            case 2:
                return "accountUpdate";
            case 3:
                return "chargeback";
            case 4:
                return "giftCardBalance";
            case DinePlanGuestStatus.MULTIPLE_RESERVATIONS /* 5 */:
                return "listingCreate";
            case OppOrderState.CANCELLED /* 6 */:
                return "listingUpdate";
            case OppOrderState.REFUNDED /* 7 */:
                return "login";
            case 8:
                return "logout";
            case OppOrderState.REFUND_FAILED /* 9 */:
                return "passwordForgot";
            case OppOrderState.SETTLEMENT_FAILED /* 10 */:
                return "passwordUpdate";
            case OppOrderState.NOT_COLLECTED /* 11 */:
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
                int i = b;
                int i2 = c;
                int i3 = d;
                if (((i + i2) * i) % i3 == 0) {
                    throw noWhenBranchMatchedException;
                }
                if (((i2 + i) * i) % i3 != e) {
                    b = c();
                    e = 65;
                }
                b = c();
                e = c();
                throw noWhenBranchMatchedException;
        }
    }

    public static int c() {
        return 57;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final MLScoringLog b(@NotNull MMEConstants.MLEventType mLEventType) throws NoWhenBranchMatchedException, InMobileException, InMobileFailedException {
        Intrinsics.checkNotNullParameter(mLEventType, "mlEventType");
        try {
            String formattedDateTime$sse_stNormalRelease = MMEUtilities.INSTANCE.getFormattedDateTime$sse_stNormalRelease(System.currentTimeMillis());
            String strA = a(mLEventType);
            int i = b;
            if ((i * (c + i)) % d != 0) {
                b = 69;
                c = 0;
            }
            MLScoringLog mLScoringLog = new MLScoringLog(ServicesConstants.TYPE, new MLScoring(CollectionsKt.listOf(new MLScoringResults[]{new MLScoringResults(formattedDateTime$sse_stNormalRelease, "prediction_value", 50, 1, "1.0", strA, (String) null), new MLScoringResults(formattedDateTime$sse_stNormalRelease, "prediction_value", 125, 2, "model_version", strA, "Failed to get model"), new MLScoringResults(formattedDateTime$sse_stNormalRelease, "prediction_value", 150, 3, "model_version", strA, "Unable to execute model, out of memory.")})));
            int i2 = b;
            if (((c + i2) * i2) % d != e) {
                b = c();
                e = c();
            }
            return mLScoringLog;
        } catch (Exception unused) {
            throw new InMobileFailedException("MISSING_LOCAL_MODEL_SIGNATURES", "Local model signature file(s) are corrupt");
        }
    }
}
