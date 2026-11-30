package co.ujet.android.common.util;

import co.ujet.android.app.chat.DownloadChatTranscriptVisibilityOption;
import co.ujet.android.internal.Configuration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lco/ujet/android/common/util/ChatUtil;", "", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ChatUtil {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/common/util/ChatUtil$Companion;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
        /* JADX WARN: Code duplicated, block: B:13:0x0021 A[PHI: r3
  0x0021: PHI (r3v1 co.ujet.android.app.chat.DownloadChatTranscriptVisibilityOption) = 
  (r3v0 co.ujet.android.app.chat.DownloadChatTranscriptVisibilityOption)
  (r3v2 co.ujet.android.app.chat.DownloadChatTranscriptVisibilityOption)
  (r3v3 co.ujet.android.app.chat.DownloadChatTranscriptVisibilityOption)
 binds: [B:6:0x0013, B:9:0x0019, B:12:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
        public static boolean a(DownloadChatTranscriptVisibilityOption visibilityOption) {
            Intrinsics.checkNotNullParameter(visibilityOption, "visibilityOption");
            int i = Configuration.Companion.a().z;
            DownloadChatTranscriptVisibilityOption downloadChatTranscriptVisibilityOption = DownloadChatTranscriptVisibilityOption.SHOW_ALL;
            if (i != 0) {
                DownloadChatTranscriptVisibilityOption downloadChatTranscriptVisibilityOption2 = DownloadChatTranscriptVisibilityOption.HIDE_FROM_OPTIONS_MENU;
                if (i == 1) {
                    downloadChatTranscriptVisibilityOption = downloadChatTranscriptVisibilityOption2;
                } else {
                    downloadChatTranscriptVisibilityOption2 = DownloadChatTranscriptVisibilityOption.HIDE_FROM_POST_CHAT_SCREEN;
                    if (i == 2) {
                        downloadChatTranscriptVisibilityOption = downloadChatTranscriptVisibilityOption2;
                    } else {
                        downloadChatTranscriptVisibilityOption2 = DownloadChatTranscriptVisibilityOption.HIDE_ALL;
                        if (i == 3) {
                            downloadChatTranscriptVisibilityOption = downloadChatTranscriptVisibilityOption2;
                        }
                    }
                }
            }
            return downloadChatTranscriptVisibilityOption == DownloadChatTranscriptVisibilityOption.HIDE_ALL || downloadChatTranscriptVisibilityOption == visibilityOption;
        }
    }
}
