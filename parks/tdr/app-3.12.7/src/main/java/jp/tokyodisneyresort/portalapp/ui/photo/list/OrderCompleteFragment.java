package jp.tokyodisneyresort.portalapp.ui.photo.list;

import Ka.l;
import R9.PhotoItem;
import R9.PhotoOrderPaymentInformation;
import R9.R0;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TableLayout;
import android.widget.TextView;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.R$style;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAtmResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoCvsResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentMethodEnum;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.LinkTextView;
import jp.tokyodisneyresort.portalapp.ui.photo.list.OrderCompleteFragment;
import jp.tokyodisneyresort.portalapp.ui.photo.orderconfirmation.OrderConfirmationFragmentArgs;
import jp.tokyodisneyresort.portalapp.ui.photo.purchase.history.PhotoPurchaseHistoryListFragmentArgs;
import jp.tokyodisneyresort.portalapp.utils.C4369e0;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.H5;
import p283v8.ActionCreate;
import p285va.P0;
import p296w8.H3;
import p311xa.A0;
import p311xa.H;
import p311xa.f1;
import p337za.G;

/* JADX INFO: compiled from: OrderCompleteFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b!\u0010\"R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010J\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010I¨\u0006K"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/list/OrderCompleteFragment;", "La7/b;", "<init>", "()V", "Lza/G;", "W", "C", "LL7/U;", "category", "Q", "(LL7/U;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "method", "V", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;", "response", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;", "convenienceStore", "O", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lt7/H5;", "b", "Lt7/H5;", "D", "()Lt7/H5;", "N", "(Lt7/H5;)V", "binding", "Lv8/d;", "c", "Lv8/d;", "E", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "H", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lw8/H3;", "e", "Lw8/H3;", "G", "()Lw8/H3;", "setSharedActionCreator", "(Lw8/H3;)V", "sharedActionCreator", "Ls7/U;", "f", "Ls7/U;", "F", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OrderCompleteFragment extends p008a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public H5 binding;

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

    /* JADX INFO: compiled from: OrderCompleteFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f45802b;

        static {
            int[] iArr = new int[L7.U.values().length];
            try {
                iArr[L7.U.CD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[L7.U.DL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f45801a = iArr;
            int[] iArr2 = new int[PhotoPaymentMethodEnum.values().length];
            try {
                iArr2[PhotoPaymentMethodEnum.CVS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PhotoPaymentMethodEnum.ATM.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f45802b = iArr2;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PhotoCvsResponse photoCvsResponseGn;
            String strFn;
            PhotoOrderCheckoutResponse photoOrderCheckoutResponseE = OrderCompleteFragment.this.H().J2().e();
            if (photoOrderCheckoutResponseE == null || (photoCvsResponseGn = photoOrderCheckoutResponseE.Gn()) == null || (strFn = photoCvsResponseGn.Fn()) == null) {
                return;
            }
            P0 p10 = P0.f57553a;
            Context contextRequireContext = OrderCompleteFragment.this.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            p10.m(contextRequireContext, strFn, OrderCompleteFragment.this.new d());
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OrderCompleteFragment.this.C();
        }
    }

    /* JADX INFO: compiled from: OrderCompleteFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class d implements l<Intent, G> {
        d() {
        }

        public final void a(Intent intent) {
            C4448t.f(intent, "intent");
            OrderCompleteFragment.this.startActivity(intent);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(Intent intent) {
            a(intent);
            return G.f62060a;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            p283v8.d.c(OrderCompleteFragment.this.E(), new ActionCreate[]{OrderCompleteFragment.this.G().t()}, null, null, 6, null);
            O1.d.a(OrderCompleteFragment.this).M(R$id.action_orderCompleteFragment_to_orderConfirmationFragment, new OrderConfirmationFragmentArgs(true, true, true).d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C() {
        if (C4448t.a(H().G3().e(), Boolean.TRUE)) {
            O1.d.a(this).M(R$id.action_orderCompleteFragment_to_orderDetailFragment, new OrderDetailFragmentArgs(true).b());
        } else {
            O1.d.a(this).L(R$id.action_orderCompleteFragment_to_photoListFragment);
        }
        if (H().a3().e() == L7.U.DL) {
            p283v8.d.c(E(), new ActionCreate[]{G().t(), G().m(R0.DOWNLOAD), G().k(1), G().A(), G().q(false), G().p(true)}, null, null, 6, null);
        } else {
            p283v8.d.c(E(), new ActionCreate[]{G().t(), G().k(1), G().A(), G().o(), G().q(false)}, null, null, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I(OrderCompleteFragment orderCompleteFragment, OrderCompleteFragmentArgs orderCompleteFragmentArgs, L7.U it) {
        C4448t.f(it, "it");
        boolean booleanExtra = orderCompleteFragment.requireActivity().getIntent().getBooleanExtra("key_from_pending_purchase", false);
        if (!orderCompleteFragmentArgs.getFromPurchaseHistory()) {
            if (booleanExtra) {
                it = L7.U.DL;
            }
            orderCompleteFragment.Q(it);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(OrderCompleteFragmentArgs orderCompleteFragmentArgs, OrderCompleteFragment orderCompleteFragment, PhotoPaymentMethodEnum photoPaymentMethodEnum) {
        if (!orderCompleteFragmentArgs.getFromPurchaseHistory()) {
            orderCompleteFragment.V(photoPaymentMethodEnum);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(OrderCompleteFragmentArgs orderCompleteFragmentArgs, OrderCompleteFragment orderCompleteFragment, PhotoOrderCheckoutResponse response) {
        C4448t.f(response, "response");
        if (!orderCompleteFragmentArgs.getFromPurchaseHistory()) {
            orderCompleteFragment.O(response, orderCompleteFragment.H().s3().e());
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(OrderCompleteFragmentArgs orderCompleteFragmentArgs, OrderCompleteFragment orderCompleteFragment, PhotoOrderPaymentInformation it) {
        C4448t.f(it, "it");
        if (orderCompleteFragmentArgs.getFromPurchaseHistory()) {
            orderCompleteFragment.Q(it.getPhotoOrderCategory());
            orderCompleteFragment.V(it.getSelectedPaymentMethod());
            orderCompleteFragment.O(it.getCheckoutResponse(), it.getSelectedConvenienceStore());
            List<PhotoItem> listE = it.e();
            if (listE == null) {
                listE = C4423q.k();
            }
            p283v8.d.c(orderCompleteFragment.E(), new ActionCreate[]{orderCompleteFragment.G().C(listE), orderCompleteFragment.G().l(true, listE)}, null, null, 6, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(OrderCompleteFragment orderCompleteFragment) {
        orderCompleteFragment.C();
        return G.f62060a;
    }

    private final void O(PhotoOrderCheckoutResponse response, PhotoPaymentConvenienceStore convenienceStore) {
        String strFn;
        String strHn;
        String strIn;
        D().f52166E.setText(response != null ? response.In() : null);
        PhotoAtmResponse photoAtmResponseFn = response != null ? response.Fn() : null;
        PhotoCvsResponse photoCvsResponseGn = response != null ? response.Gn() : null;
        String name = convenienceStore != null ? convenienceStore.getName() : null;
        TextView textView = D().f52168G;
        if (photoAtmResponseFn != null && (strIn = photoAtmResponseFn.In()) != null) {
            name = strIn;
        }
        textView.setText(name);
        TextView textView2 = D().f52163B;
        if (photoAtmResponseFn == null || (strFn = photoAtmResponseFn.Gn()) == null) {
            strFn = photoCvsResponseGn != null ? photoCvsResponseGn.Fn() : null;
        }
        textView2.setText(strFn);
        TextView textView3 = D().f52178z;
        if (photoAtmResponseFn == null || (strHn = photoAtmResponseFn.Fn()) == null) {
            strHn = photoCvsResponseGn != null ? photoCvsResponseGn.Hn() : null;
        }
        textView3.setText(strHn);
        if (photoCvsResponseGn != null) {
            TextView customerNumberOrTransferUrl = D().f52163B;
            C4448t.e(customerNumberOrTransferUrl, "customerNumberOrTransferUrl");
            f1.c(customerNumberOrTransferUrl, R$style.B3B3);
        }
    }

    private final void Q(final L7.U category) {
        final PhotoPurchaseHistoryListFragmentArgs photoPurchaseHistoryListFragmentArgs = new PhotoPurchaseHistoryListFragmentArgs(true);
        OrderCompleteFragmentArgs.Companion companion = OrderCompleteFragmentArgs.INSTANCE;
        Bundle arguments = getArguments();
        C4448t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        final OrderCompleteFragmentArgs orderCompleteFragmentArgsA = companion.a(arguments);
        int i10 = a.f45801a[category.ordinal()];
        if (i10 == 1) {
            LinkTextView linkTextView = D().f52164C;
            linkTextView.setText(getString(R$string.label_online_photo_cd_buy_message));
            linkTextView.s(R$string.label_online_photo_cd_buy_message_link_string, R$color.f37725b3, false, new Ka.a() { // from class: R9.f
                @Override // Ka.a
                public final Object invoke() {
                    return OrderCompleteFragment.R(this.f10882a, photoPurchaseHistoryListFragmentArgs, orderCompleteFragmentArgsA, category);
                }
            });
            ImageView cdImage = D().f52177y;
            C4448t.e(cdImage, "cdImage");
            cdImage.setVisibility(8);
            Button buttonCdBuy = D().f52175w;
            C4448t.e(buttonCdBuy, "buttonCdBuy");
            buttonCdBuy.setVisibility(8);
            return;
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        LinkTextView linkTextView2 = D().f52164C;
        linkTextView2.setText(getString(R$string.label_online_photo_download_buy_message));
        LinkTextView.t(linkTextView2, R$string.label_days_download_possible, R$color.f37732o2, false, null, 8, null);
        LinkTextView linkTextView3 = D().f52167F;
        linkTextView3.setText(getString(R$string.label_online_photo_download_buy_attention_message));
        linkTextView3.s(R$string.label_online_photo_cd_buy_message_link_string, R$color.f37725b3, false, new Ka.a() { // from class: R9.g
            @Override // Ka.a
            public final Object invoke() {
                return OrderCompleteFragment.T(this.f10887a, photoPurchaseHistoryListFragmentArgs, orderCompleteFragmentArgsA, category);
            }
        });
        LinkTextView paymentDueMessage = D().f52167F;
        C4448t.e(paymentDueMessage, "paymentDueMessage");
        paymentDueMessage.setVisibility(0);
        Button buttonCdBuy2 = D().f52175w;
        C4448t.e(buttonCdBuy2, "buttonCdBuy");
        buttonCdBuy2.setOnClickListener(new e());
        ImageView cdImage2 = D().f52177y;
        C4448t.e(cdImage2, "cdImage");
        C4369e0 c4369e0 = C4369e0.f46862a;
        cdImage2.setVisibility(c4369e0.c() ? 0 : 8);
        Button buttonCdBuy3 = D().f52175w;
        C4448t.e(buttonCdBuy3, "buttonCdBuy");
        buttonCdBuy3.setVisibility(c4369e0.c() ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(OrderCompleteFragment orderCompleteFragment, PhotoPurchaseHistoryListFragmentArgs photoPurchaseHistoryListFragmentArgs, OrderCompleteFragmentArgs orderCompleteFragmentArgs, L7.U u10) {
        O1.d.a(orderCompleteFragment).M(R$id.action_orderCompleteFragment_to_photoPurchaseHistoryListFragment, photoPurchaseHistoryListFragmentArgs.b());
        if (orderCompleteFragmentArgs.getFromPurchaseHistory()) {
            p283v8.d.c(orderCompleteFragment.E(), new ActionCreate[]{orderCompleteFragment.G().k(1), orderCompleteFragment.G().A(), orderCompleteFragment.G().o()}, null, null, 6, null);
        } else {
            p283v8.d.c(orderCompleteFragment.E(), new ActionCreate[]{orderCompleteFragment.G().m0(u10, orderCompleteFragment.H().J2().e(), orderCompleteFragment.H().u3().e(), orderCompleteFragment.H().s3().e(), orderCompleteFragment.H().v3().e()), orderCompleteFragment.G().t(), orderCompleteFragment.G().k(1), orderCompleteFragment.G().A(), orderCompleteFragment.G().o()}, null, null, 6, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T(OrderCompleteFragment orderCompleteFragment, PhotoPurchaseHistoryListFragmentArgs photoPurchaseHistoryListFragmentArgs, OrderCompleteFragmentArgs orderCompleteFragmentArgs, L7.U u10) {
        O1.d.a(orderCompleteFragment).M(R$id.action_orderCompleteFragment_to_photoPurchaseHistoryListFragment, photoPurchaseHistoryListFragmentArgs.b());
        if (orderCompleteFragmentArgs.getFromPurchaseHistory()) {
            p283v8.d.c(orderCompleteFragment.E(), new ActionCreate[]{orderCompleteFragment.G().k(1), orderCompleteFragment.G().A(), orderCompleteFragment.G().o()}, null, null, 6, null);
        } else {
            p283v8.d.c(orderCompleteFragment.E(), new ActionCreate[]{orderCompleteFragment.G().m0(u10, orderCompleteFragment.H().J2().e(), orderCompleteFragment.H().u3().e(), orderCompleteFragment.H().s3().e(), orderCompleteFragment.H().v3().e()), orderCompleteFragment.G().t(), orderCompleteFragment.G().k(1), orderCompleteFragment.G().A(), orderCompleteFragment.G().o()}, null, null, 6, null);
        }
        return G.f62060a;
    }

    private final void V(PhotoPaymentMethodEnum method) {
        int i10 = method == null ? -1 : a.f45802b[method.ordinal()];
        if (i10 == 1) {
            W();
            D().f52174M.setText(getString(R$string.label_convenience_store));
            D().f52172K.setText(getString(R$string.label_payment_slip_url));
            D().f52171J.setText(getString(R$string.label_reception_number));
            return;
        }
        if (i10 != 2) {
            return;
        }
        W();
        D().f52174M.setText(getString(R$string.label_receipt_authority_number));
        D().f52172K.setText(getString(R$string.label_customer_number));
        D().f52171J.setText(getString(R$string.label_confirmation_number));
    }

    private final void W() {
        LinkTextView linkTextView = D().f52167F;
        linkTextView.setText(getString(R$string.label_online_photo_payment_due_message));
        LinkTextView.t(linkTextView, R$string.label_online_photo_payment_due_attention_point_message, R$color.f37732o2, false, null, 8, null);
        LinkTextView paymentDueMessage = D().f52167F;
        C4448t.e(paymentDueMessage, "paymentDueMessage");
        paymentDueMessage.setVisibility(0);
        Space space = D().f52169H;
        C4448t.e(space, "space");
        space.setVisibility(0);
        TableLayout tableLayout = D().f52170I;
        C4448t.e(tableLayout, "tableLayout");
        tableLayout.setVisibility(0);
        D().f52173L.setText(getString(R$string.label_order_no));
    }

    public final H5 D() {
        H5 h10 = this.binding;
        if (h10 != null) {
            return h10;
        }
        C4448t.w("binding");
        return null;
    }

    public final p283v8.d E() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U F() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final H3 G() {
        H3 h10 = this.sharedActionCreator;
        if (h10 != null) {
            return h10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final PhotoScreenStore H() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public final void N(H5 h10) {
        C4448t.f(h10, "<set-?>");
        this.binding = h10;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        OrderCompleteFragmentArgs.Companion companion = OrderCompleteFragmentArgs.INSTANCE;
        Bundle arguments = getArguments();
        C4448t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        final OrderCompleteFragmentArgs orderCompleteFragmentArgsA = companion.a(arguments);
        LiveData<L7.U> liveDataA3 = H().a3();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataA3, viewLifecycleOwner, new l() { // from class: R9.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderCompleteFragment.I(this.f10870a, orderCompleteFragmentArgsA, (L7.U) obj);
            }
        });
        LiveData<PhotoPaymentMethodEnum> liveDataU3 = H().u3();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataU3, viewLifecycleOwner2, new l() { // from class: R9.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderCompleteFragment.J(orderCompleteFragmentArgsA, this, (PhotoPaymentMethodEnum) obj);
            }
        });
        LiveData<PhotoOrderCheckoutResponse> liveDataJ2 = H().J2();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataJ2, viewLifecycleOwner3, new l() { // from class: R9.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderCompleteFragment.K(orderCompleteFragmentArgsA, this, (PhotoOrderCheckoutResponse) obj);
            }
        });
        LiveData<PhotoOrderPaymentInformation> liveDataX3 = H().x3();
        InterfaceC2340m viewLifecycleOwner4 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        A0.z(liveDataX3, viewLifecycleOwner4, new l() { // from class: R9.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderCompleteFragment.L(orderCompleteFragmentArgsA, this, (PhotoOrderPaymentInformation) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        N(H5.D(inflater));
        U.x1(F(), "Onlinephoto_Order_Completed", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PHOTO_COMPLETE_ORDER);
        OrderCompleteFragmentArgs.Companion companion = OrderCompleteFragmentArgs.INSTANCE;
        Bundle arguments = getArguments();
        C4448t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        OrderCompleteFragmentArgs orderCompleteFragmentArgsA = companion.a(arguments);
        if (orderCompleteFragmentArgsA.getFromReorder() && !orderCompleteFragmentArgsA.getFromOrderCompleteCdBuyButton()) {
            p283v8.d.c(E(), new ActionCreate[]{G().q(true)}, null, null, 6, null);
        }
        p283v8.d.c(E(), new ActionCreate[]{G().I(null), G().x()}, null, null, 6, null);
        View viewO = D().o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        TextView customerNumberOrTransferUrl = D().f52163B;
        C4448t.e(customerNumberOrTransferUrl, "customerNumberOrTransferUrl");
        customerNumberOrTransferUrl.setOnClickListener(new b());
        Button buttonClose = D().f52176x;
        C4448t.e(buttonClose, "buttonClose");
        buttonClose.setOnClickListener(new c());
        H.a(this, new Ka.a() { // from class: R9.a
            @Override // Ka.a
            public final Object invoke() {
                return OrderCompleteFragment.M(this.f10868a);
            }
        });
    }
}
