package androidx.media3.common.audio;

import N0.C0574a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import v5.t;

/* JADX INFO: compiled from: AudioProcessingPipeline.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<AudioProcessor> f9852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<AudioProcessor> f9853b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteBuffer[] f9854c = new ByteBuffer[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AudioProcessor.a f9855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AudioProcessor.a f9856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f9857f;

    public a(t<AudioProcessor> tVar) {
        this.f9852a = tVar;
        AudioProcessor.a aVar = AudioProcessor.a.f9847e;
        this.f9855d = aVar;
        this.f9856e = aVar;
        this.f9857f = false;
    }

    private int c() {
        return this.f9854c.length - 1;
    }

    private void g(ByteBuffer byteBuffer) {
        boolean z4;
        for (boolean z5 = true; z5; z5 = z4) {
            z4 = false;
            for (int i5 = 0; i5 <= c(); i5++) {
                if (!this.f9854c[i5].hasRemaining()) {
                    AudioProcessor audioProcessor = this.f9853b.get(i5);
                    if (!audioProcessor.d()) {
                        ByteBuffer byteBuffer2 = i5 > 0 ? this.f9854c[i5 - 1] : byteBuffer.hasRemaining() ? byteBuffer : AudioProcessor.f9845a;
                        long jRemaining = byteBuffer2.remaining();
                        audioProcessor.f(byteBuffer2);
                        this.f9854c[i5] = audioProcessor.e();
                        z4 |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.f9854c[i5].hasRemaining();
                    } else if (!this.f9854c[i5].hasRemaining() && i5 < c()) {
                        this.f9853b.get(i5 + 1).g();
                    }
                }
            }
        }
    }

    public AudioProcessor.a a(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        if (aVar.equals(AudioProcessor.a.f9847e)) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        for (int i5 = 0; i5 < this.f9852a.size(); i5++) {
            AudioProcessor audioProcessor = (AudioProcessor) this.f9852a.get(i5);
            AudioProcessor.a aVarH = audioProcessor.h(aVar);
            if (audioProcessor.a()) {
                C0574a.g(!aVarH.equals(AudioProcessor.a.f9847e));
                aVar = aVarH;
            }
        }
        this.f9856e = aVar;
        return aVar;
    }

    public void b() {
        this.f9853b.clear();
        this.f9855d = this.f9856e;
        this.f9857f = false;
        for (int i5 = 0; i5 < this.f9852a.size(); i5++) {
            AudioProcessor audioProcessor = (AudioProcessor) this.f9852a.get(i5);
            audioProcessor.flush();
            if (audioProcessor.a()) {
                this.f9853b.add(audioProcessor);
            }
        }
        this.f9854c = new ByteBuffer[this.f9853b.size()];
        for (int i6 = 0; i6 <= c(); i6++) {
            this.f9854c[i6] = this.f9853b.get(i6).e();
        }
    }

    public ByteBuffer d() {
        if (!f()) {
            return AudioProcessor.f9845a;
        }
        ByteBuffer byteBuffer = this.f9854c[c()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        g(AudioProcessor.f9845a);
        return this.f9854c[c()];
    }

    public boolean e() {
        return this.f9857f && this.f9853b.get(c()).d() && !this.f9854c[c()].hasRemaining();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f9852a.size() != aVar.f9852a.size()) {
            return false;
        }
        for (int i5 = 0; i5 < this.f9852a.size(); i5++) {
            if (this.f9852a.get(i5) != aVar.f9852a.get(i5)) {
                return false;
            }
        }
        return true;
    }

    public boolean f() {
        return !this.f9853b.isEmpty();
    }

    public void h() {
        if (!f() || this.f9857f) {
            return;
        }
        this.f9857f = true;
        this.f9853b.get(0).g();
    }

    public int hashCode() {
        return this.f9852a.hashCode();
    }

    public void i(ByteBuffer byteBuffer) {
        if (!f() || this.f9857f) {
            return;
        }
        g(byteBuffer);
    }

    public void j() {
        for (int i5 = 0; i5 < this.f9852a.size(); i5++) {
            AudioProcessor audioProcessor = (AudioProcessor) this.f9852a.get(i5);
            audioProcessor.flush();
            audioProcessor.c();
        }
        this.f9854c = new ByteBuffer[0];
        AudioProcessor.a aVar = AudioProcessor.a.f9847e;
        this.f9855d = aVar;
        this.f9856e = aVar;
        this.f9857f = false;
    }
}
