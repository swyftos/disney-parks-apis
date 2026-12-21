package co.ujet.android.smartaction.ui.photo.source;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.media.CamcorderProfile;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Keep;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import co.ujet.android.R;
import co.ujet.android.api.lib.a;
import co.ujet.android.app.common.BaseDialogFragment;
import co.ujet.android.app.common.DialogBuilderImpl;
import co.ujet.android.common.util.PermissionUtil;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.libs.graffiti.Graffiti;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.data.repository.UploadRepository$addPhoto$2;
import co.ujet.android.extensions.BaseDialogeBuilderExtensionsKt;
import co.ujet.android.internal.UjetInternal;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.libs.materialcamera.MaterialCamera;
import co.ujet.android.libs.materialcamera.util.Degrees;
import co.ujet.android.smartaction.data.SmartActionType;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.smartaction.routers.SmartActionRouter;
import co.ujet.android.smartaction.ui.photo.selected.PhotoSelectedDialogFragment;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/smartaction/ui/photo/source/PhotoSourceDialogFragment;", "Lco/ujet/android/app/common/BaseDialogFragment;", "Lco/ujet/android/smartaction/ui/photo/source/PhotoSourceContract$View;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nPhotoSourceDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSourceDialogFragment.kt\nco/ujet/android/smartaction/ui/photo/source/PhotoSourceDialogFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,394:1\n315#2:395\n329#2,4:396\n316#2:400\n1#3:401\n*S KotlinDebug\n*F\n+ 1 PhotoSourceDialogFragment.kt\nco/ujet/android/smartaction/ui/photo/source/PhotoSourceDialogFragment\n*L\n139#1:395\n139#1:396,4\n139#1:400\n*E\n"})
public final class PhotoSourceDialogFragment extends BaseDialogFragment implements PhotoSourceContract.View {
    public static final /* synthetic */ int v = 0;
    public PhotoSourcePresenter o;
    public Uri p;
    public String q;
    public String r;
    public int s;
    public String t = "";
    public boolean u;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0007R\u0014\u0010\r\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0007R\u0014\u0010\u000f\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0007¨\u0006\u0011"}, d2 = {"Lco/ujet/android/smartaction/ui/photo/source/PhotoSourceDialogFragment$Companion;", "", "", "MAX_PHOTO_SIZE", "I", "", "PHOTO_FILE_PREFIX", "Ljava/lang/String;", "REQUEST_GET_PHOTO_FROM_LIBRARY", "REQUEST_TAKE_PHOTO", "REQUEST_TAKE_PHOTO_FROM_EXTERNAL_CAMERA_APP", "SAVE_CONVERTING_PHOTO_COUNT", "SAVE_STATE_PHOTO_ORIGINAL_PATH", "SAVE_STATE_PHOTO_PATH", "SAVE_STATE_PHOTO_URI", "SMART_ACTION_TYPE", "TAG", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Keep
    public PhotoSourceDialogFragment() {
    }

    public static final void b(PhotoSourceDialogFragment photoSourceDialogFragment, View view) {
        PhotoSourcePresenter photoSourcePresenter;
        Intrinsics.checkNotNullParameter(photoSourceDialogFragment, "this$0");
        if (photoSourceDialogFragment.isAdded() && (photoSourcePresenter = photoSourceDialogFragment.o) != null && photoSourcePresenter.a.isActive()) {
            photoSourcePresenter.a.w();
        }
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void K() {
        PhotoSourcePresenter photoSourcePresenter = this.o;
        if (photoSourcePresenter != null) {
            UploadRepository uploadRepository = photoSourcePresenter.b;
            if (uploadRepository != null) {
                MediaFile.Status status = MediaFile.Status.Selected;
                MediaFile.Type type = MediaFile.Type.Photo;
                Intrinsics.checkNotNullParameter(status, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
                Intrinsics.checkNotNullParameter(type, "type");
                uploadRepository.c();
                if (uploadRepository.a(status, type).size() > 0) {
                    if (photoSourcePresenter.a.isActive()) {
                        photoSourcePresenter.a.a(false);
                        photoSourcePresenter.a.Y1();
                        return;
                    }
                    return;
                }
            }
            SmartActionManager.b("photo");
            UploadRepository uploadRepository2 = photoSourcePresenter.b;
            if (uploadRepository2 != null) {
                MediaFile.Status status2 = MediaFile.Status.Selected;
                MediaFile.Type type2 = MediaFile.Type.Photo;
                Intrinsics.checkNotNullParameter(status2, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
                Intrinsics.checkNotNullParameter(type2, "mediaType");
                uploadRepository2.c();
                Iterator it = uploadRepository2.f.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "mediaFiles.iterator()");
                while (it.hasNext()) {
                    MediaFile mediaFile = (MediaFile) it.next();
                    if (mediaFile.getType() == type2 && mediaFile.getStatus() == status2) {
                        uploadRepository2.a(mediaFile);
                        it.remove();
                    }
                }
                uploadRepository2.d();
            }
            if (photoSourcePresenter.a.isActive()) {
                photoSourcePresenter.a.a(true);
            }
        }
    }

    @Override // co.ujet.android.smartaction.ui.photo.source.PhotoSourceContract.View
    public final void Y1() {
        String str = this.t;
        Intrinsics.checkNotNullParameter(str, "smartActionType");
        PhotoSelectedDialogFragment photoSelectedDialogFragment = new PhotoSelectedDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("ujet_smart_action_type", str);
        photoSelectedDialogFragment.setArguments(bundle);
        FragmentManager fragmentManager = getFragmentManager();
        if (!isAdded() || fragmentManager == null) {
            return;
        }
        dismissAllowingStateLoss();
        fragmentManager.beginTransaction().add(photoSelectedDialogFragment, "PhotoSelectedDialogFragment").commitAllowingStateLoss();
    }

    @Override // co.ujet.android.smartaction.ui.photo.source.PhotoSourceContract.View
    public final void a(boolean z) {
        FragmentActivity activity;
        dismiss();
        if (!z || (activity = getActivity()) == null) {
            return;
        }
        SmartActionRouter.a(activity);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x009c  */
    public final void f0() {
        File fileCreateTempFile;
        Toast toastMakeText;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (intent.resolveActivity(activity.getPackageManager()) != null) {
            try {
                fileCreateTempFile = File.createTempFile("ujet_photo_0", ".jpg", activity.getExternalFilesDir(Environment.DIRECTORY_PICTURES));
            } catch (IOException unused) {
                fileCreateTempFile = null;
            }
            if (fileCreateTempFile != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                Uri uriForFile = FileProvider.getUriForFile(activity, a.a(new Object[]{activity.getPackageName()}, 1, "%s.ujet.fileprovider", "format(...)"), fileCreateTempFile);
                intent.putExtra("output", uriForFile);
                List<ResolveInfo> listQueryIntentActivities = activity.getPackageManager().queryIntentActivities(intent, 65536);
                Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "activity.packageManager.…nager.MATCH_DEFAULT_ONLY)");
                Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
                while (it.hasNext()) {
                    activity.grantUriPermission(it.next().activityInfo.packageName, uriForFile, 3);
                }
                this.p = uriForFile;
                this.q = fileCreateTempFile.getAbsolutePath();
                this.r = fileCreateTempFile.getName();
                startActivityForResult(intent, 11003);
                toastMakeText = Toast.makeText((Context) activity, R.string.ujet_photo_fail_to_open_camera_android, 1);
            } else {
                toastMakeText = Toast.makeText((Context) activity, (CharSequence) "No apps are available for taking a photo", 1);
            }
        } else {
            toastMakeText = Toast.makeText((Context) activity, (CharSequence) "No apps are available for taking a photo", 1);
        }
        toastMakeText.show();
    }

    @Override // co.ujet.android.smartaction.ui.photo.source.PhotoSourceContract.View
    public final void k() {
        FragmentActivity activity = getActivity();
        if (activity == null || PermissionUtil.a(activity)) {
            return;
        }
        PermissionUtil.a((Fragment) this);
    }

    @Override // co.ujet.android.smartaction.ui.photo.source.PhotoSourceContract.View
    public final void o() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("image/*");
        FragmentActivity activity = getActivity();
        PackageManager packageManager = activity != null ? activity.getPackageManager() : null;
        if (packageManager == null) {
            return;
        }
        if (intent.resolveActivity(packageManager) != null) {
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            startActivityForResult(intent, 11001);
        } else {
            Toast.makeText((Context) getActivity(), (CharSequence) "No apps are available for getting a photo", 1).show();
            Logger.f("No apps are available for getting a photo", new Object[0]);
        }
    }

    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(bundle);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a0 A[PHI: r10
  0x00a0: PHI (r10v5 co.ujet.android.smartaction.ui.photo.source.PhotoSourcePresenter) = 
  (r10v3 co.ujet.android.smartaction.ui.photo.source.PhotoSourcePresenter)
  (r10v11 co.ujet.android.smartaction.ui.photo.source.PhotoSourcePresenter)
 binds: [B:42:0x009e, B:25:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a6 A[PHI: r10 r11
  0x00a6: PHI (r10v4 co.ujet.android.smartaction.ui.photo.source.PhotoSourcePresenter) = 
  (r10v3 co.ujet.android.smartaction.ui.photo.source.PhotoSourcePresenter)
  (r10v11 co.ujet.android.smartaction.ui.photo.source.PhotoSourcePresenter)
 binds: [B:40:0x0096, B:23:0x006a] A[DONT_GENERATE, DONT_INLINE]
  0x00a6: PHI (r11v5 co.ujet.android.data.repository.UploadRepository) = (r11v2 co.ujet.android.data.repository.UploadRepository), (r11v8 co.ujet.android.data.repository.UploadRepository) binds: [B:40:0x0096, B:23:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    public final void onActivityResult(int i, int i2, Intent intent) {
        PhotoSourcePresenter photoSourcePresenter;
        UploadRepository uploadRepository;
        super/*androidx.fragment.app.Fragment*/.onActivityResult(i, i2, intent);
        switch (i) {
            case 11001:
                if (i2 != -1) {
                    if (!Intrinsics.areEqual(this.t, "SELECT_PHOTO_FROM_LIBRARY")) {
                    }
                    a(true);
                } else {
                    photoSourcePresenter = this.o;
                    if (photoSourcePresenter != null) {
                        uploadRepository = photoSourcePresenter.b;
                        if (uploadRepository != null) {
                            photoSourcePresenter.c = uploadRepository.a(intent, 4) + photoSourcePresenter.c;
                        } else if (photoSourcePresenter.a.isActive()) {
                            photoSourcePresenter.a.a(true);
                        }
                    }
                    this.u = true;
                }
                break;
            case 11002:
                if (i2 == -1) {
                    photoSourcePresenter = this.o;
                    if (photoSourcePresenter != null) {
                        uploadRepository = photoSourcePresenter.b;
                        if (uploadRepository != null) {
                            photoSourcePresenter.c = uploadRepository.a(intent, 4) + photoSourcePresenter.c;
                        } else if (photoSourcePresenter.a.isActive()) {
                            photoSourcePresenter.a.a(true);
                        }
                    }
                    this.u = true;
                    break;
                } else if (i2 == 0) {
                    if (!Intrinsics.areEqual(this.t, "TAKE_PHOTO")) {
                    }
                    a(true);
                    break;
                } else if (intent != null && intent.hasExtra("mcam_error")) {
                    f0();
                    break;
                }
                break;
            case 11003:
                if (i2 != -1) {
                    if (!Intrinsics.areEqual(this.t, "TAKE_PHOTO")) {
                    }
                    a(true);
                } else {
                    PhotoSourcePresenter photoSourcePresenter2 = this.o;
                    if (photoSourcePresenter2 != null) {
                        String str = this.q;
                        String str2 = this.r;
                        UploadRepository uploadRepository2 = photoSourcePresenter2.b;
                        if (uploadRepository2 != null) {
                            int i3 = photoSourcePresenter2.c;
                            Graffiti.INSTANCE.with(uploadRepository2.a).from(str).diskCache(false).resize(960, 960).get(new UploadRepository$addPhoto$2(uploadRepository2, uploadRepository2.a(), str, str2, 4));
                            photoSourcePresenter2.c = i3 + 1;
                        } else if (photoSourcePresenter2.a.isActive()) {
                            photoSourcePresenter2.a.a(true);
                        }
                    }
                    this.p = null;
                    this.q = null;
                    this.u = true;
                }
                break;
        }
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a(bundle);
        Context context = getContext();
        if (context == null) {
            return;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("ujet_smart_action_type", "");
            Intrinsics.checkNotNullExpressionValue(string, "it.getString(SMART_ACTION_TYPE, \"\")");
            this.t = string;
        }
        this.o = new PhotoSourcePresenter(this, UjetInternal.getCurrentUploadRepository(context), this.s);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    public final Dialog onCreateDialog(Bundle bundle) {
        Context context;
        String string;
        Context context2;
        String strA;
        if ((Intrinsics.areEqual(this.t, "TAKE_PHOTO") || Intrinsics.areEqual(this.t, "SELECT_PHOTO_FROM_LIBRARY")) && (context = getContext()) != null) {
            Dialog dialog = new Dialog(context);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawableResource(android.R.color.transparent);
            }
            return dialog;
        }
        String string2 = null;
        if (this.o == null) {
            if (this.o != null) {
                Lazy lazy = SmartActionManager.a;
                string = SmartActionManager.b(SmartActionType.PHOTO);
            } else {
                string = null;
            }
            if (string != null || string.length() == 0) {
                context2 = getContext();
                if (context2 != null) {
                    string = context2.getString(R.string.ujet_in_app_ivr_call_send_media_photo);
                } else {
                    string = null;
                }
            }
        } else {
            LocalRepository localRepository = SmartActionManager.b;
            if (localRepository == null) {
                Intrinsics.throwUninitializedPropertyAccessException("localRepository");
                localRepository = null;
            }
            if (localRepository.isOngoingSmartActionAgentRequest()) {
                Context context3 = getContext();
                if (context3 != null) {
                    string = context3.getString(R.string.ujet_photo_title);
                } else {
                    string = null;
                }
            } else {
                if (this.o != null) {
                    Lazy lazy2 = SmartActionManager.a;
                    string = SmartActionManager.b(SmartActionType.PHOTO);
                } else {
                    string = null;
                }
                if (string != null) {
                    context2 = getContext();
                    if (context2 != null) {
                        string = context2.getString(R.string.ujet_in_app_ivr_call_send_media_photo);
                    } else {
                        string = null;
                    }
                } else {
                    context2 = getContext();
                    if (context2 != null) {
                        string = context2.getString(R.string.ujet_in_app_ivr_call_send_media_photo);
                    } else {
                        string = null;
                    }
                }
            }
        }
        if (this.o != null) {
            Lazy lazy3 = SmartActionManager.a;
            strA = SmartActionManager.a(SmartActionType.PHOTO);
        } else {
            strA = null;
        }
        if (strA == null || strA.length() == 0) {
            Context context4 = getContext();
            if (context4 != null) {
                string2 = context4.getString(R.string.ujet_photo_description);
            }
        } else {
            string2 = strA;
        }
        DialogBuilderImpl dialogBuilderImpl = new DialogBuilderImpl(this, O());
        dialogBuilderImpl.k = R.layout.ujet_dialog_photo_source;
        dialogBuilderImpl.e = string;
        dialogBuilderImpl.f = string2;
        dialogBuilderImpl.d = -2;
        dialogBuilderImpl.g = 17;
        Dialog dialogA = BaseDialogeBuilderExtensionsKt.a(dialogBuilderImpl.a(false), getContext()).a();
        TextView textView = (TextView) dialogA.findViewById(R.id.description);
        if (string2 == null || string2.length() == 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            UjetStyle ujetStyleO = O();
            Intrinsics.checkNotNullExpressionValue(textView, "descriptionTextView");
            UjetViewStyler.overrideTypeface(ujetStyleO, textView);
            UjetViewStyler.styleSecondaryText(O(), textView);
            textView.setText(string2);
        }
        ((ImageView) dialogA.findViewById(R.id.icon)).setColorFilter(O().getColorPrimary());
        FancyButton fancyButton = (FancyButton) dialogA.findViewById(R.id.select_library);
        UjetStyle ujetStyleO2 = O();
        if (fancyButton != null) {
            UjetViewStyler.stylePrimaryButton(ujetStyleO2, fancyButton);
        }
        fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.smartaction.ui.photo.source.PhotoSourceDialogFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhotoSourceDialogFragment.a(this.f$0, view);
            }
        });
        FancyButton fancyButton2 = (FancyButton) dialogA.findViewById(R.id.take_photo);
        UjetStyle ujetStyleO3 = O();
        if (fancyButton2 != null) {
            UjetViewStyler.stylePrimaryButton(ujetStyleO3, fancyButton2);
        }
        fancyButton2.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.smartaction.ui.photo.source.PhotoSourceDialogFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhotoSourceDialogFragment.b(this.f$0, view);
            }
        });
        if (Degrees.a(Degrees.a(getContext()))) {
            LinearLayout linearLayout = (LinearLayout) dialogA.findViewById(R.id.layout);
            Intrinsics.checkNotNullExpressionValue(linearLayout, "onCreateDialog$lambda$5");
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = -1;
            linearLayout.setGravity(16);
            linearLayout.setLayoutParams(layoutParams);
        }
        a(bundle);
        return dialogA;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onDestroy() {
        if (this.o != null) {
            SmartActionManager.k = null;
        }
        super.onDestroy();
    }

    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        PhotoSourcePresenter photoSourcePresenter;
        Intrinsics.checkNotNullParameter(strArr, "permissions");
        Intrinsics.checkNotNullParameter(iArr, "grantResults");
        if (i == 3) {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return;
            }
            if (!PermissionUtil.a(activity) && (photoSourcePresenter = this.o) != null) {
                SmartActionManager.b("photo");
                UploadRepository uploadRepository = photoSourcePresenter.b;
                if (uploadRepository != null) {
                    MediaFile.Status status = MediaFile.Status.Selected;
                    MediaFile.Type type = MediaFile.Type.Photo;
                    Intrinsics.checkNotNullParameter(status, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
                    Intrinsics.checkNotNullParameter(type, "mediaType");
                    uploadRepository.c();
                    Iterator it = uploadRepository.f.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "mediaFiles.iterator()");
                    while (it.hasNext()) {
                        MediaFile mediaFile = (MediaFile) it.next();
                        if (mediaFile.getType() == type && mediaFile.getStatus() == status) {
                            uploadRepository.a(mediaFile);
                            it.remove();
                        }
                    }
                    uploadRepository.d();
                }
                if (photoSourcePresenter.a.isActive()) {
                    photoSourcePresenter.a.a(true);
                }
            }
        }
        super/*androidx.fragment.app.Fragment*/.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onResume() {
        PhotoSourcePresenter photoSourcePresenter;
        PhotoSourcePresenter photoSourcePresenter2;
        super.onResume();
        PhotoSourcePresenter photoSourcePresenter3 = this.o;
        if (photoSourcePresenter3 != null) {
            photoSourcePresenter3.b();
        }
        if (this.u) {
            return;
        }
        String str = this.t;
        if (Intrinsics.areEqual(str, "SELECT_PHOTO_FROM_LIBRARY")) {
            if (isAdded() && (photoSourcePresenter2 = this.o) != null && photoSourcePresenter2.a.isActive()) {
                photoSourcePresenter2.a.o();
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(str, "TAKE_PHOTO") && isAdded() && (photoSourcePresenter = this.o) != null && photoSourcePresenter.a.isActive()) {
            photoSourcePresenter.a.w();
        }
    }

    public final void onSaveInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        if (this.p != null) {
            bundle.putString("photo_path", this.q);
            bundle.putParcelable("photo_uri", this.p);
        }
        PhotoSourcePresenter photoSourcePresenter = this.o;
        if (photoSourcePresenter != null) {
            bundle.putInt("converting_photo_count", photoSourcePresenter.c);
        }
        bundle.putString("photo_original_path", this.r);
        super.onSaveInstanceState(bundle);
    }

    public final void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        a(bundle);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003c A[PHI: r5
  0x003c: PHI (r5v10 int) = (r5v0 int), (r5v1 int), (r5v2 int), (r5v5 int) binds: [B:18:0x003a, B:21:0x0046, B:24:0x004e, B:46:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // co.ujet.android.smartaction.ui.photo.source.PhotoSourceContract.View
    public final void w() {
        boolean zMkdirs;
        CamcorderProfile camcorderProfile;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        File file = new File(activity.getCacheDir(), "UjetPictures");
        if (file.exists()) {
            zMkdirs = file.isDirectory() || (file.delete() && file.mkdirs());
        } else {
            zMkdirs = file.mkdirs();
        }
        int i = 5;
        if (!CamcorderProfile.hasProfile(5)) {
            i = 4;
            if (!CamcorderProfile.hasProfile(4)) {
                i = 6;
                if (!CamcorderProfile.hasProfile(6)) {
                    if (!CamcorderProfile.hasProfile(1)) {
                        i = 0;
                        while (true) {
                            if (i >= 9) {
                                camcorderProfile = null;
                                break;
                            } else {
                                if (CamcorderProfile.hasProfile(i)) {
                                    camcorderProfile = CamcorderProfile.get(i);
                                    break;
                                }
                                i++;
                            }
                        }
                    } else {
                        camcorderProfile = CamcorderProfile.get(1);
                    }
                } else {
                    camcorderProfile = CamcorderProfile.get(i);
                    break;
                }
            } else {
                camcorderProfile = CamcorderProfile.get(i);
                break;
            }
        } else {
            camcorderProfile = CamcorderProfile.get(i);
            break;
        }
        if (camcorderProfile == null) {
            Toast.makeText((Context) activity, (CharSequence) "There is no available Camcorder profile", 1).show();
            Logger.f("There is no available Camcorder profile", new Object[0]);
            return;
        }
        int i2 = camcorderProfile.videoFrameWidth;
        int i3 = camcorderProfile.videoFrameHeight;
        if (!zMkdirs) {
            Toast.makeText((Context) activity, (CharSequence) "Can't create a directory to save a photo", 1).show();
            Logger.f("Can't create a directory to save a photo", new Object[0]);
            return;
        }
        MaterialCamera materialCamera = new MaterialCamera(this);
        materialCamera.e = file.getAbsolutePath();
        materialCamera.r = 2000000L;
        materialCamera.s = camcorderProfile.quality;
        materialCamera.p = i3;
        materialCamera.q = i2 / i3;
        materialCamera.m = true;
        materialCamera.a(11002);
    }

    public static final void a(PhotoSourceDialogFragment photoSourceDialogFragment, View view) {
        PhotoSourcePresenter photoSourcePresenter;
        Intrinsics.checkNotNullParameter(photoSourceDialogFragment, "this$0");
        if (photoSourceDialogFragment.isAdded() && (photoSourcePresenter = photoSourceDialogFragment.o) != null && photoSourcePresenter.a.isActive()) {
            photoSourcePresenter.a.o();
        }
    }

    public final void a(Bundle bundle) {
        this.q = bundle != null ? bundle.getString("photo_path") : null;
        this.p = bundle != null ? (Uri) bundle.getParcelable("photo_uri") : null;
        this.r = bundle != null ? bundle.getString("photo_original_path") : null;
        if (bundle != null) {
            this.s = bundle.getInt("converting_photo_count");
        }
    }
}
