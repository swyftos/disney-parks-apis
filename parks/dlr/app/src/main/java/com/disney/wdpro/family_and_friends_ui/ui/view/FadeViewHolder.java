package com.disney.wdpro.family_and_friends_ui.ui.view;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/FadeViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "", "shouldFade", "", "changeFade", "(Z)V", "fadeView", "Landroid/view/View;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class FadeViewHolder extends RecyclerView.g0 {

    @Nullable
    private final View fadeView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FadeViewHolder(@NotNull View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        View viewFindViewById = view.findViewById(R.id.fade_view);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.view.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    FadeViewHolder.fadeView$lambda$0$0(view2);
                }
            });
        } else {
            viewFindViewById = null;
        }
        this.fadeView = viewFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fadeView$lambda$0$0(View view) {
    }

    public final void changeFade(boolean shouldFade) {
        View view = this.fadeView;
        if (view != null) {
            view.setVisibility(shouldFade ? 0 : 8);
        }
    }
}
