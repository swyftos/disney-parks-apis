package com.disney.wdpro.support.ftue.step_by_step;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.disney.wdpro.support.R$drawable;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.ftue.ViewUtilKt;
import com.disney.wdpro.support.util.ImageUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smackx.message_markup.element.ListElement;

/* JADX INFO: compiled from: StepByStepAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0012B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0007H\u0016J\u001c\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0007H\u0016J\u001c\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/support/ftue/step_by_step/StepByStepAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/disney/wdpro/support/ftue/step_by_step/StepByStepAdapter$StepByStepItemViewHolder;", ListElement.ELEMENT, "", "Lcom/disney/wdpro/support/ftue/step_by_step/StepByStepItemModel;", "itemLayoutId", "", "(Ljava/util/List;I)V", "getItemCount", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "viewType", "StepByStepItemViewHolder", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class StepByStepAdapter extends RecyclerView.Adapter<StepByStepItemViewHolder> {
    private final int itemLayoutId;
    private final List<StepByStepItemModel> list;

    public StepByStepAdapter(List<StepByStepItemModel> list, int i) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.list = list;
        this.itemLayoutId = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public StepByStepItemViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(this.itemLayoutId, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.getContext()…mLayoutId, parent, false)");
        return new StepByStepItemViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(StepByStepItemViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        StepByStepItemModel stepByStepItemModel = this.list.get(position);
        String imageRef = stepByStepItemModel.getImageDefinition().getImageRef();
        if (imageRef != null) {
            Context context = holder.getImage().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "holder.image.context");
            ImageUtils.loadImage$default(context, imageRef, holder.getImage(), Integer.valueOf(R$drawable.card_placeholder), (Drawable) null, false, (Bitmap) null, 112, (Object) null);
        }
        this.list.get(position);
        ViewUtilKt.setTextView(holder.getDescription(), stepByStepItemModel.getTitle());
    }

    /* JADX INFO: compiled from: StepByStepAdapter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/ftue/step_by_step/StepByStepAdapter$StepByStepItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/support/ftue/step_by_step/StepByStepAdapter;Landroid/view/View;)V", "Landroid/widget/ImageView;", MessagingConstants.ContentCard.UIKeys.IMAGE, "Landroid/widget/ImageView;", "getImage", "()Landroid/widget/ImageView;", "setImage", "(Landroid/widget/ImageView;)V", "Landroid/widget/TextView;", "description", "Landroid/widget/TextView;", "getDescription", "()Landroid/widget/TextView;", "setDescription", "(Landroid/widget/TextView;)V", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class StepByStepItemViewHolder extends RecyclerView.ViewHolder {
        private TextView description;
        private ImageView image;
        final /* synthetic */ StepByStepAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StepByStepItemViewHolder(StepByStepAdapter stepByStepAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = stepByStepAdapter;
            View viewFindViewById = itemView.findViewById(R$id.image);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.image)");
            this.image = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.description)");
            this.description = (TextView) viewFindViewById2;
        }

        public final ImageView getImage() {
            return this.image;
        }

        public final TextView getDescription() {
            return this.description;
        }
    }
}
