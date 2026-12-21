package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.FeaturedListItemCtaDA;
import com.go.disney.disneycruise.common.adapter.FeaturedListItemCtaRM;
import com.go.disney.disneycruise.common.adapter.FeaturedListItemCtaSectionDA;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeaturedListItemCtaSection.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/common/view/FeaturedListItemCtaSection;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "", "init", "(Landroid/util/AttributeSet;I)V", "", "Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaRM;", "featuredCtaItem", "setItemList", "(Ljava/util/List;)V", "Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaDA$ActionsListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setActionListener", "(Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaDA$ActionsListener;)V", "Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaSectionDA;", "featuredListItemCtaSectionDA", "Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaSectionDA;", "getFeaturedListItemCtaSectionDA", "()Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaSectionDA;", "setFeaturedListItemCtaSectionDA", "(Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaSectionDA;)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class FeaturedListItemCtaSection extends ConstraintLayout {
    private FeaturedListItemCtaSectionDA featuredListItemCtaSectionDA;

    public final FeaturedListItemCtaSectionDA getFeaturedListItemCtaSectionDA() {
        return this.featuredListItemCtaSectionDA;
    }

    public final void setFeaturedListItemCtaSectionDA(FeaturedListItemCtaSectionDA featuredListItemCtaSectionDA) {
        this.featuredListItemCtaSectionDA = featuredListItemCtaSectionDA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeaturedListItemCtaSection(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        init(attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void init(AttributeSet attrs, int defStyle) {
        this.featuredListItemCtaSectionDA = new FeaturedListItemCtaSectionDA();
        LayoutInflater.from(getContext()).inflate(R$layout.view_common_featured_list, (ViewGroup) this, true);
        findViewById(R$id.featuredListItemSectionRecyclerView).setLayoutManager(new GridLayoutManager(getContext(), 2));
        findViewById(R$id.featuredListItemSectionRecyclerView).setAdapter(this.featuredListItemCtaSectionDA);
    }

    public void setItemList(List<FeaturedListItemCtaRM> featuredCtaItem) {
        Intrinsics.checkNotNullParameter(featuredCtaItem, "featuredCtaItem");
        FeaturedListItemCtaSectionDA featuredListItemCtaSectionDA = this.featuredListItemCtaSectionDA;
        if (featuredListItemCtaSectionDA != null) {
            featuredListItemCtaSectionDA.setItems(featuredCtaItem);
        }
    }

    public void setActionListener(FeaturedListItemCtaDA.ActionsListener listener) {
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        FeaturedListItemCtaSectionDA featuredListItemCtaSectionDA = this.featuredListItemCtaSectionDA;
        if (featuredListItemCtaSectionDA != null) {
            featuredListItemCtaSectionDA.setActionLister(listener);
        }
    }
}
