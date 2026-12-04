package p086r1;

import K0.x;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p067n1.b;
import p067n1.c;
import u5.d;

/* JADX INFO: compiled from: IcyDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f19677c = Pattern.compile("(.+?)='(.*?)';", 32);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharsetDecoder f19678a = d.c.newDecoder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharsetDecoder f19679b = d.b.newDecoder();

    private String c(ByteBuffer byteBuffer) {
        try {
            String string = this.f19678a.decode(byteBuffer).toString();
            this.f19678a.reset();
            byteBuffer.rewind();
            return string;
        } catch (CharacterCodingException unused) {
            this.f19678a.reset();
            byteBuffer.rewind();
            try {
                return this.f19679b.decode(byteBuffer).toString();
            } catch (CharacterCodingException unused2) {
                return null;
            } finally {
                this.f19679b.reset();
                byteBuffer.rewind();
            }
        } catch (Throwable th) {
            this.f19678a.reset();
            byteBuffer.rewind();
            throw th;
        }
    }

    @Override // p067n1.c
    protected x b(b bVar, ByteBuffer byteBuffer) {
        String strC = c(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (strC == null) {
            return new x(new c(bArr, null, null));
        }
        Matcher matcher = f19677c.matcher(strC);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String strE = u5.b.e(strGroup);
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
