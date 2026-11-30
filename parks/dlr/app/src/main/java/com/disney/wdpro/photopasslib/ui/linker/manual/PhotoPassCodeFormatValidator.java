package com.disney.wdpro.photopasslib.ui.linker.manual;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.photopass.services.configuration.PhotoPassPark;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.support.input.FloatLabelTextField;
import java.util.Arrays;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u000eJ\r\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/linker/manual/PhotoPassCodeFormatValidator;", "Lcom/disney/wdpro/support/input/validation/a;", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "photoPassConfig", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "floatLabelTextField", "", "requiredLength", "<init>", "(Lcom/disney/wdpro/photopasslib/PhotoPassConfig;Lcom/disney/wdpro/support/input/FloatLabelTextField;I)V", "", "input", "", "hasBadCharacters", "(Ljava/lang/String;)Z", "isValidCode", "valid", "", "updateEditTextContentDescription", "(Z)V", "validate", "userStoppedEditing", "()V", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "I", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;", "park", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;", "userIsEditing", "Z", "lastInput", "Ljava/lang/String;", "isDisplayingValidCode", "()Z", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassCodeFormatValidator extends com.disney.wdpro.support.input.validation.a {

    @NotNull
    private static final Pattern CHARACTER_MATCHER;
    public static final int PHOTOPASS_ID_CODE_LENGTH = 19;

    @NotNull
    private static final Pattern PHOTOPASS_ID_CODE_MATCHER;
    public static final int RIDE_ID_CODE_LENGTH = 8;

    @NotNull
    private static final Pattern RIDE_ID_MATCHER;

    @NotNull
    private final FloatLabelTextField floatLabelTextField;

    @Nullable
    private String lastInput;

    @NotNull
    private final PhotoPassPark park;
    private final int requiredLength;
    private boolean userIsEditing;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u000e\u0010\r\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/linker/manual/PhotoPassCodeFormatValidator$Companion;", "", "<init>", "()V", "PHOTOPASS_ID_CODE_LENGTH", "", "RIDE_ID_CODE_LENGTH", "PHOTOPASS_ID_CODE_MATCHER", "Ljava/util/regex/Pattern;", "getPHOTOPASS_ID_CODE_MATCHER", "()Ljava/util/regex/Pattern;", "RIDE_ID_MATCHER", "getRIDE_ID_MATCHER", "CHARACTER_MATCHER", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Pattern getPHOTOPASS_ID_CODE_MATCHER() {
            return PhotoPassCodeFormatValidator.PHOTOPASS_ID_CODE_MATCHER;
        }

        @NotNull
        public final Pattern getRIDE_ID_MATCHER() {
            return PhotoPassCodeFormatValidator.RIDE_ID_MATCHER;
        }

        private Companion() {
        }
    }

    static {
        Pattern patternCompile = Pattern.compile("([A-Z0-9 ]{19})");
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        PHOTOPASS_ID_CODE_MATCHER = patternCompile;
        Pattern patternCompile2 = Pattern.compile("(^[A-Z][A-Z0-9 ]{8})");
        Intrinsics.checkNotNullExpressionValue(patternCompile2, "compile(...)");
        RIDE_ID_MATCHER = patternCompile2;
        Pattern patternCompile3 = Pattern.compile("^[A-Z0-9 ]*");
        Intrinsics.checkNotNullExpressionValue(patternCompile3, "compile(...)");
        CHARACTER_MATCHER = patternCompile3;
    }

    public PhotoPassCodeFormatValidator(@NotNull PhotoPassConfig photoPassConfig, @NotNull FloatLabelTextField floatLabelTextField, int i) {
        Intrinsics.checkNotNullParameter(photoPassConfig, "photoPassConfig");
        Intrinsics.checkNotNullParameter(floatLabelTextField, "floatLabelTextField");
        this.floatLabelTextField = floatLabelTextField;
        this.requiredLength = i;
        this.park = photoPassConfig.getParkAffiliation();
        this.userIsEditing = true;
    }

    private final boolean hasBadCharacters(String input) {
        return !CHARACTER_MATCHER.matcher(input).matches();
    }

    private final boolean isValidCode(String input) {
        PhotoPassPark photoPassPark = this.park;
        if (photoPassPark == PhotoPassPark.WDW) {
            return PHOTOPASS_ID_CODE_MATCHER.matcher(input).matches();
        }
        if (photoPassPark == PhotoPassPark.DLR) {
            return RIDE_ID_MATCHER.matcher(input).matches() || PHOTOPASS_ID_CODE_MATCHER.matcher(input).matches();
        }
        return false;
    }

    private final void updateEditTextContentDescription(boolean valid) {
        String strSeparateIdByCommasForAccessibility = PhotoPassIdFormatter.INSTANCE.separateIdByCommasForAccessibility(this.floatLabelTextField.getEditText().getText().toString());
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(this.floatLabelTextField.getContext());
        if (this.floatLabelTextField.isValid()) {
            dVar.a(R.string.editbox_accessibility);
            dVar.f(this.floatLabelTextField.getLabel());
            dVar.m(strSeparateIdByCommasForAccessibility);
        } else {
            dVar.a(R.string.alert_accessibility);
            dVar.f(this.floatLabelTextField.getErrorMessage());
            dVar.k(R.string.editbox_accessibility);
            dVar.f(strSeparateIdByCommasForAccessibility);
        }
        this.floatLabelTextField.setContentDescription(dVar.toString());
        this.floatLabelTextField.getEditText().setContentDescription(dVar.toString());
    }

    public final boolean isDisplayingValidCode() {
        return isValidCode(this.lastInput);
    }

    public final void userStoppedEditing() {
        this.userIsEditing = false;
    }

    public boolean validate(@NotNull String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        boolean z = true;
        if (!TextUtils.equals(input, this.lastInput)) {
            this.userIsEditing = true;
        }
        this.lastInput = input;
        Context context = this.floatLabelTextField.getContext();
        if (context == null) {
            return false;
        }
        boolean zHasBadCharacters = hasBadCharacters(input);
        boolean zIsValidCode = isValidCode(input);
        boolean z2 = input.length() >= this.requiredLength;
        if (zHasBadCharacters) {
            this.floatLabelTextField.setErrorMessage(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(context.getString(R.string.photo_id_invalid_characters)));
            updateEditTextContentDescription(false);
            this.floatLabelTextField.sendAccessibilityEvent(32768);
            z = false;
        } else if (!this.userIsEditing) {
            if (z2) {
                this.floatLabelTextField.setErrorMessage(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(context.getString(R.string.photo_id_invalid)));
                updateEditTextContentDescription(zIsValidCode);
                this.floatLabelTextField.sendAccessibilityEvent(32768);
            } else {
                this.floatLabelTextField.setErrorMessage(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(context.getString(R.string.photo_id_incomplete)));
                updateEditTextContentDescription(zIsValidCode);
                this.floatLabelTextField.sendAccessibilityEvent(32768);
            }
            z = zIsValidCode;
        }
        if (!z) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(context.getString(R.string.photo_pass_edit_box_alert_accessibility)), Arrays.copyOf(new Object[]{this.floatLabelTextField.getErrorMessage(), PhotoPassIdFormatter.INSTANCE.separateIdByCommasForAccessibility(this.floatLabelTextField.getText())}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            this.floatLabelTextField.announceForAccessibility(str);
        }
        return z;
    }
}
