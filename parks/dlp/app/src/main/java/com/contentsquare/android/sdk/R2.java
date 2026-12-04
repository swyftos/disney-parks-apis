package com.contentsquare.android.sdk;

import android.app.Activity;
import androidx.core.util.Supplier;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class R2 implements Supplier<String> {

    @NotNull
    public final Activity a;

    @Nullable
    public final Fragment b;

    @Nullable
    public final String c;

    public R2(Activity activity, String str, int i) {
        str = (i & 4) != 0 ? null : str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = null;
        this.c = str;
    }

    public final Object get() {
        StringBuilder sb;
        Fragment fragment;
        if (this.b == null) {
            if (this.c != null) {
                sb = new StringBuilder("[handleScreenChanged]: Was called for activity: [");
                sb.append(this.a);
                sb.append("] and page title [");
                sb.append(this.c);
            } else {
                sb = new StringBuilder("[handleScreenChanged]: Was called for activity: [");
                fragment = this.a;
            }
            sb.append(']');
            return sb.toString();
        }
        sb = new StringBuilder("[handleScreenChanged]: Was called for activity: [");
        sb.append(this.a);
        sb.append("] and fragment [");
        fragment = this.b;
        sb.append(fragment);
        sb.append(']');
        return sb.toString();
    }
}
