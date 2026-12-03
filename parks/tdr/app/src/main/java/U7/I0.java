package U7;

import android.content.Context;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentMethodEnum;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: PhotoPaymentMethodEnumExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u0015\u0010\t\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "Landroid/content/Context;", "context", "", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;Landroid/content/Context;)Ljava/lang/String;", "", "b", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;)Z", "needsCheckTotalAmountLimit", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class I0 {

    /* JADX INFO: compiled from: PhotoPaymentMethodEnumExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PhotoPaymentMethodEnum.values().length];
            try {
                iArr[PhotoPaymentMethodEnum.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.e.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.f.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.i.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.j.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            a = iArr;
        }
    }

    public static final String a(PhotoPaymentMethodEnum photoPaymentMethodEnum, Context context) {
        C1346t.f(photoPaymentMethodEnum, "<this>");
        C1346t.f(context, "context");
        switch (a.a[photoPaymentMethodEnum.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                return null;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                return context.getString(R.string.label_credit_card);
            case 3:
                return context.getString(R.string.label_carrier_clearing_docomo);
            case 4:
                return context.getString(R.string.label_carrier_clearing_au);
            case 5:
                return context.getString(R.string.label_carrier_clearing_softbank);
            case 6:
                return context.getString(R.string.label_convenience_store_prepaid);
            case 7:
                return context.getString(R.string.label_atm_payment);
            case 8:
                return context.getString(R.string.label_kuroneko_convenience_store_postpay);
            case 9:
                return context.getString(R.string.label_app_internal_paying);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final boolean b(PhotoPaymentMethodEnum photoPaymentMethodEnum) {
        C1346t.f(photoPaymentMethodEnum, "<this>");
        return photoPaymentMethodEnum != PhotoPaymentMethodEnum.i;
    }
}
