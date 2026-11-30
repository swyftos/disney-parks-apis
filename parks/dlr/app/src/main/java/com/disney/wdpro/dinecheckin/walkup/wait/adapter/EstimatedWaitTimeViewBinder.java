package com.disney.wdpro.dinecheckin.walkup.wait.adapter;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.monitor.AnimationExtKt;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.dine.adapter.da.CacheViewHolder;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredViewBinder;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0019\u001aB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J&\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016J\u0018\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0002H\u0002J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u001a\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/EstimatedWaitTimeViewBinder;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/WiredViewBinder;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/EstimatedWaitTimeViewBinder$Model;", "copyProvider", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "<init>", "(Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;)V", "getCopyProvider", "()Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "bind", "", "viewHolder", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/CacheViewHolder;", "recyclerModel", "bindPayload", "payload", "", "", "showWaitTime", "model", "hideWaitTime", "showMaxWarning", "maxWaitTimeText", "", "hideMaxWarning", "Model", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EstimatedWaitTimeViewBinder extends WiredViewBinder<Model> {
    public static final int VIEW_TYPE = 1501;

    @NotNull
    private final DineCheckInCopyProvider copyProvider;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Model.State.values().length];
            try {
                iArr[Model.State.Display.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Model.State.ExceededWaitTime.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Model.State.Error.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public EstimatedWaitTimeViewBinder(@NotNull DineCheckInCopyProvider dineCheckInCopyProvider) {
        super(R.layout.dine_check_in_estimated_wait_time_da_layout);
        Intrinsics.checkNotNullParameter(dineCheckInCopyProvider, "copyProvider");
        this.copyProvider = dineCheckInCopyProvider;
    }

    private final void hideMaxWarning(CacheViewHolder viewHolder) {
        View viewFindCachedViewById = viewHolder.findCachedViewById(R.id.waitTimeMaxAlertTexView);
        if (viewFindCachedViewById != null) {
            View viewFindCachedViewById2 = viewHolder.findCachedViewById(R.id.waitTimeViewGroup);
            Intrinsics.checkNotNull(viewFindCachedViewById2, "null cannot be cast to non-null type android.view.View");
            AnimationExtKt.crossFade$default(viewFindCachedViewById, viewFindCachedViewById2, 0L, CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, 6, null);
        }
    }

    private final void hideWaitTime(CacheViewHolder viewHolder) {
        View viewFindCachedViewById = viewHolder.findCachedViewById(R.id.waitTimeViewGroup);
        if (viewFindCachedViewById != null) {
            View viewFindCachedViewById2 = viewHolder.findCachedViewById(R.id.waitTimeMaxAlertTexView);
            Intrinsics.checkNotNull(viewFindCachedViewById2, "null cannot be cast to non-null type android.view.View");
            AnimationExtKt.crossFade$default(viewFindCachedViewById, viewFindCachedViewById2, 0L, CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, 6, null);
        }
    }

    private final void showMaxWarning(CacheViewHolder viewHolder, String maxWaitTimeText) {
        hideWaitTime(viewHolder);
        TextView textView = (TextView) viewHolder.findCachedViewById(R.id.waitTimeMaxAlertTexView);
        if (textView != null) {
            textView.setText(maxWaitTimeText);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(this.copyProvider.getAccessibilityFormatAlert(), Arrays.copyOf(new Object[]{maxWaitTimeText}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setContentDescription(str);
        }
    }

    private final void showWaitTime(final CacheViewHolder viewHolder, Model model) {
        Integer intOrNull;
        Integer intOrNull2;
        hideMaxWarning(viewHolder);
        String newWaitTime = model.getNewWaitTime();
        if (newWaitTime == null || newWaitTime.length() == 0) {
            View viewFindCachedViewById = viewHolder.findCachedViewById(R.id.waitTimeViewGroup);
            if (viewFindCachedViewById != null) {
                ViewExtKt.setAsGone(viewFindCachedViewById);
                return;
            }
            return;
        }
        String oldWaitTime = model.getOldWaitTime();
        if (oldWaitTime != null && oldWaitTime.length() != 0) {
            String newWaitTime2 = model.getNewWaitTime();
            if ((newWaitTime2 != null ? StringsKt.toIntOrNull(newWaitTime2) : null) != null) {
                View viewFindCachedViewById2 = viewHolder.findCachedViewById(R.id.waitTimeViewGroup);
                if (viewFindCachedViewById2 != null) {
                    ViewExtKt.setAsVisible(viewFindCachedViewById2);
                }
                TextView textView = (TextView) viewHolder.findCachedViewById(R.id.minutesTextView);
                if (textView != null) {
                    textView.setText(model.getEstimatedWaitTimeUnit());
                }
                final ValueAnimator valueAnimator = new ValueAnimator();
                valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
                valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.dinecheckin.walkup.wait.adapter.b
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        EstimatedWaitTimeViewBinder.showWaitTime$lambda$0$0(viewHolder, valueAnimator, valueAnimator2);
                    }
                });
                valueAnimator.setDuration(1000L);
                String oldWaitTime2 = model.getOldWaitTime();
                int iIntValue = 0;
                int iIntValue2 = (oldWaitTime2 == null || (intOrNull2 = StringsKt.toIntOrNull(oldWaitTime2)) == null) ? 0 : intOrNull2.intValue();
                String newWaitTime3 = model.getNewWaitTime();
                if (newWaitTime3 != null && (intOrNull = StringsKt.toIntOrNull(newWaitTime3)) != null) {
                    iIntValue = intOrNull.intValue();
                }
                valueAnimator.setIntValues(iIntValue2, iIntValue);
                valueAnimator.start();
                return;
            }
        }
        View viewFindCachedViewById3 = viewHolder.findCachedViewById(R.id.waitTimeViewGroup);
        if (viewFindCachedViewById3 != null) {
            ViewExtKt.setAsVisible(viewFindCachedViewById3);
        }
        TextView textView2 = (TextView) viewHolder.findCachedViewById(R.id.waitTimeTextView);
        if (textView2 != null) {
            textView2.setText(model.getNewWaitTime());
        }
        TextView textView3 = (TextView) viewHolder.findCachedViewById(R.id.minutesTextView);
        if (textView3 != null) {
            textView3.setText(model.getEstimatedWaitTimeUnit());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showWaitTime$lambda$0$0(CacheViewHolder cacheViewHolder, ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
        Intrinsics.checkNotNullParameter(valueAnimator2, "it");
        TextView textView = (TextView) cacheViewHolder.findCachedViewById(R.id.waitTimeTextView);
        if (textView != null) {
            textView.setText(valueAnimator.getAnimatedValue().toString());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.dinecheckin.dine.adapter.da.WiredViewBinder
    public /* bridge */ /* synthetic */ void bindPayload(CacheViewHolder cacheViewHolder, g gVar, List list) throws NoWhenBranchMatchedException {
        bindPayload(cacheViewHolder, (Model) gVar, (List<Object>) list);
    }

    @NotNull
    public final DineCheckInCopyProvider getCopyProvider() {
        return this.copyProvider;
    }

    @Override // com.disney.wdpro.dinecheckin.dine.adapter.da.WiredViewBinder
    public void bind(@NotNull CacheViewHolder viewHolder, @NotNull Model recyclerModel) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        super.bind(viewHolder, recyclerModel);
        TextView textView = (TextView) viewHolder.findCachedViewById(R.id.headingTextView);
        if (textView != null) {
            textView.setText(recyclerModel.getEstimatedWaitTimeText());
        }
        TextView textView2 = (TextView) viewHolder.findCachedViewById(R.id.waitTimeTextView);
        if (textView2 != null) {
            textView2.setText(recyclerModel.getNewWaitTime());
        }
        TextView textView3 = (TextView) viewHolder.findCachedViewById(R.id.minutesTextView);
        if (textView3 != null) {
            textView3.setText(recyclerModel.getEstimatedWaitTimeUnit());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void bindPayload(@NotNull CacheViewHolder viewHolder, @NotNull Model recyclerModel, @NotNull List<Object> payload) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.bindPayload(viewHolder, recyclerModel, payload);
        if (payload.isEmpty() || !(CollectionsKt.first(payload) instanceof Model)) {
            return;
        }
        View view = ((RecyclerView.g0) viewHolder).itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        ViewExtKt.setAsVisible(view);
        int i = WhenMappings.$EnumSwitchMapping$0[recyclerModel.getState().ordinal()];
        if (i == 1) {
            showWaitTime(viewHolder, recyclerModel);
            return;
        }
        if (i == 2) {
            showMaxWarning(viewHolder, recyclerModel.getMaxWaitTimeText());
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            View view2 = ((RecyclerView.g0) viewHolder).itemView;
            Intrinsics.checkNotNullExpressionValue(view2, "itemView");
            ViewExtKt.setAsGone(view2);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001:\u0001 BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u001d\u0010\u0016R\"\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u001e\u0010\u0016\"\u0004\b\u001f\u0010\u0018¨\u0006!"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/EstimatedWaitTimeViewBinder$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/EstimatedWaitTimeViewBinder$Model$State;", "state", "", "oldWaitTime", "newWaitTime", "maxWaitTimeText", "estimatedWaitTimeText", "estimatedWaitTimeUnit", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/EstimatedWaitTimeViewBinder$Model$State;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/EstimatedWaitTimeViewBinder$Model$State;", "getState", "()Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/EstimatedWaitTimeViewBinder$Model$State;", "setState", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/EstimatedWaitTimeViewBinder$Model$State;)V", "Ljava/lang/String;", "getOldWaitTime", "()Ljava/lang/String;", "setOldWaitTime", "(Ljava/lang/String;)V", "getNewWaitTime", "setNewWaitTime", "getMaxWaitTimeText", "setMaxWaitTimeText", "getEstimatedWaitTimeText", "getEstimatedWaitTimeUnit", "setEstimatedWaitTimeUnit", "State", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Model implements g {
        public static final int $stable = 8;

        @NotNull
        private final String estimatedWaitTimeText;

        @NotNull
        private String estimatedWaitTimeUnit;

        @Nullable
        private String maxWaitTimeText;

        @Nullable
        private String newWaitTime;

        @Nullable
        private String oldWaitTime;

        @NotNull
        private State state;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/EstimatedWaitTimeViewBinder$Model$State;", "", "<init>", "(Ljava/lang/String;I)V", "ExceededWaitTime", "Display", "Error", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public enum State {
            ExceededWaitTime,
            Display,
            Error;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            @NotNull
            public static EnumEntries<State> getEntries() {
                return $ENTRIES;
            }
        }

        public Model(@NotNull State state, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull String str4, @NotNull String str5) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(str4, "estimatedWaitTimeText");
            Intrinsics.checkNotNullParameter(str5, "estimatedWaitTimeUnit");
            this.state = state;
            this.oldWaitTime = str;
            this.newWaitTime = str2;
            this.maxWaitTimeText = str3;
            this.estimatedWaitTimeText = str4;
            this.estimatedWaitTimeUnit = str5;
        }

        @NotNull
        public final String getEstimatedWaitTimeText() {
            return this.estimatedWaitTimeText;
        }

        @NotNull
        public final String getEstimatedWaitTimeUnit() {
            return this.estimatedWaitTimeUnit;
        }

        @Nullable
        public final String getMaxWaitTimeText() {
            return this.maxWaitTimeText;
        }

        @Nullable
        public final String getNewWaitTime() {
            return this.newWaitTime;
        }

        @Nullable
        public final String getOldWaitTime() {
            return this.oldWaitTime;
        }

        @NotNull
        public final State getState() {
            return this.state;
        }

        public int getViewType() {
            return 1501;
        }

        public final void setEstimatedWaitTimeUnit(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.estimatedWaitTimeUnit = str;
        }

        public final void setMaxWaitTimeText(@Nullable String str) {
            this.maxWaitTimeText = str;
        }

        public final void setNewWaitTime(@Nullable String str) {
            this.newWaitTime = str;
        }

        public final void setOldWaitTime(@Nullable String str) {
            this.oldWaitTime = str;
        }

        public final void setState(@NotNull State state) {
            Intrinsics.checkNotNullParameter(state, "<set-?>");
            this.state = state;
        }

        public /* synthetic */ Model(State state, String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(state, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, str4, str5);
        }
    }
}
