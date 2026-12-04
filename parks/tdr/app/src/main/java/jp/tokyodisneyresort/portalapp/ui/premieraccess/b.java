package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import L8.AbstractC0360a;
import U7.d1;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import jp.tokyodisneyresort.portalapp.utils.M;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.k;
import x7.b3;
import x7.d3;

/* JADX INFO: compiled from: PremierAccessViewHolder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u000e\u000fB\u0019\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\r\u0082\u0001\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/b;", "LL8/a;", "Landroidx/databinding/ViewDataBinding;", "Landroid/view/ViewGroup;", "parent", "", "layoutRes", "<init>", "(Landroid/view/ViewGroup;I)V", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;", "premierAccessRecycleViewItem", "Lza/G;", "g", "(Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;)V", "a", "b", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/b$a;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/b$b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class b extends AbstractC0360a<ViewDataBinding> {

    /* JADX INFO: compiled from: PremierAccessViewHolder.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/b$a;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/b;", "Landroid/view/ViewGroup;", "parent", "Landroid/content/Context;", "context", "<init>", "(Landroid/view/ViewGroup;Landroid/content/Context;)V", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;", "premierAccessRecycleViewItem", "Lza/G;", "g", "(Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;)V", "item", "selectedItem", "h", "(Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;)V", "b", "Landroid/view/ViewGroup;", "getParent", "()Landroid/view/ViewGroup;", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends b {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final ViewGroup parent;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Context context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ViewGroup parent, Context context) {
            super(parent, R.layout.custom_select_area, null);
            C1346t.f(parent, "parent");
            C1346t.f(context, "context");
            this.parent = parent;
            this.context = context;
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.premieraccess.b
        public void g(c premierAccessRecycleViewItem) {
            C1346t.f(premierAccessRecycleViewItem, "premierAccessRecycleViewItem");
            b3 b3VarF = f();
            b3 b3Var = b3VarF instanceof b3 ? b3VarF : null;
            if (b3Var == null) {
                return;
            }
            c.AreaView areaView = premierAccessRecycleViewItem instanceof c.AreaView ? (c.AreaView) premierAccessRecycleViewItem : null;
            if (areaView == null) {
                return;
            }
            TextView areaNameText = b3Var.w;
            C1346t.e(areaNameText, "areaNameText");
            d1.l(areaNameText, areaView.getPremierAccessArea().c());
            String string = this.context.getString(R.string.label_premier_access_select_area_price, Integer.valueOf(areaView.getPremierAccessArea().d()));
            C1346t.e(string, "getString(...)");
            b3Var.z.setText(string);
            if (areaView.getPremierAccessArea().a()) {
                return;
            }
            TextView areaNameText2 = b3Var.w;
            C1346t.e(areaNameText2, "areaNameText");
            d1.d(areaNameText2, R.color.g3);
            TextView perPriceText = b3Var.z;
            C1346t.e(perPriceText, "perPriceText");
            d1.d(perPriceText, R.color.g3);
            TextView soldOutText = b3Var.B;
            C1346t.e(soldOutText, "soldOutText");
            soldOutText.setVisibility(0);
            ImageView disableRadioImage = b3Var.y;
            C1346t.e(disableRadioImage, "disableRadioImage");
            disableRadioImage.setVisibility(0);
            b3Var.x.setEnabled(false);
        }

        public final void h(c item, c selectedItem) {
            C1346t.f(item, "item");
            if (selectedItem != null) {
                b3 b3VarF = f();
                C1346t.d(b3VarF, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.databinding.CustomSelectAreaBinding");
                b3VarF.A.setChecked(C1346t.a(item, selectedItem));
            }
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.premieraccess.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PremierAccessViewHolder.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/b$b;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/b;", "Landroid/view/ViewGroup;", "parent", "Landroid/content/Context;", "context", "<init>", "(Landroid/view/ViewGroup;Landroid/content/Context;)V", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;", "premierAccessRecycleViewItem", "Lza/G;", "g", "(Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;)V", "item", "selectedItem", "h", "(Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;)V", "b", "Landroid/view/ViewGroup;", "getParent", "()Landroid/view/ViewGroup;", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Landroid/widget/TextView;", "d", "Lza/k;", "j", "()Landroid/widget/TextView;", "selectDurationTimeText", "Landroidx/constraintlayout/widget/ConstraintLayout;", "e", "i", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0154b extends b {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final ViewGroup parent;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Context context;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final k selectDurationTimeText;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final k container;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0154b(ViewGroup parent, Context context) {
            super(parent, R.layout.custom_select_duration_time, null);
            C1346t.f(parent, "parent");
            C1346t.f(context, "context");
            this.parent = parent;
            this.context = context;
            this.selectDurationTimeText = C1287j.f(this, R.id.select_duration_time_text);
            this.container = C1287j.f(this, R.id.container);
        }

        private final ConstraintLayout i() {
            return (ConstraintLayout) this.container.getValue();
        }

        private final TextView j() {
            return (TextView) this.selectDurationTimeText.getValue();
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.premieraccess.b
        public void g(c premierAccessRecycleViewItem) {
            C1346t.f(premierAccessRecycleViewItem, "premierAccessRecycleViewItem");
            d3 d3VarF = f();
            String strA = null;
            d3 d3Var = d3VarF instanceof d3 ? d3VarF : null;
            if (d3Var == null) {
                return;
            }
            c.TimeView timeView = premierAccessRecycleViewItem instanceof c.TimeView ? (c.TimeView) premierAccessRecycleViewItem : null;
            if (timeView == null) {
                return;
            }
            Context context = this.context;
            int i = R.string.label_premier_access_select_duration_radio_button;
            Date dateF = timeView.getPremierAccessAvailablePerformance().f();
            if (dateF != null) {
                String string = this.context.getString(R.string.label_premier_access_select_duration_time_format);
                C1346t.e(string, "getString(...)");
                strA = M.a(dateF, string);
            }
            String string2 = context.getString(i, strA);
            C1346t.e(string2, "getString(...)");
            TextView textView = d3Var.C;
            textView.setText(string2);
            C1346t.c(textView);
            textView.setVisibility(timeView.getPremierAccessAvailablePerformance().f() == null ? 4 : 0);
            TextView receptionStatusText = d3Var.B;
            C1346t.e(receptionStatusText, "receptionStatusText");
            d1.j(receptionStatusText, timeView.getPremierAccessAvailablePerformance().d());
            TextView receptionStatusText2 = d3Var.B;
            C1346t.e(receptionStatusText2, "receptionStatusText");
            if (receptionStatusText2.getVisibility() == 8) {
                androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
                dVar.g(i());
                dVar.i(j().getId(), 3, 0, 3);
                dVar.j(j().getId(), 4, 0, 4, 0);
                dVar.c(i());
            }
            if (timeView.getPremierAccessAvailablePerformance().a()) {
                return;
            }
            TextView selectDurationTimeText = d3Var.C;
            C1346t.e(selectDurationTimeText, "selectDurationTimeText");
            d1.d(selectDurationTimeText, R.color.g3);
            TextView receptionStatusText3 = d3Var.B;
            C1346t.e(receptionStatusText3, "receptionStatusText");
            d1.d(receptionStatusText3, R.color.g3);
            ImageView disableRadioImage = d3Var.y;
            C1346t.e(disableRadioImage, "disableRadioImage");
            disableRadioImage.setVisibility(0);
            d3Var.x.setEnabled(false);
        }

        public final void h(c item, c selectedItem) {
            C1346t.f(item, "item");
            if (selectedItem != null) {
                d3 d3VarF = f();
                C1346t.d(d3VarF, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.databinding.CustomSelectDurationTimeBinding");
                d3VarF.A.setChecked(C1346t.a(item, selectedItem));
            }
        }
    }

    public /* synthetic */ b(ViewGroup viewGroup, int i, C1338k c1338k) {
        this(viewGroup, i);
    }

    public abstract void g(c premierAccessRecycleViewItem);

    private b(ViewGroup viewGroup, int i) {
        super(viewGroup, i);
    }
}
