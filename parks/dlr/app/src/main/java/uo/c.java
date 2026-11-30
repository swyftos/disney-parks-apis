package uo;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b&\u0018\u00002\u00020\u0001B7\u0012\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Luo/c;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "", "text", "keywords", "id", "<init>", "(Lcom/disney/wdpro/aligator/NavigationEntry;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "b", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "a", "getId", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class c implements g {

    @Nullable
    private final String id;

    @Nullable
    private final String keywords;

    @Nullable
    private final NavigationEntry<?> navigationEntry;

    @Nullable
    private final String text;

    public c(@Nullable NavigationEntry<?> navigationEntry, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.navigationEntry = navigationEntry;
        this.text = str;
        this.keywords = str2;
        this.id = str3;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getKeywords() {
        return this.keywords;
    }

    @Nullable
    public final NavigationEntry<?> b() {
        return this.navigationEntry;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public /* synthetic */ c(NavigationEntry navigationEntry, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : navigationEntry, str, str2, (i & 8) != 0 ? null : str3);
    }
}
