package p069wb;

import Eb.f;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p050qb.E;
import p050qb.x;

/* JADX INFO: compiled from: RealResponseBody.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u000eR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lwb/h;", "Lqb/E;", "", "contentTypeString", "", "contentLength", "LEb/f;", "source", "<init>", "(Ljava/lang/String;JLEb/f;)V", "()J", "Lqb/x;", "contentType", "()Lqb/x;", "()LEb/f;", "a", "Ljava/lang/String;", "b", "J", "c", "LEb/f;", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class h extends E {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String contentTypeString;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long contentLength;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final f source;

    public h(String str, long j, f source) {
        C1346t.f(source, "source");
        this.contentTypeString = str;
        this.contentLength = j;
        this.source = source;
    }

    @Override // p050qb.E
    /* JADX INFO: renamed from: contentLength, reason: from getter */
    public long getContentLength() {
        return this.contentLength;
    }

    @Override // p050qb.E
    /* JADX INFO: renamed from: contentType */
    public x getA() {
        String str = this.contentTypeString;
        if (str == null) {
            return null;
        }
        return x.INSTANCE.b(str);
    }

    @Override // p050qb.E
    /* JADX INFO: renamed from: source, reason: from getter */
    public f getSource() {
        return this.source;
    }
}
