package com.contentsquare.android.sdk;

import androidx.collection.LruCache;
import androidx.profileinstaller.ProfileVerifier;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0135b0 {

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
            Intrinsics.checkNotNullParameter(str, "key");
            return (str.length() * 2) + 16;
        }
    }
}
