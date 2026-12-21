package V7;

import D7.UserResponseV3;
import android.content.Context;
import java.io.IOException;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import retrofit2.Response;

/* JADX INFO: renamed from: V7.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LoggedInAccountBasicInformationLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"LV7/k;", "", "Ld8/n;", "onlineCheckInLogic", "Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "photoLogic", "Lt8/f;", "userInformationLogic", "<init>", "(Ld8/n;Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;Lt8/f;)V", "LV7/C;", "apiCall", "Landroid/content/Context;", "context", "Lza/G;", "a", "(LV7/C;Landroid/content/Context;)V", "Ld8/n;", "b", "Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "c", "Lt8/f;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1895k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p049d8.n onlineCheckInLogic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final OnlinePhotoLogic photoLogic;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p257t8.f userInformationLogic;

    /* JADX INFO: renamed from: V7.k$a */
    /* JADX INFO: compiled from: LoggedInAccountBasicInformationLogic.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12134a;

        static {
            int[] iArr = new int[C.values().length];
            try {
                iArr[C.USER_PROFILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C.SMART_KEY_STATUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C.PHOTO_KEYS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f12134a = iArr;
        }
    }

    @p139k7.a
    public C1895k(p049d8.n onlineCheckInLogic, OnlinePhotoLogic photoLogic, p257t8.f userInformationLogic) {
        C4448t.f(onlineCheckInLogic, "onlineCheckInLogic");
        C4448t.f(photoLogic, "photoLogic");
        C4448t.f(userInformationLogic, "userInformationLogic");
        this.onlineCheckInLogic = onlineCheckInLogic;
        this.photoLogic = photoLogic;
        this.userInformationLogic = userInformationLogic;
    }

    public final void a(C apiCall, Context context) throws ServerErrorException, IOException {
        C4448t.f(apiCall, "apiCall");
        C4448t.f(context, "context");
        int i10 = a.f12134a[apiCall.ordinal()];
        if (i10 == 1) {
            Response<UserResponseV3> responseExecute = this.userInformationLogic.getUserService().requestUserProfile().execute();
            p257t8.f fVar = this.userInformationLogic;
            UserResponseV3 userResponseV3Body = responseExecute.body();
            if (userResponseV3Body == null) {
                throw new ServerErrorException(null, null, 3, null);
            }
            fVar.p(userResponseV3Body);
            return;
        }
        if (i10 == 2) {
            this.onlineCheckInLogic.p0(context);
        } else {
            if (i10 != 3) {
                return;
            }
            OnlinePhotoLogic onlinePhotoLogic = this.photoLogic;
            onlinePhotoLogic.G(onlinePhotoLogic.x());
        }
    }
}
