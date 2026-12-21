package com.go.disney.disneycruise.common.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.view.CommonLottieView;
import com.go.disney.disneycruise.common.view.LayoutViewHolder;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CommonLottieViewDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0015\u0016B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\rH\u0016J\u001c\u0010\u000e\u001a\u00020\u000f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0016J\r\u0010\u0011\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0012J\r\u0010\u0013\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0012J\r\u0010\u0014\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\b\u0018\u00010\u0002R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonLottieViewDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/CommonLottieViewDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/CommonLottieViewRM;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/common/adapter/CommonLottieViewDA$CloseButtonListener;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/CommonLottieViewDA$CloseButtonListener;)V", "getListener", "()Lcom/go/disney/disneycruise/common/adapter/CommonLottieViewDA$CloseButtonListener;", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "item", "playAnimation", "()Lkotlin/Unit;", "resumeAnimation", "pauseAnimation", "ViewHolder", "CloseButtonListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CommonLottieViewDA implements DelegateAdapter<ViewHolder, CommonLottieViewRM> {
    private ViewHolder holder;
    private final CloseButtonListener listener;

    /* JADX INFO: compiled from: CommonLottieViewDA.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonLottieViewDA$CloseButtonListener;", "", "onCloseButtonClicked", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface CloseButtonListener {
        void onCloseButtonClicked();
    }

    @Inject
    public CommonLottieViewDA(CloseButtonListener closeButtonListener) {
        Intrinsics.checkNotNullParameter(closeButtonListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listener = closeButtonListener;
    }

    public final CloseButtonListener getListener() {
        return this.listener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(ViewHolder holder, CommonLottieViewRM item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_commons_release(item);
        this.holder = holder;
    }

    public final Unit playAnimation() {
        ViewHolder viewHolder = this.holder;
        if (viewHolder == null) {
            return null;
        }
        viewHolder.playAnimation();
        return Unit.INSTANCE;
    }

    public final Unit resumeAnimation() {
        ViewHolder viewHolder = this.holder;
        if (viewHolder == null) {
            return null;
        }
        viewHolder.resumeAnimation();
        return Unit.INSTANCE;
    }

    public final Unit pauseAnimation() {
        ViewHolder viewHolder = this.holder;
        if (viewHolder == null) {
            return null;
        }
        viewHolder.pauseAnimation();
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: CommonLottieViewDA.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0010¢\u0006\u0002\b\fJ\u0006\u0010\r\u001a\u00020\nJ\u0006\u0010\u000e\u001a\u00020\nJ\u0006\u0010\u000f\u001a\u00020\nR\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonLottieViewDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/view/LayoutViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/CommonLottieViewRM;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/CommonLottieViewDA;Landroid/view/ViewGroup;)V", "commonLottieView", "Lcom/go/disney/disneycruise/common/view/CommonLottieView;", "bind", "", "item", "bind$dcl_commons_release", "playAnimation", "resumeAnimation", "pauseAnimation", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nCommonLottieViewDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonLottieViewDA.kt\ncom/go/disney/disneycruise/common/adapter/CommonLottieViewDA$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1#2:80\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<CommonLottieViewRM> {
        private CommonLottieView commonLottieView;
        final /* synthetic */ CommonLottieViewDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(CommonLottieViewDA commonLottieViewDA, ViewGroup viewGroup) {
            super(viewGroup, R$layout.layout_common_lottie_view);
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = commonLottieViewDA;
        }

        public void bind$dcl_commons_release(CommonLottieViewRM item) {
            Intrinsics.checkNotNullParameter(item, "item");
            CommonLottieView commonLottieView = (CommonLottieView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.commonLottieView);
            this.commonLottieView = commonLottieView;
            if (commonLottieView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commonLottieView");
                commonLottieView = null;
            }
            final CommonLottieViewDA commonLottieViewDA = this.this$0;
            Integer numValueOf = Integer.valueOf(item.getPlaceholder());
            Integer num = numValueOf.intValue() > 0 ? numValueOf : null;
            if (num != null) {
                commonLottieView.setPlaceholderImage(num.intValue());
            }
            String path = item.getPath();
            if (path != null) {
                commonLottieView.setLottieFile(path);
            }
            String url = item.getUrl();
            if (url != null) {
                commonLottieView.setLottieUrl(url);
            }
            String contentDescription = item.getContentDescription();
            if (contentDescription != null) {
                commonLottieView.setContentDescription(contentDescription);
            }
            commonLottieView.setOnCloseButtonListener(new Function0() { // from class: com.go.disney.disneycruise.common.adapter.CommonLottieViewDA$ViewHolder$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return CommonLottieViewDA.ViewHolder.bind$lambda$7$lambda$5(commonLottieViewDA);
                }
            });
            if (item.getWithCloseButton()) {
                commonLottieView.showCloseButton(0);
            }
            Integer bottomMargin = item.getBottomMargin();
            if (bottomMargin != null) {
                commonLottieView.setBottomMargin(bottomMargin.intValue());
            }
            playAnimation();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$7$lambda$5(CommonLottieViewDA commonLottieViewDA) {
            commonLottieViewDA.getListener().onCloseButtonClicked();
            return Unit.INSTANCE;
        }

        public final void playAnimation() {
            CommonLottieView commonLottieView = this.commonLottieView;
            if (commonLottieView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commonLottieView");
                commonLottieView = null;
            }
            commonLottieView.playAnimation();
        }

        public final void resumeAnimation() {
            CommonLottieView commonLottieView = this.commonLottieView;
            if (commonLottieView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commonLottieView");
                commonLottieView = null;
            }
            commonLottieView.resumeAnimation();
        }

        public final void pauseAnimation() {
            CommonLottieView commonLottieView = this.commonLottieView;
            if (commonLottieView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commonLottieView");
                commonLottieView = null;
            }
            commonLottieView.pauseAnimation();
        }
    }
}
