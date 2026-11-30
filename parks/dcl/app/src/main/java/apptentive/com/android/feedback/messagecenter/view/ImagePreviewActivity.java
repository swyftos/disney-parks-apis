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
import apptentive.com.android.ui.ApptentiveActivity;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.textview.MaterialTextView;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImagePreviewActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\n\u001a\u00020\u0007H\u0014¨\u0006\u000b"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/ImagePreviewActivity;", "Lapptentive/com/android/ui/ApptentiveActivity;", "Lapptentive/com/android/feedback/ApptentiveActivityInfo;", "()V", "getApptentiveActivityInfo", "Landroid/app/Activity;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ImagePreviewActivity extends ApptentiveActivity implements ApptentiveActivityInfo {
    @Override // apptentive.com.android.feedback.ApptentiveActivityInfo
    public Activity getApptentiveActivityInfo() {
        return this;
    }

    @Override // apptentive.com.android.ui.ApptentiveActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.apptentive_activity_attachment_preview);
        View viewFindViewById = findViewById(R.id.apptentive_attachment_preview_toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.appten…tachment_preview_toolbar)");
        MaterialToolbar materialToolbar = (MaterialToolbar) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.apptentive_attachment_preview_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.appten…attachment_preview_title)");
        MaterialTextView materialTextView = (MaterialTextView) viewFindViewById2;
        String stringExtra = getIntent().getStringExtra(AttachmentBottomSheet.APPTENTIVE_ATTACHMENT_BOTTOMSHEET_FILENAME);
        if (stringExtra == null) {
            stringExtra = "";
        }
        setTitle(stringExtra);
        materialToolbar.setTitle("");
        materialTextView.setText(stringExtra);
        setSupportActionBar(materialToolbar);
        materialToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.messagecenter.view.ImagePreviewActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImagePreviewActivity.onCreate$lambda$0(this.f$0, view);
            }
        });
        String stringExtra2 = getIntent().getStringExtra(AttachmentBottomSheet.APPTENTIVE_ATTACHMENT_BOTTOMSHEET_FILEPATH);
        String str = stringExtra2 != null ? stringExtra2 : "";
        View viewFindViewById3 = findViewById(R.id.apptentive_attachment_preview_image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(R.id.appten…attachment_preview_image)");
        Uri uriFromFile = Uri.fromFile(new File(str));
        Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(this)");
        ((SimpleTouchImageView) viewFindViewById3).setImageURI(uriFromFile);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(ImagePreviewActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onBackPressed();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Apptentive.registerApptentiveActivityInfoCallback(this);
    }
}
