package com.disney.hkdlar.utils;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/hkdlar/utils/HKDLARConstants;", C4Constants.LogDomain.DEFAULT, "Feature", "ARWorld", "API_KEY_NAME", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface HKDLARConstants {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/disney/hkdlar/utils/HKDLARConstants$API_KEY_NAME;", C4Constants.LogDomain.DEFAULT, "Companion", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface API_KEY_NAME {
        public static final String A2S_TOKEN_HEADER = "x-disney-hkdl-a2sAccessToken";

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/hkdlar/utils/HKDLARConstants$API_KEY_NAME$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "A2S_TOKEN_HEADER", C4Constants.LogDomain.DEFAULT, "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final String A2S_TOKEN_HEADER = "x-disney-hkdl-a2sAccessToken";

            private Companion() {
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/disney/hkdlar/utils/HKDLARConstants$ARWorld;", C4Constants.LogDomain.DEFAULT, "Companion", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface ARWorld {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;
        public static final String DUFFY = "duffy";
        public static final String FROZEN = "frozen";
        public static final String FROZEN_1ST_ANNIVERSART = "frozen1stAnniversary";
        public static final String FROZEN_1ST_COLLECTIBLE = "frozen1stAnniversaryWithCollectible";
        public static final String FROZEN_EVENT_1 = "frozenEvent1";
        public static final String FROZEN_EVENT_2 = "frozenEvent2";
        public static final String KAI_TAK_EVENT = "kaiTakEvent";
        public static final String KAI_TAK_EVENT2 = "kaiTakEvent2";
        public static final String MAGICAL_HEADBAND = "magicalHeadband";

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/hkdlar/utils/HKDLARConstants$ARWorld$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "DUFFY", C4Constants.LogDomain.DEFAULT, "FROZEN", "FROZEN_1ST_ANNIVERSART", "MAGICAL_HEADBAND", "FROZEN_EVENT_1", "FROZEN_EVENT_2", "KAI_TAK_EVENT", "KAI_TAK_EVENT2", "FROZEN_1ST_COLLECTIBLE", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final String DUFFY = "duffy";
            public static final String FROZEN = "frozen";
            public static final String FROZEN_1ST_ANNIVERSART = "frozen1stAnniversary";
            public static final String FROZEN_1ST_COLLECTIBLE = "frozen1stAnniversaryWithCollectible";
            public static final String FROZEN_EVENT_1 = "frozenEvent1";
            public static final String FROZEN_EVENT_2 = "frozenEvent2";
            public static final String KAI_TAK_EVENT = "kaiTakEvent";
            public static final String KAI_TAK_EVENT2 = "kaiTakEvent2";
            public static final String MAGICAL_HEADBAND = "magicalHeadband";

            private Companion() {
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/disney/hkdlar/utils/HKDLARConstants$Feature;", C4Constants.LogDomain.DEFAULT, "Companion", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface Feature {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;
        public static final String HKDLAR = "hkdlar";

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/hkdlar/utils/HKDLARConstants$Feature$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "HKDLAR", C4Constants.LogDomain.DEFAULT, "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final String HKDLAR = "hkdlar";

            private Companion() {
            }
        }
    }
}
