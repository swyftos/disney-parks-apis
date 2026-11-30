package com.vuforia.engine.app;

import android.provider.BaseColumns;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
class VuforiaRecordingContract {
    static final String AUTHORITY_PACKAGE = ".vuforia.share";
    static final String CONTENT_URI_FORMAT = "content://%s/recordings";
    static final String[] PROJECTION_ALL = {"_id", Columns.DISPLAY_NAME, Columns.SIZE};
    static final String RESOURCES_FOLDER = "Recordings";
    static final String RESOURCES_NAME = "recordings";
    static final String URI_MATCH_FILTER = "recordings/*";

    interface Columns extends BaseColumns {
        public static final String DISPLAY_NAME = "_display_name";
        public static final String SIZE = "_size";
    }

    VuforiaRecordingContract() {
    }
}
