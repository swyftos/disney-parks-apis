package com.disney.wdpro.dine.mvvm.common.adapter;

import android.text.SpannableString;
import androidx.appcompat.widget.AppCompatTextView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.view.CacheViewHolder;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.view.TextViewWithClickableSpans;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\n\u000bB\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/ClickableSpanViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/ClickableSpanViewBinder$Model;", "<init>", "()V", "bind", "", "viewHolder", "Lcom/disney/wdpro/dine/mvvm/common/view/CacheViewHolder;", "recyclerModel", "Model", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ClickableSpanViewBinder extends WiredViewBinder<Model> {
    public static final int VIEW_TYPE = 110;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\bJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/ClickableSpanViewBinder$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "Landroid/text/SpannableString;", "spannableString", "<init>", "(Landroid/text/SpannableString;)V", "", "getViewType", "()I", "component1", "()Landroid/text/SpannableString;", "copy", "(Landroid/text/SpannableString;)Lcom/disney/wdpro/dine/mvvm/common/adapter/ClickableSpanViewBinder$Model;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/text/SpannableString;", "getSpannableString", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements g {

        @NotNull
        private final SpannableString spannableString;

        public Model(@NotNull SpannableString spannableString) {
            Intrinsics.checkNotNullParameter(spannableString, "spannableString");
            this.spannableString = spannableString;
        }

        public static /* synthetic */ Model copy$default(Model model, SpannableString spannableString, int i, Object obj) {
            if ((i & 1) != 0) {
                spannableString = model.spannableString;
            }
            return model.copy(spannableString);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SpannableString getSpannableString() {
            return this.spannableString;
        }

        @NotNull
        public final Model copy(@NotNull SpannableString spannableString) {
            Intrinsics.checkNotNullParameter(spannableString, "spannableString");
            return new Model(spannableString);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Model) && Intrinsics.areEqual(this.spannableString, ((Model) other).spannableString);
        }

        @NotNull
        public final SpannableString getSpannableString() {
            return this.spannableString;
        }

        @Override // com.disney.wdpro.commons.adapter.g
        public int getViewType() {
            return 110;
        }

        public int hashCode() {
            return this.spannableString.hashCode();
        }

        @NotNull
        public String toString() {
            return "Model(spannableString=" + ((Object) this.spannableString) + ")";
        }
    }

    @Inject
    public ClickableSpanViewBinder() {
        super(R.layout.dine_ui_clickable_spans_view_binder_item);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.adapter.WiredViewBinder
    public void bind(@NotNull CacheViewHolder viewHolder, @NotNull Model recyclerModel) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        super.bind(viewHolder, recyclerModel);
        AppCompatTextView appCompatTextView = (TextViewWithClickableSpans) viewHolder.findCachedViewById(R.id.clickableSpansDaTextView);
        if (appCompatTextView != null) {
            appCompatTextView.setText(recyclerModel.getSpannableString());
        }
    }
}
