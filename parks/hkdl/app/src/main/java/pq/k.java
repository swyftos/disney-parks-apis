package pq;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dinecheckin.checkin.CheckInActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lpq/k;", "Lcom/google/android/material/bottomsheet/b;", "Lpq/k$a;", "model", "<init>", "(Lpq/k$a;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lpq/k$a;", "Lyp/i;", "binding", "Lyp/i;", "a", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class k extends com.google.android.material.bottomsheet.b {
    private yp.i binding;
    private final Model model;

    /* JADX INFO: renamed from: pq.k$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, d2 = {"Lpq/k$a;", "", "", "submitHalfStackMessage", "submitHalfStackConfirmCTA", "submitHalfStackCancelCTA", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "b", "a", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model {
        private final String submitHalfStackCancelCTA;
        private final String submitHalfStackConfirmCTA;
        private final String submitHalfStackMessage;

        public Model(String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str, "submitHalfStackMessage");
            Intrinsics.checkNotNullParameter(str2, "submitHalfStackConfirmCTA");
            Intrinsics.checkNotNullParameter(str3, "submitHalfStackCancelCTA");
            this.submitHalfStackMessage = str;
            this.submitHalfStackConfirmCTA = str2;
            this.submitHalfStackCancelCTA = str3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getSubmitHalfStackCancelCTA() {
            return this.submitHalfStackCancelCTA;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getSubmitHalfStackConfirmCTA() {
            return this.submitHalfStackConfirmCTA;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getSubmitHalfStackMessage() {
            return this.submitHalfStackMessage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.submitHalfStackMessage, model.submitHalfStackMessage) && Intrinsics.areEqual(this.submitHalfStackConfirmCTA, model.submitHalfStackConfirmCTA) && Intrinsics.areEqual(this.submitHalfStackCancelCTA, model.submitHalfStackCancelCTA);
        }

        public int hashCode() {
            return (((this.submitHalfStackMessage.hashCode() * 31) + this.submitHalfStackConfirmCTA.hashCode()) * 31) + this.submitHalfStackCancelCTA.hashCode();
        }

        public String toString() {
            return "Model(submitHalfStackMessage=" + this.submitHalfStackMessage + ", submitHalfStackConfirmCTA=" + this.submitHalfStackConfirmCTA + ", submitHalfStackCancelCTA=" + this.submitHalfStackCancelCTA + ")";
        }
    }

    public k(Model model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.model = model;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r2(k kVar, View view) {
        kVar.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s2(k kVar, View view) {
        kVar.dismiss();
        CheckInActivity activity = kVar.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.checkin.CheckInActivity");
        activity.r2();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        yp.i iVarC = yp.i.c(inflater);
        Intrinsics.checkNotNullExpressionValue(iVarC, "inflate(...)");
        this.binding = iVarC;
        if (iVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            iVarC = null;
        }
        ConstraintLayout root = iVarC.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        yp.i iVar = this.binding;
        if (iVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            iVar = null;
        }
        iVar.notificationHalfStackText.setText(this.model.getSubmitHalfStackMessage());
        iVar.notificationHalfStackButtonTop.setText(this.model.getSubmitHalfStackConfirmCTA());
        iVar.notificationHalfStackButtonBottom.setText(this.model.getSubmitHalfStackCancelCTA());
        iVar.notificationHalfStackButtonBottom.setOnClickListener(new View.OnClickListener() { // from class: pq.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                k.r2(this.a, view2);
            }
        });
        iVar.notificationHalfStackButtonTop.setOnClickListener(new View.OnClickListener() { // from class: pq.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                k.s2(this.a, view2);
            }
        });
    }
}
