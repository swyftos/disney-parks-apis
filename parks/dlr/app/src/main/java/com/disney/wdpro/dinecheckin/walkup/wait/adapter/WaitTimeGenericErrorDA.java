package com.disney.wdpro.dinecheckin.walkup.wait.adapter;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.dine.adapter.da.CacheViewHolder;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredViewBinder;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.v;
import x3.w;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0010\u0011\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002J\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeGenericErrorDA;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/WiredViewBinder;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeGenericErrorDA$Model;", "actions", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeGenericErrorDA$Actions;", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeGenericErrorDA$Actions;)V", "bind", "", "viewHolder", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/CacheViewHolder;", "recyclerModel", "setupCloseButton", "setupViewMoreRestaurantsButton", "shouldShowViewMoreLocationsCta", "", "Model", "Companion", "Actions", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WaitTimeGenericErrorDA extends WiredViewBinder<Model> {
    public static final int VIEW_TYPE = 1507;

    @NotNull
    private final Actions actions;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeGenericErrorDA$Actions;", "", "onGenericErrorCloseButtonClicked", "", "onGenericErrorMoreRestaurantsButtonClicked", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Actions {
        void onGenericErrorCloseButtonClicked();

        void onGenericErrorMoreRestaurantsButtonClicked();
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001e\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001f\u0010 Jn\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0014J\u0010\u0010%\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b%\u0010\u0012J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b-\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b.\u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b/\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b1\u0010\u0019R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00102\u001a\u0004\b3\u0010\u001bR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00104\u001a\u0004\b5\u0010\u001dR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00106\u001a\u0004\b7\u0010 ¨\u00068"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeGenericErrorDA$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", CheckInServiceConstantsKt.PROPERTY_TITLE, "subtitle", "closeText", "viewMoreLocationsText", "Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$WaitTimeEntryPoint;", "waitTimeEntryPoint", "", "drawableResourceImage", "Lx3/v;", "titleSize", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions$HeaderNavigationAction;", "headerNavigationAction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$WaitTimeEntryPoint;Ljava/lang/Integer;JLcom/disney/wdpro/dinecheckin/dine/header/HeaderActions$HeaderNavigationAction;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getViewType", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$WaitTimeEntryPoint;", "component6", "()Ljava/lang/Integer;", "component7-XSAIIZE", "()J", "component7", "component8", "()Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions$HeaderNavigationAction;", "copy-4ljbi7c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$WaitTimeEntryPoint;Ljava/lang/Integer;JLcom/disney/wdpro/dinecheckin/dine/header/HeaderActions$HeaderNavigationAction;)Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeGenericErrorDA$Model;", "copy", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getSubtitle", "getCloseText", "getViewMoreLocationsText", "Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivity$WaitTimeEntryPoint;", "getWaitTimeEntryPoint", "Ljava/lang/Integer;", "getDrawableResourceImage", "J", "getTitleSize-XSAIIZE", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions$HeaderNavigationAction;", "getHeaderNavigationAction", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements g {
        public static final int $stable = 0;

        @Nullable
        private final String closeText;

        @Nullable
        private final Integer drawableResourceImage;

        @Nullable
        private final HeaderActions.HeaderNavigationAction headerNavigationAction;

        @Nullable
        private final String subtitle;

        @Nullable
        private final String title;
        private final long titleSize;

        @Nullable
        private final String viewMoreLocationsText;

        @Nullable
        private final WalkUpListActivity.WaitTimeEntryPoint waitTimeEntryPoint;

        public /* synthetic */ Model(String str, String str2, String str3, String str4, WalkUpListActivity.WaitTimeEntryPoint waitTimeEntryPoint, Integer num, long j, HeaderActions.HeaderNavigationAction headerNavigationAction, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, waitTimeEntryPoint, num, j, headerNavigationAction);
        }

        /* JADX INFO: renamed from: copy-4ljbi7c$default, reason: not valid java name */
        public static /* synthetic */ Model m227copy4ljbi7c$default(Model model, String str, String str2, String str3, String str4, WalkUpListActivity.WaitTimeEntryPoint waitTimeEntryPoint, Integer num, long j, HeaderActions.HeaderNavigationAction headerNavigationAction, int i, Object obj) {
            if ((i & 1) != 0) {
                str = model.title;
            }
            if ((i & 2) != 0) {
                str2 = model.subtitle;
            }
            if ((i & 4) != 0) {
                str3 = model.closeText;
            }
            if ((i & 8) != 0) {
                str4 = model.viewMoreLocationsText;
            }
            if ((i & 16) != 0) {
                waitTimeEntryPoint = model.waitTimeEntryPoint;
            }
            if ((i & 32) != 0) {
                num = model.drawableResourceImage;
            }
            if ((i & 64) != 0) {
                j = model.titleSize;
            }
            if ((i & 128) != 0) {
                headerNavigationAction = model.headerNavigationAction;
            }
            HeaderActions.HeaderNavigationAction headerNavigationAction2 = headerNavigationAction;
            long j2 = j;
            WalkUpListActivity.WaitTimeEntryPoint waitTimeEntryPoint2 = waitTimeEntryPoint;
            Integer num2 = num;
            return model.m229copy4ljbi7c(str, str2, str3, str4, waitTimeEntryPoint2, num2, j2, headerNavigationAction2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCloseText() {
            return this.closeText;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getViewMoreLocationsText() {
            return this.viewMoreLocationsText;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final WalkUpListActivity.WaitTimeEntryPoint getWaitTimeEntryPoint() {
            return this.waitTimeEntryPoint;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Integer getDrawableResourceImage() {
            return this.drawableResourceImage;
        }

        /* JADX INFO: renamed from: component7-XSAIIZE, reason: not valid java name and from getter */
        public final long getTitleSize() {
            return this.titleSize;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final HeaderActions.HeaderNavigationAction getHeaderNavigationAction() {
            return this.headerNavigationAction;
        }

        @NotNull
        /* JADX INFO: renamed from: copy-4ljbi7c, reason: not valid java name */
        public final Model m229copy4ljbi7c(@Nullable String title, @Nullable String subtitle, @Nullable String closeText, @Nullable String viewMoreLocationsText, @Nullable WalkUpListActivity.WaitTimeEntryPoint waitTimeEntryPoint, @Nullable Integer drawableResourceImage, long titleSize, @Nullable HeaderActions.HeaderNavigationAction headerNavigationAction) {
            return new Model(title, subtitle, closeText, viewMoreLocationsText, waitTimeEntryPoint, drawableResourceImage, titleSize, headerNavigationAction, null);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.title, model.title) && Intrinsics.areEqual(this.subtitle, model.subtitle) && Intrinsics.areEqual(this.closeText, model.closeText) && Intrinsics.areEqual(this.viewMoreLocationsText, model.viewMoreLocationsText) && this.waitTimeEntryPoint == model.waitTimeEntryPoint && Intrinsics.areEqual(this.drawableResourceImage, model.drawableResourceImage) && v.e(this.titleSize, model.titleSize) && Intrinsics.areEqual(this.headerNavigationAction, model.headerNavigationAction);
        }

        @Nullable
        public final String getCloseText() {
            return this.closeText;
        }

        @Nullable
        public final Integer getDrawableResourceImage() {
            return this.drawableResourceImage;
        }

        @Nullable
        public final HeaderActions.HeaderNavigationAction getHeaderNavigationAction() {
            return this.headerNavigationAction;
        }

        @Nullable
        public final String getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: getTitleSize-XSAIIZE, reason: not valid java name */
        public final long m230getTitleSizeXSAIIZE() {
            return this.titleSize;
        }

        @Nullable
        public final String getViewMoreLocationsText() {
            return this.viewMoreLocationsText;
        }

        public int getViewType() {
            return 1507;
        }

        @Nullable
        public final WalkUpListActivity.WaitTimeEntryPoint getWaitTimeEntryPoint() {
            return this.waitTimeEntryPoint;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.subtitle;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.closeText;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.viewMoreLocationsText;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            WalkUpListActivity.WaitTimeEntryPoint waitTimeEntryPoint = this.waitTimeEntryPoint;
            int iHashCode5 = (iHashCode4 + (waitTimeEntryPoint == null ? 0 : waitTimeEntryPoint.hashCode())) * 31;
            Integer num = this.drawableResourceImage;
            int iHashCode6 = (((iHashCode5 + (num == null ? 0 : num.hashCode())) * 31) + v.i(this.titleSize)) * 31;
            HeaderActions.HeaderNavigationAction headerNavigationAction = this.headerNavigationAction;
            return iHashCode6 + (headerNavigationAction != null ? headerNavigationAction.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Model(title=" + this.title + ", subtitle=" + this.subtitle + ", closeText=" + this.closeText + ", viewMoreLocationsText=" + this.viewMoreLocationsText + ", waitTimeEntryPoint=" + this.waitTimeEntryPoint + ", drawableResourceImage=" + this.drawableResourceImage + ", titleSize=" + v.k(this.titleSize) + ", headerNavigationAction=" + this.headerNavigationAction + ")";
        }

        private Model(String str, String str2, String str3, String str4, WalkUpListActivity.WaitTimeEntryPoint waitTimeEntryPoint, Integer num, long j, HeaderActions.HeaderNavigationAction headerNavigationAction) {
            this.title = str;
            this.subtitle = str2;
            this.closeText = str3;
            this.viewMoreLocationsText = str4;
            this.waitTimeEntryPoint = waitTimeEntryPoint;
            this.drawableResourceImage = num;
            this.titleSize = j;
            this.headerNavigationAction = headerNavigationAction;
        }

        public /* synthetic */ Model(String str, String str2, String str3, String str4, WalkUpListActivity.WaitTimeEntryPoint waitTimeEntryPoint, Integer num, long j, HeaderActions.HeaderNavigationAction headerNavigationAction, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : waitTimeEntryPoint, (i & 32) != 0 ? null : num, (i & 64) != 0 ? w.i(24) : j, (i & 128) != 0 ? null : headerNavigationAction, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public WaitTimeGenericErrorDA(@NotNull Actions actions) {
        super(R.layout.dine_check_in_error_fragment);
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.actions = actions;
    }

    private final void setupCloseButton(CacheViewHolder viewHolder, Model recyclerModel) {
        Button button = (Button) viewHolder.findCachedViewById(R.id.closeButton);
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.walkup.wait.adapter.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WaitTimeGenericErrorDA.setupCloseButton$lambda$0$0(this.a, view);
                }
            });
            String closeText = recyclerModel.getCloseText();
            if (closeText != null) {
                button.setText(closeText);
            }
            if (shouldShowViewMoreLocationsCta(recyclerModel)) {
                button.setTextAppearance(R.style.dine_check_in_button_inverted);
                button.setBackground(androidx.core.content.a.getDrawable(((RecyclerView.g0) viewHolder).itemView.getContext(), R.drawable.dine_common_button_inverted_selector));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupCloseButton$lambda$0$0(WaitTimeGenericErrorDA waitTimeGenericErrorDA, View view) {
        waitTimeGenericErrorDA.actions.onGenericErrorCloseButtonClicked();
    }

    private final void setupViewMoreRestaurantsButton(CacheViewHolder viewHolder, Model recyclerModel) {
        Button button = (Button) viewHolder.findCachedViewById(R.id.viewMoreRestaurantsButton);
        if (button != null) {
            if (!shouldShowViewMoreLocationsCta(recyclerModel)) {
                ViewExtKt.setAsGone(button);
            } else {
                button.setText(recyclerModel.getViewMoreLocationsText());
                button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.walkup.wait.adapter.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        WaitTimeGenericErrorDA.setupViewMoreRestaurantsButton$lambda$0$0$0(this.a, view);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViewMoreRestaurantsButton$lambda$0$0$0(WaitTimeGenericErrorDA waitTimeGenericErrorDA, View view) {
        waitTimeGenericErrorDA.actions.onGenericErrorMoreRestaurantsButtonClicked();
    }

    private final boolean shouldShowViewMoreLocationsCta(Model recyclerModel) {
        return (recyclerModel.getViewMoreLocationsText() == null || recyclerModel.getWaitTimeEntryPoint() == WalkUpListActivity.WaitTimeEntryPoint.WALK_UP_LIST || recyclerModel.getWaitTimeEntryPoint() == WalkUpListActivity.WaitTimeEntryPoint.SEARCH) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0068  */
    /* JADX WARN: Code duplicated, block: B:27:0x0075  */
    @Override // com.disney.wdpro.dinecheckin.dine.adapter.da.WiredViewBinder
    public void bind(@NotNull CacheViewHolder viewHolder, @NotNull Model recyclerModel) {
        TextView textView;
        ImageView imageView;
        TextView textView2;
        TextView textView3;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        super.bind(viewHolder, recyclerModel);
        String subtitle = recyclerModel.getSubtitle();
        if (subtitle != null && (textView3 = (TextView) viewHolder.findCachedViewById(R.id.subHeaderTextView)) != null) {
            textView3.setText(subtitle);
        }
        String title = recyclerModel.getTitle();
        if (title != null && (textView2 = (TextView) viewHolder.findCachedViewById(R.id.headerTextView)) != null) {
            textView2.setText(title);
        }
        Integer drawableResourceImage = recyclerModel.getDrawableResourceImage();
        if (drawableResourceImage != null) {
            int iIntValue = drawableResourceImage.intValue();
            TextView textView4 = (TextView) viewHolder.findCachedViewById(R.id.errorIconTextView);
            if (textView4 != null) {
                ViewExtKt.setAsGone(textView4);
            }
            ImageView imageView2 = (ImageView) viewHolder.findCachedViewById(R.id.errorImageView);
            if (imageView2 != null) {
                imageView2.setImageResource(iIntValue);
                ViewExtKt.setAsVisible(imageView2);
            } else {
                imageView2 = null;
            }
            if (imageView2 == null) {
                textView = (TextView) viewHolder.findCachedViewById(R.id.errorIconTextView);
                if (textView != null) {
                    ViewExtKt.setAsVisible(textView);
                }
                imageView = (ImageView) viewHolder.findCachedViewById(R.id.errorImageView);
                if (imageView != null) {
                    ViewExtKt.setAsGone(imageView);
                    Unit unit = Unit.INSTANCE;
                }
            }
        } else {
            textView = (TextView) viewHolder.findCachedViewById(R.id.errorIconTextView);
            if (textView != null) {
                ViewExtKt.setAsVisible(textView);
            }
            imageView = (ImageView) viewHolder.findCachedViewById(R.id.errorImageView);
            if (imageView != null) {
                ViewExtKt.setAsGone(imageView);
                Unit unit2 = Unit.INSTANCE;
            }
        }
        TextView textView5 = (TextView) viewHolder.findCachedViewById(R.id.headerTextView);
        if (textView5 != null) {
            textView5.setTextSize(v.h(recyclerModel.m230getTitleSizeXSAIIZE()));
        }
        setupCloseButton(viewHolder, recyclerModel);
        setupViewMoreRestaurantsButton(viewHolder, recyclerModel);
    }
}
