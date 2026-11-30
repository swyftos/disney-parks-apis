package com.disney.wdpro.dinecheckin.partymix.sections;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dinecheckin.checkin.CheckInActivity;
import com.disney.wdpro.dinecheckin.databinding.DineCheckInNotificationBottomSheetBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/sections/PersistentBottomSheet;", "Lcom/google/android/material/bottomsheet/b;", "Lcom/disney/wdpro/dinecheckin/partymix/sections/PersistentBottomSheet$Model;", "model", "<init>", "(Lcom/disney/wdpro/dinecheckin/partymix/sections/PersistentBottomSheet$Model;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/disney/wdpro/dinecheckin/partymix/sections/PersistentBottomSheet$Model;", "Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInNotificationBottomSheetBinding;", "binding", "Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInNotificationBottomSheetBinding;", "Model", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PersistentBottomSheet extends com.google.android.material.bottomsheet.b {
    public static final int $stable = 8;
    private DineCheckInNotificationBottomSheetBinding binding;

    @NotNull
    private final Model model;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/sections/PersistentBottomSheet$Model;", "", "submitHalfStackMessage", "", "submitHalfStackConfirmCTA", "submitHalfStackCancelCTA", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSubmitHalfStackMessage", "()Ljava/lang/String;", "getSubmitHalfStackConfirmCTA", "getSubmitHalfStackCancelCTA", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model {
        public static final int $stable = 0;

        @NotNull
        private final String submitHalfStackCancelCTA;

        @NotNull
        private final String submitHalfStackConfirmCTA;

        @NotNull
        private final String submitHalfStackMessage;

        public Model(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "submitHalfStackMessage");
            Intrinsics.checkNotNullParameter(str2, "submitHalfStackConfirmCTA");
            Intrinsics.checkNotNullParameter(str3, "submitHalfStackCancelCTA");
            this.submitHalfStackMessage = str;
            this.submitHalfStackConfirmCTA = str2;
            this.submitHalfStackCancelCTA = str3;
        }

        public static /* synthetic */ Model copy$default(Model model, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = model.submitHalfStackMessage;
            }
            if ((i & 2) != 0) {
                str2 = model.submitHalfStackConfirmCTA;
            }
            if ((i & 4) != 0) {
                str3 = model.submitHalfStackCancelCTA;
            }
            return model.copy(str, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSubmitHalfStackMessage() {
            return this.submitHalfStackMessage;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSubmitHalfStackConfirmCTA() {
            return this.submitHalfStackConfirmCTA;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSubmitHalfStackCancelCTA() {
            return this.submitHalfStackCancelCTA;
        }

        @NotNull
        public final Model copy(@NotNull String submitHalfStackMessage, @NotNull String submitHalfStackConfirmCTA, @NotNull String submitHalfStackCancelCTA) {
            Intrinsics.checkNotNullParameter(submitHalfStackMessage, "submitHalfStackMessage");
            Intrinsics.checkNotNullParameter(submitHalfStackConfirmCTA, "submitHalfStackConfirmCTA");
            Intrinsics.checkNotNullParameter(submitHalfStackCancelCTA, "submitHalfStackCancelCTA");
            return new Model(submitHalfStackMessage, submitHalfStackConfirmCTA, submitHalfStackCancelCTA);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.submitHalfStackMessage, model.submitHalfStackMessage) && Intrinsics.areEqual(this.submitHalfStackConfirmCTA, model.submitHalfStackConfirmCTA) && Intrinsics.areEqual(this.submitHalfStackCancelCTA, model.submitHalfStackCancelCTA);
        }

        @NotNull
        public final String getSubmitHalfStackCancelCTA() {
            return this.submitHalfStackCancelCTA;
        }

        @NotNull
        public final String getSubmitHalfStackConfirmCTA() {
            return this.submitHalfStackConfirmCTA;
        }

        @NotNull
        public final String getSubmitHalfStackMessage() {
            return this.submitHalfStackMessage;
        }

        public int hashCode() {
            return (((this.submitHalfStackMessage.hashCode() * 31) + this.submitHalfStackConfirmCTA.hashCode()) * 31) + this.submitHalfStackCancelCTA.hashCode();
        }

        @NotNull
        public String toString() {
            return "Model(submitHalfStackMessage=" + this.submitHalfStackMessage + ", submitHalfStackConfirmCTA=" + this.submitHalfStackConfirmCTA + ", submitHalfStackCancelCTA=" + this.submitHalfStackCancelCTA + ")";
        }
    }

    public PersistentBottomSheet(@NotNull Model model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.model = model;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0$1(PersistentBottomSheet persistentBottomSheet, View view) {
        persistentBottomSheet.dismiss();
        CheckInActivity activity = persistentBottomSheet.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.checkin.CheckInActivity");
        activity.submitCheckIn();
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DineCheckInNotificationBottomSheetBinding dineCheckInNotificationBottomSheetBindingInflate = DineCheckInNotificationBottomSheetBinding.inflate(inflater);
        Intrinsics.checkNotNullExpressionValue(dineCheckInNotificationBottomSheetBindingInflate, "inflate(...)");
        this.binding = dineCheckInNotificationBottomSheetBindingInflate;
        if (dineCheckInNotificationBottomSheetBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInNotificationBottomSheetBindingInflate = null;
        }
        ConstraintLayout root = dineCheckInNotificationBottomSheetBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        DineCheckInNotificationBottomSheetBinding dineCheckInNotificationBottomSheetBinding = this.binding;
        if (dineCheckInNotificationBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInNotificationBottomSheetBinding = null;
        }
        dineCheckInNotificationBottomSheetBinding.notificationHalfStackText.setText(this.model.getSubmitHalfStackMessage());
        dineCheckInNotificationBottomSheetBinding.notificationHalfStackButtonTop.setText(this.model.getSubmitHalfStackConfirmCTA());
        dineCheckInNotificationBottomSheetBinding.notificationHalfStackButtonBottom.setText(this.model.getSubmitHalfStackCancelCTA());
        dineCheckInNotificationBottomSheetBinding.notificationHalfStackButtonBottom.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.partymix.sections.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        dineCheckInNotificationBottomSheetBinding.notificationHalfStackButtonTop.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.partymix.sections.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PersistentBottomSheet.onViewCreated$lambda$0$1(this.a, view2);
            }
        });
    }
}
