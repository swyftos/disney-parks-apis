package ho;

import android.content.Context;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.support.views.j;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0004\u0010\fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017¨\u0006\u001e"}, d2 = {"Lho/g;", "Lcom/disney/wdpro/support/views/j;", "", "cTATitle", "iconString", "deeplink", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "text", "(Landroid/content/Context;)Ljava/lang/String;", "", "textResource", "()I", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getNavigationEntry", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "Ljava/lang/String;", "getCTATitle", "()Ljava/lang/String;", "setCTATitle", "(Ljava/lang/String;)V", "getIconString", "setIconString", "getDeeplink", "setDeeplink", "e", "setAnalytics", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g extends j {

    @Nullable
    private String analytics;

    @Nullable
    private String cTATitle;

    @Nullable
    private String deeplink;

    @Nullable
    private String iconString;

    public g(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.cTATitle = str;
        this.iconString = str2;
        this.deeplink = str3;
        this.analytics = str4;
        ((j) this).text = str;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getAnalytics() {
        return this.analytics;
    }

    @Nullable
    public NavigationEntry<?> getNavigationEntry() {
        String str = this.deeplink;
        if (str != null) {
            return new DeepLinkNavigationEntry.b(str).k();
        }
        return null;
    }

    @Nullable
    public String iconString(@Nullable Context context) {
        Integer intOrNull;
        String str = this.iconString;
        if (str == null || (intOrNull = StringsKt.toIntOrNull(str, 16)) == null) {
            return null;
        }
        return String.valueOf((char) intOrNull.intValue());
    }

    @Nullable
    public String text(@Nullable Context context) {
        return this.cTATitle;
    }

    public int textResource() {
        return -1;
    }
}
