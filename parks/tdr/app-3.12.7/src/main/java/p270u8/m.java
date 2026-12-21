package p270u8;

import jp.tokyodisneyresort.portalapp.domain.apis.VideoDownloadService;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p221qb.E;
import retrofit2.Call;

/* JADX INFO: compiled from: VideoDownloadLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\r\u0010\u000ej\u0002\b\u000fj\u0002\b\u0006j\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\rj\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b ¨\u0006!"}, d2 = {"Lu8/m;", "", "<init>", "(Ljava/lang/String;I)V", "", "folder", "b", "(Ljava/lang/String;)Ljava/lang/String;", "animationVersion", "Ljp/tokyodisneyresort/portalapp/domain/apis/VideoDownloadService;", "videoDownloadService", "Lretrofit2/Call;", "Lqb/E;", "g", "(Ljava/lang/String;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/apis/VideoDownloadService;)Lretrofit2/Call;", "a", "c", "d", "e", "f", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum m {
    SMART_KEY_MAGIC { // from class: u8.m.g
        @Override // p270u8.m
        public String b(String folder) {
            C4448t.f(folder, "folder");
            return "oc_magic_" + folder + ".mp4";
        }

        @Override // p270u8.m
        public Call<E> g(String animationVersion, String folder, VideoDownloadService videoDownloadService) {
            C4448t.f(animationVersion, "animationVersion");
            C4448t.f(folder, "folder");
            C4448t.f(videoDownloadService, "videoDownloadService");
            return videoDownloadService.downloadSmartKeyMagicVideo(animationVersion, folder);
        }
    },
    SMART_KEY_MAGIC_STAND { // from class: u8.m.h
        @Override // p270u8.m
        public String b(String folder) {
            C4448t.f(folder, "folder");
            return "oc_magic_stand_by_" + folder + ".mp4";
        }

        @Override // p270u8.m
        public Call<E> g(String animationVersion, String folder, VideoDownloadService videoDownloadService) {
            C4448t.f(animationVersion, "animationVersion");
            C4448t.f(folder, "folder");
            C4448t.f(videoDownloadService, "videoDownloadService");
            return videoDownloadService.downloadSmartKeyMagicStandVideo(animationVersion, folder);
        }
    },
    SMART_KEY_UNLOCK_TAP { // from class: u8.m.s
        @Override // p270u8.m
        public String b(String folder) {
            C4448t.f(folder, "folder");
            return "oc_unlock_tap_" + folder + ".mp4";
        }

        @Override // p270u8.m
        public Call<E> g(String animationVersion, String folder, VideoDownloadService videoDownloadService) {
            C4448t.f(animationVersion, "animationVersion");
            C4448t.f(folder, "folder");
            C4448t.f(videoDownloadService, "videoDownloadService");
            return videoDownloadService.downloadSmartKeyUnlockTapVideo(animationVersion, folder);
        }
    },
    SMART_KEY_STAND_BY_A { // from class: u8.m.k
        @Override // p270u8.m
        public String b(String folder) {
            C4448t.f(folder, "folder");
            return "oc_unlock_stand_by_a_" + folder + ".mp4";
        }

        @Override // p270u8.m
        public Call<E> g(String animationVersion, String folder, VideoDownloadService videoDownloadService) {
            C4448t.f(animationVersion, "animationVersion");
            C4448t.f(folder, "folder");
            C4448t.f(videoDownloadService, "videoDownloadService");
            return videoDownloadService.downloadSmartKeyStandbyAVideo(animationVersion, folder);
        }
    },
    SMART_KEY_STAND_BY_B_START { // from class: u8.m.n
        @Override // p270u8.m
        public String b(String folder) {
            C4448t.f(folder, "folder");
            return "oc_unlock_stand_by_b_start_" + folder + ".mp4";
        }

        @Override // p270u8.m
        public Call<E> g(String animationVersion, String folder, VideoDownloadService videoDownloadService) {
            C4448t.f(animationVersion, "animationVersion");
            C4448t.f(folder, "folder");
            C4448t.f(videoDownloadService, "videoDownloadService");
            return videoDownloadService.downloadSmartKeyStandbyBStartVideo(animationVersion, folder);
        }
    },
    SMART_KEY_STAND_BY_B { // from class: u8.m.m
        @Override // p270u8.m
        public String b(String folder) {
            C4448t.f(folder, "folder");
            return "oc_unlock_stand_by_b_" + folder + ".mp4";
        }

        @Override // p270u8.m
        public Call<E> g(String animationVersion, String folder, VideoDownloadService videoDownloadService) {
            C4448t.f(animationVersion, "animationVersion");
            C4448t.f(folder, "folder");
            C4448t.f(videoDownloadService, "videoDownloadService");
            return videoDownloadService.downloadSmartKeyStandbyBVideo(animationVersion, folder);
        }
    },
    SMART_KEY_SUCCESS { // from class: u8.m.q
        @Override // p270u8.m
        public String b(String folder) {
            C4448t.f(folder, "folder");
            return "oc_unlock_success_" + folder + ".mp4";
        }

        @Override // p270u8.m
        public Call<E> g(String animationVersion, String folder, VideoDownloadService videoDownloadService) {
            C4448t.f(animationVersion, "animationVersion");
            C4448t.f(folder, "folder");
            C4448t.f(videoDownloadService, "videoDownloadService");
            return videoDownloadService.downloadSmartKeySuccessVideo(animationVersion, folder);
        }
    },
    SMART_KEY_ERROR_A { // from class: u8.m.c
        @Override // p270u8.m
        public String b(String folder) {
            C4448t.f(folder, "folder");
            return "oc_unlock_error_a_" + folder + ".mp4";
        }

        @Override // p270u8.m
        public Call<E> g(String animationVersion, String folder, VideoDownloadService videoDownloadService) {
            C4448t.f(animationVersion, "animationVersion");
            C4448t.f(folder, "folder");
            C4448t.f(videoDownloadService, "videoDownloadService");
            return videoDownloadService.downloadSmartKeyErrorAVideo(animationVersion, folder);
        }
    },
    SMART_KEY_ERROR_B { // from class: u8.m.e
        @Override // p270u8.m
        public String b(String folder) {
            C4448t.f(folder, "folder");
            return "oc_unlock_error_b_" + folder + ".mp4";
        }

        @Override // p270u8.m
        public Call<E> g(String animationVersion, String folder, VideoDownloadService videoDownloadService) {
            C4448t.f(animationVersion, "animationVersion");
            C4448t.f(folder, "folder");
            C4448t.f(videoDownloadService, "videoDownloadService");
            return videoDownloadService.downloadSmartKeyErrorBVideo(animationVersion, folder);
        }
    },
    SMART_KEY_CANCEL { // from class: u8.m.a
        @Override // p270u8.m
        public String b(String folder) {
            C4448t.f(folder, "folder");
            return "oc_unlock_stand_by_cancel_" + folder + ".mp4";
        }

        @Override // p270u8.m
        public Call<E> g(String animationVersion, String folder, VideoDownloadService videoDownloadService) {
            C4448t.f(animationVersion, "animationVersion");
            C4448t.f(folder, "folder");
            C4448t.f(videoDownloadService, "videoDownloadService");
            return videoDownloadService.downloadSmartKeyCancelVideo(animationVersion, folder);
        }
    },
    SMART_KEY_MAGIC_VIP { // from class: u8.m.j
        @Override // p270u8.m
        public String b(String folder) {
            C4448t.f(folder, "folder");
            return "oc_magic_vip_" + folder + ".mp4";
        }

        @Override // p270u8.m
        public Call<E> g(String animationVersion, String folder, VideoDownloadService videoDownloadService) {
            C4448t.f(animationVersion, "animationVersion");
            C4448t.f(folder, "folder");
            C4448t.f(videoDownloadService, "videoDownloadService");
            return videoDownloadService.downloadSmartKeyMagicVipVideo(animationVersion, folder);
        }
    },
    SMART_KEY_MAGIC_STAND_VIP { // from class: u8.m.i
        @Override // p270u8.m
        public String b(String folder) {
            C4448t.f(folder, "folder");
            return "oc_magic_stand_by_vip_" + folder + ".mp4";
        }

        @Override // p270u8.m
        public Call<E> g(String animationVersion, String folder, VideoDownloadService videoDownloadService) {
            C4448t.f(animationVersion, "animationVersion");
            C4448t.f(folder, "folder");
            C4448t.f(videoDownloadService, "videoDownloadService");
            return videoDownloadService.downloadSmartKeyMagicStandVipVideo(animationVersion, folder);
        }
    },
    SMART_KEY_UNLOCK_TAP_VIP { // from class: u8.m.t
        @Override // p270u8.m
        public String b(String folder) {
            C4448t.f(folder, "folder");
            return "oc_unlock_tap_vip_" + folder + ".mp4";
        }

        @Override // p270u8.m
        public Call<E> g(String animationVersion, String folder, VideoDownloadService videoDownloadService) {
            C4448t.f(animationVersion, "animationVersion");
            C4448t.f(folder, "folder");
            C4448t.f(videoDownloadService, "videoDownloadService");
            return videoDownloadService.downloadSmartKeyUnlockTapVipVideo(animationVersion, folder);
        }
    },
    SMART_KEY_STAND_BY_A_VIP { // from class: u8.m.l
        @Override // p270u8.m
        public String b(String folder) {
            C4448t.f(folder, "folder");
            return "oc_unlock_stand_by_a_vip_" + folder + ".mp4";
        }

        @Override // p270u8.m
        public Call<E> g(String animationVersion, String folder, VideoDownloadService videoDownloadService) {
            C4448t.f(animationVersion, "animationVersion");
            C4448t.f(folder, "folder");
            C4448t.f(videoDownloadService, "videoDownloadService");
            return videoDownloadService.downloadSmartKeyStandbyAVipVideo(animationVersion, folder);
        }
    },
    SMART_KEY_STAND_BY_B_START_VIP { // from class: u8.m.o
        @Override // p270u8.m
        public String b(String folder) {
            C4448t.f(folder, "folder");
            return "oc_unlock_stand_by_b_start_vip_" + folder + ".mp4";
        }

        @Override // p270u8.m
        public Call<E> g(String animationVersion, String folder, VideoDownloadService videoDownloadService) {
            C4448t.f(animationVersion, "animationVersion");
            C4448t.f(folder, "folder");
            C4448t.f(videoDownloadService, "videoDownloadService");
            return videoDownloadService.downloadSmartKeyStandbyBStartVipVideo(animationVersion, folder);
        }
    },
    SMART_KEY_STAND_BY_B_VIP { // from class: u8.m.p
        @Override // p270u8.m
        public String b(String folder) {
            C4448t.f(folder, "folder");
            return "oc_unlock_stand_by_b_vip_" + folder + ".mp4";
        }

        @Override // p270u8.m
        public Call<E> g(String animationVersion, String folder, VideoDownloadService videoDownloadService) {
            C4448t.f(animationVersion, "animationVersion");
            C4448t.f(folder, "folder");
            C4448t.f(videoDownloadService, "videoDownloadService");
            return videoDownloadService.downloadSmartKeyStandbyBVipVideo(animationVersion, folder);
        }
    },
    SMART_KEY_SUCCESS_VIP { // from class: u8.m.r
        @Override // p270u8.m
        public String b(String folder) {
            C4448t.f(folder, "folder");
            return "oc_unlock_success_vip_" + folder + ".mp4";
        }

        @Override // p270u8.m
        public Call<E> g(String animationVersion, String folder, VideoDownloadService videoDownloadService) {
            C4448t.f(animationVersion, "animationVersion");
            C4448t.f(folder, "folder");
            C4448t.f(videoDownloadService, "videoDownloadService");
            return videoDownloadService.downloadSmartKeySuccessVipVideo(animationVersion, folder);
        }
    },
    SMART_KEY_ERROR_A_VIP { // from class: u8.m.d
        @Override // p270u8.m
        public String b(String folder) {
            C4448t.f(folder, "folder");
            return "oc_unlock_error_a_vip_" + folder + ".mp4";
        }

        @Override // p270u8.m
        public Call<E> g(String animationVersion, String folder, VideoDownloadService videoDownloadService) {
            C4448t.f(animationVersion, "animationVersion");
            C4448t.f(folder, "folder");
            C4448t.f(videoDownloadService, "videoDownloadService");
            return videoDownloadService.downloadSmartKeyErrorAVipVideo(animationVersion, folder);
        }
    },
    SMART_KEY_ERROR_B_VIP { // from class: u8.m.f
        @Override // p270u8.m
        public String b(String folder) {
            C4448t.f(folder, "folder");
            return "oc_unlock_error_b_vip_" + folder + ".mp4";
        }

        @Override // p270u8.m
        public Call<E> g(String animationVersion, String folder, VideoDownloadService videoDownloadService) {
            C4448t.f(animationVersion, "animationVersion");
            C4448t.f(folder, "folder");
            C4448t.f(videoDownloadService, "videoDownloadService");
            return videoDownloadService.downloadSmartKeyErrorBVipVideo(animationVersion, folder);
        }
    },
    SMART_KEY_CANCEL_VIP { // from class: u8.m.b
        @Override // p270u8.m
        public String b(String folder) {
            C4448t.f(folder, "folder");
            return "oc_unlock_stand_by_cancel_vip_" + folder + ".mp4";
        }

        @Override // p270u8.m
        public Call<E> g(String animationVersion, String folder, VideoDownloadService videoDownloadService) {
            C4448t.f(animationVersion, "animationVersion");
            C4448t.f(folder, "folder");
            C4448t.f(videoDownloadService, "videoDownloadService");
            return videoDownloadService.downloadSmartKeyCancelVipVideo(animationVersion, folder);
        }
    };


    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ Ea.a f56610v = Ea.b.a(a());

    /* synthetic */ m(C4440k c4440k) {
        this();
    }

    public abstract String b(String folder);

    public abstract Call<E> g(String animationVersion, String folder, VideoDownloadService videoDownloadService);
}
