package com.disney.wdpro.photopasslib.lal.common.presentation.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import com.disney.wdpro.photopasslib.lal.common.presentation.ui.models.LalEducationalContent;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/photopasslib/lal/common/presentation/ui/adapter/EducationalModalAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/photopasslib/lal/common/presentation/ui/adapter/EducationModalViewHolder;", "", "Lcom/disney/wdpro/photopasslib/lal/common/presentation/ui/models/LalEducationalContent;", "lalEducationalContentList", "<init>", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", ARPlusLensActivity.VIEW_TYPE, "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/photopasslib/lal/common/presentation/ui/adapter/EducationModalViewHolder;", "holder", "position", "", "onBindViewHolder", "(Lcom/disney/wdpro/photopasslib/lal/common/presentation/ui/adapter/EducationModalViewHolder;I)V", "getItemCount", "()I", "Ljava/util/List;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EducationalModalAdapter extends RecyclerView.h<EducationModalViewHolder> {
    public static final int $stable = 8;

    @NotNull
    private List<LalEducationalContent> lalEducationalContentList;

    public EducationalModalAdapter(@NotNull List<LalEducationalContent> list) {
        Intrinsics.checkNotNullParameter(list, "lalEducationalContentList");
        this.lalEducationalContentList = list;
    }

    public int getItemCount() {
        return this.lalEducationalContentList.size();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull EducationModalViewHolder holder, int position) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.lalEducationalContentList.get(position));
    }

    @NotNull
    public EducationModalViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(EducationModalViewHolder.INSTANCE.getLayout(), parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new EducationModalViewHolder(viewInflate);
    }
}
