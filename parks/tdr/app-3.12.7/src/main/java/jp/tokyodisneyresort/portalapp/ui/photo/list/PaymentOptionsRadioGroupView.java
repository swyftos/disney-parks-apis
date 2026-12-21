package jp.tokyodisneyresort.portalapp.ui.photo.list;

import Ka.l;
import L7.U;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentMethodEnum;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PaymentOptionsRadioGroupView;
import jp.tokyodisneyresort.portalapp.utils.Z;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC5033p2;
import p311xa.C5735o;
import p311xa.f1;
import p314y0.e;
import p337za.G;

/* JADX INFO: compiled from: PaymentOptionsRadioGroupView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u000b2\u00020\u0001:\u0001\u0017B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R6\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR6\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR.\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R.\u00101\u001a\u0004\u0018\u00010*2\b\u0010\u0016\u001a\u0004\u0018\u00010*8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R.\u00109\u001a\u0004\u0018\u0001022\b\u0010\u0016\u001a\u0004\u0018\u0001028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R.\u0010@\u001a\u0004\u0018\u00010:2\b\u0010\u0016\u001a\u0004\u0018\u00010:8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010ER\u0013\u0010H\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006I"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/list/PaymentOptionsRadioGroupView;", "Landroid/widget/RadioGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "id", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "i", "(I)Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "Lza/G;", "h", "()V", "paymentMethod", "", "notifyCallback", "f", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;Z)V", "Lkotlin/Function0;", "value", "a", "LKa/a;", "getOnClickCardChange", "()LKa/a;", "setOnClickCardChange", "(LKa/a;)V", "onClickCardChange", "b", "getOnClickConvenienceStoreChange", "setOnClickConvenienceStoreChange", "onClickConvenienceStoreChange", "Lkotlin/Function1;", "c", "LKa/l;", "getOnSelectPaymentMethod", "()LKa/l;", "setOnSelectPaymentMethod", "(LKa/l;)V", "onSelectPaymentMethod", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "d", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "getCreditCardInfo", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "setCreditCardInfo", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;)V", "creditCardInfo", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;", "e", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;", "getConvenienceStore", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;", "setConvenienceStore", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;)V", "convenienceStore", "LL7/U;", "LL7/U;", "getPhotoCategory", "()LL7/U;", "setPhotoCategory", "(LL7/U;)V", "photoCategory", "Lt7/p2;", "g", "Lt7/p2;", "binding", "Z", "getCheckedPaymentMethod", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "checkedPaymentMethod", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaymentOptionsRadioGroupView extends RadioGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onClickCardChange;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onClickConvenienceStoreChange;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private l<? super PhotoPaymentMethodEnum, G> onSelectPaymentMethod;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private CreditCardResponse creditCardInfo;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private PhotoPaymentConvenienceStore convenienceStore;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private U photoCategory;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final AbstractC5033p2 binding;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean notifyCallback;

    /* JADX INFO: compiled from: PaymentOptionsRadioGroupView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45838a;

        static {
            int[] iArr = new int[PhotoPaymentMethodEnum.values().length];
            try {
                iArr[PhotoPaymentMethodEnum.CARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.DOCOMO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.AU.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.SOFTBANK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.CVS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.ATM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.GOOGLE_PLAY_BILLING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f45838a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentOptionsRadioGroupView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C4448t.f(context, "context");
        this.onClickCardChange = new Ka.a() { // from class: R9.C
            @Override // Ka.a
            public final Object invoke() {
                return PaymentOptionsRadioGroupView.j();
            }
        };
        this.onClickConvenienceStoreChange = new Ka.a() { // from class: R9.D
            @Override // Ka.a
            public final Object invoke() {
                return PaymentOptionsRadioGroupView.k();
            }
        };
        this.onSelectPaymentMethod = new l() { // from class: R9.E
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PaymentOptionsRadioGroupView.l((PhotoPaymentMethodEnum) obj);
            }
        };
        this.notifyCallback = true;
        this.binding = (AbstractC5033p2) f.e(LayoutInflater.from(context), R$layout.custom_payment_options, this, true);
        setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: R9.F
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i10) {
                PaymentOptionsRadioGroupView.e(this.f10741a, radioGroup, i10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(PaymentOptionsRadioGroupView paymentOptionsRadioGroupView, RadioGroup radioGroup, int i10) {
        C4448t.f(radioGroup, "<unused var>");
        PhotoPaymentMethodEnum photoPaymentMethodEnumI = paymentOptionsRadioGroupView.i(i10);
        if (photoPaymentMethodEnumI == null || !paymentOptionsRadioGroupView.notifyCallback) {
            return;
        }
        paymentOptionsRadioGroupView.onSelectPaymentMethod.invoke(photoPaymentMethodEnumI);
    }

    public static /* synthetic */ void g(PaymentOptionsRadioGroupView paymentOptionsRadioGroupView, PhotoPaymentMethodEnum photoPaymentMethodEnum, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        paymentOptionsRadioGroupView.f(photoPaymentMethodEnum, z10);
    }

    private final PhotoPaymentMethodEnum i(int id) {
        if (id == R$id.credit_card) {
            return PhotoPaymentMethodEnum.CARD;
        }
        if (id == R$id.carrier_clearing_docomo) {
            return PhotoPaymentMethodEnum.DOCOMO;
        }
        if (id == R$id.carrier_clearing_au) {
            return PhotoPaymentMethodEnum.AU;
        }
        if (id == R$id.carrier_clearing_softbank) {
            return PhotoPaymentMethodEnum.SOFTBANK;
        }
        if (id == R$id.convenience_store_prepaid) {
            return PhotoPaymentMethodEnum.CVS;
        }
        if (id == R$id.atm_payment) {
            return PhotoPaymentMethodEnum.ATM;
        }
        if (id == R$id.google_payment) {
            return PhotoPaymentMethodEnum.GOOGLE_PLAY_BILLING;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l(PhotoPaymentMethodEnum it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    public final void f(PhotoPaymentMethodEnum paymentMethod, boolean notifyCallback) {
        this.notifyCallback = notifyCallback;
        int i10 = -1;
        switch (paymentMethod == null ? -1 : b.f45838a[paymentMethod.ordinal()]) {
            case 1:
                i10 = R$id.credit_card;
                break;
            case 2:
                i10 = R$id.carrier_clearing_docomo;
                break;
            case 3:
                i10 = R$id.carrier_clearing_au;
                break;
            case 4:
                i10 = R$id.carrier_clearing_softbank;
                break;
            case 5:
                i10 = R$id.convenience_store_prepaid;
                break;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                i10 = R$id.atm_payment;
                break;
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                i10 = R$id.google_payment;
                break;
        }
        check(i10);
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
        this.binding.f53883H.setText(photoPaymentConvenienceStore != null ? photoPaymentConvenienceStore.getName() : null);
        TextView textConvenienceStoreName = this.binding.f53883H;
        C4448t.e(textConvenienceStoreName, "textConvenienceStoreName");
        U u10 = this.photoCategory;
        U u11 = U.CD;
        textConvenienceStoreName.setVisibility(u10 == u11 && photoPaymentConvenienceStore != null ? 0 : 8);
        Button buttonConvenienceStoreChange = this.binding.f53886x;
        C4448t.e(buttonConvenienceStoreChange, "buttonConvenienceStoreChange");
        buttonConvenienceStoreChange.setVisibility(this.photoCategory == u11 && photoPaymentConvenienceStore != null ? 0 : 8);
    }

    public final void setCreditCardInfo(CreditCardResponse creditCardResponse) {
        this.creditCardInfo = creditCardResponse;
        TextView textCreditCardNumber = this.binding.f53884I;
        C4448t.e(textCreditCardNumber, "textCreditCardNumber");
        f1.j(textCreditCardNumber, creditCardResponse != null ? creditCardResponse.Gn() : null);
        LinearLayout creditCardInfoLayout = this.binding.f53880E;
        C4448t.e(creditCardInfoLayout, "creditCardInfoLayout");
        U u10 = this.photoCategory;
        U u11 = U.CD;
        creditCardInfoLayout.setVisibility(u10 == u11 && creditCardResponse != null && C5735o.a(creditCardResponse) ? 0 : 8);
        Button buttonCreditCardChange = this.binding.f53887y;
        C4448t.e(buttonCreditCardChange, "buttonCreditCardChange");
        buttonCreditCardChange.setVisibility(this.photoCategory == u11 && creditCardResponse != null && C5735o.a(creditCardResponse) ? 0 : 8);
    }

    public final void setOnClickCardChange(Ka.a<G> value) {
        C4448t.f(value, "value");
        this.onClickCardChange = value;
        Button buttonCreditCardChange = this.binding.f53887y;
        C4448t.e(buttonCreditCardChange, "buttonCreditCardChange");
        buttonCreditCardChange.setOnClickListener(new Z(value));
    }

    public final void setOnClickConvenienceStoreChange(Ka.a<G> value) {
        C4448t.f(value, "value");
        this.onClickConvenienceStoreChange = value;
        Button buttonConvenienceStoreChange = this.binding.f53886x;
        C4448t.e(buttonConvenienceStoreChange, "buttonConvenienceStoreChange");
        buttonConvenienceStoreChange.setOnClickListener(new Z(value));
    }

    public final void setOnSelectPaymentMethod(l<? super PhotoPaymentMethodEnum, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onSelectPaymentMethod = lVar;
    }

    public final void setPhotoCategory(U u10) {
        CreditCardResponse creditCardResponse;
        CreditCardResponse creditCardResponse2;
        if (this.photoCategory == u10) {
            return;
        }
        this.photoCategory = u10;
        boolean z10 = u10 == U.CD;
        RadioButton convenienceStorePrepaid = this.binding.f53878C;
        C4448t.e(convenienceStorePrepaid, "convenienceStorePrepaid");
        convenienceStorePrepaid.setVisibility(z10 ? 0 : 8);
        TextView textConvenienceStoreName = this.binding.f53883H;
        C4448t.e(textConvenienceStoreName, "textConvenienceStoreName");
        textConvenienceStoreName.setVisibility(z10 && this.convenienceStore != null ? 0 : 8);
        Button buttonConvenienceStoreChange = this.binding.f53886x;
        C4448t.e(buttonConvenienceStoreChange, "buttonConvenienceStoreChange");
        buttonConvenienceStoreChange.setVisibility(z10 && this.convenienceStore != null ? 0 : 8);
        RadioButton atmPayment = this.binding.f53885w;
        C4448t.e(atmPayment, "atmPayment");
        atmPayment.setVisibility(z10 ? 0 : 8);
        RadioButton creditCard = this.binding.f53879D;
        C4448t.e(creditCard, "creditCard");
        creditCard.setVisibility(z10 ? 0 : 8);
        LinearLayout creditCardInfoLayout = this.binding.f53880E;
        C4448t.e(creditCardInfoLayout, "creditCardInfoLayout");
        creditCardInfoLayout.setVisibility(z10 && (creditCardResponse2 = this.creditCardInfo) != null && C5735o.a(creditCardResponse2) ? 0 : 8);
        Button buttonCreditCardChange = this.binding.f53887y;
        C4448t.e(buttonCreditCardChange, "buttonCreditCardChange");
        buttonCreditCardChange.setVisibility(z10 && (creditCardResponse = this.creditCardInfo) != null && C5735o.a(creditCardResponse) ? 0 : 8);
        RadioButton carrierClearingDocomo = this.binding.f53876A;
        C4448t.e(carrierClearingDocomo, "carrierClearingDocomo");
        carrierClearingDocomo.setVisibility(z10 ? 0 : 8);
        RadioButton carrierClearingAu = this.binding.f53888z;
        C4448t.e(carrierClearingAu, "carrierClearingAu");
        carrierClearingAu.setVisibility(z10 ? 0 : 8);
        RadioButton carrierClearingSoftbank = this.binding.f53877B;
        C4448t.e(carrierClearingSoftbank, "carrierClearingSoftbank");
        carrierClearingSoftbank.setVisibility(z10 ? 0 : 8);
        boolean z11 = u10 == U.DL;
        RadioButton googlePayment = this.binding.f53881F;
        C4448t.e(googlePayment, "googlePayment");
        googlePayment.setVisibility(z11 ? 0 : 8);
        this.binding.f53881F.setChecked(z11);
    }
}
