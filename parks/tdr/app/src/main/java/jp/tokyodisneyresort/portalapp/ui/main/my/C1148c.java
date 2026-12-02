package jp.tokyodisneyresort.portalapp.ui.main.my;

import L8.AbstractC0360a;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import x7.V6;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DataUtilizationListAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00192\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u001a\u0012B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R.\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/c;", "Landroidx/recyclerview/widget/q;", "LO7/i;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/c$c;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "t", "(Landroid/view/ViewGroup;I)Ljp/tokyodisneyresort/portalapp/ui/main/my/c$c;", "holder", "position", "Lza/G;", "r", "(Ljp/tokyodisneyresort/portalapp/ui/main/my/c$c;I)V", "Lkotlin/Function1;", "c", "LKa/l;", "q", "()LKa/l;", "u", "(LKa/l;)V", "onClickDataUtilization", "d", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1148c extends androidx.recyclerview.widget.q<O7.i, C0127c> {
    private static final a e = new a();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Ka.l<? super O7.i, p079za.G> onClickDataUtilization;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.c$a */
    /* JADX INFO: compiled from: DataUtilizationListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/my/c$a", "Landroidx/recyclerview/widget/h$f;", "LO7/i;", "oldItem", "newItem", "", "d", "(LO7/i;LO7/i;)Z", "e", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends androidx.recyclerview.widget.h.f<O7.i> {
        a() {
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(O7.i oldItem, O7.i newItem) {
            C1346t.f(oldItem, "oldItem");
            C1346t.f(newItem, "newItem");
            return C1346t.a(oldItem.h(), newItem.h());
        }

        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean b(O7.i oldItem, O7.i newItem) {
            C1346t.f(oldItem, "oldItem");
            C1346t.f(newItem, "newItem");
            return C1346t.a(oldItem, newItem);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DataUtilizationListAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/c$c;", "LL8/a;", "Lx7/V6;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/main/my/c;Landroid/view/ViewGroup;)V", "LO7/i;", "dataUtilization", "Lza/G;", "g", "(LO7/i;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class C0127c extends AbstractC0360a<V6> {
        final /* synthetic */ C1148c b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0127c(C1148c c1148c, ViewGroup parent) {
            super(parent, R.layout.list_item_data_utilization);
            C1346t.f(parent, "parent");
            this.b = c1148c;
        }

        public final void g(O7.i dataUtilization) {
            C1346t.f(dataUtilization, "dataUtilization");
            f().y.setText(dataUtilization.g());
            ImageView image = f().x;
            C1346t.e(image, "image");
            U7.J.i(image, dataUtilization.c(), R.drawable.spotlight_noimage_16_9, null, null, false, 28, null);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.c$d */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ C1148c b;
        final /* synthetic */ int c;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.c$d$a */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, p079za.G> {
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
            public /* bridge */ /* synthetic */ p079za.G invoke(Long l) {
                a(l);
                return p079za.G.a;
            }
        }

        public d(View view, C1148c c1148c, int i) {
            this.a = view;
            this.b = c1148c;
            this.c = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(U7.q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new jp.tokyodisneyresort.portalapp.utils.Z(new a(this.a, this)));
            Ka.l<O7.i, p079za.G> lVarQ = this.b.q();
            O7.i iVarP = C1148c.p(this.b, this.c);
            C1346t.e(iVarP, "access$getItem(...)");
            lVarQ.invoke(iVarP);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.c$e */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ C1148c b;
        final /* synthetic */ C0127c c;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.c$e$a */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, p079za.G> {
            final /* synthetic */ View a;
            final /* synthetic */ e b;

            public a(View view, e eVar) {
                this.a = view;
                this.b = eVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p079za.G invoke(Long l) {
                a(l);
                return p079za.G.a;
            }
        }

        public e(View view, C1148c c1148c, C0127c c0127c) {
            this.a = view;
            this.b = c1148c;
            this.c = c0127c;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(U7.q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new jp.tokyodisneyresort.portalapp.utils.Z(new a(this.a, this)));
            Ka.l<O7.i, p079za.G> lVarQ = this.b.q();
            O7.i iVarP = C1148c.p(this.b, this.c.getAdapterPosition());
            C1346t.e(iVarP, "access$getItem(...)");
            lVarQ.invoke(iVarP);
        }
    }

    public C1148c() {
        super(e);
        this.onClickDataUtilization = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1148c.s((O7.i) obj);
            }
        };
    }

    public static final /* synthetic */ O7.i p(C1148c c1148c, int i) {
        return (O7.i) c1148c.k(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G s(O7.i it) {
        C1346t.f(it, "it");
        return p079za.G.a;
    }

    public final Ka.l<O7.i, p079za.G> q() {
        return this.onClickDataUtilization;
    }

    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C0127c holder, int position) {
        C1346t.f(holder, "holder");
        Object objK = k(position);
        C1346t.e(objK, "getItem(...)");
        holder.g((O7.i) objK);
        View viewO = holder.f().o();
        C1346t.e(viewO, "getRoot(...)");
        viewO.setOnClickListener(new d(viewO, this, position));
    }

    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public C0127c onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        C0127c c0127c = new C0127c(this, parent);
        View itemView = ((RecyclerView.F) c0127c).itemView;
        C1346t.e(itemView, "itemView");
        itemView.setOnClickListener(new e(itemView, this, c0127c));
        return c0127c;
    }

    public final void u(Ka.l<? super O7.i, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClickDataUtilization = lVar;
    }
}
