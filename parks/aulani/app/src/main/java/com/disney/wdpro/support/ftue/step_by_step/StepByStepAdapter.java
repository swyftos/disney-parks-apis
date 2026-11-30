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
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.ftue.ViewUtilKt;
import com.disney.wdpro.support.util.ImageUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StepByStepAdapter.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0012B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0007H\u0016J\u001c\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0007H\u0016J\u001c\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/support/ftue/step_by_step/StepByStepAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/disney/wdpro/support/ftue/step_by_step/StepByStepAdapter$StepByStepItemViewHolder;", "list", "", "Lcom/disney/wdpro/support/ftue/step_by_step/StepByStepItemModel;", "itemLayoutId", "", "(Ljava/util/List;I)V", "getItemCount", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "StepByStepItemViewHolder", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class StepByStepAdapter extends RecyclerView.Adapter<StepByStepItemViewHolder> {
    private final int itemLayoutId;
    private final List<StepByStepItemModel> list;

    public StepByStepAdapter(List<StepByStepItemModel> list, int i) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.list = list;
        this.itemLayoutId = i;
    }

    public StepByStepItemViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(this.itemLayoutId, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.getContext()…mLayoutId, parent, false)");
        return new StepByStepItemViewHolder(this, viewInflate);
    }

    public int getItemCount() {
        return this.list.size();
    }

    public void onBindViewHolder(StepByStepItemViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        StepByStepItemModel stepByStepItemModel = this.list.get(position);
        String imageRef = stepByStepItemModel.getImageDefinition().getImageRef();
        if (imageRef != null) {
            Context context = holder.getImage().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "holder.image.context");
            ImageUtils.loadImage$default(context, imageRef, holder.getImage(), Integer.valueOf(R.drawable.card_placeholder), (Drawable) null, false, (Bitmap) null, 112, (Object) null);
        }
        this.list.get(position);
        ViewUtilKt.setTextView(holder.getDescription(), stepByStepItemModel.getTitle());
    }

    /* JADX INFO: compiled from: StepByStepAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/support/ftue/step_by_step/StepByStepAdapter$StepByStepItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/disney/wdpro/support/ftue/step_by_step/StepByStepAdapter;Landroid/view/View;)V", "description", "Landroid/widget/TextView;", "getDescription", "()Landroid/widget/TextView;", "setDescription", "(Landroid/widget/TextView;)V", "image", "Landroid/widget/ImageView;", "getImage", "()Landroid/widget/ImageView;", "setImage", "(Landroid/widget/ImageView;)V", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class StepByStepItemViewHolder extends RecyclerView.ViewHolder {
        private TextView description;
        private ImageView image;
        final /* synthetic */ StepByStepAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StepByStepItemViewHolder(StepByStepAdapter stepByStepAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = stepByStepAdapter;
            View viewFindViewById = view.findViewById(R.id.image);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.image)");
            this.image = (ImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.description)");
            this.description = (TextView) viewFindViewById2;
        }

        public final ImageView getImage() {
            return this.image;
        }

        public final void setImage(ImageView imageView) {
            Intrinsics.checkNotNullParameter(imageView, "<set-?>");
            this.image = imageView;
        }

        public final TextView getDescription() {
            return this.description;
        }

        public final void setDescription(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.description = textView;
        }
    }
}
