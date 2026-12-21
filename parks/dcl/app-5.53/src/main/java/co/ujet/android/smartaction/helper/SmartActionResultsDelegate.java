package co.ujet.android.smartaction.helper;

import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.request.SendTextRequest;
import co.ujet.android.api.request.VerifyRequest;
import co.ujet.android.api.response.VerificationResponse;
import co.ujet.android.app.loadingstate.ChannelType;
import co.ujet.android.clean.presentation.psa.PsaPresenter;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.constant.CommunicationType;
import co.ujet.android.data.model.Communication;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.service.common.MediaUploader;
import co.ujet.android.smartaction.PreSessionSmartAction;
import co.ujet.android.smartaction.data.SmartActionType;
import co.ujet.android.smartaction.factory.SmartActionsFactory;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.smartaction.presession.PhotoPreSessionSmartAction;
import co.ujet.android.smartaction.presession.TextPreSessionSmartAction;
import co.ujet.android.smartaction.presession.VerificationPreSessionSmartAction;
import co.ujet.android.smartaction.presession.VideoPreSessionSmartAction;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/smartaction/helper/SmartActionResultsDelegate;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class SmartActionResultsDelegate {
    public static LocalRepository a;
    public static ApiManager b;
    public static MediaUploader c;
    public static Communication d;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[MediaFile.Type.values().length];
            try {
                iArr[MediaFile.Type.Photo.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaFile.Type.Video.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
            int[] iArr2 = new int[SmartActionType.values().length];
            try {
                iArr2[9] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[0] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[7] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[6] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0088  */
    public static void a(SmartActionType smartActionType, String str, PsaPresenter psaPresenter) {
        PreSessionSmartAction preSessionSmartAction;
        int iOrdinal = smartActionType.ordinal();
        if (iOrdinal == 0) {
            PhotoPreSessionSmartAction photoPreSessionSmartAction = (PhotoPreSessionSmartAction) SmartActionsFactory.a(PhotoPreSessionSmartAction.class);
            photoPreSessionSmartAction.d(SmartActionHelper.a());
            preSessionSmartAction = photoPreSessionSmartAction;
        } else {
            if (iOrdinal != 9) {
                if (iOrdinal == 6) {
                    TextPreSessionSmartAction textPreSessionSmartAction = (TextPreSessionSmartAction) SmartActionsFactory.a(TextPreSessionSmartAction.class);
                    if (str == null) {
                        return;
                    }
                    textPreSessionSmartAction.f(str);
                    textPreSessionSmartAction.a(true);
                    textPreSessionSmartAction.e("finished");
                    textPreSessionSmartAction.d(SmartActionHelper.a());
                    SmartActionManager.a(textPreSessionSmartAction);
                } else {
                    if (iOrdinal != 7) {
                        Logger.f("Smart action type not supported: " + smartActionType, new Object[0]);
                        return;
                    }
                    VideoPreSessionSmartAction videoPreSessionSmartAction = (VideoPreSessionSmartAction) SmartActionsFactory.a(VideoPreSessionSmartAction.class);
                    videoPreSessionSmartAction.d(SmartActionHelper.a());
                    preSessionSmartAction = videoPreSessionSmartAction;
                }
                if (psaPresenter != null) {
                    psaPresenter.a(smartActionType, true);
                }
                SmartActionManager.j();
            }
            VerificationPreSessionSmartAction verificationPreSessionSmartAction = (VerificationPreSessionSmartAction) SmartActionsFactory.a(VerificationPreSessionSmartAction.class);
            verificationPreSessionSmartAction.a(true);
            verificationPreSessionSmartAction.n();
            verificationPreSessionSmartAction.e("finished");
            verificationPreSessionSmartAction.d(SmartActionHelper.a());
            preSessionSmartAction = verificationPreSessionSmartAction;
        }
        SmartActionManager.a(preSessionSmartAction);
        if (psaPresenter != null) {
            psaPresenter.a(smartActionType, true);
        }
        SmartActionManager.j();
    }

    public static void b(String str, String str2) {
        ApiManager apiManager = b;
        LocalRepository localRepository = null;
        if (apiManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apiManager");
            apiManager = null;
        }
        LocalRepository localRepository2 = a;
        if (localRepository2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("localRepository");
        } else {
            localRepository = localRepository2;
        }
        SmartActionHelper.a(apiManager, localRepository, str, str2);
    }

    public static void a(String str, String str2) {
        ApiManager apiManager = b;
        LocalRepository localRepository = null;
        if (apiManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apiManager");
            apiManager = null;
        }
        LocalRepository localRepository2 = a;
        if (localRepository2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("localRepository");
        } else {
            localRepository = localRepository2;
        }
        if (str2 == null) {
            return;
        }
        SmartActionHelper.a(apiManager, localRepository, str, str2, 0);
    }

    public static void a(String str) {
        String strL;
        Communication communication;
        if (d == null) {
            return;
        }
        ApiManager apiManager = b;
        Integer numValueOf = null;
        LocalRepository localRepository = null;
        if (apiManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apiManager");
            apiManager = null;
        }
        Communication communication2 = d;
        if (communication2 == null || (strL = communication2.getA()) == null || (communication = d) == null) {
            return;
        }
        int id = communication.getId();
        LocalRepository localRepository2 = a;
        if (localRepository2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("localRepository");
            localRepository2 = null;
        }
        if (localRepository2.getOngoingSmartActionId() > 0) {
            LocalRepository localRepository3 = a;
            if (localRepository3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("localRepository");
            } else {
                localRepository = localRepository3;
            }
            numValueOf = Integer.valueOf(localRepository.getOngoingSmartActionId());
        }
        apiManager.a(strL, id, new SendTextRequest(str, numValueOf), new ApiCallback<Map<?, ?>>() { // from class: co.ujet.android.smartaction.helper.SmartActionResultsDelegate$sendText$1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(th, "throwable");
                SmartActionResultsDelegate.a(MessagingConstants.ContentCard.UIKeys.TEXT, "failed");
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(apiResponse, "response");
                SmartActionResultsDelegate.a(MessagingConstants.ContentCard.UIKeys.TEXT, "finished");
            }
        });
    }

    public static void a(MediaFile.Type type, boolean z, PsaPresenter psaPresenter) {
        Unit unit;
        SmartActionType smartActionType;
        Communication communication = d;
        if (communication != null) {
            MediaUploader mediaUploader = c;
            if (mediaUploader == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaUploader");
                mediaUploader = null;
            }
            if (type == null) {
                return;
            }
            LocalRepository localRepository = a;
            if (localRepository == null) {
                Intrinsics.throwUninitializedPropertyAccessException("localRepository");
                localRepository = null;
            }
            mediaUploader.a(communication, type, localRepository.getOngoingSmartActionId());
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            Logger.f("No ongoing communication but tried to send %s", type);
        }
        if (z || psaPresenter == null) {
            return;
        }
        CommunicationType communicationType = SmartActionManager.r;
        if ((communicationType == CommunicationType.Chat || communicationType == CommunicationType.IncomingCall || SmartActionManager.n == ChannelType.ChannelEmail) && type != null) {
            int i = WhenMappings.a[type.ordinal()];
            if (i != 1) {
                smartActionType = i != 2 ? null : SmartActionType.VIDEO;
            } else {
                smartActionType = SmartActionType.PHOTO;
            }
            if (smartActionType == null) {
                return;
            }
            a(smartActionType, (String) null, psaPresenter);
        }
    }

    public static void a() {
        String strL;
        Communication communication;
        if (d == null) {
            return;
        }
        ApiManager apiManager = b;
        Integer numValueOf = null;
        LocalRepository localRepository = null;
        if (apiManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apiManager");
            apiManager = null;
        }
        Communication communication2 = d;
        if (communication2 == null || (strL = communication2.getA()) == null || (communication = d) == null) {
            return;
        }
        int id = communication.getId();
        LocalRepository localRepository2 = a;
        if (localRepository2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("localRepository");
            localRepository2 = null;
        }
        if (localRepository2.getOngoingSmartActionId() > 0) {
            LocalRepository localRepository3 = a;
            if (localRepository3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("localRepository");
            } else {
                localRepository = localRepository3;
            }
            numValueOf = Integer.valueOf(localRepository.getOngoingSmartActionId());
        }
        apiManager.a(strL, id, new VerifyRequest(numValueOf), new ApiCallback<VerificationResponse>() { // from class: co.ujet.android.smartaction.helper.SmartActionResultsDelegate$sendVerification$1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(th, "throwable");
                SmartActionResultsDelegate.a("verification", "failed");
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(apiResponse, "response");
                SmartActionResultsDelegate.a("verification", "finished");
            }
        });
    }
}
