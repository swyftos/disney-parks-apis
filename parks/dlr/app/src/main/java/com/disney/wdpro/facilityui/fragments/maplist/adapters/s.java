package com.disney.wdpro.facilityui.fragments.maplist.adapters;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import co.SectionHeaderListItem;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.support.dashboard.Text;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/s;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lco/s;", "item", "", "c", "(Lco/s;)V", "Landroid/widget/TextView;", "nameVw", "Landroid/widget/TextView;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class s extends RecyclerView.g0 {

    @NotNull
    private final TextView nameVw;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(@NotNull View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        View viewFindViewById = view.findViewById(j2.name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.nameVw = (TextView) viewFindViewById;
    }

    public final void c(@NotNull SectionHeaderListItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Text name = item.getName();
        if (name != null) {
            this.nameVw.setText(name.getText());
            TextView textView = this.nameVw;
            String accessibilityText = name.getAccessibilityText();
            if (accessibilityText == null) {
                accessibilityText = name.getText();
            }
            textView.setContentDescription(accessibilityText);
        }
    }
}
