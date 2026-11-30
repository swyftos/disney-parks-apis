package apptentive.com.android.feedback.messagecenter.view;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.ApptentiveActivityInfo;
import apptentive.com.android.feedback.messagecenter.R;
import apptentive.com.android.feedback.messagecenter.view.custom.AttachmentBottomSheet;
import apptentive.com.android.feedback.messagecenter.view.custom.SimpleTouchImageView;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.textview.MaterialTextView;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/ImagePreviewActivity;", "Lapptentive/com/android/ui/b;", "Lapptentive/com/android/feedback/ApptentiveActivityInfo;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "Landroid/app/Activity;", "getApptentiveActivityInfo", "()Landroid/app/Activity;", "Landroid/view/View;", "root", "Landroid/view/View;", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ImagePreviewActivity extends apptentive.com.android.ui.b implements ApptentiveActivityInfo {
    private View root;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(ImagePreviewActivity imagePreviewActivity, View view) {
        Intrinsics.checkNotNullParameter(imagePreviewActivity, "this$0");
        imagePreviewActivity.getOnBackPressedDispatcher().l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // apptentive.com.android.feedback.ApptentiveActivityInfo
    @NotNull
    public Activity getApptentiveActivityInfo() {
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // apptentive.com.android.ui.b
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.apptentive_activity_attachment_preview);
        View viewFindViewById = findViewById(R.id.apptentive_attachment_preview_root);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById<View>(R.id.…_attachment_preview_root)");
        this.root = viewFindViewById;
        MaterialToolbar materialToolbarFindViewById = findViewById(R.id.apptentive_attachment_preview_toolbar);
        Intrinsics.checkNotNullExpressionValue(materialToolbarFindViewById, "findViewById(R.id.appten…tachment_preview_toolbar)");
        MaterialToolbar materialToolbar = materialToolbarFindViewById;
        MaterialTextView materialTextViewFindViewById = findViewById(R.id.apptentive_attachment_preview_title);
        Intrinsics.checkNotNullExpressionValue(materialTextViewFindViewById, "findViewById(R.id.appten…attachment_preview_title)");
        MaterialTextView materialTextView = materialTextViewFindViewById;
        String stringExtra = getIntent().getStringExtra(AttachmentBottomSheet.APPTENTIVE_ATTACHMENT_BOTTOMSHEET_FILENAME);
        if (stringExtra == null) {
            stringExtra = "";
        }
        setTitle(stringExtra);
        materialToolbar.setTitle("");
        materialTextView.setText(stringExtra);
        setSupportActionBar(materialToolbar);
        materialToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.messagecenter.view.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImagePreviewActivity.onCreate$lambda$0(this.a, view);
            }
        });
        String stringExtra2 = getIntent().getStringExtra(AttachmentBottomSheet.APPTENTIVE_ATTACHMENT_BOTTOMSHEET_FILEPATH);
        String str = stringExtra2 != null ? stringExtra2 : "";
        Object objFindViewById = findViewById(R.id.apptentive_attachment_preview_image);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(R.id.appten…attachment_preview_image)");
        ((SimpleTouchImageView) objFindViewById).setImageURI(Uri.fromFile(new File(str)));
        View view = this.root;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            view = null;
        }
        applyWindowInsets(view);
    }

    protected void onResume() {
        super/*androidx.fragment.app.r*/.onResume();
        Apptentive.registerApptentiveActivityInfoCallback(this);
    }
}
