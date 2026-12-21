package D9;

import K8.AbstractC0970a;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p256t7.P7;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: RouteSelectAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u00020\t2\n\u0010\u0012\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR.\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006%"}, d2 = {"LD9/r;", "Landroidx/recyclerview/widget/q;", "", "LD9/r$b;", "<init>", "()V", "selectRoute", "", "routes", "Lza/G;", "v", "(Ljava/lang/String;Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "s", "(Landroid/view/ViewGroup;I)LD9/r$b;", "holder", "position", "r", "(LD9/r$b;I)V", "c", "Ljava/lang/String;", "q", "()Ljava/lang/String;", "setSelectRoute", "(Ljava/lang/String;)V", "Lkotlin/Function1;", "d", "LKa/l;", "p", "()LKa/l;", "u", "(LKa/l;)V", "onRouteSelectClickListener", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class r extends androidx.recyclerview.widget.q<String, b> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String selectRoute;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super String, G> onRouteSelectClickListener;

    /* JADX INFO: compiled from: RouteSelectAdapter.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"D9/r$a", "Landroidx/recyclerview/widget/h$f;", "", "oldItem", "newItem", "", "e", "(Ljava/lang/String;Ljava/lang/String;)Z", "d", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends androidx.recyclerview.widget.h.f<String> {
        a() {
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(String oldItem, String newItem) {
            C4448t.f(oldItem, "oldItem");
            C4448t.f(newItem, "newItem");
            return true;
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean b(String oldItem, String newItem) {
            C4448t.f(oldItem, "oldItem");
            C4448t.f(newItem, "newItem");
            return C4448t.a(oldItem, newItem);
        }
    }

    /* JADX INFO: compiled from: RouteSelectAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LD9/r$b;", "LK8/a;", "Lt7/P7;", "Landroid/view/ViewGroup;", "parent", "<init>", "(LD9/r;Landroid/view/ViewGroup;)V", "", "route", "Lza/G;", "h", "(Ljava/lang/String;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class b extends AbstractC0970a<P7> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r f1737b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f1738a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ r f1739b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f1740c;

            /* JADX INFO: renamed from: D9.r$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LambdaListeners.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class C0026a implements Ka.l<Long, G> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ View f1741a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ a f1742b;

                public C0026a(View view, a aVar) {
                    this.f1741a = view;
                    this.f1742b = aVar;
                }

                public final void a(Long l10) {
                    this.f1741a.setOnClickListener(this.f1742b);
                }

                @Override // Ka.l
                public /* bridge */ /* synthetic */ G invoke(Long l10) {
                    a(l10);
                    return G.f62060a;
                }
            }

            public a(View view, r rVar, String str) {
                this.f1738a = view;
                this.f1739b = rVar;
                this.f1740c = str;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v10) {
                this.f1738a.setOnClickListener(null);
                Tb.c.y(s1.o(this.f1738a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new C0026a(this.f1738a, this)));
                this.f1739b.p().invoke(this.f1740c);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(r rVar, ViewGroup parent) {
            super(parent, R$layout.list_item_route_select);
            C4448t.f(parent, "parent");
            this.f1737b = rVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G i(String str, r rVar, b bVar, P7 bind) {
            C4448t.f(bind, "$this$bind");
            bind.f52709x.setText(str);
            ImageView checkImage = bind.f52708w;
            C4448t.e(checkImage, "checkImage");
            checkImage.setVisibility(C4448t.a(str, rVar.getSelectRoute()) ? 0 : 8);
            View itemView = bVar.itemView;
            C4448t.e(itemView, "itemView");
            itemView.setOnClickListener(new a(itemView, rVar, str));
            return G.f62060a;
        }

        public final void h(final String route) {
            C4448t.f(route, "route");
            final r rVar = this.f1737b;
            e(new Ka.l() { // from class: D9.s
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return r.b.i(route, rVar, this, (P7) obj);
                }
            });
        }
    }

    public r() {
        super(new a());
        this.onRouteSelectClickListener = new Ka.l() { // from class: D9.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return r.t((String) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t(String str) {
        C4448t.f(str, "<unused var>");
        return G.f62060a;
    }

    public final Ka.l<String, G> p() {
        return this.onRouteSelectClickListener;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getSelectRoute() {
        return this.selectRoute;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b holder, int position) {
        C4448t.f(holder, "holder");
        String str = j().get(position);
        C4448t.e(str, "get(...)");
        holder.h(str);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup parent, int viewType) {
        C4448t.f(parent, "parent");
        return new b(this, parent);
    }

    public final void u(Ka.l<? super String, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onRouteSelectClickListener = lVar;
    }

    public final void v(String selectRoute, List<String> routes) {
        C4448t.f(routes, "routes");
        this.selectRoute = selectRoute;
        m(routes);
    }
}
