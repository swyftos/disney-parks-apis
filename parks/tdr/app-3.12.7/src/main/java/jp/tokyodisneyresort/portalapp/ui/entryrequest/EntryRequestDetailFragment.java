package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import K8.F;
import Ka.l;
import L7.L;
import Q7.h;
import Ua.s;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import io.realm.W;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.R$style;
import jp.tokyodisneyresort.portalapp.domain.data.Accessibility;
import jp.tokyodisneyresort.portalapp.domain.data.Announcement;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentType;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import jp.tokyodisneyresort.portalapp.ui.common.OperationTimeLayoutView;
import jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapActivity;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestDetailFragment;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.O;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.U;
import p246sa.n;
import p256t7.T4;
import p296w8.P;
import p311xa.A0;
import p311xa.C5750w;
import p311xa.F0;
import p311xa.f1;
import p311xa.r;
import p311xa.s1;
import p311xa.t1;
import p337za.G;
import p337za.q;

/* JADX INFO: compiled from: EntryRequestDetailFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010;\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010C\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010K\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010J¨\u0006L"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestDetailFragment;", "La7/b;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingV7;", "operating", "Landroid/view/View;", "u", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingV7;)Landroid/view/View;", "", "operatingTime", "v", "(Ljava/lang/String;)Landroid/view/View;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Announcement;", "announcement", "Lza/G;", "A", "(Ljava/util/List;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lt7/T4;", "b", "Lt7/T4;", "binding", "Lv8/d;", "c", "Lv8/d;", "getDispatcher", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "y", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;)V", "sharedStore", "Lw8/P;", "e", "Lw8/P;", "getActionCreator", "()Lw8/P;", "setActionCreator", "(Lw8/P;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "f", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "x", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationStoreWrapper", "Ls7/U;", "g", "Ls7/U;", "w", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EntryRequestDetailFragment extends p008a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private T4 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public EntryRequestScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public P actionCreator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public LocationStoreWrapper locationStoreWrapper;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f43860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EntryRequestDetailFragment f43861b;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestDetailFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class C0373a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f43862a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f43863b;

            public C0373a(View view, a aVar) {
                this.f43862a = view;
                this.f43863b = aVar;
            }

            public final void a(Long l10) {
                this.f43862a.setOnClickListener(this.f43863b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public a(View view, EntryRequestDetailFragment entryRequestDetailFragment) {
            this.f43860a = view;
            this.f43861b = entryRequestDetailFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f43860a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f43860a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new C0373a(this.f43860a, this)));
            O1.d.a(this.f43861b).L(R$id.action_entryRequestDetailFragment_to_entryRequestTimeSelectFragment);
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(Long.valueOf(((Accessibility) t10).U9()), Long.valueOf(((Accessibility) t11).U9()));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f43864a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EntryRequestDetailFragment f43865b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Entertainment f43866c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f43867a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f43868b;

            public a(View view, c cVar) {
                this.f43867a = view;
                this.f43868b = cVar;
            }

            public final void a(Long l10) {
                this.f43867a.setOnClickListener(this.f43868b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public c(View view, EntryRequestDetailFragment entryRequestDetailFragment, Entertainment entertainment) {
            this.f43864a = view;
            this.f43865b = entryRequestDetailFragment;
            this.f43866c = entertainment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f43864a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f43864a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f43864a, this)));
            EntryRequestDetailFragment entryRequestDetailFragment = this.f43865b;
            DetailMapActivity.Companion companion = DetailMapActivity.INSTANCE;
            Context contextRequireContext = entryRequestDetailFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            entryRequestDetailFragment.startActivity(companion.a(contextRequireContext, this.f43866c.getId(), h.ENTERTAINMENT, (240 & 8) != 0 ? false : false, (240 & 16) != 0 ? null : null, (240 & 32) != 0 ? n.e.f51692b : null, (240 & 64) != 0 ? null : null, (240 & 128) != 0 ? null : null));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f43869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EntryRequestDetailFragment f43870b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f43871a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f43872b;

            public a(View view, d dVar) {
                this.f43871a = view;
                this.f43872b = dVar;
            }

            public final void a(Long l10) {
                this.f43871a.setOnClickListener(this.f43872b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public d(View view, EntryRequestDetailFragment entryRequestDetailFragment) {
            this.f43869a = view;
            this.f43870b = entryRequestDetailFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f43869a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f43869a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f43869a, this)));
            O1.d.a(this.f43870b).R();
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class e<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(Long.valueOf(((Announcement) t10).U9()), Long.valueOf(((Announcement) t11).U9()));
        }
    }

    private final void A(List<? extends Announcement> announcement) {
        List<Announcement> listT0;
        T4 t10 = null;
        if (announcement.isEmpty()) {
            announcement = null;
        }
        if (announcement == null || (listT0 = C4423q.T0(announcement, new e())) == null) {
            T4 t11 = this.binding;
            if (t11 == null) {
                C4448t.w("binding");
            } else {
                t10 = t11;
            }
            LinearLayout layoutAnnouncement = t10.f52858B;
            C4448t.e(layoutAnnouncement, "layoutAnnouncement");
            layoutAnnouncement.setVisibility(8);
            return;
        }
        for (Announcement announcement2 : listT0) {
            TextView textView = new TextView(getContext());
            f1.c(textView, R$style.C4B4);
            textView.setText(announcement2.Fn());
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
            T4 t12 = this.binding;
            if (t12 == null) {
                C4448t.w("binding");
                t12 = null;
            }
            t12.f52858B.addView(textView, layoutParams);
        }
    }

    private final View u(EntertainmentOperatingV7 operating) {
        LayoutInflater layoutInflater = getLayoutInflater();
        int i10 = R$layout.layout_guide_time;
        T4 t10 = this.binding;
        if (t10 == null) {
            C4448t.w("binding");
            t10 = null;
        }
        View viewInflate = layoutInflater.inflate(i10, (ViewGroup) t10.f52872z, false);
        OperationTimeLayoutView operationTimeLayoutView = (OperationTimeLayoutView) viewInflate.findViewById(R$id.operation_time_layout);
        Date dateOn = operating.On();
        String string = operationTimeLayoutView.getContext().getString(R$string.label_time);
        C4448t.e(string, "getString(...)");
        String strA = O.a(dateOn, string);
        Context context = operationTimeLayoutView.getContext();
        C4448t.e(context, "getContext(...)");
        operationTimeLayoutView.d(strA, r.e(operating, context), operating.Pn(), r.A(operating, null, 1, null) ? R$color.f37726b4 : R$color.f37729g3);
        Context context2 = operationTimeLayoutView.getContext();
        C4448t.e(context2, "getContext(...)");
        if (r.e(operating, context2).length() == 0) {
            operationTimeLayoutView.c();
        }
        String strMn = operating.Mn();
        TextView textView = (TextView) viewInflate.findViewById(R$id.show_line_cut_status_text);
        C4448t.c(textView);
        f1.j(textView, strMn);
        f1.d(textView, R$color.f37726b4);
        Context context3 = viewInflate.getContext();
        C4448t.e(context3, "getContext(...)");
        q qVarG = r.g(operating, context3, null, 2, null);
        String str = (String) qVarG.a();
        int iIntValue = ((Number) qVarG.b()).intValue();
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.guide_label_text);
        C4448t.c(textView2);
        f1.j(textView2, str);
        f1.d(textView2, iIntValue);
        C4448t.e(viewInflate, "apply(...)");
        return viewInflate;
    }

    private final View v(String operatingTime) {
        TextView textView = new TextView(getContext());
        f1.c(textView, R$style.S2B4);
        textView.setGravity(17);
        textView.setText(operatingTime);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z(EntryRequestDetailFragment entryRequestDetailFragment, EntryRequestFacilityV2 entryRequestFacility) {
        List<EntertainmentOperatingV7> listK;
        boolean z10;
        List listT0;
        String name;
        C4448t.f(entryRequestFacility, "entryRequestFacility");
        boolean zNn = entryRequestFacility.Nn();
        T4 t10 = entryRequestDetailFragment.binding;
        T4 t11 = null;
        if (t10 == null) {
            C4448t.w("binding");
            t10 = null;
        }
        TextView nextStepText = t10.f52861E;
        C4448t.e(nextStepText, "nextStepText");
        nextStepText.setVisibility(!zNn ? 0 : 8);
        T4 t12 = entryRequestDetailFragment.binding;
        if (t12 == null) {
            C4448t.w("binding");
            t12 = null;
        }
        Space buttonPadding = t12.f52871y;
        C4448t.e(buttonPadding, "buttonPadding");
        buttonPadding.setVisibility(!zNn ? 0 : 8);
        T4 t13 = entryRequestDetailFragment.binding;
        if (t13 == null) {
            C4448t.w("binding");
            t13 = null;
        }
        TextView nextStepText2 = t13.f52861E;
        C4448t.e(nextStepText2, "nextStepText");
        nextStepText2.setOnClickListener(new a(nextStepText2, entryRequestDetailFragment));
        Entertainment entertainmentLn = entryRequestFacility.Ln();
        if (entertainmentLn != null) {
            T4 t14 = entryRequestDetailFragment.binding;
            if (t14 == null) {
                C4448t.w("binding");
                t14 = null;
            }
            t14.f52857A.removeAllViews();
            boolean zM = C5750w.m(entertainmentLn, entryRequestDetailFragment.x().getStore().b().getOpenState());
            T4 t15 = entryRequestDetailFragment.binding;
            if (t15 == null) {
                C4448t.w("binding");
                t15 = null;
            }
            FacilityDetailTopView facilityDetailTopView = t15.f52868L;
            facilityDetailTopView.setImageData(new FacilityDetailTopView.FacilityDetailTopImageData(C5750w.g(entertainmentLn), Integer.valueOf(entertainmentLn.getIconRes())));
            facilityDetailTopView.setThumbnail(entertainmentLn.Hh());
            facilityDetailTopView.setName(entertainmentLn.getName());
            Context contextRequireContext = entryRequestDetailFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            facilityDetailTopView.setLocationArea(C5750w.h(entertainmentLn, contextRequireContext));
            facilityDetailTopView.setSponsor(entertainmentLn.Cd());
            T4 t16 = entryRequestDetailFragment.binding;
            if (t16 == null) {
                C4448t.w("binding");
                t16 = null;
            }
            Button buttonMap = t16.f52870x;
            C4448t.e(buttonMap, "buttonMap");
            buttonMap.setOnClickListener(new c(buttonMap, entryRequestDetailFragment, entertainmentLn));
            T4 t17 = entryRequestDetailFragment.binding;
            if (t17 == null) {
                C4448t.w("binding");
                t17 = null;
            }
            TextView textOverview = t17.f52867K;
            C4448t.e(textOverview, "textOverview");
            f1.b(textOverview, entertainmentLn.Vb());
            entryRequestDetailFragment.A(entertainmentLn.Xg());
            T4 t18 = entryRequestDetailFragment.binding;
            if (t18 == null) {
                C4448t.w("binding");
                t18 = null;
            }
            Button buttonMap2 = t18.f52870x;
            C4448t.e(buttonMap2, "buttonMap");
            buttonMap2.setVisibility(F0.b(entertainmentLn) ? 0 : 8);
            T4 t19 = entryRequestDetailFragment.binding;
            if (t19 == null) {
                C4448t.w("binding");
                t19 = null;
            }
            LinearLayout menuButtonContainer = t19.f52860D;
            C4448t.e(menuButtonContainer, "menuButtonContainer");
            T4 t20 = entryRequestDetailFragment.binding;
            if (t20 == null) {
                C4448t.w("binding");
                t20 = null;
            }
            LinearLayout menuButtonContainer2 = t20.f52860D;
            C4448t.e(menuButtonContainer2, "menuButtonContainer");
            menuButtonContainer.setVisibility(t1.a(menuButtonContainer2) ? 0 : 8);
            T4 t21 = entryRequestDetailFragment.binding;
            if (t21 == null) {
                C4448t.w("binding");
                t21 = null;
            }
            TextView textEntryRequest = t21.f52865I;
            C4448t.e(textEntryRequest, "textEntryRequest");
            textEntryRequest.setVisibility(r.C(entertainmentLn, zM) ? 0 : 8);
            EntertainmentType entertainmentTypeIn = entertainmentLn.In();
            if (entertainmentTypeIn != null && (name = entertainmentTypeIn.getName()) != null) {
                if (name.length() <= 0) {
                    name = null;
                }
                if (name != null) {
                    T4 t22 = entryRequestDetailFragment.binding;
                    if (t22 == null) {
                        C4448t.w("binding");
                        t22 = null;
                    }
                    LinearLayout linearLayout = t22.f52857A;
                    Context contextRequireContext2 = entryRequestDetailFragment.requireContext();
                    C4448t.e(contextRequireContext2, "requireContext(...)");
                    linearLayout.addView(new K8.G(contextRequireContext2, R$string.label_details_type, name));
                    G g10 = G.f62060a;
                }
            }
            List<String> listD = C5750w.d(entertainmentLn);
            if (listD.isEmpty()) {
                listD = null;
            }
            if (listD != null) {
                T4 t23 = entryRequestDetailFragment.binding;
                if (t23 == null) {
                    C4448t.w("binding");
                    t23 = null;
                }
                LinearLayout linearLayout2 = t23.f52857A;
                Context contextRequireContext3 = entryRequestDetailFragment.requireContext();
                C4448t.e(contextRequireContext3, "requireContext(...)");
                linearLayout2.addView(new K8.G(contextRequireContext3, R$string.label_details_good_to_know, listD));
                G g11 = G.f62060a;
            }
            W<Accessibility> wAb = entertainmentLn.ab();
            if (wAb.isEmpty()) {
                wAb = null;
            }
            if (wAb != null && (listT0 = C4423q.T0(wAb, new b())) != null) {
                ArrayList arrayList = new ArrayList(C4423q.v(listT0, 10));
                Iterator it = listT0.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Accessibility) it.next()).getName());
                }
                T4 t24 = entryRequestDetailFragment.binding;
                if (t24 == null) {
                    C4448t.w("binding");
                    t24 = null;
                }
                LinearLayout linearLayout3 = t24.f52857A;
                Context contextRequireContext4 = entryRequestDetailFragment.requireContext();
                C4448t.e(contextRequireContext4, "requireContext(...)");
                linearLayout3.addView(new K8.G(contextRequireContext4, R$string.label_details_accessibilities, arrayList));
                G g12 = G.f62060a;
            }
            T4 t25 = entryRequestDetailFragment.binding;
            if (t25 == null) {
                C4448t.w("binding");
                t25 = null;
            }
            TextView notesText = t25.f52862F;
            C4448t.e(notesText, "notesText");
            f1.b(notesText, entertainmentLn.ua());
            T4 t26 = entryRequestDetailFragment.binding;
            if (t26 == null) {
                C4448t.w("binding");
                t26 = null;
            }
            LinearLayout overviewLayout = t26.f52864H;
            C4448t.e(overviewLayout, "overviewLayout");
            T4 t27 = entryRequestDetailFragment.binding;
            if (t27 == null) {
                C4448t.w("binding");
                t27 = null;
            }
            F.a(overviewLayout, t27.f52857A, entertainmentLn.ua());
            T4 t28 = entryRequestDetailFragment.binding;
            if (t28 == null) {
                C4448t.w("binding");
                t28 = null;
            }
            TextView textFacilityStatus = t28.f52866J;
            C4448t.e(textFacilityStatus, "textFacilityStatus");
            f1.j(textFacilityStatus, r.c(entertainmentLn, zM));
            if (r.v(entertainmentLn)) {
                if (zM && r.k(entertainmentLn)) {
                    Entertainment entertainmentLn2 = entryRequestFacility.Ln();
                    if (entertainmentLn2 == null || (listK = r.r(entertainmentLn2)) == null) {
                        listK = C4423q.k();
                    }
                    boolean z11 = true;
                    if (listK != null && listK.isEmpty()) {
                        z10 = false;
                        break;
                    }
                    Iterator<T> it2 = listK.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z10 = false;
                            break;
                        }
                        if (((EntertainmentOperatingV7) it2.next()).Ln() != null) {
                            z10 = true;
                            break;
                        }
                    }
                    if (listK != null && listK.isEmpty()) {
                        z11 = false;
                        break;
                    }
                    Iterator<T> it3 = listK.iterator();
                    do {
                        if (!it3.hasNext()) {
                            z11 = false;
                            break;
                        }
                    } while (((EntertainmentOperatingV7) it3.next()).Hn() == L.OPEN_NOTICE);
                    Drawable drawableE = (z10 || z11) ? androidx.core.content.a.e(entryRequestDetailFragment.requireContext(), R$drawable.divider_16dp) : androidx.core.content.a.e(entryRequestDetailFragment.requireContext(), R$drawable.divider_8dp);
                    T4 t29 = entryRequestDetailFragment.binding;
                    if (t29 == null) {
                        C4448t.w("binding");
                        t29 = null;
                    }
                    t29.f52859C.setDividerDrawable(drawableE);
                    T4 t30 = entryRequestDetailFragment.binding;
                    if (t30 == null) {
                        C4448t.w("binding");
                        t30 = null;
                    }
                    LinearLayout layoutPerformingTime = t30.f52859C;
                    C4448t.e(layoutPerformingTime, "layoutPerformingTime");
                    layoutPerformingTime.setVisibility(0);
                    for (EntertainmentOperatingV7 entertainmentOperatingV7 : r.r(entertainmentLn)) {
                        T4 t31 = entryRequestDetailFragment.binding;
                        if (t31 == null) {
                            C4448t.w("binding");
                            t31 = null;
                        }
                        LinearLayout linearLayout4 = t31.f52859C;
                        C4448t.c(entertainmentOperatingV7);
                        linearLayout4.addView(entryRequestDetailFragment.u(entertainmentOperatingV7));
                    }
                } else if (!zM && r.l(entertainmentLn)) {
                    T4 t32 = entryRequestDetailFragment.binding;
                    if (t32 == null) {
                        C4448t.w("binding");
                        t32 = null;
                    }
                    LinearLayout layoutPerformingTime2 = t32.f52859C;
                    C4448t.e(layoutPerformingTime2, "layoutPerformingTime");
                    layoutPerformingTime2.setVisibility(0);
                    Context contextRequireContext5 = entryRequestDetailFragment.requireContext();
                    C4448t.e(contextRequireContext5, "requireContext(...)");
                    String strH = r.h(entertainmentLn, contextRequireContext5);
                    if (!s.i0(strH)) {
                        T4 t33 = entryRequestDetailFragment.binding;
                        if (t33 == null) {
                            C4448t.w("binding");
                            t33 = null;
                        }
                        t33.f52859C.addView(entryRequestDetailFragment.v(strH));
                    }
                }
            }
            T4 t34 = entryRequestDetailFragment.binding;
            if (t34 == null) {
                C4448t.w("binding");
                t34 = null;
            }
            LinearLayout operatingLayout = t34.f52863G;
            C4448t.e(operatingLayout, "operatingLayout");
            T4 t35 = entryRequestDetailFragment.binding;
            if (t35 == null) {
                C4448t.w("binding");
                t35 = null;
            }
            LinearLayout operatingLayout2 = t35.f52863G;
            C4448t.e(operatingLayout2, "operatingLayout");
            operatingLayout.setVisibility(t1.a(operatingLayout2) ? 0 : 8);
            T4 t36 = entryRequestDetailFragment.binding;
            if (t36 == null) {
                C4448t.w("binding");
                t36 = null;
            }
            LinearLayout overviewLayout2 = t36.f52864H;
            C4448t.e(overviewLayout2, "overviewLayout");
            T4 t37 = entryRequestDetailFragment.binding;
            if (t37 == null) {
                C4448t.w("binding");
            } else {
                t11 = t37;
            }
            LinearLayout overviewLayout3 = t11.f52864H;
            C4448t.e(overviewLayout3, "overviewLayout");
            overviewLayout2.setVisibility(t1.a(overviewLayout3) ? 0 : 8);
            entryRequestDetailFragment.w().Y("Facility_Detail_ShowParade_", entertainmentLn.Fn());
            G g13 = G.f62060a;
        }
        return G.f62060a;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData<EntryRequestFacilityV2> liveDataP1 = y().p1();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataP1, viewLifecycleOwner, new l() { // from class: V8.S
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestDetailFragment.z(this.f12250a, (EntryRequestFacilityV2) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        T4 t4D = T4.D(inflater);
        this.binding = t4D;
        if (t4D == null) {
            C4448t.w("binding");
            t4D = null;
        }
        View viewO = t4D.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        T4 t10 = this.binding;
        if (t10 == null) {
            C4448t.w("binding");
            t10 = null;
        }
        ImageButton buttonBack = t10.f52869w;
        C4448t.e(buttonBack, "buttonBack");
        buttonBack.setOnClickListener(new d(buttonBack, this));
    }

    public final U w() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final LocationStoreWrapper x() {
        LocationStoreWrapper locationStoreWrapper = this.locationStoreWrapper;
        if (locationStoreWrapper != null) {
            return locationStoreWrapper;
        }
        C4448t.w("locationStoreWrapper");
        return null;
    }

    public final EntryRequestScreenStore y() {
        EntryRequestScreenStore entryRequestScreenStore = this.sharedStore;
        if (entryRequestScreenStore != null) {
            return entryRequestScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }
}
