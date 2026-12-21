package p211q1;

import J0.x;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p160m1.b;
import p160m1.c;
import p254t5.d;

/* JADX INFO: compiled from: IcyDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f50274c = Pattern.compile("(.+?)='(.*?)';", 32);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharsetDecoder f50275a = d.f51847c.newDecoder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharsetDecoder f50276b = d.f51846b.newDecoder();

    private String c(ByteBuffer byteBuffer) {
        try {
            String string = this.f50275a.decode(byteBuffer).toString();
            this.f50275a.reset();
            byteBuffer.rewind();
            return string;
        } catch (CharacterCodingException unused) {
            this.f50275a.reset();
            byteBuffer.rewind();
            try {
                return this.f50276b.decode(byteBuffer).toString();
            } catch (CharacterCodingException unused2) {
                return null;
            } finally {
                this.f50276b.reset();
                byteBuffer.rewind();
            }
        } catch (Throwable th) {
            this.f50275a.reset();
            byteBuffer.rewind();
            throw th;
        }
    }

    @Override // p160m1.c
    protected x b(b bVar, ByteBuffer byteBuffer) {
        String strC = c(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (strC == null) {
            return new x(new c(bArr, null, null));
        }
        Matcher matcher = f50274c.matcher(strC);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String strE = p254t5.b.e(strGroup);
                strE.getClass();
                if (strE.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (strE.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new x(new c(bArr, str, str2));
    }
}
