package com.disney.wdpro.dinecheckin.walkup.wait.adapter;

import android.widget.TextView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.dine.adapter.da.CacheViewHolder;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredViewBinder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\n\u000bB\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeContinueCtaViewBinder;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/WiredViewBinder;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeContinueCtaViewBinder$Model;", "<init>", "()V", "bind", "", "viewHolder", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/CacheViewHolder;", "recyclerModel", "Model", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WaitTimeContinueCtaViewBinder extends WiredViewBinder<Model> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 1502;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeContinueCtaViewBinder$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", "noteLabel", "noteText", "ctaContinue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "Ljava/lang/String;", "getNoteLabel", "()Ljava/lang/String;", "getNoteText", "getCtaContinue", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Model implements g {
        public static final int $stable = 0;

        @NotNull
        private final String ctaContinue;

        @NotNull
        private final String noteLabel;

        @NotNull
        private final String noteText;

        public Model(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "noteLabel");
            Intrinsics.checkNotNullParameter(str2, "noteText");
            Intrinsics.checkNotNullParameter(str3, "ctaContinue");
            this.noteLabel = str;
            this.noteText = str2;
            this.ctaContinue = str3;
        }

        @NotNull
        public final String getCtaContinue() {
            return this.ctaContinue;
        }

        @NotNull
        public final String getNoteLabel() {
            return this.noteLabel;
        }

        @NotNull
        public final String getNoteText() {
            return this.noteText;
        }

        public int getViewType() {
            return 1502;
        }
    }

    @Inject
    public WaitTimeContinueCtaViewBinder() {
        super(R.layout.dine_check_in_wait_time_continue_cta_layout);
    }

    @Override // com.disney.wdpro.dinecheckin.dine.adapter.da.WiredViewBinder
    public void bind(@NotNull CacheViewHolder viewHolder, @NotNull Model recyclerModel) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        super.bind(viewHolder, recyclerModel);
        TextView textView = (TextView) viewHolder.findCachedViewById(R.id.noteLabel);
        if (textView != null) {
            textView.setText(recyclerModel.getNoteLabel());
        }
        TextView textView2 = (TextView) viewHolder.findCachedViewById(R.id.noteText);
        if (textView2 != null) {
            textView2.setText(recyclerModel.getNoteText());
        }
    }
}
