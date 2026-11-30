package ih0;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ym0.l;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lih0/g;", "", "<init>", "()V", "Landroid/net/Uri;", "uri", "", "b", "(Landroid/net/Uri;)Ljava/lang/String;", "value", "a", "(Ljava/lang/String;)Landroid/net/Uri;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class g {

    @NotNull
    public static final g a = new g();

    private g() {
    }

    @JvmStatic
    @Nullable
    public static final Uri a(@Nullable String value) {
        return l.a.d(value);
    }

    @JvmStatic
    @Nullable
    public static final String b(@Nullable Uri uri) {
        if (uri != null) {
            return uri.toString();
        }
        return null;
    }
}
