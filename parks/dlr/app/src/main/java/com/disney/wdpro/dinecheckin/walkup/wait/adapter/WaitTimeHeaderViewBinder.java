package com.disney.wdpro.dinecheckin.walkup.wait.adapter;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.checkin.view.QuestionnaireBackgroundGradientType;
import com.disney.wdpro.dinecheckin.dine.adapter.da.CacheViewHolder;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredViewBinder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\f\r\u000eB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeHeaderViewBinder;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/WiredViewBinder;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeHeaderViewBinder$Model;", "actions", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeHeaderViewBinder$Actions;", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeHeaderViewBinder$Actions;)V", "bind", "", "viewHolder", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/CacheViewHolder;", "recyclerModel", "Model", "Companion", "Actions", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WaitTimeHeaderViewBinder extends WiredViewBinder<Model> {
    public static final int VIEW_TYPE = 1503;

    @NotNull
    private final Actions actions;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeHeaderViewBinder$Actions;", "", "onCloseButtonClicked", "", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Actions {
        void onCloseButtonClicked();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public WaitTimeHeaderViewBinder(@NotNull Actions actions) {
        super(R.layout.dine_check_in_wait_time_header_layout);
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.actions = actions;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0(WaitTimeHeaderViewBinder waitTimeHeaderViewBinder, View view) {
        waitTimeHeaderViewBinder.actions.onCloseButtonClicked();
    }

    @Override // com.disney.wdpro.dinecheckin.dine.adapter.da.WiredViewBinder
    public void bind(@NotNull CacheViewHolder viewHolder, @NotNull Model recyclerModel) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        super.bind(viewHolder, recyclerModel);
        TextView textView = (TextView) viewHolder.findCachedViewById(R.id.locationNameTextView);
        if (textView != null) {
            textView.setText(recyclerModel.getLocationName());
        }
        TextView textView2 = (TextView) viewHolder.findCachedViewById(R.id.locationParkLandTextView);
        if (textView2 != null) {
            textView2.setText(recyclerModel.getLocationLandPark());
        }
        View viewFindCachedViewById = viewHolder.findCachedViewById(R.id.closeButtonImageView);
        if (viewFindCachedViewById != null) {
            viewFindCachedViewById.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.walkup.wait.adapter.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WaitTimeHeaderViewBinder.bind$lambda$0(this.a, view);
                }
            });
        }
        ((RecyclerView.g0) viewHolder).itemView.setBackgroundResource(recyclerModel.getBackgroundColorType().getGradientResource());
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J.\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u0010\u0010\u0014\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000bJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeHeaderViewBinder$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", "locationName", "locationLandPark", "Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireBackgroundGradientType;", "backgroundColorType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireBackgroundGradientType;)V", "", "getViewType", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireBackgroundGradientType;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireBackgroundGradientType;)Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeHeaderViewBinder$Model;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLocationName", "getLocationLandPark", "Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireBackgroundGradientType;", "getBackgroundColorType", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements g {
        public static final int $stable = 0;

        @NotNull
        private final QuestionnaireBackgroundGradientType backgroundColorType;

        @NotNull
        private final String locationLandPark;

        @NotNull
        private final String locationName;

        public Model(@NotNull String str, @NotNull String str2, @NotNull QuestionnaireBackgroundGradientType questionnaireBackgroundGradientType) {
            Intrinsics.checkNotNullParameter(str, "locationName");
            Intrinsics.checkNotNullParameter(str2, "locationLandPark");
            Intrinsics.checkNotNullParameter(questionnaireBackgroundGradientType, "backgroundColorType");
            this.locationName = str;
            this.locationLandPark = str2;
            this.backgroundColorType = questionnaireBackgroundGradientType;
        }

        public static /* synthetic */ Model copy$default(Model model, String str, String str2, QuestionnaireBackgroundGradientType questionnaireBackgroundGradientType, int i, Object obj) {
            if ((i & 1) != 0) {
                str = model.locationName;
            }
            if ((i & 2) != 0) {
                str2 = model.locationLandPark;
            }
            if ((i & 4) != 0) {
                questionnaireBackgroundGradientType = model.backgroundColorType;
            }
            return model.copy(str, str2, questionnaireBackgroundGradientType);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLocationName() {
            return this.locationName;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLocationLandPark() {
            return this.locationLandPark;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final QuestionnaireBackgroundGradientType getBackgroundColorType() {
            return this.backgroundColorType;
        }

        @NotNull
        public final Model copy(@NotNull String locationName, @NotNull String locationLandPark, @NotNull QuestionnaireBackgroundGradientType backgroundColorType) {
            Intrinsics.checkNotNullParameter(locationName, "locationName");
            Intrinsics.checkNotNullParameter(locationLandPark, "locationLandPark");
            Intrinsics.checkNotNullParameter(backgroundColorType, "backgroundColorType");
            return new Model(locationName, locationLandPark, backgroundColorType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.locationName, model.locationName) && Intrinsics.areEqual(this.locationLandPark, model.locationLandPark) && this.backgroundColorType == model.backgroundColorType;
        }

        @NotNull
        public final QuestionnaireBackgroundGradientType getBackgroundColorType() {
            return this.backgroundColorType;
        }

        @NotNull
        public final String getLocationLandPark() {
            return this.locationLandPark;
        }

        @NotNull
        public final String getLocationName() {
            return this.locationName;
        }

        public int getViewType() {
            return 1503;
        }

        public int hashCode() {
            return (((this.locationName.hashCode() * 31) + this.locationLandPark.hashCode()) * 31) + this.backgroundColorType.hashCode();
        }

        @NotNull
        public String toString() {
            return "Model(locationName=" + this.locationName + ", locationLandPark=" + this.locationLandPark + ", backgroundColorType=" + this.backgroundColorType + ")";
        }

        public /* synthetic */ Model(String str, String str2, QuestionnaireBackgroundGradientType questionnaireBackgroundGradientType, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? QuestionnaireBackgroundGradientType.MK : questionnaireBackgroundGradientType);
        }
    }
}
