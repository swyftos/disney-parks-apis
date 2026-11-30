package co.ujet.android.ui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import co.ujet.android.commons.domain.chat.ContentCard;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.modulemanager.common.ui.domain.ContentCardStyle;
import co.ujet.android.ui.R;
import co.ujet.android.ui.adapters.viewholders.ContentCardViewHolder;
import co.ujet.android.ui.style.UjetStyle;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: ContentCardsAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BG\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\u000bH\u0016J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u000bH\u0016J\u0018\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000bH\u0016R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lco/ujet/android/ui/adapters/ContentCardsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lco/ujet/android/ui/adapters/viewholders/ContentCardViewHolder;", "contentCards", "", "Lco/ujet/android/commons/domain/chat/ContentCard;", "ujetStyle", "Lco/ujet/android/ui/style/UjetStyle;", "contentCardStyle", "Lco/ujet/android/modulemanager/common/ui/domain/ContentCardStyle;", "adapterPosition", "", "accessibilityUserRole", "", "accessibilityLinkRole", "callback", "Lco/ujet/android/ui/adapters/viewholders/ContentCardViewHolder$CardClickedCallback;", "(Ljava/util/List;Lco/ujet/android/ui/style/UjetStyle;Lco/ujet/android/modulemanager/common/ui/domain/ContentCardStyle;ILjava/lang/String;Ljava/lang/String;Lco/ujet/android/ui/adapters/viewholders/ContentCardViewHolder$CardClickedCallback;)V", "getItemCount", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "viewType", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ContentCardsAdapter extends RecyclerView.Adapter<ContentCardViewHolder> {
    private final String accessibilityLinkRole;
    private final String accessibilityUserRole;
    private final int adapterPosition;
    private final ContentCardViewHolder.CardClickedCallback callback;
    private final ContentCardStyle contentCardStyle;
    private final List<ContentCard> contentCards;
    private final UjetStyle ujetStyle;

    public ContentCardsAdapter(List<ContentCard> contentCards, UjetStyle ujetStyle, ContentCardStyle contentCardStyle, int i, String accessibilityUserRole, String accessibilityLinkRole, ContentCardViewHolder.CardClickedCallback cardClickedCallback) {
        Intrinsics.checkNotNullParameter(contentCards, "contentCards");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(accessibilityUserRole, "accessibilityUserRole");
        Intrinsics.checkNotNullParameter(accessibilityLinkRole, "accessibilityLinkRole");
        this.contentCards = contentCards;
        this.ujetStyle = ujetStyle;
        this.contentCardStyle = contentCardStyle;
        this.adapterPosition = i;
        this.accessibilityUserRole = accessibilityUserRole;
        this.accessibilityLinkRole = accessibilityLinkRole;
        this.callback = cardClickedCallback;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ContentCardViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.chat_content_card_layout, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context)\n   …rd_layout, parent, false)");
        return new ContentCardViewHolder(viewInflate, this.contentCardStyle, this.ujetStyle, this.adapterPosition);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.contentCards.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ContentCardViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ContentCard contentCard = this.contentCards.get(position);
        Context context = holder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        holder.bind(context, contentCard, this.accessibilityUserRole, this.accessibilityLinkRole, this.callback);
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        View view = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "holder.itemView");
        accessibilityUtil.updateRoleDescription(view, "");
    }
}
