package com.go.disney.disneycruise.common.adapter;

import android.content.res.Resources;
import android.graphics.Color;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.util.IconUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterDrillTitleStatusDescriptionDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/MusterDrillTitleStatusDescriptionDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/MusterDrillTitleStatusDescriptionDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/MusterDrillTitleStatusDescriptionRM;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class MusterDrillTitleStatusDescriptionDA implements DelegateAdapter<ViewHolder, MusterDrillTitleStatusDescriptionRM> {
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.muster_drill_title_status_description_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    public void onBindViewHolder(ViewHolder holder, MusterDrillTitleStatusDescriptionRM item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    /* JADX INFO: compiled from: MusterDrillTitleStatusDescriptionDA.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0018\u0010\n\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0018\u0010\u000b\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0018\u0010\f\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0018\u0010\r\u001a\n \b*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/MusterDrillTitleStatusDescriptionDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/MusterDrillTitleStatusDescriptionDA;Landroid/view/View;)V", "tvTitle", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "Landroid/widget/TextView;", "tvIconStatus", "tvDescription", "tvStatus", "layoutStatus", "Landroid/widget/LinearLayout;", "Landroid/widget/LinearLayout;", "bind", "", "item", "Lcom/go/disney/disneycruise/common/adapter/MusterDrillTitleStatusDescriptionRM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final LinearLayout layoutStatus;
        final /* synthetic */ MusterDrillTitleStatusDescriptionDA this$0;
        private final TextView tvDescription;
        private final TextView tvIconStatus;
        private final TextView tvStatus;
        private final TextView tvTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(MusterDrillTitleStatusDescriptionDA musterDrillTitleStatusDescriptionDA, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = musterDrillTitleStatusDescriptionDA;
            this.tvTitle = (TextView) view.findViewById(R$id.tvTitle);
            this.tvIconStatus = (TextView) view.findViewById(R$id.tvIconStatus);
            this.tvDescription = (TextView) view.findViewById(R$id.tvDescription);
            this.tvStatus = (TextView) view.findViewById(R$id.tvStatus);
            this.layoutStatus = (LinearLayout) view.findViewById(R$id.layoutStatus);
        }

        public final void bind(MusterDrillTitleStatusDescriptionRM item) {
            Intrinsics.checkNotNullParameter(item, "item");
            TextView textView = this.tvTitle;
            textView.setText(item.getTitle());
            Resources resources = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources();
            int i = R$string.accessibility_label_comma_separate_heading;
            CharSequence accessibilityTitle = item.getAccessibilityTitle();
            if (accessibilityTitle == null) {
                accessibilityTitle = textView.getText();
            }
            textView.setContentDescription(resources.getString(i, accessibilityTitle));
            String statusIcon = item.getStatusIcon();
            this.tvIconStatus.setText(Html.fromHtml(IconUtils.INSTANCE.hexToLong("0x" + statusIcon)));
            try {
                this.tvIconStatus.setTextColor(Color.parseColor(item.getStatusIconColor()));
            } catch (Exception e) {
                this.tvIconStatus.setTextColor(-7829368);
                e.printStackTrace();
            }
            this.tvStatus.setText(item.getStatusText());
            LinearLayout linearLayout = this.layoutStatus;
            String accessibilityStatus = item.getAccessibilityStatus();
            if (accessibilityStatus == null) {
                accessibilityStatus = item.getStatusText();
            }
            linearLayout.setContentDescription(accessibilityStatus);
            this.tvDescription.setText(item.getDescription());
            TextView textView2 = this.tvDescription;
            textView2.setText(item.getDescription());
            String accessibilityDescription = item.getAccessibilityDescription();
            if (accessibilityDescription == null) {
                accessibilityDescription = item.getDescription();
            }
            textView2.setContentDescription(accessibilityDescription);
        }
    }
}
