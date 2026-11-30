package com.disney.wdpro.support.ftue.step_by_step;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.flex.s;
import com.disney.wdpro.support.ftue.d0;
import h80.e;
import h80.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0018B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u00020\u00132\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/support/ftue/step_by_step/a;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/support/ftue/step_by_step/a$a;", "", "Lcom/disney/wdpro/support/ftue/step_by_step/c;", "list", "", "itemLayoutId", "<init>", "(Ljava/util/List;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "c0", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/support/ftue/step_by_step/a$a;", "getItemCount", "()I", "holder", "position", "", "b0", "(Lcom/disney/wdpro/support/ftue/step_by_step/a$a;I)V", "Ljava/util/List;", "I", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends RecyclerView.h<C0013a> {
    public static final int $stable = 8;
    private final int itemLayoutId;

    @NotNull
    private final List<StepByStepItemModel> list;

    /* JADX INFO: renamed from: com.disney.wdpro.support.ftue.step_by_step.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/ftue/step_by_step/a$a;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/support/ftue/step_by_step/a;Landroid/view/View;)V", "Landroid/widget/ImageView;", "image", "Landroid/widget/ImageView;", "c", "()Landroid/widget/ImageView;", "setImage", "(Landroid/widget/ImageView;)V", "Landroid/widget/TextView;", "description", "Landroid/widget/TextView;", "getDescription", "()Landroid/widget/TextView;", "setDescription", "(Landroid/widget/TextView;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class C0013a extends RecyclerView.g0 {

        @NotNull
        private TextView description;

        @NotNull
        private ImageView image;
        final /* synthetic */ a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0013a(@NotNull a aVar, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = aVar;
            View viewFindViewById = view.findViewById(g.image);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.image = (ImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(g.description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.description = (TextView) viewFindViewById2;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final ImageView getImage() {
            return this.image;
        }

        @NotNull
        public final TextView getDescription() {
            return this.description;
        }
    }

    public a(@NotNull List<StepByStepItemModel> list, int i) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.list = list;
        this.itemLayoutId = i;
    }

    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull C0013a holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        StepByStepItemModel stepByStepItemModel = this.list.get(position);
        String imageRef = stepByStepItemModel.getImageDefinition().getImageRef();
        if (imageRef != null) {
            Context context = holder.getImage().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            s.k(context, imageRef, holder.getImage(), Integer.valueOf(e.card_placeholder), null, false, null, 112, null);
        }
        this.list.get(position);
        d0.f(holder.getDescription(), stepByStepItemModel.getTitle());
    }

    @NotNull
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public C0013a onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(this.itemLayoutId, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new C0013a(this, viewInflate);
    }

    public int getItemCount() {
        return this.list.size();
    }
}
