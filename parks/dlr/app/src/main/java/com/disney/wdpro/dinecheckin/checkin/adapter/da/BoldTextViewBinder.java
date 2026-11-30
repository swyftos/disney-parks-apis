package com.disney.wdpro.dinecheckin.checkin.adapter.da;

import android.view.View;
import android.widget.TextView;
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
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\n\u000bB\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/adapter/da/BoldTextViewBinder;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/WiredViewBinder;", "Lcom/disney/wdpro/dinecheckin/checkin/adapter/da/BoldTextViewBinder$Model;", "<init>", "()V", "bind", "", "viewHolder", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/CacheViewHolder;", "recyclerModel", "Model", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BoldTextViewBinder extends WiredViewBinder<Model> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 2007;

    @Inject
    public BoldTextViewBinder() {
        super(R.layout.dine_check_in_accessibility_bold_text_view);
    }

    @Override // com.disney.wdpro.dinecheckin.dine.adapter.da.WiredViewBinder
    public void bind(@NotNull CacheViewHolder viewHolder, @NotNull Model recyclerModel) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        super.bind(viewHolder, recyclerModel);
        View view = ((RecyclerView.g0) viewHolder).itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) view;
        textView.setText(recyclerModel.getText());
        Float textSize = recyclerModel.getTextSize();
        if (textSize != null) {
            textView.setTextSize(1, textSize.floatValue());
        }
        Integer gravity = recyclerModel.getGravity();
        if (gravity != null) {
            textView.setGravity(gravity.intValue());
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/adapter/da/BoldTextViewBinder$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", "text", "", "textSize", "", "gravity", "<init>", "(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Integer;)V", "getViewType", "()I", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "Ljava/lang/Float;", "getTextSize", "()Ljava/lang/Float;", "Ljava/lang/Integer;", "getGravity", "()Ljava/lang/Integer;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Model implements g {
        public static final int $stable = 0;

        @Nullable
        private final Integer gravity;

        @NotNull
        private final String text;

        @Nullable
        private final Float textSize;

        public Model(@NotNull String str, @Nullable Float f, @Nullable Integer num) {
            Intrinsics.checkNotNullParameter(str, "text");
            this.text = str;
            this.textSize = f;
            this.gravity = num;
        }

        @Nullable
        public final Integer getGravity() {
            return this.gravity;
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
            return 2007;
        }

        public /* synthetic */ Model(String str, Float f, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : f, (i & 4) != 0 ? null : num);
        }
    }
}
