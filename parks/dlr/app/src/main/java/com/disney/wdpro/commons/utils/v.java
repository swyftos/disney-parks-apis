package com.disney.wdpro.commons.utils;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/commons/utils/v;", "", "<init>", "()V", "Landroid/content/SharedPreferences;", "sharedPreferences", "", "a", "(Landroid/content/SharedPreferences;)V", "", v.KEY_PREFERENCES_VERSION, "Ljava/lang/String;", "", "PREFERENCES_VERSION", "I", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class v {

    @NotNull
    public static final v INSTANCE = new v();

    @NotNull
    public static final String KEY_PREFERENCES_VERSION = "KEY_PREFERENCES_VERSION";
    private static final int PREFERENCES_VERSION = 2;

    private v() {
    }

    public final void a(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        if (sharedPreferences.getInt(KEY_PREFERENCES_VERSION, 1) < 2) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.clear();
            editorEdit.putInt(KEY_PREFERENCES_VERSION, 2);
            editorEdit.apply();
        }
    }
}
