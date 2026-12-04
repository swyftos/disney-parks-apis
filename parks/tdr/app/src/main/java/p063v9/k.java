package p063v9;

import O7.N;
import O7.l;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.main.my.B3;
import jp.tokyodisneyresort.portalapp.ui.main.my.C3;
import jp.tokyodisneyresort.portalapp.ui.main.my.OlcHorizontalMenuRecyclerView;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p042o9.InterfaceC1457a;
import p049qa.a;
import p079za.G;

/* JADX INFO: compiled from: PlayRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 a2\b\u0012\u0004\u0012\u00020\u00020\u00012\u0016\u0012\b\u0012\u00060\u0004R\u00020\u0000\u0012\b\u0012\u00060\u0005R\u00020\u00000\u0003:\u00074A6Z>IWB\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00112\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00112\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ)\u0010\u001f\u001a\u00020\u001e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\fH\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u00060\u0004R\u00020\u00002\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b)\u0010*J#\u0010,\u001a\u00020\u001e2\n\u0010+\u001a\u00060\u0004R\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b,\u0010-J\u001b\u0010.\u001a\u00060\u0005R\u00020\u00002\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b.\u0010/J#\u00101\u001a\u00020\u001e2\n\u00100\u001a\u00060\u0005R\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u0002032\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u0002032\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b6\u00105J\u0017\u00107\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\fH\u0016¢\u0006\u0004\b9\u0010:R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b4\u0010;\u001a\u0004\b<\u0010=R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\"\u0010G\u001a\u00020@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010K\u001a\u00020H8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR*\u0010V\u001a\u00020O2\u0006\u0010P\u001a\u00020O8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010X\u001a\u00020H8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010J\u001a\u0004\bX\u0010L\"\u0004\bY\u0010NR\u001c\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010`\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_¨\u0006b"}, d2 = {"Lv9/k;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lqa/a;", "Lv9/k$e;", "Lv9/k$g;", "Landroid/content/Context;", "context", "Lo9/a;", "contentSelectListener", "<init>", "(Landroid/content/Context;Lo9/a;)V", "", "position", "Lv9/k$f;", "t", "(I)Lv9/k$f;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "entertainments", "Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "greetings", "r", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "p", "()Lv9/k$f;", "facilityList", "o", "(Ljava/util/List;)Ljava/util/List;", "q", "Lza/G;", "n", "(Ljava/util/List;Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$F;", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "y", "(Landroid/view/ViewGroup;)Lv9/k$e;", "headerHolder", "w", "(Lv9/k$e;I)V", "z", "(Landroid/view/ViewGroup;)Lv9/k$g;", "subHeaderHolder", "x", "(Lv9/k$g;I)V", "", "a", "(I)J", "e", "getItemViewType", "(I)I", "getItemCount", "()I", "Landroid/content/Context;", "s", "()Landroid/content/Context;", "b", "Lo9/a;", "LO7/N;", "c", "LO7/N;", "v", "()LO7/N;", "H", "(LO7/N;)V", "parkType", "", "d", "Z", "isInPark", "()Z", "E", "(Z)V", "Lg8/a;", "value", "Lg8/a;", "u", "()Lg8/a;", "G", "(Lg8/a;)V", "openState", "f", "isLoggedIn", "F", "g", "Ljava/util/List;", "items", "Landroid/view/LayoutInflater;", "h", "Landroid/view/LayoutInflater;", "inflater", "i", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class k extends RecyclerView.h<RecyclerView.F> implements a<e, g> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final InterfaceC1457a contentSelectListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private N parkType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean isInPark;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private g8.a openState;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean isLoggedIn;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private List<ListData> items;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final LayoutInflater inflater;

    /* JADX INFO: compiled from: PlayRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lv9/k$b;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lv9/d;", "view", "<init>", "(Lv9/k;Lv9/d;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "entertainment", "", "isShowDivider", "Lza/G;", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;Z)V", "a", "Lv9/d;", "getView", "()Lv9/d;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class b extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final p063v9.d view;
        final /* synthetic */ k b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(k kVar, p063v9.d view) {
            super(view);
            C1346t.f(view, "view");
            this.b = kVar;
            this.view = view;
        }

        public final void e(Entertainment entertainment, boolean isShowDivider) {
            this.view.setVisibility(entertainment != null ? 0 : 8);
            this.view.setShowDivider(isShowDivider);
            if (entertainment != null) {
                this.view.b(entertainment, this.b.getOpenState(), R.integer.list_item_status_max_lines_card_and_tab);
            }
        }
    }

    /* JADX INFO: compiled from: PlayRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lv9/k$c;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Lv9/k;Landroid/view/View;)V", "a", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/OlcHorizontalMenuRecyclerView;", "b", "Lza/k;", "e", "()Ljp/tokyodisneyresort/portalapp/ui/main/my/OlcHorizontalMenuRecyclerView;", "horizontalRecycler", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class c extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final View view;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final p079za.k horizontalRecycler;
        final /* synthetic */ k c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(k kVar, View view) {
            super(view);
            C1346t.f(view, "view");
            this.c = kVar;
            this.view = view;
            this.horizontalRecycler = C1287j.f(this, R.id.horizontal_recycler);
        }

        public final OlcHorizontalMenuRecyclerView e() {
            return (OlcHorizontalMenuRecyclerView) this.horizontalRecycler.getValue();
        }
    }

    /* JADX INFO: compiled from: PlayRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lv9/k$d;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lv9/f;", "view", "<init>", "(Lv9/k;Lv9/f;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "greeting", "Lza/G;", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;)V", "a", "Lv9/f;", "getView", "()Lv9/f;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class d extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final f view;
        final /* synthetic */ k b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(k kVar, f view) {
            super(view);
            C1346t.f(view, "view");
            this.b = kVar;
            this.view = view;
        }

        public final void e(Greeting greeting) {
            this.view.setVisibility(greeting != null ? 0 : 8);
            if (greeting != null) {
                f.c(this.view, greeting, this.b.getOpenState(), R.integer.list_item_status_max_lines_card_and_tab, false, 8, null);
            }
        }
    }

    /* JADX INFO: compiled from: PlayRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lv9/k$e;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "itemView", "<init>", "(Lv9/k;Landroid/view/View;)V", "Lv9/k$f;", "data", "Lza/G;", "e", "(Lv9/k$f;)V", "Ljp/tokyodisneyresort/portalapp/ui/common/LocationTabLayoutView;", "a", "Lza/k;", "f", "()Ljp/tokyodisneyresort/portalapp/ui/common/LocationTabLayoutView;", "tabView", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class e extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final p079za.k tabView;
        final /* synthetic */ k b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(k kVar, View itemView) {
            super(itemView);
            C1346t.f(itemView, "itemView");
            this.b = kVar;
            this.tabView = C1287j.f(this, R.id.tab_location);
        }

        private final LocationTabLayoutView f() {
            return (LocationTabLayoutView) this.tabView.getValue();
        }

        public final void e(ListData data) {
            C1346t.f(data, "data");
            if (data.getHeaderType() != 1) {
                f().setVisibility(8);
            } else {
                f().setVisibility(0);
                f().S(this.b.getParkType() != N.c ? 0 : 1);
            }
        }
    }

    /* JADX INFO: renamed from: v9.k$f, reason: from toString */
    /* JADX INFO: compiled from: PlayRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019¨\u0006\u001a"}, d2 = {"Lv9/k$f;", "", "", "headerType", "subHeaderType", "viewType", "LP7/a;", "facility", "<init>", "(IIILP7/a;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "c", "d", "LP7/a;", "()LP7/a;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ListData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final int headerType;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final int subHeaderType;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final int viewType;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final P7.a facility;

        public ListData(int i, int i2, int i3, P7.a aVar) {
            this.headerType = i;
            this.subHeaderType = i2;
            this.viewType = i3;
            this.facility = aVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final P7.a getFacility() {
            return this.facility;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getHeaderType() {
            return this.headerType;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getSubHeaderType() {
            return this.subHeaderType;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getViewType() {
            return this.viewType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ListData)) {
                return false;
            }
            ListData listData = (ListData) other;
            return this.headerType == listData.headerType && this.subHeaderType == listData.subHeaderType && this.viewType == listData.viewType && C1346t.a(this.facility, listData.facility);
        }

        public int hashCode() {
            int iHashCode = ((((Integer.hashCode(this.headerType) * 31) + Integer.hashCode(this.subHeaderType)) * 31) + Integer.hashCode(this.viewType)) * 31;
            P7.a aVar = this.facility;
            return iHashCode + (aVar == null ? 0 : aVar.hashCode());
        }

        public String toString() {
            return "ListData(headerType=" + this.headerType + ", subHeaderType=" + this.subHeaderType + ", viewType=" + this.viewType + ", facility=" + this.facility + ")";
        }
    }

    /* JADX INFO: compiled from: PlayRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lv9/k$g;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "itemView", "<init>", "(Lv9/k;Landroid/view/View;)V", "Lv9/k$f;", "data", "Lza/G;", "e", "(Lv9/k$f;)V", "Landroid/widget/RelativeLayout;", "a", "Lza/k;", "f", "()Landroid/widget/RelativeLayout;", "layoutView", "Landroid/widget/TextView;", "b", "g", "()Landroid/widget/TextView;", "titleView", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class g extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final p079za.k layoutView;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final p079za.k titleView;
        final /* synthetic */ k c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(k kVar, View itemView) {
            super(itemView);
            C1346t.f(itemView, "itemView");
            this.c = kVar;
            this.layoutView = C1287j.f(this, R.id.layout_label);
            this.titleView = C1287j.f(this, R.id.text_title);
        }

        private final RelativeLayout f() {
            return (RelativeLayout) this.layoutView.getValue();
        }

        private final TextView g() {
            return (TextView) this.titleView.getValue();
        }

        public final void e(ListData data) {
            C1346t.f(data, "data");
            int subHeaderType = data.getSubHeaderType();
            if (subHeaderType == 0) {
                f().setVisibility(8);
                return;
            }
            if (subHeaderType == 1) {
                f().setVisibility(0);
                g().setText(this.c.getContext().getResources().getString(R.string.label_play_show_parade));
            } else if (subHeaderType == 2) {
                f().setVisibility(0);
                g().setText(this.c.getContext().getResources().getString(R.string.label_play_attractions));
            } else {
                if (subHeaderType != 3) {
                    return;
                }
                f().setVisibility(0);
                g().setText(this.c.getContext().getResources().getString(R.string.label_play_greeting));
            }
        }
    }

    public k(Context context, InterfaceC1457a contentSelectListener) {
        C1346t.f(context, "context");
        C1346t.f(contentSelectListener, "contentSelectListener");
        this.context = context;
        this.contentSelectListener = contentSelectListener;
        this.parkType = N.b;
        this.openState = new g8.a(false, false, false, false, false, false, false, 127, (C1338k) null);
        this.items = C1321q.k();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        C1346t.e(layoutInflaterFrom, "from(...)");
        this.inflater = layoutInflaterFrom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A(k kVar) {
        InterfaceC1457a.C0172a.c(kVar.contentSelectListener, null, 1, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B(k kVar) {
        InterfaceC1457a.C0172a.d(kVar.contentSelectListener, null, 1, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C(k kVar) {
        kVar.contentSelectListener.e(l.b);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D(k kVar) {
        InterfaceC1457a.C0172a.a(kVar.contentSelectListener, null, 1, null);
        return G.a;
    }

    private final List<ListData> o(List<? extends Entertainment> facilityList) {
        ArrayList arrayList = new ArrayList(C1321q.v(facilityList, 10));
        Iterator<T> it = facilityList.iterator();
        while (it.hasNext()) {
            arrayList.add(new ListData(1, 1, 1, (Entertainment) it.next()));
        }
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        return arrayList == null ? C1321q.e(new ListData(1, 1, 1, null)) : arrayList;
    }

    private final ListData p() {
        return new ListData(0, 0, 0, null);
    }

    private final List<ListData> q(List<? extends Greeting> facilityList) {
        ArrayList arrayList = new ArrayList(C1321q.v(facilityList, 10));
        Iterator<T> it = facilityList.iterator();
        while (it.hasNext()) {
            arrayList.add(new ListData(1, 3, 2, (Greeting) it.next()));
        }
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        return arrayList == null ? C1321q.e(new ListData(1, 3, 2, null)) : arrayList;
    }

    private final List<ListData> r(List<? extends Entertainment> entertainments, List<? extends Greeting> greetings) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(p());
        arrayList.addAll(o(entertainments));
        arrayList.addAll(q(greetings));
        return arrayList;
    }

    private final ListData t(int position) {
        return this.items.get(position);
    }

    public final void E(boolean z) {
        this.isInPark = z;
    }

    public final void F(boolean z) {
        this.isLoggedIn = z;
    }

    public final void G(g8.a value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.openState, value)) {
            return;
        }
        this.openState = value;
        notifyDataSetChanged();
    }

    public final void H(N n) {
        C1346t.f(n, "<set-?>");
        this.parkType = n;
    }

    @Override // p049qa.a
    public long a(int position) {
        return t(position).getHeaderType();
    }

    @Override // p049qa.a
    public long e(int position) {
        return t(position).getSubHeaderType();
    }

    public int getItemCount() {
        return this.items.size();
    }

    public int getItemViewType(int position) {
        return this.items.get(position).getViewType();
    }

    public final void n(List<? extends Entertainment> entertainments, List<? extends Greeting> greetings) {
        C1346t.f(entertainments, "entertainments");
        C1346t.f(greetings, "greetings");
        this.items = r(entertainments, greetings);
        notifyDataSetChanged();
    }

    public void onBindViewHolder(RecyclerView.F holder, int position) {
        C1346t.f(holder, "holder");
        if (!(holder instanceof b)) {
            if (holder instanceof d) {
                Entertainment facility = t(position).getFacility();
                ((d) holder).e(facility instanceof Greeting ? (Greeting) facility : null);
                return;
            }
            return;
        }
        Entertainment facility2 = t(position).getFacility();
        Entertainment entertainment = facility2 instanceof Entertainment ? facility2 : null;
        List<ListData> list = this.items;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((ListData) next).getViewType() == 1) {
                arrayList.add(next);
            }
        }
        ((b) holder).e(entertainment, position != arrayList.size());
    }

    public RecyclerView.F onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        if (viewType != 0) {
            if (viewType == 1) {
                return new b(this, new p063v9.d(this.context, null, 0, 6, null));
            }
            if (viewType == 2) {
                return new d(this, new f(this.context, null, 0, 6, null));
            }
            throw new IllegalArgumentException("not support view_type:" + viewType);
        }
        View viewInflate = this.inflater.inflate(R.layout.list_item_play_show, parent, false);
        C1346t.e(viewInflate, "inflate(...)");
        c cVar = new c(this, viewInflate);
        ArrayList arrayList = new ArrayList();
        B3 b3 = new B3();
        b3.g(R.drawable.icon_72_dpa_blue);
        b3.f(this.context.getString(R.string.label_premier_access));
        b3.h(new Ka.a() { // from class: v9.g
            @Override // Ka.a
            public final Object invoke() {
                return k.A(this.a);
            }
        });
        arrayList.add(b3);
        v8.b bVar = v8.b.a;
        if (bVar.e()) {
            B3 b4 = new B3();
            b4.g(R.drawable.icon_72_pp_blue);
            b4.f(this.context.getString(R.string.label_priority_pass));
            b4.h(new Ka.a() { // from class: v9.h
                @Override // Ka.a
                public final Object invoke() {
                    return k.B(this.a);
                }
            });
            arrayList.add(b4);
        }
        if (bVar.f()) {
            B3 b5 = new B3();
            b5.g(R.drawable.icon_72_sbp_blue);
            b5.f(this.context.getString(R.string.label_fast_pass));
            b5.h(new Ka.a() { // from class: v9.i
                @Override // Ka.a
                public final Object invoke() {
                    return k.C(this.a);
                }
            });
            arrayList.add(b5);
        }
        B3 b6 = new B3();
        b6.g(R.drawable.icon_72_er_blue);
        b6.f(this.context.getString(R.string.label_entry_request));
        b6.h(new Ka.a() { // from class: v9.j
            @Override // Ka.a
            public final Object invoke() {
                return k.D(this.a);
            }
        });
        arrayList.add(b6);
        OlcHorizontalMenuRecyclerView olcHorizontalMenuRecyclerViewE = cVar.e();
        C3 c3 = new C3(this.context);
        c3.l(arrayList);
        olcHorizontalMenuRecyclerViewE.setButtonAdapter(c3);
        return cVar;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final g8.a getOpenState() {
        return this.openState;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final N getParkType() {
        return this.parkType;
    }

    @Override // p049qa.a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void h(e headerHolder, int position) {
        C1346t.f(headerHolder, "headerHolder");
        headerHolder.e(t(position));
    }

    @Override // p049qa.a
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void b(g subHeaderHolder, int position) {
        C1346t.f(subHeaderHolder, "subHeaderHolder");
        subHeaderHolder.e(t(position));
    }

    @Override // p049qa.a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public e i(ViewGroup parent) {
        C1346t.f(parent, "parent");
        View viewInflate = this.inflater.inflate(R.layout.list_item_play_header, parent, false);
        C1346t.c(viewInflate);
        return new e(this, viewInflate);
    }

    @Override // p049qa.a
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public g c(ViewGroup parent) {
        C1346t.f(parent, "parent");
        View viewInflate = this.inflater.inflate(R.layout.list_item_play_sub_header, parent, false);
        C1346t.c(viewInflate);
        return new g(this, viewInflate);
    }
}
