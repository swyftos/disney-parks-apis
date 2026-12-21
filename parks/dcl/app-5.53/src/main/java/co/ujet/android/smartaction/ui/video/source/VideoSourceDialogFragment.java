package co.ujet.android.smartaction.ui.video.source;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.media.CamcorderProfile;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.view.ViewGroup;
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
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.UseCaseHandlerKtxKt;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.common.util.LocaleUtil;
import co.ujet.android.common.util.PermissionUtil;
import co.ujet.android.commons.util.FileUtil;
import co.ujet.android.commons.util.IOUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.extensions.BaseDialogeBuilderExtensionsKt;
import co.ujet.android.internal.Injection;
import co.ujet.android.internal.UjetInternal;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.libs.materialcamera.MaterialCamera;
import co.ujet.android.libs.materialcamera.util.Degrees;
import co.ujet.android.smartaction.data.SmartActionType;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.smartaction.routers.SmartActionRouter;
import co.ujet.android.smartaction.ui.video.preview.VideoPreviewDialogFragment;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lco/ujet/android/smartaction/ui/video/source/VideoSourceDialogFragment;", "Lco/ujet/android/app/common/BaseDialogFragment;", "Lco/ujet/android/smartaction/ui/video/source/VideoSourceContract$View;", "<init>", "()V", "Companion", "MediaInfo", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nVideoSourceDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoSourceDialogFragment.kt\nco/ujet/android/smartaction/ui/video/source/VideoSourceDialogFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,485:1\n315#2:486\n329#2,4:487\n316#2:491\n1#3:492\n*S KotlinDebug\n*F\n+ 1 VideoSourceDialogFragment.kt\nco/ujet/android/smartaction/ui/video/source/VideoSourceDialogFragment\n*L\n103#1:486\n103#1:487,4\n103#1:491\n*E\n"})
public final class VideoSourceDialogFragment extends BaseDialogFragment implements VideoSourceContract.View {
    public VideoSourcePresenter o;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lco/ujet/android/smartaction/ui/video/source/VideoSourceDialogFragment$Companion;", "", "", "MAX_VIDEO_FILE_SIZE", "J", "", "REQUEST_GET_VIDEO_FROM_LIBRARY", "I", "REQUEST_RECORD_VIDEO", "REQUEST_RECORD_VIDEO_FROM_EXTERNAL_CAMERA_APP", "", "TAG", "Ljava/lang/String;", "VIDEO_FILE_PREFIX", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/smartaction/ui/video/source/VideoSourceDialogFragment$MediaInfo;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public final class MediaInfo {
        public final String a;
        public final long b;

        public MediaInfo(String str, long j) {
            Intrinsics.checkNotNullParameter(str, "filename");
            this.a = str;
            this.b = j;
        }

        public final String toString() {
            return "[MediaInfo] filename : " + this.a + ", fileSize : " + this.b;
        }
    }

    @Keep
    public VideoSourceDialogFragment() {
    }

    public static final void b(VideoSourceDialogFragment videoSourceDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(videoSourceDialogFragment, "this$0");
        VideoSourcePresenter videoSourcePresenter = videoSourceDialogFragment.o;
        if (videoSourcePresenter == null || !videoSourcePresenter.b.isActive()) {
            return;
        }
        videoSourcePresenter.b.x();
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void K() {
        VideoSourcePresenter videoSourcePresenter = this.o;
        if (videoSourcePresenter != null) {
            videoSourcePresenter.a();
        }
    }

    @Override // co.ujet.android.smartaction.ui.video.source.VideoSourceContract.View
    public final void V0() {
        VideoPreviewDialogFragment videoPreviewDialogFragment = new VideoPreviewDialogFragment();
        FragmentManager fragmentManager = getFragmentManager();
        if (!isAdded() || fragmentManager == null) {
            return;
        }
        dismissAllowingStateLoss();
        fragmentManager.beginTransaction().add(videoPreviewDialogFragment, "VideoPreviewDialogFragment").commitAllowingStateLoss();
    }

    public final void a(File file) throws Throwable {
        if (!file.isFile()) {
            Logger.f("The file of recorded file doesn't exists", new Object[0]);
            f0();
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Logger.b("Recorded video name: %s", file.getName());
        long length = file.length();
        if (length < 0 || length > 20000000) {
            Toast.makeText((Context) activity, R.string.ujet_video_select_file_too_big_android, 1).show();
            return;
        }
        VideoSourcePresenter videoSourcePresenter = this.o;
        if (videoSourcePresenter != null) {
            videoSourcePresenter.a.a(file.getAbsolutePath(), file.getName(), true, new VideoSourcePresenter$addVideo$1(videoSourcePresenter));
        }
    }

    @Override // co.ujet.android.smartaction.ui.video.source.VideoSourceContract.View
    public final void c(String str) {
        Intrinsics.checkNotNullParameter(str, "language");
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            LocaleUtil.a((Context) activity, str);
        }
    }

    public final void f0() {
        i();
        VideoSourcePresenter videoSourcePresenter = this.o;
        if (videoSourcePresenter != null) {
            videoSourcePresenter.a();
        }
    }

    @Override // co.ujet.android.smartaction.ui.video.source.VideoSourceContract.View
    public final void i() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        String string = activity.getString(R.string.ujet_video_select_error_android);
        Intrinsics.checkNotNullExpressionValue(string, "activity.getString(R.str…deo_select_error_android)");
        Toast.makeText((Context) activity, (CharSequence) string, 1).show();
    }

    @Override // co.ujet.android.smartaction.ui.video.source.VideoSourceContract.View
    public final void k() {
        FragmentActivity activity = getActivity();
        if (activity == null || PermissionUtil.b(activity)) {
            return;
        }
        PermissionUtil.b((Fragment) this);
    }

    @Override // co.ujet.android.smartaction.ui.video.source.VideoSourceContract.View
    public final void o() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("video/*");
        if (intent.resolveActivity(activity.getPackageManager()) != null) {
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", false);
            startActivityForResult(intent, 12001);
        } else {
            Toast.makeText((Context) activity, (CharSequence) "No apps are available for getting a video", 1).show();
            Logger.f("No apps are available for getting a video", new Object[0]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0164  */
    public final void onActivityResult(int i, int i2, Intent intent) throws Throwable {
        Toast toastMakeText;
        FragmentActivity activity;
        super/*androidx.fragment.app.Fragment*/.onActivityResult(i, i2, intent);
        File fileCreateTempFile = null;
        switch (i) {
            case 12001:
                if (i2 == -1) {
                    final VideoSourcePresenter videoSourcePresenter = this.o;
                    if (videoSourcePresenter != null) {
                        UseCaseHandlerKtxKt.a(videoSourcePresenter.c, videoSourcePresenter.d, new ChooseLanguage.RequestValues(), new Function1<ChooseLanguage.ResponseValue, Unit>() { // from class: co.ujet.android.smartaction.ui.video.source.VideoSourcePresenter$getPreferredLanguage$1
                            {
                                super(1);
                            }

                            public final Object invoke(Object obj) {
                                ChooseLanguage.ResponseValue responseValue = (ChooseLanguage.ResponseValue) obj;
                                if (videoSourcePresenter.b.isActive()) {
                                    VideoSourceContract.View view = videoSourcePresenter.b;
                                    String str = responseValue.a;
                                    Intrinsics.checkNotNullExpressionValue(str, "response.languageCode");
                                    view.c(str);
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                    Uri data = intent != null ? intent.getData() : null;
                    Logger.b("Selected video data: %s (expected URI)", intent != null ? intent.getData() : null);
                    MediaInfo mediaInfoA = a(data, "mime_type");
                    if (mediaInfoA == null) {
                        f0();
                        break;
                    } else {
                        FragmentActivity activity2 = getActivity();
                        if (activity2 != null) {
                            Logger.b("Selected video information: %s", mediaInfoA);
                            long j = mediaInfoA.b;
                            if (j >= 0 && j <= 20000000) {
                                Context applicationContext = activity2.getApplicationContext();
                                Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
                                String strA = UjetInternal.getCurrentUploadRepository(applicationContext).a(data);
                                VideoSourcePresenter videoSourcePresenter2 = this.o;
                                if (videoSourcePresenter2 != null) {
                                    videoSourcePresenter2.a.a(mediaInfoA.a, strA, false, new VideoSourcePresenter$addVideo$1(videoSourcePresenter2));
                                }
                            } else {
                                Toast.makeText((Context) activity2, R.string.ujet_video_select_file_too_big_android, 1).show();
                            }
                            break;
                        }
                    }
                }
                break;
            case 12002:
                final VideoSourcePresenter videoSourcePresenter3 = this.o;
                if (videoSourcePresenter3 != null) {
                    UseCaseHandlerKtxKt.a(videoSourcePresenter3.c, videoSourcePresenter3.d, new ChooseLanguage.RequestValues(), new Function1<ChooseLanguage.ResponseValue, Unit>() { // from class: co.ujet.android.smartaction.ui.video.source.VideoSourcePresenter$getPreferredLanguage$1
                        {
                            super(1);
                        }

                        public final Object invoke(Object obj) {
                            ChooseLanguage.ResponseValue responseValue = (ChooseLanguage.ResponseValue) obj;
                            if (videoSourcePresenter3.b.isActive()) {
                                VideoSourceContract.View view = videoSourcePresenter3.b;
                                String str = responseValue.a;
                                Intrinsics.checkNotNullExpressionValue(str, "response.languageCode");
                                view.c(str);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
                if (i2 == -1) {
                    Uri data2 = intent != null ? intent.getData() : null;
                    if (data2 != null) {
                        Logger.b("Recorded video data: %s", data2);
                        String path = data2.getPath();
                        if (path == null || path.length() == 0) {
                            Logger.f("Filename of recorded video is null", new Object[0]);
                            f0();
                        } else {
                            a(new File(path));
                        }
                    } else {
                        f0();
                        Logger.f("Recorded video data doesn't exist", new Object[0]);
                    }
                    break;
                } else if (intent == null || !intent.hasExtra("mcam_error")) {
                    Logger.b("Canceled recording a video", new Object[0]);
                    break;
                } else {
                    FragmentActivity activity3 = getActivity();
                    if (activity3 != null) {
                        Intent intent2 = new Intent("android.media.action.VIDEO_CAPTURE");
                        if (intent2.resolveActivity(activity3.getPackageManager()) != null) {
                            try {
                                fileCreateTempFile = File.createTempFile("ujet_video_", ".mp4", activity3.getExternalFilesDir(Environment.DIRECTORY_MOVIES));
                                break;
                            } catch (Exception unused) {
                            }
                            if (fileCreateTempFile != null) {
                                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                Uri uriForFile = FileProvider.getUriForFile(activity3, a.a(new Object[]{activity3.getPackageName()}, 1, "%s.ujet.fileprovider", "format(...)"), fileCreateTempFile);
                                intent2.putExtra("output", uriForFile);
                                intent2.putExtra("android.intent.extra.videoQuality", 1);
                                intent2.putExtra("android.intent.extra.sizeLimit", 20000000L);
                                intent2.putExtra("android.intent.extra.durationLimit", 8);
                                List<ResolveInfo> listQueryIntentActivities = activity3.getPackageManager().queryIntentActivities(intent2, 65536);
                                Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "activity.packageManager.…nager.MATCH_DEFAULT_ONLY)");
                                Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
                                while (it.hasNext()) {
                                    activity3.grantUriPermission(it.next().activityInfo.packageName, uriForFile, 3);
                                }
                                startActivityForResult(intent2, 12003);
                                toastMakeText = Toast.makeText((Context) activity3, R.string.ujet_video_fail_to_open_camera_android, 1);
                            } else {
                                toastMakeText = Toast.makeText((Context) activity3, (CharSequence) "No apps are available for taking a photo", 1);
                            }
                        } else {
                            toastMakeText = Toast.makeText((Context) activity3, (CharSequence) "No apps are available for taking a photo", 1);
                        }
                        toastMakeText.show();
                        break;
                    }
                }
                break;
            case 12003:
                final VideoSourcePresenter videoSourcePresenter4 = this.o;
                if (videoSourcePresenter4 != null) {
                    UseCaseHandlerKtxKt.a(videoSourcePresenter4.c, videoSourcePresenter4.d, new ChooseLanguage.RequestValues(), new Function1<ChooseLanguage.ResponseValue, Unit>() { // from class: co.ujet.android.smartaction.ui.video.source.VideoSourcePresenter$getPreferredLanguage$1
                        {
                            super(1);
                        }

                        public final Object invoke(Object obj) {
                            ChooseLanguage.ResponseValue responseValue = (ChooseLanguage.ResponseValue) obj;
                            if (videoSourcePresenter4.b.isActive()) {
                                VideoSourceContract.View view = videoSourcePresenter4.b;
                                String str = responseValue.a;
                                Intrinsics.checkNotNullExpressionValue(str, "response.languageCode");
                                view.c(str);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
                if (i2 == -1 && (activity = getActivity()) != null) {
                    Uri data3 = intent != null ? intent.getData() : null;
                    if (intent == null || data3 == null) {
                        f0();
                        Logger.f("Recorded video data doesn't exist", new Object[0]);
                    } else {
                        File externalFilesDir = activity.getExternalFilesDir(null);
                        if (externalFilesDir != null) {
                            String path2 = data3.getPath();
                            if (path2 == null || path2.length() == 0) {
                                Logger.f("Filename of recorded video from external app is null", new Object[0]);
                                f0();
                            } else {
                                a(new File(externalFilesDir, path2));
                            }
                        } else {
                            Logger.f("Can't get save directory path", new Object[0]);
                            f0();
                        }
                        activity.revokeUriPermission(data3, 3);
                    }
                    break;
                }
                break;
        }
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Context context = getContext();
        if (context == null) {
            return;
        }
        UploadRepository currentUploadRepository = UjetInternal.getCurrentUploadRepository(context);
        UseCaseHandler useCaseHandlerD = Injection.d();
        Intrinsics.checkNotNullParameter(context, "context");
        this.o = new VideoSourcePresenter(currentUploadRepository, this, useCaseHandlerD, new ChooseLanguage(Injection.i(context)));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0023  */
    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    /* JADX WARN: Code duplicated, block: B:15:0x0030  */
    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    public final Dialog onCreateDialog(Bundle bundle) {
        String string;
        Context context;
        LinearLayout linearLayout;
        String strA = null;
        if (this.o == null) {
            if (this.o != null) {
                Lazy lazy = SmartActionManager.a;
                string = SmartActionManager.b(SmartActionType.VIDEO);
            } else {
                string = null;
            }
            if (string != null || string.length() == 0) {
                context = getContext();
                if (context != null) {
                    string = context.getString(R.string.ujet_in_app_ivr_call_send_media_video);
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
                Context context2 = getContext();
                if (context2 != null) {
                    string = context2.getString(R.string.ujet_video_title);
                } else {
                    string = null;
                }
            } else {
                if (this.o != null) {
                    Lazy lazy2 = SmartActionManager.a;
                    string = SmartActionManager.b(SmartActionType.VIDEO);
                } else {
                    string = null;
                }
                if (string != null) {
                    context = getContext();
                    if (context != null) {
                        string = context.getString(R.string.ujet_in_app_ivr_call_send_media_video);
                    } else {
                        string = null;
                    }
                } else {
                    context = getContext();
                    if (context != null) {
                        string = context.getString(R.string.ujet_in_app_ivr_call_send_media_video);
                    } else {
                        string = null;
                    }
                }
            }
        }
        DialogBuilderImpl dialogBuilderImpl = new DialogBuilderImpl(this, O());
        dialogBuilderImpl.k = R.layout.ujet_dialog_video_source;
        dialogBuilderImpl.e = string;
        dialogBuilderImpl.d = -2;
        dialogBuilderImpl.g = 17;
        Dialog dialogA = BaseDialogeBuilderExtensionsKt.a(dialogBuilderImpl.a(false), getContext()).a();
        TextView textView = (TextView) dialogA.findViewById(R.id.description);
        if (this.o != null) {
            Lazy lazy3 = SmartActionManager.a;
            strA = SmartActionManager.a(SmartActionType.VIDEO);
        }
        if (strA == null || strA.length() == 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            UjetStyle ujetStyleO = O();
            Intrinsics.checkNotNullExpressionValue(textView, "descriptionTextView");
            UjetViewStyler.overrideTypeface(ujetStyleO, textView);
            UjetViewStyler.styleSecondaryText(O(), textView);
            textView.setText(strA);
        }
        ((ImageView) dialogA.findViewById(R.id.icon)).setColorFilter(O().getColorPrimary());
        FancyButton fancyButton = (FancyButton) dialogA.findViewById(R.id.select_library);
        UjetStyle ujetStyleO2 = O();
        Intrinsics.checkNotNullExpressionValue(fancyButton, "selectLibraryButton");
        UjetViewStyler.stylePrimaryButton(ujetStyleO2, fancyButton);
        fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.smartaction.ui.video.source.VideoSourceDialogFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoSourceDialogFragment.a(this.f$0, view);
            }
        });
        FancyButton fancyButton2 = (FancyButton) dialogA.findViewById(R.id.take_video);
        UjetStyle ujetStyleO3 = O();
        Intrinsics.checkNotNullExpressionValue(fancyButton2, "takeVideoButton");
        UjetViewStyler.stylePrimaryButton(ujetStyleO3, fancyButton2);
        fancyButton2.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.smartaction.ui.video.source.VideoSourceDialogFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoSourceDialogFragment.b(this.f$0, view);
            }
        });
        if (!Degrees.a(Degrees.a(getContext())) || (linearLayout = (LinearLayout) dialogA.findViewById(R.id.layout)) == null) {
            return dialogA;
        }
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = -1;
        linearLayout.setGravity(16);
        linearLayout.setLayoutParams(layoutParams);
        return dialogA;
    }

    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        FragmentActivity activity;
        VideoSourcePresenter videoSourcePresenter;
        Intrinsics.checkNotNullParameter(strArr, "permissions");
        Intrinsics.checkNotNullParameter(iArr, "grantResults");
        super/*androidx.fragment.app.Fragment*/.onRequestPermissionsResult(i, strArr, iArr);
        if (i != 4 || (activity = getActivity()) == null || PermissionUtil.b(activity) || (videoSourcePresenter = this.o) == null) {
            return;
        }
        videoSourcePresenter.a();
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onResume() {
        super.onResume();
        VideoSourcePresenter videoSourcePresenter = this.o;
        if (videoSourcePresenter != null) {
            videoSourcePresenter.b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d A[PHI: r2
  0x004d: PHI (r2v14 int) = (r2v4 int), (r2v5 int), (r2v6 int), (r2v9 int) binds: [B:21:0x004b, B:24:0x0057, B:27:0x005f, B:46:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // co.ujet.android.smartaction.ui.video.source.VideoSourceContract.View
    public final void x() {
        boolean zMkdirs;
        CamcorderProfile camcorderProfile;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        File file = new File(activity.getCacheDir(), "UjetMovies");
        if (file.exists()) {
            zMkdirs = file.isDirectory() || (file.delete() && file.mkdirs());
        } else {
            zMkdirs = file.mkdirs();
        }
        if (!zMkdirs) {
            Toast.makeText((Context) activity, (CharSequence) "Can't create a directory to save a video", 1).show();
            Logger.f("Can't create a directory to save a video", new Object[0]);
            return;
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
        MaterialCamera materialCamera = new MaterialCamera(this);
        materialCamera.c = true;
        materialCamera.d = false;
        materialCamera.e = file.getAbsolutePath();
        materialCamera.g = false;
        materialCamera.i = false;
        materialCamera.h = true;
        materialCamera.j = false;
        materialCamera.k = false;
        materialCamera.l = false;
        materialCamera.o = camcorderProfile.videoFrameRate;
        materialCamera.s = camcorderProfile.quality;
        materialCamera.p = i3;
        materialCamera.q = i2 / i3;
        materialCamera.r = 20000000L;
        materialCamera.n = true;
        materialCamera.a(12002);
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment, co.ujet.android.app.call.inappivr.incall.InAppIvrCallContract.View
    public final void a() {
        dismiss();
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SmartActionRouter.a(activity);
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0035: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:21:0x0035 */
    public final MediaInfo a(Uri uri, String str) throws Throwable {
        Closeable closeable;
        InputStream inputStreamOpenInputStream;
        Logger.b("convert temp file %s [%s]", uri, str);
        FragmentActivity activity = getActivity();
        Closeable closeable2 = null;
        if (activity == null) {
            return null;
        }
        try {
            if (uri != null) {
                try {
                    inputStreamOpenInputStream = activity.getContentResolver().openInputStream(uri);
                } catch (FileNotFoundException e) {
                    e = e;
                    inputStreamOpenInputStream = null;
                    Logger.b(e, "Upload file not found %s", uri);
                    IOUtil.closeQuietly(inputStreamOpenInputStream);
                    return null;
                } catch (IOException e2) {
                    e = e2;
                    inputStreamOpenInputStream = null;
                    Logger.b(e, "Error write temp file", new Object[0]);
                    IOUtil.closeQuietly(inputStreamOpenInputStream);
                    return null;
                } catch (Throwable th) {
                    th = th;
                    IOUtil.closeQuietly(closeable2);
                    throw th;
                }
            } else {
                inputStreamOpenInputStream = null;
            }
            try {
                if (inputStreamOpenInputStream == null) {
                    Logger.f("Failed to open input stream", new Object[0]);
                    IOUtil.closeQuietly(inputStreamOpenInputStream);
                    return null;
                }
                File fileCreateTempFile = File.createTempFile("temp", StringsKt.contains$default(str, MessagingConstants.ContentCard.UIKeys.IMAGE, false, 2, (Object) null) ? ".jpg" : ".mp4", activity.getCacheDir());
                Intrinsics.checkNotNullExpressionValue(fileCreateTempFile, "cacheFile");
                FileUtil.copyInputStreamToFile(inputStreamOpenInputStream, fileCreateTempFile);
                if (!fileCreateTempFile.isFile()) {
                    Logger.f("Failed to write temp upload file", new Object[0]);
                    IOUtil.closeQuietly(inputStreamOpenInputStream);
                    return null;
                }
                String absolutePath = fileCreateTempFile.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "cacheFile.absolutePath");
                MediaInfo mediaInfo = new MediaInfo(absolutePath, fileCreateTempFile.length());
                IOUtil.closeQuietly(inputStreamOpenInputStream);
                return mediaInfo;
            } catch (FileNotFoundException e3) {
                e = e3;
                Logger.b(e, "Upload file not found %s", uri);
                IOUtil.closeQuietly(inputStreamOpenInputStream);
                return null;
            } catch (IOException e4) {
                e = e4;
                Logger.b(e, "Error write temp file", new Object[0]);
                IOUtil.closeQuietly(inputStreamOpenInputStream);
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            closeable2 = closeable;
        }
    }

    public static final void a(VideoSourceDialogFragment videoSourceDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(videoSourceDialogFragment, "this$0");
        VideoSourcePresenter videoSourcePresenter = videoSourceDialogFragment.o;
        if (videoSourcePresenter == null || !videoSourcePresenter.b.isActive()) {
            return;
        }
        videoSourcePresenter.b.o();
    }
}
