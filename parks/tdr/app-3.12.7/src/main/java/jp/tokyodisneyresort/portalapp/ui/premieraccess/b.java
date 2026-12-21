package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import K8.AbstractC0970a;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import jp.tokyodisneyresort.portalapp.utils.O;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC4908b3;
import p256t7.Z2;
import p311xa.f1;
import p337za.k;

/* JADX INFO: compiled from: PremierAccessViewHolder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u000e\u000fB\u0019\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\r\u0082\u0001\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/b;", "LK8/a;", "Landroidx/databinding/ViewDataBinding;", "Landroid/view/ViewGroup;", "parent", "", "layoutRes", "<init>", "(Landroid/view/ViewGroup;I)V", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;", "premierAccessRecycleViewItem", "Lza/G;", "g", "(Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;)V", "a", "b", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/b$a;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/b$b;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class b extends AbstractC0970a<ViewDataBinding> {

    /* JADX INFO: compiled from: PremierAccessViewHolder.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/b$a;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/b;", "Landroid/view/ViewGroup;", "parent", "Landroid/content/Context;", "context", "<init>", "(Landroid/view/ViewGroup;Landroid/content/Context;)V", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;", "premierAccessRecycleViewItem", "Lza/G;", "g", "(Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;)V", "item", "selectedItem", "h", "(Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;)V", "b", "Landroid/view/ViewGroup;", "getParent", "()Landroid/view/ViewGroup;", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final ViewGroup parent;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final Context context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ViewGroup parent, Context context) {
            super(parent, R$layout.custom_select_area, null);
            C4448t.f(parent, "parent");
            C4448t.f(context, "context");
            this.parent = parent;
            this.context = context;
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.premieraccess.b
        public void g(c premierAccessRecycleViewItem) {
            C4448t.f(premierAccessRecycleViewItem, "premierAccessRecycleViewItem");
            ViewDataBinding viewDataBindingF = f();
            Z2 z10 = viewDataBindingF instanceof Z2 ? (Z2) viewDataBindingF : null;
            if (z10 == null) {
                return;
            }
            c.AreaView areaView = premierAccessRecycleViewItem instanceof c.AreaView ? (c.AreaView) premierAccessRecycleViewItem : null;
            if (areaView == null) {
                return;
            }
            TextView areaNameText = z10.f53094w;
            C4448t.e(areaNameText, "areaNameText");
            f1.l(areaNameText, areaView.getPremierAccessArea().getName());
            String string = this.context.getString(R$string.label_premier_access_select_area_price, Integer.valueOf(areaView.getPremierAccessArea().getPerItemPrice()));
            C4448t.e(string, "getString(...)");
            z10.f53097z.setText(string);
            if (areaView.getPremierAccessArea().getAvailable()) {
                return;
            }
            TextView areaNameText2 = z10.f53094w;
            C4448t.e(areaNameText2, "areaNameText");
            f1.d(areaNameText2, R$color.f37729g3);
            TextView perPriceText = z10.f53097z;
            C4448t.e(perPriceText, "perPriceText");
            f1.d(perPriceText, R$color.f37729g3);
            TextView soldOutText = z10.f53093B;
            C4448t.e(soldOutText, "soldOutText");
            soldOutText.setVisibility(0);
            ImageView disableRadioImage = z10.f53096y;
            C4448t.e(disableRadioImage, "disableRadioImage");
            disableRadioImage.setVisibility(0);
            z10.f53095x.setEnabled(false);
        }

        public final void h(c item, c selectedItem) {
            C4448t.f(item, "item");
            if (selectedItem != null) {
                ViewDataBinding viewDataBindingF = f();
                C4448t.d(viewDataBindingF, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.databinding.CustomSelectAreaBinding");
                ((Z2) viewDataBindingF).f53092A.setChecked(C4448t.a(item, selectedItem));
            }
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.premieraccess.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PremierAccessViewHolder.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/b$b;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/b;", "Landroid/view/ViewGroup;", "parent", "Landroid/content/Context;", "context", "<init>", "(Landroid/view/ViewGroup;Landroid/content/Context;)V", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;", "premierAccessRecycleViewItem", "Lza/G;", "g", "(Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;)V", "item", "selectedItem", "h", "(Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;)V", "b", "Landroid/view/ViewGroup;", "getParent", "()Landroid/view/ViewGroup;", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Landroid/widget/TextView;", "d", "Lza/k;", "j", "()Landroid/widget/TextView;", "selectDurationTimeText", "Landroidx/constraintlayout/widget/ConstraintLayout;", "e", "i", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0423b extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final ViewGroup parent;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final Context context;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final k selectDurationTimeText;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final k container;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0423b(ViewGroup parent, Context context) {
            super(parent, R$layout.custom_select_duration_time, null);
            C4448t.f(parent, "parent");
            C4448t.f(context, "context");
            this.parent = parent;
            this.context = context;
            this.selectDurationTimeText = C4382l.f(this, R$id.select_duration_time_text);
            this.container = C4382l.f(this, R$id.container);
        }

        private final ConstraintLayout i() {
            return (ConstraintLayout) this.container.getValue();
        }

        private final TextView j() {
            return (TextView) this.selectDurationTimeText.getValue();
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.premieraccess.b
        public void g(c premierAccessRecycleViewItem) {
            C4448t.f(premierAccessRecycleViewItem, "premierAccessRecycleViewItem");
            ViewDataBinding viewDataBindingF = f();
            String strA = null;
            AbstractC4908b3 abstractC4908b3 = viewDataBindingF instanceof AbstractC4908b3 ? (AbstractC4908b3) viewDataBindingF : null;
            if (abstractC4908b3 == null) {
                return;
            }
            c.TimeView timeView = premierAccessRecycleViewItem instanceof c.TimeView ? (c.TimeView) premierAccessRecycleViewItem : null;
            if (timeView == null) {
                return;
            }
            Context context = this.context;
            int i10 = R$string.label_premier_access_select_duration_radio_button;
            Date showStartDateTime = timeView.getPremierAccessAvailablePerformance().getShowStartDateTime();
            if (showStartDateTime != null) {
                String string = this.context.getString(R$string.label_premier_access_select_duration_time_format);
                C4448t.e(string, "getString(...)");
                strA = O.a(showStartDateTime, string);
            }
            String string2 = context.getString(i10, strA);
            C4448t.e(string2, "getString(...)");
            TextView textView = abstractC4908b3.f53175C;
            textView.setText(string2);
            C4448t.c(textView);
            textView.setVisibility(timeView.getPremierAccessAvailablePerformance().getShowStartDateTime() == null ? 4 : 0);
            TextView receptionStatusText = abstractC4908b3.f53174B;
            C4448t.e(receptionStatusText, "receptionStatusText");
            f1.j(receptionStatusText, timeView.getPremierAccessAvailablePerformance().getReceptionStatusText());
            TextView receptionStatusText2 = abstractC4908b3.f53174B;
            C4448t.e(receptionStatusText2, "receptionStatusText");
            if (receptionStatusText2.getVisibility() == 8) {
                androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
                dVar.g(i());
                dVar.i(j().getId(), 3, 0, 3);
                dVar.j(j().getId(), 4, 0, 4, 0);
                dVar.c(i());
            }
            if (timeView.getPremierAccessAvailablePerformance().getAvailable()) {
                return;
            }
            TextView selectDurationTimeText = abstractC4908b3.f53175C;
            C4448t.e(selectDurationTimeText, "selectDurationTimeText");
            f1.d(selectDurationTimeText, R$color.f37729g3);
            TextView receptionStatusText3 = abstractC4908b3.f53174B;
            C4448t.e(receptionStatusText3, "receptionStatusText");
            f1.d(receptionStatusText3, R$color.f37729g3);
            ImageView disableRadioImage = abstractC4908b3.f53178y;
            C4448t.e(disableRadioImage, "disableRadioImage");
            disableRadioImage.setVisibility(0);
            abstractC4908b3.f53177x.setEnabled(false);
        }

        public final void h(c item, c selectedItem) {
            C4448t.f(item, "item");
            if (selectedItem != null) {
                ViewDataBinding viewDataBindingF = f();
                C4448t.d(viewDataBindingF, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.databinding.CustomSelectDurationTimeBinding");
                ((AbstractC4908b3) viewDataBindingF).f53173A.setChecked(C4448t.a(item, selectedItem));
            }
        }
    }

    public /* synthetic */ b(ViewGroup viewGroup, int i10, C4440k c4440k) {
        this(viewGroup, i10);
    }

    public abstract void g(c premierAccessRecycleViewItem);

    private b(ViewGroup viewGroup, int i10) {
        super(viewGroup, i10);
    }
}
