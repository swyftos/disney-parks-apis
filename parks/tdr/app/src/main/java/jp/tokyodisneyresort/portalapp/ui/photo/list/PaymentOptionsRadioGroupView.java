package jp.tokyodisneyresort.portalapp.ui.photo.list;

import Ka.l;
import O7.U;
import U7.C1938o;
import U7.d1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentMethodEnum;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PaymentOptionsRadioGroupView;
import jp.tokyodisneyresort.portalapp.utils.X;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.r2;

/* JADX INFO: compiled from: PaymentOptionsRadioGroupView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u000b2\u00020\u0001:\u0001\u0017B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R6\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR6\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR.\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R.\u00101\u001a\u0004\u0018\u00010*2\b\u0010\u0016\u001a\u0004\u0018\u00010*8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R.\u00109\u001a\u0004\u0018\u0001022\b\u0010\u0016\u001a\u0004\u0018\u0001028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R.\u0010@\u001a\u0004\u0018\u00010:2\b\u0010\u0016\u001a\u0004\u0018\u00010:8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010ER\u0013\u0010H\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006I"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/list/PaymentOptionsRadioGroupView;", "Landroid/widget/RadioGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "id", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "i", "(I)Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "Lza/G;", "h", "()V", "paymentMethod", "", "notifyCallback", "f", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;Z)V", "Lkotlin/Function0;", "value", "a", "LKa/a;", "getOnClickCardChange", "()LKa/a;", "setOnClickCardChange", "(LKa/a;)V", "onClickCardChange", "b", "getOnClickConvenienceStoreChange", "setOnClickConvenienceStoreChange", "onClickConvenienceStoreChange", "Lkotlin/Function1;", "c", "LKa/l;", "getOnSelectPaymentMethod", "()LKa/l;", "setOnSelectPaymentMethod", "(LKa/l;)V", "onSelectPaymentMethod", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "d", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "getCreditCardInfo", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "setCreditCardInfo", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;)V", "creditCardInfo", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;", "e", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;", "getConvenienceStore", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;", "setConvenienceStore", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;)V", "convenienceStore", "LO7/U;", "LO7/U;", "getPhotoCategory", "()LO7/U;", "setPhotoCategory", "(LO7/U;)V", "photoCategory", "Lx7/r2;", "g", "Lx7/r2;", "binding", "Z", "getCheckedPaymentMethod", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "checkedPaymentMethod", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PaymentOptionsRadioGroupView extends RadioGroup {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Ka.a<G> onClickCardChange;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Ka.a<G> onClickConvenienceStoreChange;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private l<? super PhotoPaymentMethodEnum, G> onSelectPaymentMethod;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private CreditCardResponse creditCardInfo;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private PhotoPaymentConvenienceStore convenienceStore;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private U photoCategory;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final r2 binding;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean notifyCallback;

    /* JADX INFO: compiled from: PaymentOptionsRadioGroupView.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PhotoPaymentMethodEnum.values().length];
            try {
                iArr[PhotoPaymentMethodEnum.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.j.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentOptionsRadioGroupView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1346t.f(context, "context");
        this.onClickCardChange = new Ka.a() { // from class: S9.C
            @Override // Ka.a
            public final Object invoke() {
                return PaymentOptionsRadioGroupView.j();
            }
        };
        this.onClickConvenienceStoreChange = new Ka.a() { // from class: S9.D
            @Override // Ka.a
            public final Object invoke() {
                return PaymentOptionsRadioGroupView.k();
            }
        };
        this.onSelectPaymentMethod = new l() { // from class: S9.E
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PaymentOptionsRadioGroupView.l((PhotoPaymentMethodEnum) obj);
            }
        };
        this.notifyCallback = true;
        this.binding = f.e(LayoutInflater.from(context), R.layout.custom_payment_options, this, true);
        setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: S9.F
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i) {
                PaymentOptionsRadioGroupView.e(this.a, radioGroup, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(PaymentOptionsRadioGroupView paymentOptionsRadioGroupView, RadioGroup radioGroup, int i) {
        C1346t.f(radioGroup, "<unused var>");
        PhotoPaymentMethodEnum photoPaymentMethodEnumI = paymentOptionsRadioGroupView.i(i);
        if (photoPaymentMethodEnumI == null || !paymentOptionsRadioGroupView.notifyCallback) {
            return;
        }
        paymentOptionsRadioGroupView.onSelectPaymentMethod.invoke(photoPaymentMethodEnumI);
    }

    public static /* synthetic */ void g(PaymentOptionsRadioGroupView paymentOptionsRadioGroupView, PhotoPaymentMethodEnum photoPaymentMethodEnum, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        paymentOptionsRadioGroupView.f(photoPaymentMethodEnum, z);
    }

    private final PhotoPaymentMethodEnum i(int id) {
        if (id == R.id.credit_card) {
            return PhotoPaymentMethodEnum.c;
        }
        if (id == R.id.carrier_clearing_docomo) {
            return PhotoPaymentMethodEnum.d;
        }
        if (id == R.id.carrier_clearing_au) {
            return PhotoPaymentMethodEnum.e;
        }
        if (id == R.id.carrier_clearing_softbank) {
            return PhotoPaymentMethodEnum.f;
        }
        if (id == R.id.convenience_store_prepaid) {
            return PhotoPaymentMethodEnum.g;
        }
        if (id == R.id.atm_payment) {
            return PhotoPaymentMethodEnum.h;
        }
        if (id == R.id.google_payment) {
            return PhotoPaymentMethodEnum.j;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l(PhotoPaymentMethodEnum it) {
        C1346t.f(it, "it");
        return G.a;
    }

    public final void f(PhotoPaymentMethodEnum paymentMethod, boolean notifyCallback) {
        this.notifyCallback = notifyCallback;
        int i = -1;
        switch (paymentMethod == null ? -1 : b.a[paymentMethod.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                i = R.id.credit_card;
                break;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                i = R.id.carrier_clearing_docomo;
                break;
            case 3:
                i = R.id.carrier_clearing_au;
                break;
            case 4:
                i = R.id.carrier_clearing_softbank;
                break;
            case 5:
                i = R.id.convenience_store_prepaid;
                break;
            case 6:
                i = R.id.atm_payment;
                break;
            case 7:
                i = R.id.google_payment;
                break;
        }
        check(i);
        this.notifyCallback = true;
    }

    public final PhotoPaymentMethodEnum getCheckedPaymentMethod() {
        return i(getCheckedRadioButtonId());
    }

    public final PhotoPaymentConvenienceStore getConvenienceStore() {
        return this.convenienceStore;
    }

    public final CreditCardResponse getCreditCardInfo() {
        return this.creditCardInfo;
    }

    public final Ka.a<G> getOnClickCardChange() {
        return this.onClickCardChange;
    }

    public final Ka.a<G> getOnClickConvenienceStoreChange() {
        return this.onClickConvenienceStoreChange;
    }

    public final l<PhotoPaymentMethodEnum, G> getOnSelectPaymentMethod() {
        return this.onSelectPaymentMethod;
    }

    public final U getPhotoCategory() {
        return this.photoCategory;
    }

    public final void h() {
        this.notifyCallback = false;
        check(-1);
        this.notifyCallback = true;
    }

    public final void setConvenienceStore(PhotoPaymentConvenienceStore photoPaymentConvenienceStore) {
        this.convenienceStore = photoPaymentConvenienceStore;
        this.binding.H.setText(photoPaymentConvenienceStore != null ? photoPaymentConvenienceStore.getName() : null);
        TextView textConvenienceStoreName = this.binding.H;
        C1346t.e(textConvenienceStoreName, "textConvenienceStoreName");
        U u = this.photoCategory;
        U u2 = U.b;
        textConvenienceStoreName.setVisibility(u == u2 && photoPaymentConvenienceStore != null ? 0 : 8);
        Button buttonConvenienceStoreChange = this.binding.x;
        C1346t.e(buttonConvenienceStoreChange, "buttonConvenienceStoreChange");
        buttonConvenienceStoreChange.setVisibility(this.photoCategory == u2 && photoPaymentConvenienceStore != null ? 0 : 8);
    }

    public final void setCreditCardInfo(CreditCardResponse creditCardResponse) {
        this.creditCardInfo = creditCardResponse;
        TextView textCreditCardNumber = this.binding.I;
        C1346t.e(textCreditCardNumber, "textCreditCardNumber");
        d1.j(textCreditCardNumber, creditCardResponse != null ? creditCardResponse.an() : null);
        LinearLayout creditCardInfoLayout = this.binding.E;
        C1346t.e(creditCardInfoLayout, "creditCardInfoLayout");
        U u = this.photoCategory;
        U u2 = U.b;
        creditCardInfoLayout.setVisibility(u == u2 && creditCardResponse != null && C1938o.a(creditCardResponse) ? 0 : 8);
        Button buttonCreditCardChange = this.binding.y;
        C1346t.e(buttonCreditCardChange, "buttonCreditCardChange");
        buttonCreditCardChange.setVisibility(this.photoCategory == u2 && creditCardResponse != null && C1938o.a(creditCardResponse) ? 0 : 8);
    }

    public final void setOnClickCardChange(Ka.a<G> value) {
        C1346t.f(value, "value");
        this.onClickCardChange = value;
        Button buttonCreditCardChange = this.binding.y;
        C1346t.e(buttonCreditCardChange, "buttonCreditCardChange");
        buttonCreditCardChange.setOnClickListener(new X(value));
    }

    public final void setOnClickConvenienceStoreChange(Ka.a<G> value) {
        C1346t.f(value, "value");
        this.onClickConvenienceStoreChange = value;
        Button buttonConvenienceStoreChange = this.binding.x;
        C1346t.e(buttonConvenienceStoreChange, "buttonConvenienceStoreChange");
        buttonConvenienceStoreChange.setOnClickListener(new X(value));
    }

    public final void setOnSelectPaymentMethod(l<? super PhotoPaymentMethodEnum, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onSelectPaymentMethod = lVar;
    }

    public final void setPhotoCategory(U u) {
        CreditCardResponse creditCardResponse;
        CreditCardResponse creditCardResponse2;
        if (this.photoCategory == u) {
            return;
        }
        this.photoCategory = u;
        boolean z = u == U.b;
        RadioButton convenienceStorePrepaid = this.binding.C;
        C1346t.e(convenienceStorePrepaid, "convenienceStorePrepaid");
        convenienceStorePrepaid.setVisibility(z ? 0 : 8);
        TextView textConvenienceStoreName = this.binding.H;
        C1346t.e(textConvenienceStoreName, "textConvenienceStoreName");
        textConvenienceStoreName.setVisibility(z && this.convenienceStore != null ? 0 : 8);
        Button buttonConvenienceStoreChange = this.binding.x;
        C1346t.e(buttonConvenienceStoreChange, "buttonConvenienceStoreChange");
        buttonConvenienceStoreChange.setVisibility(z && this.convenienceStore != null ? 0 : 8);
        RadioButton atmPayment = this.binding.w;
        C1346t.e(atmPayment, "atmPayment");
        atmPayment.setVisibility(z ? 0 : 8);
        RadioButton creditCard = this.binding.D;
        C1346t.e(creditCard, "creditCard");
        creditCard.setVisibility(z ? 0 : 8);
        LinearLayout creditCardInfoLayout = this.binding.E;
        C1346t.e(creditCardInfoLayout, "creditCardInfoLayout");
        creditCardInfoLayout.setVisibility(z && (creditCardResponse2 = this.creditCardInfo) != null && C1938o.a(creditCardResponse2) ? 0 : 8);
        Button buttonCreditCardChange = this.binding.y;
        C1346t.e(buttonCreditCardChange, "buttonCreditCardChange");
        buttonCreditCardChange.setVisibility(z && (creditCardResponse = this.creditCardInfo) != null && C1938o.a(creditCardResponse) ? 0 : 8);
        RadioButton carrierClearingDocomo = this.binding.A;
        C1346t.e(carrierClearingDocomo, "carrierClearingDocomo");
        carrierClearingDocomo.setVisibility(z ? 0 : 8);
        RadioButton carrierClearingAu = this.binding.z;
        C1346t.e(carrierClearingAu, "carrierClearingAu");
        carrierClearingAu.setVisibility(z ? 0 : 8);
        RadioButton carrierClearingSoftbank = this.binding.B;
        C1346t.e(carrierClearingSoftbank, "carrierClearingSoftbank");
        carrierClearingSoftbank.setVisibility(z ? 0 : 8);
        boolean z2 = u == U.c;
        RadioButton googlePayment = this.binding.F;
        C1346t.e(googlePayment, "googlePayment");
        googlePayment.setVisibility(z2 ? 0 : 8);
        this.binding.F.setChecked(z2);
    }
}
