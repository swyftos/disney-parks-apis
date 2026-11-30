package com.disney.commerce.hkdlcommercelib.view.genericpopup;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.n;
import androidx.fragment.app.r;
import androidx.fragment.app.x;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceGenericPopUpDialogBinding;
import com.disney.wdpro.support.views.HyperionButton;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p4.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\u000b*\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/view/genericpopup/GenericPopUpDialogFragment;", "Landroidx/appcompat/app/n;", "Lcom/disney/commerce/hkdlcommercelib/view/genericpopup/GenericPopUpDialogDisplayModel;", "displayModel", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/view/genericpopup/GenericPopUpDialogDisplayModel;)V", "Landroid/app/Dialog;", "dialog", C4Constants.LogDomain.DEFAULT, "applyWindowStyle", "(Landroid/app/Dialog;)V", C4Constants.LogDomain.DEFAULT, "hasOnlyConfirmAction", "(Lcom/disney/commerce/hkdlcommercelib/view/genericpopup/GenericPopUpDialogDisplayModel;)Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onStart", "()V", "Lcom/disney/commerce/hkdlcommercelib/view/genericpopup/GenericPopUpDialogDisplayModel;", "getDisplayModel", "()Lcom/disney/commerce/hkdlcommercelib/view/genericpopup/GenericPopUpDialogDisplayModel;", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceGenericPopUpDialogBinding;", "binding", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceGenericPopUpDialogBinding;", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nGenericPopUpDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericPopUpDialogFragment.kt\ncom/disney/commerce/hkdlcommercelib/view/genericpopup/GenericPopUpDialogFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n*L\n1#1,144:1\n257#2,2:145\n257#2,2:147\n257#2,2:149\n257#2,2:151\n257#2,2:153\n1#3:155\n27#4:156\n*S KotlinDebug\n*F\n+ 1 GenericPopUpDialogFragment.kt\ncom/disney/commerce/hkdlcommercelib/view/genericpopup/GenericPopUpDialogFragment\n*L\n51#1:145,2\n57#1:147,2\n66#1:149,2\n82#1:151,2\n105#1:153,2\n134#1:156\n*E\n"})
public final class GenericPopUpDialogFragment extends n implements TraceFieldInterface {
    public static final String ARGUMENT_REQUEST_KEY = "REQUEST_KEY";
    public static final String RESULT_KEY_CLICK_CONFIRM = "RESULT_KEY_CLICK_CONFIRM";
    public static final String RESULT_KEY_POP_UP_TYPE = "RESULT_KEY_POP_UP_TYPE";
    public Trace _nr_trace;
    private CommerceGenericPopUpDialogBinding binding;
    private final GenericPopUpDialogDisplayModel displayModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/view/genericpopup/GenericPopUpDialogFragment$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "ARGUMENT_REQUEST_KEY", C4Constants.LogDomain.DEFAULT, GenericPopUpDialogFragment.RESULT_KEY_POP_UP_TYPE, GenericPopUpDialogFragment.RESULT_KEY_CLICK_CONFIRM, "newInstance", "Lcom/disney/commerce/hkdlcommercelib/view/genericpopup/GenericPopUpDialogFragment;", "requestKey", "displayModel", "Lcom/disney/commerce/hkdlcommercelib/view/genericpopup/GenericPopUpDialogDisplayModel;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GenericPopUpDialogFragment newInstance(String requestKey, GenericPopUpDialogDisplayModel displayModel) {
            Intrinsics.checkNotNullParameter(requestKey, "requestKey");
            Intrinsics.checkNotNullParameter(displayModel, "displayModel");
            GenericPopUpDialogFragment genericPopUpDialogFragment = new GenericPopUpDialogFragment(displayModel);
            Bundle bundle = new Bundle();
            bundle.putString(GenericPopUpDialogFragment.ARGUMENT_REQUEST_KEY, requestKey);
            genericPopUpDialogFragment.setArguments(bundle);
            genericPopUpDialogFragment.setCancelable(false);
            return genericPopUpDialogFragment;
        }

        private Companion() {
        }
    }

    public GenericPopUpDialogFragment(GenericPopUpDialogDisplayModel genericPopUpDialogDisplayModel) {
        Intrinsics.checkNotNullParameter(genericPopUpDialogDisplayModel, "displayModel");
        this.displayModel = genericPopUpDialogDisplayModel;
    }

    private final void applyWindowStyle(Dialog dialog) {
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setGravity(17);
            window.setBackgroundDrawable(new ColorDrawable(androidx.core.content.a.getColor(dialog.getContext(), this.displayModel.getOverlayColor())));
            window.setDimAmount(BitmapDescriptorFactory.HUE_RED);
            window.getDecorView().setPadding(0, 0, 0, 0);
        }
    }

    private final boolean hasOnlyConfirmAction(GenericPopUpDialogDisplayModel genericPopUpDialogDisplayModel) {
        return genericPopUpDialogDisplayModel.getLeftButtonText() == null && genericPopUpDialogDisplayModel.getConfirmButtonText() != null && genericPopUpDialogDisplayModel.getBottomButtonText() == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$0$2$0(GenericPopUpDialogFragment genericPopUpDialogFragment, String str, View view) {
        x.a(genericPopUpDialogFragment, str, e.a(new Pair[]{TuplesKt.to(RESULT_KEY_CLICK_CONFIRM, Boolean.FALSE), TuplesKt.to(RESULT_KEY_POP_UP_TYPE, genericPopUpDialogFragment.displayModel.getType())}));
        genericPopUpDialogFragment.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$0$3$0(GenericPopUpDialogFragment genericPopUpDialogFragment, String str, View view) {
        x.a(genericPopUpDialogFragment, str, e.a(new Pair[]{TuplesKt.to(RESULT_KEY_CLICK_CONFIRM, Boolean.TRUE), TuplesKt.to(RESULT_KEY_POP_UP_TYPE, genericPopUpDialogFragment.displayModel.getType())}));
        genericPopUpDialogFragment.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$0$4$0(GenericPopUpDialogFragment genericPopUpDialogFragment, String str, View view) {
        x.a(genericPopUpDialogFragment, str, e.a(new Pair[]{TuplesKt.to(RESULT_KEY_CLICK_CONFIRM, Boolean.FALSE), TuplesKt.to(RESULT_KEY_POP_UP_TYPE, genericPopUpDialogFragment.displayModel.getType())}));
        genericPopUpDialogFragment.dismiss();
    }

    public final GenericPopUpDialogDisplayModel getDisplayModel() {
        return this.displayModel;
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        final String string;
        r activity = getActivity();
        if (activity == null) {
            throw new IllegalStateException("Activity cannot be null");
        }
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString(ARGUMENT_REQUEST_KEY)) == null) {
            string = C4Constants.LogDomain.DEFAULT;
        }
        CommerceGenericPopUpDialogBinding commerceGenericPopUpDialogBindingInflate = CommerceGenericPopUpDialogBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(commerceGenericPopUpDialogBindingInflate, "inflate(...)");
        this.binding = commerceGenericPopUpDialogBindingInflate;
        Dialog dialog = new Dialog(activity);
        CommerceGenericPopUpDialogBinding commerceGenericPopUpDialogBinding = this.binding;
        CommerceGenericPopUpDialogBinding commerceGenericPopUpDialogBinding2 = null;
        if (commerceGenericPopUpDialogBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            commerceGenericPopUpDialogBinding = null;
        }
        dialog.setContentView((View) commerceGenericPopUpDialogBinding.getRoot());
        dialog.setCanceledOnTouchOutside(false);
        CommerceGenericPopUpDialogBinding commerceGenericPopUpDialogBinding3 = this.binding;
        if (commerceGenericPopUpDialogBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            commerceGenericPopUpDialogBinding3 = null;
        }
        TextView textView = commerceGenericPopUpDialogBinding3.title;
        textView.setImportantForAccessibility(1);
        textView.setContentDescription(this.displayModel.getTitleContentDescription());
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(this.displayModel.getTitle() != null ? 0 : 8);
        textView.setText(this.displayModel.getTitle());
        CommerceGenericPopUpDialogBinding commerceGenericPopUpDialogBinding4 = this.binding;
        if (commerceGenericPopUpDialogBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            commerceGenericPopUpDialogBinding4 = null;
        }
        RecyclerView recyclerView = commerceGenericPopUpDialogBinding4.recyclerView;
        recyclerView.setImportantForAccessibility(1);
        recyclerView.setContentDescription(this.displayModel.getContentListContentDescription());
        Intrinsics.checkNotNull(recyclerView);
        recyclerView.setVisibility(this.displayModel.getContentList() != null ? 0 : 8);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        TextAdapter textAdapter = new TextAdapter();
        List<CharSequence> contentList = this.displayModel.getContentList();
        if (contentList == null) {
            contentList = CollectionsKt.emptyList();
        }
        textAdapter.setTextList(contentList);
        recyclerView.setAdapter(textAdapter);
        CommerceGenericPopUpDialogBinding commerceGenericPopUpDialogBinding5 = this.binding;
        if (commerceGenericPopUpDialogBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            commerceGenericPopUpDialogBinding5 = null;
        }
        HyperionButton hyperionButton = commerceGenericPopUpDialogBinding5.leftButton;
        hyperionButton.setImportantForAccessibility(1);
        hyperionButton.setContentDescription(this.displayModel.getLeftButtonContentDescription());
        Intrinsics.checkNotNull(hyperionButton);
        hyperionButton.setVisibility(this.displayModel.getLeftButtonText() != null ? 0 : 8);
        hyperionButton.setText(this.displayModel.getLeftButtonText());
        hyperionButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.view.genericpopup.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GenericPopUpDialogFragment.onCreateDialog$lambda$0$2$0(this.a, string, view);
            }
        });
        CommerceGenericPopUpDialogBinding commerceGenericPopUpDialogBinding6 = this.binding;
        if (commerceGenericPopUpDialogBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            commerceGenericPopUpDialogBinding6 = null;
        }
        HyperionButton hyperionButton2 = commerceGenericPopUpDialogBinding6.confirmButton;
        hyperionButton2.setImportantForAccessibility(1);
        hyperionButton2.setContentDescription(this.displayModel.getConfirmButtonContentDescription());
        Intrinsics.checkNotNull(hyperionButton2);
        hyperionButton2.setVisibility(this.displayModel.getConfirmButtonText() != null ? 0 : 8);
        hyperionButton2.setText(this.displayModel.getConfirmButtonText());
        if (hasOnlyConfirmAction(this.displayModel)) {
            hyperionButton2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        }
        hyperionButton2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.view.genericpopup.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GenericPopUpDialogFragment.onCreateDialog$lambda$0$3$0(this.a, string, view);
            }
        });
        CommerceGenericPopUpDialogBinding commerceGenericPopUpDialogBinding7 = this.binding;
        if (commerceGenericPopUpDialogBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            commerceGenericPopUpDialogBinding2 = commerceGenericPopUpDialogBinding7;
        }
        HyperionButton hyperionButton3 = commerceGenericPopUpDialogBinding2.bottomButton;
        hyperionButton3.setImportantForAccessibility(1);
        hyperionButton3.setContentDescription(this.displayModel.getBottomButtonContentDescription());
        Intrinsics.checkNotNull(hyperionButton3);
        hyperionButton3.setVisibility(this.displayModel.getBottomButtonText() != null ? 0 : 8);
        hyperionButton3.setText(this.displayModel.getBottomButtonText());
        hyperionButton3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.view.genericpopup.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GenericPopUpDialogFragment.onCreateDialog$lambda$0$4$0(this.a, string, view);
            }
        });
        return dialog;
    }

    public void onStart() {
        super/*androidx.fragment.app.l*/.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            applyWindowStyle(dialog);
        }
    }

    protected void onStop() {
        super/*androidx.fragment.app.l*/.onStop();
    }
}
