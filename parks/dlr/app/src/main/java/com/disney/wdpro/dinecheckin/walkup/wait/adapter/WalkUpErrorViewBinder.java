package com.disney.wdpro.dinecheckin.walkup.wait.adapter;

import android.view.View;
import android.widget.TextView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.dine.adapter.da.CacheViewHolder;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredViewBinder;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\f\r\u000eB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WalkUpErrorViewBinder;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/WiredViewBinder;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WalkUpErrorViewBinder$Model;", "actions", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WalkUpErrorViewBinder$Actions;", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WalkUpErrorViewBinder$Actions;)V", "bind", "", "viewHolder", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/CacheViewHolder;", "recyclerModel", "Model", "Companion", "Actions", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WalkUpErrorViewBinder extends WiredViewBinder<Model> {
    public static final int VIEW_TYPE = 1506;

    @NotNull
    private final Actions actions;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WalkUpErrorViewBinder$Actions;", "", "onErrorTryAgainButtonClicked", "", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Actions {
        void onErrorTryAgainButtonClicked();
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ4\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\fJ\u0010\u0010\u0012\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\nJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WalkUpErrorViewBinder$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", CheckInServiceConstantsKt.PROPERTY_TITLE, "subtitle", "ctaText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WalkUpErrorViewBinder$Model;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getSubtitle", "getCtaText", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements g {
        public static final int $stable = 0;

        @Nullable
        private final String ctaText;

        @Nullable
        private final String subtitle;

        @Nullable
        private final String title;

        public Model() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ Model copy$default(Model model, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = model.title;
            }
            if ((i & 2) != 0) {
                str2 = model.subtitle;
            }
            if ((i & 4) != 0) {
                str3 = model.ctaText;
            }
            return model.copy(str, str2, str3);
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
        public final String getCtaText() {
            return this.ctaText;
        }

        @NotNull
        public final Model copy(@Nullable String title, @Nullable String subtitle, @Nullable String ctaText) {
            return new Model(title, subtitle, ctaText);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.title, model.title) && Intrinsics.areEqual(this.subtitle, model.subtitle) && Intrinsics.areEqual(this.ctaText, model.ctaText);
        }

        @Nullable
        public final String getCtaText() {
            return this.ctaText;
        }

        @Nullable
        public final String getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        public int getViewType() {
            return 1506;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.subtitle;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.ctaText;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Model(title=" + this.title + ", subtitle=" + this.subtitle + ", ctaText=" + this.ctaText + ")";
        }

        public Model(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.title = str;
            this.subtitle = str2;
            this.ctaText = str3;
        }

        public /* synthetic */ Model(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public WalkUpErrorViewBinder(@NotNull Actions actions) {
        super(R.layout.dine_check_in_walk_up_error_view_binder_layout);
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.actions = actions;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$2$0(WalkUpErrorViewBinder walkUpErrorViewBinder, View view) {
        walkUpErrorViewBinder.actions.onErrorTryAgainButtonClicked();
    }

    @Override // com.disney.wdpro.dinecheckin.dine.adapter.da.WiredViewBinder
    public void bind(@NotNull CacheViewHolder viewHolder, @NotNull Model recyclerModel) {
        TextView textView;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        super.bind(viewHolder, recyclerModel);
        String subtitle = recyclerModel.getSubtitle();
        if (subtitle != null && (textView = (TextView) viewHolder.findCachedViewById(R.id.subHeaderTextView)) != null) {
            textView.setText(subtitle);
        }
        TextView textView2 = (TextView) viewHolder.findCachedViewById(R.id.headerTextView);
        if (textView2 != null) {
            String title = recyclerModel.getTitle();
            if (title == null || title.length() <= 0) {
                ViewExtKt.setAsGone(textView2);
            } else {
                ViewExtKt.setAsVisible(textView2);
            }
            textView2.setText(recyclerModel.getTitle());
        }
        TextView textView3 = (TextView) viewHolder.findCachedViewById(R.id.closeButton);
        if (textView3 != null) {
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.walkup.wait.adapter.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WalkUpErrorViewBinder.bind$lambda$2$0(this.a, view);
                }
            });
            String ctaText = recyclerModel.getCtaText();
            if (ctaText != null) {
                textView3.setText(ctaText);
            }
        }
    }
}
