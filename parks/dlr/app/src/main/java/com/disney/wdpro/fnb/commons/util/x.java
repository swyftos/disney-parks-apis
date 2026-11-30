package com.disney.wdpro.fnb.commons.util;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ3\u0010\u0011\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u0017\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001b\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/fnb/commons/util/x;", StringUtils.EMPTY, "<init>", "()V", "Landroid/content/Context;", "context", StringUtils.EMPTY, "sharedPreferencesFileName", "Landroid/content/SharedPreferences$Editor;", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;", "Landroid/content/SharedPreferences;", "c", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences;", "key", "value", StringUtils.EMPTY, "f", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "def", "d", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", StringUtils.EMPTY, "e", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;J)V", "b", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;J)J", "g", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class x {
    public static final int $stable = 0;

    @NotNull
    public static final x INSTANCE = new x();

    private x() {
    }

    private final SharedPreferences.Editor a(Context context, String sharedPreferencesFileName) {
        SharedPreferences.Editor editorEdit = c(context, sharedPreferencesFileName).edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
        return editorEdit;
    }

    public final long b(@NotNull Context context, @NotNull String sharedPreferencesFileName, @Nullable String key, long def) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPreferencesFileName, "sharedPreferencesFileName");
        return c(context, sharedPreferencesFileName).getLong(key, def);
    }

    @NotNull
    public final SharedPreferences c(@NotNull Context context, @NotNull String sharedPreferencesFileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPreferencesFileName, "sharedPreferencesFileName");
        SharedPreferences sharedPreferences = context.getSharedPreferences(sharedPreferencesFileName, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    @Nullable
    public final String d(@NotNull Context context, @NotNull String sharedPreferencesFileName, @Nullable String key, @Nullable String def) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPreferencesFileName, "sharedPreferencesFileName");
        return c(context, sharedPreferencesFileName).getString(key, def);
    }

    public final void e(@Nullable Context context, @NotNull String sharedPreferencesFileName, @Nullable String key, long value) {
        Intrinsics.checkNotNullParameter(sharedPreferencesFileName, "sharedPreferencesFileName");
        if (context != null) {
            a(context, sharedPreferencesFileName).putLong(key, value).apply();
        }
    }

    public final void f(@Nullable Context context, @NotNull String sharedPreferencesFileName, @Nullable String key, @Nullable String value) {
        Intrinsics.checkNotNullParameter(sharedPreferencesFileName, "sharedPreferencesFileName");
        if (context != null) {
            a(context, sharedPreferencesFileName).putString(key, value).apply();
        }
    }

    public final void g(@Nullable Context context, @NotNull String sharedPreferencesFileName, @Nullable String key) {
        Intrinsics.checkNotNullParameter(sharedPreferencesFileName, "sharedPreferencesFileName");
        if (context != null) {
            a(context, sharedPreferencesFileName).remove(key).apply();
        }
    }
}
