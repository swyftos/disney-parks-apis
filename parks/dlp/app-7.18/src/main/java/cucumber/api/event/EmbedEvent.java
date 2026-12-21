package cucumber.api.event;

import cucumber.api.TestCase;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public final class EmbedEvent extends TestCaseEvent {
    public final byte[] data;
    public final String mimeType;
    public final String name;

    @Deprecated
    public EmbedEvent(Long l, TestCase testCase, byte[] bArr, String str) {
        this(l, 0L, testCase, bArr, str);
    }

    public EmbedEvent(Long l, long j, TestCase testCase, byte[] bArr, String str) {
        super(l, j, testCase);
        this.data = bArr;
        this.mimeType = str;
        this.name = null;
    }

    public EmbedEvent(Long l, long j, TestCase testCase, byte[] bArr, String str, String str2) {
        super(l, j, testCase);
        this.data = bArr;
        this.mimeType = str;
        this.name = str2;
    }
}
