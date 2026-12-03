package J9;

import Ka.p;
import L8.AbstractC0360a;
import O7.C;
import U7.q1;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.q;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.z7;

/* JADX INFO: compiled from: OnlineCheckInInformationGuideListAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0001 B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R6\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u00100\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"LJ9/h;", "Landroidx/recyclerview/widget/q;", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGuide;", "LJ9/h$b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "s", "(Landroid/view/ViewGroup;I)LJ9/h$b;", "holder", "position", "Lza/G;", "r", "(LJ9/h$b;I)V", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lkotlin/Function2;", "LO7/C;", "d", "LKa/p;", "p", "()LKa/p;", "t", "(LKa/p;)V", "itemListClickListener", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class h extends q<OnlineCheckinGuide, b> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private p<? super Integer, ? super C, G> itemListClickListener;

    /* JADX INFO: compiled from: OnlineCheckInInformationGuideListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"J9/h$a", "Landroidx/recyclerview/widget/h$f;", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGuide;", "oldItem", "newItem", "", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGuide;Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGuide;)Z", "d", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends androidx.recyclerview.widget.h.f<OnlineCheckinGuide> {
        a() {
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(OnlineCheckinGuide oldItem, OnlineCheckinGuide newItem) {
            C1346t.f(oldItem, "oldItem");
            C1346t.f(newItem, "newItem");
            return C1346t.a(oldItem, newItem);
        }

        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean b(OnlineCheckinGuide oldItem, OnlineCheckinGuide newItem) {
            C1346t.f(oldItem, "oldItem");
            C1346t.f(newItem, "newItem");
            return oldItem.an() == newItem.an();
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInInformationGuideListAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"LJ9/h$b;", "LL8/a;", "Lx7/z7;", "Landroid/view/ViewGroup;", "parent", "<init>", "(LJ9/h;Landroid/view/ViewGroup;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGuide;", "onlineCheckInGuide", "Lza/G;", "g", "(Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGuide;)V", "b", "Landroid/view/ViewGroup;", "getParent", "()Landroid/view/ViewGroup;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class b extends AbstractC0360a<z7> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final ViewGroup parent;
        final /* synthetic */ h c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements View.OnClickListener {
            final /* synthetic */ View a;
            final /* synthetic */ h b;
            final /* synthetic */ OnlineCheckinGuide c;

            /* JADX INFO: renamed from: J9.h$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LambdaListeners.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class C0026a implements Ka.l<Long, G> {
                final /* synthetic */ View a;
                final /* synthetic */ a b;

                public C0026a(View view, a aVar) {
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

            public a(View view, h hVar, OnlineCheckinGuide onlineCheckinGuide) {
                this.a = view;
                this.b = hVar;
                this.c = onlineCheckinGuide;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                this.a.setOnClickListener(null);
                Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new C0026a(this.a, this)));
                this.b.p().invoke(Integer.valueOf(this.c.an()), this.c.Zm());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(h hVar, ViewGroup parent) {
            super(parent, R.layout.list_item_online_check_in_information_guide);
            C1346t.f(parent, "parent");
            this.c = hVar;
            this.parent = parent;
        }

        public final void g(OnlineCheckinGuide onlineCheckInGuide) {
            C1346t.f(onlineCheckInGuide, "onlineCheckInGuide");
            f().w.setText(onlineCheckInGuide.getTitle());
            TextView textTitle = f().w;
            C1346t.e(textTitle, "textTitle");
            textTitle.setOnClickListener(new a(textTitle, this.c, onlineCheckInGuide));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context) {
        super(new a());
        C1346t.f(context, "context");
        this.context = context;
        this.itemListClickListener = new p() { // from class: J9.g
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return h.q(((Integer) obj).intValue(), (C) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q(int i, C c) {
        return G.a;
    }

    public final p<Integer, C, G> p() {
        return this.itemListClickListener;
    }

    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b holder, int position) {
        C1346t.f(holder, "holder");
        Object objK = k(position);
        C1346t.e(objK, "getItem(...)");
        holder.g((OnlineCheckinGuide) objK);
    }

    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        return new b(this, parent);
    }

    public final void t(p<? super Integer, ? super C, G> pVar) {
        C1346t.f(pVar, "<set-?>");
        this.itemListClickListener = pVar;
    }
}
