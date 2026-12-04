package com.contentsquare.android.sdk;

import androidx.collection.LruCache;
import androidx.profileinstaller.ProfileVerifier;
import ch.qos.logback.core.joran.action.Action;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0105b0 {

    @NotNull
    public final a a = new a();

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.b0$a */
    public static final class a extends LruCache<String, Boolean> {
        public a() {
            super(ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CACHE_FILE_EXISTS_BUT_CANNOT_BE_READ);
        }

        public final int sizeOf(Object obj, Object obj2) {
            String str = (String) obj;
            ((Boolean) obj2).booleanValue();
            Intrinsics.checkNotNullParameter(str, Action.KEY_ATTRIBUTE);
            return (str.length() * 2) + 16;
        }
    }
}
