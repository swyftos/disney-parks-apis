package p062e8;

import android.content.Context;
import android.net.Uri;
import java.io.IOException;
import java.io.OutputStream;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.apis.SimpleService;
import jp.tokyodisneyresort.portalapp.utils.C4391u;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p221qb.E;
import retrofit2.Response;

/* JADX INFO: compiled from: PhotoDownloadLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014¨\u0006\u0015"}, d2 = {"Le8/l;", "", "Landroid/content/Context;", "context", "Ljp/tokyodisneyresort/portalapp/domain/apis/SimpleService;", "simpleService", "<init>", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/domain/apis/SimpleService;)V", "", "url", "Lqb/E;", "b", "(Ljava/lang/String;)Lqb/E;", "Landroid/net/Uri;", "selectedUri", "downloadUrl", "Lza/G;", "a", "(Landroid/net/Uri;Ljava/lang/String;)V", "Landroid/content/Context;", "Ljp/tokyodisneyresort/portalapp/domain/apis/SimpleService;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SimpleService simpleService;

    @a
    public l(Context context, SimpleService simpleService) {
        C4448t.f(context, "context");
        C4448t.f(simpleService, "simpleService");
        this.context = context;
        this.simpleService = simpleService;
    }

    private final E b(String url) throws IOException {
        Response<E> responseExecute = this.simpleService.get(url).execute();
        E eBody = responseExecute.body();
        if (responseExecute.code() != 200 || eBody == null) {
            throw new IllegalArgumentException();
        }
        return eBody;
    }

    public final void a(Uri selectedUri, String downloadUrl) throws IOException {
        A0.a aVarA;
        OutputStream outputStreamOpenOutputStream;
        C4448t.f(selectedUri, "selectedUri");
        C4448t.f(downloadUrl, "downloadUrl");
        E eB = b(downloadUrl);
        String strB = C4391u.b(eB);
        String strD = C4391u.d(strB);
        if (strD == null) {
            return;
        }
        Context context = this.context;
        String string = context.getString(R$string.label_photo_download_file_name, C4391u.e(context), strB);
        C4448t.e(string, "getString(...)");
        A0.a aVarB = A0.a.b(this.context, selectedUri);
        if (aVarB == null || (aVarA = aVarB.a(strD, string)) == null || (outputStreamOpenOutputStream = this.context.getContentResolver().openOutputStream(aVarA.c())) == null) {
            return;
        }
        outputStreamOpenOutputStream.write(eB.bytes());
        outputStreamOpenOutputStream.close();
    }
}
