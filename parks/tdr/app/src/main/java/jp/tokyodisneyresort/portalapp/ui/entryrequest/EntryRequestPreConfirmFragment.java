package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import Ka.l;
import U7.C1960z0;
import U7.d1;
import U7.q1;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.H;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import androidx.lifecycle.r;
import io.realm.W;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferOption;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestPreConfirmScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestPreConfirmFragment;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p070x8.N;
import p079za.G;
import w7.U;
import x7.X4;

/* JADX INFO: compiled from: EntryRequestPreConfirmFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001c\u0010C\u001a\b\u0012\u0004\u0012\u00020@0?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006D"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestPreConfirmFragment;", "Le7/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lx7/X4;", "b", "Lx7/X4;", "binding", "Lw8/d;", "c", "Lw8/d;", "y", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "B", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;)V", "sharedStore", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestPreConfirmScreenStore;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestPreConfirmScreenStore;", "C", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestPreConfirmScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestPreConfirmScreenStore;)V", "store", "Lx8/N;", "f", "Lx8/N;", "x", "()Lx8/N;", "setActionCreator", "(Lx8/N;)V", "actionCreator", "Lw7/U;", "g", "Lw7/U;", "A", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferOption;", "h", "Ljava/util/List;", "offerOptions", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class EntryRequestPreConfirmFragment extends e7.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private X4 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public EntryRequestScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public EntryRequestPreConfirmScreenStore store;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public N actionCreator;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private List<? extends EntryRequestOfferOption> offerOptions = C1321q.k();

    /* JADX INFO: compiled from: EntryRequestPreConfirmFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EntryRequestOfferOption.a.values().length];
            try {
                iArr[EntryRequestOfferOption.a.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: LiveDataExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements l {
        final /* synthetic */ r a;
        final /* synthetic */ LiveData b;
        final /* synthetic */ LiveData c;
        final /* synthetic */ LiveData d;

        public b(r rVar, LiveData liveData, LiveData liveData2, LiveData liveData3) {
            this.a = rVar;
            this.b = liveData;
            this.c = liveData2;
            this.d = liveData3;
        }

        public final void a(Object obj) {
            Object objE = this.a.e();
            Object objE2 = this.b.e();
            Object objE3 = this.c.e();
            Object objE4 = this.d.e();
            if (objE == null || objE2 == null || objE3 == null || objE4 == null) {
                return;
            }
            long jLongValue = ((Number) objE2).longValue();
            this.a.p(new N.InitializeParams(jLongValue, (String) objE3, (String) objE4));
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return G.a;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            p066w8.d.c(EntryRequestPreConfirmFragment.this.y(), new ActionCreate[]{EntryRequestPreConfirmFragment.this.x().c()}, null, null, 6, null);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            p066w8.d.c(EntryRequestPreConfirmFragment.this.y(), new ActionCreate[]{EntryRequestPreConfirmFragment.this.x().b()}, null, null, 6, null);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            P1.d.a(EntryRequestPreConfirmFragment.this).R();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ EntryRequestPreConfirmFragment b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ f b;

            public a(View view, f fVar) {
                this.a = view;
                this.b = fVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public f(View view, EntryRequestPreConfirmFragment entryRequestPreConfirmFragment) {
            this.a = view;
            this.b = entryRequestPreConfirmFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            P1.d.a(this.b).L(R.id.action_entryRequestPreConfirmFragment_to_entryRequestConfirmFragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D(EntryRequestPreConfirmFragment entryRequestPreConfirmFragment, int i) {
        List list = (List) entryRequestPreConfirmFragment.B().k1().e();
        int size = list != null ? list.size() : 0;
        X4 x4 = entryRequestPreConfirmFragment.binding;
        X4 x5 = null;
        if (x4 == null) {
            C1346t.w("binding");
            x4 = null;
        }
        x4.E.setText(String.valueOf(i));
        X4 x6 = entryRequestPreConfirmFragment.binding;
        if (x6 == null) {
            C1346t.w("binding");
            x6 = null;
        }
        x6.y.setEnabled(i > 1);
        X4 x7 = entryRequestPreConfirmFragment.binding;
        if (x7 == null) {
            C1346t.w("binding");
        } else {
            x5 = x7;
        }
        x5.A.setEnabled(i < size);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F(EntryRequestPreConfirmFragment entryRequestPreConfirmFragment, N.InitializeParams it) {
        C1346t.f(it, "it");
        p066w8.d.c(entryRequestPreConfirmFragment.y(), new ActionCreate[]{entryRequestPreConfirmFragment.x().d(it)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(EntryRequestPreConfirmFragment entryRequestPreConfirmFragment, EntryRequestSeatTypeInfo entryRequestSeatTypeInfo) {
        C1346t.f(entryRequestSeatTypeInfo, "entryRequestSeatTypeInfo");
        X4 x4 = entryRequestPreConfirmFragment.binding;
        X4 x5 = null;
        if (x4 == null) {
            C1346t.w("binding");
            x4 = null;
        }
        TextView cautionText = x4.x;
        C1346t.e(cautionText, "cautionText");
        d1.b(cautionText, entryRequestSeatTypeInfo.c4());
        X4 x6 = entryRequestPreConfirmFragment.binding;
        if (x6 == null) {
            C1346t.w("binding");
            x6 = null;
        }
        x6.B.removeAllViews();
        W wCn = entryRequestSeatTypeInfo.cn();
        entryRequestPreConfirmFragment.offerOptions = wCn;
        int i = 0;
        for (Object obj : wCn) {
            int i2 = i + 1;
            if (i < 0) {
                C1321q.u();
            }
            EntryRequestOfferOption entryRequestOfferOption = (EntryRequestOfferOption) obj;
            LayoutInflater layoutInflater = entryRequestPreConfirmFragment.getLayoutInflater();
            int i3 = R.layout.view_button_entry_request_pre_confirm;
            X4 x7 = entryRequestPreConfirmFragment.binding;
            if (x7 == null) {
                C1346t.w("binding");
                x7 = null;
            }
            View viewInflate = layoutInflater.inflate(i3, (ViewGroup) x7.B, false);
            C1346t.d(viewInflate, "null cannot be cast to non-null type android.widget.RadioButton");
            RadioButton radioButton = (RadioButton) viewInflate;
            radioButton.setText(entryRequestOfferOption.Zm());
            radioButton.setId(i);
            radioButton.setChecked(C1346t.a(entryRequestPreConfirmFragment.C().F().e(), entryRequestOfferOption));
            X4 x10 = entryRequestPreConfirmFragment.binding;
            if (x10 == null) {
                C1346t.w("binding");
                x10 = null;
            }
            x10.B.addView(radioButton);
            i = i2;
        }
        X4 x11 = entryRequestPreConfirmFragment.binding;
        if (x11 == null) {
            C1346t.w("binding");
            x11 = null;
        }
        x11.F.setText(entryRequestSeatTypeInfo.Zm());
        X4 x12 = entryRequestPreConfirmFragment.binding;
        if (x12 == null) {
            C1346t.w("binding");
            x12 = null;
        }
        x12.D.setText(entryRequestSeatTypeInfo.an());
        X4 x13 = entryRequestPreConfirmFragment.binding;
        if (x13 == null) {
            C1346t.w("binding");
        } else {
            x5 = x13;
        }
        x5.C.setText(entryRequestSeatTypeInfo.bn());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(EntryRequestPreConfirmFragment entryRequestPreConfirmFragment, RadioGroup radioGroup, int i) {
        C1346t.f(radioGroup, "<unused var>");
        EntryRequestOfferOption entryRequestOfferOption = entryRequestPreConfirmFragment.offerOptions.get(i);
        EntryRequestOfferOption.a aVarAn = entryRequestOfferOption.an();
        X4 x4 = null;
        if ((aVarAn == null ? -1 : a.a[aVarAn.ordinal()]) == 1) {
            X4 x5 = entryRequestPreConfirmFragment.binding;
            if (x5 == null) {
                C1346t.w("binding");
                x5 = null;
            }
            Group additionalSeatGroup = x5.w;
            C1346t.e(additionalSeatGroup, "additionalSeatGroup");
            additionalSeatGroup.setVisibility(0);
            Integer num = (Integer) entryRequestPreConfirmFragment.B().f1().e();
            p066w8.d.c(entryRequestPreConfirmFragment.y(), new ActionCreate[]{entryRequestPreConfirmFragment.x().f(Integer.valueOf(num != null ? num.intValue() : 1))}, null, null, 6, null);
        } else {
            X4 x6 = entryRequestPreConfirmFragment.binding;
            if (x6 == null) {
                C1346t.w("binding");
                x6 = null;
            }
            Group additionalSeatGroup2 = x6.w;
            C1346t.e(additionalSeatGroup2, "additionalSeatGroup");
            additionalSeatGroup2.setVisibility(8);
            p066w8.d.c(entryRequestPreConfirmFragment.y(), new ActionCreate[]{entryRequestPreConfirmFragment.x().f(null)}, null, null, 6, null);
        }
        X4 x7 = entryRequestPreConfirmFragment.binding;
        if (x7 == null) {
            C1346t.w("binding");
        } else {
            x4 = x7;
        }
        x4.z.setEnabled(true);
        p066w8.d.c(entryRequestPreConfirmFragment.y(), new ActionCreate[]{entryRequestPreConfirmFragment.x().e(entryRequestOfferOption)}, null, null, 6, null);
    }

    public final U A() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final EntryRequestScreenStore B() {
        EntryRequestScreenStore entryRequestScreenStore = this.sharedStore;
        if (entryRequestScreenStore != null) {
            return entryRequestScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public final EntryRequestPreConfirmScreenStore C() {
        EntryRequestPreConfirmScreenStore entryRequestPreConfirmScreenStore = this.store;
        if (entryRequestPreConfirmScreenStore != null) {
            return entryRequestPreConfirmScreenStore;
        }
        C1346t.w("store");
        return null;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        N.InitializeParams initializeParamsA = N.InitializeParams.INSTANCE.a();
        LiveData<Long> liveDataS1 = B().s1();
        LiveData<String> liveDataU1 = B().u1();
        LiveData<String> liveDataN1 = B().n1();
        r rVar = new r();
        rVar.p(initializeParamsA);
        Iterator it = C1321q.n(liveDataS1, liveDataU1, liveDataN1).iterator();
        while (it.hasNext()) {
            rVar.q((LiveData) it.next(), new C1960z0.d(new b(rVar, liveDataS1, liveDataU1, liveDataN1)));
        }
        LiveData liveDataA = H.a(rVar);
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner, new l() { // from class: W8.g0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestPreConfirmFragment.F(this.a, (p070x8.N.InitializeParams) obj);
            }
        });
        LiveData<EntryRequestSeatTypeInfo> liveDataE = C().E();
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataE, viewLifecycleOwner2, new l() { // from class: W8.h0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestPreConfirmFragment.G(this.a, (EntryRequestSeatTypeInfo) obj);
            }
        });
        X4 x4 = this.binding;
        if (x4 == null) {
            C1346t.w("binding");
            x4 = null;
        }
        x4.B.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: W8.i0
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i) {
                EntryRequestPreConfirmFragment.H(this.a, radioGroup, i);
            }
        });
        LiveData<Integer> liveDataF1 = B().f1();
        m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataF1, viewLifecycleOwner3, new l() { // from class: W8.j0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestPreConfirmFragment.D(this.a, ((Integer) obj).intValue());
            }
        });
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        ViewDataBinding viewDataBindingD = X4.D(inflater);
        this.binding = viewDataBindingD;
        if (viewDataBindingD == null) {
            C1346t.w("binding");
            viewDataBindingD = null;
        }
        View viewO = viewDataBindingD.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        X4 x4 = this.binding;
        X4 x5 = null;
        if (x4 == null) {
            C1346t.w("binding");
            x4 = null;
        }
        OlcToolbar toolbar = x4.G;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new e());
        X4 x6 = this.binding;
        if (x6 == null) {
            C1346t.w("binding");
            x6 = null;
        }
        ImageView plusToggleImage = x6.A;
        C1346t.e(plusToggleImage, "plusToggleImage");
        plusToggleImage.setOnClickListener(new c());
        X4 x7 = this.binding;
        if (x7 == null) {
            C1346t.w("binding");
            x7 = null;
        }
        ImageView minusToggleImage = x7.y;
        C1346t.e(minusToggleImage, "minusToggleImage");
        minusToggleImage.setOnClickListener(new d());
        X4 x10 = this.binding;
        if (x10 == null) {
            C1346t.w("binding");
        } else {
            x5 = x10;
        }
        TextView nextStepText = x5.z;
        C1346t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new f(nextStepText, this));
        A().w1("EntryRequest_PreConfirmation");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.o0);
    }

    public final N x() {
        N n = this.actionCreator;
        if (n != null) {
            return n;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final p066w8.d y() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }
}
