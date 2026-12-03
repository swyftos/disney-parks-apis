package jp.tokyodisneyresort.portalapp.ui.photo.list;

import Ka.l;
import S9.PhotoItem;
import U7.C1960z0;
import U7.P0;
import U7.c1;
import U7.d1;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import io.realm.W;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryShippingAddress;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderItem;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentMethodEnum;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.list.OrderDetailFragment;
import jp.tokyodisneyresort.portalapp.ui.photo.orderconfirmation.OrderConfirmationFragmentArgs;
import jp.tokyodisneyresort.portalapp.ui.photo.purchase.history.PhotoPurchaseHistoryListFragmentArgs;
import jp.tokyodisneyresort.portalapp.utils.C1274c0;
import jp.tokyodisneyresort.portalapp.utils.M;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p070x8.C1741h3;
import p079za.G;
import w7.U;
import x7.N5;

/* JADX INFO: compiled from: OrderDetailFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u00069"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/list/OrderDetailFragment;", "Le7/b;", "<init>", "()V", "Lza/G;", "B", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lx7/N5;", "b", "Lx7/N5;", "C", "()Lx7/N5;", "P", "(Lx7/N5;)V", "binding", "Lw8/d;", "c", "Lw8/d;", "D", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "H", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lx8/h3;", "e", "Lx8/h3;", "G", "()Lx8/h3;", "setSharedActionCreator", "(Lx8/h3;)V", "sharedActionCreator", "Lw7/U;", "f", "Lw7/U;", "F", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class OrderDetailFragment extends e7.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public N5 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public PhotoScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public C1741h3 sharedActionCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: compiled from: OrderDetailFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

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
                iArr[PhotoPaymentMethodEnum.i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.b.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.j.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            a = iArr;
            int[] iArr2 = new int[O7.U.values().length];
            try {
                iArr2[O7.U.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[O7.U.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            b = iArr2;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            P1.d.a(OrderDetailFragment.this).M(R.id.action_orderDetailFragment_to_orderConfirmationFragment, new OrderConfirmationFragmentArgs(true, false, false, 6, null).d());
            OrderDetailFragment.this.F().j1();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OrderDetailFragment.this.B();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B() {
        OrderDetailFragmentArgs.Companion companion = OrderDetailFragmentArgs.INSTANCE;
        Bundle arguments = getArguments();
        C1346t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        OrderDetailFragmentArgs orderDetailFragmentArgsA = companion.a(arguments);
        PhotoPurchaseHistoryListFragmentArgs photoPurchaseHistoryListFragmentArgs = new PhotoPurchaseHistoryListFragmentArgs(false);
        if (orderDetailFragmentArgsA.getFromOrderComplete()) {
            P1.d.a(this).M(R.id.action_orderDetailFragment_to_photoPurchaseHistoryListFragment, photoPurchaseHistoryListFragmentArgs.b());
        } else {
            P1.d.a(this).R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:160:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:173:0x03ce  */
    public static final G J(OrderDetailFragment orderDetailFragment, PhotoOrderHistory history) {
        String strA;
        boolean z;
        boolean z2;
        W wAn;
        C1346t.f(history, "history");
        Boolean boolKn = history.kn();
        boolean zBooleanValue = boolKn != null ? boolKn.booleanValue() : false;
        TextView textStoragePeriodExcess = orderDetailFragment.C().Z;
        C1346t.e(textStoragePeriodExcess, "textStoragePeriodExcess");
        textStoragePeriodExcess.setVisibility(zBooleanValue || !C1274c0.a.c() ? 8 : 0);
        TextView textView = orderDetailFragment.C().Z;
        PhotoOrderItem photoOrderItemDn = history.dn();
        O7.U uZm = photoOrderItemDn != null ? photoOrderItemDn.Zm() : null;
        O7.U u = O7.U.c;
        textView.setText(orderDetailFragment.getString(uZm == u ? R.string.label_image_storage_period_excess_cd : R.string.label_image_storage_period_excess));
        TextView reorder = orderDetailFragment.C().U;
        C1346t.e(reorder, "reorder");
        reorder.setVisibility(zBooleanValue && C1274c0.a.c() ? 0 : 8);
        TextView textView2 = orderDetailFragment.C().U;
        PhotoOrderItem photoOrderItemDn2 = history.dn();
        textView2.setText(orderDetailFragment.getString((photoOrderItemDn2 != null ? photoOrderItemDn2.Zm() : null) == u ? R.string.label_reorder_cd : R.string.label_reorder));
        TextView reorder2 = orderDetailFragment.C().U;
        C1346t.e(reorder2, "reorder");
        reorder2.setOnClickListener(orderDetailFragment.new b());
        TextView orderDatetime = orderDetailFragment.C().N;
        C1346t.e(orderDatetime, "orderDatetime");
        Date dateFn = history.fn();
        if (dateFn != null) {
            String string = orderDetailFragment.getString(R.string.label_purchase_datetime_format);
            C1346t.e(string, "getString(...)");
            strA = M.a(dateFn, string);
        } else {
            strA = null;
        }
        d1.j(orderDatetime, strA);
        TextView orderNumber = orderDetailFragment.C().O;
        C1346t.e(orderNumber, "orderNumber");
        d1.j(orderNumber, history.gn());
        TextView totalAmount = orderDetailFragment.C().b0;
        C1346t.e(totalAmount, "totalAmount");
        d1.i(totalAmount, R.string.unit_yen, history.on());
        PhotoPaymentMethodEnum photoPaymentMethodEnumIn = history.in();
        switch (photoPaymentMethodEnumIn == null ? -1 : a.a[photoPaymentMethodEnumIn.ordinal()]) {
            case -1:
                break;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY /* 0 */:
            default:
                throw new NoWhenBranchMatchedException();
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                orderDetailFragment.C().P.setText(orderDetailFragment.getString(R.string.label_photo_credit_card));
                TextView textView3 = orderDetailFragment.C().x;
                String strAn = history.an();
                if (strAn == null) {
                    strAn = "";
                }
                textView3.setText(strAn);
                break;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                orderDetailFragment.C().P.setText(orderDetailFragment.getString(R.string.label_photo_carrier_clearing_docomo));
                break;
            case 3:
                orderDetailFragment.C().P.setText(orderDetailFragment.getString(R.string.label_photo_carrier_clearing_au));
                break;
            case 4:
                orderDetailFragment.C().P.setText(orderDetailFragment.getString(R.string.label_photo_carrier_clearing_softbank));
                break;
            case 5:
                orderDetailFragment.C().P.setText(orderDetailFragment.getString(R.string.label_photo_convenience_store_prepaid));
                break;
            case 6:
                orderDetailFragment.C().P.setText(orderDetailFragment.getString(R.string.label_photo_atm_payment));
                break;
            case 7:
                orderDetailFragment.C().P.setText(orderDetailFragment.getString(R.string.label_photo_kuroneko_convenience_store_postpay));
                break;
            case 8:
            case 9:
                orderDetailFragment.C().P.setText(orderDetailFragment.getString(R.string.label_app_internal_paying));
                break;
        }
        TextView creditCardNumber = orderDetailFragment.C().x;
        C1346t.e(creditCardNumber, "creditCardNumber");
        PhotoPaymentMethodEnum photoPaymentMethodEnumIn2 = history.in();
        PhotoPaymentMethodEnum photoPaymentMethodEnum = PhotoPaymentMethodEnum.c;
        creditCardNumber.setVisibility(photoPaymentMethodEnumIn2 == photoPaymentMethodEnum ? 0 : 8);
        TextView creditPaymentMethod = orderDetailFragment.C().y;
        C1346t.e(creditPaymentMethod, "creditPaymentMethod");
        creditPaymentMethod.setVisibility(history.in() == photoPaymentMethodEnum ? 0 : 8);
        TextView itemTotalAmount = orderDetailFragment.C().M;
        C1346t.e(itemTotalAmount, "itemTotalAmount");
        PhotoOrderItem photoOrderItemDn3 = history.dn();
        O7.U uZm2 = photoOrderItemDn3 != null ? photoOrderItemDn3.Zm() : null;
        O7.U u2 = O7.U.b;
        itemTotalAmount.setVisibility(uZm2 == u2 ? 0 : 8);
        TextView totalAmount2 = orderDetailFragment.C().b0;
        C1346t.e(totalAmount2, "totalAmount");
        PhotoOrderItem photoOrderItemDn4 = history.dn();
        totalAmount2.setVisibility((photoOrderItemDn4 != null ? photoOrderItemDn4.Zm() : null) == u2 ? 0 : 8);
        PhotoOrderItem photoOrderItemDn5 = history.dn();
        O7.U uZm3 = photoOrderItemDn5 != null ? photoOrderItemDn5.Zm() : null;
        int i = uZm3 == null ? -1 : a.b[uZm3.ordinal()];
        if (i != -1) {
            if (i == 1) {
                orderDetailFragment.C().S.setText(orderDetailFragment.getString(R.string.label_cd));
                orderDetailFragment.C().K.setText(orderDetailFragment.getString(R.string.label_photo_order_count));
                TextView quantity = orderDetailFragment.C().T;
                C1346t.e(quantity, "quantity");
                int i2 = R.string.label_photo_product_set_count_cd;
                PhotoOrderItem photoOrderItemDn6 = history.dn();
                d1.i(quantity, i2, photoOrderItemDn6 != null ? Integer.valueOf(photoOrderItemDn6.cn()) : null);
                PhotoHistoryShippingAddress photoHistoryShippingAddressLn = history.ln();
                if (photoHistoryShippingAddressLn != null) {
                    TextView textView4 = orderDetailFragment.C().W;
                    int i3 = R.string.label_photo_full_name_format;
                    String strDn = photoHistoryShippingAddressLn.dn();
                    if (strDn == null) {
                        strDn = "";
                    }
                    String strBn = photoHistoryShippingAddressLn.bn();
                    if (strBn == null) {
                        strBn = "";
                    }
                    textView4.setText(orderDetailFragment.getString(i3, new Object[]{strDn, strBn}));
                    TextView textView5 = orderDetailFragment.C().X;
                    int i4 = R.string.label_photo_kana_name_format;
                    String strCn = photoHistoryShippingAddressLn.cn();
                    if (strCn == null) {
                        strCn = "";
                    }
                    textView5.setText(orderDetailFragment.getString(i4, new Object[]{strCn}));
                    String strFn = photoHistoryShippingAddressLn.fn();
                    String strE = strFn != null ? c1.e(strFn) : null;
                    TextView shippingPostalCode = orderDetailFragment.C().Y;
                    C1346t.e(shippingPostalCode, "shippingPostalCode");
                    d1.j(shippingPostalCode, strE);
                    TextView textView6 = orderDetailFragment.C().V;
                    int i5 = R.string.label_photo_delivery_address_format;
                    String strGn = photoHistoryShippingAddressLn.gn();
                    if (strGn == null) {
                        strGn = "";
                    }
                    String strAn2 = photoHistoryShippingAddressLn.an();
                    if (strAn2 == null) {
                        strAn2 = "";
                    }
                    String strZm = photoHistoryShippingAddressLn.Zm();
                    textView6.setText(orderDetailFragment.getString(i5, new Object[]{strGn, strAn2, strZm != null ? strZm : ""}));
                    TextView phoneNumber = orderDetailFragment.C().Q;
                    C1346t.e(phoneNumber, "phoneNumber");
                    d1.j(phoneNumber, photoHistoryShippingAddressLn.en());
                }
                TextView deliveryTime = orderDetailFragment.C().z;
                C1346t.e(deliveryTime, "deliveryTime");
                d1.j(deliveryTime, history.bn());
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                orderDetailFragment.C().S.setText(orderDetailFragment.getString(R.string.label_download));
                orderDetailFragment.C().K.setText(orderDetailFragment.getString(R.string.label_photo_order_count));
                TextView quantity2 = orderDetailFragment.C().T;
                C1346t.e(quantity2, "quantity");
                int i6 = R.string.label_product_set_count_download;
                PhotoOrderItem photoOrderItemDn7 = history.dn();
                d1.i(quantity2, i6, (photoOrderItemDn7 == null || (wAn = photoOrderItemDn7.an()) == null) ? null : Integer.valueOf(wAn.size()));
            }
        }
        Group groupDelivery = orderDetailFragment.C().A;
        C1346t.e(groupDelivery, "groupDelivery");
        if (history.ln() == null) {
            z = false;
        } else {
            PhotoOrderItem photoOrderItemDn8 = history.dn();
            if ((photoOrderItemDn8 != null ? photoOrderItemDn8.Zm() : null) == u2) {
                z = true;
            } else {
                z = false;
            }
        }
        groupDelivery.setVisibility(z ? 0 : 8);
        Group groupDeliveryTime = orderDetailFragment.C().B;
        C1346t.e(groupDeliveryTime, "groupDeliveryTime");
        if (history.ln() != null && history.bn() != null) {
            PhotoOrderItem photoOrderItemDn9 = history.dn();
            z2 = (photoOrderItemDn9 != null ? photoOrderItemDn9.Zm() : null) == u2;
        }
        groupDeliveryTime.setVisibility(z2 ? 0 : 8);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(OrderDetailFragment orderDetailFragment, List photos) {
        C1346t.f(photos, "photos");
        p066w8.d.c(orderDetailFragment.D(), new ActionCreate[]{orderDetailFragment.G().l(true, photos)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(OrderDetailFragment orderDetailFragment, boolean z) {
        if (!z) {
            p066w8.d.c(orderDetailFragment.D(), new ActionCreate[]{orderDetailFragment.G().o()}, null, null, 6, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(List it) {
        C1346t.f(it, "it");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(O7.U it) {
        C1346t.f(it, "it");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O(OrderDetailFragment orderDetailFragment) {
        orderDetailFragment.B();
        return G.a;
    }

    public final N5 C() {
        N5 n5 = this.binding;
        if (n5 != null) {
            return n5;
        }
        C1346t.w("binding");
        return null;
    }

    public final p066w8.d D() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U F() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final C1741h3 G() {
        C1741h3 c1741h3 = this.sharedActionCreator;
        if (c1741h3 != null) {
            return c1741h3;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final PhotoScreenStore H() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public final void P(N5 n5) {
        C1346t.f(n5, "<set-?>");
        this.binding = n5;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        if (!C1274c0.a.c()) {
            Guideline guideline = C().C;
            int i = R.dimen.size_126_dp;
            Context contextRequireContext = requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            guideline.setGuidelineBegin(P0.c(i, contextRequireContext));
        }
        LiveData<PhotoOrderHistory> liveDataB3 = H().b3();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataB3, viewLifecycleOwner, new l() { // from class: S9.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderDetailFragment.J(this.a, (PhotoOrderHistory) obj);
            }
        });
        LiveData<List<PhotoItem>> liveDataH3 = H().h3();
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataH3, viewLifecycleOwner2, new l() { // from class: S9.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderDetailFragment.K(this.a, (List) obj);
            }
        });
        LiveData<Boolean> liveDataG3 = H().g3();
        m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataG3, viewLifecycleOwner3, new l() { // from class: S9.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderDetailFragment.L(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<List<PhotoItem>> liveDataV3 = H().v3();
        m viewLifecycleOwner4 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataV3, viewLifecycleOwner4, new l() { // from class: S9.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderDetailFragment.M((List) obj);
            }
        });
        LiveData<O7.U> liveDataA3 = H().a3();
        m viewLifecycleOwner5 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA3, viewLifecycleOwner5, new l() { // from class: S9.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderDetailFragment.N((O7.U) obj);
            }
        });
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        P(N5.D(inflater));
        OlcToolbar toolbar = C().a0;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new c());
        p066w8.d.c(D(), new ActionCreate[]{G().B(), G().n(O7.U.b)}, null, null, 6, null);
        F().w1("Onlinephoto_Order_History_Detail");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.x1);
        U7.G.a(this, new Ka.a() { // from class: S9.n
            @Override // Ka.a
            public final Object invoke() {
                return OrderDetailFragment.O(this.a);
            }
        });
        View viewO = C().o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }
}
