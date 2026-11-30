package bb;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\n\u0010\u0010¨\u0006\u0012"}, d2 = {"Lbb/y;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "statusCode", "", "statusMessage", "errorMessage", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "a", "I", "b", "()I", "Ljava/lang/String;", "getStatusMessage", "()Ljava/lang/String;", "c", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class y extends Exception {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int statusCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String statusMessage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final String errorMessage;

    public y(int i, @NotNull String str, @Nullable String str2) {
        String str3;
        Intrinsics.checkNotNullParameter(str, "statusMessage");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Unexpected response ");
        sb2.append(i);
        sb2.append(" (");
        sb2.append(str);
        sb2.append(')');
        if (str2 == null || str2.length() <= 0) {
            str3 = "";
        } else {
            str3 = ": " + str2;
        }
        sb2.append(str3);
        super(sb2.toString());
        this.statusCode = i;
        this.statusMessage = str;
        this.errorMessage = str2;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }
}
