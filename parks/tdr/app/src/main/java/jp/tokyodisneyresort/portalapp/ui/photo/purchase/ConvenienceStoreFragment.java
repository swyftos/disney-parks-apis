package jp.tokyodisneyresort.portalapp.ui.photo.purchase;

import Ka.l;
import Ta.j;
import Ta.m;
import U7.C1960z0;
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
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentMethodEnum;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PaymentMethodsChangeFragmentArgs;
import jp.tokyodisneyresort.portalapp.ui.photo.purchase.ConvenienceStoreFragment;
import n0.W;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.d;
import p070x8.C1741h3;
import p079za.G;
import w7.U;
import x7.L4;

/* JADX INFO: compiled from: ConvenienceStoreFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00107\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010?\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010G\u001a\u00020@8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006P"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/purchase/ConvenienceStoreFragment;", "Le7/b;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;", "data", "Landroid/widget/RadioButton;", "y", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;)Landroid/widget/RadioButton;", "", "convenienceStoreName", "Lza/G;", "N", "(Ljava/lang/String;)V", "", "hasConvenienceStore", "M", "(Z)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lw8/d;", "b", "Lw8/d;", "B", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "c", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "G", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lx8/h3;", "d", "Lx8/h3;", "F", "()Lx8/h3;", "setSharedActionCreator", "(Lx8/h3;)V", "sharedActionCreator", "Lw7/U;", "e", "Lw7/U;", "C", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lx7/L4;", "f", "Lx7/L4;", "A", "()Lx7/L4;", "O", "(Lx7/L4;)V", "binding", "g", "Landroid/view/LayoutInflater;", "D", "()Landroid/view/LayoutInflater;", "P", "(Landroid/view/LayoutInflater;)V", "h", "Landroid/view/ViewGroup;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class ConvenienceStoreFragment extends e7.b {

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
    public L4 binding;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public LayoutInflater inflater;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private ViewGroup container;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ConvenienceStoreFragment convenienceStoreFragment = ConvenienceStoreFragment.this;
            convenienceStoreFragment.M(convenienceStoreFragment.G().s3().e() != null);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ PhotoPaymentConvenienceStore b;

        public b(PhotoPaymentConvenienceStore photoPaymentConvenienceStore) {
            this.b = photoPaymentConvenienceStore;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ConvenienceStoreFragmentArgs.Companion companion = ConvenienceStoreFragmentArgs.INSTANCE;
            Bundle arguments = ConvenienceStoreFragment.this.getArguments();
            C1346t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
            if (companion.a(arguments).getNeedCvsPaymentMethod()) {
                d.c(ConvenienceStoreFragment.this.B(), new ActionCreate[]{ConvenienceStoreFragment.this.F().e0(this.b), ConvenienceStoreFragment.this.F().g0(PhotoPaymentMethodEnum.g)}, null, null, 6, null);
            } else {
                d.c(ConvenienceStoreFragment.this.B(), new ActionCreate[]{ConvenienceStoreFragment.this.F().e0(this.b)}, null, null, 6, null);
            }
            ConvenienceStoreFragment.this.M(true);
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
    public static final G H(ConvenienceStoreFragment convenienceStoreFragment, List list) {
        RadioGroup radioGroup = convenienceStoreFragment.A().x;
        radioGroup.removeAllViews();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                radioGroup.addView(convenienceStoreFragment.y((PhotoPaymentConvenienceStore) it.next()));
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(ConvenienceStoreFragment convenienceStoreFragment, PhotoPaymentConvenienceStore store) {
        C1346t.f(store, "store");
        convenienceStoreFragment.A().w.setEnabled(true);
        convenienceStoreFragment.N(store.getName());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(ConvenienceStoreFragment convenienceStoreFragment, RadioGroup group, int i) {
        Object next;
        C1346t.f(group, "group");
        String string = ((RadioButton) group.findViewById(i)).getText().toString();
        List list = (List) convenienceStoreFragment.G().X2().e();
        if (list != null) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!C1346t.a(((PhotoPaymentConvenienceStore) next).getName(), string));
            PhotoPaymentConvenienceStore photoPaymentConvenienceStore = (PhotoPaymentConvenienceStore) next;
            if (photoPaymentConvenienceStore != null) {
                TextView next2 = convenienceStoreFragment.A().w;
                C1346t.e(next2, "next");
                next2.setOnClickListener(convenienceStoreFragment.new b(photoPaymentConvenienceStore));
                convenienceStoreFragment.A().w.setEnabled(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(ConvenienceStoreFragment convenienceStoreFragment) {
        convenienceStoreFragment.M(convenienceStoreFragment.G().s3().e() != null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M(boolean hasConvenienceStore) {
        ConvenienceStoreFragmentArgs.Companion companion = ConvenienceStoreFragmentArgs.INSTANCE;
        Bundle arguments = getArguments();
        C1346t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        if (companion.a(arguments).getFromPaymentMethodsChange()) {
            P1.d.a(this).M(R.id.action_convenienceStoreFragment_to_paymentMethodsChangeFragment, new PaymentMethodsChangeFragmentArgs(hasConvenienceStore ? PhotoPaymentMethodEnum.g : null, false, 2, null).c());
        } else {
            P1.d.a(this).R();
        }
    }

    private final void N(String convenienceStoreName) {
        RadioGroup radioGroupConvenienceStore = A().x;
        C1346t.e(radioGroupConvenienceStore, "radioGroupConvenienceStore");
        j<RadioButton> jVarY = m.y(W.a(radioGroupConvenienceStore), c.a);
        C1346t.d(jVarY, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        for (RadioButton radioButton : jVarY) {
            if (C1346t.a(radioButton.getText().toString(), convenienceStoreName)) {
                radioButton.setChecked(true);
                return;
            }
        }
    }

    private final RadioButton y(PhotoPaymentConvenienceStore data) {
        View viewInflate = D().inflate(R.layout.view_convenience_store_radio_button, this.container, false);
        C1346t.d(viewInflate, "null cannot be cast to non-null type android.widget.RadioButton");
        RadioButton radioButton = (RadioButton) viewInflate;
        radioButton.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        radioButton.setText(data.getName());
        return radioButton;
    }

    public final L4 A() {
        L4 l4 = this.binding;
        if (l4 != null) {
            return l4;
        }
        C1346t.w("binding");
        return null;
    }

    public final d B() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U C() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final LayoutInflater D() {
        LayoutInflater layoutInflater = this.inflater;
        if (layoutInflater != null) {
            return layoutInflater;
        }
        C1346t.w("inflater");
        return null;
    }

    public final C1741h3 F() {
        C1741h3 c1741h3 = this.sharedActionCreator;
        if (c1741h3 != null) {
            return c1741h3;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final PhotoScreenStore G() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public final void O(L4 l4) {
        C1346t.f(l4, "<set-?>");
        this.binding = l4;
    }

    public final void P(LayoutInflater layoutInflater) {
        C1346t.f(layoutInflater, "<set-?>");
        this.inflater = layoutInflater;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        A().w.setEnabled(false);
        LiveData<List<PhotoPaymentConvenienceStore>> liveDataX2 = G().X2();
        androidx.lifecycle.m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataX2, viewLifecycleOwner, new l() { // from class: aa.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ConvenienceStoreFragment.H(this.a, (List) obj);
            }
        });
        LiveData<PhotoPaymentConvenienceStore> liveDataS3 = G().s3();
        androidx.lifecycle.m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataS3, viewLifecycleOwner2, new l() { // from class: aa.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ConvenienceStoreFragment.J(this.a, (PhotoPaymentConvenienceStore) obj);
            }
        });
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        P(inflater);
        this.container = container;
        O((L4) f.e(inflater, R.layout.fragment_convenience_store_prepaid, container, false));
        C().w1("Onlinephoto_ConvenienceSelect");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.z1);
        return A().o();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        OlcToolbar toolbar = A().y;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new a());
        A().x.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: aa.c
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i) {
                ConvenienceStoreFragment.K(this.a, radioGroup, i);
            }
        });
        U7.G.a(this, new Ka.a() { // from class: aa.d
            @Override // Ka.a
            public final Object invoke() {
                return ConvenienceStoreFragment.L(this.a);
            }
        });
    }
}
