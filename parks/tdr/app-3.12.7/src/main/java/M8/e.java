package M8;

import C8.Q;
import C8.User;
import H8.p0;
import K8.F;
import K8.f0;
import Ka.l;
import L7.EnumC1451l;
import M3.h;
import N3.i;
import Ua.s;
import Y7.LoginSession;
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
import androidx.fragment.app.ActivityC2321u;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import com.bumptech.glide.load.engine.GlideException;
import io.realm.W;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.R$style;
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
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p205p8.InterfaceC4805a;
import p246sa.n;
import p256t7.AbstractC5000l5;
import p283v8.ActionCreate;
import p311xa.A0;
import p311xa.C5750w;
import p311xa.F0;
import p311xa.K;
import p311xa.f1;
import p311xa.s1;
import p311xa.t1;
import p337za.G;

/* JADX INFO: compiled from: FacilityDetailFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0083\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004*\u00014\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\u0004R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R \u00103\u001a\b\u0012\u0004\u0012\u00020\u00070.8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001c\u0010=\u001a\u0002088&@&X¦\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R(\u0010D\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020\u00070>8&@&X¦\u000e¢\u0006\f\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR(\u0010H\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020E0>8&@&X¦\u000e¢\u0006\f\u001a\u0004\bF\u0010A\"\u0004\bG\u0010C¨\u0006I"}, d2 = {"LM8/e;", "La7/b;", "LK8/f0;", "<init>", "()V", "", "autoRidePhotoLink", "Lza/G;", "N", "(Ljava/lang/Boolean;)V", "LM7/a;", "facility", "M", "(LM7/a;)V", "LA8/b;", "coroutineActionError", "H", "(LA8/b;)Z", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "onResume", "onPause", "Lt7/l5;", "b", "Lt7/l5;", "binding", "Ljp/tokyodisneyresort/portalapp/flux/stores/FacilityDetailScreenStore;", "c", "Ljp/tokyodisneyresort/portalapp/flux/stores/FacilityDetailScreenStore;", "G", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FacilityDetailScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FacilityDetailScreenStore;)V", "store", "Lkotlin/Function0;", "d", "LKa/a;", "E", "()LKa/a;", "onBackButtonClick", "M8/e$d", "e", "LM8/e$d;", "settingsReceiver", "Lv8/d;", "A", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Lkotlin/Function1;", "LN8/c;", "F", "()LKa/l;", "setOnNextStepClick", "(LKa/l;)V", "onNextStepClick", "", "D", "setGetNextStepLabel", "getNextStepLabel", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class e extends p008a7.b implements f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AbstractC5000l5 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public FacilityDetailScreenStore store;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<G> onBackButtonClick = new Ka.a() { // from class: M8.a
        @Override // Ka.a
        public final Object invoke() {
            return e.L(this.f8826a);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final d settingsReceiver = new d();

    /* JADX INFO: compiled from: FacilityDetailFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements l<?, G> {

        /* JADX INFO: renamed from: M8.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FacilityDetailFragment.kt */
        @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"M8/e$a$a", "LM3/h;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "LN3/i;", "target", "", "isFirstResource", "d", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;LN3/i;Z)Z", "resource", "Lw3/a;", "dataSource", "a", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;LN3/i;Lw3/a;Z)Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0081a implements h<Drawable> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e f8835a;

            C0081a(e eVar) {
                this.f8835a = eVar;
            }

            @Override // M3.h
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean b(Drawable resource, Object model, i<Drawable> target, p291w3.a dataSource, boolean isFirstResource) {
                C4448t.f(resource, "resource");
                C4448t.f(model, "model");
                C4448t.f(target, "target");
                C4448t.f(dataSource, "dataSource");
                AbstractC5000l5 abstractC5000l5 = this.f8835a.binding;
                if (abstractC5000l5 == null) {
                    C4448t.w("binding");
                    abstractC5000l5 = null;
                }
                abstractC5000l5.f53687C.setScaleType(ImageView.ScaleType.CENTER_CROP);
                return false;
            }

            @Override // M3.h
            public boolean d(GlideException e10, Object model, i<Drawable> target, boolean isFirstResource) {
                C4448t.f(target, "target");
                AbstractC5000l5 abstractC5000l5 = this.f8835a.binding;
                if (abstractC5000l5 == null) {
                    C4448t.w("binding");
                    abstractC5000l5 = null;
                }
                abstractC5000l5.f53687C.setScaleType(ImageView.ScaleType.CENTER);
                return false;
            }
        }

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class b implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e f8836a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ M7.a f8837b;

            public b(e eVar, M7.a aVar) {
                this.f8836a = eVar;
                this.f8837b = aVar;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarE = this.f8836a.G().c().e();
                EnumC1451l enumC1451lA = bVarE != null ? jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.a(bVarE) : null;
                e eVar = this.f8836a;
                DetailMapActivity.Companion companion = DetailMapActivity.INSTANCE;
                Context contextRequireContext = eVar.requireContext();
                C4448t.e(contextRequireContext, "requireContext(...)");
                eVar.startActivity(companion.a(contextRequireContext, this.f8837b.getId(), Q7.h.ATTRACTION, (240 & 8) != 0 ? false : false, (240 & 16) != 0 ? null : enumC1451lA, (240 & 32) != 0 ? n.e.f51692b : null, (240 & 64) != 0 ? null : null, (240 & 128) != 0 ? null : null));
            }
        }

        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class c<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return Ba.a.d(Long.valueOf(((AttractionEffect) t10).U9()), Long.valueOf(((AttractionEffect) t11).U9()));
            }
        }

        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class d<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return Ba.a.d(Long.valueOf(((Restriction) t10).U9()), Long.valueOf(((Restriction) t11).U9()));
            }
        }

        /* JADX INFO: renamed from: M8.e$a$e, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class C0082e<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return Ba.a.d(Long.valueOf(((Accessibility) t10).U9()), Long.valueOf(((Accessibility) t11).U9()));
            }
        }

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class f implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f8838a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ e f8839b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ N8.c f8840c;

            /* JADX INFO: renamed from: M8.e$a$f$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LambdaListeners.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class C0083a implements l<Long, G> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ View f8841a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ f f8842b;

                public C0083a(View view, f fVar) {
                    this.f8841a = view;
                    this.f8842b = fVar;
                }

                public final void a(Long l10) {
                    this.f8841a.setOnClickListener(this.f8842b);
                }

                @Override // Ka.l
                public /* bridge */ /* synthetic */ G invoke(Long l10) {
                    a(l10);
                    return G.f62060a;
                }
            }

            public f(View view, e eVar, N8.c cVar) {
                this.f8838a = view;
                this.f8839b = eVar;
                this.f8840c = cVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v10) {
                this.f8838a.setOnClickListener(null);
                Tb.c.y(s1.o(this.f8838a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new C0083a(this.f8838a, this)));
                this.f8839b.F().invoke(this.f8840c);
            }
        }

        a() {
        }

        public final void a(N8.c it) {
            List<String> listK;
            List listT0;
            List listT1;
            List listT2;
            C4448t.f(it, "it");
            M7.a facility = it.getFacility();
            jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarE = e.this.G().c().e();
            if (bVarE == null) {
                return;
            }
            AbstractC5000l5 abstractC5000l5 = e.this.binding;
            if (abstractC5000l5 == null) {
                C4448t.w("binding");
                abstractC5000l5 = null;
            }
            abstractC5000l5.f53686B.removeAllViews();
            AbstractC5000l5 abstractC5000l6 = e.this.binding;
            if (abstractC5000l6 == null) {
                C4448t.w("binding");
                abstractC5000l6 = null;
            }
            ImageView image = abstractC5000l6.f53687C;
            C4448t.e(image, "image");
            K.i(image, C5750w.g(facility), bVarE.getIconRes(), new C0081a(e.this), null, false, 24, null);
            String strCd = facility.Cd();
            if (strCd == null || s.i0(strCd)) {
                strCd = null;
            }
            String string = strCd != null ? e.this.getString(R$string.label_sponsor_presented_by, strCd) : null;
            AbstractC5000l5 abstractC5000l7 = e.this.binding;
            if (abstractC5000l7 == null) {
                C4448t.w("binding");
                abstractC5000l7 = null;
            }
            TextView textSponsor = abstractC5000l7.f53701Q;
            C4448t.e(textSponsor, "textSponsor");
            f1.j(textSponsor, string);
            AbstractC5000l5 abstractC5000l8 = e.this.binding;
            if (abstractC5000l8 == null) {
                C4448t.w("binding");
                abstractC5000l8 = null;
            }
            TextView textLocationArea = abstractC5000l8.f53699O;
            C4448t.e(textLocationArea, "textLocationArea");
            Context contextRequireContext = e.this.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            f1.j(textLocationArea, C5750w.h(facility, contextRequireContext));
            AbstractC5000l5 abstractC5000l9 = e.this.binding;
            if (abstractC5000l9 == null) {
                C4448t.w("binding");
                abstractC5000l9 = null;
            }
            TextView title = abstractC5000l9.f53702R;
            C4448t.e(title, "title");
            f1.j(title, facility.getName());
            AbstractC5000l5 abstractC5000l10 = e.this.binding;
            if (abstractC5000l10 == null) {
                C4448t.w("binding");
                abstractC5000l10 = null;
            }
            Button buttonMap = abstractC5000l10.f53705y;
            C4448t.e(buttonMap, "buttonMap");
            buttonMap.setVisibility(F0.b(it.F4()) ? 0 : 8);
            AbstractC5000l5 abstractC5000l11 = e.this.binding;
            if (abstractC5000l11 == null) {
                C4448t.w("binding");
                abstractC5000l11 = null;
            }
            Button buttonMap2 = abstractC5000l11.f53705y;
            C4448t.e(buttonMap2, "buttonMap");
            buttonMap2.setOnClickListener(new b(e.this, facility));
            AbstractC5000l5 abstractC5000l12 = e.this.binding;
            if (abstractC5000l12 == null) {
                C4448t.w("binding");
                abstractC5000l12 = null;
            }
            TextView textOverview = abstractC5000l12.f53700P;
            C4448t.e(textOverview, "textOverview");
            f1.b(textOverview, facility.Vb());
            e.this.M(facility);
            Integer numB4 = it.B4();
            if (numB4 != null) {
                e eVar = e.this;
                int iIntValue = numB4.intValue();
                AbstractC5000l5 abstractC5000l13 = eVar.binding;
                if (abstractC5000l13 == null) {
                    C4448t.w("binding");
                    abstractC5000l13 = null;
                }
                LinearLayout linearLayout = abstractC5000l13.f53686B;
                Context contextRequireContext2 = eVar.requireContext();
                C4448t.e(contextRequireContext2, "requireContext(...)");
                linearLayout.addView(new K8.G(contextRequireContext2, R$string.label_premier_access_performance_time, eVar.getString(R$string.label_show_performance_time_format, String.valueOf(iIntValue))));
                G g10 = G.f62060a;
            }
            W<AttractionEffect> wH4 = it.H4();
            if (wH4.isEmpty()) {
                wH4 = null;
            }
            if (wH4 != null && (listT2 = C4423q.T0(wH4, new c())) != null) {
                ArrayList arrayList = new ArrayList(C4423q.v(listT2, 10));
                Iterator it2 = listT2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((AttractionEffect) it2.next()).getName());
                }
                e eVar2 = e.this;
                AbstractC5000l5 abstractC5000l14 = eVar2.binding;
                if (abstractC5000l14 == null) {
                    C4448t.w("binding");
                    abstractC5000l14 = null;
                }
                LinearLayout linearLayout2 = abstractC5000l14.f53686B;
                Context contextRequireContext3 = eVar2.requireContext();
                C4448t.e(contextRequireContext3, "requireContext(...)");
                linearLayout2.addView(new K8.G(contextRequireContext3, R$string.label_details_type, arrayList));
                G g11 = G.f62060a;
            }
            List<String> listD = C5750w.d(it.getFacility());
            if (listD.isEmpty()) {
                listD = null;
            }
            if (listD != null) {
                e eVar3 = e.this;
                AbstractC5000l5 abstractC5000l15 = eVar3.binding;
                if (abstractC5000l15 == null) {
                    C4448t.w("binding");
                    abstractC5000l15 = null;
                }
                LinearLayout linearLayout3 = abstractC5000l15.f53686B;
                Context contextRequireContext4 = eVar3.requireContext();
                C4448t.e(contextRequireContext4, "requireContext(...)");
                linearLayout3.addView(new K8.G(contextRequireContext4, R$string.label_details_good_to_know, listD));
                G g12 = G.f62060a;
            }
            W<Restriction> wM4 = it.M4();
            if (wM4.isEmpty()) {
                wM4 = null;
            }
            if (wM4 != null && (listT1 = C4423q.T0(wM4, new d())) != null) {
                ArrayList arrayList2 = new ArrayList(C4423q.v(listT1, 10));
                Iterator it3 = listT1.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(((Restriction) it3.next()).Fn());
                }
                e eVar4 = e.this;
                AbstractC5000l5 abstractC5000l16 = eVar4.binding;
                if (abstractC5000l16 == null) {
                    C4448t.w("binding");
                    abstractC5000l16 = null;
                }
                LinearLayout linearLayout4 = abstractC5000l16.f53686B;
                Context contextRequireContext5 = eVar4.requireContext();
                C4448t.e(contextRequireContext5, "requireContext(...)");
                linearLayout4.addView(new K8.G(contextRequireContext5, R$string.label_details_restriction, arrayList2));
                G g13 = G.f62060a;
            }
            W<Accessibility> wAb = it.getFacility().ab();
            if (wAb.isEmpty()) {
                wAb = null;
            }
            if (wAb != null && (listT0 = C4423q.T0(wAb, new C0082e())) != null) {
                ArrayList arrayList3 = new ArrayList(C4423q.v(listT0, 10));
                Iterator it4 = listT0.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(((Accessibility) it4.next()).getName());
                }
                e eVar5 = e.this;
                AbstractC5000l5 abstractC5000l17 = eVar5.binding;
                if (abstractC5000l17 == null) {
                    C4448t.w("binding");
                    abstractC5000l17 = null;
                }
                LinearLayout linearLayout5 = abstractC5000l17.f53686B;
                Context contextRequireContext6 = eVar5.requireContext();
                C4448t.e(contextRequireContext6, "requireContext(...)");
                linearLayout5.addView(new K8.G(contextRequireContext6, R$string.label_details_accessibilities, arrayList3));
                G g14 = G.f62060a;
            }
            AbstractC5000l5 abstractC5000l18 = e.this.binding;
            if (abstractC5000l18 == null) {
                C4448t.w("binding");
                abstractC5000l18 = null;
            }
            TextView notesText = abstractC5000l18.f53693I;
            C4448t.e(notesText, "notesText");
            f1.b(notesText, it.getFacility().ua());
            AbstractC5000l5 abstractC5000l19 = e.this.binding;
            if (abstractC5000l19 == null) {
                C4448t.w("binding");
                abstractC5000l19 = null;
            }
            LinearLayout overviewLayout = abstractC5000l19.f53694J;
            C4448t.e(overviewLayout, "overviewLayout");
            AbstractC5000l5 abstractC5000l20 = e.this.binding;
            if (abstractC5000l20 == null) {
                C4448t.w("binding");
                abstractC5000l20 = null;
            }
            F.a(overviewLayout, abstractC5000l20.f53686B, it.getFacility().ua());
            List<InterfaceC4805a> listE = e.this.G().b().e();
            if (listE != null) {
                listK = new ArrayList<>();
                Iterator<T> it5 = listE.iterator();
                while (it5.hasNext()) {
                    TicketInfoV7 ticketInfoV7Hn = ((InterfaceC4805a) it5.next()).getTicket().Hn();
                    String strZh = ticketInfoV7Hn != null ? ticketInfoV7Hn.zh() : null;
                    if (strZh != null) {
                        listK.add(strZh);
                    }
                }
            } else {
                listK = C4423q.k();
            }
            boolean zK4 = it.K4(listK);
            AbstractC5000l5 abstractC5000l21 = e.this.binding;
            if (abstractC5000l21 == null) {
                C4448t.w("binding");
                abstractC5000l21 = null;
            }
            TextView nextStepText = abstractC5000l21.f53692H;
            C4448t.e(nextStepText, "nextStepText");
            nextStepText.setVisibility(zK4 ? 0 : 8);
            AbstractC5000l5 abstractC5000l22 = e.this.binding;
            if (abstractC5000l22 == null) {
                C4448t.w("binding");
                abstractC5000l22 = null;
            }
            Space buttonPadding = abstractC5000l22.f53706z;
            C4448t.e(buttonPadding, "buttonPadding");
            buttonPadding.setVisibility(zK4 ? 0 : 8);
            AbstractC5000l5 abstractC5000l23 = e.this.binding;
            if (abstractC5000l23 == null) {
                C4448t.w("binding");
                abstractC5000l23 = null;
            }
            abstractC5000l23.f53692H.setText(e.this.D().invoke(it));
            AbstractC5000l5 abstractC5000l24 = e.this.binding;
            if (abstractC5000l24 == null) {
                C4448t.w("binding");
                abstractC5000l24 = null;
            }
            TextView nextStepText2 = abstractC5000l24.f53692H;
            C4448t.e(nextStepText2, "nextStepText");
            nextStepText2.setOnClickListener(new f(nextStepText2, e.this, it));
            AbstractC5000l5 abstractC5000l25 = e.this.binding;
            if (abstractC5000l25 == null) {
                C4448t.w("binding");
                abstractC5000l25 = null;
            }
            LinearLayout menuButtonContainerWrapper = abstractC5000l25.f53691G;
            C4448t.e(menuButtonContainerWrapper, "menuButtonContainerWrapper");
            AbstractC5000l5 abstractC5000l26 = e.this.binding;
            if (abstractC5000l26 == null) {
                C4448t.w("binding");
                abstractC5000l26 = null;
            }
            LinearLayout menuButtonContainer = abstractC5000l26.f53690F;
            C4448t.e(menuButtonContainer, "menuButtonContainer");
            menuButtonContainerWrapper.setVisibility(t1.a(menuButtonContainer) ? 0 : 8);
            e eVar6 = e.this;
            M7.a facility2 = it.getFacility();
            AttractionV2 attractionV2 = facility2 instanceof AttractionV2 ? (AttractionV2) facility2 : null;
            eVar6.N(attractionV2 != null ? Boolean.valueOf(attractionV2.Hn()) : null);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(Object obj) {
            a((N8.c) obj);
            return G.f62060a;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            e.this.E().invoke();
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(Long.valueOf(((Announcement) t10).U9()), Long.valueOf(((Announcement) t11).U9()));
        }
    }

    /* JADX INFO: compiled from: FacilityDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"M8/e$d", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lza/G;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends BroadcastReceiver {
        d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C4448t.f(context, "context");
            C4448t.f(intent, "intent");
            String action = intent.getAction();
            if (action != null) {
                int iHashCode = action.hashCode();
                if (iHashCode == -1530327060) {
                    if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                        e eVar = e.this;
                        N8.c cVarE = eVar.G().e().e();
                        M7.a facility = cVarE != null ? cVarE.getFacility() : null;
                        AttractionV2 attractionV2 = facility instanceof AttractionV2 ? (AttractionV2) facility : null;
                        eVar.N(attractionV2 != null ? Boolean.valueOf(attractionV2.Hn()) : null);
                        return;
                    }
                    return;
                }
                if (iHashCode == -1184851779 && action.equals("android.location.PROVIDERS_CHANGED") && Build.VERSION.SDK_INT <= 30) {
                    e eVar2 = e.this;
                    N8.c cVarE2 = eVar2.G().e().e();
                    M7.a facility2 = cVarE2 != null ? cVarE2.getFacility() : null;
                    AttractionV2 attractionV3 = facility2 instanceof AttractionV2 ? (AttractionV2) facility2 : null;
                    eVar2.N(attractionV3 != null ? Boolean.valueOf(attractionV3.Hn()) : null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: M8.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ViewOnClickListenerC0084e implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f8845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f8846b;

        /* JADX INFO: renamed from: M8.e$e$a */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f8847a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ViewOnClickListenerC0084e f8848b;

            public a(View view, ViewOnClickListenerC0084e viewOnClickListenerC0084e) {
                this.f8847a = view;
                this.f8848b = viewOnClickListenerC0084e;
            }

            public final void a(Long l10) {
                this.f8847a.setOnClickListener(this.f8848b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public ViewOnClickListenerC0084e(View view, e eVar) {
            this.f8845a = view;
            this.f8846b = eVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f8845a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f8845a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f8845a, this)));
            e eVar = this.f8846b;
            NotificationSettingsActivity.Companion companion = NotificationSettingsActivity.INSTANCE;
            Context contextRequireContext = eVar.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            eVar.startActivity(NotificationSettingsActivity.Companion.b(companion, contextRequireContext, null, 2, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I(final e eVar, final A8.b it) {
        C4448t.f(it, "it");
        if (eVar.H(it)) {
            return G.f62060a;
        }
        Ka.a aVar = new Ka.a() { // from class: M8.c
            @Override // Ka.a
            public final Object invoke() {
                return e.J(this.f8828a, it);
            }
        };
        String string = eVar.getString(R$string.label_dialog_title_error);
        C4448t.e(string, "getString(...)");
        Context contextRequireContext = eVar.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        M.s(contextRequireContext, it.getError(), new Ka.a() { // from class: M8.d
            @Override // Ka.a
            public final Object invoke() {
                return e.K();
            }
        }, aVar, N.DIALOG, string, false, 64, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(e eVar, A8.b bVar) {
        p283v8.d dVarA = eVar.A();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarA, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(e eVar) {
        O1.d.a(eVar).R();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M(M7.a facility) {
        List<Announcement> listT0;
        AbstractC5000l5 abstractC5000l5 = this.binding;
        AbstractC5000l5 abstractC5000l6 = null;
        if (abstractC5000l5 == null) {
            C4448t.w("binding");
            abstractC5000l5 = null;
        }
        abstractC5000l5.f53689E.removeAllViews();
        AbstractC5000l5 abstractC5000l7 = this.binding;
        if (abstractC5000l7 == null) {
            C4448t.w("binding");
            abstractC5000l7 = null;
        }
        LinearLayout layoutAnnouncement = abstractC5000l7.f53689E;
        C4448t.e(layoutAnnouncement, "layoutAnnouncement");
        layoutAnnouncement.setVisibility(0);
        W<Announcement> wXg = facility.Xg();
        if (wXg.size() <= 0) {
            wXg = null;
        }
        if (wXg == null || (listT0 = C4423q.T0(wXg, new c())) == null) {
            AbstractC5000l5 abstractC5000l8 = this.binding;
            if (abstractC5000l8 == null) {
                C4448t.w("binding");
            } else {
                abstractC5000l6 = abstractC5000l8;
            }
            LinearLayout layoutAnnouncement2 = abstractC5000l6.f53689E;
            C4448t.e(layoutAnnouncement2, "layoutAnnouncement");
            layoutAnnouncement2.setVisibility(8);
            return;
        }
        for (Announcement announcement : listT0) {
            TextView textView = new TextView(getContext());
            f1.c(textView, R$style.C4B4);
            textView.setText(announcement.Fn());
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
            AbstractC5000l5 abstractC5000l9 = this.binding;
            if (abstractC5000l9 == null) {
                C4448t.w("binding");
                abstractC5000l9 = null;
            }
            abstractC5000l9.f53689E.addView(textView, layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N(Boolean autoRidePhotoLink) {
        UserStoreWrapper userStoreWrapperF3;
        Q userStore;
        User userB;
        LoginSession loginSession;
        if (autoRidePhotoLink != null) {
            ActivityC2321u activity = getActivity();
            AbstractC5000l5 abstractC5000l5 = null;
            p0 p0Var = activity instanceof p0 ? (p0) activity : null;
            if (!((p0Var == null || (userStoreWrapperF3 = p0Var.f3()) == null || (userStore = userStoreWrapperF3.getUserStore()) == null || (userB = userStore.b()) == null || (loginSession = userB.getLoginSession()) == null) ? false : loginSession.f()) || !autoRidePhotoLink.booleanValue()) {
                AbstractC5000l5 abstractC5000l6 = this.binding;
                if (abstractC5000l6 == null) {
                    C4448t.w("binding");
                } else {
                    abstractC5000l5 = abstractC5000l6;
                }
                LinearLayout rideShotLayout = abstractC5000l5.f53695K;
                C4448t.e(rideShotLayout, "rideShotLayout");
                rideShotLayout.setVisibility(8);
                return;
            }
            AbstractC5000l5 abstractC5000l7 = this.binding;
            if (abstractC5000l7 == null) {
                C4448t.w("binding");
                abstractC5000l7 = null;
            }
            LinearLayout rideShotLayout2 = abstractC5000l7.f53695K;
            C4448t.e(rideShotLayout2, "rideShotLayout");
            rideShotLayout2.setVisibility(0);
            Context contextRequireContext = requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            if (C(contextRequireContext)) {
                AbstractC5000l5 abstractC5000l8 = this.binding;
                if (abstractC5000l8 == null) {
                    C4448t.w("binding");
                    abstractC5000l8 = null;
                }
                TextView rideShotSetting = abstractC5000l8.f53697M;
                C4448t.e(rideShotSetting, "rideShotSetting");
                rideShotSetting.setVisibility(8);
                AbstractC5000l5 abstractC5000l9 = this.binding;
                if (abstractC5000l9 == null) {
                    C4448t.w("binding");
                } else {
                    abstractC5000l5 = abstractC5000l9;
                }
                abstractC5000l5.f53696L.setText(getString(R$string.label_attraction_ride_shot_message_app_linking_enabled));
                return;
            }
            AbstractC5000l5 abstractC5000l10 = this.binding;
            if (abstractC5000l10 == null) {
                C4448t.w("binding");
                abstractC5000l10 = null;
            }
            TextView rideShotSetting2 = abstractC5000l10.f53697M;
            C4448t.e(rideShotSetting2, "rideShotSetting");
            rideShotSetting2.setVisibility(0);
            AbstractC5000l5 abstractC5000l11 = this.binding;
            if (abstractC5000l11 == null) {
                C4448t.w("binding");
                abstractC5000l11 = null;
            }
            TextView rideShotSetting3 = abstractC5000l11.f53697M;
            C4448t.e(rideShotSetting3, "rideShotSetting");
            rideShotSetting3.setOnClickListener(new ViewOnClickListenerC0084e(rideShotSetting3, this));
            AbstractC5000l5 abstractC5000l12 = this.binding;
            if (abstractC5000l12 == null) {
                C4448t.w("binding");
            } else {
                abstractC5000l5 = abstractC5000l12;
            }
            abstractC5000l5.f53696L.setText(getString(R$string.label_attraction_ride_shot_message_app_linking_disabled));
        }
    }

    public abstract p283v8.d A();

    public boolean C(Context context) {
        return f0.a.d(this, context);
    }

    public abstract l<N8.c, String> D();

    public Ka.a<G> E() {
        return this.onBackButtonClick;
    }

    public abstract l<N8.c, G> F();

    public final FacilityDetailScreenStore G() {
        FacilityDetailScreenStore facilityDetailScreenStore = this.store;
        if (facilityDetailScreenStore != null) {
            return facilityDetailScreenStore;
        }
        C4448t.w("store");
        return null;
    }

    public abstract boolean H(A8.b coroutineActionError);

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData<? extends N8.c> liveDataE = G().e();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataE, viewLifecycleOwner, new a());
        LiveData<A8.b> liveDataA = G().a();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner2, new l() { // from class: M8.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return e.I(this.f8827a, (A8.b) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        AbstractC5000l5 abstractC5000l5D = AbstractC5000l5.D(inflater);
        this.binding = abstractC5000l5D;
        if (abstractC5000l5D == null) {
            C4448t.w("binding");
            abstractC5000l5D = null;
        }
        View viewO = abstractC5000l5D.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Context context = getContext();
        if (context != null) {
            context.unregisterReceiver(this.settingsReceiver);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        intentFilter.addAction("android.location.PROVIDERS_CHANGED");
        Context context = getContext();
        if (context != null) {
            context.registerReceiver(this.settingsReceiver, intentFilter);
        }
        N8.c cVarE = G().e().e();
        M7.a facility = cVarE != null ? cVarE.getFacility() : null;
        AttractionV2 attractionV2 = facility instanceof AttractionV2 ? (AttractionV2) facility : null;
        N(attractionV2 != null ? Boolean.valueOf(attractionV2.Hn()) : null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        AbstractC5000l5 abstractC5000l5 = this.binding;
        if (abstractC5000l5 == null) {
            C4448t.w("binding");
            abstractC5000l5 = null;
        }
        ImageButton buttonBack = abstractC5000l5.f53704x;
        C4448t.e(buttonBack, "buttonBack");
        buttonBack.setOnClickListener(new b());
    }
}
