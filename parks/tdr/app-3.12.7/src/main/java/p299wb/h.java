package p299wb;

import Eb.f;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p221qb.E;
import p221qb.x;
import p314y0.e;

/* JADX INFO: compiled from: RealResponseBody.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u000eR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lwb/h;", "Lqb/E;", "", "contentTypeString", "", "contentLength", "LEb/f;", "source", "<init>", "(Ljava/lang/String;JLEb/f;)V", "()J", "Lqb/x;", "contentType", "()Lqb/x;", "()LEb/f;", "a", "Ljava/lang/String;", "b", "J", "c", "LEb/f;", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class h extends E {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String contentTypeString;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long contentLength;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f source;

    public h(String str, long j10, f source) {
        C4448t.f(source, "source");
        this.contentTypeString = str;
        this.contentLength = j10;
        this.source = source;
    }

    @Override // p221qb.E
    /* JADX INFO: renamed from: contentLength, reason: from getter */
    public long getContentLength() {
        return this.contentLength;
    }

    @Override // p221qb.E
    /* JADX INFO: renamed from: contentType */
    public x getF50543a() {
        String str = this.contentTypeString;
        if (str != null) {
            return x.INSTANCE.b(str);
        }
        return null;
    }

    @Override // p221qb.E
    /* JADX INFO: renamed from: source, reason: from getter */
    public f getSource() {
        return this.source;
    }
}
