package c50;

import com.disney.wdpro.profile_ui.ui.activities.ResidencyVerificationHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u0002B+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lc50/b;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lc50/a;", ResidencyVerificationHandler.ERROR_CODE, "", "message", "e", "<init>", "(Lc50/a;Ljava/lang/String;Ljava/lang/Exception;)V", "Lc50/a;", "a", "()Lc50/a;", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b extends Exception {

    @NotNull
    private final a errorCode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull a aVar, @NotNull String str, @Nullable Exception exc) {
        super(str, exc);
        Intrinsics.checkNotNullParameter(aVar, ResidencyVerificationHandler.ERROR_CODE);
        Intrinsics.checkNotNullParameter(str, "message");
        this.errorCode = aVar;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getErrorCode() {
        return this.errorCode;
    }

    public /* synthetic */ b(a aVar, String str, Exception exc, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? null : exc);
    }
}
