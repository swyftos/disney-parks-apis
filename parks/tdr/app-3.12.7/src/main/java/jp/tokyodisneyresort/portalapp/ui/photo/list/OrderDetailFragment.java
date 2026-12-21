package jp.tokyodisneyresort.portalapp.ui.photo.list;

import Ka.l;
import R9.PhotoItem;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import com.densowave.qrdecodelib.BuildConfig;
import io.realm.W;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryShippingAddress;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderItem;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentMethodEnum;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.list.OrderDetailFragment;
import jp.tokyodisneyresort.portalapp.ui.photo.orderconfirmation.OrderConfirmationFragmentArgs;
import jp.tokyodisneyresort.portalapp.ui.photo.purchase.history.PhotoPurchaseHistoryListFragmentArgs;
import jp.tokyodisneyresort.portalapp.utils.C4369e0;
import jp.tokyodisneyresort.portalapp.utils.O;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.L5;
import p283v8.ActionCreate;
import p296w8.H3;
import p311xa.A0;
import p311xa.H;
import p311xa.R0;
import p311xa.e1;
import p311xa.f1;
import p314y0.e;
import p337za.G;

/* JADX INFO: compiled from: OrderDetailFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u00069"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/list/OrderDetailFragment;", "La7/b;", "<init>", "()V", "Lza/G;", "A", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lt7/L5;", "b", "Lt7/L5;", "C", "()Lt7/L5;", "N", "(Lt7/L5;)V", "binding", "Lv8/d;", "c", "Lv8/d;", "D", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "G", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lw8/H3;", "e", "Lw8/H3;", "F", "()Lw8/H3;", "setSharedActionCreator", "(Lw8/H3;)V", "sharedActionCreator", "Ls7/U;", "f", "Ls7/U;", "E", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OrderDetailFragment extends p008a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public L5 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PhotoScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public H3 sharedActionCreator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: compiled from: OrderDetailFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f45813b;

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
                iArr[PhotoPaymentMethodEnum.YAMATO_DEFERRED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.APPLE_IN_APP.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.GOOGLE_PLAY_BILLING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f45812a = iArr;
            int[] iArr2 = new int[L7.U.values().length];
            try {
                iArr2[L7.U.CD.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[L7.U.DL.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            f45813b = iArr2;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            O1.d.a(OrderDetailFragment.this).M(R$id.action_orderDetailFragment_to_orderConfirmationFragment, new OrderConfirmationFragmentArgs(true, false, false, 6, null).d());
            OrderDetailFragment.this.E().j1();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OrderDetailFragment.this.A();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A() {
        OrderDetailFragmentArgs.Companion companion = OrderDetailFragmentArgs.INSTANCE;
        Bundle arguments = getArguments();
        C4448t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        OrderDetailFragmentArgs orderDetailFragmentArgsA = companion.a(arguments);
        PhotoPurchaseHistoryListFragmentArgs photoPurchaseHistoryListFragmentArgs = new PhotoPurchaseHistoryListFragmentArgs(false);
        if (orderDetailFragmentArgsA.getFromOrderComplete()) {
            O1.d.a(this).M(R$id.action_orderDetailFragment_to_photoPurchaseHistoryListFragment, photoPurchaseHistoryListFragmentArgs.b());
        } else {
            O1.d.a(this).R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:160:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:173:0x03ce  */
    public static final G H(OrderDetailFragment orderDetailFragment, PhotoOrderHistory history) {
        String strA;
        boolean z10;
        boolean z11;
        W<RealmString> wGn;
        C4448t.f(history, "history");
        Boolean boolQn = history.Qn();
        boolean zBooleanValue = boolQn != null ? boolQn.booleanValue() : false;
        TextView textStoragePeriodExcess = orderDetailFragment.C().f52386Z;
        C4448t.e(textStoragePeriodExcess, "textStoragePeriodExcess");
        textStoragePeriodExcess.setVisibility(zBooleanValue || !C4369e0.f46862a.c() ? 8 : 0);
        TextView textView = orderDetailFragment.C().f52386Z;
        PhotoOrderItem photoOrderItemJn = history.Jn();
        L7.U uFn = photoOrderItemJn != null ? photoOrderItemJn.Fn() : null;
        L7.U u10 = L7.U.DL;
        textView.setText(orderDetailFragment.getString(uFn == u10 ? R$string.label_image_storage_period_excess_cd : R$string.label_image_storage_period_excess));
        TextView reorder = orderDetailFragment.C().f52381U;
        C4448t.e(reorder, "reorder");
        reorder.setVisibility(zBooleanValue && C4369e0.f46862a.c() ? 0 : 8);
        TextView textView2 = orderDetailFragment.C().f52381U;
        PhotoOrderItem photoOrderItemJn2 = history.Jn();
        textView2.setText(orderDetailFragment.getString((photoOrderItemJn2 != null ? photoOrderItemJn2.Fn() : null) == u10 ? R$string.label_reorder_cd : R$string.label_reorder));
        TextView reorder2 = orderDetailFragment.C().f52381U;
        C4448t.e(reorder2, "reorder");
        reorder2.setOnClickListener(orderDetailFragment.new b());
        TextView orderDatetime = orderDetailFragment.C().f52374N;
        C4448t.e(orderDatetime, "orderDatetime");
        Date dateLn = history.Ln();
        if (dateLn != null) {
            String string = orderDetailFragment.getString(R$string.label_purchase_datetime_format);
            C4448t.e(string, "getString(...)");
            strA = O.a(dateLn, string);
        } else {
            strA = null;
        }
        f1.j(orderDatetime, strA);
        TextView orderNumber = orderDetailFragment.C().f52375O;
        C4448t.e(orderNumber, "orderNumber");
        f1.j(orderNumber, history.Mn());
        TextView totalAmount = orderDetailFragment.C().f52388b0;
        C4448t.e(totalAmount, "totalAmount");
        f1.i(totalAmount, R$string.unit_yen, history.Un());
        PhotoPaymentMethodEnum photoPaymentMethodEnumOn = history.On();
        switch (photoPaymentMethodEnumOn == null ? -1 : a.f45812a[photoPaymentMethodEnumOn.ordinal()]) {
            case BuildConfig.VERSION_CODE /* -1 */:
                break;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                orderDetailFragment.C().f52376P.setText(orderDetailFragment.getString(R$string.label_photo_credit_card));
                TextView textView3 = orderDetailFragment.C().f52391x;
                String strGn = history.Gn();
                if (strGn == null) {
                    strGn = "";
                }
                textView3.setText(strGn);
                break;
            case 2:
                orderDetailFragment.C().f52376P.setText(orderDetailFragment.getString(R$string.label_photo_carrier_clearing_docomo));
                break;
            case 3:
                orderDetailFragment.C().f52376P.setText(orderDetailFragment.getString(R$string.label_photo_carrier_clearing_au));
                break;
            case 4:
                orderDetailFragment.C().f52376P.setText(orderDetailFragment.getString(R$string.label_photo_carrier_clearing_softbank));
                break;
            case 5:
                orderDetailFragment.C().f52376P.setText(orderDetailFragment.getString(R$string.label_photo_convenience_store_prepaid));
                break;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                orderDetailFragment.C().f52376P.setText(orderDetailFragment.getString(R$string.label_photo_atm_payment));
                break;
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                orderDetailFragment.C().f52376P.setText(orderDetailFragment.getString(R$string.label_photo_kuroneko_convenience_store_postpay));
                break;
            case e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
                orderDetailFragment.C().f52376P.setText(orderDetailFragment.getString(R$string.label_app_internal_paying));
                break;
        }
        TextView creditCardNumber = orderDetailFragment.C().f52391x;
        C4448t.e(creditCardNumber, "creditCardNumber");
        PhotoPaymentMethodEnum photoPaymentMethodEnumOn2 = history.On();
        PhotoPaymentMethodEnum photoPaymentMethodEnum = PhotoPaymentMethodEnum.CARD;
        creditCardNumber.setVisibility(photoPaymentMethodEnumOn2 == photoPaymentMethodEnum ? 0 : 8);
        TextView creditPaymentMethod = orderDetailFragment.C().f52392y;
        C4448t.e(creditPaymentMethod, "creditPaymentMethod");
        creditPaymentMethod.setVisibility(history.On() == photoPaymentMethodEnum ? 0 : 8);
        TextView itemTotalAmount = orderDetailFragment.C().f52373M;
        C4448t.e(itemTotalAmount, "itemTotalAmount");
        PhotoOrderItem photoOrderItemJn3 = history.Jn();
        L7.U uFn2 = photoOrderItemJn3 != null ? photoOrderItemJn3.Fn() : null;
        L7.U u11 = L7.U.CD;
        itemTotalAmount.setVisibility(uFn2 == u11 ? 0 : 8);
        TextView totalAmount2 = orderDetailFragment.C().f52388b0;
        C4448t.e(totalAmount2, "totalAmount");
        PhotoOrderItem photoOrderItemJn4 = history.Jn();
        totalAmount2.setVisibility((photoOrderItemJn4 != null ? photoOrderItemJn4.Fn() : null) == u11 ? 0 : 8);
        PhotoOrderItem photoOrderItemJn5 = history.Jn();
        L7.U uFn3 = photoOrderItemJn5 != null ? photoOrderItemJn5.Fn() : null;
        int i10 = uFn3 == null ? -1 : a.f45813b[uFn3.ordinal()];
        if (i10 != -1) {
            if (i10 == 1) {
                orderDetailFragment.C().f52379S.setText(orderDetailFragment.getString(R$string.label_cd));
                orderDetailFragment.C().f52371K.setText(orderDetailFragment.getString(R$string.label_photo_order_count));
                TextView quantity = orderDetailFragment.C().f52380T;
                C4448t.e(quantity, "quantity");
                int i11 = R$string.label_photo_product_set_count_cd;
                PhotoOrderItem photoOrderItemJn6 = history.Jn();
                f1.i(quantity, i11, photoOrderItemJn6 != null ? Integer.valueOf(photoOrderItemJn6.In()) : null);
                PhotoHistoryShippingAddress photoHistoryShippingAddressRn = history.Rn();
                if (photoHistoryShippingAddressRn != null) {
                    TextView textView4 = orderDetailFragment.C().f52383W;
                    int i12 = R$string.label_photo_full_name_format;
                    String strJn = photoHistoryShippingAddressRn.Jn();
                    if (strJn == null) {
                        strJn = "";
                    }
                    String strHn = photoHistoryShippingAddressRn.Hn();
                    if (strHn == null) {
                        strHn = "";
                    }
                    textView4.setText(orderDetailFragment.getString(i12, strJn, strHn));
                    TextView textView5 = orderDetailFragment.C().f52384X;
                    int i13 = R$string.label_photo_kana_name_format;
                    String strIn = photoHistoryShippingAddressRn.In();
                    if (strIn == null) {
                        strIn = "";
                    }
                    textView5.setText(orderDetailFragment.getString(i13, strIn));
                    String strLn = photoHistoryShippingAddressRn.Ln();
                    String strE = strLn != null ? e1.e(strLn) : null;
                    TextView shippingPostalCode = orderDetailFragment.C().f52385Y;
                    C4448t.e(shippingPostalCode, "shippingPostalCode");
                    f1.j(shippingPostalCode, strE);
                    TextView textView6 = orderDetailFragment.C().f52382V;
                    int i14 = R$string.label_photo_delivery_address_format;
                    String strMn = photoHistoryShippingAddressRn.Mn();
                    if (strMn == null) {
                        strMn = "";
                    }
                    String strGn2 = photoHistoryShippingAddressRn.Gn();
                    if (strGn2 == null) {
                        strGn2 = "";
                    }
                    String strFn = photoHistoryShippingAddressRn.Fn();
                    textView6.setText(orderDetailFragment.getString(i14, strMn, strGn2, strFn != null ? strFn : ""));
                    TextView phoneNumber = orderDetailFragment.C().f52377Q;
                    C4448t.e(phoneNumber, "phoneNumber");
                    f1.j(phoneNumber, photoHistoryShippingAddressRn.Kn());
                }
                TextView deliveryTime = orderDetailFragment.C().f52393z;
                C4448t.e(deliveryTime, "deliveryTime");
                f1.j(deliveryTime, history.Hn());
            } else {
                if (i10 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                orderDetailFragment.C().f52379S.setText(orderDetailFragment.getString(R$string.label_download));
                orderDetailFragment.C().f52371K.setText(orderDetailFragment.getString(R$string.label_photo_order_count));
                TextView quantity2 = orderDetailFragment.C().f52380T;
                C4448t.e(quantity2, "quantity");
                int i15 = R$string.label_product_set_count_download;
                PhotoOrderItem photoOrderItemJn7 = history.Jn();
                f1.i(quantity2, i15, (photoOrderItemJn7 == null || (wGn = photoOrderItemJn7.Gn()) == null) ? null : Integer.valueOf(wGn.size()));
            }
        }
        Group groupDelivery = orderDetailFragment.C().f52361A;
        C4448t.e(groupDelivery, "groupDelivery");
        if (history.Rn() == null) {
            z10 = false;
        } else {
            PhotoOrderItem photoOrderItemJn8 = history.Jn();
            if ((photoOrderItemJn8 != null ? photoOrderItemJn8.Fn() : null) == u11) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        groupDelivery.setVisibility(z10 ? 0 : 8);
        Group groupDeliveryTime = orderDetailFragment.C().f52362B;
        C4448t.e(groupDeliveryTime, "groupDeliveryTime");
        if (history.Rn() != null && history.Hn() != null) {
            PhotoOrderItem photoOrderItemJn9 = history.Jn();
            z11 = (photoOrderItemJn9 != null ? photoOrderItemJn9.Fn() : null) == u11;
        }
        groupDeliveryTime.setVisibility(z11 ? 0 : 8);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I(OrderDetailFragment orderDetailFragment, List photos) {
        C4448t.f(photos, "photos");
        p283v8.d.c(orderDetailFragment.D(), new ActionCreate[]{orderDetailFragment.F().l(true, photos)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(OrderDetailFragment orderDetailFragment, boolean z10) {
        if (!z10) {
            p283v8.d.c(orderDetailFragment.D(), new ActionCreate[]{orderDetailFragment.F().o()}, null, null, 6, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(List it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(L7.U it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(OrderDetailFragment orderDetailFragment) {
        orderDetailFragment.A();
        return G.f62060a;
    }

    public final L5 C() {
        L5 l10 = this.binding;
        if (l10 != null) {
            return l10;
        }
        C4448t.w("binding");
        return null;
    }

    public final p283v8.d D() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U E() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final H3 F() {
        H3 h10 = this.sharedActionCreator;
        if (h10 != null) {
            return h10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final PhotoScreenStore G() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public final void N(L5 l10) {
        C4448t.f(l10, "<set-?>");
        this.binding = l10;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (!C4369e0.f46862a.c()) {
            Guideline guideline = C().f52363C;
            int i10 = R$dimen.size_126_dp;
            Context contextRequireContext = requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            guideline.setGuidelineBegin(R0.c(i10, contextRequireContext));
        }
        LiveData<PhotoOrderHistory> liveDataB3 = G().b3();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataB3, viewLifecycleOwner, new l() { // from class: R9.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderDetailFragment.H(this.f10897a, (PhotoOrderHistory) obj);
            }
        });
        LiveData<List<PhotoItem>> liveDataH3 = G().h3();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataH3, viewLifecycleOwner2, new l() { // from class: R9.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderDetailFragment.I(this.f10899a, (List) obj);
            }
        });
        LiveData<Boolean> liveDataG3 = G().g3();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataG3, viewLifecycleOwner3, new l() { // from class: R9.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderDetailFragment.J(this.f10900a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<List<PhotoItem>> liveDataV3 = G().v3();
        InterfaceC2340m viewLifecycleOwner4 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        A0.z(liveDataV3, viewLifecycleOwner4, new l() { // from class: R9.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderDetailFragment.K((List) obj);
            }
        });
        LiveData<L7.U> liveDataA3 = G().a3();
        InterfaceC2340m viewLifecycleOwner5 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        A0.z(liveDataA3, viewLifecycleOwner5, new l() { // from class: R9.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderDetailFragment.L((L7.U) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        N(L5.D(inflater));
        OlcToolbar toolbar = C().f52387a0;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new c());
        p283v8.d.c(D(), new ActionCreate[]{F().A(), F().n(L7.U.CD)}, null, null, 6, null);
        U.x1(E(), "Onlinephoto_Order_History_Detail", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PHOTO_ORDER_DETAIL);
        H.a(this, new Ka.a() { // from class: R9.n
            @Override // Ka.a
            public final Object invoke() {
                return OrderDetailFragment.M(this.f10904a);
            }
        });
        View viewO = C().o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }
}
