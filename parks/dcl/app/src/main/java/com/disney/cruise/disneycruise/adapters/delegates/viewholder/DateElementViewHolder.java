package com.disney.cruise.disneycruise.adapters.delegates.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.go.disney.disneycruise.common.view.CommonDateElementView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.Bind;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: DateElementViewHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/delegates/viewholder/DateElementViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "dateElement", "Lcom/go/disney/disneycruise/common/view/CommonDateElementView;", Bind.ELEMENT, "", "date", "", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DateElementViewHolder extends RecyclerView.ViewHolder {
    private final CommonDateElementView dateElement;

    public DateElementViewHolder(ViewGroup viewGroup) {
        super(LayoutInflater.from(viewGroup != null ? viewGroup.getContext() : null).inflate(R$layout.date_element_layout, viewGroup, false));
        View viewFindViewById = this.itemView.findViewById(R$id.dateElement);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.dateElement = (CommonDateElementView) viewFindViewById;
    }

    public final void bind(String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.dateElement.setDate(date);
    }
}
