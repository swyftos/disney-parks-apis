package jp.tokyodisneyresort.portalapp.ui.photo.purchase;

import Ka.l;
import Ta.j;
import Ta.m;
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
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentMethodEnum;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PaymentMethodsChangeFragmentArgs;
import jp.tokyodisneyresort.portalapp.ui.photo.purchase.ConvenienceStoreFragment;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p159m0.W;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.J4;
import p283v8.ActionCreate;
import p283v8.d;
import p296w8.H3;
import p311xa.A0;
import p311xa.H;
import p337za.G;

/* JADX INFO: compiled from: ConvenienceStoreFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00107\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010?\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010G\u001a\u00020@8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006P"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/purchase/ConvenienceStoreFragment;", "La7/b;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;", Guest.DATA, "Landroid/widget/RadioButton;", "y", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;)Landroid/widget/RadioButton;", "", "convenienceStoreName", "Lza/G;", "L", "(Ljava/lang/String;)V", "", "hasConvenienceStore", "K", "(Z)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lv8/d;", "b", "Lv8/d;", "A", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "c", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "F", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lw8/H3;", "d", "Lw8/H3;", "E", "()Lw8/H3;", "setSharedActionCreator", "(Lw8/H3;)V", "sharedActionCreator", "Ls7/U;", "e", "Ls7/U;", "C", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Lt7/J4;", "f", "Lt7/J4;", "z", "()Lt7/J4;", "M", "(Lt7/J4;)V", "binding", "g", "Landroid/view/LayoutInflater;", "D", "()Landroid/view/LayoutInflater;", "N", "(Landroid/view/LayoutInflater;)V", "h", "Landroid/view/ViewGroup;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConvenienceStoreFragment extends p008a7.b {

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
    public J4 binding;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public LayoutInflater inflater;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private ViewGroup container;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ConvenienceStoreFragment convenienceStoreFragment = ConvenienceStoreFragment.this;
            convenienceStoreFragment.K(convenienceStoreFragment.F().s3().e() != null);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PhotoPaymentConvenienceStore f45949b;

        public b(PhotoPaymentConvenienceStore photoPaymentConvenienceStore) {
            this.f45949b = photoPaymentConvenienceStore;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ConvenienceStoreFragmentArgs.Companion companion = ConvenienceStoreFragmentArgs.INSTANCE;
            Bundle arguments = ConvenienceStoreFragment.this.getArguments();
            C4448t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
            if (companion.a(arguments).getNeedCvsPaymentMethod()) {
                d.c(ConvenienceStoreFragment.this.A(), new ActionCreate[]{ConvenienceStoreFragment.this.E().f0(this.f45949b), ConvenienceStoreFragment.this.E().h0(PhotoPaymentMethodEnum.CVS)}, null, null, 6, null);
            } else {
                d.c(ConvenienceStoreFragment.this.A(), new ActionCreate[]{ConvenienceStoreFragment.this.E().f0(this.f45949b)}, null, null, 6, null);
            }
            ConvenienceStoreFragment.this.K(true);
        }
    }

    /* JADX INFO: compiled from: _Sequences.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements l<Object, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f45950a = new c();

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(obj instanceof RadioButton);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(ConvenienceStoreFragment convenienceStoreFragment, List list) {
        RadioGroup radioGroup = convenienceStoreFragment.z().f52262x;
        radioGroup.removeAllViews();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                radioGroup.addView(convenienceStoreFragment.y((PhotoPaymentConvenienceStore) it.next()));
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(ConvenienceStoreFragment convenienceStoreFragment, PhotoPaymentConvenienceStore store) {
        C4448t.f(store, "store");
        convenienceStoreFragment.z().f52261w.setEnabled(true);
        convenienceStoreFragment.L(store.getName());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(ConvenienceStoreFragment convenienceStoreFragment, RadioGroup group, int i10) {
        Object next;
        C4448t.f(group, "group");
        String string = ((RadioButton) group.findViewById(i10)).getText().toString();
        List<PhotoPaymentConvenienceStore> listE = convenienceStoreFragment.F().X2().e();
        if (listE != null) {
            Iterator<T> it = listE.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!C4448t.a(((PhotoPaymentConvenienceStore) next).getName(), string));
            PhotoPaymentConvenienceStore photoPaymentConvenienceStore = (PhotoPaymentConvenienceStore) next;
            if (photoPaymentConvenienceStore != null) {
                TextView next2 = convenienceStoreFragment.z().f52261w;
                C4448t.e(next2, "next");
                next2.setOnClickListener(convenienceStoreFragment.new b(photoPaymentConvenienceStore));
                convenienceStoreFragment.z().f52261w.setEnabled(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(ConvenienceStoreFragment convenienceStoreFragment) {
        convenienceStoreFragment.K(convenienceStoreFragment.F().s3().e() != null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K(boolean hasConvenienceStore) {
        ConvenienceStoreFragmentArgs.Companion companion = ConvenienceStoreFragmentArgs.INSTANCE;
        Bundle arguments = getArguments();
        C4448t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        if (companion.a(arguments).getFromPaymentMethodsChange()) {
            O1.d.a(this).M(R$id.action_convenienceStoreFragment_to_paymentMethodsChangeFragment, new PaymentMethodsChangeFragmentArgs(hasConvenienceStore ? PhotoPaymentMethodEnum.CVS : null, false, 2, null).c());
        } else {
            O1.d.a(this).R();
        }
    }

    private final void L(String convenienceStoreName) {
        RadioGroup radioGroupConvenienceStore = z().f52262x;
        C4448t.e(radioGroupConvenienceStore, "radioGroupConvenienceStore");
        j<RadioButton> jVarY = m.y(W.a(radioGroupConvenienceStore), c.f45950a);
        C4448t.d(jVarY, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        for (RadioButton radioButton : jVarY) {
            if (C4448t.a(radioButton.getText().toString(), convenienceStoreName)) {
                radioButton.setChecked(true);
                return;
            }
        }
    }

    private final RadioButton y(PhotoPaymentConvenienceStore data) {
        View viewInflate = D().inflate(R$layout.view_convenience_store_radio_button, this.container, false);
        C4448t.d(viewInflate, "null cannot be cast to non-null type android.widget.RadioButton");
        RadioButton radioButton = (RadioButton) viewInflate;
        radioButton.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        radioButton.setText(data.getName());
        return radioButton;
    }

    public final d A() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U C() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final LayoutInflater D() {
        LayoutInflater layoutInflater = this.inflater;
        if (layoutInflater != null) {
            return layoutInflater;
        }
        C4448t.w("inflater");
        return null;
    }

    public final H3 E() {
        H3 h10 = this.sharedActionCreator;
        if (h10 != null) {
            return h10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final PhotoScreenStore F() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public final void M(J4 j10) {
        C4448t.f(j10, "<set-?>");
        this.binding = j10;
    }

    public final void N(LayoutInflater layoutInflater) {
        C4448t.f(layoutInflater, "<set-?>");
        this.inflater = layoutInflater;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        z().f52261w.setEnabled(false);
        LiveData<List<PhotoPaymentConvenienceStore>> liveDataX2 = F().X2();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataX2, viewLifecycleOwner, new l() { // from class: Z9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ConvenienceStoreFragment.G(this.f14216a, (List) obj);
            }
        });
        LiveData<PhotoPaymentConvenienceStore> liveDataS3 = F().s3();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataS3, viewLifecycleOwner2, new l() { // from class: Z9.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ConvenienceStoreFragment.H(this.f14217a, (PhotoPaymentConvenienceStore) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        N(inflater);
        this.container = container;
        M((J4) f.e(inflater, R$layout.fragment_convenience_store_prepaid, container, false));
        U.x1(C(), "Onlinephoto_ConvenienceSelect", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PHOTO_SELECT_CONVENIENCE_STORE);
        return z().o();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        OlcToolbar toolbar = z().f52263y;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new a());
        z().f52262x.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: Z9.c
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i10) {
                ConvenienceStoreFragment.I(this.f14218a, radioGroup, i10);
            }
        });
        H.a(this, new Ka.a() { // from class: Z9.d
            @Override // Ka.a
            public final Object invoke() {
                return ConvenienceStoreFragment.J(this.f14219a);
            }
        });
    }

    public final J4 z() {
        J4 j10 = this.binding;
        if (j10 != null) {
            return j10;
        }
        C4448t.w("binding");
        return null;
    }
}
