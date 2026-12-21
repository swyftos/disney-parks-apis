package com.go.disney.disneycruise.common.adapter;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.R;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MusterMoreInfoDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/MusterMoreInfoDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/MusterMoreInfoDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/MusterMoreInfoRM;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class MusterMoreInfoDA implements DelegateAdapter<ViewHolder, MusterMoreInfoRM> {
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.muster_drill_more_info_view_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    public void onBindViewHolder(ViewHolder holder, MusterMoreInfoRM item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    /* JADX INFO: compiled from: MusterMoreInfoDA.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u001c\u0010\u0016\u001a\n \u0011*\u0004\u0018\u00010\u00150\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/MusterMoreInfoDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/MusterMoreInfoDA;Landroid/view/View;)V", "Lcom/go/disney/disneycruise/common/adapter/MusterMoreInfoRM;", "item", "", "bind", "(Lcom/go/disney/disneycruise/common/adapter/MusterMoreInfoRM;)V", "Landroid/widget/LinearLayout$LayoutParams;", "params", "Landroid/widget/LinearLayout$LayoutParams;", "getParams", "()Landroid/widget/LinearLayout$LayoutParams;", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "tvTitle", "Landroid/widget/TextView;", "tvSubtitle", "Landroid/widget/LinearLayout;", "layoutDescription", "Landroid/widget/LinearLayout;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nMusterMoreInfoDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MusterMoreInfoDA.kt\ncom/go/disney/disneycruise/common/adapter/MusterMoreInfoDA$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,76:1\n1#2:77\n1863#3,2:78\n*S KotlinDebug\n*F\n+ 1 MusterMoreInfoDA.kt\ncom/go/disney/disneycruise/common/adapter/MusterMoreInfoDA$ViewHolder\n*L\n55#1:78,2\n*E\n"})
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final LinearLayout layoutDescription;
        private final LinearLayout.LayoutParams params;
        final /* synthetic */ MusterMoreInfoDA this$0;
        private final TextView tvSubtitle;
        private final TextView tvTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(MusterMoreInfoDA musterMoreInfoDA, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = musterMoreInfoDA;
            this.params = new LinearLayout.LayoutParams(-1, -2);
            this.tvTitle = (TextView) view.findViewById(R$id.tvTitle);
            this.tvSubtitle = (TextView) view.findViewById(R$id.tvSubtitle);
            this.layoutDescription = (LinearLayout) view.findViewById(R$id.layoutDescription);
        }

        public final void bind(MusterMoreInfoRM item) {
            LinearLayout linearLayout;
            TextView textView;
            TextView textView2;
            Intrinsics.checkNotNullParameter(item, "item");
            TextView textView3 = this.tvTitle;
            textView3.setText(item.getTitle());
            Resources resources = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources();
            int i = R$string.accessibility_label_comma_separate_heading;
            CharSequence accessibilityTitle = item.getAccessibilityTitle();
            if (accessibilityTitle == null) {
                accessibilityTitle = textView3.getText();
            }
            textView3.setContentDescription(resources.getString(i, accessibilityTitle));
            TextView textView4 = this.tvSubtitle;
            textView4.setText(item.getSubtitle());
            String accessibilitySubtitle = item.getAccessibilitySubtitle();
            if (accessibilitySubtitle != null) {
                textView4.setContentDescription(accessibilitySubtitle);
            }
            this.layoutDescription.removeAllViews();
            this.params.topMargin = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getDimensionPixelSize(R.dimen.margin_normal);
            LinearLayout.LayoutParams layoutParams = this.params;
            layoutParams.leftMargin = layoutParams.topMargin;
            List<MusterMoreInfoRM.Description> descriptions = item.getDescriptions();
            if (descriptions != null) {
                int i2 = 1;
                for (MusterMoreInfoRM.Description description : descriptions) {
                    View viewInflate = LayoutInflater.from(((RecyclerView.ViewHolder) this).itemView.getContext()).inflate(R$layout.muster_drill_description_item, (ViewGroup) null);
                    if (viewInflate != null && (textView2 = (TextView) viewInflate.findViewById(R$id.tvNumber)) != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(i2);
                        sb.append('.');
                        textView2.setText(sb.toString());
                    }
                    if (viewInflate != null && (textView = (TextView) viewInflate.findViewById(R$id.tvText)) != null) {
                        textView.setText(description.getText());
                    }
                    if (viewInflate != null && (linearLayout = (LinearLayout) viewInflate.findViewById(R$id.musterDrillDescriptionLayout)) != null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(i2);
                        sb2.append(". ");
                        String accessibilityText = description.getAccessibilityText();
                        if (accessibilityText == null) {
                            accessibilityText = description.getText();
                        }
                        sb2.append(accessibilityText);
                        linearLayout.setContentDescription(sb2.toString());
                    }
                    this.layoutDescription.addView(viewInflate, this.params);
                    i2++;
                }
            }
            TextView textView5 = this.tvTitle;
            String title = item.getTitle();
            int i3 = 8;
            textView5.setVisibility((title == null || StringsKt.isBlank(title)) ? 8 : 0);
            TextView textView6 = this.tvSubtitle;
            String subtitle = item.getSubtitle();
            textView6.setVisibility((subtitle == null || StringsKt.isBlank(subtitle)) ? 8 : 0);
            LinearLayout linearLayout2 = this.layoutDescription;
            List<MusterMoreInfoRM.Description> descriptions2 = item.getDescriptions();
            if (descriptions2 != null && !descriptions2.isEmpty()) {
                i3 = 0;
            }
            linearLayout2.setVisibility(i3);
        }
    }
}
