package je0;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface n {

    public static final class a {
        private final String a;
        private final String b;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public String toString() {
            return this.a + ComposeSessionReplayConstants.Formats.COLON_SPACE + this.b;
        }
    }
}
