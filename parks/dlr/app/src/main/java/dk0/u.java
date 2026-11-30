package dk0;

import java.util.Objects;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013¨\u0006\u001a"}, d2 = {"Ldk0/u;", "Ljava/lang/RuntimeException;", "", "applicationId", "apiToken", "packageName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/lang/String;", "getApplicationId", "()Ljava/lang/String;", "getApplicationId$annotations", "()V", "b", "getApiToken", "c", "getPackageName", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class u extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String applicationId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String apiToken;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String packageName;

    public u(String str, String str2, String str3) {
        super("The application with API token [" + str2 + "] and package name [" + str3 + "] is not authorized to use CameraKit");
        this.applicationId = str;
        this.apiToken = str2;
        this.packageName = str3;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!u.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        u uVar = (u) other;
        return Objects.equals(this.apiToken, uVar.apiToken) && Objects.equals(this.packageName, uVar.packageName);
    }

    public int hashCode() {
        int iHashCode = this.apiToken.hashCode() * 31;
        String str = this.packageName;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
