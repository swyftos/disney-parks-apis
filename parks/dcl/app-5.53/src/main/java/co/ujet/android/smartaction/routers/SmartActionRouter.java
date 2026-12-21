package co.ujet.android.smartaction.routers;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import co.ujet.android.app.ActivityHelper;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.internal.Injection;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.modulemanager.entrypoints.cobrowse.Cobrowse;
import co.ujet.android.smartaction.data.SmartActionType;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.smartaction.ui.cobrowse.CoBrowseHandler;
import co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI;
import co.ujet.android.smartaction.ui.host.SmartActionActivity;
import co.ujet.android.smartaction.ui.photo.selected.PhotoSelectedDialogFragment;
import co.ujet.android.smartaction.ui.photo.source.PhotoSourceDialogFragment;
import co.ujet.android.smartaction.ui.screenshot.confirm.ScreenshotConfirmDialogFragment;
import co.ujet.android.smartaction.ui.screenshot.preview.ScreenshotPreviewDialogFragment;
import co.ujet.android.smartaction.ui.text.TextRequestDialogFragment;
import co.ujet.android.smartaction.ui.verification.BiometricsVerification;
import co.ujet.android.smartaction.ui.video.preview.VideoPreviewDialogFragment;
import co.ujet.android.smartaction.ui.video.source.VideoSourceDialogFragment;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/smartaction/routers/SmartActionRouter;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class SmartActionRouter {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SmartActionType.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[4] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[6] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[7] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[8] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[9] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            a = iArr;
        }
    }

    public static void a(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        if (fragmentActivity instanceof SmartActionActivity) {
            ActivityHelper.a(fragmentActivity);
        }
        Lazy lazy = SmartActionManager.a;
        Context applicationContext = fragmentActivity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        Injection.j(applicationContext).clearOngoingSmartAction();
    }

    public static void a(BiometricsVerification biometricsVerification, FragmentManager fragmentManager, SmartActionType smartActionType, boolean z) {
        Pair pair;
        Intrinsics.checkNotNullParameter(biometricsVerification, "biometricsVerification");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(smartActionType, "type");
        if (SmartActionManager.a(fragmentManager)) {
            Logger.e("Already the smart action is showing", new Object[0]);
            return;
        }
        AccessibilityUtil.INSTANCE.setPsaActionClicked(true);
        if (WhenMappings.a[smartActionType.ordinal()] == 9) {
            if (biometricsVerification.h) {
                Logger.e("Already the verify smart action is showing", new Object[0]);
                return;
            } else {
                biometricsVerification.c();
                return;
            }
        }
        switch (smartActionType.ordinal()) {
            case 0:
                pair = new Pair(new PhotoSourceDialogFragment(), "PhotoSourceDialogFragment");
                break;
            case 1:
                int i = PhotoSourceDialogFragment.v;
                Intrinsics.checkNotNullParameter("TAKE_PHOTO", "smartActionType");
                PhotoSourceDialogFragment photoSourceDialogFragment = new PhotoSourceDialogFragment();
                Bundle bundle = new Bundle();
                bundle.putString("ujet_smart_action_type", "TAKE_PHOTO");
                photoSourceDialogFragment.setArguments(bundle);
                pair = new Pair(photoSourceDialogFragment, "PhotoSourceDialogFragment");
                break;
            case 2:
                int i2 = PhotoSourceDialogFragment.v;
                Intrinsics.checkNotNullParameter("SELECT_PHOTO_FROM_LIBRARY", "smartActionType");
                PhotoSourceDialogFragment photoSourceDialogFragment2 = new PhotoSourceDialogFragment();
                Bundle bundle2 = new Bundle();
                bundle2.putString("ujet_smart_action_type", "SELECT_PHOTO_FROM_LIBRARY");
                photoSourceDialogFragment2.setArguments(bundle2);
                pair = new Pair(photoSourceDialogFragment2, "PhotoSourceDialogFragment");
                break;
            case 3:
                pair = new Pair(new PhotoSelectedDialogFragment(), "PhotoSelectedDialogFragment");
                break;
            case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                pair = new Pair(new ScreenshotPreviewDialogFragment(), "ScreenshotPreviewDialogFragment");
                break;
            case 5:
            default:
                return;
            case 6:
                TextRequestDialogFragment textRequestDialogFragment = new TextRequestDialogFragment();
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("TextRequestDialogFragmentKey", z);
                textRequestDialogFragment.setArguments(bundle3);
                pair = new Pair(textRequestDialogFragment, "TextRequestDialogFragment");
                break;
            case 7:
                pair = new Pair(new VideoSourceDialogFragment(), "VideoSourceDialogFragment");
                break;
            case 8:
                pair = new Pair(new VideoPreviewDialogFragment(), "VideoPreviewDialogFragment");
                break;
        }
        Object objComponent1 = pair.component1();
        fragmentManager.beginTransaction().add((Fragment) objComponent1, (String) pair.component2()).commitAllowingStateLoss();
    }

    public static void a(boolean z, CoBrowseUI coBrowseUI) {
        Intrinsics.checkNotNullParameter(coBrowseUI, "coBrowseUI");
        if (z) {
            coBrowseUI.g();
            return;
        }
        CoBrowseHandler coBrowseHandler = (CoBrowseHandler) coBrowseUI.f.getValue();
        coBrowseHandler.getClass();
        Cobrowse.State sessionState = Cobrowse.INSTANCE.getSessionState();
        if (sessionState == Cobrowse.State.ACTIVE) {
            coBrowseHandler.a.f();
        } else if (sessionState == Cobrowse.State.INACTIVE) {
            coBrowseHandler.a.b();
        }
    }

    public static void a(FragmentManager fragmentManager) {
        FragmentTransaction fragmentTransactionBeginTransaction;
        FragmentTransaction fragmentTransactionAdd;
        if (fragmentManager == null || (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) == null || (fragmentTransactionAdd = fragmentTransactionBeginTransaction.add(new ScreenshotConfirmDialogFragment(), "ScreenshotConfirmDialogFragment")) == null) {
            return;
        }
        fragmentTransactionAdd.commitAllowingStateLoss();
    }
}
