package apptentive.com.android.feedback.messagecenter.view.custom;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import apptentive.com.android.feedback.messagecenter.R;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0010\u001a\u00020\u000eJ\u0006\u0010\u0011\u001a\u00020\u000eJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u000eJ\u000e\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u000eJ\u000e\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u000eJ\u000e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u000eR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/custom/ProfileView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "emailEditText", "Lcom/google/android/material/textfield/TextInputEditText;", "emailInputLayout", "Lcom/google/android/material/textfield/TextInputLayout;", "nameEditText", "nameInputLayout", "profileEmail", "", "profileName", "getEmail", "getName", "setEmailError", "", "value", "", "setEmailHint", "hint", "setNameError", "setNameHint", "updateEmail", "email", "updateName", "name", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ProfileView extends ConstraintLayout {

    @NotNull
    private TextInputEditText emailEditText;

    @NotNull
    private TextInputLayout emailInputLayout;

    @NotNull
    private TextInputEditText nameEditText;

    @NotNull
    private TextInputLayout nameInputLayout;

    @NotNull
    private String profileEmail;

    @NotNull
    private String profileName;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ProfileView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.profileName = "";
        this.profileEmail = "";
        LayoutInflater.from(context).inflate(R.layout.apptentive_message_profile, (ViewGroup) this, true);
        TextInputEditText textInputEditTextFindViewById = findViewById(R.id.apptentive_profile_name_text);
        Intrinsics.checkNotNullExpressionValue(textInputEditTextFindViewById, "findViewById(R.id.apptentive_profile_name_text)");
        this.nameEditText = textInputEditTextFindViewById;
        TextInputEditText textInputEditTextFindViewById2 = findViewById(R.id.apptentive_profile_email_text);
        Intrinsics.checkNotNullExpressionValue(textInputEditTextFindViewById2, "findViewById(R.id.apptentive_profile_email_text)");
        this.emailEditText = textInputEditTextFindViewById2;
        TextInputLayout textInputLayoutFindViewById = findViewById(R.id.apptentive_profile_name_layout);
        Intrinsics.checkNotNullExpressionValue(textInputLayoutFindViewById, "findViewById(R.id.apptentive_profile_name_layout)");
        this.nameInputLayout = textInputLayoutFindViewById;
        TextInputLayout textInputLayoutFindViewById2 = findViewById(R.id.apptentive_profile_email_layout);
        Intrinsics.checkNotNullExpressionValue(textInputLayoutFindViewById2, "findViewById(R.id.apptentive_profile_email_layout)");
        this.emailInputLayout = textInputLayoutFindViewById2;
        this.nameEditText.addTextChangedListener(new TextWatcher() { // from class: apptentive.com.android.feedback.messagecenter.view.custom.ProfileView$special$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                this.this$0.profileName = String.valueOf(s);
                this.this$0.nameInputLayout.setError((CharSequence) null);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
            }
        });
        this.emailEditText.addTextChangedListener(new TextWatcher() { // from class: apptentive.com.android.feedback.messagecenter.view.custom.ProfileView$special$$inlined$addTextChangedListener$default$2
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                this.this$0.profileEmail = String.valueOf(s);
                this.this$0.emailInputLayout.setError((CharSequence) null);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
            }
        });
    }

    @NotNull
    /* JADX INFO: renamed from: getEmail, reason: from getter */
    public final String getProfileEmail() {
        return this.profileEmail;
    }

    @NotNull
    /* JADX INFO: renamed from: getName, reason: from getter */
    public final String getProfileName() {
        return this.profileName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setEmailError(boolean value) {
        if (!value) {
            this.emailInputLayout.setError((CharSequence) null);
        } else {
            this.emailInputLayout.setError((CharSequence) null);
            this.emailInputLayout.setError(getContext().getString(R.string.apptentive_email_validation_error));
        }
    }

    public final void setEmailHint(@NotNull String hint) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        this.emailInputLayout.setHint(hint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setNameError(boolean value) {
        if (value) {
            this.nameInputLayout.setError(getContext().getString(R.string.apptentive_email_validation_error));
        } else {
            this.nameInputLayout.setError((CharSequence) null);
        }
    }

    public final void setNameHint(@NotNull String hint) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        this.nameInputLayout.setHint(hint);
    }

    public final void updateEmail(@NotNull String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        this.emailEditText.setText(email);
        this.profileEmail = email;
    }

    public final void updateName(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.nameEditText.setText(name);
        this.profileName = name;
    }

    public /* synthetic */ ProfileView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }
}
