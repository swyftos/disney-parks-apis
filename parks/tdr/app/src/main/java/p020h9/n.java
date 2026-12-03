package p020h9;

import O7.l;
import Qa.m;
import U7.C1939o0;
import U7.C1952v;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import io.realm.W;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityFilter;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityFilterGroup;
import jp.tokyodisneyresort.portalapp.ui.common.FloatLeftLayout;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import jp.tokyodisneyresort.portalapp.utils.C1295q;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.A;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.O;
import p032kotlin.properties.ObservableProperty;
import p079za.G;
import p079za.k;
import p079za.q;

/* JADX INFO: compiled from: FilterRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 S2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004=8DIB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u000bJ\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ5\u0010#\u001a\u00020\t2\u001e\u0010 \u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\f0\u001d0\f2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020!¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\t¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020)H\u0016¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u00100\u001a\u00020)H\u0016¢\u0006\u0004\b1\u00102J\u001f\u00104\u001a\u00020\t2\u0006\u00103\u001a\u00020\u00022\u0006\u0010,\u001a\u00020)H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020)2\u0006\u0010,\u001a\u00020)H\u0016¢\u0006\u0004\b6\u00107R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R(\u0010C\u001a\b\u0012\u0004\u0012\u00020\t0<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR.\u0010F\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u001d0\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER7\u0010O\u001a\b\u0012\u0004\u0012\u00020G0\f2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020G0\f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0014\u0010R\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010Q¨\u0006T"}, d2 = {"Lh9/n;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lh9/n$d$a;", "categoryItem", "Lza/G;", "C", "(Lh9/n$d$a;)V", "", "Lh9/n$d$b;", "v", "(Lh9/n$d$a;)Ljava/util/List;", "filterGroupItem", "s", "(Lh9/n$d$b;)Lh9/n$d$a;", "D", "p", "(Lh9/n$d$b;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "parent", "Landroid/widget/Button;", "r", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Landroid/widget/Button;", "Lza/q;", "LO7/l;", "Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilterGroup;", "filterGroupPairs", "Lh9/b;", "filterPredicator", "E", "(Ljava/util/List;Lh9/b;)V", "u", "()Lh9/b;", "q", "()V", "", "getItemCount", "()I", "position", "", "getItemId", "(I)J", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$F;", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "getItemViewType", "(I)I", "a", "Landroid/content/Context;", "t", "()Landroid/content/Context;", "Lkotlin/Function0;", "b", "LKa/a;", "x", "()LKa/a;", "B", "(LKa/a;)V", "onChangeFilterState", "c", "Ljava/util/List;", "filterGroupPairItems", "Lh9/n$d;", "<set-?>", "d", "Lkotlin/properties/d;", "w", "()Ljava/util/List;", "A", "(Ljava/util/List;)V", "filterItems", "e", "Landroid/view/LayoutInflater;", "layoutInflater", "f", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class n extends RecyclerView.h<RecyclerView.F> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Ka.a<G> onChangeFilterState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private List<? extends q<d.CategoryItem, ? extends List<d.FilterGroupItem>>> filterGroupPairItems;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final p032kotlin.properties.d filterItems;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final LayoutInflater layoutInflater;
    static final /* synthetic */ m<Object>[] g = {O.d(new A(n.class, "filterItems", "getFilterItems()Ljava/util/List;", 0))};

    /* JADX INFO: compiled from: FilterRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010!R\u001b\u0010%\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lh9/n$a;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Lh9/n$d$a;", "categoryItem", "Lza/G;", "e", "(Lh9/n$d$a;)V", "Landroid/view/View$OnClickListener;", "listener", "j", "(Landroid/view/View$OnClickListener;)V", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Landroid/widget/CheckBox;", "b", "Lza/k;", "g", "()Landroid/widget/CheckBox;", "checkBox", "Landroid/widget/TextView;", "c", "h", "()Landroid/widget/TextView;", "nameText", "Landroid/widget/ImageView;", "d", "i", "()Landroid/widget/ImageView;", "toggleImage", "f", "()Landroid/view/View;", "border", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Context context;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final k checkBox;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final k nameText;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final k toggleImage;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final k border;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            C1346t.f(view, "view");
            Context context = view.getContext();
            C1346t.e(context, "getContext(...)");
            this.context = context;
            this.checkBox = C1287j.f(this, R.id.category_check);
            this.nameText = C1287j.f(this, R.id.category_name_text);
            this.toggleImage = C1287j.f(this, R.id.category_toggle_image);
            this.border = C1287j.f(this, R.id.view_border);
        }

        private final View f() {
            return (View) this.border.getValue();
        }

        private final CheckBox g() {
            return (CheckBox) this.checkBox.getValue();
        }

        private final TextView h() {
            return (TextView) this.nameText.getValue();
        }

        private final ImageView i() {
            return (ImageView) this.toggleImage.getValue();
        }

        public final void e(d.CategoryItem categoryItem) {
            C1346t.f(categoryItem, "categoryItem");
            h().setText(C1952v.n(categoryItem.getFacilityCategory(), this.context));
            i().setRotation(categoryItem.getIsExpanded() ? 180.0f : 0.0f);
            g().setChecked(categoryItem.getIsChecked());
            f().setVisibility(categoryItem.getFacilityCategory() == l.b ? 8 : 0);
        }

        public final void j(View.OnClickListener listener) {
            C1346t.f(listener, "listener");
            g().setOnClickListener(listener);
        }
    }

    /* JADX INFO: compiled from: FilterRecyclerAdapter.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u000f\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lh9/n$c;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Lh9/n;Landroid/view/View;)V", "Lh9/n$d$b;", "filterGroupItem", "Lza/G;", "g", "(Lh9/n$d$b;)V", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "a", "Landroid/view/LayoutInflater;", "inflater", "Landroid/widget/TextView;", "b", "Lza/k;", "getTitle", "()Landroid/widget/TextView;", "title", "Ljp/tokyodisneyresort/portalapp/ui/common/FloatLeftLayout;", "c", "j", "()Ljp/tokyodisneyresort/portalapp/ui/common/FloatLeftLayout;", "floatLeftLayout", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class c extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final LayoutInflater inflater;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final k title;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final k floatLeftLayout;
        final /* synthetic */ n d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(n nVar, View view) {
            super(view);
            C1346t.f(view, "view");
            this.d = nVar;
            this.inflater = LayoutInflater.from(nVar.getContext());
            this.title = C1287j.f(this, R.id.filter_group_title);
            this.floatLeftLayout = C1287j.f(this, R.id.float_left_layout);
        }

        private final TextView getTitle() {
            return (TextView) this.title.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Button h(final n nVar, c cVar, final d.FilterGroupItem filterGroupItem, final FacilityFilter facilityFilter) {
            LayoutInflater inflater = cVar.inflater;
            C1346t.e(inflater, "inflater");
            final Button buttonR = nVar.r(inflater, cVar.j());
            buttonR.setText(facilityFilter.getName());
            C1346t.c(facilityFilter);
            buttonR.setSelected(filterGroupItem.e(facilityFilter));
            buttonR.setOnClickListener(new View.OnClickListener() { // from class: h9.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    n.c.i(buttonR, filterGroupItem, facilityFilter, nVar, view);
                }
            });
            return buttonR;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void i(Button button, d.FilterGroupItem filterGroupItem, FacilityFilter facilityFilter, n nVar, View view) {
            button.setSelected(!button.isSelected());
            if (button.isSelected()) {
                C1346t.c(facilityFilter);
                filterGroupItem.f(facilityFilter);
                nVar.p(filterGroupItem);
            } else {
                C1346t.c(facilityFilter);
                filterGroupItem.g(facilityFilter);
                if (!filterGroupItem.c()) {
                    nVar.p(filterGroupItem);
                }
            }
            nVar.x().invoke();
        }

        private final FloatLeftLayout j() {
            return (FloatLeftLayout) this.floatLeftLayout.getValue();
        }

        public final void g(final d.FilterGroupItem filterGroupItem) {
            C1346t.f(filterGroupItem, "filterGroupItem");
            getTitle().setText(filterGroupItem.getFilterGroup().getName());
            j().removeAllViews();
            W filters = filterGroupItem.getFilterGroup().getFilters();
            FloatLeftLayout floatLeftLayoutJ = j();
            final n nVar = this.d;
            C1939o0.A(filters, floatLeftLayoutJ, new Ka.l() { // from class: h9.o
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return n.c.h(nVar, this, filterGroupItem, (FacilityFilter) obj);
                }
            });
        }
    }

    /* JADX INFO: compiled from: FilterRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0005\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lh9/n$d;", "", "<init>", "()V", "", "a", "()I", "id", "b", "Lh9/n$d$a;", "Lh9/n$d$b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static abstract class d {

        /* JADX INFO: renamed from: h9.n$d$a, reason: from toString */
        /* JADX INFO: compiled from: FilterRecyclerAdapter.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u001a\u0010\u001f\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u0013\u0010\u000e¨\u0006 "}, d2 = {"Lh9/n$d$a;", "Lh9/n$d;", "LO7/l;", "facilityCategory", "", "isExpanded", "isChecked", "<init>", "(LO7/l;ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "LO7/l;", "b", "()LO7/l;", "Z", "d", "()Z", "f", "(Z)V", "c", "e", "I", "id", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final /* data */ class CategoryItem extends d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private final l facilityCategory;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            private boolean isExpanded;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            private boolean isChecked;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            private final int id;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CategoryItem(l facilityCategory, boolean z, boolean z2) {
                super(null);
                C1346t.f(facilityCategory, "facilityCategory");
                this.facilityCategory = facilityCategory;
                this.isExpanded = z;
                this.isChecked = z2;
                this.id = facilityCategory.b().hashCode();
            }

            @Override // h9.n.d
            /* JADX INFO: renamed from: a, reason: from getter */
            public int getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final l getFacilityCategory() {
                return this.facilityCategory;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final boolean getIsChecked() {
                return this.isChecked;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final boolean getIsExpanded() {
                return this.isExpanded;
            }

            public final void e(boolean z) {
                this.isChecked = z;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CategoryItem)) {
                    return false;
                }
                CategoryItem categoryItem = (CategoryItem) other;
                return this.facilityCategory == categoryItem.facilityCategory && this.isExpanded == categoryItem.isExpanded && this.isChecked == categoryItem.isChecked;
            }

            public final void f(boolean z) {
                this.isExpanded = z;
            }

            public int hashCode() {
                return (((this.facilityCategory.hashCode() * 31) + Boolean.hashCode(this.isExpanded)) * 31) + Boolean.hashCode(this.isChecked);
            }

            public String toString() {
                return "CategoryItem(facilityCategory=" + this.facilityCategory + ", isExpanded=" + this.isExpanded + ", isChecked=" + this.isChecked + ")";
            }
        }

        /* JADX INFO: renamed from: h9.n$d$b, reason: from toString */
        /* JADX INFO: compiled from: FilterRecyclerAdapter.kt */
        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010 R\u001a\u0010#\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001c\u0010\u0017R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\b0$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0011\u0010*\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b!\u0010)¨\u0006+"}, d2 = {"Lh9/n$d$b;", "Lh9/n$d;", "Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilterGroup;", "filterGroup", "", "categoryName", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilterGroup;Ljava/lang/String;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilter;", "facilityFilter", "", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilter;)Z", "Lza/G;", "f", "(Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilter;)V", "g", "h", "()V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilterGroup;", "b", "()Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilterGroup;", "Ljava/lang/String;", "c", "I", "id", "", "d", "Ljava/util/List;", "()Ljava/util/List;", "selectedFilters", "()Z", "hasSelectedItem", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final /* data */ class FilterGroupItem extends d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private final FacilityFilterGroup filterGroup;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            private final String categoryName;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            private final int id;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            private final List<FacilityFilter> selectedFilters;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FilterGroupItem(FacilityFilterGroup filterGroup, String categoryName) {
                super(null);
                C1346t.f(filterGroup, "filterGroup");
                C1346t.f(categoryName, "categoryName");
                this.filterGroup = filterGroup;
                this.categoryName = categoryName;
                this.id = (filterGroup.getName() + categoryName).hashCode();
                this.selectedFilters = new ArrayList();
            }

            @Override // h9.n.d
            /* JADX INFO: renamed from: a, reason: from getter */
            public int getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final FacilityFilterGroup getFilterGroup() {
                return this.filterGroup;
            }

            public final boolean c() {
                return !this.selectedFilters.isEmpty();
            }

            public final List<FacilityFilter> d() {
                return this.selectedFilters;
            }

            public final boolean e(FacilityFilter facilityFilter) {
                C1346t.f(facilityFilter, "facilityFilter");
                return this.selectedFilters.contains(facilityFilter);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FilterGroupItem)) {
                    return false;
                }
                FilterGroupItem filterGroupItem = (FilterGroupItem) other;
                return C1346t.a(this.filterGroup, filterGroupItem.filterGroup) && C1346t.a(this.categoryName, filterGroupItem.categoryName);
            }

            public final void f(FacilityFilter facilityFilter) {
                C1346t.f(facilityFilter, "facilityFilter");
                this.selectedFilters.add(facilityFilter);
            }

            public final void g(FacilityFilter facilityFilter) {
                C1346t.f(facilityFilter, "facilityFilter");
                this.selectedFilters.remove(facilityFilter);
            }

            public final void h() {
                this.selectedFilters.clear();
            }

            public int hashCode() {
                return (this.filterGroup.hashCode() * 31) + this.categoryName.hashCode();
            }

            public String toString() {
                return "FilterGroupItem(filterGroup=" + this.filterGroup + ", categoryName=" + this.categoryName + ")";
            }
        }

        public /* synthetic */ d(C1338k c1338k) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public abstract int getId();

        private d() {
        }
    }

    /* JADX INFO: compiled from: FilterRecyclerAdapter.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class e implements Ka.l<d, Integer> {
        public static final e a = new e();

        e() {
        }

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(d Diff) {
            C1346t.f(Diff, "$this$Diff");
            return Integer.valueOf(Diff.getId());
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        final /* synthetic */ a b;

        public f(a aVar) {
            this.b = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            n nVar = n.this;
            Object obj = nVar.w().get(this.b.getAdapterPosition());
            C1346t.d(obj, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.filter.FilterRecyclerAdapter.FilterItem.CategoryItem");
            nVar.C((d.CategoryItem) obj);
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"h9/n$g", "Lkotlin/properties/b;", "LQa/m;", "property", "oldValue", "newValue", "Lza/G;", "afterChange", "(LQa/m;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class g extends ObservableProperty<List<? extends d>> {
        final /* synthetic */ n a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Object obj, n nVar) {
            super(obj);
            this.a = nVar;
        }

        @Override // p032kotlin.properties.ObservableProperty
        protected void afterChange(m<?> property, List<? extends d> oldValue, List<? extends d> newValue) {
            C1346t.f(property, "property");
            new C1295q(oldValue, newValue, e.a).d().c(this.a);
        }
    }

    public n(Context context) {
        C1346t.f(context, "context");
        this.context = context;
        this.onChangeFilterState = new Ka.a() { // from class: h9.m
            @Override // Ka.a
            public final Object invoke() {
                return n.y();
            }
        };
        this.filterGroupPairItems = C1321q.k();
        p032kotlin.properties.a aVar = p032kotlin.properties.a.a;
        this.filterItems = new g(C1321q.k(), this);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        C1346t.e(layoutInflaterFrom, "from(...)");
        this.layoutInflater = layoutInflaterFrom;
    }

    private final void A(List<? extends d> list) {
        this.filterItems.setValue(this, g[0], list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(d.CategoryItem categoryItem) {
        List<? extends d> listE1 = C1321q.e1(w());
        int iIndexOf = listE1.indexOf(categoryItem);
        List<d.FilterGroupItem> listV = v(categoryItem);
        categoryItem.f(!categoryItem.getIsExpanded());
        if (iIndexOf < 0) {
            return;
        }
        notifyItemChanged(iIndexOf);
        if (categoryItem.getIsExpanded()) {
            listE1.addAll(iIndexOf + 1, listV);
        } else {
            listE1.removeAll(listV);
        }
        A(listE1);
    }

    private final void D(d.CategoryItem categoryItem) {
        Iterator<T> it = v(categoryItem).iterator();
        while (it.hasNext()) {
            ((d.FilterGroupItem) it.next()).h();
        }
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p(d.FilterGroupItem filterGroupItem) {
        d.CategoryItem categoryItemS = s(filterGroupItem);
        List<d.FilterGroupItem> listV = v(categoryItemS);
        boolean z = false;
        if (listV == null || !listV.isEmpty()) {
            Iterator<T> it = listV.iterator();
            while (it.hasNext()) {
                if (((d.FilterGroupItem) it.next()).c()) {
                    z = true;
                    break;
                }
            }
        }
        if (categoryItemS.getIsChecked() != z) {
            categoryItemS.e(z);
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Button r(LayoutInflater inflater, ViewGroup parent) {
        View viewInflate = inflater.inflate(R.layout.view_filter_button, parent, false);
        C1346t.d(viewInflate, "null cannot be cast to non-null type android.widget.Button");
        return (Button) viewInflate;
    }

    private final d.CategoryItem s(d.FilterGroupItem filterGroupItem) {
        Iterator<T> it = this.filterGroupPairItems.iterator();
        while (it.hasNext()) {
            q qVar = (q) it.next();
            if (((List) qVar.b()).contains(filterGroupItem)) {
                return (d.CategoryItem) qVar.c();
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    private final List<d.FilterGroupItem> v(d.CategoryItem categoryItem) {
        Iterator<T> it = this.filterGroupPairItems.iterator();
        while (it.hasNext()) {
            q qVar = (q) it.next();
            if (((d.CategoryItem) qVar.a()).getId() == categoryItem.getId()) {
                return (List) qVar.d();
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<d> w() {
        return (List) this.filterItems.getValue(this, g[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(n nVar, a aVar, View view) {
        d dVar = nVar.w().get(aVar.getAdapterPosition());
        C1346t.d(dVar, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.filter.FilterRecyclerAdapter.FilterItem.CategoryItem");
        d.CategoryItem categoryItem = (d.CategoryItem) dVar;
        C1346t.d(view, "null cannot be cast to non-null type android.widget.CheckBox");
        categoryItem.e(((CheckBox) view).isChecked());
        if (!categoryItem.getIsChecked()) {
            nVar.D(categoryItem);
        }
        nVar.onChangeFilterState.invoke();
    }

    public final void B(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onChangeFilterState = aVar;
    }

    public final void E(List<? extends q<? extends l, ? extends List<? extends FacilityFilterGroup>>> filterGroupPairs, FacilityFilterPredicator filterPredicator) {
        Object next;
        W filters;
        C1346t.f(filterGroupPairs, "filterGroupPairs");
        C1346t.f(filterPredicator, "filterPredicator");
        boolean z = false;
        boolean z2 = true;
        boolean z3 = filterGroupPairs.size() > 1;
        if (!filterGroupPairs.isEmpty()) {
            Iterator<T> it = filterGroupPairs.iterator();
            loop0: while (it.hasNext()) {
                Iterable iterable = (Iterable) ((q) it.next()).d();
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it2 = iterable.iterator();
                    while (it2.hasNext()) {
                        W filters2 = ((FacilityFilterGroup) it2.next()).getFilters();
                        if (filters2 == null || !filters2.isEmpty()) {
                            Iterator it3 = filters2.iterator();
                            while (it3.hasNext()) {
                                if (((FacilityFilter) it3.next()).an() == O7.m.b) {
                                    z = true;
                                    break loop0;
                                }
                            }
                        }
                    }
                }
            }
        }
        int i = 10;
        ArrayList<q> arrayList = new ArrayList(C1321q.v(filterGroupPairs, 10));
        Iterator<T> it4 = filterGroupPairs.iterator();
        while (it4.hasNext()) {
            q qVar = (q) it4.next();
            l lVar = (l) qVar.a();
            List<FacilityFilterGroup> list = (List) qVar.b();
            d.CategoryItem categoryItem = new d.CategoryItem(lVar, z2, filterPredicator.b().contains(lVar));
            ArrayList arrayList2 = new ArrayList(C1321q.v(list, i));
            for (FacilityFilterGroup facilityFilterGroup : list) {
                d.FilterGroupItem filterGroupItem = new d.FilterGroupItem(facilityFilterGroup, lVar.b());
                Iterator<T> it5 = filterPredicator.c(lVar).iterator();
                do {
                    if (!it5.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it5.next();
                } while (!C1346t.a(((FacilityFilterGroup) next).getName(), facilityFilterGroup.getName()));
                FacilityFilterGroup facilityFilterGroup2 = (FacilityFilterGroup) next;
                if (facilityFilterGroup2 != null && (filters = facilityFilterGroup2.getFilters()) != null) {
                    ArrayList<FacilityFilter> arrayList3 = new ArrayList();
                    for (Object obj : filters) {
                        FacilityFilter facilityFilter = (FacilityFilter) obj;
                        if (z || facilityFilter.an() != O7.m.b) {
                            arrayList3.add(obj);
                        }
                    }
                    for (FacilityFilter facilityFilter2 : arrayList3) {
                        C1346t.c(facilityFilter2);
                        filterGroupItem.f(facilityFilter2);
                    }
                }
                arrayList2.add(filterGroupItem);
            }
            arrayList.add(new q(categoryItem, arrayList2));
            z2 = true;
            i = 10;
        }
        this.filterGroupPairItems = arrayList;
        ArrayList arrayList4 = new ArrayList();
        for (q qVar2 : arrayList) {
            d.CategoryItem categoryItem2 = (d.CategoryItem) qVar2.a();
            List listJ0 = (List) qVar2.b();
            if (z3) {
                listJ0 = C1321q.J0(C1321q.e(categoryItem2), listJ0);
            }
            C1321q.B(arrayList4, listJ0);
        }
        A(arrayList4);
    }

    public int getItemCount() {
        return w().size();
    }

    public long getItemId(int position) {
        return position;
    }

    public int getItemViewType(int position) {
        d dVar = w().get(position);
        if (dVar instanceof d.CategoryItem) {
            return 1;
        }
        if (dVar instanceof d.FilterGroupItem) {
            return 2;
        }
        throw new NoWhenBranchMatchedException();
    }

    public void onBindViewHolder(RecyclerView.F holder, int position) {
        C1346t.f(holder, "holder");
        if (holder instanceof a) {
            d dVar = w().get(position);
            C1346t.d(dVar, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.filter.FilterRecyclerAdapter.FilterItem.CategoryItem");
            ((a) holder).e((d.CategoryItem) dVar);
        } else if (holder instanceof c) {
            d dVar2 = w().get(position);
            C1346t.d(dVar2, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.filter.FilterRecyclerAdapter.FilterItem.FilterGroupItem");
            ((c) holder).g((d.FilterGroupItem) dVar2);
        }
    }

    public RecyclerView.F onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        if (viewType != 1) {
            if (viewType != 2) {
                View viewInflate = this.layoutInflater.inflate(R.layout.list_item_filter_category, parent, false);
                C1346t.e(viewInflate, "inflate(...)");
                return new a(viewInflate);
            }
            View viewInflate2 = this.layoutInflater.inflate(R.layout.list_item_filter_group, parent, false);
            C1346t.e(viewInflate2, "inflate(...)");
            return new c(this, viewInflate2);
        }
        View viewInflate3 = this.layoutInflater.inflate(R.layout.list_item_filter_category, parent, false);
        C1346t.e(viewInflate3, "inflate(...)");
        final a aVar = new a(viewInflate3);
        View itemView = ((RecyclerView.F) aVar).itemView;
        C1346t.e(itemView, "itemView");
        itemView.setOnClickListener(new f(aVar));
        aVar.j(new View.OnClickListener() { // from class: h9.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n.z(this.a, aVar, view);
            }
        });
        return aVar;
    }

    public final void q() {
        boolean z = this.filterGroupPairItems.size() > 1;
        Iterator<T> it = this.filterGroupPairItems.iterator();
        while (it.hasNext()) {
            q qVar = (q) it.next();
            d.CategoryItem categoryItem = (d.CategoryItem) qVar.a();
            List list = (List) qVar.b();
            if (z) {
                categoryItem.e(false);
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((d.FilterGroupItem) it2.next()).h();
            }
        }
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    public final FacilityFilterPredicator u() {
        List<? extends q<d.CategoryItem, ? extends List<d.FilterGroupItem>>> list = this.filterGroupPairItems;
        ArrayList<q> arrayList = new ArrayList();
        for (Object obj : list) {
            if (((d.CategoryItem) ((q) obj).a()).getIsChecked()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C1321q.v(arrayList, 10));
        for (q qVar : arrayList) {
            d.CategoryItem categoryItem = (d.CategoryItem) qVar.a();
            List<d.FilterGroupItem> list2 = (List) qVar.b();
            l facilityCategory = categoryItem.getFacilityCategory();
            ArrayList arrayList3 = new ArrayList();
            for (d.FilterGroupItem filterGroupItem : list2) {
                List<FacilityFilter> listD = filterGroupItem.d();
                FacilityFilterGroup facilityFilterGroupAn = null;
                if (listD.isEmpty()) {
                    listD = null;
                }
                if (listD != null) {
                    FacilityFilterGroup filterGroup = filterGroupItem.getFilterGroup();
                    FacilityFilter[] facilityFilterArr = (FacilityFilter[]) listD.toArray(new FacilityFilter[0]);
                    facilityFilterGroupAn = FacilityFilterGroup.an(filterGroup, (String) null, (String) null, (String) null, new W(Arrays.copyOf(facilityFilterArr, facilityFilterArr.length)), 7, (Object) null);
                }
                if (facilityFilterGroupAn != null) {
                    arrayList3.add(facilityFilterGroupAn);
                }
            }
            arrayList2.add(new q(facilityCategory, arrayList3));
        }
        return new FacilityFilterPredicator(arrayList2);
    }

    public final Ka.a<G> x() {
        return this.onChangeFilterState;
    }
}
