package com.disney.wdpro.support.linking;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.support.activities.f;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0017\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/support/linking/CameraActivity;", "Lcom/disney/wdpro/support/activities/f;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "useThirdLevelAnimation", "()Z", "Companion", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class CameraActivity extends f {

    @NotNull
    public static final String CAMERA_ACTIVITY_RESULT = "CODE_RESULT";
    public static final int CAMERA_ACTIVITY_RESULT_CODE_OK = 0;

    @NotNull
    public static final String CAMERA_TITLE_KEY = "cameraTitleKey";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final int CAMERA_ACTIVITY_CODE = 999;

    /* JADX INFO: renamed from: com.disney.wdpro.support.linking.CameraActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/support/linking/CameraActivity$a;", "", "<init>", "()V", "", "cameraTitle", "lookingMessage", "confirmationMessage", "confirmationIcon", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)Landroid/content/Intent;", "", "CAMERA_ACTIVITY_CODE", "I", "b", "()I", "CAMERA_ACTIVITY_RESULT_CODE_OK", "CAMERA_ACTIVITY_RESULT", "Ljava/lang/String;", "CAMERA_TITLE_KEY", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent a(@NotNull String cameraTitle, @NotNull String lookingMessage, @NotNull String confirmationMessage, @NotNull String confirmationIcon, @NotNull Context context) {
            Intrinsics.checkNotNullParameter(cameraTitle, "cameraTitle");
            Intrinsics.checkNotNullParameter(lookingMessage, "lookingMessage");
            Intrinsics.checkNotNullParameter(confirmationMessage, "confirmationMessage");
            Intrinsics.checkNotNullParameter(confirmationIcon, "confirmationIcon");
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) CameraActivity.class);
            intent.putExtra(CameraActivity.CAMERA_TITLE_KEY, cameraTitle);
            intent.putExtra(a.LOOKING_MESSAGE_KEY, lookingMessage);
            intent.putExtra(a.CONFIRMATION_MESSAGE_KEY, confirmationMessage);
            intent.putExtra(a.CONFIRMATION_ICON_KEY, confirmationIcon);
            return intent;
        }

        public final int b() {
            return CameraActivity.CAMERA_ACTIVITY_CODE;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.activities.f
    protected void onCreate(@Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            ((d) this).navigator.v(a.INSTANCE.a(getIntent().getStringExtra(a.LOOKING_MESSAGE_KEY), getIntent().getStringExtra(a.CONFIRMATION_MESSAGE_KEY), getIntent().getStringExtra(a.CONFIRMATION_ICON_KEY))).m().navigate();
        }
        String stringExtra = getIntent().getStringExtra(CAMERA_TITLE_KEY);
        if (stringExtra != null) {
            getStackComponent().c(stringExtra);
        }
    }

    @Override // com.disney.wdpro.support.activities.f
    public boolean useThirdLevelAnimation() {
        return false;
    }
}
