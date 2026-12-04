package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import D8.LocationState;
import Ka.l;
import L8.F;
import O7.L;
import T7.h;
import U7.C1908E0;
import U7.C1944r;
import U7.C1952v;
import U7.C1960z0;
import U7.d1;
import U7.q1;
import U7.r1;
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
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Accessibility;
import jp.tokyodisneyresort.portalapp.domain.data.Announcement;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentType;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.AllNightDayOperationTimeLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import jp.tokyodisneyresort.portalapp.ui.common.OperationTimeLayoutView;
import jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapActivity;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestDetailFragment;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p070x8.P;
import p079za.G;
import p079za.q;
import w7.U;
import x7.V4;

/* JADX INFO: compiled from: EntryRequestDetailFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ5\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010!\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u00020\u00182\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010;\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010C\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010K\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010S\u001a\u00020L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010R¨\u0006T"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestDetailFragment;", "Le7/b;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingV7;", "operating", "Landroid/view/View;", "v", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingV7;)Landroid/view/View;", "", "operatingTime", "w", "(Ljava/lang/String;)Landroid/view/View;", "Ljp/tokyodisneyresort/portalapp/ui/common/AllNightDayOperationTimeLayoutView$a;", "allNightDayOperationTimeLayoutDate", "showLineCutStatusMessage", "operatingStatus", "", "operatingMessageColor", "u", "(Ljp/tokyodisneyresort/portalapp/ui/common/AllNightDayOperationTimeLayoutView$a;Ljava/lang/String;Ljava/lang/String;I)Landroid/view/View;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Announcement;", "announcement", "Lza/G;", "C", "(Ljava/util/List;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lx7/V4;", "b", "Lx7/V4;", "binding", "Lw8/d;", "c", "Lw8/d;", "getDispatcher", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "A", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;)V", "sharedStore", "Lx8/P;", "e", "Lx8/P;", "getActionCreator", "()Lx8/P;", "setActionCreator", "(Lx8/P;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "f", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "y", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationStoreWrapper", "Lw7/U;", "g", "Lw7/U;", "x", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class EntryRequestDetailFragment extends e7.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private V4 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public EntryRequestScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public P actionCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public LocationStoreWrapper locationStoreWrapper;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ EntryRequestDetailFragment b;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestDetailFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0104a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ a b;

            public C0104a(View view, a aVar) {
                this.a = view;
                this.b = aVar;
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

        public a(View view, EntryRequestDetailFragment entryRequestDetailFragment) {
            this.a = view;
            this.b = entryRequestDetailFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new C0104a(this.a, this)));
            P1.d.a(this.b).L(R.id.action_entryRequestDetailFragment_to_entryRequestTimeSelectFragment);
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Long.valueOf(((Accessibility) t).N9()), Long.valueOf(((Accessibility) t2).N9()));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ EntryRequestDetailFragment b;
        final /* synthetic */ Entertainment c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ c b;

            public a(View view, c cVar) {
                this.a = view;
                this.b = cVar;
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

        public c(View view, EntryRequestDetailFragment entryRequestDetailFragment, Entertainment entertainment) {
            this.a = view;
            this.b = entryRequestDetailFragment;
            this.c = entertainment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            EntryRequestDetailFragment entryRequestDetailFragment = this.b;
            DetailMapActivity.Companion companion = DetailMapActivity.INSTANCE;
            Context contextRequireContext = entryRequestDetailFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            entryRequestDetailFragment.startActivity(companion.a(contextRequireContext, this.c.getId(), h.c, (240 & 8) != 0 ? false : false, (240 & 16) != 0 ? null : null, (240 & 32) != 0 ? n.e.b : null, (240 & 64) != 0 ? null : null, (240 & 128) != 0 ? null : null));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ EntryRequestDetailFragment b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ d b;

            public a(View view, d dVar) {
                this.a = view;
                this.b = dVar;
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

        public d(View view, EntryRequestDetailFragment entryRequestDetailFragment) {
            this.a = view;
            this.b = entryRequestDetailFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            P1.d.a(this.b).R();
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Long.valueOf(((Announcement) t).N9()), Long.valueOf(((Announcement) t2).N9()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B(EntryRequestDetailFragment entryRequestDetailFragment, EntryRequestFacilityV2 entryRequestFacility) {
        List<EntertainmentOperatingV7> listK;
        boolean z;
        boolean z2;
        List listT0;
        String name;
        C1346t.f(entryRequestFacility, "entryRequestFacility");
        boolean zHn = entryRequestFacility.hn();
        V4 v4 = entryRequestDetailFragment.binding;
        V4 v5 = null;
        if (v4 == null) {
            C1346t.w("binding");
            v4 = null;
        }
        TextView nextStepText = v4.E;
        C1346t.e(nextStepText, "nextStepText");
        nextStepText.setVisibility(!zHn ? 0 : 8);
        V4 v6 = entryRequestDetailFragment.binding;
        if (v6 == null) {
            C1346t.w("binding");
            v6 = null;
        }
        Space buttonPadding = v6.y;
        C1346t.e(buttonPadding, "buttonPadding");
        buttonPadding.setVisibility(!zHn ? 0 : 8);
        V4 v7 = entryRequestDetailFragment.binding;
        if (v7 == null) {
            C1346t.w("binding");
            v7 = null;
        }
        TextView nextStepText2 = v7.E;
        C1346t.e(nextStepText2, "nextStepText");
        nextStepText2.setOnClickListener(new a(nextStepText2, entryRequestDetailFragment));
        Entertainment entertainmentFn = entryRequestFacility.fn();
        if (entertainmentFn != null) {
            g8.a openState = ((LocationState) entryRequestDetailFragment.y().getStore().b()).getOpenState();
            boolean zM = C1952v.m(entertainmentFn, openState);
            V4 v8 = entryRequestDetailFragment.binding;
            if (v8 == null) {
                C1346t.w("binding");
                v8 = null;
            }
            FacilityDetailTopView facilityDetailTopView = v8.M;
            facilityDetailTopView.setImageData(new FacilityDetailTopView.FacilityDetailTopImageData(C1952v.g(entertainmentFn), Integer.valueOf(entertainmentFn.ne())));
            facilityDetailTopView.setThumbnail(entertainmentFn.mh());
            facilityDetailTopView.setName(entertainmentFn.getName());
            Context contextRequireContext = entryRequestDetailFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            facilityDetailTopView.setLocationArea(C1952v.h(entertainmentFn, contextRequireContext));
            facilityDetailTopView.setSponsor(entertainmentFn.od());
            V4 v10 = entryRequestDetailFragment.binding;
            if (v10 == null) {
                C1346t.w("binding");
                v10 = null;
            }
            Button buttonMap = v10.x;
            C1346t.e(buttonMap, "buttonMap");
            buttonMap.setOnClickListener(new c(buttonMap, entryRequestDetailFragment, entertainmentFn));
            V4 v11 = entryRequestDetailFragment.binding;
            if (v11 == null) {
                C1346t.w("binding");
                v11 = null;
            }
            TextView textOverview = v11.L;
            C1346t.e(textOverview, "textOverview");
            d1.b(textOverview, entertainmentFn.Kb());
            entryRequestDetailFragment.C(entertainmentFn.Eg());
            V4 v12 = entryRequestDetailFragment.binding;
            if (v12 == null) {
                C1346t.w("binding");
                v12 = null;
            }
            Button buttonMap2 = v12.x;
            C1346t.e(buttonMap2, "buttonMap");
            buttonMap2.setVisibility(C1908E0.b(entertainmentFn) ? 0 : 8);
            V4 v13 = entryRequestDetailFragment.binding;
            if (v13 == null) {
                C1346t.w("binding");
                v13 = null;
            }
            LinearLayout menuButtonContainer = v13.D;
            C1346t.e(menuButtonContainer, "menuButtonContainer");
            V4 v14 = entryRequestDetailFragment.binding;
            if (v14 == null) {
                C1346t.w("binding");
                v14 = null;
            }
            LinearLayout menuButtonContainer2 = v14.D;
            C1346t.e(menuButtonContainer2, "menuButtonContainer");
            menuButtonContainer.setVisibility(r1.a(menuButtonContainer2) ? 0 : 8);
            V4 v15 = entryRequestDetailFragment.binding;
            if (v15 == null) {
                C1346t.w("binding");
                v15 = null;
            }
            TextView textEntryRequest = v15.J;
            C1346t.e(textEntryRequest, "textEntryRequest");
            textEntryRequest.setVisibility(C1944r.C(entertainmentFn, zM) ? 0 : 8);
            EntertainmentType entertainmentTypeCn = entertainmentFn.cn();
            if (entertainmentTypeCn != null && (name = entertainmentTypeCn.getName()) != null) {
                if (name.length() <= 0) {
                    name = null;
                }
                if (name != null) {
                    V4 v16 = entryRequestDetailFragment.binding;
                    if (v16 == null) {
                        C1346t.w("binding");
                        v16 = null;
                    }
                    LinearLayout linearLayout = v16.A;
                    Context contextRequireContext2 = entryRequestDetailFragment.requireContext();
                    C1346t.e(contextRequireContext2, "requireContext(...)");
                    linearLayout.addView(new F(contextRequireContext2, R.string.label_details_type, name));
                    G g = G.a;
                }
            }
            List<String> listD = C1952v.d(entertainmentFn);
            if (listD.isEmpty()) {
                listD = null;
            }
            if (listD != null) {
                V4 v17 = entryRequestDetailFragment.binding;
                if (v17 == null) {
                    C1346t.w("binding");
                    v17 = null;
                }
                LinearLayout linearLayout2 = v17.A;
                Context contextRequireContext3 = entryRequestDetailFragment.requireContext();
                C1346t.e(contextRequireContext3, "requireContext(...)");
                linearLayout2.addView(new F(contextRequireContext3, R.string.label_details_good_to_know, listD));
                G g2 = G.a;
            }
            Collection collectionQa = entertainmentFn.Qa();
            if (collectionQa.isEmpty()) {
                collectionQa = null;
            }
            if (collectionQa != null && (listT0 = C1321q.T0(collectionQa, new b())) != null) {
                ArrayList arrayList = new ArrayList(C1321q.v(listT0, 10));
                Iterator it = listT0.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Accessibility) it.next()).getName());
                }
                V4 v18 = entryRequestDetailFragment.binding;
                if (v18 == null) {
                    C1346t.w("binding");
                    v18 = null;
                }
                LinearLayout linearLayout3 = v18.A;
                Context contextRequireContext4 = entryRequestDetailFragment.requireContext();
                C1346t.e(contextRequireContext4, "requireContext(...)");
                linearLayout3.addView(new F(contextRequireContext4, R.string.label_details_accessibilities, arrayList));
                G g3 = G.a;
            }
            V4 v19 = entryRequestDetailFragment.binding;
            if (v19 == null) {
                C1346t.w("binding");
                v19 = null;
            }
            TextView notesText = v19.F;
            C1346t.e(notesText, "notesText");
            d1.b(notesText, entertainmentFn.na());
            V4 v20 = entryRequestDetailFragment.binding;
            if (v20 == null) {
                C1346t.w("binding");
                v20 = null;
            }
            TextView textFacilityStatus = v20.K;
            C1346t.e(textFacilityStatus, "textFacilityStatus");
            d1.j(textFacilityStatus, C1944r.c(entertainmentFn, zM));
            if (C1944r.v(entertainmentFn)) {
                if (zM && C1944r.k(entertainmentFn)) {
                    boolean zA = openState.a(entertainmentFn.K6());
                    Entertainment entertainmentFn2 = entryRequestFacility.fn();
                    if (entertainmentFn2 == null || (listK = C1944r.r(entertainmentFn2)) == null) {
                        listK = C1321q.k();
                    }
                    if (listK != null && listK.isEmpty()) {
                        z = false;
                        break;
                    }
                    Iterator<T> it2 = listK.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z = false;
                            break;
                        }
                        if (((EntertainmentOperatingV7) it2.next()).fn() != null) {
                            z = true;
                            break;
                        }
                    }
                    if (listK != null && listK.isEmpty()) {
                        z2 = false;
                        break;
                    }
                    Iterator<T> it3 = listK.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z2 = false;
                            break;
                        }
                        if (((EntertainmentOperatingV7) it3.next()).bn() != L.c) {
                            z2 = true;
                            break;
                        }
                    }
                    Drawable drawableE = (zA || z || z2) ? androidx.core.content.a.e(entryRequestDetailFragment.requireContext(), R.drawable.divider_16dp) : androidx.core.content.a.e(entryRequestDetailFragment.requireContext(), R.drawable.divider_8dp);
                    V4 v21 = entryRequestDetailFragment.binding;
                    if (v21 == null) {
                        C1346t.w("binding");
                        v21 = null;
                    }
                    v21.C.setDividerDrawable(drawableE);
                    V4 v22 = entryRequestDetailFragment.binding;
                    if (v22 == null) {
                        C1346t.w("binding");
                        v22 = null;
                    }
                    TextView textAllNightDay = v22.I;
                    C1346t.e(textAllNightDay, "textAllNightDay");
                    textAllNightDay.setVisibility(zA ? 0 : 8);
                    V4 v23 = entryRequestDetailFragment.binding;
                    if (v23 == null) {
                        C1346t.w("binding");
                        v23 = null;
                    }
                    LinearLayout layoutPerformingTime = v23.C;
                    C1346t.e(layoutPerformingTime, "layoutPerformingTime");
                    layoutPerformingTime.setVisibility(0);
                    if (zA) {
                        for (EntertainmentOperatingV7 entertainmentOperatingV7 : C1944r.r(entertainmentFn)) {
                            C1346t.c(entertainmentOperatingV7);
                            Context contextRequireContext5 = entryRequestDetailFragment.requireContext();
                            C1346t.e(contextRequireContext5, "requireContext(...)");
                            q qVarG = C1944r.g(entertainmentOperatingV7, contextRequireContext5, v5, 2, v5);
                            String str = (String) qVarG.a();
                            int iIntValue = ((Number) qVarG.b()).intValue();
                            V4 v24 = entryRequestDetailFragment.binding;
                            if (v24 == null) {
                                C1346t.w("binding");
                                v24 = v5;
                            }
                            v24.C.addView(entryRequestDetailFragment.u(new AllNightDayOperationTimeLayoutView.AllNightDayOperationTimeLayoutDate(entertainmentOperatingV7.in(), entertainmentOperatingV7.Zm(), entertainmentOperatingV7.jn(), C1944r.A(entertainmentOperatingV7, v5, 1, v5) ? R.color.b4 : R.color.g3), entertainmentOperatingV7.gn(), str, iIntValue));
                            v5 = null;
                        }
                    } else {
                        for (EntertainmentOperatingV7 entertainmentOperatingV8 : C1944r.r(entertainmentFn)) {
                            V4 v25 = entryRequestDetailFragment.binding;
                            if (v25 == null) {
                                C1346t.w("binding");
                                v25 = null;
                            }
                            LinearLayout linearLayout4 = v25.C;
                            C1346t.c(entertainmentOperatingV8);
                            linearLayout4.addView(entryRequestDetailFragment.v(entertainmentOperatingV8));
                        }
                    }
                } else if (!zM && C1944r.l(entertainmentFn)) {
                    V4 v26 = entryRequestDetailFragment.binding;
                    if (v26 == null) {
                        C1346t.w("binding");
                        v26 = null;
                    }
                    LinearLayout layoutPerformingTime2 = v26.C;
                    C1346t.e(layoutPerformingTime2, "layoutPerformingTime");
                    layoutPerformingTime2.setVisibility(0);
                    Context contextRequireContext6 = entryRequestDetailFragment.requireContext();
                    C1346t.e(contextRequireContext6, "requireContext(...)");
                    String strH = C1944r.h(entertainmentFn, contextRequireContext6);
                    if (!s.i0(strH)) {
                        V4 v27 = entryRequestDetailFragment.binding;
                        if (v27 == null) {
                            C1346t.w("binding");
                            v27 = null;
                        }
                        v27.C.addView(entryRequestDetailFragment.w(strH));
                    }
                }
            }
            V4 v28 = entryRequestDetailFragment.binding;
            if (v28 == null) {
                C1346t.w("binding");
                v28 = null;
            }
            LinearLayout operatingLayout = v28.G;
            C1346t.e(operatingLayout, "operatingLayout");
            V4 v29 = entryRequestDetailFragment.binding;
            if (v29 == null) {
                C1346t.w("binding");
                v29 = null;
            }
            LinearLayout operatingLayout2 = v29.G;
            C1346t.e(operatingLayout2, "operatingLayout");
            operatingLayout.setVisibility(r1.a(operatingLayout2) ? 0 : 8);
            V4 v30 = entryRequestDetailFragment.binding;
            if (v30 == null) {
                C1346t.w("binding");
                v30 = null;
            }
            LinearLayout overviewLayout = v30.H;
            C1346t.e(overviewLayout, "overviewLayout");
            V4 v31 = entryRequestDetailFragment.binding;
            if (v31 == null) {
                C1346t.w("binding");
                v31 = null;
            }
            LinearLayout overviewLayout2 = v31.H;
            C1346t.e(overviewLayout2, "overviewLayout");
            overviewLayout.setVisibility(r1.a(overviewLayout2) ? 0 : 8);
            entryRequestDetailFragment.x().Y("Facility_Detail_ShowParade_", entertainmentFn.Zm());
            G g4 = G.a;
        }
        return G.a;
    }

    private final void C(List<? extends Announcement> announcement) {
        List<Announcement> listT0;
        V4 v4 = null;
        if (announcement.isEmpty()) {
            announcement = null;
        }
        if (announcement == null || (listT0 = C1321q.T0(announcement, new e())) == null) {
            V4 v5 = this.binding;
            if (v5 == null) {
                C1346t.w("binding");
            } else {
                v4 = v5;
            }
            LinearLayout layoutAnnouncement = v4.B;
            C1346t.e(layoutAnnouncement, "layoutAnnouncement");
            layoutAnnouncement.setVisibility(8);
            return;
        }
        for (Announcement announcement2 : listT0) {
            TextView textView = new TextView(getContext());
            d1.c(textView, R.style.C4B4);
            textView.setText(announcement2.Zm());
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
            V4 v6 = this.binding;
            if (v6 == null) {
                C1346t.w("binding");
                v6 = null;
            }
            v6.B.addView(textView, layoutParams);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final View u(AllNightDayOperationTimeLayoutView.AllNightDayOperationTimeLayoutDate allNightDayOperationTimeLayoutDate, String showLineCutStatusMessage, String operatingStatus, int operatingMessageColor) {
        LayoutInflater layoutInflater = getLayoutInflater();
        int i = R.layout.layout_all_night_day_operation;
        V4 v4 = this.binding;
        if (v4 == null) {
            C1346t.w("binding");
            v4 = null;
        }
        View viewInflate = layoutInflater.inflate(i, (ViewGroup) v4.z, false);
        C1346t.d(viewInflate, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.common.AllNightDayOperationTimeLayoutView");
        AllNightDayOperationTimeLayoutView allNightDayOperationTimeLayoutView = (AllNightDayOperationTimeLayoutView) viewInflate;
        allNightDayOperationTimeLayoutView.setOperationData(allNightDayOperationTimeLayoutDate);
        TextView textView = allNightDayOperationTimeLayoutView.getBinding().C;
        C1346t.c(textView);
        d1.j(textView, showLineCutStatusMessage);
        d1.d(textView, R.color.b4);
        TextView textView2 = allNightDayOperationTimeLayoutView.getBinding().A;
        C1346t.c(textView2);
        d1.j(textView2, operatingStatus);
        d1.d(textView2, operatingMessageColor);
        C1346t.e(viewInflate, "apply(...)");
        return viewInflate;
    }

    private final View v(EntertainmentOperatingV7 operating) {
        LayoutInflater layoutInflater = getLayoutInflater();
        int i = R.layout.layout_guide_time;
        V4 v4 = this.binding;
        if (v4 == null) {
            C1346t.w("binding");
            v4 = null;
        }
        View viewInflate = layoutInflater.inflate(i, (ViewGroup) v4.z, false);
        OperationTimeLayoutView operationTimeLayoutView = (OperationTimeLayoutView) viewInflate.findViewById(R.id.operation_time_layout);
        Date dateIn = operating.in();
        String string = operationTimeLayoutView.getContext().getString(R.string.label_time);
        C1346t.e(string, "getString(...)");
        String strA = M.a(dateIn, string);
        Context context = operationTimeLayoutView.getContext();
        C1346t.e(context, "getContext(...)");
        operationTimeLayoutView.d(strA, C1944r.e(operating, context), operating.jn(), C1944r.A(operating, null, 1, null) ? R.color.b4 : R.color.g3);
        Context context2 = operationTimeLayoutView.getContext();
        C1346t.e(context2, "getContext(...)");
        if (C1944r.e(operating, context2).length() == 0) {
            operationTimeLayoutView.c();
        }
        String strGn = operating.gn();
        TextView textView = (TextView) viewInflate.findViewById(R.id.show_line_cut_status_text);
        C1346t.c(textView);
        d1.j(textView, strGn);
        d1.d(textView, R.color.b4);
        Context context3 = viewInflate.getContext();
        C1346t.e(context3, "getContext(...)");
        q qVarG = C1944r.g(operating, context3, null, 2, null);
        String str = (String) qVarG.a();
        int iIntValue = ((Number) qVarG.b()).intValue();
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.guide_label_text);
        C1346t.c(textView2);
        d1.j(textView2, str);
        d1.d(textView2, iIntValue);
        C1346t.e(viewInflate, "apply(...)");
        return viewInflate;
    }

    private final View w(String operatingTime) {
        TextView textView = new TextView(getContext());
        d1.c(textView, R.style.S2B4);
        textView.setGravity(17);
        textView.setText(operatingTime);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return textView;
    }

    public final EntryRequestScreenStore A() {
        EntryRequestScreenStore entryRequestScreenStore = this.sharedStore;
        if (entryRequestScreenStore != null) {
            return entryRequestScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LiveData<EntryRequestFacilityV2> liveDataP1 = A().p1();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataP1, viewLifecycleOwner, new l() { // from class: W8.S
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestDetailFragment.B(this.a, (EntryRequestFacilityV2) obj);
            }
        });
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        ViewDataBinding viewDataBindingD = V4.D(inflater);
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
        V4 v4 = this.binding;
        if (v4 == null) {
            C1346t.w("binding");
            v4 = null;
        }
        ImageButton buttonBack = v4.w;
        C1346t.e(buttonBack, "buttonBack");
        buttonBack.setOnClickListener(new d(buttonBack, this));
    }

    public final U x() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final LocationStoreWrapper y() {
        LocationStoreWrapper locationStoreWrapper = this.locationStoreWrapper;
        if (locationStoreWrapper != null) {
            return locationStoreWrapper;
        }
        C1346t.w("locationStoreWrapper");
        return null;
    }
}
