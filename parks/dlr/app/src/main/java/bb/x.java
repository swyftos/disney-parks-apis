package bb;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u000b\u0010\u0011R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011¨\u0006\u0015"}, d2 = {"Lbb/x;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "statusCode", "", "statusMessage", "errorType", "errorMessage", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "a", "I", "b", "()I", "Ljava/lang/String;", "getStatusMessage", "()Ljava/lang/String;", "c", "d", "getErrorMessage", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class x extends Exception {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int statusCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String statusMessage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final String errorType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private final String errorMessage;

    public /* synthetic */ x(int i, String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3);
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getErrorType() {
        return this.errorType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    public x(int i, @NotNull String str, @Nullable String str2, @Nullable String str3) {
        String str4;
        Intrinsics.checkNotNullParameter(str, "statusMessage");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Send error: ");
        sb2.append(i);
        sb2.append(" (");
        sb2.append(str);
        sb2.append(')');
        if (str3 == null || str3.length() <= 0) {
            str4 = "";
        } else {
            str4 = ": " + str3;
        }
        sb2.append(str4);
        super(sb2.toString());
        this.statusCode = i;
        this.statusMessage = str;
        this.errorType = str2;
        this.errorMessage = str3;
    }
}
