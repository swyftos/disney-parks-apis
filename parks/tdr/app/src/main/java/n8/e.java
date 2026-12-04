package N8;

import D8.P;
import D8.User;
import I8.q0;
import Ka.l;
import L8.F;
import L8.e0;
import N3.h;
import O3.i;
import U7.C1908E0;
import U7.C1952v;
import U7.C1960z0;
import U7.J;
import U7.d1;
import U7.q1;
import U7.r1;
import Ua.s;
import Z7.g;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Accessibility;
import jp.tokyodisneyresort.portalapp.domain.data.Announcement;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionEffect;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Restriction;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapActivity;
import jp.tokyodisneyresort.portalapp.ui.user.NotificationSettingsActivity;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p066w8.ActionCreate;
import p079za.G;
import x7.n5;

/* JADX INFO: compiled from: FacilityDetailFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0083\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004*\u00014\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\u0004R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R \u00103\u001a\b\u0012\u0004\u0012\u00020\u00070.8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001c\u0010=\u001a\u0002088&@&X¦\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R(\u0010D\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020\u00070>8&@&X¦\u000e¢\u0006\f\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR(\u0010H\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020E0>8&@&X¦\u000e¢\u0006\f\u001a\u0004\bF\u0010A\"\u0004\bG\u0010C¨\u0006I"}, d2 = {"LN8/e;", "Le7/b;", "LL8/e0;", "<init>", "()V", "", "autoRidePhotoLink", "Lza/G;", "P", "(Ljava/lang/Boolean;)V", "LP7/a;", "facility", "O", "(LP7/a;)V", "LB8/b;", "coroutineActionError", "J", "(LB8/b;)Z", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "onResume", "onPause", "Lx7/n5;", "b", "Lx7/n5;", "binding", "Ljp/tokyodisneyresort/portalapp/flux/stores/FacilityDetailScreenStore;", "c", "Ljp/tokyodisneyresort/portalapp/flux/stores/FacilityDetailScreenStore;", "H", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FacilityDetailScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FacilityDetailScreenStore;)V", "store", "Lkotlin/Function0;", "d", "LKa/a;", "F", "()LKa/a;", "onBackButtonClick", "N8/e$d", "e", "LN8/e$d;", "settingsReceiver", "Lw8/d;", "B", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Lkotlin/Function1;", "LO8/c;", "G", "()LKa/l;", "setOnNextStepClick", "(LKa/l;)V", "onNextStepClick", "", "D", "setGetNextStepLabel", "getNextStepLabel", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class e extends e7.b implements e0 {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private n5 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public FacilityDetailScreenStore store;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Ka.a<G> onBackButtonClick = new Ka.a() { // from class: N8.a
        @Override // Ka.a
        public final Object invoke() {
            return e.N(this.a);
        }
    };

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final d settingsReceiver = new d();

    /* JADX INFO: compiled from: FacilityDetailFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class a implements l<?, G> {

        /* JADX INFO: renamed from: N8.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FacilityDetailFragment.kt */
        @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"N8/e$a$a", "LN3/h;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "LO3/i;", "target", "", "isFirstResource", "k", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;LO3/i;Z)Z", "resource", "Lx3/a;", "dataSource", "a", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;LO3/i;Lx3/a;Z)Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0034a implements h<Drawable> {
            final /* synthetic */ e a;

            C0034a(e eVar) {
                this.a = eVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean f(Drawable resource, Object model, i<Drawable> target, x3.a dataSource, boolean isFirstResource) {
                C1346t.f(resource, "resource");
                C1346t.f(model, "model");
                C1346t.f(target, "target");
                C1346t.f(dataSource, "dataSource");
                n5 n5Var = this.a.binding;
                if (n5Var == null) {
                    C1346t.w("binding");
                    n5Var = null;
                }
                n5Var.C.setScaleType(ImageView.ScaleType.CENTER_CROP);
                return false;
            }

            public boolean k(GlideException e, Object model, i<Drawable> target, boolean isFirstResource) {
                C1346t.f(target, "target");
                n5 n5Var = this.a.binding;
                if (n5Var == null) {
                    C1346t.w("binding");
                    n5Var = null;
                }
                n5Var.C.setScaleType(ImageView.ScaleType.CENTER);
                return false;
            }
        }

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class b implements View.OnClickListener {
            final /* synthetic */ e a;
            final /* synthetic */ P7.a b;

            public b(e eVar, P7.a aVar) {
                this.a = eVar;
                this.b = aVar;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) this.a.H().c().e();
                O7.l lVarA = bVar != null ? jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.a(bVar) : null;
                e eVar = this.a;
                DetailMapActivity.Companion companion = DetailMapActivity.INSTANCE;
                Context contextRequireContext = eVar.requireContext();
                C1346t.e(contextRequireContext, "requireContext(...)");
                eVar.startActivity(companion.a(contextRequireContext, this.b.getId(), T7.h.b, (240 & 8) != 0 ? false : false, (240 & 16) != 0 ? null : lVarA, (240 & 32) != 0 ? n.e.b : null, (240 & 64) != 0 ? null : null, (240 & 128) != 0 ? null : null));
            }
        }

        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class c<T> implements Comparator {
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return Ba.a.d(Long.valueOf(((AttractionEffect) t).N9()), Long.valueOf(((AttractionEffect) t2).N9()));
            }
        }

        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class d<T> implements Comparator {
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return Ba.a.d(Long.valueOf(((Restriction) t).N9()), Long.valueOf(((Restriction) t2).N9()));
            }
        }

        /* JADX INFO: renamed from: N8.e$a$e, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0035e<T> implements Comparator {
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return Ba.a.d(Long.valueOf(((Accessibility) t).N9()), Long.valueOf(((Accessibility) t2).N9()));
            }
        }

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class f implements View.OnClickListener {
            final /* synthetic */ View a;
            final /* synthetic */ e b;
            final /* synthetic */ O8.c c;

            /* JADX INFO: renamed from: N8.e$a$f$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LambdaListeners.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class C0036a implements l<Long, G> {
                final /* synthetic */ View a;
                final /* synthetic */ f b;

                public C0036a(View view, f fVar) {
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

            public f(View view, e eVar, O8.c cVar) {
                this.a = view;
                this.b = eVar;
                this.c = cVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                this.a.setOnClickListener(null);
                Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new C0036a(this.a, this)));
                this.b.G().invoke(this.c);
            }
        }

        a() {
        }

        public final void a(O8.c it) {
            List<String> listK;
            List listT0;
            List listT1;
            List listT2;
            C1346t.f(it, "it");
            P7.a aVarL4 = it.L4();
            jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) e.this.H().c().e();
            if (bVar == null) {
                return;
            }
            n5 n5Var = e.this.binding;
            if (n5Var == null) {
                C1346t.w("binding");
                n5Var = null;
            }
            n5Var.B.removeAllViews();
            n5 n5Var2 = e.this.binding;
            if (n5Var2 == null) {
                C1346t.w("binding");
                n5Var2 = null;
            }
            ImageView image = n5Var2.C;
            C1346t.e(image, "image");
            J.i(image, C1952v.g(aVarL4), bVar.getIconRes(), new C0034a(e.this), null, false, 24, null);
            String strOd = aVarL4.od();
            if (strOd == null || s.i0(strOd)) {
                strOd = null;
            }
            String string = strOd != null ? e.this.getString(R.string.label_sponsor_presented_by, new Object[]{strOd}) : null;
            n5 n5Var3 = e.this.binding;
            if (n5Var3 == null) {
                C1346t.w("binding");
                n5Var3 = null;
            }
            TextView textSponsor = n5Var3.Q;
            C1346t.e(textSponsor, "textSponsor");
            d1.j(textSponsor, string);
            n5 n5Var4 = e.this.binding;
            if (n5Var4 == null) {
                C1346t.w("binding");
                n5Var4 = null;
            }
            TextView textLocationArea = n5Var4.O;
            C1346t.e(textLocationArea, "textLocationArea");
            Context contextRequireContext = e.this.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            d1.j(textLocationArea, C1952v.h(aVarL4, contextRequireContext));
            n5 n5Var5 = e.this.binding;
            if (n5Var5 == null) {
                C1346t.w("binding");
                n5Var5 = null;
            }
            TextView title = n5Var5.R;
            C1346t.e(title, "title");
            d1.j(title, aVarL4.getName());
            n5 n5Var6 = e.this.binding;
            if (n5Var6 == null) {
                C1346t.w("binding");
                n5Var6 = null;
            }
            Button buttonMap = n5Var6.y;
            C1346t.e(buttonMap, "buttonMap");
            buttonMap.setVisibility(C1908E0.b(it.F4()) ? 0 : 8);
            n5 n5Var7 = e.this.binding;
            if (n5Var7 == null) {
                C1346t.w("binding");
                n5Var7 = null;
            }
            Button buttonMap2 = n5Var7.y;
            C1346t.e(buttonMap2, "buttonMap");
            buttonMap2.setOnClickListener(new b(e.this, aVarL4));
            n5 n5Var8 = e.this.binding;
            if (n5Var8 == null) {
                C1346t.w("binding");
                n5Var8 = null;
            }
            TextView textOverview = n5Var8.P;
            C1346t.e(textOverview, "textOverview");
            d1.b(textOverview, aVarL4.Kb());
            e.this.O(aVarL4);
            Integer numB4 = it.B4();
            if (numB4 != null) {
                e eVar = e.this;
                int iIntValue = numB4.intValue();
                n5 n5Var9 = eVar.binding;
                if (n5Var9 == null) {
                    C1346t.w("binding");
                    n5Var9 = null;
                }
                LinearLayout linearLayout = n5Var9.B;
                Context contextRequireContext2 = eVar.requireContext();
                C1346t.e(contextRequireContext2, "requireContext(...)");
                linearLayout.addView(new F(contextRequireContext2, R.string.label_premier_access_performance_time, eVar.getString(R.string.label_show_performance_time_format, new Object[]{String.valueOf(iIntValue)})));
                G g = G.a;
            }
            Collection collectionH4 = it.H4();
            if (collectionH4.isEmpty()) {
                collectionH4 = null;
            }
            if (collectionH4 != null && (listT2 = C1321q.T0(collectionH4, new c())) != null) {
                ArrayList arrayList = new ArrayList(C1321q.v(listT2, 10));
                Iterator it2 = listT2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((AttractionEffect) it2.next()).getName());
                }
                e eVar2 = e.this;
                n5 n5Var10 = eVar2.binding;
                if (n5Var10 == null) {
                    C1346t.w("binding");
                    n5Var10 = null;
                }
                LinearLayout linearLayout2 = n5Var10.B;
                Context contextRequireContext3 = eVar2.requireContext();
                C1346t.e(contextRequireContext3, "requireContext(...)");
                linearLayout2.addView(new F(contextRequireContext3, R.string.label_details_type, arrayList));
                G g2 = G.a;
            }
            List<String> listD = C1952v.d(it.L4());
            if (listD.isEmpty()) {
                listD = null;
            }
            if (listD != null) {
                e eVar3 = e.this;
                n5 n5Var11 = eVar3.binding;
                if (n5Var11 == null) {
                    C1346t.w("binding");
                    n5Var11 = null;
                }
                LinearLayout linearLayout3 = n5Var11.B;
                Context contextRequireContext4 = eVar3.requireContext();
                C1346t.e(contextRequireContext4, "requireContext(...)");
                linearLayout3.addView(new F(contextRequireContext4, R.string.label_details_good_to_know, listD));
                G g3 = G.a;
            }
            Collection collectionM4 = it.M4();
            if (collectionM4.isEmpty()) {
                collectionM4 = null;
            }
            if (collectionM4 != null && (listT1 = C1321q.T0(collectionM4, new d())) != null) {
                ArrayList arrayList2 = new ArrayList(C1321q.v(listT1, 10));
                Iterator it3 = listT1.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(((Restriction) it3.next()).Zm());
                }
                e eVar4 = e.this;
                n5 n5Var12 = eVar4.binding;
                if (n5Var12 == null) {
                    C1346t.w("binding");
                    n5Var12 = null;
                }
                LinearLayout linearLayout4 = n5Var12.B;
                Context contextRequireContext5 = eVar4.requireContext();
                C1346t.e(contextRequireContext5, "requireContext(...)");
                linearLayout4.addView(new F(contextRequireContext5, R.string.label_details_restriction, arrayList2));
                G g4 = G.a;
            }
            Collection collectionQa = it.L4().Qa();
            if (collectionQa.isEmpty()) {
                collectionQa = null;
            }
            if (collectionQa != null && (listT0 = C1321q.T0(collectionQa, new C0035e())) != null) {
                ArrayList arrayList3 = new ArrayList(C1321q.v(listT0, 10));
                Iterator it4 = listT0.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(((Accessibility) it4.next()).getName());
                }
                e eVar5 = e.this;
                n5 n5Var13 = eVar5.binding;
                if (n5Var13 == null) {
                    C1346t.w("binding");
                    n5Var13 = null;
                }
                LinearLayout linearLayout5 = n5Var13.B;
                Context contextRequireContext6 = eVar5.requireContext();
                C1346t.e(contextRequireContext6, "requireContext(...)");
                linearLayout5.addView(new F(contextRequireContext6, R.string.label_details_accessibilities, arrayList3));
                G g5 = G.a;
            }
            n5 n5Var14 = e.this.binding;
            if (n5Var14 == null) {
                C1346t.w("binding");
                n5Var14 = null;
            }
            TextView notesText = n5Var14.I;
            C1346t.e(notesText, "notesText");
            d1.b(notesText, it.L4().na());
            List list = (List) e.this.H().b().e();
            if (list != null) {
                listK = new ArrayList<>();
                Iterator it5 = list.iterator();
                while (it5.hasNext()) {
                    TicketInfoV7 ticketInfoV7Bn = ((p8.a) it5.next()).g().bn();
                    String strEh = ticketInfoV7Bn != null ? ticketInfoV7Bn.eh() : null;
                    if (strEh != null) {
                        listK.add(strEh);
                    }
                }
            } else {
                listK = C1321q.k();
            }
            boolean zK4 = it.K4(listK);
            n5 n5Var15 = e.this.binding;
            if (n5Var15 == null) {
                C1346t.w("binding");
                n5Var15 = null;
            }
            TextView nextStepText = n5Var15.H;
            C1346t.e(nextStepText, "nextStepText");
            nextStepText.setVisibility(zK4 ? 0 : 8);
            n5 n5Var16 = e.this.binding;
            if (n5Var16 == null) {
                C1346t.w("binding");
                n5Var16 = null;
            }
            Space buttonPadding = n5Var16.z;
            C1346t.e(buttonPadding, "buttonPadding");
            buttonPadding.setVisibility(zK4 ? 0 : 8);
            n5 n5Var17 = e.this.binding;
            if (n5Var17 == null) {
                C1346t.w("binding");
                n5Var17 = null;
            }
            n5Var17.H.setText(e.this.D().invoke(it));
            n5 n5Var18 = e.this.binding;
            if (n5Var18 == null) {
                C1346t.w("binding");
                n5Var18 = null;
            }
            TextView nextStepText2 = n5Var18.H;
            C1346t.e(nextStepText2, "nextStepText");
            nextStepText2.setOnClickListener(new f(nextStepText2, e.this, it));
            n5 n5Var19 = e.this.binding;
            if (n5Var19 == null) {
                C1346t.w("binding");
                n5Var19 = null;
            }
            LinearLayout menuButtonContainerWrapper = n5Var19.G;
            C1346t.e(menuButtonContainerWrapper, "menuButtonContainerWrapper");
            n5 n5Var20 = e.this.binding;
            if (n5Var20 == null) {
                C1346t.w("binding");
                n5Var20 = null;
            }
            LinearLayout menuButtonContainer = n5Var20.F;
            C1346t.e(menuButtonContainer, "menuButtonContainer");
            menuButtonContainerWrapper.setVisibility(r1.a(menuButtonContainer) ? 0 : 8);
            e eVar6 = e.this;
            AttractionV2 attractionV2L4 = it.L4();
            AttractionV2 attractionV2 = attractionV2L4 instanceof AttractionV2 ? attractionV2L4 : null;
            eVar6.P(attractionV2 != null ? Boolean.valueOf(attractionV2.bn()) : null);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(Object obj) {
            a((O8.c) obj);
            return G.a;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            e.this.F().invoke();
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Long.valueOf(((Announcement) t).N9()), Long.valueOf(((Announcement) t2).N9()));
        }
    }

    /* JADX INFO: compiled from: FacilityDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"N8/e$d", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lza/G;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d extends BroadcastReceiver {
        d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C1346t.f(context, "context");
            C1346t.f(intent, "intent");
            String action = intent.getAction();
            if (action != null) {
                int iHashCode = action.hashCode();
                if (iHashCode == -1530327060) {
                    if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                        e eVar = e.this;
                        O8.c cVar = (O8.c) eVar.H().e().e();
                        P7.a aVarL4 = cVar != null ? cVar.L4() : null;
                        AttractionV2 attractionV2 = aVarL4 instanceof AttractionV2 ? (AttractionV2) aVarL4 : null;
                        eVar.P(attractionV2 != null ? Boolean.valueOf(attractionV2.bn()) : null);
                        return;
                    }
                    return;
                }
                if (iHashCode == -1184851779 && action.equals("android.location.PROVIDERS_CHANGED") && Build.VERSION.SDK_INT <= 30) {
                    e eVar2 = e.this;
                    O8.c cVar2 = (O8.c) eVar2.H().e().e();
                    P7.a aVarL5 = cVar2 != null ? cVar2.L4() : null;
                    AttractionV2 attractionV3 = aVarL5 instanceof AttractionV2 ? (AttractionV2) aVarL5 : null;
                    eVar2.P(attractionV3 != null ? Boolean.valueOf(attractionV3.bn()) : null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: N8.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class ViewOnClickListenerC0037e implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ e b;

        /* JADX INFO: renamed from: N8.e$e$a */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ ViewOnClickListenerC0037e b;

            public a(View view, ViewOnClickListenerC0037e viewOnClickListenerC0037e) {
                this.a = view;
                this.b = viewOnClickListenerC0037e;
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

        public ViewOnClickListenerC0037e(View view, e eVar) {
            this.a = view;
            this.b = eVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            e eVar = this.b;
            NotificationSettingsActivity.Companion companion = NotificationSettingsActivity.INSTANCE;
            Context contextRequireContext = eVar.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            eVar.startActivity(NotificationSettingsActivity.Companion.b(companion, contextRequireContext, null, 2, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(final e eVar, final B8.b it) {
        C1346t.f(it, "it");
        if (eVar.J(it)) {
            return G.a;
        }
        Ka.a aVar = new Ka.a() { // from class: N8.c
            @Override // Ka.a
            public final Object invoke() {
                return e.L(this.a, it);
            }
        };
        String string = eVar.getString(R.string.label_dialog_title_error);
        C1346t.e(string, "getString(...)");
        Context contextRequireContext = eVar.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        K.s(contextRequireContext, it.getError(), new Ka.a() { // from class: N8.d
            @Override // Ka.a
            public final Object invoke() {
                return e.M();
            }
        }, aVar, L.DIALOG, string, false, 64, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(e eVar, B8.b bVar) {
        p066w8.d dVarB = eVar.B();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarB, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(e eVar) {
        P1.d.a(eVar).R();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(P7.a facility) {
        List<Announcement> listT0;
        n5 n5Var = this.binding;
        n5 n5Var2 = null;
        if (n5Var == null) {
            C1346t.w("binding");
            n5Var = null;
        }
        n5Var.E.removeAllViews();
        n5 n5Var3 = this.binding;
        if (n5Var3 == null) {
            C1346t.w("binding");
            n5Var3 = null;
        }
        LinearLayout layoutAnnouncement = n5Var3.E;
        C1346t.e(layoutAnnouncement, "layoutAnnouncement");
        layoutAnnouncement.setVisibility(0);
        Iterable iterableEg = facility.Eg();
        if (iterableEg.size() <= 0) {
            iterableEg = null;
        }
        if (iterableEg == null || (listT0 = C1321q.T0(iterableEg, new c())) == null) {
            n5 n5Var4 = this.binding;
            if (n5Var4 == null) {
                C1346t.w("binding");
            } else {
                n5Var2 = n5Var4;
            }
            LinearLayout layoutAnnouncement2 = n5Var2.E;
            C1346t.e(layoutAnnouncement2, "layoutAnnouncement");
            layoutAnnouncement2.setVisibility(8);
            return;
        }
        for (Announcement announcement : listT0) {
            TextView textView = new TextView(getContext());
            d1.c(textView, R.style.C4B4);
            textView.setText(announcement.Zm());
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
            n5 n5Var5 = this.binding;
            if (n5Var5 == null) {
                C1346t.w("binding");
                n5Var5 = null;
            }
            n5Var5.E.addView(textView, layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P(Boolean autoRidePhotoLink) {
        UserStoreWrapper userStoreWrapperG3;
        P userStore;
        User user;
        g loginSession;
        if (autoRidePhotoLink != null) {
            q0 activity = getActivity();
            n5 n5Var = null;
            q0 q0Var = activity instanceof q0 ? activity : null;
            if (!((q0Var == null || (userStoreWrapperG3 = q0Var.g3()) == null || (userStore = userStoreWrapperG3.getUserStore()) == null || (user = (User) userStore.b()) == null || (loginSession = user.getLoginSession()) == null) ? false : loginSession.f()) || !autoRidePhotoLink.booleanValue()) {
                n5 n5Var2 = this.binding;
                if (n5Var2 == null) {
                    C1346t.w("binding");
                } else {
                    n5Var = n5Var2;
                }
                LinearLayout rideShotLayout = n5Var.K;
                C1346t.e(rideShotLayout, "rideShotLayout");
                rideShotLayout.setVisibility(8);
                return;
            }
            n5 n5Var3 = this.binding;
            if (n5Var3 == null) {
                C1346t.w("binding");
                n5Var3 = null;
            }
            LinearLayout rideShotLayout2 = n5Var3.K;
            C1346t.e(rideShotLayout2, "rideShotLayout");
            rideShotLayout2.setVisibility(0);
            Context contextRequireContext = requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            if (C(contextRequireContext)) {
                n5 n5Var4 = this.binding;
                if (n5Var4 == null) {
                    C1346t.w("binding");
                    n5Var4 = null;
                }
                TextView rideShotSetting = n5Var4.M;
                C1346t.e(rideShotSetting, "rideShotSetting");
                rideShotSetting.setVisibility(8);
                n5 n5Var5 = this.binding;
                if (n5Var5 == null) {
                    C1346t.w("binding");
                } else {
                    n5Var = n5Var5;
                }
                n5Var.L.setText(getString(R.string.label_attraction_ride_shot_message_app_linking_enabled));
                return;
            }
            n5 n5Var6 = this.binding;
            if (n5Var6 == null) {
                C1346t.w("binding");
                n5Var6 = null;
            }
            TextView rideShotSetting2 = n5Var6.M;
            C1346t.e(rideShotSetting2, "rideShotSetting");
            rideShotSetting2.setVisibility(0);
            n5 n5Var7 = this.binding;
            if (n5Var7 == null) {
                C1346t.w("binding");
                n5Var7 = null;
            }
            TextView rideShotSetting3 = n5Var7.M;
            C1346t.e(rideShotSetting3, "rideShotSetting");
            rideShotSetting3.setOnClickListener(new ViewOnClickListenerC0037e(rideShotSetting3, this));
            n5 n5Var8 = this.binding;
            if (n5Var8 == null) {
                C1346t.w("binding");
            } else {
                n5Var = n5Var8;
            }
            n5Var.L.setText(getString(R.string.label_attraction_ride_shot_message_app_linking_disabled));
        }
    }

    public abstract p066w8.d B();

    public boolean C(Context context) {
        return e0.a.d(this, context);
    }

    public abstract l<O8.c, String> D();

    public Ka.a<G> F() {
        return this.onBackButtonClick;
    }

    public abstract l<O8.c, G> G();

    public final FacilityDetailScreenStore H() {
        FacilityDetailScreenStore facilityDetailScreenStore = this.store;
        if (facilityDetailScreenStore != null) {
            return facilityDetailScreenStore;
        }
        C1346t.w("store");
        return null;
    }

    public abstract boolean J(B8.b coroutineActionError);

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LiveData<? extends O8.c> liveDataE = H().e();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataE, viewLifecycleOwner, new a());
        LiveData<B8.b> liveDataA = H().a();
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner2, new l() { // from class: N8.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return e.K(this.a, (B8.b) obj);
            }
        });
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        ViewDataBinding viewDataBindingD = n5.D(inflater);
        this.binding = viewDataBindingD;
        if (viewDataBindingD == null) {
            C1346t.w("binding");
            viewDataBindingD = null;
        }
        View viewO = viewDataBindingD.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    public void onPause() {
        super/*androidx.fragment.app.Fragment*/.onPause();
        Context context = getContext();
        if (context != null) {
            context.unregisterReceiver(this.settingsReceiver);
        }
    }

    public void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        intentFilter.addAction("android.location.PROVIDERS_CHANGED");
        Context context = getContext();
        if (context != null) {
            context.registerReceiver(this.settingsReceiver, intentFilter);
        }
        O8.c cVar = (O8.c) H().e().e();
        P7.a aVarL4 = cVar != null ? cVar.L4() : null;
        AttractionV2 attractionV2 = aVarL4 instanceof AttractionV2 ? (AttractionV2) aVarL4 : null;
        P(attractionV2 != null ? Boolean.valueOf(attractionV2.bn()) : null);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        n5 n5Var = this.binding;
        if (n5Var == null) {
            C1346t.w("binding");
            n5Var = null;
        }
        ImageButton buttonBack = n5Var.x;
        C1346t.e(buttonBack, "buttonBack");
        buttonBack.setOnClickListener(new b());
    }
}
