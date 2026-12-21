package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import Ka.l;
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
import androidx.p013lifecycle.H;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import androidx.p013lifecycle.r;
import io.realm.W;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferOption;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestPreConfirmScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestPreConfirmFragment;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.V4;
import p283v8.ActionCreate;
import p296w8.N;
import p311xa.A0;
import p311xa.f1;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: EntryRequestPreConfirmFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001c\u0010C\u001a\b\u0012\u0004\u0012\u00020@0?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006D"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestPreConfirmFragment;", "La7/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lt7/V4;", "b", "Lt7/V4;", "binding", "Lv8/d;", "c", "Lv8/d;", "y", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "A", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;)V", "sharedStore", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestPreConfirmScreenStore;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestPreConfirmScreenStore;", "C", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestPreConfirmScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestPreConfirmScreenStore;)V", "store", "Lw8/N;", "f", "Lw8/N;", "x", "()Lw8/N;", "setActionCreator", "(Lw8/N;)V", "actionCreator", "Ls7/U;", "g", "Ls7/U;", "z", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferOption;", "h", "Ljava/util/List;", "offerOptions", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EntryRequestPreConfirmFragment extends p008a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private V4 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public EntryRequestScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public EntryRequestPreConfirmScreenStore store;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public N actionCreator;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private List<? extends EntryRequestOfferOption> offerOptions = C4423q.k();

    /* JADX INFO: compiled from: EntryRequestPreConfirmFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43893a;

        static {
            int[] iArr = new int[EntryRequestOfferOption.a.values().length];
            try {
                iArr[EntryRequestOfferOption.a.ENTRY_REQUEST_VENUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f43893a = iArr;
        }
    }

    /* JADX INFO: compiled from: LiveDataExt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f43894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LiveData f43895b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ LiveData f43896c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ LiveData f43897d;

        public b(r rVar, LiveData liveData, LiveData liveData2, LiveData liveData3) {
            this.f43894a = rVar;
            this.f43895b = liveData;
            this.f43896c = liveData2;
            this.f43897d = liveData3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Object obj) {
            T tE = this.f43894a.e();
            Object objE = this.f43895b.e();
            Object objE2 = this.f43896c.e();
            Object objE3 = this.f43897d.e();
            if (tE == 0 || objE == null || objE2 == null || objE3 == null) {
                return;
            }
            long jLongValue = ((Number) objE).longValue();
            this.f43894a.p(new N.InitializeParams(jLongValue, (String) objE2, (String) objE3));
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return G.f62060a;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            p283v8.d.c(EntryRequestPreConfirmFragment.this.y(), new ActionCreate[]{EntryRequestPreConfirmFragment.this.x().c()}, null, null, 6, null);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            p283v8.d.c(EntryRequestPreConfirmFragment.this.y(), new ActionCreate[]{EntryRequestPreConfirmFragment.this.x().b()}, null, null, 6, null);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            O1.d.a(EntryRequestPreConfirmFragment.this).R();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f43901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EntryRequestPreConfirmFragment f43902b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f43903a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f43904b;

            public a(View view, f fVar) {
                this.f43903a = view;
                this.f43904b = fVar;
            }

            public final void a(Long l10) {
                this.f43903a.setOnClickListener(this.f43904b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public f(View view, EntryRequestPreConfirmFragment entryRequestPreConfirmFragment) {
            this.f43901a = view;
            this.f43902b = entryRequestPreConfirmFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f43901a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f43901a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f43901a, this)));
            O1.d.a(this.f43902b).L(R$id.action_entryRequestPreConfirmFragment_to_entryRequestConfirmFragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D(EntryRequestPreConfirmFragment entryRequestPreConfirmFragment, int i10) {
        List<TicketGroupTicketV3> listE = entryRequestPreConfirmFragment.A().k1().e();
        int size = listE != null ? listE.size() : 0;
        V4 v10 = entryRequestPreConfirmFragment.binding;
        V4 v11 = null;
        if (v10 == null) {
            C4448t.w("binding");
            v10 = null;
        }
        v10.f52943E.setText(String.valueOf(i10));
        V4 v12 = entryRequestPreConfirmFragment.binding;
        if (v12 == null) {
            C4448t.w("binding");
            v12 = null;
        }
        v12.f52948y.setEnabled(i10 > 1);
        V4 v13 = entryRequestPreConfirmFragment.binding;
        if (v13 == null) {
            C4448t.w("binding");
        } else {
            v11 = v13;
        }
        v11.f52939A.setEnabled(i10 < size);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E(EntryRequestPreConfirmFragment entryRequestPreConfirmFragment, N.InitializeParams it) {
        C4448t.f(it, "it");
        p283v8.d.c(entryRequestPreConfirmFragment.y(), new ActionCreate[]{entryRequestPreConfirmFragment.x().d(it)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F(EntryRequestPreConfirmFragment entryRequestPreConfirmFragment, EntryRequestSeatTypeInfo entryRequestSeatTypeInfo) {
        C4448t.f(entryRequestSeatTypeInfo, "entryRequestSeatTypeInfo");
        V4 v10 = entryRequestPreConfirmFragment.binding;
        V4 v11 = null;
        if (v10 == null) {
            C4448t.w("binding");
            v10 = null;
        }
        TextView cautionText = v10.f52947x;
        C4448t.e(cautionText, "cautionText");
        f1.b(cautionText, entryRequestSeatTypeInfo.c4());
        V4 v12 = entryRequestPreConfirmFragment.binding;
        if (v12 == null) {
            C4448t.w("binding");
            v12 = null;
        }
        v12.f52940B.removeAllViews();
        W<EntryRequestOfferOption> wIn = entryRequestSeatTypeInfo.In();
        entryRequestPreConfirmFragment.offerOptions = wIn;
        int i10 = 0;
        for (EntryRequestOfferOption entryRequestOfferOption : wIn) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C4423q.u();
            }
            EntryRequestOfferOption entryRequestOfferOption2 = entryRequestOfferOption;
            LayoutInflater layoutInflater = entryRequestPreConfirmFragment.getLayoutInflater();
            int i12 = R$layout.view_button_entry_request_pre_confirm;
            V4 v13 = entryRequestPreConfirmFragment.binding;
            if (v13 == null) {
                C4448t.w("binding");
                v13 = null;
            }
            View viewInflate = layoutInflater.inflate(i12, (ViewGroup) v13.f52940B, false);
            C4448t.d(viewInflate, "null cannot be cast to non-null type android.widget.RadioButton");
            RadioButton radioButton = (RadioButton) viewInflate;
            radioButton.setText(entryRequestOfferOption2.Fn());
            radioButton.setId(i10);
            radioButton.setChecked(C4448t.a(entryRequestPreConfirmFragment.C().F().e(), entryRequestOfferOption2));
            V4 v14 = entryRequestPreConfirmFragment.binding;
            if (v14 == null) {
                C4448t.w("binding");
                v14 = null;
            }
            v14.f52940B.addView(radioButton);
            i10 = i11;
        }
        V4 v15 = entryRequestPreConfirmFragment.binding;
        if (v15 == null) {
            C4448t.w("binding");
            v15 = null;
        }
        v15.f52944F.setText(entryRequestSeatTypeInfo.Fn());
        V4 v16 = entryRequestPreConfirmFragment.binding;
        if (v16 == null) {
            C4448t.w("binding");
            v16 = null;
        }
        v16.f52942D.setText(entryRequestSeatTypeInfo.Gn());
        V4 v17 = entryRequestPreConfirmFragment.binding;
        if (v17 == null) {
            C4448t.w("binding");
        } else {
            v11 = v17;
        }
        v11.f52941C.setText(entryRequestSeatTypeInfo.Hn());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(EntryRequestPreConfirmFragment entryRequestPreConfirmFragment, RadioGroup radioGroup, int i10) {
        C4448t.f(radioGroup, "<unused var>");
        EntryRequestOfferOption entryRequestOfferOption = entryRequestPreConfirmFragment.offerOptions.get(i10);
        EntryRequestOfferOption.a aVarGn = entryRequestOfferOption.Gn();
        V4 v10 = null;
        if ((aVarGn == null ? -1 : a.f43893a[aVarGn.ordinal()]) == 1) {
            V4 v11 = entryRequestPreConfirmFragment.binding;
            if (v11 == null) {
                C4448t.w("binding");
                v11 = null;
            }
            Group additionalSeatGroup = v11.f52946w;
            C4448t.e(additionalSeatGroup, "additionalSeatGroup");
            additionalSeatGroup.setVisibility(0);
            Integer numE = entryRequestPreConfirmFragment.A().f1().e();
            p283v8.d.c(entryRequestPreConfirmFragment.y(), new ActionCreate[]{entryRequestPreConfirmFragment.x().f(Integer.valueOf(numE != null ? numE.intValue() : 1))}, null, null, 6, null);
        } else {
            V4 v12 = entryRequestPreConfirmFragment.binding;
            if (v12 == null) {
                C4448t.w("binding");
                v12 = null;
            }
            Group additionalSeatGroup2 = v12.f52946w;
            C4448t.e(additionalSeatGroup2, "additionalSeatGroup");
            additionalSeatGroup2.setVisibility(8);
            p283v8.d.c(entryRequestPreConfirmFragment.y(), new ActionCreate[]{entryRequestPreConfirmFragment.x().f(null)}, null, null, 6, null);
        }
        V4 v13 = entryRequestPreConfirmFragment.binding;
        if (v13 == null) {
            C4448t.w("binding");
        } else {
            v10 = v13;
        }
        v10.f52949z.setEnabled(true);
        p283v8.d.c(entryRequestPreConfirmFragment.y(), new ActionCreate[]{entryRequestPreConfirmFragment.x().e(entryRequestOfferOption)}, null, null, 6, null);
    }

    public final EntryRequestScreenStore A() {
        EntryRequestScreenStore entryRequestScreenStore = this.sharedStore;
        if (entryRequestScreenStore != null) {
            return entryRequestScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public final EntryRequestPreConfirmScreenStore C() {
        EntryRequestPreConfirmScreenStore entryRequestPreConfirmScreenStore = this.store;
        if (entryRequestPreConfirmScreenStore != null) {
            return entryRequestPreConfirmScreenStore;
        }
        C4448t.w("store");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        N.InitializeParams initializeParamsA = N.InitializeParams.INSTANCE.a();
        LiveData<Long> liveDataS1 = A().s1();
        LiveData<String> liveDataU1 = A().u1();
        LiveData<String> liveDataN1 = A().n1();
        r rVar = new r();
        rVar.p(initializeParamsA);
        Iterator it = C4423q.n(liveDataS1, liveDataU1, liveDataN1).iterator();
        while (it.hasNext()) {
            rVar.q((LiveData) it.next(), new A0.d(new b(rVar, liveDataS1, liveDataU1, liveDataN1)));
        }
        LiveData liveDataA = H.a(rVar);
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner, new l() { // from class: V8.g0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestPreConfirmFragment.E(this.f12284a, (p296w8.N.InitializeParams) obj);
            }
        });
        LiveData<EntryRequestSeatTypeInfo> liveDataE = C().E();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataE, viewLifecycleOwner2, new l() { // from class: V8.h0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestPreConfirmFragment.F(this.f12287a, (EntryRequestSeatTypeInfo) obj);
            }
        });
        V4 v10 = this.binding;
        if (v10 == null) {
            C4448t.w("binding");
            v10 = null;
        }
        v10.f52940B.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: V8.i0
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i10) {
                EntryRequestPreConfirmFragment.G(this.f12308a, radioGroup, i10);
            }
        });
        LiveData<Integer> liveDataF1 = A().f1();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataF1, viewLifecycleOwner3, new l() { // from class: V8.j0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestPreConfirmFragment.D(this.f12309a, ((Integer) obj).intValue());
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        V4 v4D = V4.D(inflater);
        this.binding = v4D;
        if (v4D == null) {
            C4448t.w("binding");
            v4D = null;
        }
        View viewO = v4D.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        V4 v10 = this.binding;
        if (v10 == null) {
            C4448t.w("binding");
            v10 = null;
        }
        OlcToolbar toolbar = v10.f52945G;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new e());
        V4 v11 = this.binding;
        if (v11 == null) {
            C4448t.w("binding");
            v11 = null;
        }
        ImageView plusToggleImage = v11.f52939A;
        C4448t.e(plusToggleImage, "plusToggleImage");
        plusToggleImage.setOnClickListener(new c());
        V4 v12 = this.binding;
        if (v12 == null) {
            C4448t.w("binding");
            v12 = null;
        }
        ImageView minusToggleImage = v12.f52948y;
        C4448t.e(minusToggleImage, "minusToggleImage");
        minusToggleImage.setOnClickListener(new d());
        V4 v13 = this.binding;
        if (v13 == null) {
            C4448t.w("binding");
            v13 = null;
        }
        TextView nextStepText = v13.f52949z;
        C4448t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new f(nextStepText, this));
        U.x1(z(), "EntryRequest_PreConfirmation", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.ENTRY_REQUEST_PRE_CONFIRM_ENTRY);
    }

    public final N x() {
        N n10 = this.actionCreator;
        if (n10 != null) {
            return n10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.d y() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U z() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }
}
