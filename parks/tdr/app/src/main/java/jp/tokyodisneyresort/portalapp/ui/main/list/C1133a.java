package jp.tokyodisneyresort.portalapp.ui.main.list;

import U7.C1952v;
import U7.d1;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Area;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpotType;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p045p9.P;
import p048q9.O;
import p063v9.C1607b;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.list.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InlineDoubleHeaderAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 Y2\b\u0012\u0004\u0012\u00020\u00020\u00012\u0016\u0012\b\u0012\u00060\u0004R\u00020\u0000\u0012\b\u0012\u00060\u0005R\u00020\u00000\u0003:\t6%>GVZY'[B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020$2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020$2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b'\u0010&J\u001b\u0010(\u001a\u00060\u0004R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b(\u0010)J\u001b\u0010*\u001a\u00060\u0005R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b*\u0010+J#\u0010-\u001a\u00020\u001f2\n\u0010,\u001a\u00060\u0004R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b-\u0010.J#\u00100\u001a\u00020\u001f2\n\u0010/\u001a\u00060\u0005R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b0\u00101R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u00102\u001a\u0004\b3\u00104R\"\u0010<\u001a\u0002058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010D\u001a\u00020=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR6\u0010M\u001a\b\u0012\u0004\u0012\u00020\n0E2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\n0E8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR*\u0010T\u001a\u00020N2\u0006\u0010F\u001a\u00020N8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010W¨\u0006\\"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/list/a;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lqa/a;", "Ljp/tokyodisneyresort/portalapp/ui/main/list/a$e;", "Ljp/tokyodisneyresort/portalapp/ui/main/list/a$i;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "LP7/a;", "facility", "", "n", "(LP7/a;)Ljava/lang/String;", "m", "o", "", "position", "otherPosition", "", "q", "(II)Z", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$F;", "getItemViewType", "(I)I", "viewHolder", "Lza/G;", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "getItemCount", "()I", "", "a", "(I)J", "e", "t", "(Landroid/view/ViewGroup;)Ljp/tokyodisneyresort/portalapp/ui/main/list/a$e;", "u", "(Landroid/view/ViewGroup;)Ljp/tokyodisneyresort/portalapp/ui/main/list/a$i;", "headerHolder", "r", "(Ljp/tokyodisneyresort/portalapp/ui/main/list/a$e;I)V", "subHeaderHolder", "s", "(Ljp/tokyodisneyresort/portalapp/ui/main/list/a$i;I)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lta/g;", "b", "Lta/g;", "getSortType", "()Lta/g;", "x", "(Lta/g;)V", "sortType", "Lta/h;", "c", "Lta/h;", "p", "()Lta/h;", "y", "(Lta/h;)V", "tab", "", "value", "d", "Ljava/util/List;", "getFacilities", "()Ljava/util/List;", "v", "(Ljava/util/List;)V", "facilities", "Lg8/a;", "Lg8/a;", "getOpenState", "()Lg8/a;", "w", "(Lg8/a;)V", "openState", "Landroid/view/LayoutInflater;", "f", "Landroid/view/LayoutInflater;", "inflater", "g", "h", "i", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1133a extends RecyclerView.h<RecyclerView.F> implements p049qa.a<e, i> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private p058ta.g sortType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private p058ta.h tab;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private List<? extends P7.a> facilities;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private g8.a openState;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final LayoutInflater inflater;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.list.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InlineDoubleHeaderAdapter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/list/a$a;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lv9/b;", "view", "<init>", "(Lv9/b;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "facility", "Lg8/a;", "openState", "", "isShowDivider", "Lza/G;", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;Lg8/a;Z)V", "a", "Lv9/b;", "getView", "()Lv9/b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0126a extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final C1607b view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0126a(C1607b view) {
            super(view);
            C1346t.f(view, "view");
            this.view = view;
        }

        public final void e(AttractionV2 facility, g8.a openState, boolean isShowDivider) {
            C1346t.f(facility, "facility");
            C1346t.f(openState, "openState");
            C1607b.c(this.view, facility, openState, R.integer.list_item_status_max_lines_list, false, 8, null);
            this.view.setShowDivider(isShowDivider);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.list.a$c */
    /* JADX INFO: compiled from: InlineDoubleHeaderAdapter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/list/a$c;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lv9/d;", "view", "<init>", "(Lv9/d;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "facility", "Lg8/a;", "openState", "", "isShowDivider", "Lza/G;", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;Lg8/a;Z)V", "a", "Lv9/d;", "getView", "()Lv9/d;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final p063v9.d view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p063v9.d view) {
            super(view);
            C1346t.f(view, "view");
            this.view = view;
        }

        public final void e(Entertainment facility, g8.a openState, boolean isShowDivider) {
            C1346t.f(facility, "facility");
            C1346t.f(openState, "openState");
            this.view.b(facility, openState, R.integer.list_item_status_max_lines_list);
            this.view.setShowDivider(isShowDivider);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.list.a$d */
    /* JADX INFO: compiled from: InlineDoubleHeaderAdapter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/list/a$d;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lv9/f;", "view", "<init>", "(Lv9/f;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "facility", "Lg8/a;", "openState", "", "isShowDivider", "Lza/G;", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;Lg8/a;Z)V", "a", "Lv9/f;", "getView", "()Lv9/f;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final p063v9.f view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p063v9.f view) {
            super(view);
            C1346t.f(view, "view");
            this.view = view;
        }

        public final void e(Greeting facility, g8.a openState, boolean isShowDivider) {
            C1346t.f(facility, "facility");
            C1346t.f(openState, "openState");
            p063v9.f.c(this.view, facility, openState, R.integer.list_item_status_max_lines_list, false, 8, null);
            this.view.setShowDivider(isShowDivider);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.list.a$e */
    /* JADX INFO: compiled from: InlineDoubleHeaderAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0013\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u001b\u0010\u0017\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/list/a$e;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "itemView", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/main/list/a;Landroid/view/View;)V", "LP7/a;", "facility", "Lza/G;", "e", "(LP7/a;)V", "Landroid/widget/TextView;", "a", "Lza/k;", "h", "()Landroid/widget/TextView;", "headerTitleText", "b", "f", "areaSponsorText", "c", "g", "()Landroid/view/View;", "borderView", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class e extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final p079za.k headerTitleText;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final p079za.k areaSponsorText;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final p079za.k borderView;
        final /* synthetic */ C1133a d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C1133a c1133a, View itemView) {
            super(itemView);
            C1346t.f(itemView, "itemView");
            this.d = c1133a;
            this.headerTitleText = C1287j.f(this, R.id.text_header_title);
            this.areaSponsorText = C1287j.f(this, R.id.text_area_sponsor);
            this.borderView = C1287j.f(this, R.id.view_border);
        }

        private final TextView f() {
            return (TextView) this.areaSponsorText.getValue();
        }

        private final View g() {
            return (View) this.borderView.getValue();
        }

        private final TextView h() {
            return (TextView) this.headerTitleText.getValue();
        }

        public final void e(P7.a facility) {
            C1346t.f(facility, "facility");
            h().setText(this.d.n(facility));
            d1.i(f(), R.string.label_sponsor_presented_by, this.d.m(facility));
            g().setVisibility(this.d.o(facility).length() == 0 ? 0 : 8);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.list.a$f */
    /* JADX INFO: compiled from: InlineDoubleHeaderAdapter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/list/a$f;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lq9/O;", "view", "<init>", "(Lq9/O;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "facility", "Lg8/a;", "openState", "", "isShowDivider", "Lza/G;", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;Lg8/a;Z)V", "a", "Lq9/O;", "getView", "()Lq9/O;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final O view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(O view) {
            super(view);
            C1346t.f(view, "view");
            this.view = view;
        }

        public final void e(Restaurant facility, g8.a openState, boolean isShowDivider) {
            C1346t.f(facility, "facility");
            C1346t.f(openState, "openState");
            this.view.b(facility, openState, R.integer.list_item_menu_max_lines_list, R.integer.list_item_restaurant_status_max_lines_list);
            this.view.setShowDivider(isShowDivider);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.list.a$g */
    /* JADX INFO: compiled from: InlineDoubleHeaderAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/list/a$g;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lu9/t;", "view", "<init>", "(Lu9/t;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "facility", "", "isShowDivider", "Lza/G;", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;Z)V", "a", "Lu9/t;", "getView", "()Lu9/t;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class g extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final p060u9.t view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p060u9.t view) {
            super(view);
            C1346t.f(view, "view");
            this.view = view;
        }

        public final void e(ServiceSpot facility, boolean isShowDivider) {
            C1346t.f(facility, "facility");
            this.view.setServiceSpot(facility);
            this.view.setShowDivider(isShowDivider);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.list.a$h */
    /* JADX INFO: compiled from: InlineDoubleHeaderAdapter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/list/a$h;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lp9/P;", "view", "<init>", "(Lp9/P;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "facility", "Lg8/a;", "openState", "", "isShowDivider", "Lza/G;", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/Shop;Lg8/a;Z)V", "a", "Lp9/P;", "getView", "()Lp9/P;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class h extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final P view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(P view) {
            super(view);
            C1346t.f(view, "view");
            this.view = view;
        }

        public final void e(Shop facility, g8.a openState, boolean isShowDivider) {
            C1346t.f(facility, "facility");
            C1346t.f(openState, "openState");
            this.view.b(facility, openState, R.integer.list_item_category_max_lines_list, R.integer.list_item_shop_status_max_lines_list, false);
            this.view.setShowDivider(isShowDivider);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.list.a$i */
    /* JADX INFO: compiled from: InlineDoubleHeaderAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0014\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/list/a$i;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "itemView", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/main/list/a;Landroid/view/View;)V", "LP7/a;", "facility", "Lza/G;", "e", "(LP7/a;)V", "Landroid/widget/TextView;", "a", "Lza/k;", "g", "()Landroid/widget/TextView;", "subHeaderTitleText", "b", "f", "()Landroid/view/View;", "borderView", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class i extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final p079za.k subHeaderTitleText;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final p079za.k borderView;
        final /* synthetic */ C1133a c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C1133a c1133a, View itemView) {
            super(itemView);
            C1346t.f(itemView, "itemView");
            this.c = c1133a;
            this.subHeaderTitleText = C1287j.f(this, R.id.text_sub_header_title);
            this.borderView = C1287j.f(this, R.id.view_border);
        }

        private final View f() {
            return (View) this.borderView.getValue();
        }

        private final TextView g() {
            return (TextView) this.subHeaderTitleText.getValue();
        }

        public final void e(P7.a facility) {
            C1346t.f(facility, "facility");
            String strO = this.c.o(facility);
            g().setText(strO);
            g().setVisibility(strO.length() == 0 ? 8 : 0);
            f().setVisibility(strO.length() == 0 ? 8 : 0);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.list.a$j */
    /* JADX INFO: compiled from: InlineDoubleHeaderAdapter.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class j {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[p058ta.g.values().length];
            try {
                iArr[p058ta.g.f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    public C1133a(Context context) {
        C1346t.f(context, "context");
        this.context = context;
        this.sortType = p058ta.g.f;
        this.tab = p058ta.h.c;
        this.facilities = C1321q.k();
        this.openState = new g8.a(false, false, false, false, false, false, false, 127, (C1338k) null);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        C1346t.e(layoutInflaterFrom, "from(...)");
        this.inflater = layoutInflaterFrom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String m(P7.a facility) {
        Area areaWm;
        if (j.a[this.sortType.ordinal()] != 1 || (areaWm = facility.wm()) == null) {
            return null;
        }
        return areaWm.od();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String n(P7.a facility) {
        if (j.a[this.sortType.ordinal()] != 1) {
            String string = this.context.getString(this.sortType.getLabelId());
            C1346t.e(string, "getString(...)");
            return string;
        }
        String strA = C1952v.a(facility);
        if (strA != null) {
            return strA;
        }
        String string2 = this.context.getString(R.string.label_area_other);
        C1346t.e(string2, "getString(...)");
        return string2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String o(P7.a facility) {
        ServiceSpotType serviceSpotTypeKn;
        String name;
        p058ta.h hVar = this.tab;
        if ((hVar == p058ta.h.c || hVar == p058ta.h.d) && this.sortType == p058ta.g.f) {
            return C1952v.n(C1952v.c(facility), this.context);
        }
        return (hVar == p058ta.h.g && this.sortType == p058ta.g.f && (facility instanceof ServiceSpot) && (serviceSpotTypeKn = ((ServiceSpot) facility).kn()) != null && (name = serviceSpotTypeKn.getName()) != null) ? name : "";
    }

    private final boolean q(int position, int otherPosition) {
        P7.a aVar = (P7.a) C1321q.o0(this.facilities, position);
        String strN = aVar != null ? n(aVar) : null;
        P7.a aVar2 = (P7.a) C1321q.o0(this.facilities, otherPosition);
        String strN2 = aVar2 != null ? n(aVar2) : null;
        P7.a aVar3 = (P7.a) C1321q.o0(this.facilities, position);
        String strO = aVar3 != null ? o(aVar3) : null;
        P7.a aVar4 = (P7.a) C1321q.o0(this.facilities, otherPosition);
        return C1346t.a(strN, strN2) && C1346t.a(strO, aVar4 != null ? o(aVar4) : null);
    }

    @Override // p049qa.a
    public long a(int position) {
        return n(this.facilities.get(position)).hashCode();
    }

    @Override // p049qa.a
    public long e(int position) {
        P7.a aVar = this.facilities.get(position);
        return (n(aVar) + o(aVar)).hashCode();
    }

    public int getItemCount() {
        return this.facilities.size();
    }

    public int getItemViewType(int position) {
        P7.a aVar = this.facilities.get(position);
        if (aVar instanceof AttractionV2) {
            return 1;
        }
        if (aVar instanceof Entertainment) {
            return 2;
        }
        if (aVar instanceof Greeting) {
            return 3;
        }
        if (aVar instanceof Restaurant) {
            return 4;
        }
        if (aVar instanceof Shop) {
            return 5;
        }
        if (aVar instanceof ServiceSpot) {
            return 6;
        }
        throw new IllegalArgumentException("Unknown item: " + aVar + ", position: " + position);
    }

    public void onBindViewHolder(RecyclerView.F viewHolder, int position) {
        C1346t.f(viewHolder, "viewHolder");
        AttractionV2 attractionV2 = (P7.a) this.facilities.get(position);
        boolean zQ = q(position, position + 1);
        if (viewHolder instanceof C0126a) {
            C1346t.d(attractionV2, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.data.AttractionV2");
            ((C0126a) viewHolder).e(attractionV2, this.openState, zQ);
            return;
        }
        if (viewHolder instanceof c) {
            C1346t.d(attractionV2, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.data.Entertainment");
            ((c) viewHolder).e((Entertainment) attractionV2, this.openState, zQ);
            return;
        }
        if (viewHolder instanceof d) {
            C1346t.d(attractionV2, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.data.Greeting");
            ((d) viewHolder).e((Greeting) attractionV2, this.openState, zQ);
            return;
        }
        if (viewHolder instanceof f) {
            C1346t.d(attractionV2, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.data.Restaurant");
            ((f) viewHolder).e((Restaurant) attractionV2, this.openState, zQ);
        } else if (viewHolder instanceof h) {
            C1346t.d(attractionV2, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.data.Shop");
            ((h) viewHolder).e((Shop) attractionV2, this.openState, zQ);
        } else if (viewHolder instanceof g) {
            C1346t.d(attractionV2, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot");
            ((g) viewHolder).e((ServiceSpot) attractionV2, zQ);
        }
    }

    public RecyclerView.F onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        switch (viewType) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                return new C0126a(new C1607b(this.context, null, 0, 6, null));
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                return new c(new p063v9.d(this.context, null, 0, 6, null));
            case 3:
                return new d(new p063v9.f(this.context, null, 0, 6, null));
            case 4:
                return new f(new O(this.context, null, 0, 6, null));
            case 5:
                return new h(new P(this.context, null, 0, 6, null));
            case 6:
                return new g(new p060u9.t(this.context, null, 0, 6, null));
            default:
                throw new IllegalArgumentException("not support view_type:" + viewType);
        }
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final p058ta.h getTab() {
        return this.tab;
    }

    @Override // p049qa.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void h(e headerHolder, int position) {
        C1346t.f(headerHolder, "headerHolder");
        headerHolder.e(this.facilities.get(position));
    }

    @Override // p049qa.a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void b(i subHeaderHolder, int position) {
        C1346t.f(subHeaderHolder, "subHeaderHolder");
        subHeaderHolder.e(this.facilities.get(position));
    }

    @Override // p049qa.a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public e i(ViewGroup parent) {
        C1346t.f(parent, "parent");
        View viewInflate = this.inflater.inflate(R.layout.list_item_list_mode_header, parent, false);
        C1346t.c(viewInflate);
        return new e(this, viewInflate);
    }

    @Override // p049qa.a
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public i c(ViewGroup parent) {
        C1346t.f(parent, "parent");
        View viewInflate = this.inflater.inflate(R.layout.list_item_list_mode_sub_header, parent, false);
        C1346t.c(viewInflate);
        return new i(this, viewInflate);
    }

    public final void v(List<? extends P7.a> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.facilities, value)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            ServiceSpot serviceSpot = (P7.a) obj;
            if (!(serviceSpot instanceof ServiceSpot) || serviceSpot.kn() != null) {
                arrayList.add(obj);
            }
        }
        this.facilities = arrayList;
        notifyDataSetChanged();
    }

    public final void w(g8.a value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.openState, value)) {
            return;
        }
        this.openState = value;
        notifyDataSetChanged();
    }

    public final void x(p058ta.g gVar) {
        C1346t.f(gVar, "<set-?>");
        this.sortType = gVar;
    }

    public final void y(p058ta.h hVar) {
        C1346t.f(hVar, "<set-?>");
        this.tab = hVar;
    }
}
