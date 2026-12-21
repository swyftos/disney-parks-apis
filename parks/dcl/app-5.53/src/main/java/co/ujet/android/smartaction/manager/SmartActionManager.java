package co.ujet.android.smartaction.manager;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleCoroutineScope;
import co.ujet.android.R;
import co.ujet.android.api.ApiManager;
import co.ujet.android.app.common.BaseDialogFragment;
import co.ujet.android.app.error.AlertDialogFragment;
import co.ujet.android.app.loadingstate.ChannelType;
import co.ujet.android.clean.entity.psa.PreSessionSmartActionSetting;
import co.ujet.android.clean.entity.psa.PreSessionSmartActionStatus;
import co.ujet.android.common.util.ApplicationUtil;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.libs.uson.Uson;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.constant.CommunicationType;
import co.ujet.android.data.model.Communication;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.extensions.ListExtensionsKt;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.modulemanager.entrypoints.cobrowse.Cobrowse;
import co.ujet.android.push.PushEventProviderImpl;
import co.ujet.android.service.common.MediaUploader;
import co.ujet.android.smartaction.InSessionSmartAction;
import co.ujet.android.smartaction.MediaResultsListener;
import co.ujet.android.smartaction.PreSessionSmartAction;
import co.ujet.android.smartaction.SmartActionListener;
import co.ujet.android.smartaction.SmartActionPushEvent;
import co.ujet.android.smartaction.SmartActionPushEventProvider;
import co.ujet.android.smartaction.SmartActionPushEventProviderImpl;
import co.ujet.android.smartaction.data.SmartActionType;
import co.ujet.android.smartaction.domain.MediaMetadata;
import co.ujet.android.smartaction.factory.SmartActionsFactory;
import co.ujet.android.smartaction.helper.SmartActionHelper;
import co.ujet.android.smartaction.helper.SmartActionResultCallback;
import co.ujet.android.smartaction.helper.SmartActionResultsDelegate;
import co.ujet.android.smartaction.insession.PhotoSmartAction;
import co.ujet.android.smartaction.insession.SelectPhotoFromLibrarySmartAction;
import co.ujet.android.smartaction.insession.TakePhotoSmartAction;
import co.ujet.android.smartaction.presession.PhotoPreSessionSmartAction;
import co.ujet.android.smartaction.presession.TextPreSessionSmartAction;
import co.ujet.android.smartaction.presession.VerificationPreSessionSmartAction;
import co.ujet.android.smartaction.presession.VideoPreSessionSmartAction;
import co.ujet.android.smartaction.routers.SmartActionRouter;
import co.ujet.android.smartaction.ui.cobrowse.CoBrowseHandler;
import co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI;
import co.ujet.android.smartaction.ui.photo.selected.PhotoSelectedDialogFragment;
import co.ujet.android.smartaction.ui.photo.source.PhotoSourceDialogFragment;
import co.ujet.android.smartaction.ui.screenshot.confirm.ScreenshotConfirmDialogFragment;
import co.ujet.android.smartaction.ui.screenshot.preview.ScreenshotPreviewDialogFragment;
import co.ujet.android.smartaction.ui.text.TextRequestDialogFragment;
import co.ujet.android.smartaction.ui.verification.BiometricsVerification;
import co.ujet.android.smartaction.ui.video.preview.VideoPreviewDialogFragment;
import co.ujet.android.smartaction.ui.video.source.VideoSourceDialogFragment;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.google.android.material.button.MaterialButton;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/smartaction/manager/SmartActionManager;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSmartActionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SmartActionManager.kt\nco/ujet/android/smartaction/manager/SmartActionManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,814:1\n1863#2,2:815\n1863#2,2:817\n1863#2,2:820\n1755#2,3:822\n1863#2,2:825\n774#2:827\n865#2,2:828\n1863#2,2:830\n774#2:832\n865#2,2:833\n1#3:819\n*S KotlinDebug\n*F\n+ 1 SmartActionManager.kt\nco/ujet/android/smartaction/manager/SmartActionManager\n*L\n273#1:815,2\n290#1:817,2\n350#1:820,2\n360#1:822,3\n417#1:825,2\n679#1:827\n679#1:828,2\n682#1:830,2\n706#1:832\n706#1:833,2\n*E\n"})
public final class SmartActionManager {
    public static final Lazy a = LazyKt.lazy(new Function0<SmartActionPushEventProvider>() { // from class: co.ujet.android.smartaction.manager.SmartActionManager$smartActionPushEventProvider$2
        public final Object invoke() {
            PushEventProviderImpl pushEventProviderImpl = PushEventProviderImpl.a;
            return new SmartActionPushEventProviderImpl();
        }
    });
    public static LocalRepository b;
    public static ApiManager c;
    public static SharedPreferences d;
    public static SmartActionListener e;
    public static SmartActionResultCallback f;
    public static Timer g;
    public static final Uson h;
    public static SmartActionsFactory i;
    public static UploadRepository j;
    public static MediaResultsListener k;
    public static ArrayList l;
    public static final HashSet m;
    public static ChannelType n;
    public static boolean o;
    public static boolean p;
    public static File q;
    public static CommunicationType r;
    public static boolean s;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SmartActionType.values().length];
            try {
                iArr[10] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[0] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[2] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[9] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[7] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[6] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[5] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr2 = new int[MediaFile.Type.values().length];
            try {
                iArr2[MediaFile.Type.Photo.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[MediaFile.Type.Video.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            a = iArr2;
        }
    }

    static {
        Uson uson = Uson.getInstance();
        Intrinsics.checkNotNullExpressionValue(uson, "getInstance()");
        h = uson;
        l = new ArrayList();
        m = new HashSet();
        n = ChannelType.ChannelNone;
    }

    public static final void a(MediaFile.Type type, boolean z, MediaFile mediaFile) {
        Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
        LocalRepository localRepository = b;
        if (localRepository == null) {
            Intrinsics.throwUninitializedPropertyAccessException("localRepository");
            localRepository = null;
        }
        if (localRepository.isOngoingPsa()) {
            MediaMetadata mediaMetadata = new MediaMetadata();
            mediaMetadata.a(Boolean.valueOf(z));
            mediaMetadata.a(mediaFile.getFilename());
            mediaMetadata.b(mediaFile.getThumbnailFilename());
            int i2 = type == null ? -1 : WhenMappings.a[type.ordinal()];
            if (i2 == 1) {
                SmartActionsFactory smartActionsFactory = SmartActionsFactory.a;
                Intrinsics.checkNotNullParameter(PhotoPreSessionSmartAction.class, "clazz");
                Object obj = SmartActionsFactory.b.get(PhotoPreSessionSmartAction.class);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
                PhotoPreSessionSmartAction photoPreSessionSmartAction = (PhotoPreSessionSmartAction) ((PreSessionSmartAction) obj);
                List listK = photoPreSessionSmartAction.getImages();
                listK.add(mediaMetadata);
                photoPreSessionSmartAction.b(listK);
                photoPreSessionSmartAction.a(true);
                Intrinsics.checkNotNullParameter(photoPreSessionSmartAction, "smartAction");
                b(photoPreSessionSmartAction);
                return;
            }
            if (i2 != 2) {
                return;
            }
            SmartActionsFactory smartActionsFactory2 = SmartActionsFactory.a;
            Intrinsics.checkNotNullParameter(VideoPreSessionSmartAction.class, "clazz");
            Object obj2 = SmartActionsFactory.b.get(VideoPreSessionSmartAction.class);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
            VideoPreSessionSmartAction videoPreSessionSmartAction = (VideoPreSessionSmartAction) ((PreSessionSmartAction) obj2);
            List listM = videoPreSessionSmartAction.getVideos();
            listM.add(mediaMetadata);
            videoPreSessionSmartAction.b(listM);
            videoPreSessionSmartAction.a(true);
            Intrinsics.checkNotNullParameter(videoPreSessionSmartAction, "smartAction");
            b(videoPreSessionSmartAction);
        }
    }

    public static final void b() {
        UploadRepository uploadRepository = j;
        SmartActionsFactory smartActionsFactory = null;
        if (uploadRepository == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadRepository");
            uploadRepository = null;
        }
        uploadRepository.b(MediaFile.Status.Selected);
        UploadRepository uploadRepository2 = j;
        if (uploadRepository2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadRepository");
            uploadRepository2 = null;
        }
        uploadRepository2.b(MediaFile.Status.Pending);
        LocalRepository localRepository = b;
        if (localRepository == null) {
            Intrinsics.throwUninitializedPropertyAccessException("localRepository");
            localRepository = null;
        }
        localRepository.setPendingPsaResultsSent(false);
        SmartActionsFactory smartActionsFactory2 = i;
        if (smartActionsFactory2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smartActionsFactory");
        } else {
            smartActionsFactory = smartActionsFactory2;
        }
        smartActionsFactory.getClass();
        Collection<PreSessionSmartAction> collectionValues = SmartActionsFactory.b.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "smartActionsFactory\n    …tions\n            .values");
        for (PreSessionSmartAction preSessionSmartAction : collectionValues) {
            Intrinsics.checkNotNullExpressionValue(preSessionSmartAction, "smartAction");
            preSessionSmartAction.b();
        }
    }

    public static ArrayList c() {
        ArrayList arrayList = new ArrayList();
        UploadRepository uploadRepository = j;
        UploadRepository uploadRepository2 = null;
        if (uploadRepository == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadRepository");
            uploadRepository = null;
        }
        arrayList.addAll(uploadRepository.a(MediaFile.Status.Selected));
        UploadRepository uploadRepository3 = j;
        if (uploadRepository3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadRepository");
        } else {
            uploadRepository2 = uploadRepository3;
        }
        arrayList.addAll(uploadRepository2.a(MediaFile.Status.Pending));
        return arrayList;
    }

    public static View d() {
        SmartActionListener smartActionListener = e;
        if (smartActionListener != null) {
            return smartActionListener.f();
        }
        return null;
    }

    public static CoBrowseUI e() {
        SmartActionListener smartActionListener = e;
        if (smartActionListener != null) {
            return smartActionListener.d();
        }
        return null;
    }

    public static CommunicationType f() {
        return r;
    }

    public static String g() {
        SmartActionsFactory smartActionsFactory = SmartActionsFactory.a;
        Intrinsics.checkNotNullParameter(TextPreSessionSmartAction.class, "clazz");
        Object obj = SmartActionsFactory.b.get(TextPreSessionSmartAction.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
        return ((TextPreSessionSmartAction) ((PreSessionSmartAction) obj)).getText();
    }

    public static final boolean h() {
        SmartActionsFactory smartActionsFactory = SmartActionsFactory.a;
        Intrinsics.checkNotNullParameter(VerificationPreSessionSmartAction.class, "clazz");
        Object obj = SmartActionsFactory.b.get(VerificationPreSessionSmartAction.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
        return ((VerificationPreSessionSmartAction) ((PreSessionSmartAction) obj)).getVerified();
    }

    public static final void i() {
        MediaResultsListener mediaResultsListener = k;
        if (mediaResultsListener != null) {
            mediaResultsListener.a();
        }
    }

    public static void j() {
        s = true;
    }

    public static void k() {
        for (PreSessionSmartAction preSessionSmartAction : a(l)) {
            SmartActionResultCallback smartActionResultCallback = f;
            if (smartActionResultCallback != null) {
                smartActionResultCallback.a(preSessionSmartAction.a(), preSessionSmartAction.getCompleted());
            }
        }
    }

    public static String b(SmartActionType smartActionType) {
        Intrinsics.checkNotNullParameter(smartActionType, "type");
        int iOrdinal = smartActionType.ordinal();
        if (iOrdinal == 0) {
            SmartActionsFactory smartActionsFactory = SmartActionsFactory.a;
            Intrinsics.checkNotNullParameter(PhotoPreSessionSmartAction.class, "clazz");
            Object obj = SmartActionsFactory.b.get(PhotoPreSessionSmartAction.class);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
            return ((PhotoPreSessionSmartAction) ((PreSessionSmartAction) obj)).getTitle();
        }
        if (iOrdinal == 9) {
            SmartActionsFactory smartActionsFactory2 = SmartActionsFactory.a;
            Intrinsics.checkNotNullParameter(VerificationPreSessionSmartAction.class, "clazz");
            Object obj2 = SmartActionsFactory.b.get(VerificationPreSessionSmartAction.class);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
            return ((VerificationPreSessionSmartAction) ((PreSessionSmartAction) obj2)).getTitle();
        }
        if (iOrdinal == 6) {
            SmartActionsFactory smartActionsFactory3 = SmartActionsFactory.a;
            Intrinsics.checkNotNullParameter(TextPreSessionSmartAction.class, "clazz");
            Object obj3 = SmartActionsFactory.b.get(TextPreSessionSmartAction.class);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
            return ((TextPreSessionSmartAction) ((PreSessionSmartAction) obj3)).getTitle();
        }
        if (iOrdinal != 7) {
            return null;
        }
        SmartActionsFactory smartActionsFactory4 = SmartActionsFactory.a;
        Intrinsics.checkNotNullParameter(VideoPreSessionSmartAction.class, "clazz");
        Object obj4 = SmartActionsFactory.b.get(VideoPreSessionSmartAction.class);
        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
        return ((VideoPreSessionSmartAction) ((PreSessionSmartAction) obj4)).getTitle();
    }

    public static void a() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorRemove;
        SharedPreferences sharedPreferences = d;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorRemove = editorEdit.remove("input_text")) == null) {
            return;
        }
        editorRemove.apply();
    }

    public static void a(PreSessionSmartAction preSessionSmartAction, String str, List list) {
        Intrinsics.checkNotNullParameter(preSessionSmartAction, "smartAction");
        Intrinsics.checkNotNullParameter(str, "cacheFilePath");
        File file = q;
        if (file == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cacheDirectory");
            file = null;
        }
        new File(file, str).delete();
        preSessionSmartAction.i();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (Intrinsics.areEqual(((MediaMetadata) obj).getFromCamera(), Boolean.TRUE)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    String file2 = ((MediaMetadata) it.next()).getFile();
                    if (file2 != null) {
                        new File(file2).delete();
                    }
                } catch (Exception unused) {
                }
            }
        }
        preSessionSmartAction.a(false);
        b(preSessionSmartAction);
    }

    public static void b(PreSessionSmartAction preSessionSmartAction) {
        try {
            File file = q;
            if (file == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cacheDirectory");
                file = null;
            }
            File file2 = new File(file, preSessionSmartAction.getA());
            String json = h.toJson(preSessionSmartAction);
            Intrinsics.checkNotNullExpressionValue(json, "fileContents");
            Intrinsics.checkNotNullParameter(file2, "<this>");
            Intrinsics.checkNotNullParameter(json, "fileContents");
            FileWriter fileWriter = new FileWriter(file2);
            fileWriter.write(json);
            fileWriter.flush();
            fileWriter.close();
        } catch (Exception unused) {
        }
    }

    public static void a(BiometricsVerification biometricsVerification, FragmentManager fragmentManager, boolean z) {
        Intrinsics.checkNotNullParameter(biometricsVerification, "biometricsVerification");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        LocalRepository localRepository = b;
        if (localRepository == null) {
            Intrinsics.throwUninitializedPropertyAccessException("localRepository");
            localRepository = null;
        }
        SmartActionType ongoingSmartAction = localRepository.getOngoingSmartAction();
        if (ongoingSmartAction == null) {
            return;
        }
        SmartActionType smartActionType = SmartActionType.VERIFY;
        if (ongoingSmartAction != smartActionType && a(fragmentManager)) {
            Logger.b("Already the smart action is showing", new Object[0]);
            return;
        }
        if (ongoingSmartAction == smartActionType && biometricsVerification.h) {
            Logger.b("Already the verify smart action is showing", new Object[0]);
            return;
        }
        if (ongoingSmartAction == SmartActionType.COBROWSE) {
            CoBrowseUI coBrowseUIE = e();
            if (coBrowseUIE == null) {
                return;
            } else {
                SmartActionRouter.a(true, coBrowseUIE);
            }
        } else if (ongoingSmartAction == SmartActionType.SCREENSHOT) {
            SmartActionRouter.a(fragmentManager);
        } else {
            Logger.b("Show %s", ongoingSmartAction.name());
            SmartActionRouter.a(biometricsVerification, fragmentManager, ongoingSmartAction, z);
        }
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("AlertDialogFragment");
        AlertDialogFragment alertDialogFragment = fragmentFindFragmentByTag instanceof AlertDialogFragment ? (AlertDialogFragment) fragmentFindFragmentByTag : null;
        if (alertDialogFragment != null) {
            alertDialogFragment.dismiss();
        }
    }

    public static void b(String str) {
        LocalRepository localRepository = SmartActionResultsDelegate.a;
        if (localRepository == null) {
            Intrinsics.throwUninitializedPropertyAccessException("localRepository");
            localRepository = null;
        }
        if (localRepository.isOngoingSmartActionAgentRequest()) {
            SmartActionResultsDelegate.b(str, "canceled");
        } else {
            SmartActionHelper.a(str);
        }
    }

    public static void b(Context context, FragmentManager fragmentManager, SmartActionType smartActionType) {
        String string;
        String str;
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("InCallFragment");
        if (!(fragmentFindFragmentByTag != null ? fragmentFindFragmentByTag.isAdded() : false) || p) {
            return;
        }
        p = true;
        int i2 = AlertDialogFragment.t;
        int iOrdinal = smartActionType.ordinal();
        if (iOrdinal == 0) {
            string = context.getString(R.string.ujet_push_photo_request);
            str = "context.getString(R.stri….ujet_push_photo_request)";
        } else if (iOrdinal == 9) {
            string = context.getString(R.string.ujet_push_verify);
            str = "context.getString(R.string.ujet_push_verify)";
        } else if (iOrdinal == 5) {
            string = context.getString(R.string.ujet_push_screenshot_request);
            str = "context.getString(R.stri…_push_screenshot_request)";
        } else if (iOrdinal == 6) {
            string = context.getString(R.string.ujet_push_text_request);
            str = "context.getString(R.string.ujet_push_text_request)";
        } else if (iOrdinal != 7) {
            string = context.getString(R.string.ujet_common_unlock_phone);
            str = "context.getString(R.stri…ujet_common_unlock_phone)";
        } else {
            string = context.getString(R.string.ujet_push_video_request);
            str = "context.getString(R.stri….ujet_push_video_request)";
        }
        Intrinsics.checkNotNullExpressionValue(string, str);
        AlertDialogFragment alertDialogFragmentA = AlertDialogFragment.Companion.a("InCallFragment", 2, string, false);
        alertDialogFragmentA.s = new Function0<Unit>() { // from class: co.ujet.android.smartaction.manager.SmartActionManager$showUnlockScreenConfirm$1
            public final Object invoke() {
                SmartActionManager.p = false;
                return Unit.INSTANCE;
            }
        };
        alertDialogFragmentA.show(fragmentManager, "AlertDialogFragment");
    }

    public static String a(SmartActionType smartActionType) {
        Intrinsics.checkNotNullParameter(smartActionType, "type");
        int iOrdinal = smartActionType.ordinal();
        if (iOrdinal == 0) {
            SmartActionsFactory smartActionsFactory = SmartActionsFactory.a;
            Intrinsics.checkNotNullParameter(PhotoPreSessionSmartAction.class, "clazz");
            Object obj = SmartActionsFactory.b.get(PhotoPreSessionSmartAction.class);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
            return ((PhotoPreSessionSmartAction) ((PreSessionSmartAction) obj)).getDescription();
        }
        if (iOrdinal == 9) {
            SmartActionsFactory smartActionsFactory2 = SmartActionsFactory.a;
            Intrinsics.checkNotNullParameter(VerificationPreSessionSmartAction.class, "clazz");
            Object obj2 = SmartActionsFactory.b.get(VerificationPreSessionSmartAction.class);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
            return ((VerificationPreSessionSmartAction) ((PreSessionSmartAction) obj2)).getDescription();
        }
        if (iOrdinal == 6) {
            SmartActionsFactory smartActionsFactory3 = SmartActionsFactory.a;
            Intrinsics.checkNotNullParameter(TextPreSessionSmartAction.class, "clazz");
            Object obj3 = SmartActionsFactory.b.get(TextPreSessionSmartAction.class);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
            return ((TextPreSessionSmartAction) ((PreSessionSmartAction) obj3)).getDescription();
        }
        if (iOrdinal != 7) {
            return null;
        }
        SmartActionsFactory smartActionsFactory4 = SmartActionsFactory.a;
        Intrinsics.checkNotNullParameter(VideoPreSessionSmartAction.class, "clazz");
        Object obj4 = SmartActionsFactory.b.get(VideoPreSessionSmartAction.class);
        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
        return ((VideoPreSessionSmartAction) ((PreSessionSmartAction) obj4)).getDescription();
    }

    public static ArrayList a(List list) {
        SmartActionsFactory smartActionsFactory = i;
        if (smartActionsFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smartActionsFactory");
            smartActionsFactory = null;
        }
        smartActionsFactory.getClass();
        Collection collectionValues = SmartActionsFactory.b.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "smartActionsFactory\n    …tions\n            .values");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (list.contains(((PreSessionSmartAction) obj).a())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static void b(PreSessionSmartActionSetting preSessionSmartActionSetting) {
        String title;
        String description;
        String title2;
        String description2;
        String title3;
        String description3;
        String title4;
        PreSessionSmartActionStatus text;
        String description4;
        PreSessionSmartActionStatus text2;
        PreSessionSmartActionStatus video;
        PreSessionSmartActionStatus video2;
        PreSessionSmartActionStatus photo;
        PreSessionSmartActionStatus photo2;
        PreSessionSmartActionStatus verification;
        PreSessionSmartActionStatus verification2;
        SmartActionType smartActionType = SmartActionType.VERIFY;
        Intrinsics.checkNotNullParameter(smartActionType, "smartActionType");
        PreSessionSmartAction preSessionSmartAction = (PreSessionSmartAction) CollectionsKt.first(a(CollectionsKt.listOf(smartActionType)));
        String str = null;
        if (preSessionSmartActionSetting == null || (verification2 = preSessionSmartActionSetting.getVerification()) == null || (title = verification2.getTitle()) == null || StringsKt.isBlank(title)) {
            title = null;
        }
        preSessionSmartAction.c(title);
        if (preSessionSmartActionSetting == null || (verification = preSessionSmartActionSetting.getVerification()) == null || (description = verification.getDescription()) == null || StringsKt.isBlank(description)) {
            description = null;
        }
        preSessionSmartAction.a(description);
        b(preSessionSmartAction);
        SmartActionType smartActionType2 = SmartActionType.PHOTO;
        Intrinsics.checkNotNullParameter(smartActionType2, "smartActionType");
        PreSessionSmartAction preSessionSmartAction2 = (PreSessionSmartAction) CollectionsKt.first(a(CollectionsKt.listOf(smartActionType2)));
        if (preSessionSmartActionSetting == null || (photo2 = preSessionSmartActionSetting.getPhoto()) == null || (title2 = photo2.getTitle()) == null || StringsKt.isBlank(title2)) {
            title2 = null;
        }
        preSessionSmartAction2.c(title2);
        if (preSessionSmartActionSetting == null || (photo = preSessionSmartActionSetting.getPhoto()) == null || (description2 = photo.getDescription()) == null || StringsKt.isBlank(description2)) {
            description2 = null;
        }
        preSessionSmartAction2.a(description2);
        b(preSessionSmartAction2);
        SmartActionType smartActionType3 = SmartActionType.VIDEO;
        Intrinsics.checkNotNullParameter(smartActionType3, "smartActionType");
        PreSessionSmartAction preSessionSmartAction3 = (PreSessionSmartAction) CollectionsKt.first(a(CollectionsKt.listOf(smartActionType3)));
        if (preSessionSmartActionSetting == null || (video2 = preSessionSmartActionSetting.getVideo()) == null || (title3 = video2.getTitle()) == null || StringsKt.isBlank(title3)) {
            title3 = null;
        }
        preSessionSmartAction3.c(title3);
        if (preSessionSmartActionSetting == null || (video = preSessionSmartActionSetting.getVideo()) == null || (description3 = video.getDescription()) == null || StringsKt.isBlank(description3)) {
            description3 = null;
        }
        preSessionSmartAction3.a(description3);
        b(preSessionSmartAction3);
        SmartActionType smartActionType4 = SmartActionType.TEXT;
        Intrinsics.checkNotNullParameter(smartActionType4, "smartActionType");
        PreSessionSmartAction preSessionSmartAction4 = (PreSessionSmartAction) CollectionsKt.first(a(CollectionsKt.listOf(smartActionType4)));
        if (preSessionSmartActionSetting == null || (text2 = preSessionSmartActionSetting.getText()) == null || (title4 = text2.getTitle()) == null || StringsKt.isBlank(title4)) {
            title4 = null;
        }
        preSessionSmartAction4.c(title4);
        if (preSessionSmartActionSetting != null && (text = preSessionSmartActionSetting.getText()) != null && (description4 = text.getDescription()) != null && !StringsKt.isBlank(description4)) {
            str = description4;
        }
        preSessionSmartAction4.a(str);
        b(preSessionSmartAction4);
    }

    public static void a(Context context, SmartActionPushEvent smartActionPushEvent) {
        FragmentManager fragmentManagerC;
        InSessionSmartAction inSessionSmartActionA = SmartActionManagerKt.a(smartActionPushEvent);
        SmartActionType smartActionTypeA = inSessionSmartActionA.a();
        LocalRepository localRepository = b;
        if (localRepository == null) {
            Intrinsics.throwUninitializedPropertyAccessException("localRepository");
            localRepository = null;
        }
        SmartActionType ongoingSmartAction = localRepository.getOngoingSmartAction();
        if (ongoingSmartAction != null) {
            Logger.d("Skip " + smartActionTypeA + " smart action because " + ongoingSmartAction + " is in progress", new Object[0]);
            return;
        }
        r = smartActionPushEvent.getCommunicationType();
        int smartActionId = smartActionPushEvent.getSmartActionId();
        LocalRepository localRepository2 = b;
        if (localRepository2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("localRepository");
            localRepository2 = null;
        }
        localRepository2.setOngoingSmartAction(smartActionId, smartActionTypeA, true);
        String str = r == CommunicationType.Chat ? "chats" : "calls";
        ApiManager apiManager = c;
        if (apiManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apiManager");
            apiManager = null;
        }
        SmartActionHelper.a(apiManager, str, smartActionPushEvent.getCommunicationId(), smartActionPushEvent.getSmartActionId());
        SmartActionListener smartActionListener = e;
        if (smartActionListener != null && smartActionListener.a()) {
            SmartActionListener smartActionListener2 = e;
            if (smartActionListener2 != null) {
                String message = smartActionPushEvent.getMessage();
                if (message == null) {
                    return;
                } else {
                    smartActionListener2.b(message);
                }
            }
            SmartActionListener smartActionListener3 = e;
            if (smartActionListener3 == null || (fragmentManagerC = smartActionListener3.c()) == null) {
                return;
            }
            a(context, fragmentManagerC, smartActionTypeA);
            return;
        }
        ApplicationUtil.f(context);
        int iOrdinal = smartActionTypeA.ordinal();
        if (iOrdinal == 5) {
            SmartActionListener smartActionListener4 = e;
            SmartActionRouter.a(smartActionListener4 != null ? smartActionListener4.c() : null);
        } else if (iOrdinal != 10) {
            inSessionSmartActionA.a(context);
        } else {
            CoBrowseUI coBrowseUIE = e();
            if (coBrowseUIE == null) {
                return;
            } else {
                SmartActionRouter.a(true, coBrowseUIE);
            }
        }
        Logger.e(smartActionTypeA + " push handled for {" + str + ", " + smartActionPushEvent + ".communicationId}", new Object[0]);
    }

    public static void a(Context context, FragmentManager fragmentManager, SmartActionType smartActionType) {
        DialogFragment dialogFragment;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(smartActionType, "smartActionType");
        if (a(fragmentManager)) {
            if (!a(context)) {
                Logger.b("Already the smart action is showing", new Object[0]);
                return;
            }
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            if (a(fragmentManager)) {
                List fragments = fragmentManager.getFragments();
                Intrinsics.checkNotNullExpressionValue(fragments, "fragmentManager.fragments");
                if (fragments.size() != 0) {
                    Fragment fragment = (Fragment) fragments.get(fragments.size() - 1);
                    Intrinsics.checkNotNullExpressionValue(fragment, "lastFragment");
                    if ((fragment instanceof PhotoSourceDialogFragment) || (fragment instanceof PhotoSelectedDialogFragment) || (fragment instanceof ScreenshotConfirmDialogFragment) || (fragment instanceof ScreenshotPreviewDialogFragment) || (fragment instanceof VideoSourceDialogFragment) || (fragment instanceof VideoPreviewDialogFragment) || (fragment instanceof TextRequestDialogFragment)) {
                        dialogFragment = fragment instanceof BaseDialogFragment ? (BaseDialogFragment) fragment : null;
                        if (dialogFragment != null) {
                            dialogFragment.dismissAllowingStateLoss();
                        }
                    }
                }
            }
            b(context, fragmentManager, smartActionType);
            ApplicationUtil.f(context);
            Logger.b("Dismiss smart action and show unlock screen: %s", smartActionType.name());
            return;
        }
        if (!p) {
            if (a(context)) {
                b(context, fragmentManager, smartActionType);
                ApplicationUtil.f(context);
                Logger.b("Show unlock screen: %s", smartActionType.name());
                return;
            } else {
                SmartActionListener smartActionListener = e;
                if (smartActionListener != null) {
                    smartActionListener.g();
                }
                ApplicationUtil.f(context);
                Logger.b("Show smart action: %s", smartActionType.name());
                return;
            }
        }
        if (a(context)) {
            Logger.b("Waiting for confirming of screen unlock", new Object[0]);
            return;
        }
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("InCallFragment");
        if ((fragmentFindFragmentByTag != null ? fragmentFindFragmentByTag.isAdded() : false) && p) {
            p = false;
            List fragments2 = fragmentManager.getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments2, "fragmentManager.fragments");
            Object objLastOrNull = CollectionsKt.lastOrNull(fragments2);
            dialogFragment = objLastOrNull instanceof AlertDialogFragment ? (AlertDialogFragment) objLastOrNull : null;
            if (dialogFragment != null) {
                dialogFragment.dismissAllowingStateLoss();
            }
        }
        SmartActionListener smartActionListener2 = e;
        if (smartActionListener2 != null) {
            smartActionListener2.g();
        }
        Logger.b("Dismiss unlock screen confirm and show smart action: %s", smartActionType.name());
    }

    public static void a(Context context, LifecycleCoroutineScope lifecycleCoroutineScope, SmartActionListener smartActionListener, MediaUploader.MediaUploadListener mediaUploadListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "lifecycleCoroutineScope");
        Intrinsics.checkNotNullParameter(smartActionListener, "smartActionListener");
        Intrinsics.checkNotNullParameter(mediaUploadListener, "mediaUploadListener");
        e = smartActionListener;
        MediaUploader mediaUploader = SmartActionResultsDelegate.c;
        if (mediaUploader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaUploader");
            mediaUploader = null;
        }
        mediaUploader.c = mediaUploadListener;
        BuildersKt.launch$default(lifecycleCoroutineScope, (CoroutineContext) null, (CoroutineStart) null, new SmartActionManager$initializePushEvents$1(context, null), 3, (Object) null);
    }

    public static boolean a(Context context) {
        Object systemService = context.getSystemService("keyguard");
        KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
        return keyguardManager != null && keyguardManager.isKeyguardLocked() && keyguardManager.isKeyguardSecure();
    }

    public static boolean a(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        List<Fragment> fragments = fragmentManager.getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "fragmentManager.fragments");
        if (fragments.size() == 0) {
            return false;
        }
        for (Fragment fragment : fragments) {
            Intrinsics.checkNotNullExpressionValue(fragment, "fragment");
            if ((fragment instanceof PhotoSourceDialogFragment) || (fragment instanceof PhotoSelectedDialogFragment) || (fragment instanceof ScreenshotConfirmDialogFragment) || (fragment instanceof ScreenshotPreviewDialogFragment) || (fragment instanceof VideoSourceDialogFragment) || (fragment instanceof VideoPreviewDialogFragment) || (fragment instanceof TextRequestDialogFragment)) {
                return true;
            }
        }
        return false;
    }

    public static void a(SmartActionType smartActionType, int i2) {
        Intrinsics.checkNotNullParameter(smartActionType, "type");
        int iOrdinal = smartActionType.ordinal();
        UploadRepository uploadRepository = null;
        if (iOrdinal != 0) {
            if (iOrdinal != 7) {
                return;
            }
            SmartActionsFactory smartActionsFactory = SmartActionsFactory.a;
            Intrinsics.checkNotNullParameter(VideoPreSessionSmartAction.class, "clazz");
            Object obj = SmartActionsFactory.b.get(VideoPreSessionSmartAction.class);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
            VideoPreSessionSmartAction videoPreSessionSmartAction = (VideoPreSessionSmartAction) ((PreSessionSmartAction) obj);
            UploadRepository uploadRepository2 = j;
            if (uploadRepository2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uploadRepository");
            } else {
                uploadRepository = uploadRepository2;
            }
            videoPreSessionSmartAction.a(uploadRepository.a(MediaFile.Status.Selected, MediaFile.Type.Video));
            return;
        }
        UploadRepository uploadRepository3 = j;
        if (uploadRepository3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadRepository");
        } else {
            uploadRepository = uploadRepository3;
        }
        MediaFile mediaFileC = uploadRepository.c(i2);
        if (mediaFileC == null) {
            return;
        }
        SmartActionsFactory smartActionsFactory2 = SmartActionsFactory.a;
        Intrinsics.checkNotNullParameter(PhotoPreSessionSmartAction.class, "clazz");
        Object obj2 = SmartActionsFactory.b.get(PhotoPreSessionSmartAction.class);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
        ((PhotoPreSessionSmartAction) ((PreSessionSmartAction) obj2)).a(CollectionsKt.listOf(mediaFileC));
    }

    public static PreSessionSmartAction a(Class cls, PreSessionSmartAction preSessionSmartAction, String str) {
        String text;
        Intrinsics.checkNotNullParameter(cls, "clazz");
        Intrinsics.checkNotNullParameter(preSessionSmartAction, "smartAction");
        Intrinsics.checkNotNullParameter(str, "cacheFilePath");
        try {
            File file = q;
            if (file == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cacheDirectory");
                file = null;
            }
            File file2 = new File(file, str);
            Intrinsics.checkNotNullParameter(file2, "<this>");
            try {
                FileReader fileReader = new FileReader(file2);
                text = TextStreamsKt.readText(fileReader);
                fileReader.close();
            } catch (Exception unused) {
                text = null;
            }
            PreSessionSmartAction preSessionSmartAction2 = (PreSessionSmartAction) h.fromJson(text, cls);
            preSessionSmartAction.b(preSessionSmartAction2 != null ? preSessionSmartAction2.getEnabled() : false);
            preSessionSmartAction.a(preSessionSmartAction2 != null ? preSessionSmartAction2.getCompleted() : false);
            preSessionSmartAction.c(preSessionSmartAction2 != null ? preSessionSmartAction2.getTitle() : null);
            preSessionSmartAction.a(preSessionSmartAction2 != null ? preSessionSmartAction2.getDescription() : null);
            return preSessionSmartAction2;
        } catch (Exception e2) {
            System.out.print((Object) e2.getMessage());
            return null;
        }
    }

    public static void a(String str) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        Intrinsics.checkNotNullParameter(str, "inputText");
        SharedPreferences sharedPreferences = d;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutString = editorEdit.putString("input_text", str)) == null) {
            return;
        }
        editorPutString.apply();
    }

    public static void a(PreSessionSmartAction preSessionSmartAction) {
        Intrinsics.checkNotNullParameter(preSessionSmartAction, "smartAction");
        b(preSessionSmartAction);
    }

    public static void a(PreSessionSmartActionSetting preSessionSmartActionSetting) {
        PreSessionSmartActionStatus text;
        PreSessionSmartActionStatus video;
        PreSessionSmartActionStatus photo;
        PreSessionSmartActionStatus verification;
        Boolean enabled = null;
        ArrayList arrayListA = ListExtensionsKt.a(ListExtensionsKt.a(ListExtensionsKt.a(new ArrayList(), (preSessionSmartActionSetting == null || (verification = preSessionSmartActionSetting.getVerification()) == null) ? null : verification.getEnabled(), SmartActionType.VERIFY), (preSessionSmartActionSetting == null || (photo = preSessionSmartActionSetting.getPhoto()) == null) ? null : photo.getEnabled(), SmartActionType.PHOTO), (preSessionSmartActionSetting == null || (video = preSessionSmartActionSetting.getVideo()) == null) ? null : video.getEnabled(), SmartActionType.VIDEO);
        if (preSessionSmartActionSetting != null && (text = preSessionSmartActionSetting.getText()) != null) {
            enabled = text.getEnabled();
        }
        l = ListExtensionsKt.a(arrayListA, enabled, SmartActionType.TEXT);
    }

    public static void a(Communication communication) {
        SmartActionResultsDelegate.d = communication;
        if (communication != null) {
            LocalRepository localRepository = SmartActionResultsDelegate.a;
            LocalRepository localRepository2 = null;
            if (localRepository == null) {
                Intrinsics.throwUninitializedPropertyAccessException("localRepository");
                localRepository = null;
            }
            if (localRepository.isOngoingSmartActionAgentRequest()) {
                return;
            }
            LocalRepository localRepository3 = SmartActionResultsDelegate.a;
            if (localRepository3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("localRepository");
                localRepository3 = null;
            }
            if (localRepository3.isPendingPsaResultsSent()) {
                return;
            }
            SmartActionsFactory smartActionsFactory = SmartActionsFactory.a;
            Intrinsics.checkNotNullParameter(VerificationPreSessionSmartAction.class, "clazz");
            HashMap map = SmartActionsFactory.b;
            Object obj = map.get(VerificationPreSessionSmartAction.class);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
            VerificationPreSessionSmartAction verificationPreSessionSmartAction = (VerificationPreSessionSmartAction) ((PreSessionSmartAction) obj);
            if (verificationPreSessionSmartAction.getCompleted()) {
                SmartActionResultsDelegate.a();
            } else if (verificationPreSessionSmartAction.getStatus() != null) {
                SmartActionResultsDelegate.a("verification", verificationPreSessionSmartAction.getStatus());
            }
            Intrinsics.checkNotNullParameter(PhotoPreSessionSmartAction.class, "clazz");
            Object obj2 = map.get(PhotoPreSessionSmartAction.class);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
            PhotoPreSessionSmartAction photoPreSessionSmartAction = (PhotoPreSessionSmartAction) ((PreSessionSmartAction) obj2);
            if (photoPreSessionSmartAction.getCompleted()) {
                Communication communication2 = SmartActionResultsDelegate.d;
                if (communication2 != null) {
                    MediaUploader mediaUploader = SmartActionResultsDelegate.c;
                    if (mediaUploader == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mediaUploader");
                        mediaUploader = null;
                    }
                    MediaFile.Type type = MediaFile.Type.Photo;
                    LocalRepository localRepository4 = SmartActionResultsDelegate.a;
                    if (localRepository4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("localRepository");
                        localRepository4 = null;
                    }
                    mediaUploader.a(communication2, type, localRepository4.getOngoingSmartActionId());
                }
            } else if (photoPreSessionSmartAction.getStatus() != null) {
                SmartActionResultsDelegate.a("photo", photoPreSessionSmartAction.getStatus());
            }
            Intrinsics.checkNotNullParameter(VideoPreSessionSmartAction.class, "clazz");
            Object obj3 = map.get(VideoPreSessionSmartAction.class);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
            VideoPreSessionSmartAction videoPreSessionSmartAction = (VideoPreSessionSmartAction) ((PreSessionSmartAction) obj3);
            if (videoPreSessionSmartAction.getCompleted()) {
                Communication communication3 = SmartActionResultsDelegate.d;
                if (communication3 != null) {
                    MediaUploader mediaUploader2 = SmartActionResultsDelegate.c;
                    if (mediaUploader2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mediaUploader");
                        mediaUploader2 = null;
                    }
                    MediaFile.Type type2 = MediaFile.Type.Video;
                    LocalRepository localRepository5 = SmartActionResultsDelegate.a;
                    if (localRepository5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("localRepository");
                        localRepository5 = null;
                    }
                    mediaUploader2.a(communication3, type2, localRepository5.getOngoingSmartActionId());
                }
            } else if (videoPreSessionSmartAction.getStatus() != null) {
                SmartActionResultsDelegate.a("video", videoPreSessionSmartAction.getStatus());
            }
            Intrinsics.checkNotNullParameter(TextPreSessionSmartAction.class, "clazz");
            Object obj4 = map.get(TextPreSessionSmartAction.class);
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
            TextPreSessionSmartAction textPreSessionSmartAction = (TextPreSessionSmartAction) ((PreSessionSmartAction) obj4);
            if (textPreSessionSmartAction.getCompleted()) {
                SmartActionResultsDelegate.a(textPreSessionSmartAction.getText());
            } else if (textPreSessionSmartAction.getStatus() != null) {
                SmartActionResultsDelegate.a(MessagingConstants.ContentCard.UIKeys.TEXT, textPreSessionSmartAction.getStatus());
            }
            LocalRepository localRepository6 = SmartActionResultsDelegate.a;
            if (localRepository6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("localRepository");
            } else {
                localRepository2 = localRepository6;
            }
            localRepository2.setPendingPsaResultsSent(true);
        }
    }

    public static void a(Context context, SmartActionType smartActionType, CommunicationType communicationType) {
        CoBrowseUI coBrowseUIE;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(smartActionType, "smartActionType");
        Intrinsics.checkNotNullParameter(communicationType, "communicationType");
        r = communicationType;
        int iOrdinal = smartActionType.ordinal();
        LocalRepository localRepository = null;
        if (iOrdinal == 0) {
            PhotoSmartAction photoSmartAction = new PhotoSmartAction(communicationType);
            LocalRepository localRepository2 = b;
            if (localRepository2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("localRepository");
                localRepository2 = null;
            }
            if (localRepository2.getOngoingSmartAction() != null) {
                return;
            }
            SmartActionType smartActionType2 = SmartActionType.PHOTO;
            LocalRepository localRepository3 = b;
            if (localRepository3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("localRepository");
            } else {
                localRepository = localRepository3;
            }
            localRepository.setOngoingSmartAction(0, smartActionType2, false);
            photoSmartAction.a(context);
            return;
        }
        if (iOrdinal == 1) {
            TakePhotoSmartAction takePhotoSmartAction = new TakePhotoSmartAction(communicationType);
            LocalRepository localRepository4 = b;
            if (localRepository4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("localRepository");
                localRepository4 = null;
            }
            if (localRepository4.getOngoingSmartAction() != null) {
                return;
            }
            SmartActionType smartActionType3 = SmartActionType.TAKE_PHOTO;
            LocalRepository localRepository5 = b;
            if (localRepository5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("localRepository");
            } else {
                localRepository = localRepository5;
            }
            localRepository.setOngoingSmartAction(0, smartActionType3, false);
            takePhotoSmartAction.a(context);
            return;
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 10 && (coBrowseUIE = e()) != null) {
                SmartActionRouter.a(false, coBrowseUIE);
                return;
            }
            return;
        }
        SelectPhotoFromLibrarySmartAction selectPhotoFromLibrarySmartAction = new SelectPhotoFromLibrarySmartAction(communicationType);
        LocalRepository localRepository6 = b;
        if (localRepository6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("localRepository");
            localRepository6 = null;
        }
        if (localRepository6.getOngoingSmartAction() != null) {
            return;
        }
        SmartActionType smartActionType4 = SmartActionType.SELECT_PHOTO_FROM_LIBRARY;
        LocalRepository localRepository7 = b;
        if (localRepository7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("localRepository");
        } else {
            localRepository = localRepository7;
        }
        localRepository.setOngoingSmartAction(0, smartActionType4, false);
        selectPhotoFromLibrarySmartAction.a(context);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062 A[PHI: r0
  0x0062: PHI (r0v6 com.google.android.material.button.MaterialButton) = (r0v2 com.google.android.material.button.MaterialButton), (r0v7 com.google.android.material.button.MaterialButton) binds: [B:26:0x005f, B:19:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    public static void a(CommunicationType communicationType, View view, boolean z) {
        MaterialButton materialButton;
        Intrinsics.checkNotNullParameter(communicationType, "communicationType");
        r = communicationType;
        CoBrowseUI coBrowseUIE = e();
        if (coBrowseUIE == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(coBrowseUIE, "coBrowseUI");
        Intrinsics.checkNotNullParameter(communicationType, "communicationType");
        Intrinsics.checkNotNullParameter(communicationType, "communicationType");
        CoBrowseHandler coBrowseHandler = (CoBrowseHandler) coBrowseUIE.f.getValue();
        coBrowseHandler.getClass();
        Intrinsics.checkNotNullParameter(communicationType, "communicationType");
        CoBrowseUI coBrowseUI = coBrowseHandler.a;
        int i2 = 0;
        boolean z2 = Cobrowse.INSTANCE.isEnabled() && z;
        coBrowseUI.getClass();
        Intrinsics.checkNotNullParameter(communicationType, "communicationType");
        int iOrdinal = communicationType.ordinal();
        if (iOrdinal == 0) {
            materialButton = view instanceof LinearLayout ? (LinearLayout) view : null;
            if (materialButton == null) {
                return;
            }
            if (!z2) {
                i2 = 8;
            }
        } else {
            if (iOrdinal != 1) {
                return;
            }
            materialButton = view instanceof MaterialButton ? (MaterialButton) view : null;
            if (materialButton == null) {
                return;
            }
            if (!z2) {
                i2 = 8;
            }
        }
        materialButton.setVisibility(i2);
    }
}
