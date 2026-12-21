package androidx.media3.common.audio;

import M0.C1466a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p267u5.AbstractC5173t;

/* JADX INFO: compiled from: AudioProcessingPipeline.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC5173t<AudioProcessor> f19204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<AudioProcessor> f19205b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteBuffer[] f19206c = new ByteBuffer[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AudioProcessor.a f19207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AudioProcessor.a f19208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f19209f;

    public a(AbstractC5173t<AudioProcessor> abstractC5173t) {
        this.f19204a = abstractC5173t;
        AudioProcessor.a aVar = AudioProcessor.a.f19199e;
        this.f19207d = aVar;
        this.f19208e = aVar;
        this.f19209f = false;
    }

    private int c() {
        return this.f19206c.length - 1;
    }

    private void g(ByteBuffer byteBuffer) {
        boolean z10;
        for (boolean z11 = true; z11; z11 = z10) {
            z10 = false;
            for (int i10 = 0; i10 <= c(); i10++) {
                if (!this.f19206c[i10].hasRemaining()) {
                    AudioProcessor audioProcessor = this.f19205b.get(i10);
                    if (!audioProcessor.d()) {
                        ByteBuffer byteBuffer2 = i10 > 0 ? this.f19206c[i10 - 1] : byteBuffer.hasRemaining() ? byteBuffer : AudioProcessor.f19197a;
                        long jRemaining = byteBuffer2.remaining();
                        audioProcessor.f(byteBuffer2);
                        this.f19206c[i10] = audioProcessor.e();
                        z10 |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.f19206c[i10].hasRemaining();
                    } else if (!this.f19206c[i10].hasRemaining() && i10 < c()) {
                        this.f19205b.get(i10 + 1).g();
                    }
                }
            }
        }
    }

    public AudioProcessor.a a(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        if (aVar.equals(AudioProcessor.a.f19199e)) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        for (int i10 = 0; i10 < this.f19204a.size(); i10++) {
            AudioProcessor audioProcessor = this.f19204a.get(i10);
            AudioProcessor.a aVarH = audioProcessor.h(aVar);
            if (audioProcessor.a()) {
                C1466a.g(!aVarH.equals(AudioProcessor.a.f19199e));
                aVar = aVarH;
            }
        }
        this.f19208e = aVar;
        return aVar;
    }

    public void b() {
        this.f19205b.clear();
        this.f19207d = this.f19208e;
        this.f19209f = false;
        for (int i10 = 0; i10 < this.f19204a.size(); i10++) {
            AudioProcessor audioProcessor = this.f19204a.get(i10);
            audioProcessor.flush();
            if (audioProcessor.a()) {
                this.f19205b.add(audioProcessor);
            }
        }
        this.f19206c = new ByteBuffer[this.f19205b.size()];
        for (int i11 = 0; i11 <= c(); i11++) {
            this.f19206c[i11] = this.f19205b.get(i11).e();
        }
    }

    public ByteBuffer d() {
        if (!f()) {
            return AudioProcessor.f19197a;
        }
        ByteBuffer byteBuffer = this.f19206c[c()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        g(AudioProcessor.f19197a);
        return this.f19206c[c()];
    }

    public boolean e() {
        return this.f19209f && this.f19205b.get(c()).d() && !this.f19206c[c()].hasRemaining();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f19204a.size() != aVar.f19204a.size()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f19204a.size(); i10++) {
            if (this.f19204a.get(i10) != aVar.f19204a.get(i10)) {
                return false;
            }
        }
        return true;
    }

    public boolean f() {
        return !this.f19205b.isEmpty();
    }

    public void h() {
        if (!f() || this.f19209f) {
            return;
        }
        this.f19209f = true;
        this.f19205b.get(0).g();
    }

    public int hashCode() {
        return this.f19204a.hashCode();
    }

    public void i(ByteBuffer byteBuffer) {
        if (!f() || this.f19209f) {
            return;
        }
        g(byteBuffer);
    }

    public void j() {
        for (int i10 = 0; i10 < this.f19204a.size(); i10++) {
            AudioProcessor audioProcessor = this.f19204a.get(i10);
            audioProcessor.flush();
            audioProcessor.b();
        }
        this.f19206c = new ByteBuffer[0];
        AudioProcessor.a aVar = AudioProcessor.a.f19199e;
        this.f19207d = aVar;
        this.f19208e = aVar;
        this.f19209f = false;
    }
}
