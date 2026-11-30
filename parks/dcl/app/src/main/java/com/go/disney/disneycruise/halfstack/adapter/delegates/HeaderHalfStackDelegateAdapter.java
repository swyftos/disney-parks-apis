package com.go.disney.disneycruise.halfstack.adapter.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.halfstack.adapter.items.HeaderHalfStackItem;
import com.go.disney.disneycruise.util.AccessibilityUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jivesoftware.smack.packet.Bind;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: HeaderHalfStackDelegateAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HeaderHalfStackDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HeaderHalfStackDelegateAdapter$ViewHolder;", "Lcom/go/disney/disneycruise/halfstack/adapter/items/HeaderHalfStackItem;", "<init>", "()V", "onCreateViewHolder", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HeaderHalfStackDelegateAdapter implements DelegateAdapter<ViewHolder, HeaderHalfStackItem> {
    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(parent);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, HeaderHalfStackItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    /* JADX INFO: compiled from: HeaderHalfStackDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HeaderHalfStackDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", Bind.ELEMENT, "", "item", "Lcom/go/disney/disneycruise/halfstack/adapter/items/HeaderHalfStackItem;", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHeaderHalfStackDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeaderHalfStackDelegateAdapter.kt\ncom/go/disney/disneycruise/halfstack/adapter/delegates/HeaderHalfStackDelegateAdapter$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,40:1\n1#2:41\n*E\n"})
    public static final class ViewHolder extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ViewGroup itemView) {
            super(LayoutInflater.from(itemView.getContext()).inflate(R$layout.header_half_stack_item, itemView, false));
            Intrinsics.checkNotNullParameter(itemView, "itemView");
        }

        public final void bind(HeaderHalfStackItem item) {
            TextView textView;
            Intrinsics.checkNotNullParameter(item, "item");
            final View view = this.itemView;
            String titleContentDescription = item.getTitleContentDescription();
            if (titleContentDescription != null && (textView = (TextView) view.findViewById(R$id.header_title)) != null) {
                textView.setContentDescription(titleContentDescription);
            }
            AccessibilityUtils accessibilityUtils = AccessibilityUtils.INSTANCE;
            View viewFindViewById = view.findViewById(R$id.header_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            accessibilityUtils.setAccessibilityFocus(viewFindViewById, 0L, true);
            TextView textView2 = (TextView) view.findViewById(R$id.header_title);
            if (textView2 != null) {
                textView2.post(new Runnable() { // from class: com.go.disney.disneycruise.halfstack.adapter.delegates.HeaderHalfStackDelegateAdapter$ViewHolder$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        HeaderHalfStackDelegateAdapter.ViewHolder.bind$lambda$2$lambda$1(view);
                    }
                });
            }
            TextView textView3 = (TextView) view.findViewById(R$id.header_title);
            if (textView3 != null) {
                textView3.setText(item.getTitle());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$2$lambda$1(View view) {
            TextView textView = (TextView) view.findViewById(R$id.header_title);
            if (textView != null) {
                textView.sendAccessibilityEvent(32768);
            }
        }
    }
}
