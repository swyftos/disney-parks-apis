package em0;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import java.util.Date;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ul0.HeapJsSettings;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010¨\u0006\u0012"}, d2 = {"Lem0/b;", Utils.Str.EMPTY_STRING, "<init>", "()V", "Lul0/a;", "settings", Utils.Str.EMPTY_STRING, "a", "(Lul0/a;)V", "Lfm0/b;", "settingsHandler", "Ljava/util/Date;", "timestamp", "b", "(Lfm0/b;Ljava/util/Date;)V", "Lem0/e;", "Lem0/e;", "manager", "webview-heapjs_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final e manager = new e();

    public final void a(@NotNull HeapJsSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        e.e(this.manager, settings, null, new Date(), null, 8, null);
    }

    public final void b(@NotNull fm0.b settingsHandler, @NotNull Date timestamp) {
        Intrinsics.checkNotNullParameter(settingsHandler, "settingsHandler");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        for (Map.Entry<HeapJsSettings, Integer> entry : this.manager.h().entrySet()) {
            int iIntValue = entry.getValue().intValue();
            if (1 <= iIntValue) {
                while (true) {
                    settingsHandler.a(entry.getKey(), timestamp);
                    int i = i != iIntValue ? i + 1 : 1;
                }
            }
        }
    }
}
