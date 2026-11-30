package jd;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Ljd/a;", "Ljd/b;", "Landroid/os/Bundle;", "extras", "", "actionName", "<init>", "(Landroid/os/Bundle;Ljava/lang/String;)V", "key", "getString", "(Ljava/lang/String;)Ljava/lang/String;", "", "b", "(Ljava/lang/String;)Ljava/lang/Integer;", "", "getBoolean", "(Ljava/lang/String;)Ljava/lang/Boolean;", "", "getLong", "(Ljava/lang/String;)Ljava/lang/Long;", "c", "()Landroid/os/Bundle;", "a", "Landroid/os/Bundle;", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Bundle extras;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final String actionName;

    public a(@NotNull Bundle bundle, @Nullable String str) {
        Intrinsics.checkNotNullParameter(bundle, "extras");
        this.extras = bundle;
        this.actionName = str;
    }

    @Override // jd.b
    @NotNull
    public String a(@NotNull String str) {
        return b.a.a(this, str);
    }

    @Override // jd.b
    @Nullable
    public Integer b(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = this.extras.getString(key);
        if (string != null) {
            return StringsKt.toIntOrNull(string);
        }
        return null;
    }

    @Override // jd.b
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public Bundle getExtras() {
        return this.extras;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getActionName() {
        return this.actionName;
    }

    @Override // jd.b
    @Nullable
    public Boolean getBoolean(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = this.extras.getString(key);
        if (string != null) {
            return Boolean.valueOf(Boolean.parseBoolean(string));
        }
        return null;
    }

    @Override // jd.b
    @Nullable
    public Long getLong(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = this.extras.getString(key);
        if (string != null) {
            return StringsKt.toLongOrNull(string);
        }
        return null;
    }

    @Override // jd.b
    @Nullable
    public String getString(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.extras.getString(key);
    }
}
