package p311xa;

import android.content.Context;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentMethodEnum;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: PhotoPaymentMethodEnumExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u0015\u0010\t\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "Landroid/content/Context;", "context", "", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;Landroid/content/Context;)Ljava/lang/String;", "", "b", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;)Z", "needsCheckTotalAmountLimit", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class J0 {

    /* JADX INFO: compiled from: PhotoPaymentMethodEnumExt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60569a;

        static {
            int[] iArr = new int[PhotoPaymentMethodEnum.values().length];
            try {
                iArr[PhotoPaymentMethodEnum.APPLE_IN_APP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.DOCOMO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.AU.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.SOFTBANK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.CVS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.ATM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.YAMATO_DEFERRED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.GOOGLE_PLAY_BILLING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f60569a = iArr;
        }
    }

    public static final String a(PhotoPaymentMethodEnum photoPaymentMethodEnum, Context context) {
        C4448t.f(photoPaymentMethodEnum, "<this>");
        C4448t.f(context, "context");
        switch (a.f60569a[photoPaymentMethodEnum.ordinal()]) {
            case 1:
                return null;
            case 2:
                return context.getString(R$string.label_credit_card);
            case 3:
                return context.getString(R$string.label_carrier_clearing_docomo);
            case 4:
                return context.getString(R$string.label_carrier_clearing_au);
            case 5:
                return context.getString(R$string.label_carrier_clearing_softbank);
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return context.getString(R$string.label_convenience_store_prepaid);
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                return context.getString(R$string.label_atm_payment);
            case e.BYTES_FIELD_NUMBER /* 8 */:
                return context.getString(R$string.label_kuroneko_convenience_store_postpay);
            case 9:
                return context.getString(R$string.label_app_internal_paying);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final boolean b(PhotoPaymentMethodEnum photoPaymentMethodEnum) {
        C4448t.f(photoPaymentMethodEnum, "<this>");
        return photoPaymentMethodEnum != PhotoPaymentMethodEnum.YAMATO_DEFERRED;
    }
}
