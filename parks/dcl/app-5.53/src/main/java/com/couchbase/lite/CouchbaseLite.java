package com.couchbase.lite;

import android.content.Context;
import com.couchbase.lite.internal.CBLVariantExtensions;
import com.couchbase.lite.internal.CouchbaseLiteInternal;
import java.io.File;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class CouchbaseLite {
    private CouchbaseLite() {
    }

    public static void init(Context context) {
        init(context, false);
    }

    public static void init(Context context, boolean z) {
        init(context, z, context.getFilesDir(), new File(context.getFilesDir(), CouchbaseLiteInternal.SCRATCH_DIR_NAME));
    }

    public static void init(Context context, boolean z, File file, File file2) {
        CouchbaseLiteInternal.init(context, z, file, file2);
    }

    public static void enableVectorSearch() throws CouchbaseLiteException {
        CBLVariantExtensions.enableVectorSearch();
    }
}
