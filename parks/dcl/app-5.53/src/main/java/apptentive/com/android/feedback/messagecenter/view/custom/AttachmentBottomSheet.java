package apptentive.com.android.feedback.messagecenter.view.custom;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import apptentive.com.android.feedback.messagecenter.R;
import apptentive.com.android.feedback.messagecenter.view.ImagePreviewActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.textview.MaterialTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttachmentBottomSheet.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ&\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0007H\u0016J\u001a\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u0007H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/custom/AttachmentBottomSheet;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "fileName", "", "filePath", "onDeleteCallback", "Lkotlin/Function0;", "", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "deleteButton", "Lapptentive/com/android/feedback/messagecenter/view/custom/TextViewButton;", "previewButton", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onViewCreated", "view", "setOnClickListeners", "Companion", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AttachmentBottomSheet extends BottomSheetDialogFragment {
    private static final String APPTENTIVE_ATTACHMENT_BOTTOMSHEET = "apptentive.attachment.bottomsheet";
    public static final String APPTENTIVE_ATTACHMENT_BOTTOMSHEET_FILENAME = "apptentive.attachment.bottomsheet.filename";
    public static final String APPTENTIVE_ATTACHMENT_BOTTOMSHEET_FILEPATH = "apptentive.attachment.bottomsheet.filepath";
    public static final String APPTENTIVE_ATTACHMENT_BOTTOMSHEET_TAG = "apptentive.attachment.bottomsheet.tag";
    private TextViewButton deleteButton;
    private final String fileName;
    private final String filePath;
    private final Function0<Unit> onDeleteCallback;
    private TextViewButton previewButton;

    public AttachmentBottomSheet(String str, String str2, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "onDeleteCallback");
        this.fileName = str;
        this.filePath = str2;
        this.onDeleteCallback = function0;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.apptentive_handle_attachment_bottomsheet, container, false);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Object parent = requireView().getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(requireView().parent as View)");
        bottomSheetBehaviorFrom.setState(3);
        Object objFindViewById = view.findViewById(R.id.apptentive_preview_attachment_button);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "view.findViewById(R.id.a…review_attachment_button)");
        this.previewButton = (TextViewButton) objFindViewById;
        Object objFindViewById2 = view.findViewById(R.id.apptentive_remove_attachment_button);
        Intrinsics.checkNotNullExpressionValue(objFindViewById2, "view.findViewById(R.id.a…remove_attachment_button)");
        this.deleteButton = (TextViewButton) objFindViewById2;
        setOnClickListeners();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View] */
    private final void setOnClickListeners() {
        MaterialTextView materialTextView = this.previewButton;
        ?? r1 = 0;
        if (materialTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewButton");
            materialTextView = null;
        }
        materialTextView.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.messagecenter.view.custom.AttachmentBottomSheet$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AttachmentBottomSheet.setOnClickListeners$lambda$1(this.f$0, view);
            }
        });
        TextViewButton textViewButton = this.deleteButton;
        if (textViewButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deleteButton");
        } else {
            r1 = textViewButton;
        }
        r1.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.messagecenter.view.custom.AttachmentBottomSheet$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AttachmentBottomSheet.setOnClickListeners$lambda$2(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOnClickListeners$lambda$1(AttachmentBottomSheet attachmentBottomSheet, View view) {
        Intrinsics.checkNotNullParameter(attachmentBottomSheet, "this$0");
        Context context = attachmentBottomSheet.getContext();
        if (context != null) {
            Intent intent = new Intent(attachmentBottomSheet.getContext(), (Class<?>) ImagePreviewActivity.class);
            intent.putExtra(APPTENTIVE_ATTACHMENT_BOTTOMSHEET_FILENAME, attachmentBottomSheet.fileName);
            intent.putExtra(APPTENTIVE_ATTACHMENT_BOTTOMSHEET_FILEPATH, attachmentBottomSheet.filePath);
            context.startActivity(intent);
        }
        attachmentBottomSheet.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOnClickListeners$lambda$2(AttachmentBottomSheet attachmentBottomSheet, View view) {
        Intrinsics.checkNotNullParameter(attachmentBottomSheet, "this$0");
        attachmentBottomSheet.onDeleteCallback.invoke();
        attachmentBottomSheet.dismiss();
    }

    public void onPause() {
        dismiss();
        super/*androidx.fragment.app.Fragment*/.onPause();
    }
}
