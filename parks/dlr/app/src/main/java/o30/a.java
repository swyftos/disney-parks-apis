package o30;

import android.app.Application;
import android.os.Build;
import com.disney.wdpro.park.settings.t;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0010B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0013¨\u0006\u0015"}, d2 = {"Lo30/a;", "Lmy/a;", "Landroid/app/Application;", "application", "", "parkName", "versionName", "Lcom/disney/wdpro/park/settings/t;", "environment", "<init>", "(Landroid/app/Application;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/park/settings/t;)V", "", "initialize", "()V", "b", "()Ljava/lang/String;", "a", "Landroid/app/Application;", "Ljava/lang/String;", "Lcom/disney/wdpro/park/settings/t;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements my.a {

    @NotNull
    private static final String ANDROID_LABEL = "Android";

    @NotNull
    private static final String BUILD_LABEL = "Build";

    @NotNull
    private static final String LEFT_BRACKET = "(";

    @NotNull
    private static final String RIGHT_BRACKET = ")";

    @NotNull
    private static final String SEMICOLON = ";";

    @NotNull
    private static final String SLASH = "/";

    @NotNull
    private static final String SPACE = " ";

    @NotNull
    private final Application application;

    @NotNull
    private final t environment;

    @NotNull
    private final String parkName;

    @NotNull
    private final String versionName;
    public static final int $stable = 8;

    @Inject
    public a(@NotNull Application application, @NotNull String str, @NotNull String str2, @NotNull t tVar) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(str, "parkName");
        Intrinsics.checkNotNullParameter(str2, "versionName");
        Intrinsics.checkNotNullParameter(tVar, "environment");
        this.application = application;
        this.parkName = str;
        this.versionName = str2;
        this.environment = tVar;
    }

    @NotNull
    public String a() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.parkName);
        sb.append(SLASH);
        sb.append(this.versionName);
        sb.append(LEFT_BRACKET);
        sb.append("Android" + Build.VERSION.RELEASE + ";" + SPACE + Build.MODEL + SPACE + BUILD_LABEL + SLASH + Build.ID);
        sb.append(RIGHT_BRACKET);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public String b() {
        String strA = re.a.a();
        Intrinsics.checkNotNullExpressionValue(strA, "getSensorData(...)");
        return strA;
    }

    public void initialize() {
        String akamaiBaseUrl = this.environment.getAkamaiBaseUrl();
        StringBuilder sb = new StringBuilder();
        sb.append("Initializing Akamai SDK with base URL: ");
        sb.append(akamaiBaseUrl);
        re.a.b(this.application, this.environment.getAkamaiBaseUrl());
    }
}
