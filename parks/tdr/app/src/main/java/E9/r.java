package E9;

import L8.AbstractC0360a;
import U7.q1;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.R7;

/* JADX INFO: compiled from: RouteSelectAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u00020\t2\n\u0010\u0012\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR.\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006%"}, d2 = {"LE9/r;", "Landroidx/recyclerview/widget/q;", "", "LE9/r$b;", "<init>", "()V", "selectRoute", "", "routes", "Lza/G;", "v", "(Ljava/lang/String;Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "s", "(Landroid/view/ViewGroup;I)LE9/r$b;", "holder", "position", "r", "(LE9/r$b;I)V", "c", "Ljava/lang/String;", "q", "()Ljava/lang/String;", "setSelectRoute", "(Ljava/lang/String;)V", "Lkotlin/Function1;", "d", "LKa/l;", "p", "()LKa/l;", "u", "(LKa/l;)V", "onRouteSelectClickListener", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class r extends androidx.recyclerview.widget.q<String, b> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private String selectRoute;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Ka.l<? super String, G> onRouteSelectClickListener;

    /* JADX INFO: compiled from: RouteSelectAdapter.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"E9/r$a", "Landroidx/recyclerview/widget/h$f;", "", "oldItem", "newItem", "", "e", "(Ljava/lang/String;Ljava/lang/String;)Z", "d", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends androidx.recyclerview.widget.h.f<String> {
        a() {
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(String oldItem, String newItem) {
            C1346t.f(oldItem, "oldItem");
            C1346t.f(newItem, "newItem");
            return true;
        }

        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean b(String oldItem, String newItem) {
            C1346t.f(oldItem, "oldItem");
            C1346t.f(newItem, "newItem");
            return C1346t.a(oldItem, newItem);
        }
    }

    /* JADX INFO: compiled from: RouteSelectAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LE9/r$b;", "LL8/a;", "Lx7/R7;", "Landroid/view/ViewGroup;", "parent", "<init>", "(LE9/r;Landroid/view/ViewGroup;)V", "", "route", "Lza/G;", "h", "(Ljava/lang/String;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class b extends AbstractC0360a<R7> {
        final /* synthetic */ r b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements View.OnClickListener {
            final /* synthetic */ View a;
            final /* synthetic */ r b;
            final /* synthetic */ String c;

            /* JADX INFO: renamed from: E9.r$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LambdaListeners.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class C0019a implements Ka.l<Long, G> {
                final /* synthetic */ View a;
                final /* synthetic */ a b;

                public C0019a(View view, a aVar) {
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

            public a(View view, r rVar, String str) {
                this.a = view;
                this.b = rVar;
                this.c = str;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                this.a.setOnClickListener(null);
                Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new C0019a(this.a, this)));
                this.b.p().invoke(this.c);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(r rVar, ViewGroup parent) {
            super(parent, R.layout.list_item_route_select);
            C1346t.f(parent, "parent");
            this.b = rVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G i(String str, r rVar, b bVar, R7 bind) {
            C1346t.f(bind, "$this$bind");
            bind.x.setText(str);
            ImageView checkImage = bind.w;
            C1346t.e(checkImage, "checkImage");
            checkImage.setVisibility(C1346t.a(str, rVar.getSelectRoute()) ? 0 : 8);
            View itemView = ((RecyclerView.F) bVar).itemView;
            C1346t.e(itemView, "itemView");
            itemView.setOnClickListener(new a(itemView, rVar, str));
            return G.a;
        }

        public final void h(final String route) {
            C1346t.f(route, "route");
            final r rVar = this.b;
            e(new Ka.l() { // from class: E9.s
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return r.b.i(route, rVar, this, (R7) obj);
                }
            });
        }
    }

    public r() {
        super(new a());
        this.onRouteSelectClickListener = new Ka.l() { // from class: E9.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return r.t((String) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t(String str) {
        C1346t.f(str, "<unused var>");
        return G.a;
    }

    public final Ka.l<String, G> p() {
        return this.onRouteSelectClickListener;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getSelectRoute() {
        return this.selectRoute;
    }

    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b holder, int position) {
        C1346t.f(holder, "holder");
        Object obj = j().get(position);
        C1346t.e(obj, "get(...)");
        holder.h((String) obj);
    }

    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        return new b(this, parent);
    }

    public final void u(Ka.l<? super String, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onRouteSelectClickListener = lVar;
    }

    public final void v(String selectRoute, List<String> routes) {
        C1346t.f(routes, "routes");
        this.selectRoute = selectRoute;
        m(routes);
    }
}
