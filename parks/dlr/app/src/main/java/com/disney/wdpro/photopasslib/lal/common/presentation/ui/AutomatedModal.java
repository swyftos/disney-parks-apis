package com.disney.wdpro.photopasslib.lal.common.presentation.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.disney.wdpro.photopasslib.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\r\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/photopasslib/lal/common/presentation/ui/AutomatedModal;", "Landroid/widget/Toast;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "updateView", "", "message", "", "accessibility", "backgroundResource", "", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AutomatedModal extends Toast {
    public static final int DEFAULT_OFFSET = 0;

    @NotNull
    private final Context context;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0001\u0010\u000e\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/photopasslib/lal/common/presentation/ui/AutomatedModal$Companion;", "", "<init>", "()V", "DEFAULT_OFFSET", "", "makeText", "Lcom/disney/wdpro/photopasslib/lal/common/presentation/ui/AutomatedModal;", "context", "Landroid/content/Context;", "message", "", "newDuration", "accessibility", "backgroundResource", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ AutomatedModal makeText$default(Companion companion, Context context, String str, int i, String str2, int i2, int i3, Object obj) {
            if ((i3 & 8) != 0) {
                str2 = str;
            }
            return companion.makeText(context, str, i, str2, i2);
        }

        @NotNull
        public final AutomatedModal makeText(@NotNull Context context, @NotNull String message, int newDuration, @NotNull String accessibility, int backgroundResource) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            AutomatedModal automatedModal = new AutomatedModal(context);
            automatedModal.setDuration(newDuration);
            automatedModal.updateView(message, accessibility, backgroundResource);
            return automatedModal;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutomatedModal(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        setGravity(17, 0, 0);
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    public final void updateView(@NotNull String message, @NotNull String accessibility, int backgroundResource) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Object systemService = this.context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.lal_automated_modal, (ViewGroup) null);
        viewInflate.setBackground(androidx.core.content.a.getDrawable(viewInflate.getContext(), backgroundResource));
        TextView textView = (TextView) viewInflate.findViewById(R.id.lal_automated_message);
        textView.setText(message);
        textView.setContentDescription(accessibility);
        setView(viewInflate);
    }
}
