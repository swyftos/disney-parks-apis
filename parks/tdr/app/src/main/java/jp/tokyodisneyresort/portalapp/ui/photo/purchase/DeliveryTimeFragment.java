package jp.tokyodisneyresort.portalapp.ui.photo.purchase;

import Ka.l;
import Ta.j;
import Ta.m;
import U7.C1960z0;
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
import androidx.lifecycle.LiveData;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.purchase.DeliveryTimeFragment;
import n0.W;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.d;
import p070x8.C1741h3;
import p079za.G;
import w7.U;
import x7.N4;

/* JADX INFO: compiled from: DeliveryTimeFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010;\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010C\u001a\u00020<8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006H"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/purchase/DeliveryTimeFragment;", "Le7/b;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoDeliveryTimeBand;", "data", "Landroid/widget/RadioButton;", "v", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoDeliveryTimeBand;)Landroid/widget/RadioButton;", "", "deliveryTimeName", "Lza/G;", "F", "(Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lw8/d;", "b", "Lw8/d;", "x", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "c", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "B", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lx8/h3;", "d", "Lx8/h3;", "A", "()Lx8/h3;", "setSharedActionCreator", "(Lx8/h3;)V", "sharedActionCreator", "Lw7/U;", "e", "Lw7/U;", "y", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lx7/N4;", "f", "Lx7/N4;", "w", "()Lx7/N4;", "G", "(Lx7/N4;)V", "binding", "g", "Landroid/view/LayoutInflater;", "h", "Landroid/view/ViewGroup;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class DeliveryTimeFragment extends e7.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @o7.a
    public d dispatcher;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public PhotoScreenStore sharedStore;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public C1741h3 sharedActionCreator;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public N4 binding;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private LayoutInflater inflater;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private ViewGroup container;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Object next;
            String str = (String) C1321q.l0(s.I0(((RadioButton) DeliveryTimeFragment.this.w().x.findViewById(DeliveryTimeFragment.this.w().x.getCheckedRadioButtonId())).getText().toString(), new String[]{"\n"}, false, 0, 6, null));
            List list = (List) DeliveryTimeFragment.this.B().L2().e();
            if (list != null) {
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!C1346t.a(((PhotoDeliveryTimeBand) next).getName(), str));
                PhotoDeliveryTimeBand photoDeliveryTimeBand = (PhotoDeliveryTimeBand) next;
                if (photoDeliveryTimeBand != null) {
                    d.c(DeliveryTimeFragment.this.x(), new ActionCreate[]{DeliveryTimeFragment.this.A().f0(photoDeliveryTimeBand)}, null, null, 6, null);
                }
            }
            P1.d.a(DeliveryTimeFragment.this).R();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            P1.d.a(DeliveryTimeFragment.this).R();
        }
    }

    /* JADX INFO: compiled from: _Sequences.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements l<Object, Boolean> {
        public static final c a = new c();

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(obj instanceof RadioButton);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C(DeliveryTimeFragment deliveryTimeFragment, List list) {
        RadioGroup radioGroup = deliveryTimeFragment.w().x;
        radioGroup.removeAllViews();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                radioGroup.addView(deliveryTimeFragment.v((PhotoDeliveryTimeBand) it.next()));
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D(DeliveryTimeFragment deliveryTimeFragment, PhotoDeliveryTimeBand it) {
        C1346t.f(it, "it");
        deliveryTimeFragment.F(it.getName());
        return G.a;
    }

    private final void F(String deliveryTimeName) {
        RadioGroup radioGroupDeliveryTime = w().x;
        C1346t.e(radioGroupDeliveryTime, "radioGroupDeliveryTime");
        j<RadioButton> jVarY = m.y(W.a(radioGroupDeliveryTime), c.a);
        C1346t.d(jVarY, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        for (RadioButton radioButton : jVarY) {
            if (C1346t.a((String) C1321q.l0(s.I0(radioButton.getText().toString(), new String[]{"\n"}, false, 0, 6, null)), deliveryTimeName)) {
                radioButton.setChecked(true);
                return;
            }
        }
    }

    private final RadioButton v(PhotoDeliveryTimeBand data) {
        LayoutInflater layoutInflater = this.inflater;
        if (layoutInflater == null) {
            C1346t.w("inflater");
            layoutInflater = null;
        }
        View viewInflate = layoutInflater.inflate(R.layout.view_delivery_time_radio_button, this.container, false);
        C1346t.d(viewInflate, "null cannot be cast to non-null type android.widget.RadioButton");
        RadioButton radioButton = (RadioButton) viewInflate;
        radioButton.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        radioButton.setText(data.getName());
        return radioButton;
    }

    public final C1741h3 A() {
        C1741h3 c1741h3 = this.sharedActionCreator;
        if (c1741h3 != null) {
            return c1741h3;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final PhotoScreenStore B() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public final void G(N4 n4) {
        C1346t.f(n4, "<set-?>");
        this.binding = n4;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LiveData<List<PhotoDeliveryTimeBand>> liveDataL2 = B().L2();
        androidx.lifecycle.m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataL2, viewLifecycleOwner, new l() { // from class: aa.E
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryTimeFragment.C(this.a, (List) obj);
            }
        });
        LiveData<PhotoDeliveryTimeBand> liveDataT3 = B().t3();
        androidx.lifecycle.m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataT3, viewLifecycleOwner2, new l() { // from class: aa.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryTimeFragment.D(this.a, (PhotoDeliveryTimeBand) obj);
            }
        });
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        this.inflater = inflater;
        this.container = container;
        G((N4) f.e(inflater, R.layout.fragment_delivery_time, container, false));
        y().w1("Onlinephoto_Change_DeliveryTime");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.u1);
        return w().o();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        OlcToolbar toolbar = w().y;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        TextView change = w().w;
        C1346t.e(change, "change");
        change.setOnClickListener(new a());
    }

    public final N4 w() {
        N4 n4 = this.binding;
        if (n4 != null) {
            return n4;
        }
        C1346t.w("binding");
        return null;
    }

    public final d x() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U y() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }
}
