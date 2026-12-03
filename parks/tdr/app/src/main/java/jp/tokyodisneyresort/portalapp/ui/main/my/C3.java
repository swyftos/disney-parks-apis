package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import jp.tokyodisneyresort.portalapp.utils.ViewOnClickListenerC1270a0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: OlcHorizontalMenuRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R6\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/C3;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/C3$a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "k", "(Landroid/view/ViewGroup;I)Ljp/tokyodisneyresort/portalapp/ui/main/my/C3$a;", "holder", "position", "Lza/G;", "j", "(Ljp/tokyodisneyresort/portalapp/ui/main/my/C3$a;I)V", "getItemCount", "()I", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", "Ljp/tokyodisneyresort/portalapp/ui/main/my/B3;", "value", "b", "Ljava/util/List;", "getButtons", "()Ljava/util/List;", "l", "(Ljava/util/List;)V", "buttons", "Landroid/view/LayoutInflater;", "c", "Landroid/view/LayoutInflater;", "layoutInflater", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C3 extends RecyclerView.h<a> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private List<B3> buttons;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final LayoutInflater layoutInflater;

    /* JADX INFO: compiled from: OlcHorizontalMenuRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001b\u0010\u000b\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/C3$a;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Landroid/widget/Button;", "a", "Lza/k;", "e", "()Landroid/widget/Button;", "itemButton", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final p079za.k itemButton;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            C1346t.f(view, "view");
            this.itemButton = C1287j.f(this, R.id.button_my_plan_item);
        }

        public final Button e() {
            return (Button) this.itemButton.getValue();
        }
    }

    public C3(Context context) {
        C1346t.f(context, "context");
        this.context = context;
        this.buttons = C1321q.k();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        C1346t.e(layoutInflaterFrom, "from(...)");
        this.layoutInflater = layoutInflaterFrom;
    }

    public int getItemCount() {
        return this.buttons.size();
    }

    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a holder, int position) {
        C1346t.f(holder, "holder");
        B3 b3 = this.buttons.get(position);
        int integer = this.context.getResources().getInteger(R.integer.threshold_item_count_button_width_equally);
        holder.e().setCompoundDrawablesWithIntrinsicBounds(0, b3.getIconImageResource(), 0, 0);
        holder.e().setText(b3.getButtonText());
        Button buttonE = holder.e();
        buttonE.setOnClickListener(new ViewOnClickListenerC1270a0(buttonE, b3.d()));
        if (this.buttons.size() <= integer) {
            holder.e().setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        }
    }

    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        View viewInflate = this.layoutInflater.inflate(R.layout.list_item_my_plan_menu_button, parent, false);
        C1346t.e(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }

    public final void l(List<B3> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.buttons, value)) {
            return;
        }
        this.buttons = value;
        notifyDataSetChanged();
    }
}
