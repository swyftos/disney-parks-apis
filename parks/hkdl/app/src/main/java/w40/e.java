package w40;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lw40/e;", "", "", "type", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "IMAGE_URL", "LOTTIE_NAME", "LOTTIE_URL", "PEPTASIA_ICON", "GIF_NAME", "GIF_URL", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum e {
    IMAGE_URL("imageUrl"),
    LOTTIE_NAME("lottieName"),
    LOTTIE_URL("lottieUrl"),
    PEPTASIA_ICON("peptasiaIcon"),
    GIF_NAME("gifName"),
    GIF_URL("gifUrl");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String type;

    e(String str) {
        this.type = str;
    }

    public static EnumEntries<e> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }
}
