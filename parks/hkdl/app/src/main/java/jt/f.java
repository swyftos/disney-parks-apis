package jt;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ls.j2;
import ls.l2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0010\u0011B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Ljt/f;", "Lcom/disney/wdpro/commons/adapter/c;", "Ljt/f$b;", "Ljt/n;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "d", "(Landroid/view/ViewGroup;)Ljt/f$b;", "viewHolder", "item", "", "c", "(Ljt/f$b;Ljt/n;)V", "Companion", "a", "b", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f implements com.disney.wdpro.commons.adapter.c<b, FacilityTypeUIModel> {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Ljt/f$b;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Ljt/f;Landroid/view/ViewGroup;)V", "Ljt/n;", "facilityTypeUIModel", "", "f", "(Ljt/n;)V", "parentView", "Landroid/view/ViewGroup;", "Landroid/widget/TextView;", "facilityTypeIcon", "Landroid/widget/TextView;", "facilityTypeTitle", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends RecyclerView.f0 {
        private final TextView facilityTypeIcon;
        private final TextView facilityTypeTitle;
        private final ViewGroup parentView;
        final /* synthetic */ f this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(f fVar, ViewGroup viewGroup) {
            super(viewGroup);
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = fVar;
            this.parentView = viewGroup;
            View viewFindViewById = ((RecyclerView.f0) this).itemView.findViewById(j2.facilityTypeIcon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.facilityTypeIcon = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.f0) this).itemView.findViewById(j2.facilityTypeTitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.facilityTypeTitle = (TextView) viewFindViewById2;
        }

        public final void f(FacilityTypeUIModel facilityTypeUIModel) {
            Integer intOrNull;
            Intrinsics.checkNotNullParameter(facilityTypeUIModel, "facilityTypeUIModel");
            this.facilityTypeTitle.setText(facilityTypeUIModel.getCategory().getName());
            TextView textView = this.facilityTypeIcon;
            String icon = facilityTypeUIModel.getCategory().getIcon();
            textView.setText((icon == null || (intOrNull = StringsKt.toIntOrNull(icon, 16)) == null) ? null : String.valueOf((char) intOrNull.intValue()));
        }
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b viewHolder, FacilityTypeUIModel item) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(item, "item");
        viewHolder.f(item);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(l2.facility_type_layout, parent, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return new b(this, (ViewGroup) viewInflate);
    }
}
