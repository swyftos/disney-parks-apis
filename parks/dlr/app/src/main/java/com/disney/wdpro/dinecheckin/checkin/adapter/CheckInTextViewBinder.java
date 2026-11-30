package com.disney.wdpro.dinecheckin.checkin.adapter;

import android.view.View;
import android.widget.TextView;
import androidx.core.content.a;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.dine.adapter.da.CacheViewHolder;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredViewBinder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\n\u000bB\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/adapter/CheckInTextViewBinder;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/WiredViewBinder;", "Lcom/disney/wdpro/dinecheckin/checkin/adapter/CheckInTextViewBinder$Model;", "<init>", "()V", "bind", "", "viewHolder", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/CacheViewHolder;", "recyclerModel", "Model", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInTextViewBinder extends WiredViewBinder<Model> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 1000;

    @Inject
    public CheckInTextViewBinder() {
        super(R.layout.dine_check_in_text_view);
    }

    @Override // com.disney.wdpro.dinecheckin.dine.adapter.da.WiredViewBinder
    public void bind(@NotNull CacheViewHolder viewHolder, @NotNull Model recyclerModel) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        super.bind(viewHolder, recyclerModel);
        View view = ((RecyclerView.g0) viewHolder).itemView;
        TextView textView = view instanceof TextView ? (TextView) view : null;
        if (textView != null) {
            textView.setText(recyclerModel.getText());
            Integer color = recyclerModel.getColor();
            if (color != null) {
                textView.setTextColor(a.getColor(((RecyclerView.g0) viewHolder).itemView.getContext(), color.intValue()));
            }
            Float textSize = recyclerModel.getTextSize();
            if (textSize != null) {
                textView.setTextSize(1, textSize.floatValue());
            }
            Integer gravity = recyclerModel.getGravity();
            if (gravity != null) {
                textView.setGravity(gravity.intValue());
            }
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0012JH\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0010J\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000eJ\u001a\u0010\u001e\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u0014R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010\u0016\"\u0004\b(\u0010)R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b*\u0010\u0012¨\u0006+"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/adapter/CheckInTextViewBinder$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", "text", "", "color", "", "textSize", "", "sendAccessibilityFocusOnInitialBind", "gravity", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;ZLjava/lang/Integer;)V", "getViewType", "()I", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "()Ljava/lang/Float;", "component4", "()Z", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;ZLjava/lang/Integer;)Lcom/disney/wdpro/dinecheckin/checkin/adapter/CheckInTextViewBinder$Model;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "Ljava/lang/Integer;", "getColor", "Ljava/lang/Float;", "getTextSize", "Z", "getSendAccessibilityFocusOnInitialBind", "setSendAccessibilityFocusOnInitialBind", "(Z)V", "getGravity", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements g {
        public static final int $stable = 8;

        @Nullable
        private final Integer color;

        @Nullable
        private final Integer gravity;
        private boolean sendAccessibilityFocusOnInitialBind;

        @NotNull
        private final String text;

        @Nullable
        private final Float textSize;

        public Model(@NotNull String str, @Nullable Integer num, @Nullable Float f, boolean z, @Nullable Integer num2) {
            Intrinsics.checkNotNullParameter(str, "text");
            this.text = str;
            this.color = num;
            this.textSize = f;
            this.sendAccessibilityFocusOnInitialBind = z;
            this.gravity = num2;
        }

        public static /* synthetic */ Model copy$default(Model model, String str, Integer num, Float f, boolean z, Integer num2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = model.text;
            }
            if ((i & 2) != 0) {
                num = model.color;
            }
            if ((i & 4) != 0) {
                f = model.textSize;
            }
            if ((i & 8) != 0) {
                z = model.sendAccessibilityFocusOnInitialBind;
            }
            if ((i & 16) != 0) {
                num2 = model.gravity;
            }
            Integer num3 = num2;
            Float f2 = f;
            return model.copy(str, num, f2, z, num3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getColor() {
            return this.color;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Float getTextSize() {
            return this.textSize;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getSendAccessibilityFocusOnInitialBind() {
            return this.sendAccessibilityFocusOnInitialBind;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Integer getGravity() {
            return this.gravity;
        }

        @NotNull
        public final Model copy(@NotNull String text, @Nullable Integer color, @Nullable Float textSize, boolean sendAccessibilityFocusOnInitialBind, @Nullable Integer gravity) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Model(text, color, textSize, sendAccessibilityFocusOnInitialBind, gravity);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.text, model.text) && Intrinsics.areEqual(this.color, model.color) && Intrinsics.areEqual(this.textSize, model.textSize) && this.sendAccessibilityFocusOnInitialBind == model.sendAccessibilityFocusOnInitialBind && Intrinsics.areEqual(this.gravity, model.gravity);
        }

        @Nullable
        public final Integer getColor() {
            return this.color;
        }

        @Nullable
        public final Integer getGravity() {
            return this.gravity;
        }

        public final boolean getSendAccessibilityFocusOnInitialBind() {
            return this.sendAccessibilityFocusOnInitialBind;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        @Nullable
        public final Float getTextSize() {
            return this.textSize;
        }

        public int getViewType() {
            return 1000;
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            Integer num = this.color;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Float f = this.textSize;
            int iHashCode3 = (((iHashCode2 + (f == null ? 0 : f.hashCode())) * 31) + Boolean.hashCode(this.sendAccessibilityFocusOnInitialBind)) * 31;
            Integer num2 = this.gravity;
            return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
        }

        public final void setSendAccessibilityFocusOnInitialBind(boolean z) {
            this.sendAccessibilityFocusOnInitialBind = z;
        }

        @NotNull
        public String toString() {
            return "Model(text=" + this.text + ", color=" + this.color + ", textSize=" + this.textSize + ", sendAccessibilityFocusOnInitialBind=" + this.sendAccessibilityFocusOnInitialBind + ", gravity=" + this.gravity + ")";
        }

        public /* synthetic */ Model(String str, Integer num, Float f, boolean z, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : f, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : num2);
        }
    }
}
