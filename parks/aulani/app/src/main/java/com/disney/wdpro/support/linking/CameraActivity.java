package com.disney.wdpro.support.linking;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.support.activities.FoundationStackActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraActivity.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0016\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/support/linking/CameraActivity;", "Lcom/disney/wdpro/support/activities/FoundationStackActivity;", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "useThirdLevelAnimation", "", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class CameraActivity extends FoundationStackActivity {
    public static final String CAMERA_ACTIVITY_RESULT = "CODE_RESULT";
    public static final int CAMERA_ACTIVITY_RESULT_CODE_OK = 0;
    public static final String CAMERA_TITLE_KEY = "cameraTitleKey";
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int CAMERA_ACTIVITY_CODE = 999;

    @Override // com.disney.wdpro.support.activities.FoundationStackActivity
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.disney.wdpro.support.activities.FoundationStackActivity
    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.disney.wdpro.support.activities.FoundationStackActivity
    public boolean useThirdLevelAnimation() {
        return false;
    }

    /* JADX INFO: compiled from: CameraActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/support/linking/CameraActivity$Companion;", "", "()V", "CAMERA_ACTIVITY_CODE", "", "getCAMERA_ACTIVITY_CODE", "()I", "CAMERA_ACTIVITY_RESULT", "", "CAMERA_ACTIVITY_RESULT_CODE_OK", "CAMERA_TITLE_KEY", "createIntent", "Landroid/content/Intent;", "cameraTitle", "lookingMessage", "confirmationMessage", "confirmationIcon", "context", "Landroid/content/Context;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getCAMERA_ACTIVITY_CODE() {
            return CameraActivity.CAMERA_ACTIVITY_CODE;
        }

        public final Intent createIntent(String cameraTitle, String lookingMessage, String confirmationMessage, String confirmationIcon, Context context) {
            Intrinsics.checkNotNullParameter(cameraTitle, "cameraTitle");
            Intrinsics.checkNotNullParameter(lookingMessage, "lookingMessage");
            Intrinsics.checkNotNullParameter(confirmationMessage, "confirmationMessage");
            Intrinsics.checkNotNullParameter(confirmationIcon, "confirmationIcon");
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) CameraActivity.class);
            intent.putExtra(CameraActivity.CAMERA_TITLE_KEY, cameraTitle);
            intent.putExtra(CameraScanFragment.LOOKING_MESSAGE_KEY, lookingMessage);
            intent.putExtra(CameraScanFragment.CONFIRMATION_MESSAGE_KEY, confirmationMessage);
            intent.putExtra(CameraScanFragment.CONFIRMATION_ICON_KEY, confirmationIcon);
            return intent;
        }
    }

    @Override // com.disney.wdpro.support.activities.FoundationStackActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            ((BaseActivity) this).navigator.to(CameraScanFragment.INSTANCE.newInstance(getIntent().getStringExtra(CameraScanFragment.LOOKING_MESSAGE_KEY), getIntent().getStringExtra(CameraScanFragment.CONFIRMATION_MESSAGE_KEY), getIntent().getStringExtra(CameraScanFragment.CONFIRMATION_ICON_KEY))).noPush().navigate();
        }
        String stringExtra = getIntent().getStringExtra(CAMERA_TITLE_KEY);
        if (stringExtra != null) {
            getStackComponent().setToolbarTitle(stringExtra);
        }
    }
}
