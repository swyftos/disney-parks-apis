package jd;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljd/b;", "", "", "key", "a", "(Ljava/lang/String;)Ljava/lang/String;", "getString", "", "b", "(Ljava/lang/String;)Ljava/lang/Integer;", "", "getBoolean", "(Ljava/lang/String;)Ljava/lang/Boolean;", "", "getLong", "(Ljava/lang/String;)Ljava/lang/Long;", "Landroid/os/Bundle;", "c", "()Landroid/os/Bundle;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface b {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class a {
        @NotNull
        public static String a(@NotNull b bVar, @NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "key");
            String string = bVar.getString(str);
            if (string != null) {
                return string;
            }
            throw new IllegalArgumentException("Required push template key " + str + " not found or null");
        }
    }

    @NotNull
    String a(@NotNull String key);

    @Nullable
    Integer b(@NotNull String key);

    @NotNull
    Bundle c();

    @Nullable
    Boolean getBoolean(@NotNull String key);

    @Nullable
    Long getLong(@NotNull String key);

    @Nullable
    String getString(@NotNull String key);
}
