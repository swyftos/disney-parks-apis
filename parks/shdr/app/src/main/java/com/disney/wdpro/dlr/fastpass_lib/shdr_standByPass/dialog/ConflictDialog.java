package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.disney.wdpro.dlr.fastpass_lib.databinding.ShdrChooseAnExperienceConflictDialogBinding;
import com.disney.wdpro.support.R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0018Bc\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/dialog/ConflictDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "names", "", "", "conflictDialogTitle", "conflictDialogMessage", "conflictDialogActiveButton", "conflictDialogInactiveButton", "shouldShowRemoveAndProceed", "", "onRemoveAndProceed", "Lkotlin/Function0;", "", "onChooseAnotherExperience", "<init>", "(Landroid/content/Context;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "binding", "Lcom/disney/wdpro/dlr/fastpass_lib/databinding/ShdrChooseAnExperienceConflictDialogBinding;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "Builder", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ConflictDialog extends Dialog {
    private ShdrChooseAnExperienceConflictDialogBinding binding;
    private final String conflictDialogActiveButton;
    private final String conflictDialogInactiveButton;
    private final String conflictDialogMessage;
    private final String conflictDialogTitle;
    private final List<String> names;
    private final Function0 onChooseAnotherExperience;
    private final Function0 onRemoveAndProceed;
    private final boolean shouldShowRemoveAndProceed;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010+\u001a\u00020,R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\fR \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R\u001a\u0010%\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010!R\u001a\u0010(\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001f\"\u0004\b*\u0010!¨\u0006-"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/dialog/ConflictDialog$Builder;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "onRemoveAndProceed", "Lkotlin/Function0;", "", "getOnRemoveAndProceed", "()Lkotlin/jvm/functions/Function0;", "setOnRemoveAndProceed", "(Lkotlin/jvm/functions/Function0;)V", "shouldShowRemoveAndProceed", "", "getShouldShowRemoveAndProceed", "()Z", "setShouldShowRemoveAndProceed", "(Z)V", "onChooseAnotherExperience", "getOnChooseAnotherExperience", "setOnChooseAnotherExperience", "names", "", "", "getNames", "()Ljava/util/List;", "setNames", "(Ljava/util/List;)V", "conflictDialogTitle", "getConflictDialogTitle", "()Ljava/lang/String;", "setConflictDialogTitle", "(Ljava/lang/String;)V", "conflictDialogMessage", "getConflictDialogMessage", "setConflictDialogMessage", "conflictDialogActiveButton", "getConflictDialogActiveButton", "setConflictDialogActiveButton", "conflictDialogInactiveButton", "getConflictDialogInactiveButton", "setConflictDialogInactiveButton", "build", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/dialog/ConflictDialog;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private String conflictDialogActiveButton;
        private String conflictDialogInactiveButton;
        private String conflictDialogMessage;
        private String conflictDialogTitle;
        private final Context context;
        private List<String> names;
        private Function0 onChooseAnotherExperience;
        private Function0 onRemoveAndProceed;
        private boolean shouldShowRemoveAndProceed;

        public Builder(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
            this.onRemoveAndProceed = new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.dialog.ConflictDialog$Builder$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: invoke */
                public final Object mo3339invoke() {
                    return Unit.INSTANCE;
                }
            };
            this.onChooseAnotherExperience = new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.dialog.ConflictDialog$Builder$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: invoke */
                public final Object mo3339invoke() {
                    return Unit.INSTANCE;
                }
            };
            this.names = CollectionsKt.emptyList();
            this.conflictDialogTitle = "";
            this.conflictDialogMessage = "";
            this.conflictDialogActiveButton = "";
            this.conflictDialogInactiveButton = "";
        }

        public final ConflictDialog build() {
            return new ConflictDialog(this.context, this.names, this.conflictDialogTitle, this.conflictDialogMessage, this.conflictDialogActiveButton, this.conflictDialogInactiveButton, this.shouldShowRemoveAndProceed, this.onRemoveAndProceed, this.onChooseAnotherExperience, null);
        }

        public final String getConflictDialogActiveButton() {
            return this.conflictDialogActiveButton;
        }

        public final String getConflictDialogInactiveButton() {
            return this.conflictDialogInactiveButton;
        }

        public final String getConflictDialogMessage() {
            return this.conflictDialogMessage;
        }

        public final String getConflictDialogTitle() {
            return this.conflictDialogTitle;
        }

        public final List<String> getNames() {
            return this.names;
        }

        public final Function0 getOnChooseAnotherExperience() {
            return this.onChooseAnotherExperience;
        }

        public final Function0 getOnRemoveAndProceed() {
            return this.onRemoveAndProceed;
        }

        public final boolean getShouldShowRemoveAndProceed() {
            return this.shouldShowRemoveAndProceed;
        }

        public final void setConflictDialogActiveButton(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.conflictDialogActiveButton = str;
        }

        public final void setConflictDialogInactiveButton(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.conflictDialogInactiveButton = str;
        }

        public final void setConflictDialogMessage(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.conflictDialogMessage = str;
        }

        public final void setConflictDialogTitle(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.conflictDialogTitle = str;
        }

        public final void setNames(List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.names = list;
        }

        public final void setOnChooseAnotherExperience(Function0 function0) {
            Intrinsics.checkNotNullParameter(function0, "<set-?>");
            this.onChooseAnotherExperience = function0;
        }

        public final void setOnRemoveAndProceed(Function0 function0) {
            Intrinsics.checkNotNullParameter(function0, "<set-?>");
            this.onRemoveAndProceed = function0;
        }

        public final void setShouldShowRemoveAndProceed(boolean z) {
            this.shouldShowRemoveAndProceed = z;
        }
    }

    private ConflictDialog(Context context, List<String> list, String str, String str2, String str3, String str4, boolean z, Function0 function0, Function0 function1) {
        super(context);
        this.names = list;
        this.conflictDialogTitle = str;
        this.conflictDialogMessage = str2;
        this.conflictDialogActiveButton = str3;
        this.conflictDialogInactiveButton = str4;
        this.shouldShowRemoveAndProceed = z;
        this.onRemoveAndProceed = function0;
        this.onChooseAnotherExperience = function1;
    }

    public /* synthetic */ ConflictDialog(Context context, List list, String str, String str2, String str3, String str4, boolean z, Function0 function0, Function0 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, list, str, str2, str3, str4, z, function0, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence onCreate$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "• " + it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onCreate$lambda$1(ConflictDialog conflictDialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        conflictDialog.onRemoveAndProceed.mo3339invoke();
        conflictDialog.dismiss();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onCreate$lambda$2(ConflictDialog conflictDialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        conflictDialog.onChooseAnotherExperience.mo3339invoke();
        conflictDialog.dismiss();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        View decorView;
        super.onCreate(savedInstanceState);
        ShdrChooseAnExperienceConflictDialogBinding shdrChooseAnExperienceConflictDialogBindingInflate = ShdrChooseAnExperienceConflictDialogBinding.inflate(getLayoutInflater());
        this.binding = shdrChooseAnExperienceConflictDialogBindingInflate;
        ShdrChooseAnExperienceConflictDialogBinding shdrChooseAnExperienceConflictDialogBinding = null;
        if (shdrChooseAnExperienceConflictDialogBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrChooseAnExperienceConflictDialogBindingInflate = null;
        }
        setContentView(shdrChooseAnExperienceConflictDialogBindingInflate.getRoot());
        setCanceledOnTouchOutside(false);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        Window window2 = getWindow();
        if (window2 != null && (decorView = window2.getDecorView()) != null) {
            decorView.setPadding(0, 0, 0, 0);
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(this.names, "\n", null, null, 0, null, new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.dialog.ConflictDialog$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConflictDialog.onCreate$lambda$0((String) obj);
            }
        }, 30, null);
        ShdrChooseAnExperienceConflictDialogBinding shdrChooseAnExperienceConflictDialogBinding2 = this.binding;
        if (shdrChooseAnExperienceConflictDialogBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrChooseAnExperienceConflictDialogBinding2 = null;
        }
        shdrChooseAnExperienceConflictDialogBinding2.namesTv.setText(strJoinToString$default);
        ShdrChooseAnExperienceConflictDialogBinding shdrChooseAnExperienceConflictDialogBinding3 = this.binding;
        if (shdrChooseAnExperienceConflictDialogBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrChooseAnExperienceConflictDialogBinding3 = null;
        }
        shdrChooseAnExperienceConflictDialogBinding3.titleText.setText(this.conflictDialogTitle);
        ShdrChooseAnExperienceConflictDialogBinding shdrChooseAnExperienceConflictDialogBinding4 = this.binding;
        if (shdrChooseAnExperienceConflictDialogBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrChooseAnExperienceConflictDialogBinding4 = null;
        }
        shdrChooseAnExperienceConflictDialogBinding4.messageText.setText(this.conflictDialogMessage);
        ShdrChooseAnExperienceConflictDialogBinding shdrChooseAnExperienceConflictDialogBinding5 = this.binding;
        if (shdrChooseAnExperienceConflictDialogBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrChooseAnExperienceConflictDialogBinding5 = null;
        }
        shdrChooseAnExperienceConflictDialogBinding5.removeAndProceed.setText(this.conflictDialogActiveButton);
        ShdrChooseAnExperienceConflictDialogBinding shdrChooseAnExperienceConflictDialogBinding6 = this.binding;
        if (shdrChooseAnExperienceConflictDialogBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrChooseAnExperienceConflictDialogBinding6 = null;
        }
        shdrChooseAnExperienceConflictDialogBinding6.chooseAnotherExperience.setText(this.conflictDialogInactiveButton);
        if (this.shouldShowRemoveAndProceed) {
            ShdrChooseAnExperienceConflictDialogBinding shdrChooseAnExperienceConflictDialogBinding7 = this.binding;
            if (shdrChooseAnExperienceConflictDialogBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                shdrChooseAnExperienceConflictDialogBinding7 = null;
            }
            shdrChooseAnExperienceConflictDialogBinding7.removeAndProceed.setVisibility(0);
            ShdrChooseAnExperienceConflictDialogBinding shdrChooseAnExperienceConflictDialogBinding8 = this.binding;
            if (shdrChooseAnExperienceConflictDialogBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                shdrChooseAnExperienceConflictDialogBinding8 = null;
            }
            shdrChooseAnExperienceConflictDialogBinding8.removeAndProceed.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.dialog.ConflictDialog$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ConflictDialog.onCreate$lambda$1(this.f$0, view);
                }
            });
        } else {
            ShdrChooseAnExperienceConflictDialogBinding shdrChooseAnExperienceConflictDialogBinding9 = this.binding;
            if (shdrChooseAnExperienceConflictDialogBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                shdrChooseAnExperienceConflictDialogBinding9 = null;
            }
            shdrChooseAnExperienceConflictDialogBinding9.removeAndProceed.setVisibility(8);
        }
        ShdrChooseAnExperienceConflictDialogBinding shdrChooseAnExperienceConflictDialogBinding10 = this.binding;
        if (shdrChooseAnExperienceConflictDialogBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            shdrChooseAnExperienceConflictDialogBinding = shdrChooseAnExperienceConflictDialogBinding10;
        }
        shdrChooseAnExperienceConflictDialogBinding.chooseAnotherExperience.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.dialog.ConflictDialog$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConflictDialog.onCreate$lambda$2(this.f$0, view);
            }
        });
    }
}
