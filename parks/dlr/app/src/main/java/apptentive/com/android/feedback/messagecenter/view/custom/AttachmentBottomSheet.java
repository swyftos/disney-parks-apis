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
import com.google.android.material.textview.MaterialTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u000bR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0019R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001d¨\u0006 "}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/custom/AttachmentBottomSheet;", "Lcom/google/android/material/bottomsheet/b;", "", "fileName", "filePath", "Lkotlin/Function0;", "", "onDeleteCallback", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "setOnClickListeners", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onPause", "Ljava/lang/String;", "Lkotlin/jvm/functions/Function0;", "Lapptentive/com/android/feedback/messagecenter/view/custom/TextViewButton;", "previewButton", "Lapptentive/com/android/feedback/messagecenter/view/custom/TextViewButton;", "deleteButton", "Companion", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AttachmentBottomSheet extends com.google.android.material.bottomsheet.b {

    @NotNull
    private static final String APPTENTIVE_ATTACHMENT_BOTTOMSHEET = "apptentive.attachment.bottomsheet";

    @NotNull
    public static final String APPTENTIVE_ATTACHMENT_BOTTOMSHEET_FILENAME = "apptentive.attachment.bottomsheet.filename";

    @NotNull
    public static final String APPTENTIVE_ATTACHMENT_BOTTOMSHEET_FILEPATH = "apptentive.attachment.bottomsheet.filepath";

    @NotNull
    public static final String APPTENTIVE_ATTACHMENT_BOTTOMSHEET_TAG = "apptentive.attachment.bottomsheet.tag";
    private TextViewButton deleteButton;

    @Nullable
    private final String fileName;

    @Nullable
    private final String filePath;

    @NotNull
    private final Function0<Unit> onDeleteCallback;
    private TextViewButton previewButton;

    public AttachmentBottomSheet(@Nullable String str, @Nullable String str2, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "onDeleteCallback");
        this.fileName = str;
        this.filePath = str2;
        this.onDeleteCallback = function0;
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
        materialTextView.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.messagecenter.view.custom.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AttachmentBottomSheet.setOnClickListeners$lambda$1(this.a, view);
            }
        });
        TextViewButton textViewButton = this.deleteButton;
        if (textViewButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deleteButton");
        } else {
            r1 = textViewButton;
        }
        r1.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.messagecenter.view.custom.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AttachmentBottomSheet.setOnClickListeners$lambda$2(this.a, view);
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

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.apptentive_handle_attachment_bottomsheet, container, false);
    }

    public void onPause() {
        dismiss();
        super/*androidx.fragment.app.Fragment*/.onPause();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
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
}
