package jp.tokyodisneyresort.portalapp.ui.photo.list;

import Ka.l;
import S9.PhotoItem;
import S9.PhotoOrderPaymentInformation;
import S9.R0;
import U7.C1960z0;
import U7.d1;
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
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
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
import jp.tokyodisneyresort.portalapp.utils.C1274c0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p068wa.P0;
import p070x8.C1741h3;
import p079za.G;
import w7.U;
import x7.J5;

/* JADX INFO: compiled from: OrderCompleteFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b!\u0010\"R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010J\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010I¨\u0006K"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/list/OrderCompleteFragment;", "Le7/b;", "<init>", "()V", "Lza/G;", "Y", "C", "LO7/U;", "category", "R", "(LO7/U;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "method", "X", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;", "response", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;", "convenienceStore", "Q", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lx7/J5;", "b", "Lx7/J5;", "D", "()Lx7/J5;", "P", "(Lx7/J5;)V", "binding", "Lw8/d;", "c", "Lw8/d;", "F", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "J", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lx8/h3;", "e", "Lx8/h3;", "H", "()Lx8/h3;", "setSharedActionCreator", "(Lx8/h3;)V", "sharedActionCreator", "Lw7/U;", "f", "Lw7/U;", "G", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class OrderCompleteFragment extends e7.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public J5 binding;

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

    /* JADX INFO: compiled from: OrderCompleteFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[O7.U.values().length];
            try {
                iArr[O7.U.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[O7.U.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
            int[] iArr2 = new int[PhotoPaymentMethodEnum.values().length];
            try {
                iArr2[PhotoPaymentMethodEnum.g.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PhotoPaymentMethodEnum.h.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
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
            PhotoCvsResponse photoCvsResponseAn;
            String strZm;
            PhotoOrderCheckoutResponse photoOrderCheckoutResponse = (PhotoOrderCheckoutResponse) OrderCompleteFragment.this.J().J2().e();
            if (photoOrderCheckoutResponse == null || (photoCvsResponseAn = photoOrderCheckoutResponse.an()) == null || (strZm = photoCvsResponseAn.Zm()) == null) {
                return;
            }
            P0 p0 = P0.a;
            Context contextRequireContext = OrderCompleteFragment.this.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            p0.m(contextRequireContext, strZm, OrderCompleteFragment.this.new d());
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OrderCompleteFragment.this.C();
        }
    }

    /* JADX INFO: compiled from: OrderCompleteFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class d implements l<Intent, G> {
        d() {
        }

        public final void a(Intent intent) {
            C1346t.f(intent, "intent");
            OrderCompleteFragment.this.startActivity(intent);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(Intent intent) {
            a(intent);
            return G.a;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            p066w8.d.c(OrderCompleteFragment.this.F(), new ActionCreate[]{OrderCompleteFragment.this.H().t()}, null, null, 6, null);
            P1.d.a(OrderCompleteFragment.this).M(R.id.action_orderCompleteFragment_to_orderConfirmationFragment, new OrderConfirmationFragmentArgs(true, true, true).d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C() {
        if (C1346t.a(J().G3().e(), Boolean.TRUE)) {
            P1.d.a(this).M(R.id.action_orderCompleteFragment_to_orderDetailFragment, new OrderDetailFragmentArgs(true).b());
        } else {
            P1.d.a(this).L(R.id.action_orderCompleteFragment_to_photoListFragment);
        }
        if (J().a3().e() == O7.U.c) {
            p066w8.d.c(F(), new ActionCreate[]{H().t(), H().m(R0.DOWNLOAD), H().k(1), H().B(), H().q(false), H().p(true)}, null, null, 6, null);
        } else {
            p066w8.d.c(F(), new ActionCreate[]{H().t(), H().k(1), H().B(), H().o(), H().q(false)}, null, null, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(OrderCompleteFragment orderCompleteFragment, OrderCompleteFragmentArgs orderCompleteFragmentArgs, O7.U it) {
        C1346t.f(it, "it");
        boolean booleanExtra = orderCompleteFragment.requireActivity().getIntent().getBooleanExtra("key_from_pending_purchase", false);
        if (!orderCompleteFragmentArgs.getFromPurchaseHistory()) {
            if (booleanExtra) {
                it = O7.U.c;
            }
            orderCompleteFragment.R(it);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(OrderCompleteFragmentArgs orderCompleteFragmentArgs, OrderCompleteFragment orderCompleteFragment, PhotoPaymentMethodEnum photoPaymentMethodEnum) {
        if (!orderCompleteFragmentArgs.getFromPurchaseHistory()) {
            orderCompleteFragment.X(photoPaymentMethodEnum);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(OrderCompleteFragmentArgs orderCompleteFragmentArgs, OrderCompleteFragment orderCompleteFragment, PhotoOrderCheckoutResponse response) {
        C1346t.f(response, "response");
        if (!orderCompleteFragmentArgs.getFromPurchaseHistory()) {
            orderCompleteFragment.Q(response, (PhotoPaymentConvenienceStore) orderCompleteFragment.J().s3().e());
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(OrderCompleteFragmentArgs orderCompleteFragmentArgs, OrderCompleteFragment orderCompleteFragment, PhotoOrderPaymentInformation it) {
        C1346t.f(it, "it");
        if (orderCompleteFragmentArgs.getFromPurchaseHistory()) {
            orderCompleteFragment.R(it.getPhotoOrderCategory());
            orderCompleteFragment.X(it.getSelectedPaymentMethod());
            orderCompleteFragment.Q(it.getCheckoutResponse(), it.getSelectedConvenienceStore());
            List<PhotoItem> listE = it.e();
            if (listE == null) {
                listE = C1321q.k();
            }
            p066w8.d.c(orderCompleteFragment.F(), new ActionCreate[]{orderCompleteFragment.H().D(listE), orderCompleteFragment.H().l(true, listE)}, null, null, 6, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O(OrderCompleteFragment orderCompleteFragment) {
        orderCompleteFragment.C();
        return G.a;
    }

    private final void Q(PhotoOrderCheckoutResponse response, PhotoPaymentConvenienceStore convenienceStore) {
        String strZm;
        String strBn;
        String strCn;
        D().E.setText(response != null ? response.cn() : null);
        PhotoAtmResponse photoAtmResponseZm = response != null ? response.Zm() : null;
        PhotoCvsResponse photoCvsResponseAn = response != null ? response.an() : null;
        String name = convenienceStore != null ? convenienceStore.getName() : null;
        TextView textView = D().G;
        if (photoAtmResponseZm != null && (strCn = photoAtmResponseZm.cn()) != null) {
            name = strCn;
        }
        textView.setText(name);
        TextView textView2 = D().B;
        if (photoAtmResponseZm == null || (strZm = photoAtmResponseZm.an()) == null) {
            strZm = photoCvsResponseAn != null ? photoCvsResponseAn.Zm() : null;
        }
        textView2.setText(strZm);
        TextView textView3 = D().z;
        if (photoAtmResponseZm == null || (strBn = photoAtmResponseZm.Zm()) == null) {
            strBn = photoCvsResponseAn != null ? photoCvsResponseAn.bn() : null;
        }
        textView3.setText(strBn);
        if (photoCvsResponseAn != null) {
            TextView customerNumberOrTransferUrl = D().B;
            C1346t.e(customerNumberOrTransferUrl, "customerNumberOrTransferUrl");
            d1.c(customerNumberOrTransferUrl, R.style.B3B3);
        }
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [android.widget.TextView, jp.tokyodisneyresort.portalapp.ui.common.LinkTextView] */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.widget.TextView, jp.tokyodisneyresort.portalapp.ui.common.LinkTextView] */
    /* JADX WARN: Type inference failed for: r3v8, types: [android.widget.TextView, jp.tokyodisneyresort.portalapp.ui.common.LinkTextView] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void R(final O7.U category) {
        final PhotoPurchaseHistoryListFragmentArgs photoPurchaseHistoryListFragmentArgs = new PhotoPurchaseHistoryListFragmentArgs(true);
        OrderCompleteFragmentArgs.Companion companion = OrderCompleteFragmentArgs.INSTANCE;
        Bundle arguments = getArguments();
        C1346t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        final OrderCompleteFragmentArgs orderCompleteFragmentArgsA = companion.a(arguments);
        int i = a.a[category.ordinal()];
        if (i == 1) {
            ?? r3 = D().C;
            r3.setText(getString(R.string.label_online_photo_cd_buy_message));
            r3.s(R.string.label_online_photo_cd_buy_message_link_string, R.color.b3, false, new Ka.a() { // from class: S9.f
                @Override // Ka.a
                public final Object invoke() {
                    return OrderCompleteFragment.S(this.a, photoPurchaseHistoryListFragmentArgs, orderCompleteFragmentArgsA, category);
                }
            });
            ImageView cdImage = D().y;
            C1346t.e(cdImage, "cdImage");
            cdImage.setVisibility(8);
            Button buttonCdBuy = D().w;
            C1346t.e(buttonCdBuy, "buttonCdBuy");
            buttonCdBuy.setVisibility(8);
            return;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        ?? r10 = D().C;
        r10.setText(getString(R.string.label_online_photo_download_buy_message));
        LinkTextView.t(r10, R.string.label_days_download_possible, R.color.o2, false, null, 8, null);
        ?? r4 = D().F;
        r4.setText(getString(R.string.label_online_photo_download_buy_attention_message));
        r4.s(R.string.label_online_photo_cd_buy_message_link_string, R.color.b3, false, new Ka.a() { // from class: S9.g
            @Override // Ka.a
            public final Object invoke() {
                return OrderCompleteFragment.V(this.a, photoPurchaseHistoryListFragmentArgs, orderCompleteFragmentArgsA, category);
            }
        });
        AppCompatTextView paymentDueMessage = D().F;
        C1346t.e(paymentDueMessage, "paymentDueMessage");
        paymentDueMessage.setVisibility(0);
        Button buttonCdBuy2 = D().w;
        C1346t.e(buttonCdBuy2, "buttonCdBuy");
        buttonCdBuy2.setOnClickListener(new e());
        ImageView cdImage2 = D().y;
        C1346t.e(cdImage2, "cdImage");
        C1274c0 c1274c0 = C1274c0.a;
        cdImage2.setVisibility(c1274c0.c() ? 0 : 8);
        Button buttonCdBuy3 = D().w;
        C1346t.e(buttonCdBuy3, "buttonCdBuy");
        buttonCdBuy3.setVisibility(c1274c0.c() ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S(OrderCompleteFragment orderCompleteFragment, PhotoPurchaseHistoryListFragmentArgs photoPurchaseHistoryListFragmentArgs, OrderCompleteFragmentArgs orderCompleteFragmentArgs, O7.U u) {
        P1.d.a(orderCompleteFragment).M(R.id.action_orderCompleteFragment_to_photoPurchaseHistoryListFragment, photoPurchaseHistoryListFragmentArgs.b());
        if (orderCompleteFragmentArgs.getFromPurchaseHistory()) {
            p066w8.d.c(orderCompleteFragment.F(), new ActionCreate[]{orderCompleteFragment.H().k(1), orderCompleteFragment.H().B(), orderCompleteFragment.H().o()}, null, null, 6, null);
        } else {
            p066w8.d.c(orderCompleteFragment.F(), new ActionCreate[]{orderCompleteFragment.H().l0(u, (PhotoOrderCheckoutResponse) orderCompleteFragment.J().J2().e(), (PhotoPaymentMethodEnum) orderCompleteFragment.J().u3().e(), (PhotoPaymentConvenienceStore) orderCompleteFragment.J().s3().e(), (List) orderCompleteFragment.J().v3().e()), orderCompleteFragment.H().t(), orderCompleteFragment.H().k(1), orderCompleteFragment.H().B(), orderCompleteFragment.H().o()}, null, null, 6, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(OrderCompleteFragment orderCompleteFragment, PhotoPurchaseHistoryListFragmentArgs photoPurchaseHistoryListFragmentArgs, OrderCompleteFragmentArgs orderCompleteFragmentArgs, O7.U u) {
        P1.d.a(orderCompleteFragment).M(R.id.action_orderCompleteFragment_to_photoPurchaseHistoryListFragment, photoPurchaseHistoryListFragmentArgs.b());
        if (orderCompleteFragmentArgs.getFromPurchaseHistory()) {
            p066w8.d.c(orderCompleteFragment.F(), new ActionCreate[]{orderCompleteFragment.H().k(1), orderCompleteFragment.H().B(), orderCompleteFragment.H().o()}, null, null, 6, null);
        } else {
            p066w8.d.c(orderCompleteFragment.F(), new ActionCreate[]{orderCompleteFragment.H().l0(u, (PhotoOrderCheckoutResponse) orderCompleteFragment.J().J2().e(), (PhotoPaymentMethodEnum) orderCompleteFragment.J().u3().e(), (PhotoPaymentConvenienceStore) orderCompleteFragment.J().s3().e(), (List) orderCompleteFragment.J().v3().e()), orderCompleteFragment.H().t(), orderCompleteFragment.H().k(1), orderCompleteFragment.H().B(), orderCompleteFragment.H().o()}, null, null, 6, null);
        }
        return G.a;
    }

    private final void X(PhotoPaymentMethodEnum method) {
        int i = method == null ? -1 : a.b[method.ordinal()];
        if (i == 1) {
            Y();
            D().M.setText(getString(R.string.label_convenience_store));
            D().K.setText(getString(R.string.label_payment_slip_url));
            D().J.setText(getString(R.string.label_reception_number));
            return;
        }
        if (i != 2) {
            return;
        }
        Y();
        D().M.setText(getString(R.string.label_receipt_authority_number));
        D().K.setText(getString(R.string.label_customer_number));
        D().J.setText(getString(R.string.label_confirmation_number));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.widget.TextView, jp.tokyodisneyresort.portalapp.ui.common.LinkTextView] */
    private final void Y() {
        ?? r1 = D().F;
        r1.setText(getString(R.string.label_online_photo_payment_due_message));
        LinkTextView.t(r1, R.string.label_online_photo_payment_due_attention_point_message, R.color.o2, false, null, 8, null);
        AppCompatTextView paymentDueMessage = D().F;
        C1346t.e(paymentDueMessage, "paymentDueMessage");
        paymentDueMessage.setVisibility(0);
        Space space = D().H;
        C1346t.e(space, "space");
        space.setVisibility(0);
        TableLayout tableLayout = D().I;
        C1346t.e(tableLayout, "tableLayout");
        tableLayout.setVisibility(0);
        D().L.setText(getString(R.string.label_order_no));
    }

    public final J5 D() {
        J5 j5 = this.binding;
        if (j5 != null) {
            return j5;
        }
        C1346t.w("binding");
        return null;
    }

    public final p066w8.d F() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U G() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final C1741h3 H() {
        C1741h3 c1741h3 = this.sharedActionCreator;
        if (c1741h3 != null) {
            return c1741h3;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final PhotoScreenStore J() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public final void P(J5 j5) {
        C1346t.f(j5, "<set-?>");
        this.binding = j5;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        OrderCompleteFragmentArgs.Companion companion = OrderCompleteFragmentArgs.INSTANCE;
        Bundle arguments = getArguments();
        C1346t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        final OrderCompleteFragmentArgs orderCompleteFragmentArgsA = companion.a(arguments);
        LiveData<O7.U> liveDataA3 = J().a3();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA3, viewLifecycleOwner, new l() { // from class: S9.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderCompleteFragment.K(this.a, orderCompleteFragmentArgsA, (O7.U) obj);
            }
        });
        LiveData<PhotoPaymentMethodEnum> liveDataU3 = J().u3();
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataU3, viewLifecycleOwner2, new l() { // from class: S9.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderCompleteFragment.L(orderCompleteFragmentArgsA, this, (PhotoPaymentMethodEnum) obj);
            }
        });
        LiveData<PhotoOrderCheckoutResponse> liveDataJ2 = J().J2();
        m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataJ2, viewLifecycleOwner3, new l() { // from class: S9.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderCompleteFragment.M(orderCompleteFragmentArgsA, this, (PhotoOrderCheckoutResponse) obj);
            }
        });
        LiveData<PhotoOrderPaymentInformation> liveDataX3 = J().x3();
        m viewLifecycleOwner4 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataX3, viewLifecycleOwner4, new l() { // from class: S9.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderCompleteFragment.N(orderCompleteFragmentArgsA, this, (PhotoOrderPaymentInformation) obj);
            }
        });
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        P(J5.D(inflater));
        G().w1("Onlinephoto_Order_Completed");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.v1);
        OrderCompleteFragmentArgs.Companion companion = OrderCompleteFragmentArgs.INSTANCE;
        Bundle arguments = getArguments();
        C1346t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        OrderCompleteFragmentArgs orderCompleteFragmentArgsA = companion.a(arguments);
        if (orderCompleteFragmentArgsA.getFromReorder() && !orderCompleteFragmentArgsA.getFromOrderCompleteCdBuyButton()) {
            p066w8.d.c(F(), new ActionCreate[]{H().q(true)}, null, null, 6, null);
        }
        p066w8.d.c(F(), new ActionCreate[]{H().J(null), H().x()}, null, null, 6, null);
        View viewO = D().o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        TextView customerNumberOrTransferUrl = D().B;
        C1346t.e(customerNumberOrTransferUrl, "customerNumberOrTransferUrl");
        customerNumberOrTransferUrl.setOnClickListener(new b());
        Button buttonClose = D().x;
        C1346t.e(buttonClose, "buttonClose");
        buttonClose.setOnClickListener(new c());
        U7.G.a(this, new Ka.a() { // from class: S9.a
            @Override // Ka.a
            public final Object invoke() {
                return OrderCompleteFragment.O(this.a);
            }
        });
    }
}
