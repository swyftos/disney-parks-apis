package apptentive.com.android.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lapptentive/com/android/ui/e;", "Landroidx/fragment/app/l;", "<init>", "()V", "Landroid/content/Context;", "context", "", NotificationUtils.TITLE_DEFAULT, "message", "Lapptentive/com/android/ui/e$a;", "positiveButton", "negativeButton", "Landroidx/appcompat/app/c;", "k0", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lapptentive/com/android/ui/e$a;Lapptentive/com/android/ui/e$a;)Landroidx/appcompat/app/c;", "a", "apptentive-core-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class e extends androidx.fragment.app.l implements TraceFieldInterface {

    /* JADX INFO: renamed from: apptentive.com.android.ui.e$a, reason: from toString */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, d2 = {"Lapptentive/com/android/ui/e$a;", "", "", NotificationUtils.TITLE_DEFAULT, "Lkotlin/Function0;", "", "action", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "apptentive-core-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class DialogButton {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final String title;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        private final Function0<Unit> action;

        public DialogButton(@NotNull String str, @NotNull Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(str, NotificationUtils.TITLE_DEFAULT);
            Intrinsics.checkNotNullParameter(function0, "action");
            this.title = str;
            this.action = function0;
        }

        @NotNull
        public final Function0<Unit> a() {
            return this.action;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DialogButton)) {
                return false;
            }
            DialogButton dialogButton = (DialogButton) other;
            return Intrinsics.areEqual(this.title, dialogButton.title) && Intrinsics.areEqual(this.action, dialogButton.action);
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.action.hashCode();
        }

        @NotNull
        public String toString() {
            return "DialogButton(title=" + this.title + ", action=" + this.action + ')';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l0(DialogButton dialogButton, androidx.appcompat.app.c cVar, View view) {
        Intrinsics.checkNotNullParameter(dialogButton, "$positiveButton");
        Intrinsics.checkNotNullParameter(cVar, "$dialog");
        dialogButton.a().invoke();
        cVar.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(DialogButton dialogButton, androidx.appcompat.app.c cVar, View view) {
        Intrinsics.checkNotNullParameter(dialogButton, "$negButton");
        Intrinsics.checkNotNullParameter(cVar, "$dialog");
        dialogButton.a().invoke();
        cVar.dismiss();
    }

    @NotNull
    public final androidx.appcompat.app.c k0(@NotNull Context context, @Nullable String title, @Nullable String message, @NotNull final DialogButton positiveButton, @Nullable final DialogButton negativeButton) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(positiveButton, "positiveButton");
        xa0.b bVar = new xa0.b(context);
        androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, za.c.Theme_Apptentive);
        o.f(dVar);
        View viewInflate = LayoutInflater.from(dVar).inflate(za.b.apptentive_generic_dialog, (ViewGroup) null);
        bVar.P(viewInflate);
        final androidx.appcompat.app.c cVarCreate = bVar.create();
        Intrinsics.checkNotNullExpressionValue(cVarCreate, "dialogBuilder.create()");
        MaterialTextView materialTextViewFindViewById = viewInflate.findViewById(za.a.apptentive_generic_dialog_title);
        Intrinsics.checkNotNullExpressionValue(materialTextViewFindViewById, "titleView");
        materialTextViewFindViewById.setVisibility(!(title == null || StringsKt.isBlank(title)) ? 0 : 8);
        materialTextViewFindViewById.setText(title);
        MaterialTextView materialTextViewFindViewById2 = viewInflate.findViewById(za.a.apptentive_generic_dialog_message);
        Intrinsics.checkNotNullExpressionValue(materialTextViewFindViewById2, "messageView");
        materialTextViewFindViewById2.setVisibility(!(message == null || StringsKt.isBlank(message)) ? 0 : 8);
        materialTextViewFindViewById2.setText(message);
        MaterialButton materialButtonFindViewById = viewInflate.findViewById(za.a.apptentive_generic_dialog_positive);
        materialButtonFindViewById.setText(positiveButton.getTitle());
        materialButtonFindViewById.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.ui.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e.l0(positiveButton, cVarCreate, view);
            }
        });
        MaterialButton materialButtonFindViewById2 = viewInflate.findViewById(za.a.apptentive_generic_dialog_negative);
        Intrinsics.checkNotNullExpressionValue(materialButtonFindViewById2, "negativeButtonView");
        materialButtonFindViewById2.setVisibility(negativeButton != null ? 0 : 8);
        if (negativeButton != null) {
            materialButtonFindViewById2.setText(negativeButton.getTitle());
            materialButtonFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.ui.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    e.m0(negativeButton, cVarCreate, view);
                }
            });
        }
        return cVarCreate;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }
}
