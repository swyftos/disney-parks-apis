package com.go.disney.disneycruise.common.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.common.view.CommonPleaseNoteView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.Bind;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: CommonPleaseNoteDA.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0014\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001e\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonPleaseNoteDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/CommonPleaseNoteDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/CommonPleaseNoteRM;", "<init>", "()V", "onCreateViewHolder", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "commonPleaseNoteRM", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CommonPleaseNoteDA implements DelegateAdapter<ViewHolder, CommonPleaseNoteRM> {
    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.layout_common_please_note, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(this, viewInflate);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, CommonPleaseNoteRM commonPleaseNoteRM) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(commonPleaseNoteRM);
    }

    /* JADX INFO: compiled from: CommonPleaseNoteDA.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonPleaseNoteDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/CommonPleaseNoteDA;Landroid/view/View;)V", Bind.ELEMENT, "", "commonPleaseNoteRM", "Lcom/go/disney/disneycruise/common/adapter/CommonPleaseNoteRM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ CommonPleaseNoteDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(CommonPleaseNoteDA commonPleaseNoteDA, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = commonPleaseNoteDA;
        }

        public final void bind(final CommonPleaseNoteRM commonPleaseNoteRM) {
            if (this.itemView instanceof CommonPleaseNoteView) {
                if ((commonPleaseNoteRM != null ? commonPleaseNoteRM.getCommonPleaseNoteViewState() : null) != null) {
                    View view = this.itemView;
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.CommonPleaseNoteView");
                    ((CommonPleaseNoteView) view).render(commonPleaseNoteRM.getCommonPleaseNoteViewState());
                    ViewCompat.setAccessibilityDelegate(this.itemView.findViewById(R$id.title_textView), new AccessibilityDelegateCompat() { // from class: com.go.disney.disneycruise.common.adapter.CommonPleaseNoteDA$ViewHolder$bind$1
                        @Override // androidx.core.view.AccessibilityDelegateCompat
                        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                            Intrinsics.checkNotNullParameter(host, "host");
                            Intrinsics.checkNotNullParameter(info, "info");
                            super.onInitializeAccessibilityNodeInfo(host, info);
                            info.setRoleDescription(commonPleaseNoteRM.getMarkTitleAsHeadingForAccessibility() ? this.itemView.getResources().getString(R$string.accessibility_label_heading) : null);
                        }
                    });
                }
            }
        }
    }
}
