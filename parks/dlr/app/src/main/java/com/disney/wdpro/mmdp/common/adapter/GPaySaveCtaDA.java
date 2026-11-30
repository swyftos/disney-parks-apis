package com.disney.wdpro.mmdp.common.adapter;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.f;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ext.ViewExtensionsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u000f\u000e\u0010B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/mmdp/common/adapter/GPaySaveCtaDA;", "Lcom/disney/wdpro/commons/adapter/f;", "Lcom/disney/wdpro/mmdp/common/adapter/GPaySaveCtaDA$Model;", "Lcom/disney/wdpro/mmdp/common/adapter/GPaySaveCtaDA$ActionListener;", "actionListener", "<init>", "(Lcom/disney/wdpro/mmdp/common/adapter/GPaySaveCtaDA$ActionListener;)V", "Lcom/disney/wdpro/commons/adapter/f$a;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/commons/adapter/f$a;Lcom/disney/wdpro/mmdp/common/adapter/GPaySaveCtaDA$Model;)V", "Lcom/disney/wdpro/mmdp/common/adapter/GPaySaveCtaDA$ActionListener;", "Companion", "Model", "ActionListener", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class GPaySaveCtaDA extends f<Model> {
    public static final int VIEW_TYPE = 303;

    @NotNull
    private final ActionListener actionListener;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mmdp/common/adapter/GPaySaveCtaDA$ActionListener;", "", "onClickSaveCta", "", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface ActionListener {
        void onClickSaveCta();
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001H\u0016J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001H\u0016J\b\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/mmdp/common/adapter/GPaySaveCtaDA$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "()V", "compareContentTo", "", "other", "isTheSameAs", "getViewType", "", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Model implements MADiffUtilAdapterItem {
        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof Model;
        }

        public int getViewType() {
            return 303;
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof Model;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public GPaySaveCtaDA(@NotNull ActionListener actionListener) {
        super(R.layout.mmdp_item_googlepay_button);
        Intrinsics.checkNotNullParameter(actionListener, "actionListener");
        this.actionListener = actionListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0$0(GPaySaveCtaDA gPaySaveCtaDA) {
        gPaySaveCtaDA.actionListener.onClickSaveCta();
        return Unit.INSTANCE;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super/*com.disney.wdpro.commons.adapter.c*/.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolder(@NotNull f.a holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        View view = ((RecyclerView.g0) holder).itemView;
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.googlePayButton);
        relativeLayout.setContentDescription(view.getContext().getString(R.string.gpay_save_to_phone));
        Intrinsics.checkNotNull(relativeLayout);
        ViewExtensionsKt.setOnDebouncedClickListener$default(relativeLayout, 0, new Function0() { // from class: com.disney.wdpro.mmdp.common.adapter.a
            public final Object invoke() {
                return GPaySaveCtaDA.onBindViewHolder$lambda$0$0(this.a);
            }
        }, 1, null);
    }
}
