package jp.tokyodisneyresort.portalapp.ui.photo.purchase;

import Ka.l;
import Ta.j;
import Ta.m;
import Ua.s;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.databinding.f;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import com.disney.id.android.Guest;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.purchase.DeliveryTimeFragment;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p159m0.W;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.L4;
import p283v8.ActionCreate;
import p283v8.d;
import p296w8.H3;
import p311xa.A0;
import p337za.G;

/* JADX INFO: compiled from: DeliveryTimeFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010;\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010C\u001a\u00020<8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006H"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/purchase/DeliveryTimeFragment;", "La7/b;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoDeliveryTimeBand;", Guest.DATA, "Landroid/widget/RadioButton;", "v", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoDeliveryTimeBand;)Landroid/widget/RadioButton;", "", "deliveryTimeName", "Lza/G;", "E", "(Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lv8/d;", "b", "Lv8/d;", "x", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "c", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "A", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lw8/H3;", "d", "Lw8/H3;", "z", "()Lw8/H3;", "setSharedActionCreator", "(Lw8/H3;)V", "sharedActionCreator", "Ls7/U;", "e", "Ls7/U;", "y", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Lt7/L4;", "f", "Lt7/L4;", "w", "()Lt7/L4;", "F", "(Lt7/L4;)V", "binding", "g", "Landroid/view/LayoutInflater;", "h", "Landroid/view/ViewGroup;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeliveryTimeFragment extends p008a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public d dispatcher;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PhotoScreenStore sharedStore;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public H3 sharedActionCreator;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public L4 binding;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private LayoutInflater inflater;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private ViewGroup container;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Object next;
            String str = (String) C4423q.l0(s.I0(((RadioButton) DeliveryTimeFragment.this.w().f52359x.findViewById(DeliveryTimeFragment.this.w().f52359x.getCheckedRadioButtonId())).getText().toString(), new String[]{"\n"}, false, 0, 6, null));
            List<PhotoDeliveryTimeBand> listE = DeliveryTimeFragment.this.A().L2().e();
            if (listE != null) {
                Iterator<T> it = listE.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!C4448t.a(((PhotoDeliveryTimeBand) next).getName(), str));
                PhotoDeliveryTimeBand photoDeliveryTimeBand = (PhotoDeliveryTimeBand) next;
                if (photoDeliveryTimeBand != null) {
                    d.c(DeliveryTimeFragment.this.x(), new ActionCreate[]{DeliveryTimeFragment.this.z().g0(photoDeliveryTimeBand)}, null, null, 6, null);
                }
            }
            O1.d.a(DeliveryTimeFragment.this).R();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            O1.d.a(DeliveryTimeFragment.this).R();
        }
    }

    /* JADX INFO: compiled from: _Sequences.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements l<Object, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f45972a = new c();

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(obj instanceof RadioButton);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C(DeliveryTimeFragment deliveryTimeFragment, List list) {
        RadioGroup radioGroup = deliveryTimeFragment.w().f52359x;
        radioGroup.removeAllViews();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                radioGroup.addView(deliveryTimeFragment.v((PhotoDeliveryTimeBand) it.next()));
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D(DeliveryTimeFragment deliveryTimeFragment, PhotoDeliveryTimeBand it) {
        C4448t.f(it, "it");
        deliveryTimeFragment.E(it.getName());
        return G.f62060a;
    }

    private final void E(String deliveryTimeName) {
        RadioGroup radioGroupDeliveryTime = w().f52359x;
        C4448t.e(radioGroupDeliveryTime, "radioGroupDeliveryTime");
        j<RadioButton> jVarY = m.y(W.a(radioGroupDeliveryTime), c.f45972a);
        C4448t.d(jVarY, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        for (RadioButton radioButton : jVarY) {
            if (C4448t.a((String) C4423q.l0(s.I0(radioButton.getText().toString(), new String[]{"\n"}, false, 0, 6, null)), deliveryTimeName)) {
                radioButton.setChecked(true);
                return;
            }
        }
    }

    private final RadioButton v(PhotoDeliveryTimeBand data) {
        LayoutInflater layoutInflater = this.inflater;
        if (layoutInflater == null) {
            C4448t.w("inflater");
            layoutInflater = null;
        }
        View viewInflate = layoutInflater.inflate(R$layout.view_delivery_time_radio_button, this.container, false);
        C4448t.d(viewInflate, "null cannot be cast to non-null type android.widget.RadioButton");
        RadioButton radioButton = (RadioButton) viewInflate;
        radioButton.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        radioButton.setText(data.getName());
        return radioButton;
    }

    public final PhotoScreenStore A() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public final void F(L4 l10) {
        C4448t.f(l10, "<set-?>");
        this.binding = l10;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData<List<PhotoDeliveryTimeBand>> liveDataL2 = A().L2();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataL2, viewLifecycleOwner, new l() { // from class: Z9.E
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryTimeFragment.C(this.f14214a, (List) obj);
            }
        });
        LiveData<PhotoDeliveryTimeBand> liveDataT3 = A().t3();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataT3, viewLifecycleOwner2, new l() { // from class: Z9.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryTimeFragment.D(this.f14215a, (PhotoDeliveryTimeBand) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        this.inflater = inflater;
        this.container = container;
        F((L4) f.e(inflater, R$layout.fragment_delivery_time, container, false));
        U.x1(y(), "Onlinephoto_Change_DeliveryTime", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PHOTO_SELECT_DELIVERY_TIME);
        return w().o();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        OlcToolbar toolbar = w().f52360y;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        TextView change = w().f52358w;
        C4448t.e(change, "change");
        change.setOnClickListener(new a());
    }

    public final L4 w() {
        L4 l10 = this.binding;
        if (l10 != null) {
            return l10;
        }
        C4448t.w("binding");
        return null;
    }

    public final d x() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U y() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final H3 z() {
        H3 h10 = this.sharedActionCreator;
        if (h10 != null) {
            return h10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }
}
