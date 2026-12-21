package p221qb;

import java.io.IOException;
import p144kotlin.Metadata;
import p314y0.e;

/* JADX INFO: renamed from: qb.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Callback.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lqb/f;", "", "Lqb/e;", "call", "Ljava/io/IOException;", "e", "Lza/G;", "onFailure", "(Lqb/e;Ljava/io/IOException;)V", "Lqb/D;", "response", "onResponse", "(Lqb/e;Lqb/D;)V", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public interface InterfaceC4866f {
    void onFailure(InterfaceC4865e call, IOException e10);

    void onResponse(InterfaceC4865e call, D response) throws IOException;
}
