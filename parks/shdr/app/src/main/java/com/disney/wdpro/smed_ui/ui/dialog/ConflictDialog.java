package com.disney.wdpro.smed_ui.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.disney.wdpro.smed_ui.create_party.model.ConflictType;
import com.disney.wdpro.smed_ui.databinding.DialogConfirmConflictBinding;
import com.disney.wdpro.smed_ui.service.model.ConflictMember;
import com.disney.wdpro.smed_ui.utils.Utils;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.acp.ACPUtils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B5\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u000bH\u0002J\u0016\u0010\u0014\u001a\u00020\u00152\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/dialog/ConflictDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "conflicts", "", "Lcom/disney/wdpro/smed_ui/service/model/ConflictMember;", "backToPartyButtonClickListener", "Lkotlin/Function0;", "", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/support/acp/ACPUtils;Ljava/util/List;Lkotlin/jvm/functions/Function0;)V", "binding", "Lcom/disney/wdpro/smed_ui/databinding/DialogConfirmConflictBinding;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setConflictMessage", "getDisplayName", "", "Builder", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ConflictDialog extends Dialog {
    private final ACPUtils acpUtils;
    private final Function0 backToPartyButtonClickListener;
    private DialogConfirmConflictBinding binding;
    private final List<ConflictMember> conflicts;
    private final Context context;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/dialog/ConflictDialog$Builder;", "", "context", "Landroid/content/Context;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/support/acp/ACPUtils;)V", "conflicts", "", "Lcom/disney/wdpro/smed_ui/service/model/ConflictMember;", "getConflicts", "()Ljava/util/List;", "setConflicts", "(Ljava/util/List;)V", "backToPartyButtonClickListener", "Lkotlin/Function0;", "", "getBackToPartyButtonClickListener", "()Lkotlin/jvm/functions/Function0;", "setBackToPartyButtonClickListener", "(Lkotlin/jvm/functions/Function0;)V", "build", "Lcom/disney/wdpro/smed_ui/ui/dialog/ConflictDialog;", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private final ACPUtils acpUtils;
        private Function0 backToPartyButtonClickListener;
        private List<ConflictMember> conflicts;
        private final Context context;

        public Builder(Context context, ACPUtils acpUtils) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
            this.context = context;
            this.acpUtils = acpUtils;
            this.conflicts = CollectionsKt.emptyList();
            this.backToPartyButtonClickListener = new Function0() { // from class: com.disney.wdpro.smed_ui.ui.dialog.ConflictDialog$Builder$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: invoke */
                public final Object mo3339invoke() {
                    return Unit.INSTANCE;
                }
            };
        }

        public final ConflictDialog build() {
            return new ConflictDialog(this.context, this.acpUtils, this.conflicts, this.backToPartyButtonClickListener, null);
        }

        public final Function0 getBackToPartyButtonClickListener() {
            return this.backToPartyButtonClickListener;
        }

        public final List<ConflictMember> getConflicts() {
            return this.conflicts;
        }

        public final void setBackToPartyButtonClickListener(Function0 function0) {
            Intrinsics.checkNotNullParameter(function0, "<set-?>");
            this.backToPartyButtonClickListener = function0;
        }

        public final void setConflicts(List<ConflictMember> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.conflicts = list;
        }
    }

    private ConflictDialog(Context context, ACPUtils aCPUtils, List<ConflictMember> list, Function0 function0) {
        super(context);
        this.context = context;
        this.acpUtils = aCPUtils;
        this.conflicts = list;
        this.backToPartyButtonClickListener = function0;
    }

    public /* synthetic */ ConflictDialog(Context context, ACPUtils aCPUtils, List list, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, aCPUtils, list, function0);
    }

    private final String getDisplayName(List<ConflictMember> conflicts) {
        return CollectionsKt.joinToString$default(conflicts, "\n", null, null, 0, null, new Function1() { // from class: com.disney.wdpro.smed_ui.ui.dialog.ConflictDialog$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConflictDialog.getDisplayName$lambda$4(this.f$0, (ConflictMember) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getDisplayName$lambda$4(ConflictDialog conflictDialog, ConflictMember it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "• " + Utils.INSTANCE.getDisplayName(conflictDialog.context, it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onCreate$lambda$0(ConflictDialog conflictDialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        conflictDialog.backToPartyButtonClickListener.mo3339invoke();
        conflictDialog.dismiss();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void setConflictMessage() {
        List<ConflictMember> list = this.conflicts;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (ConflictType.NOT_ENTERED_PARK == ConflictType.valueOf(((ConflictMember) obj).getMessage())) {
                arrayList.add(obj);
            }
        }
        List<ConflictMember> list2 = this.conflicts;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (ConflictType.REPEAT_PARTICIPANT == ConflictType.valueOf(((ConflictMember) obj2).getMessage())) {
                arrayList2.add(obj2);
            }
        }
        List<ConflictMember> list3 = this.conflicts;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list3) {
            ConflictMember conflictMember = (ConflictMember) obj3;
            if (ConflictType.NOT_ENTERED_PARK != ConflictType.valueOf(conflictMember.getMessage()) && ConflictType.REPEAT_PARTICIPANT != ConflictType.valueOf(conflictMember.getMessage())) {
                arrayList3.add(obj3);
            }
        }
        DialogConfirmConflictBinding dialogConfirmConflictBinding = null;
        if (!arrayList.isEmpty()) {
            DialogConfirmConflictBinding dialogConfirmConflictBinding2 = this.binding;
            if (dialogConfirmConflictBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogConfirmConflictBinding2 = null;
            }
            dialogConfirmConflictBinding2.notEnterParkLayout.setVisibility(0);
            DialogConfirmConflictBinding dialogConfirmConflictBinding3 = this.binding;
            if (dialogConfirmConflictBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogConfirmConflictBinding3 = null;
            }
            dialogConfirmConflictBinding3.notEnterParkTitle.setText(Utils.INSTANCE.getConfigurableConflictContent(this.context, this.acpUtils, ConflictType.NOT_ENTERED_PARK).getTitle());
            DialogConfirmConflictBinding dialogConfirmConflictBinding4 = this.binding;
            if (dialogConfirmConflictBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogConfirmConflictBinding4 = null;
            }
            dialogConfirmConflictBinding4.notEnterParkNames.setText(getDisplayName(arrayList));
        }
        if (!arrayList2.isEmpty()) {
            DialogConfirmConflictBinding dialogConfirmConflictBinding5 = this.binding;
            if (dialogConfirmConflictBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogConfirmConflictBinding5 = null;
            }
            dialogConfirmConflictBinding5.participatedLayout.setVisibility(0);
            DialogConfirmConflictBinding dialogConfirmConflictBinding6 = this.binding;
            if (dialogConfirmConflictBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogConfirmConflictBinding6 = null;
            }
            dialogConfirmConflictBinding6.participatedTitle.setText(Utils.INSTANCE.getConfigurableConflictContent(this.context, this.acpUtils, ConflictType.REPEAT_PARTICIPANT).getTitle());
            DialogConfirmConflictBinding dialogConfirmConflictBinding7 = this.binding;
            if (dialogConfirmConflictBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogConfirmConflictBinding7 = null;
            }
            dialogConfirmConflictBinding7.participatedNames.setText(getDisplayName(arrayList2));
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        DialogConfirmConflictBinding dialogConfirmConflictBinding8 = this.binding;
        if (dialogConfirmConflictBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogConfirmConflictBinding8 = null;
        }
        dialogConfirmConflictBinding8.otherLayout.setVisibility(0);
        DialogConfirmConflictBinding dialogConfirmConflictBinding9 = this.binding;
        if (dialogConfirmConflictBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogConfirmConflictBinding9 = null;
        }
        dialogConfirmConflictBinding9.otherTitle.setText(Utils.INSTANCE.getConfigurableConflictContent(this.context, this.acpUtils, ConflictType.INVALID_TICKET).getTitle());
        DialogConfirmConflictBinding dialogConfirmConflictBinding10 = this.binding;
        if (dialogConfirmConflictBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogConfirmConflictBinding = dialogConfirmConflictBinding10;
        }
        dialogConfirmConflictBinding.otherNames.setText(getDisplayName(arrayList3));
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        DialogConfirmConflictBinding dialogConfirmConflictBindingInflate = DialogConfirmConflictBinding.inflate(getLayoutInflater());
        this.binding = dialogConfirmConflictBindingInflate;
        DialogConfirmConflictBinding dialogConfirmConflictBinding = null;
        if (dialogConfirmConflictBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogConfirmConflictBindingInflate = null;
        }
        setContentView(dialogConfirmConflictBindingInflate.getRoot());
        setCanceledOnTouchOutside(false);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        if (attributes != null) {
            attributes.windowAnimations = R.style.dialogWindowAnim;
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setAttributes(attributes);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setLayout(-1, -1);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setBackgroundDrawableResource(R.color.transparent);
        }
        Window window5 = getWindow();
        if (window5 != null) {
            window5.setDimAmount(0.8f);
        }
        setConflictMessage();
        DialogConfirmConflictBinding dialogConfirmConflictBinding2 = this.binding;
        if (dialogConfirmConflictBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogConfirmConflictBinding = dialogConfirmConflictBinding2;
        }
        dialogConfirmConflictBinding.backToPartyButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.smed_ui.ui.dialog.ConflictDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConflictDialog.onCreate$lambda$0(this.f$0, view);
            }
        });
    }
}
