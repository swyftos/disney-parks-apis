package okio;

import apptentive.com.android.feedback.Apptentive;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: dc.j, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\t\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\t\u0010\n\"\u0018\u0010\u000e\u001a\u00020\u000b*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lokio/k;", "Lokio/g0;", "file", "", "mustCreate", "", "a", "(Lokio/k;Lokio/g0;Z)V", "directory", "c", "(Lokio/k;Lokio/g0;)V", "", "d", "(Lokio/g0;)Ljava/lang/String;", "extension", "coil-core_release"}, k = 2, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public final class k {
    public static final void a(@NotNull okio.k kVar, @NotNull g0 g0Var, boolean z) {
        if (z) {
            e0.h(kVar.sink(g0Var, true));
        } else {
            if (kVar.exists(g0Var)) {
                return;
            }
            e0.h(kVar.sink(g0Var));
        }
    }

    public static /* synthetic */ void b(okio.k kVar, g0 g0Var, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        a(kVar, g0Var, z);
    }

    public static final void c(@NotNull okio.k kVar, @NotNull g0 g0Var) throws IOException {
        try {
            IOException iOException = null;
            for (g0 g0Var2 : kVar.list(g0Var)) {
                try {
                    if (kVar.metadata(g0Var2).f()) {
                        c(kVar, g0Var2);
                    }
                    kVar.delete(g0Var2);
                } catch (IOException e) {
                    if (iOException == null) {
                        iOException = e;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    @NotNull
    public static final String d(@NotNull g0 g0Var) {
        return StringsKt.substringAfterLast(g0Var.g(), '.', "");
    }
}
